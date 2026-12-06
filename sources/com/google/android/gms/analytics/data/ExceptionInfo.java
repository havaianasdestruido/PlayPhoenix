package com.google.android.gms.analytics.data;

import android.text.TextUtils;
import com.google.android.gms.analytics.zzf;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class ExceptionInfo extends zzf<ExceptionInfo> {
    public String mDescription;
    public boolean mFatal;

    public String getDescription() {
        return this.mDescription;
    }

    public boolean isFatal() {
        return this.mFatal;
    }

    @Override // com.google.android.gms.analytics.zzf
    /* renamed from: mergeTo */
    public void zzb(ExceptionInfo exceptionInfo) {
        if (!TextUtils.isEmpty(this.mDescription)) {
            exceptionInfo.setDescription(this.mDescription);
        }
        boolean z = this.mFatal;
        if (z) {
            exceptionInfo.setFatal(z);
        }
    }

    public void setDescription(String str) {
        this.mDescription = str;
    }

    public void setFatal(boolean z) {
        this.mFatal = z;
    }

    public String toString() {
        HashMap hashMap = new HashMap();
        hashMap.put("description", this.mDescription);
        hashMap.put("fatal", Boolean.valueOf(this.mFatal));
        return zzk(hashMap);
    }
}
