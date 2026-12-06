package com.google.android.music.utils;

/* loaded from: classes2.dex */
public final class MimeTypeUtils {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int getFileTypeForMimeType(String mimeType) {
        char c;
        String lowerCase = mimeType.toLowerCase();
        switch (lowerCase.hashCode()) {
            case -1248335792:
                if (lowerCase.equals("application/ogg")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case -1003765268:
                if (lowerCase.equals("audio/vorbis")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case -53558318:
                if (lowerCase.equals("audio/mp4a-latm")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 187090232:
                if (lowerCase.equals("audio/mp4")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 187091926:
                if (lowerCase.equals("audio/ogg")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 1504619009:
                if (lowerCase.equals("audio/flac")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 1504831518:
                if (lowerCase.equals("audio/mpeg")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                return 8;
            case 1:
                return 4;
            case 2:
                return 10;
            case 3:
                return 5;
            case 4:
            case 5:
            case 6:
                return 9;
            default:
                return 0;
        }
    }
}
