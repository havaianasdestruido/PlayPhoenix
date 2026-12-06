package com.google.android.gms.internal;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import com.google.android.gms.internal.zzll;
import com.google.android.gms.internal.zzow;

@zzlz
/* loaded from: classes.dex */
public class zzlo extends zzlm {
    private Object zzPO;
    private PopupWindow zzPP;
    private boolean zzPQ;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzlo(Context context, zzow.zza zzaVar, zzqr zzqrVar, zzll.zza zzaVar2) {
        super(context, zzaVar, zzqrVar, zzaVar2);
        this.zzPO = new Object();
        this.zzPQ = false;
    }

    private void zziX() {
        synchronized (this.zzPO) {
            this.zzPQ = true;
            if ((this.mContext instanceof Activity) && ((Activity) this.mContext).isDestroyed()) {
                this.zzPP = null;
            }
            if (this.zzPP != null) {
                if (this.zzPP.isShowing()) {
                    this.zzPP.dismiss();
                }
                this.zzPP = null;
            }
        }
    }

    @Override // com.google.android.gms.internal.zzlj, com.google.android.gms.internal.zzpl
    public void cancel() {
        zziX();
        super.cancel();
    }

    @Override // com.google.android.gms.internal.zzlj
    protected void zzU(int i) {
        zziX();
        super.zzU(i);
    }

    @Override // com.google.android.gms.internal.zzlm
    protected void zziW() {
        Window window = this.mContext instanceof Activity ? ((Activity) this.mContext).getWindow() : null;
        if (window == null || window.getDecorView() == null || ((Activity) this.mContext).isDestroyed()) {
            return;
        }
        FrameLayout frameLayout = new FrameLayout(this.mContext);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        frameLayout.addView(this.zzIh.getView(), -1, -1);
        synchronized (this.zzPO) {
            if (this.zzPQ) {
                return;
            }
            PopupWindow popupWindow = new PopupWindow((View) frameLayout, 1, 1, false);
            this.zzPP = popupWindow;
            popupWindow.setOutsideTouchable(true);
            this.zzPP.setClippingEnabled(false);
            zzpf.d("Displaying the 1x1 popup off the screen.");
            try {
                this.zzPP.showAtLocation(window.getDecorView(), 0, -1, -1);
            } catch (Exception e) {
                this.zzPP = null;
            }
        }
    }
}
