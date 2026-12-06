package com.google.android.gms.common;

import android.content.Context;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

/* loaded from: classes.dex */
public class GoogleCertificatesLookupQuery extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GoogleCertificatesLookupQuery> CREATOR = new GoogleCertificatesLookupQueryCreator();
    private final boolean allowTestKeys;
    private final Context callingContext;
    private final String callingPackage;
    private final boolean ignoreTestKeysOverride;
    private final boolean isChimeraPackage;

    /* JADX INFO: Access modifiers changed from: package-private */
    public GoogleCertificatesLookupQuery(String str, boolean z, boolean z2, IBinder iBinder, boolean z3) {
        this.callingPackage = str;
        this.allowTestKeys = z;
        this.ignoreTestKeysOverride = z2;
        this.callingContext = (Context) ObjectWrapper.unwrap(IObjectWrapper.Stub.asInterface(iBinder));
        this.isChimeraPackage = z3;
    }

    public boolean getAllowTestKeys() {
        return this.allowTestKeys;
    }

    public IBinder getCallingContextBinder() {
        return ObjectWrapper.wrap(this.callingContext).asBinder();
    }

    public String getCallingPackage() {
        return this.callingPackage;
    }

    public boolean getIgnoreTestKeysOverride() {
        return this.ignoreTestKeysOverride;
    }

    public boolean getIsChimeraPackage() {
        return this.isChimeraPackage;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        GoogleCertificatesLookupQueryCreator.writeToParcel(this, parcel, i);
    }
}
