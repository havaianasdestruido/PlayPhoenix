package com.google.android.gms.ads.internal.overlay;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.config.Flags;
import com.google.android.gms.internal.zzlz;
import com.google.android.gms.internal.zzpf;

@zzlz
/* loaded from: classes.dex */
public class zza {
    public boolean zza(Context context, Intent intent, zzq zzqVar) {
        try {
            String valueOf = String.valueOf(intent.toURI());
            zzpf.v(valueOf.length() != 0 ? "Launching an intent: ".concat(valueOf) : new String("Launching an intent: "));
            com.google.android.gms.ads.internal.zzw.zzcX().zzb(context, intent);
            if (zzqVar != null) {
                zzqVar.zzbO();
                return true;
            }
            return true;
        } catch (ActivityNotFoundException e) {
            zzpf.w(e.getMessage());
            return false;
        }
    }

    public boolean zza(Context context, zzc zzcVar, zzq zzqVar) {
        String str;
        int i = 0;
        if (zzcVar == null) {
            str = "No intent data for launcher overlay.";
        } else {
            Flags.initialize(context);
            if (zzcVar.intent != null) {
                return zza(context, zzcVar.intent, zzqVar);
            }
            Intent intent = new Intent();
            if (!TextUtils.isEmpty(zzcVar.url)) {
                if (TextUtils.isEmpty(zzcVar.mimeType)) {
                    intent.setData(Uri.parse(zzcVar.url));
                } else {
                    intent.setDataAndType(Uri.parse(zzcVar.url), zzcVar.mimeType);
                }
                intent.setAction("android.intent.action.VIEW");
                if (!TextUtils.isEmpty(zzcVar.packageName)) {
                    intent.setPackage(zzcVar.packageName);
                }
                if (!TextUtils.isEmpty(zzcVar.zzMu)) {
                    String[] split = zzcVar.zzMu.split("/", 2);
                    if (split.length < 2) {
                        String valueOf = String.valueOf(zzcVar.zzMu);
                        zzpf.w(valueOf.length() != 0 ? "Could not parse component name from open GMSG: ".concat(valueOf) : new String("Could not parse component name from open GMSG: "));
                        return false;
                    }
                    intent.setClassName(split[0], split[1]);
                }
                String str2 = zzcVar.zzMv;
                if (!TextUtils.isEmpty(str2)) {
                    try {
                        i = Integer.parseInt(str2);
                    } catch (NumberFormatException e) {
                        zzpf.w("Could not parse intent flags.");
                    }
                    intent.addFlags(i);
                }
                if (Flags.disableChromeCustomTabs.get().booleanValue()) {
                    intent.addFlags(268435456);
                    intent.putExtra("android.support.customtabs.extra.user_opt_out", true);
                }
                return zza(context, intent, zzqVar);
            }
            str = "Open GMSG did not contain a URL.";
        }
        zzpf.w(str);
        return false;
    }
}
