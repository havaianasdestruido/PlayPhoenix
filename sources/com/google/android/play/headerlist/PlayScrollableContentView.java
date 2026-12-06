package com.google.android.play.headerlist;

import android.widget.Adapter;

/* loaded from: classes2.dex */
public interface PlayScrollableContentView {

    /* loaded from: classes2.dex */
    public interface OnScrollListener {
    }

    Adapter getAdapter();

    void scrollBy(int x, int y);

    void scrollTo(int x, int y);

    void setOnScrollListener(OnScrollListener listener);
}
