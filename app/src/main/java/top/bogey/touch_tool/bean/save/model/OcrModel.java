package top.bogey.touch_tool.bean.save.model;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.RectF;
import android.net.Uri;

import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;

import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

import top.bogey.touch_tool.utils.AppLog;
import top.bogey.touch_tool.utils.GsonUtil;

public class OcrModel extends LiteRTModel {
    private List<String> labels = new ArrayList<>();
    // PP-OCRv5 预处理模式：det 用 ImageNet 归一化，rec 输入映射到 -1~1（legacy 模型保持 /255 与 0~1）
    private boolean v5Preprocess = false;
    // 内置模型版本号（0=非内置/旧版内置），用于自动升级
    private int builtinVersion = 0;
    private OcrModelConfig detConfig = null;
    private List<OcrModelConfig> recConfigs = new ArrayList<>();
    private transient int[] widths = {};


    private transient LiteRTModelExecutor detExecutor;
    private transient List<LiteRTModelExecutor> recExecutors;

    public OcrModel() {
        super(ModelType.OCR);
    }

    public OcrModel(JsonObject jsonObject) {
        super(jsonObject);
        labels = GsonUtil.getAsObject(jsonObject, "labels", TypeToken.getParameterized(List.class, String.class).getType(), new ArrayList<>());
        v5Preprocess = GsonUtil.getAsBoolean(jsonObject, "v5Preprocess", false);
        builtinVersion = GsonUtil.getAsInt(jsonObject, "builtinVersion", 0);
        detConfig = GsonUtil.getAsObject(jsonObject, "detConfig", OcrModelConfig.class, null);
        recConfigs = GsonUtil.getAsObject(jsonObject, "recConfigs", TypeToken.getParameterized(List.class, OcrModelConfig.class).getType(), new ArrayList<>());
    }

    public boolean isV5Preprocess() {
        return v5Preprocess;
    }

    public int getBuiltinVersion() {
        return builtinVersion;
    }

    @Override
    public boolean importModel(Context context, Uri uri) {
        String modelDirPath = getModelDirPath(context);
        File modelDir = new File(modelDirPath);
        if (!modelDir.exists()) if (!modelDir.mkdirs()) return false;

        try (ZipInputStream zipInputStream = new ZipInputStream(context.getContentResolver().openInputStream(uri))) {
            ZipEntry zipEntry;
            int modelFileCount = 0;
            while ((zipEntry = zipInputStream.getNextEntry()) != null) {
                String name = zipEntry.getName();
                if (name.endsWith(MODEL_SUFFIX) && isModelFile(name)) {
                    File file = new File(modelDirPath, name);
                    if (file.exists()) {
                        modelFileCount++;
                        continue;
                    }

                    try (FileOutputStream outputStream = new FileOutputStream(file)) {
                        byte[] buffer = new byte[1024];
                        int length;
                        while ((length = zipInputStream.read(buffer)) != -1) {
                            outputStream.write(buffer, 0, length);
                        }
                    } catch (Exception e) {
                        AppLog.e(e);
                    }

                    modelFileCount++;
                }
            }
            return modelFileCount == 1 + recConfigs.size();
        } catch (Exception e) {
            AppLog.e(e);
            return false;
        }
    }

    @Override
    public void removeModel(Context context) {
        super.removeModel(context);
        if (detExecutor != null) detExecutor.release();
        detExecutor = null;

        if (recExecutors != null) {
            for (LiteRTModelExecutor recExecutor : recExecutors) {
                recExecutor.release();
            }
        }
        recExecutors = null;
    }

    private boolean isModelFile(String name) {
        if (detConfig != null && name.startsWith(detConfig.getModelName())) return true;
        for (OcrModelConfig recConfig : recConfigs) {
            if (name.startsWith(recConfig.getModelName())) return true;
        }
        return false;
    }


    private boolean initModel(Context context) {
        if (detExecutor == null || !detExecutor.isValid() || recExecutors == null || recExecutors.size() != recConfigs.size()) {
            boolean result = true;

            String detModelPath = getModelDirPath(context) + File.separator + detConfig.getModelName() + MODEL_SUFFIX;
            detExecutor = new LiteRTModelExecutor(detModelPath);
            result &= detExecutor.isValid();

            recExecutors = new ArrayList<>();
            for (int i = 0; i < recConfigs.size(); i++) {
                OcrModelConfig recConfig = recConfigs.get(i);
                String recModelPath = getModelDirPath(context) + File.separator + recConfig.getModelName() + MODEL_SUFFIX;
                LiteRTModelExecutor recExecutor = new LiteRTModelExecutor(recModelPath);
                result &= recExecutor.isValid();
                if (result) {
                    recExecutors.add(recExecutor);
                }
            }

            widths = new int[recExecutors.size()];
            recExecutors.sort(Comparator.comparingInt(o -> o.getInputShape()[2]));
            for (int i = 0; i < recExecutors.size(); i++) {
                LiteRTModelExecutor recExecutor = recExecutors.get(i);
                widths[i] = recExecutor.getInputShape()[2];
                result &= widths[i] > 0;
            }

            if (!result) {
                detExecutor.release();
                detExecutor = null;

                for (LiteRTModelExecutor recExecutor : recExecutors) {
                    recExecutor.release();
                }
                recExecutors = null;
                return false;
            }

            return true;
        }
        return true;
    }

