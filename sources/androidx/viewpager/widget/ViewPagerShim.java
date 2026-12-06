package androidx.viewpager.widget;

import android.content.Context;
import android.util.AttributeSet;

/* loaded from: classes.dex */
public class ViewPagerShim extends ViewPager {
    public ViewPagerShim(Context context) {
        super(context);
    }

    public ViewPagerShim(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.viewpager.widget.ViewPager
    public boolean pageLeft() {
        return super.pageLeft();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.viewpager.widget.ViewPager
    public boolean pageRight() {
        return super.pageRight();
    }
}
