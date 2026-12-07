package com.google.android.gms.auth.api;

import android.os.Bundle;
import com.google.android.gms.common.api.Api;

/* loaded from: classes.dex */
public class AuthProxyOptions implements Api.ApiOptions.Optional {
    private Bundle zzals = null;

    public Bundle getAuthenticationOptions() {
        return new Bundle(this.zzals);
    }
}
