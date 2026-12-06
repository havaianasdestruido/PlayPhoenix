package com.google.android.gms.internal;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.browser.customtabs.CustomTabsServiceConnection;
import androidx.browser.customtabs.CustomTabsSession;
import java.util.List;

@zzlz
/* loaded from: classes.dex */
public class zzgm implements zzcgq {
    private CustomTabsSession zzFM;
    private CustomTabsClient zzFN;
    private CustomTabsServiceConnection zzFO;
    private zza zzFP;

    /* loaded from: classes.dex */
    public interface zza {
        void zzfS();

        void zzfT();
    }

    public static boolean zzo(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            return false;
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://www.example.com"));
        ResolveInfo resolveActivity = packageManager.resolveActivity(intent, 0);
        List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
        if (queryIntentActivities != null && resolveActivity != null) {
            for (int i = 0; i < queryIntentActivities.size(); i++) {
                if (resolveActivity.activityInfo.name.equals(queryIntentActivities.get(i).activityInfo.name)) {
                    return resolveActivity.activityInfo.packageName.equals(zzcgo.zzcK(context));
                }
            }
        }
        return false;
    }

    public boolean mayLaunchUrl(Uri uri, Bundle bundle, List<Bundle> list) {
        CustomTabsSession zzfQ;
        if (this.zzFN == null || (zzfQ = zzfQ()) == null) {
            return false;
        }
        return zzfQ.mayLaunchUrl(uri, bundle, list);
    }

    @Override // com.google.android.gms.internal.zzcgq
    public void zza(CustomTabsClient customTabsClient) {
        this.zzFN = customTabsClient;
        customTabsClient.warmup(0L);
        zza zzaVar = this.zzFP;
        if (zzaVar != null) {
            zzaVar.zzfS();
        }
    }

    public void zza(zza zzaVar) {
        this.zzFP = zzaVar;
    }

    public void zzd(Activity activity) {
        CustomTabsServiceConnection customTabsServiceConnection = this.zzFO;
        if (customTabsServiceConnection == null) {
            return;
        }
        activity.unbindService(customTabsServiceConnection);
        this.zzFN = null;
        this.zzFM = null;
        this.zzFO = null;
    }

    public void zze(Activity activity) {
        String zzcK;
        if (this.zzFN == null && (zzcK = zzcgo.zzcK(activity)) != null) {
            zzcgp zzcgpVar = new zzcgp(this);
            this.zzFO = zzcgpVar;
            CustomTabsClient.bindCustomTabsService(activity, zzcK, zzcgpVar);
        }
    }

    public CustomTabsSession zzfQ() {
        CustomTabsClient customTabsClient = this.zzFN;
        if (customTabsClient == null) {
            this.zzFM = null;
        } else if (this.zzFM == null) {
            this.zzFM = customTabsClient.newSession(null);
        }
        return this.zzFM;
    }

    @Override // com.google.android.gms.internal.zzcgq
    public void zzfR() {
        this.zzFN = null;
        this.zzFM = null;
        zza zzaVar = this.zzFP;
        if (zzaVar != null) {
            zzaVar.zzfT();
        }
    }
}
