package com.google.android.gms.internal;

import android.os.Bundle;
import android.view.View;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.zzgv;
import com.google.android.gms.internal.zzhg;
import com.google.android.music.cloudclient.TrackJson;
import java.util.List;

@zzlz
/* loaded from: classes.dex */
public class zzgr extends zzhg.zza implements zzgv.zzb {
    private Bundle mExtras;
    private String zzGe;
    private List<zzgp> zzGf;
    private String zzGg;
    private String zzGi;
    private zzgn zzGm;
    private zzfd zzGn;
    private View zzGo;
    private zzgv zzGp;
    private zzha zzGq;
    private String zzGr;
    private Object zzrU = new Object();

    public zzgr(String str, List list, String str2, zzha zzhaVar, String str3, String str4, zzgn zzgnVar, Bundle bundle, zzfd zzfdVar, View view) {
        this.zzGe = str;
        this.zzGf = list;
        this.zzGg = str2;
        this.zzGq = zzhaVar;
        this.zzGi = str3;
        this.zzGr = str4;
        this.zzGm = zzgnVar;
        this.mExtras = bundle;
        this.zzGn = zzfdVar;
        this.zzGo = view;
    }

    @Override // com.google.android.gms.internal.zzhg
    public void destroy() {
        this.zzGe = null;
        this.zzGf = null;
        this.zzGg = null;
        this.zzGq = null;
        this.zzGi = null;
        this.zzGr = null;
        this.zzGm = null;
        this.mExtras = null;
        this.zzrU = null;
        this.zzGp = null;
        this.zzGn = null;
        this.zzGo = null;
    }

    @Override // com.google.android.gms.internal.zzhg
    public String getAdvertiser() {
        return this.zzGr;
    }

    @Override // com.google.android.gms.internal.zzhg
    public String getBody() {
        return this.zzGg;
    }

    @Override // com.google.android.gms.internal.zzhg
    public String getCallToAction() {
        return this.zzGi;
    }

    @Override // com.google.android.gms.internal.zzgv.zza
    public String getCustomTemplateId() {
        return "";
    }

    @Override // com.google.android.gms.internal.zzhg
    public Bundle getExtras() {
        return this.mExtras;
    }

    @Override // com.google.android.gms.internal.zzhg
    public String getHeadline() {
        return this.zzGe;
    }

    @Override // com.google.android.gms.internal.zzhg, com.google.android.gms.internal.zzgv.zzb
    public List getImages() {
        return this.zzGf;
    }

    @Override // com.google.android.gms.internal.zzgv.zza
    public void zzb(zzgv zzgvVar) {
        synchronized (this.zzrU) {
            this.zzGp = zzgvVar;
        }
    }

    @Override // com.google.android.gms.internal.zzhg
    public zzfd zzbQ() {
        return this.zzGn;
    }

    @Override // com.google.android.gms.internal.zzhg
    public IObjectWrapper zzga() {
        return com.google.android.gms.dynamic.zzd.zzJ(this.zzGp);
    }

    @Override // com.google.android.gms.internal.zzgv.zza
    public String zzgb() {
        return TrackJson.MEDIA_TYPE_TRACK;
    }

    @Override // com.google.android.gms.internal.zzgv.zza
    public zzgn zzgc() {
        return this.zzGm;
    }

    @Override // com.google.android.gms.internal.zzgv.zza
    public View zzgd() {
        return this.zzGo;
    }

    @Override // com.google.android.gms.internal.zzhg
    public zzha zzge() {
        return this.zzGq;
    }
}
