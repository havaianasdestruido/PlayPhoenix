package com.google.android.music.utils;

import android.content.Context;
import android.support.v4.view.accessibility.AccessibilityEventCompat;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import com.google.android.music.R;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class AccessibilityUtils {
    public static void announceTextForAccessibility(AccessibilityManager manager, View source, CharSequence text, String className, String packageName) {
        if (manager == null || !manager.isEnabled()) {
            return;
        }
        AccessibilityEvent obtain = AccessibilityEvent.obtain(16384);
        obtain.getText().add(text);
        obtain.setClassName(className);
        obtain.setPackageName(packageName);
        if (source != null) {
            AccessibilityEventCompat.asRecord(obtain).setSource(source);
        } else {
            Log.wtf("AccessibilityUtils", "Source view cannot be null for announceTextForAccessibility", new RuntimeException());
        }
        manager.sendAccessibilityEvent(obtain);
    }

    public static String makeAccessibilityTimeString(Context context, long millis) {
        String str;
        String str2;
        String str3;
        int seconds = ((int) TimeUnit.MILLISECONDS.toSeconds(millis)) % 60;
        int minutes = ((int) TimeUnit.MILLISECONDS.toMinutes(millis)) % 60;
        int hours = ((int) TimeUnit.MILLISECONDS.toHours(millis)) % 24;
        if (hours == 0 && minutes == 0) {
            return context.getResources().getQuantityString(R.plurals.Nscrubber_description_seconds, seconds, Integer.valueOf(seconds));
        }
        if (hours == 0) {
            if (minutes > 0) {
                str3 = String.valueOf(context.getResources().getQuantityString(R.plurals.Nscrubber_description_minutes, minutes, Integer.valueOf(minutes))).concat(" ");
            } else {
                str3 = "";
            }
            return String.format(context.getResources().getString(R.string.accessibility_duration_minutes), str3, seconds > 0 ? context.getResources().getQuantityString(R.plurals.Nscrubber_description_seconds, seconds, Integer.valueOf(seconds)) : "");
        }
        if (hours > 0) {
            str = String.valueOf(context.getResources().getQuantityString(R.plurals.Nscrubber_description_hours, hours, Integer.valueOf(hours))).concat(" ");
        } else {
            str = "";
        }
        if (minutes > 0) {
            str2 = String.valueOf(context.getResources().getQuantityString(R.plurals.Nscrubber_description_minutes, minutes, Integer.valueOf(minutes))).concat(" ");
        } else {
            str2 = "";
        }
        return String.format(context.getResources().getString(R.string.accessibility_duration_hours), str, str2, seconds > 0 ? context.getResources().getQuantityString(R.plurals.Nscrubber_description_seconds, seconds, Integer.valueOf(seconds)) : "");
    }
}
