package com.google.android.music.soundsearch;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.util.Log;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.SystemUtils;
import java.util.List;

/* loaded from: classes2.dex */
public class SoundSearchIntentBuilder {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.SOUND_SEARCH);
    private static final ComponentName GSA_SOUND_SEARCH_COMPONENT_NAME = new ComponentName("com.google.android.googlequicksearchbox", "com.google.android.voicesearch.intentapi.IntentApiActivity");

    private static boolean supportsSoundSearch(Context context) {
        int gsaVersionCode = SystemUtils.getGsaVersionCode(context);
        if (ensureGsaVersion(gsaVersionCode)) {
            if (!doesIntentHaveResolvedGsaActivity(build(), context)) {
                StringBuilder sb = new StringBuilder(59);
                sb.append("GSA doesn't have the sound search API, version: ");
                sb.append(gsaVersionCode);
                Log.i("MusicSoundSearch", sb.toString());
                return false;
            } else if (LOGV) {
                StringBuilder sb2 = new StringBuilder(59);
                sb2.append("GSA is installed and has a good enough version: ");
                sb2.append(gsaVersionCode);
                Log.d("MusicSoundSearch", sb2.toString());
                return true;
            } else {
                return true;
            }
        }
        return false;
    }

    private static boolean supportsMusicSoundSearch(Context context) {
        int gsaVersionCode = SystemUtils.getGsaVersionCode(context);
        if (ensureGsaVersion(gsaVersionCode)) {
            if (!doesIntentHaveResolvedGsaActivity(buildMusicSoundSearch(), context)) {
                StringBuilder sb = new StringBuilder(65);
                sb.append("GSA doesn't have the music sound search API, version: ");
                sb.append(gsaVersionCode);
                Log.i("MusicSoundSearch", sb.toString());
                return false;
            } else if (LOGV) {
                StringBuilder sb2 = new StringBuilder(59);
                sb2.append("GSA is installed and has a good enough version: ");
                sb2.append(gsaVersionCode);
                Log.i("MusicSoundSearch", sb2.toString());
                return true;
            } else {
                return true;
            }
        }
        return false;
    }

    private static boolean ensureGsaVersion(int gsaVersion) {
        if (gsaVersion == 0) {
            Log.i("MusicSoundSearch", "GSA is currently not installed.");
            return false;
        }
        long minimumGsaVersionRequiredForSoundSearch = ConfigUtils.getMinimumGsaVersionRequiredForSoundSearch();
        if (gsaVersion < minimumGsaVersionRequiredForSoundSearch) {
            StringBuilder sb = new StringBuilder(112);
            sb.append("GSA version does not support sound search; required version: ");
            sb.append(minimumGsaVersionRequiredForSoundSearch);
            sb.append(" installed version: ");
            sb.append(gsaVersion);
            Log.i("MusicSoundSearch", sb.toString());
            return false;
        }
        return true;
    }

    private static boolean doesIntentHaveResolvedGsaActivity(Intent intent, Context context) {
        List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
        if (queryIntentActivities.size() <= 0) {
            return false;
        }
        for (ResolveInfo resolveInfo : queryIntentActivities) {
            if (resolveInfo.activityInfo.packageName.equals("com.google.android.googlequicksearchbox")) {
                return resolveInfo.activityInfo.enabled;
            }
        }
        return false;
    }

    public static Intent build() {
        Intent putExtra = new Intent("android.speech.action.RECOGNIZE_SPEECH").putExtra("android.speech.extra.MUSIC_SEARCH", "android.speech.extra.RECOGNIZE_MUSIC");
        putExtra.setComponent(GSA_SOUND_SEARCH_COMPONENT_NAME);
        return putExtra;
    }

    public static Intent buildMusicSoundSearch() {
        return new Intent("com.google.android.googlequicksearchbox.MUSIC_SEARCH").setFlags(268435456);
    }

    public static boolean isStartable(Context context) {
        return supportsSoundSearch(context);
    }

    public static boolean isMusicSearchStartable(Context context) {
        return supportsMusicSoundSearch(context);
    }
}
