package com.google.android.libraries.bind.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.google.android.libraries.bind.data.Bound;
import com.google.android.libraries.bind.data.BoundHelper;
import com.google.android.libraries.bind.data.Data;

/* loaded from: classes.dex */
public class BoundFrameLayout extends FrameLayout implements Bound {
    private final BoundHelper boundHelper;

    public BoundFrameLayout(Context context) {
        this(context, null);
    }

    public BoundFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BoundFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.boundHelper = makeBoundHelper(context, attributeSet);
    }

    protected BoundHelper getBoundHelper() {
        return this.boundHelper;
    }

    protected BoundHelper makeBoundHelper(Context context, AttributeSet attributeSet) {
        return new BoundHelper(context, attributeSet, this);
    }

    @Override // com.google.android.libraries.bind.data.Bound
    public void updateBoundData(Data data) {
        this.boundHelper.updateBoundData(data);
    }
}
