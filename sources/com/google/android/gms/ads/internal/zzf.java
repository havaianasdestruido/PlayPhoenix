package com.google.android.gms.ads.internal;

import java.io.IOException;

import com.google.protobuf.nano.ExtendableMessageNano;

import com.google.protobuf.nano.CodedInputByteBufferNano;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.internal.zzlz;
import com.google.android.gms.internal.zzmk;
import com.google.android.gms.internal.zzow;
import com.google.android.gms.internal.zzpf;

@zzlz
/* loaded from: classes.dex */
public class zzf {
    private final Context mContext;
    private final zzmk zztj;
    private boolean zztk;

    public zzf(Context context) {
        this(context, false);
    }

    public zzf(Context context, zzow.zza zzaVar) {
        this.mContext = context;
        this.zztj = (zzaVar == null || zzaVar.zzVU.zzSs == null) ? new zzmk() : zzaVar.zzVU.zzSs;
    }

    public zzf(Context context, boolean z) {
        this.mContext = context;
        this.zztj = new zzmk(z);
    }

    public void recordClick() {
        this.zztk = true;
    }

    public boolean zzco() {
        return !this.zztj.zzSx || this.zztk;
    }

    public void zzw(String str) {
        if (str == null) {
            str = "";
        }
        zzpf.i("Action was blocked because no touch was detected.");
        if (!this.zztj.zzSx || this.zztj.zzSy == null) {
            return;
        }
        for (String str2 : this.zztj.zzSy) {
            if (!TextUtils.isEmpty(str2)) {
                zzw.zzcX().zzf(this.mContext, "", str2.replace("{NAVIGATION_URL}", Uri.encode(str)));
            }
        }
    }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class InterfaceC0020zzf extends ExtendableMessageNano<InterfaceC0020zzf> {
        public InterfaceC0020zzf clear() {
            return this;
        }

        @Override
        public InterfaceC0020zzf mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        }
}
