package com.google.android.gms.common.api.internal;

import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.common.internal.BuildConstants;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* loaded from: classes.dex */
public class LifecycleCallback {
    private static LifecycleFragment getChimeraLifecycleFragmentImpl(LifecycleActivity lifecycleActivity) {
        if (BuildConstants.IS_PACKAGE_SIDE) {
            return ChimeraLifecycleFragmentImpl.getInstance(lifecycleActivity.asChimeraActivity());
        }
        throw new IllegalStateException("Method not available in SDK.");
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        throw null;
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        throw null;
    }

    public void onCreate(Bundle bundle) {
        throw null;
    }

    public void onDestroy() {
        throw null;
    }

    public void onResume() {
        throw null;
    }

    public void onSaveInstanceState(Bundle bundle) {
        throw null;
    }

    public void onStart() {
        throw null;
    }

    public void onStop() {
        throw null;
    }
}
