package com.google.android.music.api.samsung;

import android.os.Bundle;
import com.google.android.music.log.Log;

/* loaded from: classes.dex */
public class SamsungUtils {
    public static int getInternalShuffleMode(int mode) {
        if (mode != 0) {
            return mode != 1 ? -1 : 1;
        }
        return 0;
    }

    public static int getSamsungShuffleMode(int mode) {
        if (mode != 0) {
            return mode != 1 ? -1 : 1;
        }
        return 0;
    }

    public static int getInternalRepeatMode(int mode) {
        if (mode != 0) {
            if (mode != 1) {
                return mode != 2 ? -1 : 2;
            }
            return 1;
        }
        return 0;
    }

    public static int getSamsungRepeatMode(int mode) {
        if (mode != 0) {
            if (mode != 1) {
                return mode != 2 ? -1 : 2;
            }
            return 1;
        }
        return 0;
    }

    public static int getShuffleModeFromBundle(Bundle extras, String logTag) {
        if (extras.containsKey("shuffle")) {
            int i = extras.getInt("shuffle");
            int internalShuffleMode = getInternalShuffleMode(i);
            if (internalShuffleMode == -1) {
                StringBuilder sb = new StringBuilder(56);
                sb.append("Received unrecognized partner shuffle value: ");
                sb.append(i);
                Log.w(logTag, sb.toString());
            }
            return internalShuffleMode;
        }
        return -1;
    }

    public static int getRepeatModeFromBundle(Bundle extras, String logTag) {
        if (extras.containsKey("repeat")) {
            int i = extras.getInt("repeat");
            int internalRepeatMode = getInternalRepeatMode(i);
            if (internalRepeatMode == -1) {
                StringBuilder sb = new StringBuilder(55);
                sb.append("Received unrecognized partner repeat value: ");
                sb.append(i);
                Log.w(logTag, sb.toString());
            }
            return internalRepeatMode;
        }
        return -1;
    }
}
