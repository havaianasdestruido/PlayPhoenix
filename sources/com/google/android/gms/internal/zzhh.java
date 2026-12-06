package com.google.android.gms.internal;

import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.ads.VideoController;
import com.google.android.gms.ads.formats.NativeAd;
import com.google.android.gms.ads.formats.NativeContentAd;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.zzha;
import java.util.ArrayList;
import java.util.List;

@zzlz
/* loaded from: classes.dex */
public class zzhh extends NativeContentAd {
    private final zzhg zzHj;
    private final zzhb zzHk;
    private final List<NativeAd.Image> zzHh = new ArrayList();
    private final VideoController zzAE = new VideoController();

    public zzhh(zzhg zzhgVar) {
        this.zzHj = zzhgVar;
        try {
            List<Object> images = zzhgVar.getImages();
            if (images != null) {
                for (Object obj : images) {
                    zzha zzf = zzf(obj);
                    if (zzf != null) {
                        this.zzHh.add(new zzhb(zzf));
                    }
                }
            }
        } catch (RemoteException e) {
            zzqa.e("Failed to get image.", e);
        }
        zzhb zzhbVar = null;
        try {
            zzha zzge = this.zzHj.zzge();
            if (zzge != null) {
                zzhbVar = new zzhb(zzge);
            }
        } catch (RemoteException e2) {
            zzqa.e("Failed to get icon.", e2);
        }
        this.zzHk = zzhbVar;
    }

    @Override // com.google.android.gms.ads.formats.NativeContentAd
    public CharSequence getAdvertiser() {
        try {
            return this.zzHj.getAdvertiser();
        } catch (RemoteException e) {
            zzqa.e("Failed to get attribution.", e);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.NativeContentAd
    public CharSequence getBody() {
        try {
            return this.zzHj.getBody();
        } catch (RemoteException e) {
            zzqa.e("Failed to get body.", e);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.NativeContentAd
    public CharSequence getCallToAction() {
        try {
            return this.zzHj.getCallToAction();
        } catch (RemoteException e) {
            zzqa.e("Failed to get call to action.", e);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.NativeContentAd
    public CharSequence getHeadline() {
        try {
            return this.zzHj.getHeadline();
        } catch (RemoteException e) {
            zzqa.e("Failed to get headline.", e);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.NativeContentAd
    public List<NativeAd.Image> getImages() {
        return this.zzHh;
    }

    @Override // com.google.android.gms.ads.formats.NativeContentAd
    public NativeAd.Image getLogo() {
        return this.zzHk;
    }

    @Override // com.google.android.gms.ads.formats.NativeContentAd
    public VideoController getVideoController() {
        try {
            if (this.zzHj.zzbQ() != null) {
                this.zzAE.zza(this.zzHj.zzbQ());
            }
        } catch (RemoteException e) {
            zzqa.e("Exception occurred while getting video controller", e);
        }
        return this.zzAE;
    }

    zzha zzf(Object obj) {
        if (obj instanceof IBinder) {
            return zzha.zza.zzB((IBinder) obj);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.ads.formats.NativeAd
    /* renamed from: zzga */
    public IObjectWrapper zzbE() {
        try {
            return this.zzHj.zzga();
        } catch (RemoteException e) {
            zzqa.e("Failed to retrieve native ad engine.", e);
            return null;
        }
    }
}
