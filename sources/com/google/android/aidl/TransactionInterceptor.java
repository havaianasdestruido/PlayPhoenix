package com.google.android.aidl;

import android.os.Parcel;

/* loaded from: classes.dex */
public interface TransactionInterceptor {
    boolean interceptTransaction(BaseStub baseStub, int i, Parcel parcel, Parcel parcel2, int i2);
}
