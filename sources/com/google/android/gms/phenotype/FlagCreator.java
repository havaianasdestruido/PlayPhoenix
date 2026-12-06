package com.google.android.gms.phenotype;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public class FlagCreator implements Parcelable.Creator<Flag> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void writeToParcel(Flag flag, Parcel parcel, int i) {
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        Set<Integer> set = flag.indicatorSet;
        if (set.contains(2)) {
            SafeParcelWriter.writeString(parcel, 2, flag.name, true);
        }
        if (set.contains(3)) {
            SafeParcelWriter.writeLong(parcel, 3, flag.longValue);
        }
        if (set.contains(4)) {
            SafeParcelWriter.writeBoolean(parcel, 4, flag.booleanValue);
        }
        if (set.contains(5)) {
            SafeParcelWriter.writeDouble(parcel, 5, flag.doubleValue);
        }
        if (set.contains(6)) {
            SafeParcelWriter.writeString(parcel, 6, flag.stringValue, true);
        }
        if (set.contains(7)) {
            SafeParcelWriter.writeByteArray(parcel, 7, flag.bytesValue, true);
        }
        if (set.contains(8)) {
            SafeParcelWriter.writeInt(parcel, 8, flag.flagValueType);
        }
        if (set.contains(9)) {
            SafeParcelWriter.writeInt(parcel, 9, flag.flagStorageType);
        }
        SafeParcelWriter.finishObjectHeader(parcel, beginObjectHeader);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public Flag createFromParcel(Parcel parcel) {
        int i;
        int validateObjectHeader = SafeParcelReader.validateObjectHeader(parcel);
        HashSet hashSet = new HashSet();
        String str = null;
        long j = 0;
        String str2 = null;
        byte[] bArr = null;
        double d = 0.0d;
        boolean z = false;
        int i2 = 0;
        int i3 = 0;
        while (parcel.dataPosition() < validateObjectHeader) {
            int readHeader = SafeParcelReader.readHeader(parcel);
            switch (SafeParcelReader.getFieldId(readHeader)) {
                case 2:
                    str = SafeParcelReader.createString(parcel, readHeader);
                    i = 2;
                    break;
                case 3:
                    j = SafeParcelReader.readLong(parcel, readHeader);
                    i = 3;
                    break;
                case 4:
                    z = SafeParcelReader.readBoolean(parcel, readHeader);
                    i = 4;
                    break;
                case 5:
                    d = SafeParcelReader.readDouble(parcel, readHeader);
                    i = 5;
                    break;
                case 6:
                    str2 = SafeParcelReader.createString(parcel, readHeader);
                    i = 6;
                    break;
                case 7:
                    bArr = SafeParcelReader.createByteArray(parcel, readHeader);
                    i = 7;
                    break;
                case 8:
                    i2 = SafeParcelReader.readInt(parcel, readHeader);
                    i = 8;
                    break;
                case 9:
                    i3 = SafeParcelReader.readInt(parcel, readHeader);
                    i = 9;
                    break;
                default:
                    SafeParcelReader.skipUnknownField(parcel, readHeader);
                    continue;
            }
            hashSet.add(Integer.valueOf(i));
        }
        if (parcel.dataPosition() == validateObjectHeader) {
            return new Flag(hashSet, str, j, z, d, str2, bArr, i2, i3);
        }
        throw new SafeParcelReader.ParseException(new StringBuilder(37).append("Overread allowed size end=").append(validateObjectHeader).toString(), parcel);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public Flag[] newArray(int i) {
        return new Flag[i];
    }
}
