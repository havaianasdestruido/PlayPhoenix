package com.google.android.gms.ads.doubleclick;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.Correlator;
import com.google.android.gms.ads.VideoController;
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.internal.zzfi;
import com.google.android.gms.internal.zzqa;

/* loaded from: classes.dex */
public final class PublisherAdView extends ViewGroup {
    private final zzfi zzrQ;

    public PublisherAdView(Context context) {
        super(context);
        this.zzrQ = new zzfi(this);
    }

    public PublisherAdView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.zzrQ = new zzfi(this, attributeSet, true);
    }

    public PublisherAdView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.zzrQ = new zzfi(this, attributeSet, true);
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

    public AdSize[] getAdSizes() {
        return this.zzrQ.getAdSizes();
    }

    public String getAdUnitId() {
        return this.zzrQ.getAdUnitId();
    }

    public AppEventListener getAppEventListener() {
        return this.zzrQ.getAppEventListener();
    }

    public String getMediationAdapterClassName() {
        return this.zzrQ.getMediationAdapterClassName();
    }

    public OnCustomRenderedAdLoadedListener getOnCustomRenderedAdLoadedListener() {
        return this.zzrQ.getOnCustomRenderedAdLoadedListener();
    }

    public VideoController getVideoController() {
        return this.zzrQ.getVideoController();
    }

    public VideoOptions getVideoOptions() {
        return this.zzrQ.getVideoOptions();
    }

    public void loadAd(PublisherAdRequest publisherAdRequest) {
        this.zzrQ.zza(publisherAdRequest.zzbA());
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
    }

    public void setAdSizes(AdSize... adSizeArr) {
        if (adSizeArr == null || adSizeArr.length < 1) {
            throw new IllegalArgumentException("The supported ad sizes must contain at least one valid ad size.");
        }
        this.zzrQ.zza(adSizeArr);
    }

    public void setAdUnitId(String str) {
        this.zzrQ.setAdUnitId(str);
    }

    public void setAppEventListener(AppEventListener appEventListener) {
        this.zzrQ.setAppEventListener(appEventListener);
    }

    public void setCorrelator(Correlator correlator) {
        this.zzrQ.setCorrelator(correlator);
    }

    public void setManualImpressionsEnabled(boolean z) {
        this.zzrQ.setManualImpressionsEnabled(z);
    }

    public void setOnCustomRenderedAdLoadedListener(OnCustomRenderedAdLoadedListener onCustomRenderedAdLoadedListener) {
        this.zzrQ.setOnCustomRenderedAdLoadedListener(onCustomRenderedAdLoadedListener);
    }

    public void setVideoOptions(VideoOptions videoOptions) {
        this.zzrQ.setVideoOptions(videoOptions);
    }
}
