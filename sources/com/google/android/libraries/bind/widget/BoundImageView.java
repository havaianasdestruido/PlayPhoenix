package com.google.android.libraries.bind.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.ColorFilter;
import android.support.v7.widget.AppCompatImageView;
import android.util.AttributeSet;
import com.google.android.libraries.bind.R$styleable;
import com.google.android.libraries.bind.data.Bound;
import com.google.android.libraries.bind.data.BoundHelper;
import com.google.android.libraries.bind.data.Data;

/* loaded from: classes.dex */
public class BoundImageView extends AppCompatImageView implements Bound {
    private final Data.Key<ColorFilter> bindColorFilterKey;
    private final Data.Key<Object> bindDrawableKey;
    private final Data.Key<Object> bindImageTintListKey;
    protected BoundHelper boundHelper;
    private Integer currentDrawableRef;

    public BoundImageView(Context context) {
        this(context, null);
    }

    public BoundImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BoundImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.boundHelper = makeBoundHelper(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.BoundImageView, i, 0);
        this.bindDrawableKey = BoundHelper.getDataKey(obtainStyledAttributes, R$styleable.BoundImageView_bindDrawable);
        this.bindColorFilterKey = BoundHelper.getDataKey(obtainStyledAttributes, R$styleable.BoundImageView_bindColorFilter);
        this.bindImageTintListKey = BoundHelper.getDataKey(obtainStyledAttributes, R$styleable.BoundImageView_bindImageTintList);
        obtainStyledAttributes.recycle();
    }

    protected BoundHelper makeBoundHelper(Context context, AttributeSet attributeSet) {
        return new BoundHelper(context, attributeSet, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    @Override // com.google.android.libraries.bind.data.Bound
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void updateBoundData(com.google.android.libraries.bind.data.Data r6) {
        /*
            r5 = this;
            com.google.android.libraries.bind.data.BoundHelper r0 = r5.boundHelper
            r0.updateBoundData(r6)
            com.google.android.libraries.bind.data.Data$Key<android.graphics.ColorFilter> r0 = r5.bindColorFilterKey
            r1 = 0
            if (r0 == 0) goto L1b
            if (r6 != 0) goto Le
            r0 = r1
            goto L18
        Le:
            android.content.Context r2 = r5.getContext()
            java.lang.Object r0 = r6.get(r0, r2)
            android.graphics.ColorFilter r0 = (android.graphics.ColorFilter) r0
        L18:
            r5.setColorFilter(r0)
        L1b:
            com.google.android.libraries.bind.data.Data$Key<java.lang.Object> r0 = r5.bindImageTintListKey
            if (r0 == 0) goto L4e
            if (r6 != 0) goto L23
            r0 = r1
            goto L2b
        L23:
            android.content.Context r2 = r5.getContext()
            java.lang.Object r0 = r6.get(r0, r2)
        L2b:
            if (r0 == 0) goto L49
            boolean r2 = r0 instanceof android.content.res.ColorStateList
            if (r2 == 0) goto L32
            goto L49
        L32:
            boolean r2 = r0 instanceof java.lang.Integer
            if (r2 == 0) goto L4e
            android.content.Context r2 = r5.getContext()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r0 = androidx.core.content.ContextCompat.getColor(r2, r0)
            android.content.res.ColorStateList r0 = android.content.res.ColorStateList.valueOf(r0)
            goto L4b
        L49:
            android.content.res.ColorStateList r0 = (android.content.res.ColorStateList) r0
        L4b:
            android.support.v4.widget.ImageViewCompat.setImageTintList(r5, r0)
        L4e:
            com.google.android.libraries.bind.data.Data$Key<java.lang.Object> r0 = r5.bindDrawableKey
            if (r0 == 0) goto L9c
            if (r6 != 0) goto L56
            r6 = r1
            goto L5e
        L56:
            android.content.Context r2 = r5.getContext()
            java.lang.Object r6 = r6.get(r0, r2)
        L5e:
            boolean r0 = r6 instanceof android.graphics.drawable.Drawable
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L6b
            android.graphics.drawable.Drawable r6 = (android.graphics.drawable.Drawable) r6
            r5.currentDrawableRef = r1
            r1 = r6
        L69:
            r2 = 1
            goto L97
        L6b:
            boolean r0 = r6 instanceof java.lang.Number
            if (r0 == 0) goto L90
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            java.lang.Integer r0 = r5.currentDrawableRef
            java.lang.Integer r4 = java.lang.Integer.valueOf(r6)
            boolean r0 = com.google.android.libraries.bind.util.Util.objectsEqual(r0, r4)
            if (r0 != 0) goto L97
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            r5.currentDrawableRef = r0
            android.content.Context r0 = r5.getContext()
            android.graphics.drawable.Drawable r1 = android.support.v7.content.res.AppCompatResources.getDrawable(r0, r6)
            goto L69
        L90:
            java.lang.Integer r6 = r5.currentDrawableRef
            if (r6 == 0) goto L95
            r2 = 1
        L95:
            r5.currentDrawableRef = r1
        L97:
            if (r2 == 0) goto L9c
            r5.setImageDrawable(r1)
        L9c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.bind.widget.BoundImageView.updateBoundData(com.google.android.libraries.bind.data.Data):void");
    }
}
