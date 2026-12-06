package com.google.android.music.utils;

import android.text.TextUtils;
import com.google.common.base.Preconditions;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public class MetajamIdUtils {
    private static final Pattern LOCKER_ID_PATTERN = Pattern.compile("[a-z0-9]+-[a-z0-9-]+");

    /* loaded from: classes2.dex */
    public enum IdType {
        ALBUM("B"),
        ARTIST("A"),
        CURATED_STATION("L"),
        TRACK("T"),
        PODCAST_EPISODE("D"),
        PODCAST_SERIES("I"),
        SITUATION("N");
        
        private final String mIdPrefix;

        IdType(String idPrefix) {
            Preconditions.checkArgument(idPrefix.equals(idPrefix.toUpperCase()));
            this.mIdPrefix = idPrefix;
        }

        public String getIdPrefix() {
            return this.mIdPrefix;
        }

        @Deprecated
        public String prependIdPrefixIfAbsent(String id) {
            if (!TextUtils.isEmpty(id) && !id.startsWith(getIdPrefix())) {
                String valueOf = String.valueOf(getIdPrefix());
                String valueOf2 = String.valueOf(id);
                return valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
            }
            return id;
        }
    }

    public static boolean isAlbum(String id) {
        return idIsForType(id, IdType.ALBUM);
    }

    public static boolean isArtist(String id) {
        return idIsForType(id, IdType.ARTIST);
    }

    public static boolean isCuratedStation(String id) {
        return idIsForType(id, IdType.CURATED_STATION);
    }

    public static boolean isPodcastEpisode(String id) {
        return idIsForType(id, IdType.PODCAST_EPISODE);
    }

    public static boolean isPodcastSeries(String id) {
        return idIsForType(id, IdType.PODCAST_SERIES);
    }

    public static boolean isSituation(String id) {
        return idIsForType(id, IdType.SITUATION);
    }

    public static boolean isTrack(String id) {
        return idIsForType(id, IdType.TRACK);
    }

    public static boolean isLockerTrackId(String id) {
        return LOCKER_ID_PATTERN.matcher(id).matches();
    }

    private static boolean idIsForType(String id, IdType idType) {
        return !TextUtils.isEmpty(id) && id.startsWith(idType.getIdPrefix());
    }
}
