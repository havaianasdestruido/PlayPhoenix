package com.google.android.music.models;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class AutoValue_Coupon extends C$AutoValue_Coupon {
    public static final Parcelable.Creator<AutoValue_Coupon> CREATOR = new Parcelable.Creator<AutoValue_Coupon>() { // from class: com.google.android.music.models.AutoValue_Coupon.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_Coupon createFromParcel(Parcel in) {
            return new AutoValue_Coupon(in.readString(), in.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_Coupon[] newArray(int size) {
            return new AutoValue_Coupon[size];
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_Coupon(String code, String type) {
        super(code, type);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(getCode());
        dest.writeString(getType());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
