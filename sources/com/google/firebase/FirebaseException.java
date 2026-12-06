package com.google.firebase;

import com.google.android.gms.common.internal.zzac;

/* loaded from: classes2.dex */
public class FirebaseException extends Exception {
    @Deprecated
    protected FirebaseException() {
    }

    public FirebaseException(String str) {
        super(zzac.zzi(str, "Detail message must not be empty"));
    }
}
