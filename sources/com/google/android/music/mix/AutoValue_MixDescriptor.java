package com.google.android.music.mix;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.music.ads.ContainerStartContext;
import com.google.android.music.mix.MixDescriptor;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class AutoValue_MixDescriptor extends C$AutoValue_MixDescriptor {
    public static final Parcelable.Creator<AutoValue_MixDescriptor> CREATOR = new Parcelable.Creator<AutoValue_MixDescriptor>() { // from class: com.google.android.music.mix.AutoValue_MixDescriptor.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_MixDescriptor createFromParcel(Parcel in) {
            return new AutoValue_MixDescriptor(in.readLong(), in.readInt() == 0 ? in.readString() : null, in.readLong(), (MixDescriptor.Type) Enum.valueOf(MixDescriptor.Type.class, in.readString()), in.readInt() == 0 ? in.readString() : null, in.readInt() == 0 ? in.readString() : null, in.readInt() == 1, in.readInt() == 0 ? in.readString() : null, (ContainerStartContext) in.readParcelable(MixDescriptor.class.getClassLoader()), in.readInt() == 1);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_MixDescriptor[] newArray(int size) {
            return new AutoValue_MixDescriptor[size];
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_MixDescriptor(final long localSeedId, final String remoteSeedId, final long localRadioId, final MixDescriptor.Type type, final String name, final String artLocation, final boolean recommendation, final String searchEntryContext, final ContainerStartContext startContext, final boolean lockerOnly) {
        new C$$AutoValue_MixDescriptor(localSeedId, remoteSeedId, localRadioId, type, name, artLocation, recommendation, searchEntryContext, startContext, lockerOnly) { // from class: com.google.android.music.mix.$AutoValue_MixDescriptor
            @Override // com.google.android.music.mix.C$$AutoValue_MixDescriptor
            public String toString() {
                long localSeedId2 = getLocalSeedId();
                String remoteSeedId2 = getRemoteSeedId();
                long localRadioId2 = getLocalRadioId();
                String valueOf = String.valueOf(getType());
                String name2 = getName();
                String artLocation2 = getArtLocation();
                boolean isRecommendation = isRecommendation();
                String searchEntryContext2 = getSearchEntryContext();
                String valueOf2 = String.valueOf(getStartContext());
                boolean isLockerOnly = isLockerOnly();
                StringBuilder sb = new StringBuilder(String.valueOf(remoteSeedId2).length() + 212 + String.valueOf(valueOf).length() + String.valueOf(name2).length() + String.valueOf(artLocation2).length() + String.valueOf(searchEntryContext2).length() + String.valueOf(valueOf2).length());
                sb.append("$AutoValue_MixDescriptor{localSeedId=");
                sb.append(localSeedId2);
                sb.append(", remoteSeedId=");
                sb.append(remoteSeedId2);
                sb.append(", localRadioId=");
                sb.append(localRadioId2);
                sb.append(", type=");
                sb.append(valueOf);
                sb.append(", name=");
                sb.append(name2);
                sb.append(", artLocation=");
                sb.append(artLocation2);
                sb.append(", recommendation=");
                sb.append(isRecommendation);
                sb.append(", searchEntryContext=");
                sb.append(searchEntryContext2);
                sb.append(", startContext=");
                sb.append(valueOf2);
                sb.append(", lockerOnly=");
                sb.append(isLockerOnly);
                sb.append("}");
                return sb.toString();
            }

            @Override // com.google.android.music.mix.C$$AutoValue_MixDescriptor
            public int hashCode() {
                return (isLockerOnly() ? 1231 : 1237) ^ ((((getType().hashCode() ^ (((int) ((((getRemoteSeedId() == null ? 0 : getRemoteSeedId().hashCode()) ^ (((int) (1000003 ^ ((getLocalSeedId() >>> 32) ^ getLocalSeedId()))) * 1000003)) * 1000003) ^ ((getLocalRadioId() >>> 32) ^ getLocalRadioId()))) * 1000003)) * 1000003) ^ (getName() != null ? getName().hashCode() : 0)) * 1000003);
            }

            @Override // com.google.android.music.mix.C$$AutoValue_MixDescriptor
            public boolean equals(Object o) {
                if (o == this) {
                    return true;
                }
                if (o instanceof MixDescriptor) {
                    MixDescriptor mixDescriptor = (MixDescriptor) o;
                    return getLocalSeedId() == mixDescriptor.getLocalSeedId() && (getRemoteSeedId() != null ? getRemoteSeedId().equals(mixDescriptor.getRemoteSeedId()) : mixDescriptor.getRemoteSeedId() == null) && getLocalRadioId() == mixDescriptor.getLocalRadioId() && getType().equals(mixDescriptor.getType()) && (getName() != null ? getName().equals(mixDescriptor.getName()) : mixDescriptor.getName() == null) && isLockerOnly() == mixDescriptor.isLockerOnly();
                }
                return false;
            }
            public void writeToParcel(Parcel parcel, int i) {  }
            public int describeContents() { return 0; }
        };
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(getLocalSeedId());
        if (getRemoteSeedId() == null) {
            dest.writeInt(1);
        } else {
            dest.writeInt(0);
            dest.writeString(getRemoteSeedId());
        }
        dest.writeLong(getLocalRadioId());
        dest.writeString(getType().name());
        if (getName() == null) {
            dest.writeInt(1);
        } else {
            dest.writeInt(0);
            dest.writeString(getName());
        }
        if (getArtLocation() == null) {
            dest.writeInt(1);
        } else {
            dest.writeInt(0);
            dest.writeString(getArtLocation());
        }
        dest.writeInt(isRecommendation() ? 1 : 0);
        if (getSearchEntryContext() == null) {
            dest.writeInt(1);
        } else {
            dest.writeInt(0);
            dest.writeString(getSearchEntryContext());
        }
        dest.writeParcelable(getStartContext(), flags);
        dest.writeInt(isLockerOnly() ? 1 : 0);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
