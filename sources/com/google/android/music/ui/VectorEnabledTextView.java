package com.google.android.music.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.v7.content.res.AppCompatResources;
import android.util.AttributeSet;
import android.widget.TextView;
import com.google.android.music.R;

/* loaded from: classes2.dex */
public class VectorEnabledTextView extends TextView {
    public VectorEnabledTextView(Context context) {
        super(context);
    }

    public VectorEnabledTextView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public VectorEnabledTextView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        attachVectorDrawables(context, attrs, defStyleAttr);
    }

    private void attachVectorDrawables(Context context, AttributeSet attrs, int defStyleAttr) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.VectorEnabledTextView, 0, defStyleAttr);
        Drawable drawable = null;
        Drawable drawable2 = null;
        Drawable drawable3 = null;
        Drawable drawable4 = null;
        for (int i = 0; i < obtainStyledAttributes.getIndexCount(); i++) {
            try {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == R.styleable.VectorEnabledTextView_drawableStart) {
                    drawable = AppCompatResources.getDrawable(getContext(), obtainStyledAttributes.getResourceId(index, 0));
                } else if (index == R.styleable.VectorEnabledTextView_drawableTop) {
                    drawable2 = AppCompatResources.getDrawable(getContext(), obtainStyledAttributes.getResourceId(index, 0));
                } else if (index == R.styleable.VectorEnabledTextView_drawableEnd) {
                    drawable3 = AppCompatResources.getDrawable(getContext(), obtainStyledAttributes.getResourceId(index, 0));
                } else if (index == R.styleable.VectorEnabledTextView_drawableBottom) {
                    drawable4 = AppCompatResources.getDrawable(getContext(), obtainStyledAttributes.getResourceId(index, 0));
                }
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        if (Build.VERSION.SDK_INT < 17) {
            setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        } else {
            setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        }
    }
}
