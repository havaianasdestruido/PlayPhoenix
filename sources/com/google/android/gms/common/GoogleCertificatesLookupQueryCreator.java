package com.google.android.gms.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* loaded from: classes.dex */
public class GoogleCertificatesLookupQueryCreator implements Parcelable.Creator<GoogleCertificatesLookupQuery> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void writeToParcel(GoogleCertificatesLookupQuery googleCertificatesLookupQuery, Parcel parcel, int i) {
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, googleCertificatesLookupQuery.getCallingPackage(), false);
        SafeParcelWriter.writeBoolean(parcel, 2, googleCertificatesLookupQuery.getAllowTestKeys());
        SafeParcelWriter.writeBoolean(parcel, 3, googleCertificatesLookupQuery.getIgnoreTestKeysOverride());
        SafeParcelWriter.writeIBinder(parcel, 4, googleCertificatesLookupQuery.getCallingContextBinder(), false);
        SafeParcelWriter.writeBoolean(parcel, 5, googleCertificatesLookupQuery.getIsChimeraPackage());
        SafeParcelWriter.finishObjectHeader(parcel, beginObjectHeader);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public GoogleCertificatesLookupQuery createFromParcel(Parcel parcel) {
        int validateObjectHeader = SafeParcelReader.validateObjectHeader(parcel);
        String str = null;
        IBinder iBinder = null;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        while (parcel.dataPosition() < validateObjectHeader) {
            int readHeader = SafeParcelReader.readHeader(parcel);
            switch (SafeParcelReader.getFieldId(readHeader)) {
                case 1:
                    str = SafeParcelReader.createString(parcel, readHeader);
                    break;
                case 2:
                    z = SafeParcelReader.readBoolean(parcel, readHeader);
                    break;
                case 3:
                    z2 = SafeParcelReader.readBoolean(parcel, readHeader);
                    break;
                case 4:
                    iBinder = SafeParcelReader.readIBinder(parcel, readHeader);
                    break;
                case 5:
                    z3 = SafeParcelReader.readBoolean(parcel, readHeader);
                    break;
                default:
                    SafeParcelReader.skipUnknownField(parcel, readHeader);
                    break;
            }
        }
        SafeParcelReader.ensureAtEnd(parcel, validateObjectHeader);
        return new GoogleCertificatesLookupQuery(str, z, z2, iBinder, z3);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public GoogleCertificatesLookupQuery[] newArray(int i) {
        return new GoogleCertificatesLookupQuery[i];
    }
}
