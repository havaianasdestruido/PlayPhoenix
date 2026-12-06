package com.google.android.gms.internal;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.http.AndroidHttpClient;
import android.os.Build;
import java.io.File;

/* loaded from: classes.dex */
public class zzad {
    public static zzm zza(Context context) {
        return zza(context, null);
    }

    public static zzm zza(Context context, zzz zzzVar) {
        String str;
        File file = new File(context.getCacheDir(), "volley");
        try {
            String packageName = context.getPackageName();
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            str = packageName + "/" + packageInfo.versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            str = "volley/0";
        }
        if (zzzVar == null) {
            zzzVar = Build.VERSION.SDK_INT >= 9 ? new zzaa() : new zzx(AndroidHttpClient.newInstance(str));
        }
        zzm zzmVar = new zzm(new zzw(file), new zzu(zzzVar));
        zzmVar.start();
        return zzmVar;
    }
}
