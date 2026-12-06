package com.google.android.music.browse;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.music.log.Log;
import com.google.android.music.store.NautilusContentProviderHelper;
import com.google.android.music.store.TagNormalizer;

/* loaded from: classes.dex */
public abstract class MediaId {
    private static final String TAG = MediaId.class.getSimpleName();

    public abstract Uri getAlbumsUri();

    public abstract String getExtData();

    public abstract String getExtId();

    public abstract long getLocalId();

    public abstract String getMetajamId();

    public abstract String getName();

    public abstract int getQueuePosition();

    public abstract Uri getTracksUri();

    public abstract int getType();

    public String exportAsString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        sb.append(1);
        sb.append(", ");
        sb.append(getType());
        sb.append(", ");
        sb.append(getLocalId());
        sb.append(", ");
        sb.append(getQueuePosition());
        sb.append(", ");
        sb.append(encode(getName()));
        sb.append(", ");
        sb.append(encode(getMetajamId()));
        sb.append(", ");
        sb.append(encode(getExtId()));
        sb.append(", ");
        sb.append(encode(getExtData()));
        sb.append(", ");
        sb.append(getTracksUri() == null ? "<null>" : encode(getTracksUri().toString()));
        sb.append(", ");
        sb.append(getAlbumsUri() != null ? encode(getAlbumsUri().toString()) : "<null>");
        sb.append("]");
        return sb.toString();
    }

    public static MediaId newAlbumMediaId(long albumId, String metajamId, String name, Uri tracksUri) {
        return new AutoValue_MediaId(3, albumId, 0, name, metajamId, null, null, tracksUri, null);
    }

    public static MediaId newArtistMediaId(long id, String name, String metajamId, Uri tracksUri) {
        return newArtistMediaId(id, name, metajamId, tracksUri, null);
    }

    public static MediaId newArtistMediaId(long id, String name, String metajamId, final Uri tracksUri, final Uri albumsUri) {
        if (TextUtils.isEmpty(name)) {
            throw new IllegalArgumentException("Artist name cannot be empty");
        }
        return new AutoValue_MediaId(9, id, 0, name, metajamId, null, null, tracksUri, albumsUri);
    }

    public static MediaId newAutoPlaylistMediaId(long playListId, Uri tracksUri) {
        return new AutoValue_MediaId(1, playListId, 0, null, null, null, null, tracksUri, null);
    }

    public static MediaId newLuckyRadioMediaId() {
        return new AutoValue_MediaId(6, 42L, 0, null, null, null, null, null, null);
    }

    static MediaId newRecentsMediaId() {
        return new AutoValue_MediaId(13, 42L, 0, null, null, null, null, null, null);
    }

    static MediaId newListenNowMediaId() {
        return new AutoValue_MediaId(14, 42L, 0, null, null, null, null, null, null);
    }

    public static MediaId newNautilusAlbumMediaId(long localId, String metajamId, String name, final Uri tracksUri) {
        if (localId < 0 || localId == 42) {
            StringBuilder sb = new StringBuilder(37);
            sb.append("invalid local ID ");
            sb.append(localId);
            throw new IllegalArgumentException(sb.toString());
        } else if (TextUtils.isEmpty(metajamId)) {
            throw new IllegalArgumentException("metajamId is required");
        } else {
            return new AutoValue_MediaId(4, localId, 0, name, metajamId, null, null, tracksUri, null);
        }
    }

    public static MediaId newNautilusAlbumMediaId(TagNormalizer tagNormalizer, long localId, String metajamId, String name, String artist, final Uri trackUri) {
        return newNautilusAlbumMediaId(getValidAlbumId(tagNormalizer, localId, name, artist), metajamId, name, trackUri);
    }

    public static MediaId newPlaylistMediaId(long id, String name, String playlistType, Uri tracksUri, String shareToken) {
        return new AutoValue_MediaId(0, id, 0, name, null, playlistType, shareToken, tracksUri, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static MediaId newPodcastSeriesMediaId(String name, String seriesMetajamId) {
        if (seriesMetajamId == null) {
            throw new IllegalArgumentException("seriesMetajamId is required");
        }
        return new AutoValue_MediaId(11, 42L, 0, name, seriesMetajamId, null, null, null, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static MediaId newPodlistMediaId(String name, String podlistMetajamId) {
        if (podlistMetajamId == null) {
            throw new IllegalArgumentException("podlistMetajamId is required");
        }
        return new AutoValue_MediaId(12, 42L, 0, name, podlistMetajamId, null, null, null, null);
    }

    public static MediaId newRadioMediaId(long localRadioId, String name, String seedId, String seedType) {
        return new AutoValue_MediaId(5, localRadioId, 0, name, null, seedId, seedType, null, null);
    }

    public static MediaId newSharedWithMePlaylistMediaId(String sharedToken, String name, String artUrl, Uri tracksUri) {
        if (TextUtils.isEmpty(sharedToken)) {
            throw new IllegalArgumentException("sharedToken is required");
        }
        return new AutoValue_MediaId(2, 42L, 0, name, null, sharedToken, artUrl, tracksUri, null);
    }

    public static MediaId newTrackMediaId(long id, int queuePosition, String name, String containerId, String containerType, final String metajamId) {
        return new AutoValue_MediaId(10, id, queuePosition, name, metajamId, containerId, containerType, null, null);
    }

    public static MediaId newWoodstockMediaId(String metajamId, String name, Uri tracksUri) {
        if (TextUtils.isEmpty(metajamId)) {
            throw new IllegalArgumentException("metajamId is required");
        }
        return new AutoValue_MediaId(8, 42L, 0, name, metajamId, null, null, tracksUri, null);
    }

    public static MediaId newNonPlayableMediaId(String name) {
        return new AutoValue_MediaId(16, 42L, 0, name, null, null, null, null, null);
    }

    public static MediaId parseFromExportString(String s) {
        if (s == null || s.length() < 2) {
            Log.e(TAG, "parseFromExportString: String too short");
            return null;
        }
        String[] split = s.substring(1, s.length() - 1).split(", ");
        if (split != null) {
            if (split.length == 1) {
                String[] split2 = s.split("/");
                if (split2 == null) {
                    return null;
                }
                String str = split2[split2.length - 1];
                if (str.equals("recents")) {
                    return newRecentsMediaId();
                }
                if (!str.equals("listen_now")) {
                    return null;
                }
                return newListenNowMediaId();
            } else if (split.length == 10) {
                try {
                    if (Integer.parseInt(split[0].trim()) != 1) {
                        Log.e(TAG, "parseFromExportString: only supports MediaId v1");
                        return null;
                    }
                    try {
                        int parseInt = Integer.parseInt(split[1].trim());
                        long parseLong = Long.parseLong(split[2].trim());
                        int parseInt2 = Integer.parseInt(split[3].trim());
                        String decode = decode(split[4].trim());
                        String decode2 = decode(split[5].trim());
                        String decode3 = decode(split[6].trim());
                        String decode4 = decode(split[7].trim());
                        String decode5 = decode(split[8].trim());
                        Uri parse = TextUtils.isEmpty(decode5) ? null : Uri.parse(decode5);
                        String decode6 = decode(split[9].trim());
                        return new AutoValue_MediaId(parseInt, parseLong, parseInt2, decode, decode2, decode3, decode4, parse, TextUtils.isEmpty(decode6) ? null : Uri.parse(decode6));
                    } catch (NumberFormatException e) {
                        Log.e(TAG, "parseFromExportString: Invalid numeric items");
                        return null;
                    }
                } catch (NumberFormatException e2) {
                    Log.e(TAG, "parseFromExportString: Invalid version");
                    return null;
                }
            } else {
                Log.e(TAG, "parseFromExportString: Invalid number of items");
                return null;
            }
        }
        Log.e(TAG, "parseFromExportString: items are null");
        return null;
    }

    private static String encode(String value) {
        if (value == null) {
            return "<null>";
        }
        return Uri.encode(value);
    }

    private static String decode(String encodedValue) {
        if (!encodedValue.equals("<null>")) {
            return Uri.decode(encodedValue);
        }
        return null;
    }

    private static long getValidAlbumId(TagNormalizer normalizer, long localId, String albumName, String albumArtist) {
        if (localId == 42 || localId < 0) {
            return NautilusContentProviderHelper.generateLocalIdForNautilusAlbum(normalizer, albumName, albumArtist);
        }
        return localId;
    }
}
