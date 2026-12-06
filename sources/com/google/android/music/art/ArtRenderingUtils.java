package com.google.android.music.art;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import com.google.android.music.utils.DebugUtils;
import com.google.common.base.Preconditions;

/* loaded from: classes.dex */
public class ArtRenderingUtils {
    private static final Paint SRC_IN_PAINT;
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.ALBUM_ART);
    private static final Paint BLACK_PAINT = new Paint(1);

    static {
        Paint paint = new Paint(1);
        SRC_IN_PAINT = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        BLACK_PAINT.setColor(-16777216);
    }

    public static Bitmap cropToCircle(Bitmap inBitmap, Bitmap outBitmap, int croppedColor) {
        Preconditions.checkArgument(outBitmap.getConfig() == Bitmap.Config.ARGB_8888);
        Rect centeredSquareRect = getCenteredSquareRect(inBitmap);
        Rect centeredSquareRect2 = getCenteredSquareRect(outBitmap);
        Canvas canvas = new Canvas(outBitmap);
        canvas.drawColor(0, PorterDuff.Mode.CLEAR);
        canvas.drawCircle(outBitmap.getWidth() / 2, outBitmap.getHeight() / 2, getMinimumDimension(outBitmap) / 2, BLACK_PAINT);
        canvas.drawBitmap(inBitmap, centeredSquareRect, centeredSquareRect2, SRC_IN_PAINT);
        canvas.drawColor(croppedColor, PorterDuff.Mode.DST_OVER);
        return outBitmap;
    }

    private static int getMinimumDimension(Bitmap in) {
        if (in.getWidth() < in.getHeight()) {
            return in.getWidth();
        }
        return in.getHeight();
    }

    private static Rect getCenteredSquareRect(Bitmap bitmap) {
        int minimumDimension = getMinimumDimension(bitmap);
        Rect rect = new Rect();
        int width = bitmap.getWidth() - minimumDimension;
        int height = (bitmap.getHeight() - minimumDimension) / 2;
        rect.top = height;
        rect.bottom = bitmap.getHeight() - height;
        int i = width / 2;
        rect.left = i;
        rect.right = bitmap.getWidth() - i;
        return rect;
    }

    public static void calculateSourceSlice(Rect rect, int srcWidth, int srcHeight, int destWidth, int destHeight) {
        calculateSourceSlice(rect, srcWidth, srcHeight, destWidth, destHeight, false);
    }

    public static void calculateSourceSlice(Rect rect, int srcWidth, int srcHeight, int destWidth, int destHeight, boolean centerVertically) {
        int i;
        int i2;
        float f = srcWidth;
        float f2 = srcHeight;
        float f3 = f / f2;
        float f4 = destWidth;
        float f5 = destHeight;
        float f6 = f4 / f5;
        int i3 = 0;
        if (Math.abs(f3 - f6) < 0.01f) {
            i2 = srcHeight;
            i = 0;
        } else if (f3 > f6) {
            float f7 = f / 2.0f;
            float f8 = (f4 * (f2 / f5)) / 2.0f;
            i3 = (int) (f7 - f8);
            srcWidth = (int) (f7 + f8);
            i2 = srcHeight;
            i = 0;
        } else {
            float f9 = f5 * (f / f4);
            if (centerVertically) {
                float f10 = srcHeight / 2;
                float f11 = f9 / 2.0f;
                i2 = (int) (f10 + f11);
                i = (int) (f10 - f11);
            } else {
                float f12 = f2 / 3.0f;
                float f13 = f9 / 2.0f;
                float f14 = f12 - f13;
                if (f14 < 0.0f) {
                    f12 -= f14;
                    f14 = 0.0f;
                }
                i = (int) f14;
                i2 = (int) (f12 + f13);
            }
        }
        rect.set(i3, i, srcWidth, i2);
    }
}
