package com.google.android.play.utils;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;

/* loaded from: classes2.dex */
public class ImageDebug {
    private static final Matrix IDENTITY = new Matrix();

    public static Bitmap overlayDebugInfo(Bitmap bitmap, String url, int responseSizeInK) {
        if (bitmap == null) {
            return bitmap;
        }
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
        Canvas canvas = new Canvas(createBitmap);
        canvas.drawBitmap(bitmap, IDENTITY, null);
        Paint paint = new Paint(8);
        paint.setColor(url.contains("ggpht.com") ? -16711681 : -65281);
        paint.setStrokeWidth(3.0f);
        paint.setTextAlign(Paint.Align.LEFT);
        StringBuilder sb = new StringBuilder(12);
        sb.append(responseSizeInK);
        sb.append("k");
        String sb2 = sb.toString();
        int height = bitmap.getHeight();
        StringBuilder sb3 = new StringBuilder(12);
        sb3.append(height);
        sb3.append("h");
        String sb4 = sb3.toString();
        int width = bitmap.getWidth();
        StringBuilder sb5 = new StringBuilder(12);
        sb5.append(width);
        sb5.append("w");
        String sb6 = sb5.toString();
        float f = 40.0f;
        while (true) {
            paint.setTextSize(f);
            double d = f;
            Double.isNaN(d);
            if (3.1d * d <= canvas.getHeight()) {
                double max = Math.max(Math.max(paint.measureText(sb4), paint.measureText(sb6)), paint.measureText(sb2));
                Double.isNaN(max);
                if (max * 1.1d < canvas.getWidth()) {
                    float height2 = (canvas.getHeight() / 2) - f;
                    canvas.drawText(sb2, 4.0f, height2, paint);
                    float f2 = f + 5.0f;
                    float f3 = height2 + f2;
                    canvas.drawText(sb4, 4.0f, f3, paint);
                    canvas.drawText(sb6, 4.0f, f3 + f2, paint);
                    bitmap.recycle();
                    return createBitmap;
                }
            }
            Double.isNaN(d);
            f = (float) (d * 0.8d);
        }
    }
}
