package com.google.android.gms.internal;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* loaded from: classes.dex */
public class zzzs {
    protected final zzzt zzaOu;

    /* JADX INFO: Access modifiers changed from: protected */
    public zzzs(zzzt zzztVar) {
        this.zzaOu = zzztVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static zzzt zzc(zzzr zzzrVar) {
        return zzzrVar.zzyE() ? zzaam.zzb(zzzrVar.zzyG()) : zzzu.zzu(zzzrVar.zzyF());
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    public Activity getActivity() {
        return this.zzaOu.zzyI();
    }

    public void onActivityResult(int i, int i2, Intent intent) {
    }

    public void onCreate(Bundle bundle) {
    }

    public void onDestroy() {
    }

    public void onSaveInstanceState(Bundle bundle) {
    }

    public void onStart() {
    }

    public void onStop() {
    }
}
