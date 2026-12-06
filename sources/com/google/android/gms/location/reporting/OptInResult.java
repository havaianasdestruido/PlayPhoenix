package com.google.android.gms.location.reporting;

/* loaded from: classes.dex */
public class OptInResult {
    public static int sanitize(int i) {
        switch (i) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                return i;
            default:
                return 1;
        }
    }
}
