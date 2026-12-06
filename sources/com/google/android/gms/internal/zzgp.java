package com.google.android.gms.internal;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.zzha;

@zzlz
/* loaded from: classes.dex */
public class zzgp extends zzha.zza {
    private final Uri mUri;
    private final Drawable zzGc;
    private final double zzGd;

    public zzgp(Drawable drawable, Uri uri, double d) {
        this.zzGc = drawable;
        this.mUri = uri;
        this.zzGd = d;
    }

    @Override // com.google.android.gms.internal.zzha
    public double getScale() {
        return this.zzGd;
    }

    @Override // com.google.android.gms.internal.zzha
    public Uri getUri() throws RemoteException {
        return this.mUri;
    }

    @Override // com.google.android.gms.internal.zzha
    public IObjectWrapper zzfY() throws RemoteException {
        return com.google.android.gms.dynamic.zzd.zzJ(this.zzGc);
    }
}
