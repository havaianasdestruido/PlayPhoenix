package com.google.android.music.models;

import android.os.Parcelable;
import com.google.android.music.models.C$AutoValue_Coupon;

/* loaded from: classes2.dex */
public abstract class Coupon implements Parcelable {
    public abstract String getCode();

    public abstract String getType();

    /* loaded from: classes2.dex */
    public static abstract class Builder {
        abstract Coupon autoBuild();

        public abstract Builder setCode(String code);

        public abstract Builder setType(String type);

        public Coupon build() throws ValidationException {
            Coupon autoBuild = autoBuild();
            autoBuild.validate();
            return autoBuild;
        }
    }

    void validate() throws ValidationException {
        ValidationException.throwIfEmpty("code", getCode());
        ValidationException.throwIfEmpty("type", getType());
    }

    public static Builder newBuilder() {
        return new C$AutoValue_Coupon.Builder();
    }
}
