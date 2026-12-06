package com.google.android.libraries.bind.data;

/* loaded from: classes.dex */
public abstract class DataObserver {
    public final int detailLevel;

    public abstract void onDataChanged(DataChange change);

    public DataObserver() {
        this.detailLevel = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DataObserver(int detailLevel) {
        this.detailLevel = detailLevel;
    }
}
