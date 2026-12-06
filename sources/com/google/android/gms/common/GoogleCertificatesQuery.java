package com.google.android.gms.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.GoogleCertificates;
import com.google.android.gms.common.internal.ICertData;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

/* loaded from: classes.dex */
public class GoogleCertificatesQuery extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GoogleCertificatesQuery> CREATOR = new GoogleCertificatesQueryCreator();
    private final boolean allowTestKeys;
    private final GoogleCertificates.CertData callingCertificate;
    private final String callingPackage;
    private final boolean ignoreTestKeysOverride;

    /* JADX INFO: Access modifiers changed from: package-private */
    public GoogleCertificatesQuery(String str, IBinder iBinder, boolean z, boolean z2) {
        this.callingPackage = str;
        this.callingCertificate = certificateFromBinder(iBinder);
        this.allowTestKeys = z;
        this.ignoreTestKeysOverride = z2;
    }

    private static GoogleCertificates.CertData certificateFromBinder(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        try {
            IObjectWrapper bytesWrapped = ICertData.Stub.asInterface(iBinder).getBytesWrapped();
            byte[] bArr = bytesWrapped == null ? null : (byte[]) ObjectWrapper.unwrap(bytesWrapped);
            if (bArr != null) {
                return new GoogleCertificates.FullCertData(bArr);
            }
            Log.e("GoogleCertificatesQuery", "Could not unwrap certificate");
            return null;
        } catch (RemoteException e) {
            Log.e("GoogleCertificatesQuery", "Could not unwrap certificate", e);
            return null;
        }
    }

    public boolean getAllowTestKeys() {
        return this.allowTestKeys;
    }

    public IBinder getCallingCertificateBinder() {
        GoogleCertificates.CertData certData = this.callingCertificate;
        if (certData == null) {
            Log.w("GoogleCertificatesQuery", "certificate binder is null");
            return null;
        }
        return certData.asBinder();
    }

    public String getCallingPackage() {
        return this.callingPackage;
    }

    public boolean getIgnoreTestKeysOverride() {
        return this.ignoreTestKeysOverride;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        GoogleCertificatesQueryCreator.writeToParcel(this, parcel, i);
    }
}
