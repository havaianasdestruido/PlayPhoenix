package com.google.android.gms.auth.api.credentials;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* loaded from: classes.dex */
public final class CredentialPickerConfig extends com.google.android.gms.common.internal.safeparcel.zza implements ReflectedParcelable {
    public static final Parcelable.Creator<CredentialPickerConfig> CREATOR = new zzb();
    private final boolean mShowCancelButton;
    final int mVersionCode;
    private final boolean zzalC;
    @Deprecated
    private final boolean zzalD;
    private final int zzalE;

    /* loaded from: classes.dex */
    public static class Builder {
        private boolean zzalC = false;
        private boolean mShowCancelButton = true;
        private int zzalF = 1;

        public CredentialPickerConfig build() {
            return new CredentialPickerConfig(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CredentialPickerConfig(int i, boolean z, boolean z2, boolean z3, int i2) {
        this.mVersionCode = i;
        this.zzalC = z;
        this.mShowCancelButton = z2;
        if (i < 2) {
            this.zzalD = z3;
            this.zzalE = z3 ? 3 : 1;
            return;
        }
        this.zzalD = i2 == 3;
        this.zzalE = i2;
    }

    private CredentialPickerConfig(Builder builder) {
        this(2, builder.zzalC, builder.mShowCancelButton, false, builder.zzalF);
    }

    @Deprecated
    public boolean isForNewAccount() {
        return this.zzalE == 3;
    }

    public boolean shouldShowAddAccountButton() {
        return this.zzalC;
    }

    public boolean shouldShowCancelButton() {
        return this.mShowCancelButton;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzb.zza(this, parcel, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int zzqw() {
        return this.zzalE;
    }
}
