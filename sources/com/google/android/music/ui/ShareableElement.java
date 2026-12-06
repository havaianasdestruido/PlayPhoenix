package com.google.android.music.ui;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.View;

/* loaded from: classes2.dex */
public interface ShareableElement {
    View getSnapshotElement();

    TransitionInfo getTransitionInfo();

    void setSharedElementSnapshotInfo(Matrix viewToGlobalMatrix, RectF screenBounds);
}
