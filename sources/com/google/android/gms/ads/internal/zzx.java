package com.google.android.gms.ads.internal;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.RemoteException;
import android.support.v4.util.SimpleArrayMap;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ViewSwitcher;
import com.google.android.gms.ads.internal.config.Flags;
import com.google.android.gms.internal.zzaw;
import com.google.android.gms.internal.zzej;
import com.google.android.gms.internal.zzeo;
import com.google.android.gms.internal.zzer;
import com.google.android.gms.internal.zzes;
import com.google.android.gms.internal.zzey;
import com.google.android.gms.internal.zzfa;
import com.google.android.gms.internal.zzff;
import com.google.android.gms.internal.zzfw;
import com.google.android.gms.internal.zzgk;
import com.google.android.gms.internal.zzgx;
import com.google.android.gms.internal.zzhk;
import com.google.android.gms.internal.zzhl;
import com.google.android.gms.internal.zzhm;
import com.google.android.gms.internal.zzhn;
import com.google.android.gms.internal.zzkz;
import com.google.android.gms.internal.zzld;
import com.google.android.gms.internal.zzlz;
import com.google.android.gms.internal.zznr;
import com.google.android.gms.internal.zzow;
import com.google.android.gms.internal.zzox;
import com.google.android.gms.internal.zzpc;
import com.google.android.gms.internal.zzpe;
import com.google.android.gms.internal.zzpf;
import com.google.android.gms.internal.zzpl;
import com.google.android.gms.internal.zzpm;
import com.google.android.gms.internal.zzpu;
import com.google.android.gms.internal.zzpy;
import com.google.android.gms.internal.zzqc;
import com.google.android.gms.internal.zzqr;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;

@zzlz
/* loaded from: classes.dex */
public final class zzx implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener {
    public final Context zzqm;
    boolean zzud;
    final String zzvD;
    public String zzvE;
    final zzaw zzvF;
    public final zzqc zzvG;
    zza zzvH;
    public zzpe zzvI;
    public zzpl zzvJ;
    public zzej zzvK;
    public zzow zzvL;
    public zzow.zza zzvM;
    public zzox zzvN;
    zzer zzvO;
    zzes zzvP;
    zzey zzvQ;
    zzfa zzvR;
    zzkz zzvS;
    zzld zzvT;
    zzhk zzvU;
    zzhl zzvV;
    SimpleArrayMap<String, zzhm> zzvW;
    SimpleArrayMap<String, zzhn> zzvX;
    zzgx zzvY;
    zzfw zzvZ;
    zzff zzwa;
    zzgk zzwb;
    zznr zzwc;
    List<String> zzwd;
    com.google.android.gms.ads.internal.purchase.zzk zzwe;
    public zzpc zzwf;
    View zzwg;
    public int zzwh;
    boolean zzwi;
    private HashSet<zzox> zzwj;
    private int zzwk;
    private int zzwl;
    private zzpu zzwm;
    private boolean zzwn;
    private boolean zzwo;
    private boolean zzwp;

    /* loaded from: classes.dex */
    public static class zza extends ViewSwitcher {
        private final zzpm zzwq;
        private final zzpy zzwr;
        private boolean zzws;

        public zza(Context context, String str, String str2, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener onScrollChangedListener) {
            super(context);
            zzpm zzpmVar = new zzpm(context);
            this.zzwq = zzpmVar;
            zzpmVar.setAdUnitId(str);
            this.zzwq.zzaZ(str2);
            this.zzws = true;
            if (context instanceof Activity) {
                this.zzwr = new zzpy((Activity) context, this, onGlobalLayoutListener, onScrollChangedListener);
            } else {
                this.zzwr = new zzpy(null, this, onGlobalLayoutListener, onScrollChangedListener);
            }
            this.zzwr.zzlj();
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onAttachedToWindow() {
            super.onAttachedToWindow();
            zzpy zzpyVar = this.zzwr;
            if (zzpyVar != null) {
                zzpyVar.onAttachedToWindow();
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            zzpy zzpyVar = this.zzwr;
            if (zzpyVar != null) {
                zzpyVar.onDetachedFromWindow();
            }
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (this.zzws) {
                this.zzwq.zzf(motionEvent);
                return false;
            }
            return false;
        }

        @Override // android.widget.ViewAnimator, android.view.ViewGroup
        public void removeAllViews() {
            ArrayList<zzqr> arrayList = new ArrayList();
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                if (childAt != null && (childAt instanceof zzqr)) {
                    arrayList.add((zzqr) childAt);
                }
            }
            super.removeAllViews();
            for (zzqr zzqrVar : arrayList) {
                zzqrVar.destroy();
            }
        }

        public void zzdD() {
            zzpf.v("Disable position monitoring on adFrame.");
            zzpy zzpyVar = this.zzwr;
            if (zzpyVar != null) {
                zzpyVar.zzlk();
            }
        }

        public zzpm zzdH() {
            return this.zzwq;
        }

        public void zzdI() {
            zzpf.v("Enable debug gesture detector on adFrame.");
            this.zzws = true;
        }

        public void zzdJ() {
            zzpf.v("Disable debug gesture detector on adFrame.");
            this.zzws = false;
        }
    }

    public zzx(Context context, zzej zzejVar, String str, zzqc zzqcVar) {
        this(context, zzejVar, str, zzqcVar, null);
    }

