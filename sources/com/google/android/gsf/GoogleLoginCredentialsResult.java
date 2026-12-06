package com.google.android.gsf;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class GoogleLoginCredentialsResult implements Parcelable {
    public static final Parcelable.Creator<GoogleLoginCredentialsResult> CREATOR = new Parcelable.Creator<GoogleLoginCredentialsResult>() { // from class: com.google.android.gsf.GoogleLoginCredentialsResult.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GoogleLoginCredentialsResult createFromParcel(Parcel parcel) {
            return new GoogleLoginCredentialsResult(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GoogleLoginCredentialsResult[] newArray(int i) {
            return new GoogleLoginCredentialsResult[i];
        }
    };
    private String mAccount;
    private Intent mCredentialsIntent;
    private String mCredentialsString;

    public GoogleLoginCredentialsResult() {
        this.mCredentialsString = null;
        this.mCredentialsIntent = null;
        this.mAccount = null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        Intent intent = this.mCredentialsIntent;
        if (intent != null) {
            return intent.describeContents();
        }
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mAccount);
        parcel.writeString(this.mCredentialsString);
        if (this.mCredentialsIntent != null) {
            parcel.writeInt(1);
            this.mCredentialsIntent.writeToParcel(parcel, 0);
            return;
        }
        parcel.writeInt(0);
    }

    private GoogleLoginCredentialsResult(Parcel parcel) {
        readFromParcel(parcel);
    }

    public void readFromParcel(Parcel parcel) {
        this.mAccount = parcel.readString();
        this.mCredentialsString = parcel.readString();
        int readInt = parcel.readInt();
        this.mCredentialsIntent = null;
        if (readInt == 1) {
            Intent intent = new Intent();
            this.mCredentialsIntent = intent;
            intent.readFromParcel(parcel);
            this.mCredentialsIntent.setExtrasClassLoader(getClass().getClassLoader());
        }
    }
}
