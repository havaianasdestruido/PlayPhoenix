package com.google.android.gms.iid;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.common.util.zzx;
import java.io.File;
import java.io.IOException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;

/* loaded from: classes.dex */
public class zzc {
    SharedPreferences zzbBb;
    Context zzqm;

    public zzc(Context context) {
        this(context, "com.google.android.gms.appid");
    }

    public zzc(Context context, String str) {
        this.zzqm = context;
        this.zzbBb = context.getSharedPreferences(str, 0);
        String valueOf = String.valueOf(str);
        String valueOf2 = String.valueOf("-no-backup");
        zzeG(valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf));
    }

    private void zzeG(String str) {
        File file = new File(zzx.getNoBackupFilesDir(this.zzqm), str);
        if (file.exists()) {
            return;
        }
        try {
            if (!file.createNewFile() || isEmpty()) {
                return;
            }
            Log.i("InstanceID/Store", "App restored, clearing state");
            InstanceIDListenerService.zza(this.zzqm, this);
        } catch (IOException e) {
            if (Log.isLoggable("InstanceID/Store", 3)) {
                String valueOf = String.valueOf(e.getMessage());
                Log.d("InstanceID/Store", valueOf.length() != 0 ? "Error creating file in no backup dir: ".concat(valueOf) : new String("Error creating file in no backup dir: "));
            }
        }
    }

    private String zzf(String str, String str2, String str3) {
        String valueOf = String.valueOf("|T|");
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(valueOf).length() + String.valueOf(str2).length() + String.valueOf(str3).length());
        sb.append(str);
        sb.append(valueOf);
        sb.append(str2);
        sb.append("|");
        sb.append(str3);
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized String get(String str) {
        return this.zzbBb.getString(str, null);
    }

    synchronized String get(String str, String str2) {
        SharedPreferences sharedPreferences;
        StringBuilder sb;
        sharedPreferences = this.zzbBb;
        String valueOf = String.valueOf("|S|");
        sb = new StringBuilder(String.valueOf(str).length() + String.valueOf(valueOf).length() + String.valueOf(str2).length());
        sb.append(str);
        sb.append(valueOf);
        sb.append(str2);
        return sharedPreferences.getString(sb.toString(), null);
    }

    public boolean isEmpty() {
        return this.zzbBb.getAll().isEmpty();
    }

    public synchronized void zzJV() {
        this.zzbBb.edit().clear().commit();
    }

    synchronized void zza(SharedPreferences.Editor editor, String str, String str2, String str3) {
        String valueOf = String.valueOf("|S|");
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + String.valueOf(valueOf).length() + String.valueOf(str2).length());
        sb.append(str);
        sb.append(valueOf);
        sb.append(str2);
        editor.putString(sb.toString(), str3);
    }

    public synchronized void zza(String str, String str2, String str3, String str4, String str5) {
        String zzf = zzf(str, str2, str3);
        SharedPreferences.Editor edit = this.zzbBb.edit();
        edit.putString(zzf, str4);
        edit.putString("appVersion", str5);
        edit.putString("lastToken", Long.toString(System.currentTimeMillis() / 1000));
        edit.commit();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized KeyPair zze(String str, long j) {
        KeyPair zzJO;
        zzJO = zza.zzJO();
        SharedPreferences.Editor edit = this.zzbBb.edit();
        zza(edit, str, "|P|", InstanceID.zzB(zzJO.getPublic().getEncoded()));
        zza(edit, str, "|K|", InstanceID.zzB(zzJO.getPrivate().getEncoded()));
        zza(edit, str, "cre", Long.toString(j));
        edit.commit();
        return zzJO;
    }

    public synchronized void zzeH(String str) {
        SharedPreferences.Editor edit = this.zzbBb.edit();
        for (String str2 : this.zzbBb.getAll().keySet()) {
            if (str2.startsWith(str)) {
                edit.remove(str2);
            }
        }
        edit.commit();
    }

    public KeyPair zzeI(String str) {
        return zzeL(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void zzeJ(String str) {
        zzeH(String.valueOf(str).concat("|"));
    }

    public void zzeK(String str) {
        zzeH(String.valueOf(str).concat("|T|"));
    }

    KeyPair zzeL(String str) {
        String str2 = get(str, "|P|");
        String str3 = get(str, "|K|");
        if (str2 != null && str3 != null) {
            try {
                byte[] decode = Base64.decode(str2, 8);
                byte[] decode2 = Base64.decode(str3, 8);
                KeyFactory keyFactory = KeyFactory.getInstance("RSA");
                return new KeyPair(keyFactory.generatePublic(new X509EncodedKeySpec(decode)), keyFactory.generatePrivate(new PKCS8EncodedKeySpec(decode2)));
            } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
                String valueOf = String.valueOf(e);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 19);
                sb.append("Invalid key stored ");
                sb.append(valueOf);
                Log.w("InstanceID/Store", sb.toString());
                InstanceIDListenerService.zza(this.zzqm, this);
            }
        }
        return null;
    }

    public synchronized String zzg(String str, String str2, String str3) {
        return this.zzbBb.getString(zzf(str, str2, str3), null);
    }
}
