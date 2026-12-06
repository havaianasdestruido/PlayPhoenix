package com.google.android.music.provider.utils;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;

/* loaded from: classes2.dex */
public class CallUtils {
    private Context mContext;

    public CallUtils(Context context) {
        this.mContext = context;
    }

    public boolean callWithBooleanReturnValue(Uri uri, String method, Bundle arguments) {
        return getBooleanReturnValue(this.mContext.getContentResolver().call(uri, method, (String) null, arguments));
    }

    public Bundle newBooleanReturnValue(boolean value) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("return-value", value);
        return bundle;
    }

    public boolean getBooleanReturnValue(Bundle bundle) {
        return bundle.getBoolean("return-value");
    }
}
