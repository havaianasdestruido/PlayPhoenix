package com.google.android.gms.auth.api.signin;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.app.NotificationCompat;
import android.text.TextUtils;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.zzh;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class GoogleSignInAccount extends com.google.android.gms.common.internal.safeparcel.zza implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new zza();
    public static Clock zzamr = zzh.zzAM();
    private static Comparator<Scope> zzamx = new Comparator<Scope>() { // from class: com.google.android.gms.auth.api.signin.GoogleSignInAccount.1
        @Override // java.util.Comparator
        /* renamed from: zza */
        public int compare(Scope scope, Scope scope2) {
            return scope.zzxg().compareTo(scope2.zzxg());
        }
    };
    final int versionCode;
    private String zzGK;
    private String zzaiV;
    private String zzalA;
    private String zzalB;
    private String zzalQ;
    List<Scope> zzala;
    private String zzams;
    private Uri zzamt;
    private String zzamu;
    private long zzamv;
    private String zzamw;

    /* JADX INFO: Access modifiers changed from: package-private */
    public GoogleSignInAccount(int i, String str, String str2, String str3, String str4, Uri uri, String str5, long j, String str6, List<Scope> list, String str7, String str8) {
        this.versionCode = i;
        this.zzGK = str;
        this.zzalQ = str2;
        this.zzams = str3;
        this.zzaiV = str4;
        this.zzamt = uri;
        this.zzamu = str5;
        this.zzamv = j;
        this.zzamw = str6;
        this.zzala = list;
        this.zzalA = str7;
        this.zzalB = str8;
    }

    public static GoogleSignInAccount zza(String str, String str2, String str3, String str4, String str5, String str6, Uri uri, Long l, String str7, Set<Scope> set) {
        return new GoogleSignInAccount(3, str, str2, str3, str4, uri, null, (l == null ? Long.valueOf(zzamr.currentTimeMillis() / 1000) : l).longValue(), zzac.zzdc(str7), new ArrayList((Collection) zzac.zzC(set)), str5, str6);
    }

    public static GoogleSignInAccount zzbX(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        String optString = jSONObject.optString("photoUrl", null);
        Uri parse = !TextUtils.isEmpty(optString) ? Uri.parse(optString) : null;
        long parseLong = Long.parseLong(jSONObject.getString("expirationTime"));
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("grantedScopes");
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            hashSet.add(new Scope(jSONArray.getString(i)));
        }
        return zza(jSONObject.optString("id"), jSONObject.optString("tokenId", null), jSONObject.optString(NotificationCompat.CATEGORY_EMAIL, null), jSONObject.optString("displayName", null), jSONObject.optString("givenName", null), jSONObject.optString("familyName", null), parse, Long.valueOf(parseLong), jSONObject.getString("obfuscatedIdentifier"), hashSet).zzbY(jSONObject.optString("serverAuthCode", null));
    }

    private JSONObject zzqG() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (getId() != null) {
                jSONObject.put("id", getId());
            }
            if (getIdToken() != null) {
                jSONObject.put("tokenId", getIdToken());
            }
            if (getEmail() != null) {
                jSONObject.put(NotificationCompat.CATEGORY_EMAIL, getEmail());
            }
            if (getDisplayName() != null) {
                jSONObject.put("displayName", getDisplayName());
            }
            if (getGivenName() != null) {
                jSONObject.put("givenName", getGivenName());
            }
            if (getFamilyName() != null) {
                jSONObject.put("familyName", getFamilyName());
            }
            if (getPhotoUrl() != null) {
                jSONObject.put("photoUrl", getPhotoUrl().toString());
            }
            if (getServerAuthCode() != null) {
                jSONObject.put("serverAuthCode", getServerAuthCode());
            }
            jSONObject.put("expirationTime", this.zzamv);
            jSONObject.put("obfuscatedIdentifier", zzqD());
            JSONArray jSONArray = new JSONArray();
            Collections.sort(this.zzala, zzamx);
            for (Scope scope : this.zzala) {
                jSONArray.put(scope.zzxg());
            }
            jSONObject.put("grantedScopes", jSONArray);
            return jSONObject;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof GoogleSignInAccount) {
            return ((GoogleSignInAccount) obj).zzqE().equals(zzqE());
        }
        return false;
    }

    public String getDisplayName() {
        return this.zzaiV;
    }

    public String getEmail() {
        return this.zzams;
    }

    public String getFamilyName() {
        return this.zzalB;
    }

    public String getGivenName() {
        return this.zzalA;
    }

    public String getId() {
        return this.zzGK;
    }

    public String getIdToken() {
        return this.zzalQ;
    }

    public Uri getPhotoUrl() {
        return this.zzamt;
    }

    public String getServerAuthCode() {
        return this.zzamu;
    }

    public int hashCode() {
        return zzqE().hashCode();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zza.zza(this, parcel, i);
    }

    public GoogleSignInAccount zzbY(String str) {
        this.zzamu = str;
        return this;
    }

    public long zzqC() {
        return this.zzamv;
    }

    public String zzqD() {
        return this.zzamw;
    }

    public String zzqE() {
        return zzqG().toString();
    }

    public String zzqF() {
        JSONObject zzqG = zzqG();
        zzqG.remove("serverAuthCode");
        return zzqG.toString();
    }
}