    zzx(Context context, zzej zzejVar, String str, zzqc zzqcVar, zzaw zzawVar) {
        this.zzwf = null;
        this.zzwg = null;
        this.zzwh = 0;
        this.zzwi = false;
        this.zzud = false;
        this.zzwj = null;
        this.zzwk = -1;
        this.zzwl = -1;
        this.zzwn = true;
        this.zzwo = true;
        this.zzwp = false;
        Flags.initialize(context);
        if (zzw.zzdb().zzkp() != null) {
            List<String> zzfC = Flags.zzfC();
            if (zzqcVar.zzYE != 0) {
                zzfC.add(Integer.toString(zzqcVar.zzYE));
            }
            zzw.zzdb().zzkp().zzc(zzfC);
        }
        this.zzvD = UUID.randomUUID().toString();
        if (zzejVar.zzzS || zzejVar.zzzU) {
            this.zzvH = null;
        } else {
            zza zzaVar = new zza(context, str, zzqcVar.zzaZ, this, this);
            this.zzvH = zzaVar;
            zzaVar.setMinimumWidth(zzejVar.widthPixels);
            this.zzvH.setMinimumHeight(zzejVar.heightPixels);
            this.zzvH.setVisibility(4);
        }
        this.zzvK = zzejVar;
        this.zzvE = str;
        this.zzqm = context;
        this.zzvG = zzqcVar;
        this.zzvF = zzawVar == null ? new zzaw(new zzj(this)) : zzawVar;
        this.zzwm = new zzpu(200L);
        this.zzvX = new SimpleArrayMap<>();
    }

    private void zzdE() {
        View findViewById;
        zza zzaVar = this.zzvH;
        if (zzaVar == null || (findViewById = zzaVar.getRootView().findViewById(16908290)) == null) {
            return;
        }
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        this.zzvH.getGlobalVisibleRect(rect);
        findViewById.getGlobalVisibleRect(rect2);
        if (rect.top != rect2.top) {
            this.zzwn = false;
        }
        if (rect.bottom != rect2.bottom) {
            this.zzwo = false;
        }
    }

    private void zzh(boolean z) {
        zzow zzowVar;
        if (this.zzvH == null || (zzowVar = this.zzvL) == null || zzowVar.zzNu == null || this.zzvL.zzNu.zzlA() == null) {
            return;
        }
        if (!z || this.zzwm.tryAcquire()) {
            if (this.zzvL.zzNu.zzlA().zzdO()) {
                int[] iArr = new int[2];
                this.zzvH.getLocationOnScreen(iArr);
                int zzc = zzeo.zzfd().zzc(this.zzqm, iArr[0]);
                int zzc2 = zzeo.zzfd().zzc(this.zzqm, iArr[1]);
                if (zzc != this.zzwk || zzc2 != this.zzwl) {
                    this.zzwk = zzc;
                    this.zzwl = zzc2;
                    this.zzvL.zzNu.zzlA().zza(this.zzwk, this.zzwl, !z);
                }
            }
            zzdE();
        }
    }

    public void destroy() {
        zzdD();
        this.zzvP = null;
        this.zzvQ = null;
        this.zzvT = null;
        this.zzvS = null;
        this.zzwb = null;
        this.zzvR = null;
        zzi(false);
        zza zzaVar = this.zzvH;
        if (zzaVar != null) {
            zzaVar.removeAllViews();
        }
        zzdy();
        zzdA();
        this.zzvL = null;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        zzh(false);
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public void onScrollChanged() {
        zzh(true);
        this.zzwp = true;
    }

    public void zza(HashSet<zzox> hashSet) {
        this.zzwj = hashSet;
    }

    public void zzdA() {
        zzow zzowVar = this.zzvL;
        if (zzowVar == null || zzowVar.zzKY == null) {
            return;
        }
        try {
            this.zzvL.zzKY.destroy();
        } catch (RemoteException e) {
            zzpf.w("Could not destroy mediation adapter.");
        }
    }

    public boolean zzdB() {
        return this.zzwh == 0;
    }

    public boolean zzdC() {
        return this.zzwh == 1;
    }

    public void zzdD() {
        zza zzaVar = this.zzvH;
        if (zzaVar != null) {
            zzaVar.zzdD();
        }
    }

    public String zzdF() {
        return (this.zzwn && this.zzwo) ? "" : this.zzwn ? this.zzwp ? "top-scrollable" : "top-locked" : this.zzwo ? this.zzwp ? "bottom-scrollable" : "bottom-locked" : "";
    }

    public void zzdG() {
        zzox zzoxVar = this.zzvN;
        if (zzoxVar == null) {
            return;
        }
        zzow zzowVar = this.zzvL;
        if (zzowVar != null) {
            zzoxVar.zzr(zzowVar.zzVO);
            this.zzvN.zzs(this.zzvL.zzVP);
            this.zzvN.zzE(this.zzvL.zzRZ);
        }
        this.zzvN.zzD(this.zzvK.zzzS);
    }

    public HashSet<zzox> zzdx() {
        return this.zzwj;
    }

    public void zzdy() {
        zzow zzowVar = this.zzvL;
        if (zzowVar == null || zzowVar.zzNu == null) {
            return;
        }
        this.zzvL.zzNu.destroy();
    }

    public void zzdz() {
        zzow zzowVar = this.zzvL;
        if (zzowVar == null || zzowVar.zzNu == null) {
            return;
        }
        this.zzvL.zzNu.stopLoading();
    }

    public void zzi(boolean z) {
        if (this.zzwh == 0) {
            zzdz();
        }
        zzpe zzpeVar = this.zzvI;
        if (zzpeVar != null) {
            zzpeVar.cancel();
        }
        zzpl zzplVar = this.zzvJ;
        if (zzplVar != null) {
            zzplVar.cancel();
        }
        if (z) {
            this.zzvL = null;
        }
    }
}
