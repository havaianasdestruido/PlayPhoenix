package com.google.android.music.wear;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.common.api.GoogleApiClient;

/* loaded from: classes2.dex */
public final class GmsUtils {
    public static GoogleApiClient.Builder newClientBuilderWithErrorNotification(final Context context) {
        GoogleApiClient.Builder builder = new GoogleApiClient.Builder(context);
        builder.addOnConnectionFailedListener(new GoogleApiClient.OnConnectionFailedListener() { // from class: com.google.android.music.wear.GmsUtils.1
            @Override // com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener
            public void onConnectionFailed(ConnectionResult result) {
                GmsUtils.handleConnectionFailureWithNotification(context, result);
            }
        });
        return builder;
    }

    public static void handleConnectionFailureWithNotification(Context context, ConnectionResult result) {
        String valueOf = String.valueOf(result);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 40);
        sb.append("Failed to connect to Google API client: ");
        sb.append(valueOf);
        Log.e("GmsUtils", sb.toString());
        if (GooglePlayServicesUtil.isUserRecoverableError(result.getErrorCode())) {
            GooglePlayServicesUtil.showErrorNotification(result.getErrorCode(), context);
        }
    }
}
