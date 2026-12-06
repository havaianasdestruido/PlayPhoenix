package com.google.android.music.mix;

import android.content.Context;
import android.content.SharedPreferences;
import android.support.v4.util.LruCache;
import com.google.android.music.log.Log;
import com.google.android.music.utils.MusicUtils;
import com.google.common.collect.ImmutableSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes2.dex */
public class SoundAdsManager {
    private static SoundAdsManager sInstance = null;
    private final Context mContext;
    private LruCache<String, Integer> mSoundAds = new LruCache<>(100);

    private SoundAdsManager(Context context) {
        this.mContext = context;
        Set<String> stringSet = getPreferences().getStringSet("sound_ads_track_ids", null);
        if (stringSet != null) {
            for (String str : stringSet) {
                this.mSoundAds.put(str, 1);
            }
        }
    }

    public static synchronized SoundAdsManager getInstance() {
        SoundAdsManager soundAdsManager;
        synchronized (SoundAdsManager.class) {
            soundAdsManager = sInstance;
        }
        return soundAdsManager;
    }

    public static synchronized void initialize(Context context) {
        synchronized (SoundAdsManager.class) {
            MusicUtils.assertNotMainThread();
            if (sInstance != null) {
                return;
            }
            sInstance = new SoundAdsManager(context);
        }
    }

    public synchronized void addSoundAds(List<String> metajamTrackIds) {
        MusicUtils.assertNotMainThread();
        if (metajamTrackIds.isEmpty()) {
            return;
        }
        if (sInstance == null) {
            Log.e("SoundAdsManager", "Not initialized yet");
            return;
        }
        for (String str : metajamTrackIds) {
            this.mSoundAds.put(str, 1);
        }
        SharedPreferences.Editor edit = getPreferences().edit();
        ImmutableSet.Builder builder = ImmutableSet.builder();
        for (Map.Entry<String, Integer> entry : this.mSoundAds.snapshot().entrySet()) {
            builder.add((ImmutableSet.Builder) entry.getKey());
        }
        edit.putStringSet("sound_ads_track_ids", builder.build());
        edit.commit();
    }

    public synchronized boolean isSoundAd(String metajamId) {
        boolean z = false;
        if (sInstance == null) {
            Log.e("SoundAdsManager", "Not initialized yet");
            return false;
        }
        if (metajamId != null && this.mSoundAds.get(metajamId) != null) {
            z = true;
        }
        return z;
    }

    private SharedPreferences getPreferences() {
        return this.mContext.getSharedPreferences("sound_ads_prefs", 0);
    }
}
