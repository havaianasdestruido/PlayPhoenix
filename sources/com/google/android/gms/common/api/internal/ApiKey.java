package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Api.ApiOptions;
import com.google.android.gms.common.internal.Objects;

/* loaded from: classes.dex */
public final class ApiKey<O extends Api.ApiOptions> {
    private final Api<O> mApi;
    private final O mApiOptions;
    private final String mAttributionTag;
    private final int mHashCode;
    private final boolean mIsUnique = false;

    private ApiKey(Api<O> api, O o, String str) {
        this.mApi = api;
        this.mApiOptions = o;
        this.mAttributionTag = str;
        this.mHashCode = Objects.hashCode(api, o, str);
    }

    public static <O extends Api.ApiOptions> ApiKey<O> getSharedApiKey(Api<O> api, O o, String str) {
        return new ApiKey<>(api, o, str);
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj instanceof ApiKey) {
            ApiKey apiKey = (ApiKey) obj;
            return !this.mIsUnique && !apiKey.mIsUnique && Objects.equal(this.mApi, apiKey.mApi) && Objects.equal(this.mApiOptions, apiKey.mApiOptions) && Objects.equal(this.mAttributionTag, apiKey.mAttributionTag);
        }
        return false;
    }

    public String getApiName() {
        return this.mApi.getName();
    }

    public int hashCode() {
        return this.mHashCode;
    }
}
