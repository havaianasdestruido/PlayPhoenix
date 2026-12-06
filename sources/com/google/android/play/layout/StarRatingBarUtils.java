package com.google.android.play.layout;

import android.graphics.Path;
import android.graphics.PointF;
import android.util.SparseArray;
import java.text.NumberFormat;

/* loaded from: classes2.dex */
public class StarRatingBarUtils {
    private static SparseArray<String> sFormattedRatings;
    private static NumberFormat sRatingDescriptionFormatter;

    public static double getRadiusForStarHeight(double starHeight) {
        return starHeight / (Math.sin(0.9424777960769379d) + 1.0d);
    }

    public static double getHalfStarWidthForRadius(double radius) {
        return radius * Math.sin(1.2566370614359172d);
    }

    public static PointF[] initializeStarVertices(double radius) {
        PointF[] pointFArr = new PointF[10];
        for (int i = 0; i < 10; i++) {
            pointFArr[i] = new PointF();
        }
        double sin = (Math.sin(0.39269908169872414d) * radius) / Math.sin(2.1205750411731104d);
        double sin2 = Math.sin(0.6283185307179586d);
        double cos = Math.cos(0.6283185307179586d);
        double sin3 = Math.sin(1.2566370614359172d);
        double cos2 = Math.cos(1.2566370614359172d);
        pointFArr[0].x = 0.0f;
        pointFArr[0].y = ((float) radius) * (-1.0f);
        pointFArr[1].x = (float) (sin * sin2);
        pointFArr[1].y = ((float) (sin * cos)) * (-1.0f);
        pointFArr[2].x = (float) (radius * sin3);
        pointFArr[2].y = ((float) (radius * cos2)) * (-1.0f);
        pointFArr[3].x = (float) (sin3 * sin);
        pointFArr[3].y = (float) (cos2 * sin);
        pointFArr[4].x = (float) (radius * sin2);
        pointFArr[4].y = (float) (radius * cos);
        pointFArr[5].x = 0.0f;
        pointFArr[5].y = (float) sin;
        pointFArr[6].x = pointFArr[4].x * (-1.0f);
        pointFArr[6].y = pointFArr[4].y;
        pointFArr[7].x = pointFArr[3].x * (-1.0f);
        pointFArr[7].y = pointFArr[3].y;
        pointFArr[8].x = pointFArr[2].x * (-1.0f);
        pointFArr[8].y = pointFArr[2].y;
        pointFArr[9].x = pointFArr[1].x * (-1.0f);
        pointFArr[9].y = pointFArr[1].y;
        return pointFArr;
    }

    public static Path initializeStarPath(PointF[] vertices) {
        Path path = new Path();
        path.setFillType(Path.FillType.EVEN_ODD);
        path.moveTo(vertices[0].x, vertices[0].y);
        for (int i = 1; i < vertices.length; i++) {
            path.lineTo(vertices[i].x, vertices[i].y);
        }
        path.close();
        return path;
    }

    public static String getFormattedRating(float rating) {
        if (sRatingDescriptionFormatter == null) {
            NumberFormat numberInstance = NumberFormat.getNumberInstance();
            sRatingDescriptionFormatter = numberInstance;
            numberInstance.setMinimumFractionDigits(1);
            sRatingDescriptionFormatter.setMaximumFractionDigits(1);
            sFormattedRatings = new SparseArray<>();
        }
        int round = Math.round(10.0f * rating);
        String str = sFormattedRatings.get(round);
        if (str == null) {
            String format = sRatingDescriptionFormatter.format(rating);
            sFormattedRatings.put(round, format);
            return format;
        }
        return str;
    }
}