    @Override
    public List<ModelResult> execute(Context context, Bitmap bitmap, float confThreshold) {
        if (!initModel(context)) return new ArrayList<>();

        // OCR 输入降采样：截图长边普遍 2400+，而 det 模型输入固定 960，
        // 超大幅面进模型前 LetterBox 压缩比过小、推理无谓地慢。长边先缩到 1280 再进模型，
        // 推理耗时近似按面积平方缩减，小字号识别率损失可忽略；结果框坐标映射回原图空间，调用方无感。
        int srcW = bitmap.getWidth(), srcH = bitmap.getHeight();
        int longSide = Math.max(srcW, srcH);
        float down = longSide > OCR_MAX_SIDE ? OCR_MAX_SIDE / (float) longSide : 1f;
        Bitmap modelInput = bitmap;
        try {
            if (down < 1f) {
                modelInput = Bitmap.createScaledBitmap(bitmap,
                        Math.round(srcW * down), Math.round(srcH * down), true);
            }

            int[] inputShape = detExecutor.getInputShape();
            int inputWidth = inputShape[1];
            int inputHeight = inputShape[2];
            LetterBox letterBox = new LetterBox(modelInput, inputWidth, inputHeight);
            float[] letterBoxInfo = new float[]{letterBox.getScale(), letterBox.getOffsetX(), letterBox.getOffsetY()};

            float[] input = new float[inputWidth * inputHeight * 3];
            int[] pixels = new int[inputWidth * inputHeight];
            letterBox.getBitmap().getPixels(pixels, 0, inputWidth, 0, 0, inputWidth, inputHeight);
            for (int i = 0; i < pixels.length; i++) {
                int pixel = pixels[i];
                float r = (float) Color.red(pixel) / 255.0f;
                float g = (float) Color.green(pixel) / 255.0f;
                float b = (float) Color.blue(pixel) / 255.0f;
                if (v5Preprocess) {
                    // PP-OCRv5 det：ImageNet 归一化
                    input[i * 3] = (r - 0.485f) / 0.229f;
                    input[i * 3 + 1] = (g - 0.456f) / 0.224f;
                    input[i * 3 + 2] = (b - 0.406f) / 0.225f;
                } else {
                    input[i * 3] = r;
                    input[i * 3 + 1] = g;
                    input[i * 3 + 2] = b;
                }
            }

            float[] output = detExecutor.execute(input);
            if (output == null) return new ArrayList<>();
            if (output.length != inputWidth * inputHeight) return new ArrayList<>();

            OcrRecInput[] inputs = detPostProcess(modelInput, output, inputWidth, inputHeight, widths, letterBoxInfo);
            List<OcrRecInput> list = Arrays.asList(inputs);
            list.sort((o1, o2) -> {
                if (Math.abs(o1.y - o2.y) < 20 * down) {
                    return Float.compare(o1.x, o2.x);
                }
                return Float.compare(o1.y, o2.y);
            });

            List<ModelResult> results = new ArrayList<>();
            for (OcrRecInput ocrRecInput : list) {
                LiteRTModelExecutor executor = recExecutors.get(ocrRecInput.index);
                if (v5Preprocess) {
                    // native 生成的 rec 输入是 0~1，v5 模型期望 (x-0.5)/0.5 → -1~1
                    float[] recInput = ocrRecInput.input;
                    for (int j = 0; j < recInput.length; j++) {
                        recInput[j] = (recInput[j] - 0.5f) * 2.0f;
                    }
                }
                float[] recOutput = executor.execute(ocrRecInput.input);
                if (recOutput == null) continue;

                OcrRecOutput ocrRecOutput = ctcDecode(recOutput, executor.getInputShape(), executor.getOutputShape());
                if (ocrRecOutput.getValue() < confThreshold) continue;

                StringBuilder builder = new StringBuilder();
                for (int index : ocrRecOutput.getIndex()) {
                    if (index >= 0 && index < labels.size()) {
                        builder.append(labels.get(index));
                    } else {
                        builder.append(" ");
                    }
                }
                RectF area = new RectF(ocrRecInput.area);
                if (down < 1f) {
                    // 降采样过：坐标映射回原图空间（等比缩放，除回去即可）
                    area.set(area.left / down, area.top / down, area.right / down, area.bottom / down);
                }
                results.add(new ModelResult(builder.toString(), ocrRecOutput.getValue(), area));
            }

            return results;
        } finally {
            // 降采样产生的中间位图用完即回收，原截图（调用方持有）不动
            if (modelInput != bitmap) modelInput.recycle();
        }
    }

    private static final int OCR_MAX_SIDE = 1280;

    private OcrRecOutput ctcDecode(float[] output, int[] inputShape, int[] outputShape) {

        int numClasses, timeStep;
        if (outputShape.length >= 3) {
            numClasses = outputShape[2];
            timeStep = outputShape[1];
        } else {
            numClasses = outputShape[1];
            timeStep = outputShape[0];
        }
        if (timeStep <= 0) timeStep = inputShape[2] / 8;

        return recPostProcess(output, numClasses, timeStep);
    }

    private static native OcrRecInput[] detPostProcess(Bitmap bitmap, float[] probMap, int width, int height, int[] widths, float[] letterBox);

    private static native OcrRecOutput recPostProcess(float[] output, int numClasses, int timeStep);
}
