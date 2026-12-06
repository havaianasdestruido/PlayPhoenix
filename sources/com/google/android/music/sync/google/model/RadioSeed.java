package com.google.android.music.sync.google.model;

import android.support.v4.util.Pair;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class RadioSeed extends GenericJson {
    @Key("albumId")
    public String mAlbumId;
    @Key("artistId")
    public String mArtistId;
    @Key("curatedStationId")
    public String mCuratedStationId;
    @Key("genreId")
    public String mGenreId;
    @Key("playlistShareToken")
    public String mPlaylistShareToken;
    @Key("seedType")
    public int mSeedType;
    @Key("trackId")
    public String mTrackId;
    @Key("trackLockerId")
    public String mTrackLockerId;

    public static int remoteSeedTypeToSchemaValue(int remoteValue) {
        if (remoteValue != 3) {
            if (remoteValue != 4) {
                return remoteValue;
            }
            return 3;
        }
        return 4;
    }

    public static int remoteSeedTypeFromSchemaValue(int schemaValue) {
        if (schemaValue != 3) {
            if (schemaValue != 4) {
                return schemaValue;
            }
            return 3;
        }
        return 4;
    }

    public static RadioSeed createRadioSeed(String sourceId, int schemaSeedType) {
        RadioSeed radioSeed = new RadioSeed();
        int remoteSeedTypeFromSchemaValue = remoteSeedTypeFromSchemaValue(schemaSeedType);
        radioSeed.mSeedType = remoteSeedTypeFromSchemaValue;
        switch (remoteSeedTypeFromSchemaValue) {
            case 1:
                radioSeed.mTrackLockerId = sourceId;
                break;
            case 2:
                radioSeed.mTrackId = sourceId;
                break;
            case 3:
            case 7:
                radioSeed.mArtistId = sourceId;
                break;
            case 4:
                radioSeed.mAlbumId = sourceId;
                break;
            case 5:
                radioSeed.mGenreId = sourceId;
                break;
            case 6:
                break;
            case 8:
                radioSeed.mPlaylistShareToken = sourceId;
                break;
            case 9:
                radioSeed.mCuratedStationId = sourceId;
                break;
            default:
                StringBuilder sb = new StringBuilder(39);
                sb.append("Unsupported schemaSeedType: ");
                sb.append(schemaSeedType);
                throw new IllegalArgumentException(sb.toString());
        }
        return radioSeed;
    }

    public Pair<String, Integer> getSourceIdAndType() {
        int remoteSeedTypeToSchemaValue = remoteSeedTypeToSchemaValue(this.mSeedType);
        Pair<String, Integer> pair = null;
        switch (this.mSeedType) {
            case 1:
                pair = new Pair<>(this.mTrackLockerId, Integer.valueOf(remoteSeedTypeToSchemaValue));
                break;
            case 2:
                pair = new Pair<>(this.mTrackId, Integer.valueOf(remoteSeedTypeToSchemaValue));
                break;
            case 3:
            case 7:
                pair = new Pair<>(this.mArtistId, Integer.valueOf(remoteSeedTypeToSchemaValue));
                break;
            case 4:
                pair = new Pair<>(this.mAlbumId, Integer.valueOf(remoteSeedTypeToSchemaValue));
                break;
            case 5:
                pair = new Pair<>(this.mGenreId, Integer.valueOf(remoteSeedTypeToSchemaValue));
                break;
            case 6:
                pair = new Pair<>(null, Integer.valueOf(remoteSeedTypeToSchemaValue));
                break;
            case 8:
                pair = new Pair<>(this.mPlaylistShareToken, Integer.valueOf(remoteSeedTypeToSchemaValue));
                break;
            case 9:
                pair = new Pair<>(this.mCuratedStationId, Integer.valueOf(remoteSeedTypeToSchemaValue));
                break;
            default:
                if (this.mTrackLockerId != null) {
                    pair = new Pair<>(this.mTrackLockerId, Integer.valueOf(remoteSeedTypeToSchemaValue(1)));
                    break;
                } else if (this.mTrackId != null) {
                    pair = new Pair<>(this.mTrackId, Integer.valueOf(remoteSeedTypeToSchemaValue(2)));
                    break;
                } else if (this.mAlbumId != null) {
                    pair = new Pair<>(this.mAlbumId, Integer.valueOf(remoteSeedTypeToSchemaValue(4)));
                    break;
                } else if (this.mArtistId != null) {
                    pair = new Pair<>(this.mArtistId, Integer.valueOf(remoteSeedTypeToSchemaValue(3)));
                    break;
                } else if (this.mGenreId != null) {
                    pair = new Pair<>(this.mGenreId, Integer.valueOf(remoteSeedTypeToSchemaValue(5)));
                    break;
                } else if (this.mPlaylistShareToken != null) {
                    pair = new Pair<>(this.mPlaylistShareToken, Integer.valueOf(remoteSeedTypeToSchemaValue(8)));
                    break;
                } else if (this.mCuratedStationId != null) {
                    return new Pair<>(this.mCuratedStationId, Integer.valueOf(remoteSeedTypeToSchemaValue(9)));
                }
                break;
        }
        if (pair == null) {
            throw new IllegalArgumentException("Seed is empty");
        }
        return pair;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isValidForUpstreamInsert() {
        if (this.mTrackLockerId == null && this.mTrackId == null) {
            if (!((this.mAlbumId != null) | (this.mArtistId != null)) && this.mGenreId == null && this.mPlaylistShareToken == null && this.mCuratedStationId == null) {
                return false;
            }
        }
        return true;
    }
}
