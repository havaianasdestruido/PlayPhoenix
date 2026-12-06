package com.google.android.gms.iid;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Looper;
import android.util.Base64;
import android.util.Log;
import java.io.IOException;
import java.security.KeyPair;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class InstanceID {
    static Map<String, InstanceID> zzbAD = new HashMap();
    private static zzc zzbAE;
    private static Rpc zzbAF;
    static String zzbAJ;
    Context mContext;
    KeyPair zzbAG;
    String zzbAH;
    long zzbAI;

    protected InstanceID(Context context, String str, Bundle bundle) {
        this.zzbAH = "";
        this.mContext = context.getApplicationContext();
        this.zzbAH = str;
    }

    public static InstanceID getInstance(Context context) {
        return getInstance(context, null);
    }

    public static synchronized InstanceID getInstance(Context context, Bundle bundle) {
        InstanceID instanceID;
        synchronized (InstanceID.class) {
            String string = bundle == null ? "" : bundle.getString("subtype");
            if (string == null) {
                string = "";
            }
            Context applicationContext = context.getApplicationContext();
            if (zzbAE == null) {
                zzbAE = new zzc(applicationContext);
                zzbAF = new Rpc(applicationContext);
            }
            zzbAJ = Integer.toString(zzbD(applicationContext));
            instanceID = zzbAD.get(string);
            if (instanceID == null) {
                instanceID = new InstanceID(applicationContext, string, bundle);
                zzbAD.put(string, instanceID);
            }
        }
        return instanceID;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String zzB(byte[] bArr) {
        return Base64.encodeToString(bArr, 11);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String zza(KeyPair keyPair) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA1").digest(keyPair.getPublic().getEncoded());
            digest[0] = (byte) (((digest[0] & 15) + 112) & 255);
            return Base64.encodeToString(digest, 0, 8, 11);
        } catch (NoSuchAlgorithmException e) {
            Log.w("InstanceID", "Unexpected error, device missing required alghorithms");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzbD(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            String valueOf = String.valueOf(e);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 38);
            sb.append("Never happens: can't find own package ");
            sb.append(valueOf);
            Log.w("InstanceID", sb.toString());
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String zzbE(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            String valueOf = String.valueOf(e);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 38);
            sb.append("Never happens: can't find own package ");
            sb.append(valueOf);
            Log.w("InstanceID", sb.toString());
            return null;
        }
    }

    public String getToken(String str, String str2, Bundle bundle) throws IOException {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            String zzg = zzJS() ? null : zzbAE.zzg(this.zzbAH, str, str2);
            if (zzg != null) {
                return zzg;
            }
            if (bundle == null) {
                bundle = new Bundle();
            }
            boolean z = bundle.getString("ttl") == null;
            if ("jwt".equals(bundle.getString("type"))) {
                z = false;
            }
            String zzb = zzb(str, str2, bundle);
            if (zzb != null && z) {
                zzbAE.zza(this.zzbAH, str, str2, zzb, zzbAJ);
            }
            return zzb;
        }
        throw new IOException("MAIN_THREAD");
    }

    KeyPair zzJP() {
        if (this.zzbAG == null) {
            this.zzbAG = zzbAE.zzeI(this.zzbAH);
        }
        if (this.zzbAG == null) {
            long currentTimeMillis = System.currentTimeMillis();
            this.zzbAI = currentTimeMillis;
            this.zzbAG = zzbAE.zze(this.zzbAH, currentTimeMillis);
        }
        return this.zzbAG;
    }

    public void zzJQ() {
        this.zzbAI = 0L;
        zzbAE.zzeJ(this.zzbAH);
        this.zzbAG = null;
    }

    public zzc zzJR() {
        return zzbAE;
    }

    boolean zzJS() {
        String str;
        String str2 = zzbAE.get("appVersion");
        if (str2 == null || !str2.equals(zzbAJ) || (str = zzbAE.get("lastToken")) == null) {
            return true;
        }
        return (System.currentTimeMillis() / 1000) - Long.valueOf(Long.parseLong(str)).longValue() > 604800;
    }

    public String zzb(String str, String str2, Bundle bundle) throws IOException {
        if (str2 != null) {
            bundle.putString("scope", str2);
        }
        bundle.putString("sender", str);
        String str3 = "".equals(this.zzbAH) ? str : this.zzbAH;
        if (!bundle.containsKey("legacy.register")) {
            bundle.putString("subscription", str);
            bundle.putString("subtype", str3);
            bundle.putString("X-subscription", str);
            bundle.putString("X-subtype", str3);
        }
        return zzbAF.zzz(zzbAF.zza(bundle, zzJP()));
    }
}
