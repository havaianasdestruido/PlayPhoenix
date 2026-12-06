package com.google.android.gms.analytics.data;

import android.text.TextUtils;
import com.google.android.gms.analytics.zzf;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class TimingInfo extends zzf<TimingInfo> {
    public String mCategory;
    public String mLabel;
    public long mTimeInMillis;
    public String mVariableName;

    public String getCategory() {
        return this.mCategory;
    }

    public String getLabel() {
        return this.mLabel;
    }

    public long getTimeInMillis() {
        return this.mTimeInMillis;
    }

    public String getVariableName() {
        return this.mVariableName;
    }

    @Override // com.google.android.gms.analytics.zzf
    /* renamed from: mergeTo */
    public void zzb(TimingInfo timingInfo) {
        if (!TextUtils.isEmpty(this.mVariableName)) {
            timingInfo.setVariableName(this.mVariableName);
        }
        long j = this.mTimeInMillis;
        if (j != 0) {
            timingInfo.setTimeInMillis(j);
        }
        if (!TextUtils.isEmpty(this.mCategory)) {
            timingInfo.setCategory(this.mCategory);
        }
        if (TextUtils.isEmpty(this.mLabel)) {
            return;
        }
        timingInfo.setLabel(this.mLabel);
    }

    public void setCategory(String str) {
        this.mCategory = str;
    }

    public void setLabel(String str) {
        this.mLabel = str;
    }

    public void setTimeInMillis(long j) {
        this.mTimeInMillis = j;
    }

    public void setVariableName(String str) {
        this.mVariableName = str;
    }

    public String toString() {
        HashMap hashMap = new HashMap();
        hashMap.put("variableName", this.mVariableName);
        hashMap.put("timeInMillis", Long.valueOf(this.mTimeInMillis));
        hashMap.put("category", this.mCategory);
        hashMap.put("label", this.mLabel);
        return zzk(hashMap);
    }
}
