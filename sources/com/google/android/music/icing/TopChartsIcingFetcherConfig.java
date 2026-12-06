package com.google.android.music.icing;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gsf.Gservices;
import com.google.android.music.utils.ConfigUtils;

/* loaded from: classes2.dex */
public class TopChartsIcingFetcherConfig {
    private Context mContext;
    private SharedPreferences mSharedPreferences;

    public TopChartsIcingFetcherConfig(Context context) {
        this.mSharedPreferences = context.getSharedPreferences("topChartsIcingFetcher.prefs", 0);
        this.mContext = context;
    }

    public boolean hasEmptiedTables() {
        return this.mSharedPreferences.getBoolean("emptiedTables", false);
    }

    public void setEmptiedTables(boolean emptied) {
        this.mSharedPreferences.edit().putBoolean("emptiedTables", emptied).apply();
    }

    public long getDownloadTimestampSec() {
        return this.mSharedPreferences.getLong("downloadTimestampSec", 0L);
    }

    public void setDownloadTimestampSec(long timestampSec) {
        this.mSharedPreferences.edit().putLong("downloadTimestampSec", timestampSec).apply();
    }

    public int getDownloadOffset() {
        return this.mSharedPreferences.getInt("downloadOffset", 0);
    }

    public void setDownloadOffset(int offset) {
        this.mSharedPreferences.edit().putInt("downloadOffset", offset).apply();
    }

    public int getVersion() {
        return this.mSharedPreferences.getInt("version", 0);
    }

    public void setVersion(int version) {
        this.mSharedPreferences.edit().putInt("version", version).apply();
    }

    public int getUpdatePeriodSec() {
        int i = Gservices.getInt(this.mContext.getContentResolver(), "music_top_charts_icing_update_period_seconds", -1);
        if (i == -1) {
            return ConfigUtils.getTopChartsIcingUpdatePeriodSeconds();
        }
        return i;
    }

    public int getMaxSize() {
        return ConfigUtils.getTopChartsIcingMaxSize();
    }

    public int getPageSize() {
        return ConfigUtils.getTopChartsIcingPageSize();
    }
}
