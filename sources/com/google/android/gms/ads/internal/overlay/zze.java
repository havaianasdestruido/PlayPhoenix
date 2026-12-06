package com.google.android.gms.ads.internal.overlay;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebChromeClient;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.google.android.gms.ads.internal.config.Flags;
import com.google.android.gms.ads.internal.overlay.zzp;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.zzku;
import com.google.android.gms.internal.zzlz;
import com.google.android.gms.internal.zzpe;
import com.google.android.gms.internal.zzpf;
import com.google.android.gms.internal.zzpj;
import com.google.android.gms.internal.zzpm;
import com.google.android.gms.internal.zzqr;
import java.util.Collections;
import java.util.Map;

@zzlz
/* loaded from: classes.dex */
public class zze extends zzku.zza implements zzv {
    static final int zzMS = Color.argb(0, 0, 0, 0);
    private final Activity mActivity;
    zzqr zzIh;
    AdOverlayInfoParcel zzMT;
    zzc zzMU;
    zzp zzMV;
    FrameLayout zzMX;
    WebChromeClient.CustomViewCallback zzMY;
    zzb zzNb;
    private Runnable zzNg;
    private boolean zzNh;
    private boolean zzNi;
    boolean zzMW = false;
    boolean zzMZ = false;
    boolean zzNa = false;
    boolean zzNc = false;
    int zzNd = 0;
    private final Object zzNf = new Object();
    private boolean zzNj = false;
    private boolean zzNk = false;
    private boolean zzNl = true;
    zzm zzNe = new zzt();

