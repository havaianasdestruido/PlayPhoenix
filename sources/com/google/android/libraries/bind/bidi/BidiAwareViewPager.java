package com.google.android.libraries.bind.bidi;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import androidx.viewpager.widget.ViewPagerShim;

/* loaded from: classes.dex */
public class BidiAwareViewPager extends ViewPagerShim {
    public BidiAwareViewPager(Context context) {
        super(context);
    }

    public BidiAwareViewPager(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public boolean isRtl() {
        return Build.VERSION.SDK_INT >= 18 && getLayoutDirection() == 1;
    }

    public int getCurrentLogicalItem() {
        return BidiPagingHelper.getLogicalPosition(getAdapter(), super.getCurrentItem());
    }

    public int getCurrentVisualItem() {
        return super.getCurrentItem();
    }

    public void setCurrentLogicalItem(int logicalItem) {
        setCurrentItem(BidiPagingHelper.getVisualPosition(getAdapter(), logicalItem));
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int layoutDirection) {
        super.onRtlPropertiesChanged(layoutDirection);
        int currentLogicalItem = getCurrentLogicalItem();
        if (getAdapter() instanceof BidiAwarePagerAdapter) {
            ((BidiAwarePagerAdapter) getAdapter()).setRtl(layoutDirection == 1);
        }
        setCurrentLogicalItem(currentLogicalItem);
    }
}
