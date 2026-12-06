package com.google.android.gms.iid;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

/* loaded from: classes.dex */
public class InstanceIDListenerService extends com.google.firebase.iid.zzb {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(Context context, zzc zzcVar) {
        zzcVar.zzJV();
        Intent intent = new Intent("com.google.android.gms.iid.InstanceID");
        intent.putExtra("CMD", "RST");
        intent.setClassName(context, "com.google.android.gms.gcm.GcmReceiver");
        context.sendBroadcast(intent);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zzbF(Context context) {
        Intent intent = new Intent("com.google.android.gms.iid.InstanceID");
        intent.putExtra("CMD", "SYNC");
        intent.setClassName(context, "com.google.android.gms.gcm.GcmReceiver");
        context.sendBroadcast(intent);
    }

    @Override // com.google.firebase.iid.zzb
    public void handleIntent(Intent intent) {
        if ("com.google.android.gms.iid.InstanceID".equals(intent.getAction())) {
            Bundle bundle = null;
            String stringExtra = intent.getStringExtra("subtype");
            if (stringExtra != null) {
                bundle = new Bundle();
                bundle.putString("subtype", stringExtra);
            }
            InstanceID instanceID = InstanceID.getInstance(this, bundle);
            String stringExtra2 = intent.getStringExtra("CMD");
            if (Log.isLoggable("InstanceID", 3)) {
                StringBuilder sb = new StringBuilder(String.valueOf(stringExtra).length() + 34 + String.valueOf(stringExtra2).length());
                sb.append("Service command. subtype:");
                sb.append(stringExtra);
                sb.append(" command:");
                sb.append(stringExtra2);
                Log.d("InstanceID", sb.toString());
            }
            if ("gcm.googleapis.com/refresh".equals(intent.getStringExtra("from"))) {
                instanceID.zzJR().zzeK(stringExtra);
                zzaO(false);
                return;
            }
            if ("RST".equals(stringExtra2)) {
                instanceID.zzJQ();
            } else if (!"RST_FULL".equals(stringExtra2)) {
                if (!"SYNC".equals(stringExtra2)) {
                    "PING".equals(stringExtra2);
                    return;
                }
                instanceID.zzJR().zzeK(stringExtra);
                zzaO(false);
                return;
            } else if (instanceID.zzJR().isEmpty()) {
                return;
            } else {
                instanceID.zzJR().zzJV();
            }
            zzaO(true);
        }
    }

    public void onTokenRefresh() {
    }

    public void zzaO(boolean z) {
        onTokenRefresh();
    }
}
