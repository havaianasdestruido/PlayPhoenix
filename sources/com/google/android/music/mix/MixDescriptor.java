package com.google.android.music.mix;

import android.content.Context;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.music.R;
import com.google.android.music.ads.ContainerStartContext;
import com.google.android.music.mix.C$$AutoValue_MixDescriptor;
import com.google.android.music.models.ValidationException;

/* loaded from: classes2.dex */
public abstract class MixDescriptor implements Parcelable {
    private static long INVALID_LOCAL_ID = -1;

    public abstract String getArtLocation();

    public abstract long getLocalRadioId();

    public abstract long getLocalSeedId();

    public abstract String getName();

    public abstract String getRemoteSeedId();

    public abstract String getSearchEntryContext();

    public abstract ContainerStartContext getStartContext();

    public abstract Type getType();

    public abstract boolean isLockerOnly();

    public abstract boolean isRecommendation();

    public abstract Builder toBuilder();

    /* loaded from: classes2.dex */
    public enum Type {
        RADIO,
        TRACK_SEED,
        ALBUM_SEED,
        ARTIST_SEED,
        GENRE_SEED,
        LUCKY_RADIO,
        ARTIST_SHUFFLE_SEED,
        PLAYLIST_SEED,
        CURATED_SEED;

        public boolean isPersistentSeed() {
            return this == TRACK_SEED || this == ALBUM_SEED || this == ARTIST_SEED || this == GENRE_SEED || this == PLAYLIST_SEED || this == CURATED_SEED;
        }
    }

    /* loaded from: classes2.dex */
    public static abstract class Builder {
        abstract MixDescriptor autoBuild();

        public abstract Builder setArtLocation(String artLocation);

        public abstract Builder setLocalRadioId(long localRadioId);

        public abstract Builder setLocalSeedId(long localSeedId);

        public abstract Builder setLockerOnly(boolean isLockerOnly);

        public abstract Builder setName(String name);

        public abstract Builder setRecommendation(boolean isRecommendation);

        public abstract Builder setRemoteSeedId(String remoteSeedId);

        public abstract Builder setSearchEntryContext(String searchEntryContext);

        public abstract Builder setStartContext(ContainerStartContext startContext);

        public abstract Builder setType(Type type);

        public MixDescriptor build() {
            MixDescriptor autoBuild = autoBuild();
            validate(autoBuild);
            return autoBuild;
        }

        private void validate(MixDescriptor descriptor) {
            if (!descriptor.hasLocalRadioId() && !descriptor.hasLocalSeedId() && !descriptor.hasRemoteSeedId() && descriptor.getType() != Type.LUCKY_RADIO) {
                throw new ValidationException("Mix descriptor must have at least one ID");
            }
        }
    }

    public static Builder builder() {
        return new C$$AutoValue_MixDescriptor.Builder().setLocalRadioId(INVALID_LOCAL_ID).setLocalSeedId(INVALID_LOCAL_ID).setRemoteSeedId("").setRecommendation(false).setLockerOnly(false);
    }

    public static MixDescriptor forLocalRadio(long localRadioId, String name, String artLocation, ContainerStartContext startContext, boolean isLockerOnly) {
        return builder().setLocalRadioId(localRadioId).setType(Type.RADIO).setName(name).setArtLocation(artLocation).setStartContext(startContext).setLockerOnly(isLockerOnly).build();
    }

    public static MixDescriptor forRemoteSeed(String remoteSeedId, Type type, String name, String artLocation, boolean isRecommendation, ContainerStartContext startContext) {
        return forRemoteSeed(remoteSeedId, type, name, artLocation, isRecommendation, startContext, false);
    }

    public static MixDescriptor forRemoteSeed(String remoteSeedId, Type type, String name, String artLocation, boolean isRecommendation, ContainerStartContext startContext, boolean isLockerOnly) {
        return builder().setRemoteSeedId(remoteSeedId).setType(type).setName(name).setArtLocation(artLocation).setRecommendation(isRecommendation).setStartContext(startContext).setLockerOnly(isLockerOnly).build();
    }

    public static MixDescriptor forImFeelingLuckyRadio(Context context) {
        return builder().setType(Type.LUCKY_RADIO).setName(context.getString(R.string.container_title_ifl)).build();
    }

    public boolean hasLocalRadioId() {
        return getLocalRadioId() > 0;
    }

    public boolean hasRemoteSeedId() {
        return !TextUtils.isEmpty(getRemoteSeedId());
    }

    public boolean hasLocalSeedId() {
        return getLocalSeedId() >= 0;
    }
}
