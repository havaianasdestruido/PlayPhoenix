package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.view.View;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.internal.zzbgd;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class zzg {
    private final Set<Scope> zzaKI;
    private final int zzaKK;
    private final View zzaKL;
    private final String zzaKM;
    private final Set<Scope> zzaRD;
    private final Map<Api<?>, zza> zzaRE;
    private final zzbgd zzaRF;
    private Integer zzaRG;
    private final Account zzagc;
    private final String zzaiS;

    /* loaded from: classes.dex */
    public static final class zza {
        public Set<Scope> zzamH = null;
    }

    public zzg(Account account, Set<Scope> set, Map<Api<?>, zza> map, int i, View view, String str, String str2, zzbgd zzbgdVar) {
        this.zzagc = account;
        this.zzaKI = set == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(set);
        this.zzaRE = map == null ? Collections.EMPTY_MAP : map;
        this.zzaKL = view;
        this.zzaKK = i;
        this.zzaiS = str;
        this.zzaKM = str2;
        this.zzaRF = zzbgdVar;
        HashSet hashSet = new HashSet(this.zzaKI);
        for (zza zzaVar : this.zzaRE.values()) {
            hashSet.addAll(zzaVar.zzamH);
        }
        this.zzaRD = Collections.unmodifiableSet(hashSet);
    }

    public static zzg zzaZ(Context context) {
        return new GoogleApiClient.Builder(context).zzxc();
    }

    public Account getAccount() {
        return this.zzagc;
    }

    @Deprecated
    public String getAccountName() {
        Account account = this.zzagc;
        if (account != null) {
            return account.name;
        }
        return null;
    }

    public Set<Scope> zzc(Api<?> api) {
        zza zzaVar = this.zzaRE.get(api);
        if (zzaVar == null || zzaVar.zzamH.isEmpty()) {
            return this.zzaKI;
        }
        HashSet hashSet = new HashSet(this.zzaKI);
        hashSet.addAll(zzaVar.zzamH);
        return hashSet;
    }

    public void zzd(Integer num) {
        this.zzaRG = num;
    }

    public Set<Scope> zzzF() {
        return this.zzaKI;
    }

    public Set<Scope> zzzG() {
        return this.zzaRD;
    }

    public Map<Api<?>, zza> zzzH() {
        return this.zzaRE;
    }

    public String zzzI() {
        return this.zzaiS;
    }

    public String zzzJ() {
        return this.zzaKM;
    }

    public zzbgd zzzL() {
        return this.zzaRF;
    }

    public Integer zzzM() {
        return this.zzaRG;
    }

    public Account zzzu() {
        Account account = this.zzagc;
        return account != null ? account : new Account("<<default account>>", "com.google");
    }
}
