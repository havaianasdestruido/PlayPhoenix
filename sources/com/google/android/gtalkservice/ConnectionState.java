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

    public final String toString() {
        return toString(this.mState);
    }

    public static final String toString(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return "ONLINE";
                    }
                    return "IDLE";
                }
                return "AUTHENTICATED";
            }
            return "CONNECTING";
        }
        return "RECONNECTION_SCHEDULED";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mState);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
