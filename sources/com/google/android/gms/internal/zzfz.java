package com.google.android.gms.internal;

import android.content.Context;
import android.os.Build;
import com.google.android.gms.ads.internal.config.Flags;
import com.google.android.music.cloudclient.TrackJson;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Future;

@zzlz
/* loaded from: classes.dex */
public class zzfz {
    private Context mContext;
    private boolean zzFn = Flags.zzCp.get().booleanValue();
    private String zzFo = Flags.zzCq.get();
    private Map<String, String> zzFp;
    private String zzww;

    public zzfz(Context context, String str) {
        this.mContext = null;
        this.zzww = null;
        this.mContext = context;
        this.zzww = str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.zzFp = linkedHashMap;
        linkedHashMap.put("s", "gmob_sdk");
        this.zzFp.put("v", "3");
        this.zzFp.put("os", Build.VERSION.RELEASE);
        this.zzFp.put("sdk", Build.VERSION.SDK);
        this.zzFp.put("device", com.google.android.gms.ads.internal.zzw.zzcX().zzkS());
        this.zzFp.put("app", context.getApplicationContext() != null ? context.getApplicationContext().getPackageName() : context.getPackageName());
        this.zzFp.put("is_lite_sdk", com.google.android.gms.ads.internal.zzw.zzcX().zzU(context) ? TrackJson.MEDIA_TYPE_TRACK : "0");
        Future<zznd> zzA = com.google.android.gms.ads.internal.zzw.zzdg().zzA(this.mContext);
        try {
            zzA.get();
            this.zzFp.put("network_coarse", Integer.toString(zzA.get().zzUC));
            this.zzFp.put("network_fine", Integer.toString(zzA.get().zzUD));
        } catch (Exception e) {
            com.google.android.gms.ads.internal.zzw.zzdb().zza(e, "CsiConfiguration.CsiConfiguration");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Context getContext() {
        return this.mContext;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String zzdL() {
        return this.zzww;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean zzfD() {
        return this.zzFn;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String zzfE() {
        return this.zzFo;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Map<String, String> zzfF() {
        return this.zzFp;
    }
}
