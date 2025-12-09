package com.example.foodidentrealtime.RecognizeToolclass;

import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.ImageProxy;
import androidx.annotation.NonNull;

import android.graphics.Bitmap;
import android.util.Log;

import com.example.foodidentrealtime.RecognizeActivity;

public class FoodAnalyzer implements ImageAnalysis.Analyzer {
    private static final String TAG = "FoodAnalyzer";
    private RecognizeActivity mainActivity;

    public FoodAnalyzer(RecognizeActivity activity) {
        this.mainActivity = activity;
    }

    @Override
    public void analyze(@NonNull ImageProxy imageProxy) {
        try {
            Bitmap bitmap = ImageUtils.imageProxyToBitmap(imageProxy);
            if (bitmap != null) {
                Log.d(TAG, "Bitmap successfully created");
                mainActivity.classifyImage(bitmap); // 直接调用 classifyImage 方法，该方法会更新 UI
            } else {
                Log.e(TAG, "Failed to create Bitmap");
            }
        } catch (Exception e) {
            Log.e(TAG, "Error during image analysis", e);
        } finally {
            imageProxy.close();
        }
    }
}
