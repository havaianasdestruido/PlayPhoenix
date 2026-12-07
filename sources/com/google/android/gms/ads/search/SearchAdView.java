package com.google.android.gms.ads.search;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.internal.zzfi;
import com.google.android.gms.internal.zzlz;
import com.google.android.gms.internal.zzqa;

@zzlz
/* loaded from: classes.dex */
public final class SearchAdView extends ViewGroup {
    public SearchAdView(android.content.Context context) { super(context); }
    public SearchAdView(android.content.Context context, android.util.AttributeSet attrs) { super(context, attrs); }
    private final zzfi zzrQ;

    public AdListener getAdListener() {
        return this.zzrQ.getAdListener();
    }

    public AdSize getAdSize() {
        return this.zzrQ.getAdSize();
    }

    public String getAdUnitId() {
        return this.zzrQ.getAdUnitId();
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

    public void setAdListener(AdListener adListener) {
        this.zzrQ.setAdListener(adListener);
    }

    public void setAdSize(AdSize adSize) {
        this.zzrQ.setAdSizes(adSize);
    }

    public void setAdUnitId(String str) {
        this.zzrQ.setAdUnitId(str);
    }
}
