package com.google.android.gms.analytics.internal;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.analytics.GoogleAnalytics;
import com.google.android.gms.common.util.Clock;

/* loaded from: classes.dex */
public class zzc {
    private final zzf zzadx;

    /* JADX INFO: Access modifiers changed from: protected */
    public zzc(zzf zzfVar) {
        com.google.android.gms.common.internal.zzac.zzC(zzfVar);
        this.zzadx = zzfVar;
    }

    private void zza(int i, String str, Object obj, Object obj2, Object obj3) {
        zzf zzfVar = this.zzadx;
        zzaf zznD = zzfVar != null ? zzfVar.zznD() : null;
        if (zznD != null) {
            zznD.zza(i, str, obj, obj2, obj3);
            return;
        }
        String str2 = G.loggingTag.get();
        if (Log.isLoggable(str2, i)) {
            Log.println(i, str2, zzc(str, obj, obj2, obj3));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static String zzc(String str, Object obj, Object obj2, Object obj3) {
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String zzl = zzl(obj);
        String zzl2 = zzl(obj2);
        String zzl3 = zzl(obj3);
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            str2 = ": ";
        }
        if (!TextUtils.isEmpty(zzl)) {
            sb.append(str2);
            sb.append(zzl);
            str2 = ", ";
        }
        if (!TextUtils.isEmpty(zzl2)) {
            sb.append(str2);
            sb.append(zzl2);
            str2 = ", ";
        }
        if (!TextUtils.isEmpty(zzl3)) {
            sb.append(str2);
            sb.append(zzl3);
        }
        return sb.toString();
    }

    private static String zzl(Object obj) {
        return obj == null ? "" : obj instanceof String ? (String) obj : obj instanceof Boolean ? obj == Boolean.TRUE ? "true" : "false" : obj instanceof Throwable ? ((Throwable) obj).toString() : obj.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Context getContext() {
        return this.zzadx.getContext();
    }

    public void zza(String str, Object obj) {
        zza(2, str, obj, null, null);
    }

    public void zza(String str, Object obj, Object obj2) {
        zza(2, str, obj, obj2, null);
    }

    public void zza(String str, Object obj, Object obj2, Object obj3) {
        zza(3, str, obj, obj2, obj3);
    }

    public void zzb(String str, Object obj) {
        zza(3, str, obj, null, null);
    }

    public void zzb(String str, Object obj, Object obj2) {
        zza(3, str, obj, obj2, null);
    }

    public void zzb(String str, Object obj, Object obj2, Object obj3) {
        zza(5, str, obj, obj2, obj3);
    }

    public void zzbr(String str) {
        zza(2, str, null, null, null);
    }

    public void zzbs(String str) {
        zza(3, str, null, null, null);
    }

    public void zzbt(String str) {
        zza(4, str, null, null, null);
    }

    public void zzbu(String str) {
        zza(5, str, null, null, null);
    }

    public void zzbv(String str) {
        zza(6, str, null, null, null);
    }

    public void zzc(String str, Object obj) {
        zza(4, str, obj, null, null);
    }

    public void zzc(String str, Object obj, Object obj2) {
        zza(5, str, obj, obj2, null);
    }

    public void zzd(String str, Object obj) {
        zza(5, str, obj, null, null);
    }

    public void zzd(String str, Object obj, Object obj2) {
        zza(6, str, obj, obj2, null);
    }

    public void zze(String str, Object obj) {
        zza(6, str, obj, null, null);
    }

    public boolean zzkN() {
        return Log.isLoggable(G.loggingTag.get(), 2);
    }

    public GoogleAnalytics zzmA() {
        return this.zzadx.zznE();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public zzb zzmF() {
        return this.zzadx.zzmF();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public zzap zzmG() {
        return this.zzadx.zzmG();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void zzmW() {
        this.zzadx.zzmW();
    }

    public zzf zznp() {
        return this.zzadx;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Clock zznq() {
        return this.zzadx.zznq();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public zzaf zznr() {
        return this.zzadx.zznr();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public zzs zzns() {
        return this.zzadx.zzns();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public com.google.android.gms.analytics.zzh zznt() {
        return this.zzadx.zznt();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public zzw zznu() {
        return this.zzadx.zznu();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public zzai zznv() {
        return this.zzadx.zznv();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public zzn zznw() {
        return this.zzadx.zznH();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public zza zznx() {
        return this.zzadx.zznG();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public zzk zzny() {
        return this.zzadx.zzny();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public zzv zznz() {
        return this.zzadx.zznz();
    }
}
