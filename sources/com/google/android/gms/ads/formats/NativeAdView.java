package com.google.android.gms.ads.formats;

import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.zzd;
import com.google.android.gms.internal.zzhc;
import com.google.android.gms.internal.zzqa;

/* loaded from: classes.dex */
public abstract class NativeAdView extends FrameLayout {
    public NativeAdView(android.content.Context context) { super(context); }
    public NativeAdView(android.content.Context context, android.util.AttributeSet attrs) { super(context, attrs); }
    private final FrameLayout zzsj;
    private final zzhc zzsk;

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        super.bringChildToFront(this.zzsj);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void bringChildToFront(View view) {
        super.bringChildToFront(view);
        FrameLayout frameLayout = this.zzsj;
        if (frameLayout != view) {
            super.bringChildToFront(frameLayout);
        }
    }

    public AdChoicesView getAdChoicesView() {
        View zzs = zzs("1098");
        if (zzs instanceof AdChoicesView) {
            return (AdChoicesView) zzs;
        }
        return null;
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        zzhc zzhcVar = this.zzsk;
        if (zzhcVar != null) {
            try {
                zzhcVar.zzb(zzd.zzJ(view), i);
            } catch (RemoteException e) {
                zzqa.e("Unable to call onVisibilityChanged on delegate", e);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        super.removeAllViews();
        super.addView(this.zzsj);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.zzsj == view) {
            return;
        }
        super.removeView(view);
    }

    public void setAdChoicesView(AdChoicesView adChoicesView) {
        zza("1098", adChoicesView);
    }

    public void setNativeAd(NativeAd nativeAd) {
        try {
            this.zzsk.zze((IObjectWrapper) nativeAd.zzbE());
        } catch (RemoteException e) {
            zzqa.e("Unable to call setNativeAd on delegate", e);
        }
    }

    protected void zza(String str, View view) {
        try {
            this.zzsk.zzd(str, zzd.zzJ(view));
        } catch (RemoteException e) {
            zzqa.e("Unable to call setAssetView on delegate", e);
        }
    }

    protected View zzs(String str) {
        try {
            IObjectWrapper zzT = this.zzsk.zzT(str);
            if (zzT != null) {
                return (View) zzd.zzI(zzT);
            }
            return null;
        } catch (RemoteException e) {
            zzqa.e("Unable to call getAssetView on delegate", e);
            return null;
        }
    }
}
