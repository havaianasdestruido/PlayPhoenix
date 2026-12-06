package com.google.android.gms.auth.firstparty.dataservice;

import android.accounts.Account;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.auth.AuthzenBeginTxData;
import com.google.android.gms.auth.ResolutionData;
import com.google.android.gms.auth.TokenData;
import com.google.android.gms.auth.firstparty.shared.CaptchaChallenge;
import com.google.android.gms.auth.firstparty.shared.ScopeDetail;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class TokenResponse extends com.google.android.gms.common.internal.safeparcel.zza implements ReflectedParcelable {
    public static final Parcelable.Creator<TokenResponse> CREATOR = new zzad();
    Account account;
    @Deprecated
    String accountName;
    String firstName;
    String lastName;
    int title;
    final int version;
    String zzanW;
    String zzann;
    String zzanp;
    CaptchaChallenge zzanq;
    @Deprecated
    String zzanu;
    TokenData zzaoA;
    Bundle zzaoB;
    ResolutionData zzaoC;
    AuthzenBeginTxData zzaoD;
    String zzaoc;
    String zzaoo;
    String zzaoq;
    String zzaor;
    boolean zzaos;
    boolean zzaot;
    boolean zzaou;
    boolean zzaov;
    List<ScopeDetail> zzaow;
    boolean zzaox;
    PostSignInData zzaoy;
    String zzaoz;

    public TokenResponse() {
        this.zzaoB = new Bundle();
        this.version = 8;
        this.zzaow = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public TokenResponse(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z, boolean z2, boolean z3, boolean z4, CaptchaChallenge captchaChallenge, List<ScopeDetail> list, String str9, String str10, boolean z5, int i2, PostSignInData postSignInData, Account account, String str11, TokenData tokenData, Bundle bundle, String str12, ResolutionData resolutionData, AuthzenBeginTxData authzenBeginTxData) {
        this.zzaoB = new Bundle();
        this.version = i;
        this.zzann = str2;
        this.zzanu = str3;
        this.zzaoq = str4;
        this.zzanp = str5;
        this.zzaor = str6;
        this.firstName = str7;
        this.lastName = str8;
        this.zzaos = z;
        this.zzaot = z2;
        this.zzaou = z3;
        this.zzaov = z4;
        this.zzanq = captchaChallenge;
        this.zzaow = list == null ? new ArrayList<>() : list;
        this.zzaoc = str9;
        this.zzanW = str10;
        this.zzaox = z5;
        this.title = i2;
        this.zzaoy = postSignInData;
        this.zzaoz = str11;
        this.zzaoB = bundle;
        this.zzaoo = str12;
        this.zzaoC = resolutionData;
        this.zzaoD = authzenBeginTxData;
        if (account != null) {
            setAccount(account);
        } else {
            setAccountName(str);
        }
        zza(str3 != null ? new TokenData.zza().zzbU(str3).zzqt() : tokenData);
    }

    public TokenResponse setAccount(Account account) {
        this.account = (Account) com.google.android.gms.common.internal.zzac.zzb(account, "Account can't be null.");
        this.accountName = account.name;
        return this;
    }

    @Deprecated
    public TokenResponse setAccountName(String str) {
        if (TextUtils.isEmpty(str)) {
            this.accountName = null;
            this.account = null;
            return this;
        }
        return setAccount(new Account(str, "com.google"));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzad.zza(this, parcel, i);
    }

    public TokenResponse zza(TokenData tokenData) {
        if (tokenData == null) {
            tokenData = null;
            this.zzanu = null;
        } else {
            this.zzanu = tokenData.getToken();
        }
        this.zzaoA = tokenData;
        return this;
    }
}
