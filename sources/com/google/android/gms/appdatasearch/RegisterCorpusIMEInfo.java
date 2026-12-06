package com.google.android.gms.appdatasearch;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class RegisterCorpusIMEInfo extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<RegisterCorpusIMEInfo> CREATOR = new zzw();
    public final String[] sectionNames;
    public final int sourceClass;
    public final String toAddressesSectionName;
    public final String userInputSectionName;
    public final String[] userInputSectionValues;
    public final String userInputTag;

    public RegisterCorpusIMEInfo(int i, String[] strArr, String str, String str2, String[] strArr2, String str3) {
        this.sourceClass = i;
        this.sectionNames = strArr;
        this.userInputTag = str;
        this.userInputSectionName = str2;
        this.userInputSectionValues = strArr2;
        this.toAddressesSectionName = str3;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzw.zza(this, parcel, i);
    }
}
