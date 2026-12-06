package com.google.android.music.ui.common;

import android.content.Context;
import android.preference.Preference;
import android.util.AttributeSet;
import android.view.View;

/* loaded from: classes2.dex */
public class CustomA11yPreference extends Preference {
    private View mView;

    public CustomA11yPreference(Context context) {
        super(context);
    }

    public CustomA11yPreference(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public CustomA11yPreference(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    @Override // android.preference.Preference
    protected void onBindView(View view) {
        super.onBindView(view);
        this.mView = view;
    }

    public void setContentDescription(String contentDescription) {
        View view = this.mView;
        if (view != null) {
            view.setContentDescription(contentDescription);
        }
    }
}
