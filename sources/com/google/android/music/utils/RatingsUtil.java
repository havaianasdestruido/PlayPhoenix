package com.google.android.music.utils;

/* loaded from: classes2.dex */
public final class RatingsUtil {
    public static int convertRatingToThumbs(int rating) {
        if (rating != 1 && rating != 2) {
            if (rating == 4 || rating == 5) {
                return 5;
            }
            return 0;
        }
        return 1;
    }

    public static boolean isThumbsUp(int rating) {
        return 5 == convertRatingToThumbs(rating);
    }

    public static boolean isThumbsDown(int rating) {
        return 1 == convertRatingToThumbs(rating);
    }
}