    /* JADX INFO: Access modifiers changed from: private */
    @zzlz
    /* loaded from: classes.dex */
    public static final class zza extends Exception {
        public zza(String str) {
            super(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @zzlz
    /* loaded from: classes.dex */
    public static class zzb extends RelativeLayout {
        boolean zzNn;
        zzpm zzwq;

        public zzb(Context context, String str, String str2) {
            super(context);
            zzpm zzpmVar = new zzpm(context, str);
            this.zzwq = zzpmVar;
            zzpmVar.zzaZ(str2);
        }

        void disable() {
            this.zzNn = true;
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (this.zzNn) {
                return false;
            }
            this.zzwq.zzf(motionEvent);
            return false;
        }
    }

    @zzlz
    /* loaded from: classes.dex */
    public static class zzc {
        public final int index;
        public final ViewGroup parent;
        public final ViewGroup.LayoutParams zzNo;
        public final Context zzqm;

        public zzc(zzqr zzqrVar) throws zza {
            this.zzNo = zzqrVar.getLayoutParams();
            ViewParent parent = zzqrVar.getParent();
            this.zzqm = zzqrVar.zzlx();
            if (parent == null || !(parent instanceof ViewGroup)) {
                throw new zza("Could not get the parent of the WebView for an overlay.");
            }
            ViewGroup viewGroup = (ViewGroup) parent;
            this.parent = viewGroup;
            this.index = viewGroup.indexOfChild(zzqrVar.getView());
            this.parent.removeView(zzqrVar.getView());
            zzqrVar.zzK(true);
        }
    }

    @zzlz
    /* loaded from: classes.dex */
    private class zzd extends zzpe {
        private zzd() {
        }

        @Override // com.google.android.gms.internal.zzpe
        public void onStop() {
        }

        @Override // com.google.android.gms.internal.zzpe
        public void zzcz() {
            Bitmap zza = com.google.android.gms.ads.internal.zzw.zzds().zza(Integer.valueOf(zze.this.zzMT.zzND.zzui));
            if (zza != null) {
                final Drawable zza2 = com.google.android.gms.ads.internal.zzw.zzcZ().zza(zze.this.mActivity, zza, zze.this.zzMT.zzND.zzug, zze.this.zzMT.zzND.zzuh);
                zzpj.zzXk.post(new Runnable() { // from class: com.google.android.gms.ads.internal.overlay.zze.zzd.1
                    @Override // java.lang.Runnable
                    public void run() {
                        zze.this.mActivity.getWindow().setBackgroundDrawable(zza2);
                    }
                });
            }
        }
    }

    public zze(Activity activity) {
        this.mActivity = activity;
    }

    public void close() {
        this.zzNd = 2;
        this.mActivity.finish();
    }

    @Override // com.google.android.gms.internal.zzku
    public void onActivityResult(int i, int i2, Intent intent) {
    }

    @Override // com.google.android.gms.internal.zzku
    public void onBackPressed() {
        this.zzNd = 0;
    }

    @Override // com.google.android.gms.internal.zzku
    public void onCreate(Bundle bundle) {
        Activity activity;
        this.mActivity.requestWindowFeature(1);
        this.zzMZ = bundle != null ? bundle.getBoolean("com.google.android.gms.ads.internal.overlay.hasResumed", false) : false;
        try {
            AdOverlayInfoParcel zzb2 = AdOverlayInfoParcel.zzb(this.mActivity.getIntent());
            this.zzMT = zzb2;
            if (zzb2 == null) {
                throw new zza("Could not get info for ad overlay.");
            }
            if (zzb2.zzvG.zzYF > 7500000) {
                this.zzNd = 3;
            }
            if (this.mActivity.getIntent() != null) {
                this.zzNl = this.mActivity.getIntent().getBooleanExtra("shouldCallOnOverlayOpened", true);
            }
            if (this.zzMT.zzND != null) {
                this.zzNa = this.zzMT.zzND.zzud;
            } else {
                this.zzNa = false;
            }
            if (Flags.zzEf.get().booleanValue() && this.zzNa && this.zzMT.zzND.zzui != -1) {
                new zzd().zziV();
            }
            if (bundle == null) {
                if (this.zzMT.zzNt != null && this.zzNl) {
                    this.zzMT.zzNt.zzbZ();
                }
                if (this.zzMT.zzNA != 1 && this.zzMT.zzNs != null) {
                    this.zzMT.zzNs.onAdClicked();
                }
            }
            zzb zzbVar = new zzb(this.mActivity, this.zzMT.zzNC, this.zzMT.zzvG.zzaZ);
            this.zzNb = zzbVar;
            zzbVar.setId(1000);
            int i = this.zzMT.zzNA;
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        zzA(true);
                        return;
                    } else if (i != 4) {
                        throw new zza("Could not determine ad overlay type.");
                    } else {
                        if (this.zzMZ) {
                            this.zzNd = 3;
                            activity = this.mActivity;
                        } else if (com.google.android.gms.ads.internal.zzw.zzcU().zza(this.mActivity, this.zzMT.zzNr, this.zzMT.zzNz)) {
                            return;
                        } else {
                            this.zzNd = 3;
                            activity = this.mActivity;
                        }
                        activity.finish();
                        return;
                    }
                }
                this.zzMU = new zzc(this.zzMT.zzNu);
            }
            zzA(false);
        } catch (zza e) {
            zzpf.w(e.getMessage());
            this.zzNd = 3;
            this.mActivity.finish();
        }
    }

    @Override // com.google.android.gms.internal.zzku
    public void onDestroy() {
        zzqr zzqrVar = this.zzIh;
        if (zzqrVar != null) {
            this.zzNb.removeView(zzqrVar.getView());
        }
        zzhQ();
    }

    @Override // com.google.android.gms.internal.zzku
    public void onPause() {
        zzhM();
        if (this.zzMT.zzNt != null) {
            this.zzMT.zzNt.onPause();
        }
        if (!Flags.zzFk.get().booleanValue() && this.zzIh != null && (!this.mActivity.isFinishing() || this.zzMU == null)) {
            com.google.android.gms.ads.internal.zzw.zzcZ().zzl(this.zzIh);
        }
        zzhQ();
    }

    @Override // com.google.android.gms.internal.zzku
    public void onRestart() {
    }

