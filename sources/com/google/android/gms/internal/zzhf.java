package com.google.android.gms.internal;

import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.ads.VideoController;
import com.google.android.gms.ads.formats.NativeAd;
import com.google.android.gms.ads.formats.NativeAppInstallAd;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.zzha;
import java.util.ArrayList;
import java.util.List;

@zzlz
/* loaded from: classes.dex */
public class zzhf extends NativeAppInstallAd {
    private final zzhe zzHg;
    private final zzhb zzHi;
    private final List<NativeAd.Image> zzHh = new ArrayList();
    private final VideoController zzAE = new VideoController();

    public zzhf(zzhe zzheVar) {
        this.zzHg = zzheVar;
        try {
            List<Object> images = zzheVar.getImages();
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
            zzha zzfZ = this.zzHg.zzfZ();
            if (zzfZ != null) {
                zzhbVar = new zzhb(zzfZ);
            }
        } catch (RemoteException e2) {
            zzqa.e("Failed to get icon.", e2);
        }
        this.zzHi = zzhbVar;
    }

    @Override // com.google.android.gms.ads.formats.NativeAppInstallAd
    public CharSequence getBody() {
        try {
            return this.zzHg.getBody();
        } catch (RemoteException e) {
            zzqa.e("Failed to get body.", e);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.NativeAppInstallAd
    public CharSequence getCallToAction() {
        try {
            return this.zzHg.getCallToAction();
        } catch (RemoteException e) {
            zzqa.e("Failed to get call to action.", e);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.NativeAppInstallAd
    public CharSequence getHeadline() {
        try {
            return this.zzHg.getHeadline();
        } catch (RemoteException e) {
            zzqa.e("Failed to get headline.", e);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.NativeAppInstallAd
    public NativeAd.Image getIcon() {
        return this.zzHi;
    }

    @Override // com.google.android.gms.ads.formats.NativeAppInstallAd
    public List<NativeAd.Image> getImages() {
        return this.zzHh;
    }

    @Override // com.google.android.gms.ads.formats.NativeAppInstallAd
    public CharSequence getPrice() {
        try {
            return this.zzHg.getPrice();
        } catch (RemoteException e) {
            zzqa.e("Failed to get price.", e);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.NativeAppInstallAd
    public Double getStarRating() {
        try {
            double starRating = this.zzHg.getStarRating();
            if (starRating == -1.0d) {
                return null;
            }
            return Double.valueOf(starRating);
        } catch (RemoteException e) {
            zzqa.e("Failed to get star rating.", e);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.NativeAppInstallAd
    public CharSequence getStore() {
        try {
            return this.zzHg.getStore();
        } catch (RemoteException e) {
            zzqa.e("Failed to get store", e);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.formats.NativeAppInstallAd
    public VideoController getVideoController() {
        try {
            if (this.zzHg.zzbQ() != null) {
                this.zzAE.zza(this.zzHg.zzbQ());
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
            return this.zzHg.zzga();
        } catch (RemoteException e) {
            zzqa.e("Failed to retrieve native ad engine.", e);
            return null;
        }
    }
}
