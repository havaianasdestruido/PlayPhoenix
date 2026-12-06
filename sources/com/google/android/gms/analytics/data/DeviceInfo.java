package com.google.android.gms.analytics.data;

import android.text.TextUtils;
import com.google.android.gms.analytics.zzf;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class DeviceInfo extends zzf<DeviceInfo> {
    public int mScreenColors;
    public int mScreenHeight;
    public int mScreenWidth;
    public int mViewportHeight;
    public int mViewportWidth;
    private String zzacN;

    public String getLanguage() {
        return this.zzacN;
    }

    public int getScreenColors() {
        return this.mScreenColors;
    }

    public int getScreenHeight() {
        return this.mScreenHeight;
    }

    public int getScreenWidth() {
        return this.mScreenWidth;
    }

    public int getViewportHeight() {
        return this.mViewportHeight;
    }

    public int getViewportWidth() {
        return this.mViewportWidth;
    }

    @Override // com.google.android.gms.analytics.zzf
    /* renamed from: mergeTo */
    public void zzb(DeviceInfo deviceInfo) {
        int i = this.mScreenColors;
        if (i != 0) {
            deviceInfo.setScreenColors(i);
        }
        int i2 = this.mScreenWidth;
        if (i2 != 0) {
            deviceInfo.setScreenWidth(i2);
        }
        int i3 = this.mScreenHeight;
        if (i3 != 0) {
            deviceInfo.setScreenHeight(i3);
        }
        int i4 = this.mViewportWidth;
        if (i4 != 0) {
            deviceInfo.setViewportWidth(i4);
        }
        int i5 = this.mViewportHeight;
        if (i5 != 0) {
            deviceInfo.setViewportHeight(i5);
        }
        if (TextUtils.isEmpty(this.zzacN)) {
            return;
        }
        deviceInfo.setLanguage(this.zzacN);
    }

    public void setLanguage(String str) {
        this.zzacN = str;
    }

    public void setScreenColors(int i) {
        this.mScreenColors = i;
    }

    public void setScreenHeight(int i) {
        this.mScreenHeight = i;
    }

    public void setScreenWidth(int i) {
        this.mScreenWidth = i;
    }

    public void setViewportHeight(int i) {
        this.mViewportHeight = i;
    }

    public void setViewportWidth(int i) {
        this.mViewportWidth = i;
    }

    public String toString() {
        HashMap hashMap = new HashMap();
        hashMap.put("language", this.zzacN);
        hashMap.put("screenColors", Integer.valueOf(this.mScreenColors));
        hashMap.put("screenWidth", Integer.valueOf(this.mScreenWidth));
        hashMap.put("screenHeight", Integer.valueOf(this.mScreenHeight));
        hashMap.put("viewportWidth", Integer.valueOf(this.mViewportWidth));
        hashMap.put("viewportHeight", Integer.valueOf(this.mViewportHeight));
        return zzk(hashMap);
    }
}
