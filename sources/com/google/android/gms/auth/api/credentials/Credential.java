package com.google.android.gms.auth.api.credentials;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.zzaa;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.internal.zzsr;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class Credential extends com.google.android.gms.common.internal.safeparcel.zza implements ReflectedParcelable {
    public static final Parcelable.Creator<Credential> CREATOR = new zza();
    private final String mAccountType;
    private final String mName;
    final int mVersionCode;
    private final String zzGK;
    private final String zzalA;
    private final String zzalB;
    private final Uri zzalv;
    private final List<IdToken> zzalw;
    private final String zzalx;
    private final String zzaly;
    private final String zzalz;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Credential(int i, String str, String str2, Uri uri, List<IdToken> list, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.mVersionCode = i;
        String trim = ((String) zzac.zzb(str, "credential identifier cannot be null")).trim();
        zzac.zzi(trim, "credential identifier cannot be empty");
        this.zzGK = trim;
        if (str2 != null && TextUtils.isEmpty(str2.trim())) {
            str2 = null;
        }
        this.mName = str2;
        this.zzalv = uri;
        this.zzalw = list == null ? Collections.emptyList() : Collections.unmodifiableList(list);
        this.zzalx = str3;
        if (str3 != null && str3.isEmpty()) {
            throw new IllegalArgumentException("password cannot be empty");
        }
        if (!TextUtils.isEmpty(str4)) {
            zzsr.zzbV(str4);
        }
        this.mAccountType = str4;
        this.zzaly = str5;
        this.zzalz = str6;
        this.zzalA = str7;
        this.zzalB = str8;
        if (!TextUtils.isEmpty(this.zzalx) && !TextUtils.isEmpty(this.mAccountType)) {
            throw new IllegalStateException("password and accountType cannot both be set");
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Credential) {
            Credential credential = (Credential) obj;
            return TextUtils.equals(this.zzGK, credential.zzGK) && TextUtils.equals(this.mName, credential.mName) && zzaa.equal(this.zzalv, credential.zzalv) && TextUtils.equals(this.zzalx, credential.zzalx) && TextUtils.equals(this.mAccountType, credential.mAccountType) && TextUtils.equals(this.zzaly, credential.zzaly);
        }
        return false;
    }

    public String getAccountType() {
        return this.mAccountType;
    }

    public String getFamilyName() {
        return this.zzalB;
    }

    public String getGeneratedPassword() {
        return this.zzaly;
    }

    public String getGivenName() {
        return this.zzalA;
    }

    public String getId() {
        return this.zzGK;
    }

    public List<IdToken> getIdTokens() {
        return this.zzalw;
    }

    public String getName() {
        return this.mName;
    }

    public String getPassword() {
        return this.zzalx;
    }

    public Uri getProfilePictureUri() {
        return this.zzalv;
    }

    public int hashCode() {
        return zzaa.hashCode(this.zzGK, this.mName, this.zzalv, this.zzalx, this.mAccountType, this.zzaly);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zza.zza(this, parcel, i);
    }

    public String zzqv() {
        return this.zzalz;
    }
}
