package com.google.android.gms.location.places;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.common.util.zze;
import java.util.Set;

/* loaded from: classes.dex */
public final class UserDataType extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<UserDataType> CREATOR;
    public static final UserDataType HERE_CONTENT;
    public static final Set<UserDataType> zzbFS;
    final int mVersionCode;
    final String zzUm;
    final int zzbFT;
    public static final UserDataType TEST_TYPE = zzy("test_type", 1);
    public static final UserDataType ALIASES = zzy("labeled_place", 6);

    static {
        UserDataType zzy = zzy("here_content", 7);
        HERE_CONTENT = zzy;
        zzbFS = zze.zza(TEST_TYPE, ALIASES, zzy);
        CREATOR = new zzl();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public UserDataType(int i, String str, int i2) {
        zzac.zzdc(str);
        this.mVersionCode = i;
        this.zzUm = str;
        this.zzbFT = i2;
    }

    private static UserDataType zzy(String str, int i) {
        return new UserDataType(0, str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UserDataType) {
            UserDataType userDataType = (UserDataType) obj;
            return this.zzUm.equals(userDataType.zzUm) && this.zzbFT == userDataType.zzbFT;
        }
        return false;
    }

    public int hashCode() {
        return this.zzUm.hashCode();
    }

    public String toString() {
        return this.zzUm;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzl.zza(this, parcel, i);
    }
}
