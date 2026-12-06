package com.google.android.gms.ads;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.ads.purchase.InAppPurchaseListener;
import com.google.android.gms.internal.zzea;
import com.google.android.gms.internal.zzfi;
import com.google.android.gms.internal.zzqa;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class BaseAdView extends ViewGroup {
    protected final zzfi zzrQ;

    public BaseAdView(Context context, int i) {
        super(context);
        this.zzrQ = new zzfi(this, i);
    }

    public void destroy() {
        this.zzrQ.destroy();
    }

    public AdListener getAdListener() {
        return this.zzrQ.getAdListener();
    }

    public AdSize getAdSize() {
        return this.zzrQ.getAdSize();
    }

    public String getAdUnitId() {
        return this.zzrQ.getAdUnitId();
    }

    public InAppPurchaseListener getInAppPurchaseListener() {
        return this.zzrQ.getInAppPurchaseListener();
    }

    public String getMediationAdapterClassName() {
        return this.zzrQ.getMediationAdapterClassName();
    }

    public void loadAd(AdRequest adRequest) {
        this.zzrQ.zza(adRequest.zzbA());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View childAt = getChildAt(0);
        if (childAt == null || childAt.getVisibility() == 8) {
            return;
        }
        int measuredWidth = childAt.getMeasuredWidth();
        int measuredHeight = childAt.getMeasuredHeight();
        int i5 = ((i3 - i) - measuredWidth) / 2;
        int i6 = ((i4 - i2) - measuredHeight) / 2;
        childAt.layout(i5, i6, measuredWidth + i5, measuredHeight + i6);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        int i4 = 0;
        View childAt = getChildAt(0);
        if (childAt == null || childAt.getVisibility() == 8) {
            AdSize adSize = null;
            try {
                adSize = getAdSize();
            } catch (NullPointerException e) {
                zzqa.e("Unable to retrieve ad size.", e);
            }
            if (adSize != null) {
                Context context = getContext();
                int widthInPixels = adSize.getWidthInPixels(context);
                i3 = adSize.getHeightInPixels(context);
                i4 = widthInPixels;
            } else {
                i3 = 0;
            }
        } else {
            measureChild(childAt, i, i2);
            i4 = childAt.getMeasuredWidth();
            i3 = childAt.getMeasuredHeight();
        }
        setMeasuredDimension(View.resolveSize(Math.max(i4, getSuggestedMinimumWidth()), i), View.resolveSize(Math.max(i3, getSuggestedMinimumHeight()), i2));
    }

    public void pause() {
        this.zzrQ.pause();
    }

    public void resume() {
        this.zzrQ.resume();
    }

    public void setAdListener(AdListener adListener) {
        this.zzrQ.setAdListener(adListener);
        if (adListener != null && (adListener instanceof zzea)) {
            this.zzrQ.zza((zzea) adListener);
        } else if (adListener == null) {
            this.zzrQ.zza((zzea) null);
        }
    }

    public void setAdSize(AdSize adSize) {
        this.zzrQ.setAdSizes(adSize);
    }

    public void setAdUnitId(String str) {
        this.zzrQ.setAdUnitId(str);
    }

    public void setInAppPurchaseListener(InAppPurchaseListener inAppPurchaseListener) {
        this.zzrQ.setInAppPurchaseListener(inAppPurchaseListener);
    }
}
