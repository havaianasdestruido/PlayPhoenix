package com.google.android.gms.analytics.data;

import android.text.TextUtils;
import com.google.android.gms.analytics.zzf;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SocialInfo extends zzf<SocialInfo> {
    public String mAction;
    public String mNetwork;
    public String mTarget;

    public String getAction() {
        return this.mAction;
    }

    public String getNetwork() {
        return this.mNetwork;
    }

    public String getTarget() {
        return this.mTarget;
    }

    @Override // com.google.android.gms.analytics.zzf
    /* renamed from: mergeTo */
    public void zzb(SocialInfo socialInfo) {
        if (!TextUtils.isEmpty(this.mNetwork)) {
            socialInfo.setNetwork(this.mNetwork);
        }
        if (!TextUtils.isEmpty(this.mAction)) {
            socialInfo.setAction(this.mAction);
        }
        if (TextUtils.isEmpty(this.mTarget)) {
            return;
        }
        socialInfo.setTarget(this.mTarget);
    }

    public void setAction(String str) {
        this.mAction = str;
    }

    public void setNetwork(String str) {
        this.mNetwork = str;
    }

    public void setTarget(String str) {
        this.mTarget = str;
    }

    public String toString() {
        HashMap hashMap = new HashMap();
        hashMap.put("network", this.mNetwork);
        hashMap.put("action", this.mAction);
        hashMap.put("target", this.mTarget);
        return zzk(hashMap);
    }
}
