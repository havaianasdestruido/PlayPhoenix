package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: classes.dex */
public class GoogleCertificatesLookupResponse extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GoogleCertificatesLookupResponse> CREATOR = new GoogleCertificatesLookupResponseCreator();
    private final String errorMessage;
    private final boolean result;
    private final int statusValue;

    /* loaded from: classes.dex */
    enum Status {
        DEFAULT(0),
        UNKNOWN_CERT(1),
        TEST_KEYS_REJECTED(2),
        PACKAGE_NOT_FOUND(3),
        GENERIC_ERROR(4);
        
        final int value;

        Status(int i) {
            this.value = i;
        }

        static Status fromInt(int i) {
            Status[] values;
            for (Status status : values()) {
                if (status.value == i) {
                    return status;
                }
            }
            return DEFAULT;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public GoogleCertificatesLookupResponse(boolean z, String str, int i) {
        this.result = z;
        this.errorMessage = str;
        this.statusValue = Status.fromInt(i).value;
    }

    public String getErrorMessage() {
        return this.errorMessage;
    }

    public boolean getResult() {
        return this.result;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getStatusValue() {
        return this.statusValue;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        GoogleCertificatesLookupResponseCreator.writeToParcel(this, parcel, i);
    }
}
