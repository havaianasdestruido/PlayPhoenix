package com.google.android.gtalkservice;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class ConnectionState implements Parcelable {
    public static final Parcelable.Creator<ConnectionState> CREATOR = new Parcelable.Creator<ConnectionState>() { // from class: com.google.android.gtalkservice.ConnectionState.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConnectionState createFromParcel(Parcel parcel) {
            return new ConnectionState(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConnectionState[] newArray(int i) {
            return new ConnectionState[i];
        }
    };
    private volatile int mState;

    public ConnectionState(Parcel parcel) {
        this.mState = parcel.readInt();
    }

    public static final String toString(int i) {
        switch (i) {
            case 1:
                return "RECONNECTION_SCHEDULED";
            case 2:
                return "CONNECTING";
            case 3:
                return "AUTHENTICATED";
            case 4:
                return "ONLINE";
            default:
                return "IDLE";
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String toString() {
        return toString(this.mState);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mState);
    }
}
