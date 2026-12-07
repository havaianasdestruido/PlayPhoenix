package com.google.android.libraries.bind.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.support.v7.content.res.AppCompatResources;
import android.support.v7.widget.AppCompatImageView;
import android.util.AttributeSet;
import com.google.android.libraries.bind.R;
import com.google.android.libraries.bind.data.Bound;
import com.google.android.libraries.bind.data.BoundHelper;
import com.google.android.libraries.bind.data.Data;
import com.google.android.libraries.bind.util.Util;

/* loaded from: classes.dex */
public class BoundImageView extends AppCompatImageView implements Bound {
    private final Data.Key<ColorFilter> bindColorFilterKey;
    private final Data.Key<Object> bindDrawableKey;
    private final Data.Key<Uri> bindImageUriKey;
    protected BoundHelper boundHelper;
    private Integer currentDrawableRef;

    public BoundImageView(Context context) {
        this(context, null);
    }

    public BoundImageView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public BoundImageView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.boundHelper = new BoundHelper(context, attrs, this);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.BoundImageView, defStyle, 0);
        this.bindImageUriKey = BoundHelper.getDataKey(obtainStyledAttributes, R.styleable.BoundImageView_bindImageUri);
        this.bindDrawableKey = BoundHelper.getDataKey(obtainStyledAttributes, R.styleable.BoundImageView_bindDrawable);
        this.bindColorFilterKey = BoundHelper.getDataKey(obtainStyledAttributes, R.styleable.BoundImageView_bindColorFilter);
        obtainStyledAttributes.recycle();
    }

    @Override // com.google.android.libraries.bind.data.Bound
    public void updateBoundData(Data data) {
        this.boundHelper.updateBoundData(data);
        Data.Key<Uri> key = this.bindImageUriKey;
        Drawable drawable = null;
        if (key != null) {
            Object obj = data == null ? null : data.get(key, getContext());
            if (obj instanceof Uri) {
                setImageURI((Uri) obj);
            } else {
                setImageURI(null);
            }
        }
        Data.Key<ColorFilter> key2 = this.bindColorFilterKey;
        if (key2 != null) {
            setColorFilter(data == null ? null : (ColorFilter) data.get(key2, getContext()));
        }
        Data.Key<Object> key3 = this.bindDrawableKey;
        if (key3 != null) {
            Object obj2 = data == null ? null : data.get(key3, getContext());
            if (obj2 instanceof Drawable) {
                this.currentDrawableRef = null;
                drawable = (Drawable) obj2;
            } else if (obj2 instanceof Number) {
                int intValue = ((Number) obj2).intValue();
                boolean r3 = true;
                if (Util.objectsEqual(this.currentDrawableRef, Integer.valueOf(intValue))) {
                    r3 = false;
                } else {
                    this.currentDrawableRef = Integer.valueOf(intValue);
                    drawable = AppCompatResources.getDrawable(getContext(), intValue);
                }
            } else {
                r3 = this.currentDrawableRef != null;
                this.currentDrawableRef = null;
            }
            if (r3) {
                setImageDrawable(drawable);
            }
        }
    }
}
