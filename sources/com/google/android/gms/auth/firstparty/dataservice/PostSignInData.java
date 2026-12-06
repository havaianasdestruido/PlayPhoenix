package com.google.android.gms.auth.firstparty.dataservice;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class PostSignInData extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<PostSignInData> CREATOR = new zzz();
    public final PendingIntent accountInstallationCompletionAction;
    public final Intent postSignInForeignIntent;
    final int version;

    /* JADX INFO: Access modifiers changed from: package-private */
    public PostSignInData(int i, Intent intent, PendingIntent pendingIntent) {
        this.version = i;
        this.postSignInForeignIntent = intent;
        this.accountInstallationCompletionAction = pendingIntent;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzz.zza(this, parcel, i);
    }
}
