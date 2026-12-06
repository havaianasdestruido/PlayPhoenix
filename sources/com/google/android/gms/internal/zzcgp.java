package com.google.android.gms.internal;

import android.content.ComponentName;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.browser.customtabs.CustomTabsServiceConnection;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class zzcgp extends CustomTabsServiceConnection {
    private WeakReference<zzcgq> HL;

    public zzcgp(zzcgq zzcgqVar) {
        this.HL = new WeakReference<>(zzcgqVar);
    }

    @Override // androidx.browser.customtabs.CustomTabsServiceConnection
    public void onCustomTabsServiceConnected(ComponentName componentName, CustomTabsClient customTabsClient) {
        zzcgq zzcgqVar = this.HL.get();
        if (zzcgqVar != null) {
            zzcgqVar.zza(customTabsClient);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        zzcgq zzcgqVar = this.HL.get();
        if (zzcgqVar != null) {
            zzcgqVar.zzfR();
        }
    }
}
