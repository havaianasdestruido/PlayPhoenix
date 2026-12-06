package com.google.android.play.layout;

import android.graphics.Path;
import android.graphics.PointF;
import android.util.SparseArray;
import java.text.NumberFormat;

/* loaded from: classes.dex */
public class StarRatingBarUtils {
    private static SparseArray<String> sFormattedRatings;
    private static NumberFormat sRatingDescriptionFormatter;

    public static String getFormattedRating(float f) {
        if (sRatingDescriptionFormatter == null) {
            NumberFormat numberInstance = NumberFormat.getNumberInstance();
            sRatingDescriptionFormatter = numberInstance;
            numberInstance.setMinimumFractionDigits(1);
            sRatingDescriptionFormatter.setMaximumFractionDigits(1);
            sFormattedRatings = new SparseArray<>();
        }
        int round = Math.round(10.0f * f);
        String str = sFormattedRatings.get(round);
        if (str == null) {
            String format = sRatingDescriptionFormatter.format(f);
            sFormattedRatings.put(round, format);
            return format;
        }
        return str;
    }

    public static double getHalfStarWidthForRadius(double d) {
        return d * Math.sin(1.2566370614359172d);
    }

    public static double getRadiusForStarHeight(double d) {
        return d / (Math.sin(0.9424777960769379d) + 1.0d);
    }

    public static Path initializeStarPath(PointF[] pointFArr) {
        Path path = new Path();
        path.setFillType(Path.FillType.EVEN_ODD);
        path.moveTo(pointFArr[0].x, pointFArr[0].y);
        for (int i = 1; i < pointFArr.length; i++) {
            path.lineTo(pointFArr[i].x, pointFArr[i].y);
        }
        path.close();
        return path;
    }

    public static PointF[] initializeStarVertices(double d) {
        PointF[] pointFArr = new PointF[10];
        for (int i = 0; i < 10; i++) {
            pointFArr[i] = new PointF();
        }
        double sin = (Math.sin(0.39269908169872414d) * d) / Math.sin(2.1205750411731104d);
        double sin2 = Math.sin(0.6283185307179586d);
        double cos = Math.cos(0.6283185307179586d);
        double sin3 = Math.sin(1.2566370614359172d);
        double cos2 = Math.cos(1.2566370614359172d);
        pointFArr[0].x = 0.0f;
        pointFArr[0].y = -((float) d);
        pointFArr[1].x = (float) (sin * sin2);
        pointFArr[1].y = -((float) (sin * cos));
        pointFArr[2].x = (float) (d * sin3);
        pointFArr[2].y = -((float) (d * cos2));
        pointFArr[3].x = (float) (sin3 * sin);
        pointFArr[3].y = (float) (cos2 * sin);
        pointFArr[4].x = (float) (d * sin2);
        pointFArr[4].y = (float) (d * cos);
        pointFArr[5].x = 0.0f;
        pointFArr[5].y = (float) sin;
        pointFArr[6].x = -pointFArr[4].x;
        pointFArr[6].y = pointFArr[4].y;
        pointFArr[7].x = -pointFArr[3].x;
        pointFArr[7].y = pointFArr[3].y;
        pointFArr[8].x = -pointFArr[2].x;
        pointFArr[8].y = pointFArr[2].y;
        pointFArr[9].x = -pointFArr[1].x;
        pointFArr[9].y = pointFArr[1].y;
        return pointFArr;
    }
}