    @Override // com.google.android.gms.internal.zzku
    public void onResume() {
        AdOverlayInfoParcel adOverlayInfoParcel = this.zzMT;
        if (adOverlayInfoParcel != null && adOverlayInfoParcel.zzNA == 4) {
            if (this.zzMZ) {
                this.zzNd = 3;
                this.mActivity.finish();
            } else {
                this.zzMZ = true;
            }
        }
        if (this.zzMT.zzNt != null) {
            this.zzMT.zzNt.onResume();
        }
        if (Flags.zzFk.get().booleanValue()) {
            return;
        }
        zzqr zzqrVar = this.zzIh;
        if (zzqrVar == null || zzqrVar.isDestroyed()) {
            zzpf.w("The webview does not exist. Ignoring action.");
        } else {
            com.google.android.gms.ads.internal.zzw.zzcZ().zzm(this.zzIh);
        }
    }

    @Override // com.google.android.gms.internal.zzku
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putBoolean("com.google.android.gms.ads.internal.overlay.hasResumed", this.zzMZ);
    }

    @Override // com.google.android.gms.internal.zzku
    public void onStart() {
        if (Flags.zzFk.get().booleanValue()) {
            zzqr zzqrVar = this.zzIh;
            if (zzqrVar == null || zzqrVar.isDestroyed()) {
                zzpf.w("The webview does not exist. Ignoring action.");
            } else {
                com.google.android.gms.ads.internal.zzw.zzcZ().zzm(this.zzIh);
            }
        }
    }

    @Override // com.google.android.gms.internal.zzku
    public void onStop() {
        if (Flags.zzFk.get().booleanValue() && this.zzIh != null && (!this.mActivity.isFinishing() || this.zzMU == null)) {
            com.google.android.gms.ads.internal.zzw.zzcZ().zzl(this.zzIh);
        }
        zzhQ();
    }

    public void setRequestedOrientation(int i) {
        this.mActivity.setRequestedOrientation(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0089, code lost:
        if (r16.mActivity.getResources().getConfiguration().orientation == 1) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008b, code lost:
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x008c, code lost:
        r16.zzNc = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00aa, code lost:
        if (r16.mActivity.getResources().getConfiguration().orientation == 2) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void zzA(boolean r17) throws com.google.android.gms.ads.internal.overlay.zze.zza {
        /*
            Method dump skipped, instructions count: 519
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.internal.overlay.zze.zzA(boolean):void");
    }

    protected void zzQ(int i) {
        this.zzIh.zzQ(i);
    }

    public void zza(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        FrameLayout frameLayout = new FrameLayout(this.mActivity);
        this.zzMX = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        this.zzMX.addView(view, -1, -1);
        this.mActivity.setContentView(this.zzMX);
        zzbz();
        this.zzMY = customViewCallback;
        this.zzMW = true;
    }

    public void zza(boolean z, boolean z2) {
        zzp zzpVar = this.zzMV;
        if (zzpVar != null) {
            zzpVar.zza(z, z2);
        }
    }

    @Override // com.google.android.gms.internal.zzku
    public void zzbz() {
        this.zzNi = true;
    }

    public void zzg(zzqr zzqrVar, Map<String, String> map) {
    }

    public void zzhM() {
        AdOverlayInfoParcel adOverlayInfoParcel = this.zzMT;
        if (adOverlayInfoParcel != null && this.zzMW) {
            setRequestedOrientation(adOverlayInfoParcel.orientation);
        }
        if (this.zzMX != null) {
            this.mActivity.setContentView(this.zzNb);
            zzbz();
            this.zzMX.removeAllViews();
            this.zzMX = null;
        }
        WebChromeClient.CustomViewCallback customViewCallback = this.zzMY;
        if (customViewCallback != null) {
            customViewCallback.onCustomViewHidden();
            this.zzMY = null;
        }
        this.zzMW = false;
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzv
    public void zzhN() {
        this.zzNd = 1;
        this.mActivity.finish();
    }

    @Override // com.google.android.gms.internal.zzku
    public boolean zzhO() {
        this.zzNd = 0;
        zzqr zzqrVar = this.zzIh;
        if (zzqrVar == null) {
            return true;
        }
        boolean zzlG = zzqrVar.zzlG();
        if (!zzlG) {
            this.zzIh.zza("onbackblocked", Collections.emptyMap());
        }
        return zzlG;
    }

    public void zzhP() {
        this.zzNb.removeView(this.zzMV);
        zzz(true);
    }

    protected void zzhQ() {
        if (!this.mActivity.isFinishing() || this.zzNj) {
            return;
        }
        this.zzNj = true;
        if (this.zzIh != null) {
            zzQ(this.zzNd);
            synchronized (this.zzNf) {
                if (!this.zzNh && this.zzIh.zzlM()) {
                    this.zzNg = new Runnable() { // from class: com.google.android.gms.ads.internal.overlay.zze.2
                        @Override // java.lang.Runnable
                        public void run() {
                            zze.this.zzhR();
                        }
                    };
                    zzpj.zzXk.postDelayed(this.zzNg, Flags.zzDl.get().longValue());
                    return;
                }
            }
        }
        zzhR();
    }

    void zzhR() {
        if (this.zzNk) {
            return;
        }
        this.zzNk = true;
        zzqr zzqrVar = this.zzIh;
        if (zzqrVar != null) {
            this.zzNb.removeView(zzqrVar.getView());
            zzc zzcVar = this.zzMU;
            if (zzcVar != null) {
                this.zzIh.setContext(zzcVar.zzqm);
                this.zzIh.zzK(false);
                this.zzMU.parent.addView(this.zzIh.getView(), this.zzMU.index, this.zzMU.zzNo);
                this.zzMU = null;
            } else if (this.mActivity.getApplicationContext() != null) {
                this.zzIh.setContext(this.mActivity.getApplicationContext());
            }
            this.zzIh = null;
        }
        AdOverlayInfoParcel adOverlayInfoParcel = this.zzMT;
        if (adOverlayInfoParcel == null || adOverlayInfoParcel.zzNt == null) {
            return;
        }
        this.zzMT.zzNt.zzbY();
    }

    public void zzhS() {
        if (this.zzNc) {
            this.zzNc = false;
            zzhT();
        }
    }

    protected void zzhT() {
        this.zzIh.zzhT();
    }

    public void zzhU() {
        this.zzNb.disable();
    }

    public void zzhV() {
        synchronized (this.zzNf) {
            this.zzNh = true;
            if (this.zzNg != null) {
                zzpj.zzXk.removeCallbacks(this.zzNg);
                zzpj.zzXk.post(this.zzNg);
            }
        }
    }

    @Override // com.google.android.gms.internal.zzku
    public void zzo(IObjectWrapper iObjectWrapper) {
        if (Flags.zzFj.get().booleanValue() && com.google.android.gms.common.util.zzt.isAtLeastN()) {
            if (com.google.android.gms.ads.internal.zzw.zzcX().zza(this.mActivity, (Configuration) com.google.android.gms.dynamic.zzd.zzI(iObjectWrapper))) {
                this.mActivity.getWindow().addFlags(1024);
                this.mActivity.getWindow().clearFlags(2048);
                return;
            }
            this.mActivity.getWindow().addFlags(2048);
            this.mActivity.getWindow().clearFlags(1024);
        }
    }

    public void zzz(boolean z) {
        int intValue = Flags.zzFl.get().intValue();
        zzp.zza zzaVar = new zzp.zza();
        zzaVar.size = 50;
        zzaVar.paddingLeft = z ? intValue : 0;
        zzaVar.paddingRight = z ? 0 : intValue;
        zzaVar.paddingTop = 0;
        zzaVar.paddingBottom = intValue;
        this.zzMV = new zzp(this.mActivity, zzaVar, this);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(10);
        layoutParams.addRule(z ? 11 : 9);
        this.zzMV.zza(z, this.zzMT.zzNx);
        this.zzNb.addView(this.zzMV, layoutParams);
    }
}
