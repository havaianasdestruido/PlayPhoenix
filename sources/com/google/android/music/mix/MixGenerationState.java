package com.google.android.music.mix;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public class MixGenerationState implements Parcelable {
    public static final Parcelable.Creator<MixGenerationState> CREATOR = new Parcelable.Creator<MixGenerationState>() { // from class: com.google.android.music.mix.MixGenerationState.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MixGenerationState createFromParcel(Parcel p) {
            return new MixGenerationState(p);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MixGenerationState[] newArray(int size) {
            return new MixGenerationState[size];
        }
    };
    private MixDescriptor mMix;
    private MixDescriptor mOriginalMix;
    private State mState;

    /* loaded from: classes2.dex */
    public enum State {
        NOT_STARTED,
        RUNNING,
        FINISHED,
        CANCELED,
        FAILED
    }

    private MixGenerationState(Parcel p) {
        this.mState = State.NOT_STARTED;
        this.mMix = (MixDescriptor) p.readParcelable(MixDescriptor.class.getClassLoader());
        this.mOriginalMix = (MixDescriptor) p.readParcelable(MixDescriptor.class.getClassLoader());
        this.mState = State.values()[p.readInt()];
    }

    public synchronized String toString() {
        return "[" + this.mMix + ", " + this.mOriginalMix + ", " + this.mState + "]";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public synchronized void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.mMix, flags);
        dest.writeParcelable(this.mOriginalMix, flags);
        dest.writeInt(this.mState.ordinal());
    }
}
