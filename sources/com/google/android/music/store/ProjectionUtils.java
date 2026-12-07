package com.google.android.music.store;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.music.api.PublicContentProviderConstants;
import com.google.android.music.cloudclient.AlbumJson;
import com.google.android.music.cloudclient.ArtistJson;
import com.google.android.music.cloudclient.ExploreEntityGroupJson;
import com.google.android.music.cloudclient.ExploreEntityJson;
import com.google.android.music.cloudclient.FetchRadioStationAnnotationResponseJson;
import com.google.android.music.cloudclient.ImageRefJson;
import com.google.android.music.cloudclient.ListenNowBestGuessResponseJson;
import com.google.android.music.cloudclient.MusicGenreJson;
import com.google.android.music.cloudclient.PodcastBrowseHierarchyJson;
import com.google.android.music.cloudclient.SituationJson;
import com.google.android.music.cloudclient.StationCategoryJson;
import com.google.android.music.cloudclient.TopChartHeaderJson;
import com.google.android.music.cloudclient.YoutubeVideoJson;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.provider.contracts.BestGuessContract;
import com.google.android.music.provider.contracts.PodcastSeriesContract;
import com.google.android.music.store.MusicContent;
import com.google.android.music.sync.google.model.RadioSeed;
import com.google.android.music.sync.google.model.SyncablePlaylist;
import com.google.android.music.sync.google.model.SyncablePlaylistEntry;
import com.google.android.music.sync.google.model.SyncableRadioStation;
import com.google.android.music.sync.google.model.Track;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.MusicUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class ProjectionUtils {
    private static Map<Class, ColumnMappings> sProjectionMaps = new HashMap();

    static {
        ColumnMappings columnMappings = new ColumnMappings();
        columnMappings.putField("Album", "album");
        columnMappings.putField("AlbumArtist", "albumArtist");
        columnMappings.putField("Artist", "artist");
        columnMappings.putField("duration", "durationMillis");
        columnMappings.putValue("hasLocal", 0);
        columnMappings.putValue("hasRemote", 1);
        columnMappings.putField("searchName", "title");
        columnMappings.putField("searchSortName", "title");
        columnMappings.putField("year", "year");
        columnMappings.putValue("searchType", 8);
        columnMappings.putField("Album", "album");
        columnMappings.putField("AlbumArtist", "albumArtist");
        columnMappings.putField("Artist", "artist");
        columnMappings.putField("duration", "durationMillis");
        columnMappings.putValue("hasLocal", 0);
        columnMappings.putValue("hasRemote", 1);
        columnMappings.putField("year", "year");
        columnMappings.putField("Title", "title");
        columnMappings.putValue("topChartType", 8);
        columnMappings.putField("album", "album");
        columnMappings.putField("AlbumArtist", "albumArtist");
        columnMappings.putField("CanonicalAlbum", "album");
        columnMappings.putField("artistSort", "artist");
        columnMappings.putField("composer", "composer");
        columnMappings.putField("duration", "durationMillis");
        columnMappings.putField("Genre", "genre");
        columnMappings.putField("title", "title");
        columnMappings.putField("CanonicalName", "title");
        columnMappings.putField("artist", "artist");
        columnMappings.putField("track", "trackNumber");
        columnMappings.putField("year", "year");
        columnMappings.putField("StoreAlbumId", "albumId");
        columnMappings.putField("StoreId", "storeId");
        columnMappings.putValue("isAllPersistentNautilus", 0);
        columnMappings.putField("Size", "estimatedSize");
        columnMappings.putField("suggest_text_1", "title");
        columnMappings.putField("suggest_text_2", "album");
        sProjectionMaps.put(Track.class, columnMappings);
        ColumnMappings columnMappings2 = new ColumnMappings();
        columnMappings2.putField("Album", "name");
        columnMappings2.putField("AlbumArtist", "albumArtist");
        columnMappings2.putValue("AlbumId", 0);
        columnMappings2.putField("Artist", "artist");
        columnMappings2.putValue("hasLocal", 0);
        columnMappings2.putValue("hasRemote", 1);
        columnMappings2.putField("searchName", "name");
        columnMappings2.putField("searchSortName", "name");
        columnMappings2.putValue("searchType", 7);
        columnMappings2.putField("Album", "name");
        columnMappings2.putField("AlbumArtist", "albumArtist");
        columnMappings2.putField("AlbumId", "albumId");
        columnMappings2.putField("Artist", "artist");
        columnMappings2.putValue("hasLocal", 0);
        columnMappings2.putValue("hasRemote", 1);
        columnMappings2.putValue("topChartType", 7);
        columnMappings2.putField("album_name", "name");
        columnMappings2.putField("album_art", "albumArtRef");
        columnMappings2.putValue("album_id", 0);
        columnMappings2.putField("album_sort", "name");
        columnMappings2.putField("album_artist", "albumArtist");
        columnMappings2.putField("album_artist_sort", "albumArtist");
        columnMappings2.putField("StoreAlbumId", "albumId");
        columnMappings2.putValue("hasPersistNautilus", 0);
        columnMappings2.putField("album_year", "year");
        columnMappings2.putField("album_description", "description");
        columnMappings2.putField("suggest_text_1", "name");
        columnMappings2.putField("suggest_text_2", "albumArtist");
        columnMappings2.putField("suggest_icon_1", "albumArtRef");
        columnMappings2.putField("artworkUrl", "albumArtRef");
        sProjectionMaps.put(AlbumJson.class, columnMappings2);
        ColumnMappings columnMappings3 = new ColumnMappings();
        columnMappings3.putField("AlbumArtist", "name");
        columnMappings3.putField("Artist", "name");
        columnMappings3.putValue("hasLocal", 0);
        columnMappings3.putValue("hasRemote", 1);
        columnMappings3.putField("searchName", "name");
        columnMappings3.putField("searchSortName", "name");
        columnMappings3.putValue("searchType", 6);
        columnMappings3.putField("artist", "name");
        columnMappings3.putField("artistSort", "name");
        columnMappings3.putField("ArtistMetajamId", "artistId");
        columnMappings3.putField("suggest_text_1", "name");
        columnMappings3.putField("suggest_icon_1", "artistArtRef");
        columnMappings3.putField("artworkUrl", "artistArtRef");
        columnMappings3.putField("description", "artistBio");
        sProjectionMaps.put(ArtistJson.class, columnMappings3);
        ColumnMappings columnMappings4 = new ColumnMappings();
        columnMappings4.putField("_id", "id");
        columnMappings4.putField("title", "title");
        columnMappings4.putField("description", "description");
        sProjectionMaps.put(ExploreEntityGroupJson.class, columnMappings4);
        ColumnMappings columnMappings5 = new ColumnMappings();
        columnMappings5.putField("genreServerId", "id");
        columnMappings5.putField("name", "name");
        columnMappings5.putField("parentGenreId", "parentId");
        columnMappings5.putValue("searchType", 9);
        columnMappings5.putField("searchName", "name");
        sProjectionMaps.put(MusicGenreJson.class, columnMappings5);
        ColumnMappings columnMappings6 = new ColumnMappings();
        columnMappings6.putField(MusicContent.SharedWithMePlaylist.CREATION_TIMESTAMP, "creationTimestamp");
        columnMappings6.putField(MusicContent.SharedWithMePlaylist.LAST_MODIFIED_TIMESTAMP, "lastModifiedTimestamp");
        columnMappings6.putField(MusicContent.SharedWithMePlaylist.NAME, "name");
        columnMappings6.putField(MusicContent.SharedWithMePlaylist.SHARE_TOKEN, "shareToken");
        columnMappings6.putField(MusicContent.SharedWithMePlaylist.OWNER_NAME, "ownerName");
        columnMappings6.putField(MusicContent.SharedWithMePlaylist.DESCRIPTION, "description");
        columnMappings6.putField(MusicContent.SharedWithMePlaylist.OWNER_PROFILE_PHOTO_URL, "ownerProfilePhotoUrl");
        columnMappings6.putField("searchName", "name");
        columnMappings6.putValue("searchType", 4);
        columnMappings6.putField(PublicContentProviderConstants.Account.NAME_COLUMN, "name");
        columnMappings6.putField("ShareToken", "shareToken");
        columnMappings6.putField("OwnerName", "ownerName");
        columnMappings6.putField("Description", "description");
        columnMappings6.putField("OwnerProfilePhotoUrl", "ownerProfilePhotoUrl");
        columnMappings6.putField("type", "type");
        sProjectionMaps.put(SyncablePlaylist.class, columnMappings6);
        ColumnMappings columnMappings7 = new ColumnMappings();
        columnMappings7.putField("situation_id", "id");
        columnMappings7.putField("situation_title", "title");
        columnMappings7.putField("situation_description", "description");
        columnMappings7.putField("situation_image_url", "imageUrl");
        columnMappings7.putField("situation_wide_image_url", "wideImageUrl");
        columnMappings7.putField("searchName", "title");
        columnMappings7.putField("searchSortName", "title");
        columnMappings7.putValue("searchType", 11);
        sProjectionMaps.put(SituationJson.class, columnMappings7);
        ColumnMappings columnMappings8 = new ColumnMappings();
        columnMappings8.putField("searchName", "name");
        columnMappings8.putField("radio_name", "name");
        columnMappings8.putField("radio_description", "description");
        columnMappings8.putValue("searchType", 10);
        sProjectionMaps.put(SyncableRadioStation.class, columnMappings8);
        ColumnMappings columnMappings9 = new ColumnMappings();
        columnMappings9.putField("category_id", "id");
        columnMappings9.putField("display_name", "displayName");
        sProjectionMaps.put(StationCategoryJson.class, columnMappings9);
        ColumnMappings columnMappings10 = new ColumnMappings();
        columnMappings10.putField("radio_name", "title");
        columnMappings10.putField("background_color", "imageBackgroundColor");
        columnMappings10.putField("radio_description", "description");
        columnMappings10.putField("profile_name", "profileName");
        columnMappings10.putField("podlist_title", "title");
        columnMappings10.putField("podlist_creator_name", "profileName");
        columnMappings10.putField("podlist_description", "description");
        sProjectionMaps.put(FetchRadioStationAnnotationResponseJson.StationAnnotation.class, columnMappings10);
        ColumnMappings columnMappings11 = new ColumnMappings();
        columnMappings11.putField("radio_page_cluster_type", "groupType");
        columnMappings11.putField("radio_page_cluster_title", "title");
        sProjectionMaps.put(FetchRadioStationAnnotationResponseJson.RelatedGroup.class, columnMappings11);
        ColumnMappings columnMappings12 = new ColumnMappings();
        columnMappings12.putField("series_id", "seriesId");
        columnMappings12.putField("series_title", "title");
        columnMappings12.putField("series_author", "author");
        columnMappings12.putField("series_description", "description");
        columnMappings12.putField("series_copyright", "copyright");
        columnMappings12.putField("series_total_num_episodes", "totalNumEpisodes");
        columnMappings12.putField("series_explicit_type", "explicitType");
        columnMappings12.putField("series_link", "link");
        columnMappings12.putValue("searchType", 12);
        columnMappings12.putField("series_continuation_token", "continuationToken");
        sProjectionMaps.put(com.google.android.music.cloudclient.PodcastSeries.class, columnMappings12);
        ColumnMappings columnMappings13 = new ColumnMappings();
        columnMappings13.putField("_id", "id");
        columnMappings13.putField("episode_id", "episodeId");
        columnMappings13.putField("episode_title", "title");
        columnMappings13.putField("episode_author", "author");
        columnMappings13.putField("episode_series_id", "seriesId");
        columnMappings13.putField("episode_series_title", "seriesTitle");
        columnMappings13.putField("episode_description", "description");
        columnMappings13.putField("episode_publication_timestamp", "publicationTimestampMillis");
        columnMappings13.putField("episode_order", "episodeOrder");
        columnMappings13.putField("episode_duration_ms", "durationMillis");
        columnMappings13.putField("episode_explicit_type", "explicitType");
        columnMappings13.putField("episode_last_played_position_ms", "lastPlayedPositionMillis");
        columnMappings13.putField("hasLocal", "hasLocal");
        columnMappings13.putValue("episode_downloaded", 0);
        sProjectionMaps.put(com.google.android.music.cloudclient.PodcastEpisode.class, columnMappings13);
        ColumnMappings columnMappings14 = new ColumnMappings();
        columnMappings14.putUnprefixedField("category_display_title", "displayName");
        columnMappings14.putUnprefixedField("category_id", "id");
        sProjectionMaps.put(PodcastBrowseHierarchyJson.PodcastBrowseCategory.class, columnMappings14);
    }

    public static String encodeArtUrls(List<ImageRefJson> artUrls) {
        if (artUrls != null && !artUrls.isEmpty()) {
            int size = artUrls.size();
            String[] strArr = new String[size];
            for (int i = 0; i < size; i++) {
                strArr[i] = artUrls.get(i).mUrl;
            }
            return MusicUtils.encodeStringArray(strArr);
        }
        return null;
    }

    public static List<ImageRefJson> decodeArtUrls(String urls) {
        String[] decodeStringArray = MusicUtils.decodeStringArray(urls);
        if (decodeStringArray == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList(decodeStringArray.length);
        for (String str : decodeStringArray) {
            ImageRefJson imageRefJson = new ImageRefJson();
            imageRefJson.mUrl = str;
            arrayList.add(imageRefJson);
        }
        return arrayList;
    }

    private static boolean putEncodedArtUrlsInRow(Object[] row, int i, List<ImageRefJson> artUrls) {
        String encodeArtUrls = encodeArtUrls(artUrls);
        if (!TextUtils.isEmpty(encodeArtUrls)) {
            row[i] = encodeArtUrls;
            return true;
        }
        return false;
    }

    public static Object[] project(PodcastBrowseHierarchyJson.PodcastBrowseCategory browseCategory, String[] cols) {
        if (browseCategory == null) {
            return null;
        }
        ColumnMappings columnMappings = sProjectionMaps.get(browseCategory.getClass());
        Object[] objArr = new Object[cols.length];
        for (int i = 0; i < cols.length; i++) {
            if (columnMappings.hasColumn(cols[i])) {
                objArr[i] = columnMappings.evaluate(browseCategory, cols[i]);
            }
        }
        return objArr;
    }

    public static Object[] project(com.google.android.music.cloudclient.PodcastEpisode episode, String[] cols) {
        if (episode == null) {
            return null;
        }
        ColumnMappings columnMappings = sProjectionMaps.get(episode.getClass());
        Object[] objArr = new Object[cols.length];
        for (int i = 0; i < cols.length; i++) {
            if (columnMappings.hasColumn(cols[i])) {
                objArr[i] = columnMappings.evaluate(episode, cols[i]);
            } else if ("episode_art".equals(cols[i])) {
                putEncodedArtUrlsInRow(objArr, i, episode.mArt);
            }
        }
        return objArr;
    }

    public static Object[] project(com.google.android.music.cloudclient.PodcastSeries series, String[] cols) {
        if (series == null) {
            return null;
        }
        ColumnMappings columnMappings = sProjectionMaps.get(series.getClass());
        Object[] objArr = new Object[cols.length];
        for (int i = 0; i < cols.length; i++) {
            if (columnMappings.hasColumn(cols[i])) {
                objArr[i] = columnMappings.evaluate(series, cols[i]);
            } else if ("series_sort_type".equals(cols[i])) {
                objArr[i] = PodcastSeriesContract.convertToContentProviderString(series.mSortType);
            } else if ("series_art".equals(cols[i])) {
                putEncodedArtUrlsInRow(objArr, i, series.mArt);
            } else if ("series_subscribed".equals(cols[i])) {
                objArr[i] = Integer.valueOf(series.mSubscribed ? 1 : 0);
            } else if ("series_autodownload".equals(cols[i])) {
                objArr[i] = Integer.valueOf(series.mAutodownload ? 1 : 0);
            } else if ("series_notify".equals(cols[i])) {
                objArr[i] = Integer.valueOf(series.mNotify ? 1 : 0);
            } else if ("hasLocal".equals(cols[i])) {
                objArr[i] = Integer.valueOf((series.hasCachedEpisodes() || series.hasDownloadedEpisodes()) ? 1 : 0);
            }
        }
        return objArr;
    }

    public static Object[] project(ArtistJson artist, String[] cols) {
        if (artist == null) {
            return null;
        }
        ColumnMappings columnMappings = sProjectionMaps.get(artist.getClass());
        Object[] objArr = new Object[cols.length];
        for (int i = 0; i < cols.length; i++) {
            if (columnMappings.hasColumn(cols[i])) {
                objArr[i] = columnMappings.evaluate(artist, cols[i]);
            } else if ("albumCount".equals(cols[i])) {
                if (artist.mAlbums != null) {
                    objArr[i] = Integer.valueOf(artist.mAlbums.size());
                }
            } else if ("artist_description_attr_source_title".equals(cols[i])) {
                if (artist.mDescriptionAttribution != null) {
                    objArr[i] = artist.mDescriptionAttribution.mSourceTitle;
                }
            } else if ("artist_description_attr_source_url".equals(cols[i])) {
                if (artist.mDescriptionAttribution != null) {
                    objArr[i] = artist.mDescriptionAttribution.mSourceUrl;
                }
            } else if ("artist_description_attr_license_title".equals(cols[i])) {
                if (artist.mDescriptionAttribution != null) {
                    objArr[i] = artist.mDescriptionAttribution.mLicenseTitle;
                }
            } else if ("artist_description_attr_license_url".equals(cols[i]) && artist.mDescriptionAttribution != null) {
                objArr[i] = artist.mDescriptionAttribution.mLicenseUrl;
            }
        }
        return objArr;
    }

    public static Object[] project(SyncablePlaylistEntry playlistEntry, String[] cols) {
        return project(playlistEntry.mTrack, cols);
    }

    public static Object[] project(AlbumJson album, String[] cols) {
        if (album == null) {
            return null;
        }
        ColumnMappings columnMappings = sProjectionMaps.get(album.getClass());
        Object[] objArr = new Object[cols.length];
        for (int i = 0; i < cols.length; i++) {
            if (columnMappings.hasColumn(cols[i])) {
                objArr[i] = columnMappings.evaluate(album, cols[i]);
            } else if ("itemCount".equals(cols[i]) || "SongCount".equals(cols[i])) {
                if (album.mTracks != null) {
                    objArr[i] = Integer.valueOf(album.mTracks.size());
                }
            } else if ("ArtistMetajamId".equals(cols[i])) {
                if (album.mArtistId != null && !album.mArtistId.isEmpty()) {
                    objArr[i] = album.mArtistId.get(0);
                }
            } else if ("album_description_attr_source_title".equals(cols[i])) {
                if (album.mDescriptionAttribution != null) {
                    objArr[i] = album.mDescriptionAttribution.mSourceTitle;
                }
            } else if ("album_description_attr_source_url".equals(cols[i])) {
                if (album.mDescriptionAttribution != null) {
                    objArr[i] = album.mDescriptionAttribution.mSourceUrl;
                }
            } else if ("album_description_attr_license_title".equals(cols[i])) {
                if (album.mDescriptionAttribution != null) {
                    objArr[i] = album.mDescriptionAttribution.mLicenseTitle;
                }
            } else if ("album_description_attr_license_url".equals(cols[i])) {
                if (album.mDescriptionAttribution != null) {
                    objArr[i] = album.mDescriptionAttribution.mLicenseUrl;
                }
            } else if ("Domain".equals(cols[i])) {
                ContentIdentifier.Domain domain = ContentIdentifier.Domain.DEFAULT;
                if (ConfigUtils.isWoodstockUser()) {
                    domain = ContentIdentifier.Domain.WOODSTOCK;
                } else if (ConfigUtils.isNautilusEnabled()) {
                    domain = ContentIdentifier.Domain.NAUTILUS;
                }
                objArr[i] = domain;
            } else if ("album_artist_profile_image".equals(cols[i])) {
                if (album.mArtistImages != null && !album.mArtistImages.isEmpty() && album.mArtistImages.get(0) != null) {
                    objArr[i] = album.mArtistImages.get(0).mUrl;
                }
            } else if ("explicitType".equals(cols[i]) || "topChartExplicitType".equals(cols[i]) || "AlbumExplicitType".equals(cols[i])) {
                objArr[i] = Integer.valueOf(ExplicitType.fromCloudType(album.mAlbumExplicitType).getContentType());
            }
        }
        return objArr;
    }

    public static Object[] project(Track track, String[] cols) {
        if (track == null) {
            return null;
        }
        ColumnMappings columnMappings = sProjectionMaps.get(track.getClass());
        Object[] objArr = new Object[cols.length];
        for (int i = 0; i < cols.length; i++) {
            if (columnMappings.hasColumn(cols[i])) {
                objArr[i] = columnMappings.evaluate(track, cols[i]);
            } else if ("Nid".equals(cols[i]) || "SourceId".equals(cols[i])) {
                objArr[i] = track.getNormalizedNautilusId();
            } else if ("ArtistMetajamId".equals(cols[i])) {
                if (track.mArtistId != null && !track.mArtistId.isEmpty()) {
                    objArr[i] = track.mArtistId.get(0);
                }
            } else if ("Domain".equals(cols[i])) {
                objArr[i] = Integer.valueOf(track.getDomain().getDBValue());
            } else if ("artworkUrl".equals(cols[i]) || "suggest_icon_1".equals(cols[i]) || "AlbumArtLocation".equals(cols[i])) {
                if (track.mAlbumArtRef != null && track.mAlbumArtRef.size() > 0) {
                    objArr[i] = track.mAlbumArtRef.get(0).mUrl;
                }
            } else if ("ArtistArtLocation".equals(cols[i])) {
                if (track.mArtistArtRef != null && !track.mArtistArtRef.isEmpty()) {
                    objArr[i] = track.mArtistArtRef.get(0).mUrl;
                }
            } else if ("trackAvailableForPurchase".equals(cols[i])) {
                if (track.mTrackAvailableForPurchase) {
                    objArr[i] = 1;
                } else {
                    objArr[i] = 0;
                }
            } else if ("trackAvailableForSubscription".equals(cols[i])) {
                if (track.mTrackAvailableForSubscription) {
                    objArr[i] = 1;
                } else {
                    objArr[i] = 0;
                }
            } else if ("Vid".equals(cols[i])) {
                if (track.mPrimaryVideo != null) {
                    objArr[i] = track.mPrimaryVideo.mId;
                }
            } else if ("VThumbnailUrl".equals(cols[i])) {
                if (track.mPrimaryVideo != null && track.mPrimaryVideo.mThumbnails != null && !track.mPrimaryVideo.mThumbnails.isEmpty() && !TextUtils.isEmpty(track.mPrimaryVideo.mThumbnails.get(0).mUrl)) {
                    objArr[i] = track.mPrimaryVideo.mThumbnails.get(0).mUrl;
                }
            } else if ("explicitType".equals(cols[i]) || "TrackExplicitType".equals(cols[i]) || "topChartExplicitType".equals(cols[i])) {
                objArr[i] = Integer.valueOf(ExplicitType.fromCloudType(track.mTrackExplicitType).getContentType());
            }
        }
        return objArr;
    }

    public static Object[] project(ExploreEntityGroupJson group, String[] cols) {
        if (group == null) {
            return null;
        }
        List<ExploreEntityJson> list = group.mEntities;
        ColumnMappings columnMappings = sProjectionMaps.get(group.getClass());
        Object[] objArr = new Object[cols.length];
        for (int i = 0; i < cols.length; i++) {
            if (columnMappings.hasColumn(cols[i])) {
                objArr[i] = columnMappings.evaluate(group, cols[i]);
            } else if ("size".equals(cols[i])) {
                objArr[i] = Integer.valueOf(list == null ? 0 : list.size());
            } else if ("groupType".equals(cols[i])) {
                if (list == null || list.isEmpty()) {
                    Log.w("ProjectionUtils", "Could not determine the entity type. Entity group empty.");
                } else {
                    ExploreEntityJson exploreEntityJson = list.get(0);
                    if (exploreEntityJson.mTrack != null) {
                        objArr[i] = 0;
                    } else if (exploreEntityJson.mAlbum != null) {
                        objArr[i] = 1;
                    } else if (exploreEntityJson.mPlaylist != null) {
                        objArr[i] = 3;
                    } else {
                        String valueOf = String.valueOf(exploreEntityJson);
                        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 37);
                        sb.append("Could not determine the entity type: ");
                        sb.append(valueOf);
                        Log.w("ProjectionUtils", sb.toString());
                    }
                }
            }
        }
        return objArr;
    }

    public static Object[] project(MusicGenreJson genre, String[] cols) {
        if (genre == null) {
            return null;
        }
        ColumnMappings columnMappings = sProjectionMaps.get(genre.getClass());
        Object[] objArr = new Object[cols.length];
        for (int i = 0; i < cols.length; i++) {
            if (columnMappings.hasColumn(cols[i])) {
                objArr[i] = columnMappings.evaluate(genre, cols[i]);
            } else if ("_id".equals(cols[i])) {
                objArr[i] = Long.valueOf(Store.generateId(genre.mId));
            } else if ("subgenreCount".equals(cols[i])) {
                objArr[i] = Integer.valueOf(genre.mChildren != null ? genre.mChildren.size() : 0);
            } else if ("genreArtUris".equals(cols[i])) {
                putEncodedArtUrlsInRow(objArr, i, genre.mImages);
            }
        }
        return objArr;
    }

    public static Object[] project(SyncablePlaylist sharedPlaylist, String[] cols) {
        if (sharedPlaylist == null) {
            return null;
        }
        ColumnMappings columnMappings = sProjectionMaps.get(sharedPlaylist.getClass());
        Object[] objArr = new Object[cols.length];
        for (int i = 0; i < cols.length; i++) {
            String str = cols[i];
            if (columnMappings.hasColumn(str)) {
                objArr[i] = columnMappings.evaluate(sharedPlaylist, str);
            } else if (MusicContent.SharedWithMePlaylist.ART_URL.equals(str) || "artworkUrl".equals(str)) {
                putEncodedArtUrlsInRow(objArr, i, sharedPlaylist.mArtUrls);
            } else if ("ListType".equals(str)) {
                objArr[i] = 70;
            } else if ("playlist_name".equals(str)) {
                Object evaluate = columnMappings.evaluate(sharedPlaylist, str);
                if (evaluate == null) {
                    evaluate = columnMappings.evaluate(sharedPlaylist, "name");
                }
                objArr[i] = evaluate;
            } else if ("playlist_share_token".equals(str)) {
                Object evaluate2 = columnMappings.evaluate(sharedPlaylist, str);
                if (evaluate2 == null) {
                    evaluate2 = columnMappings.evaluate(sharedPlaylist, "shareToken");
                }
                objArr[i] = evaluate2;
            }
        }
        return objArr;
    }

    public static Object[] project(SituationJson situation, String[] cols) {
        if (situation == null) {
            return null;
        }
        ColumnMappings columnMappings = sProjectionMaps.get(situation.getClass());
        Object[] objArr = new Object[cols.length];
        for (int i = 0; i < cols.length; i++) {
            if (columnMappings.hasColumn(cols[i])) {
                objArr[i] = columnMappings.evaluate(situation, cols[i]);
            } else if ("_id".equals(cols[i])) {
                if (!TextUtils.isEmpty(situation.mId)) {
                    objArr[i] = Long.valueOf(Store.generateId(situation.mId));
                }
            } else if ("situation_has_subsituations".equals(cols[i])) {
                objArr[i] = Integer.valueOf((situation.mSituations == null || situation.mSituations.isEmpty()) ? 0 : 1);
            } else if ("situation_contains_podlists".equals(cols[i])) {
                objArr[i] = Integer.valueOf(situationContainsPodlists(situation) ? 1 : 0);
            }
        }
        return objArr;
    }

    private static boolean situationContainsPodlists(SituationJson situation) {
        if (situation == null) {
            return false;
        }
        boolean z = true;
        if (situation.mSituations != null && !situation.mSituations.isEmpty()) {
            for (SituationJson situationJson : situation.mSituations) {
                z &= situationContainsPodlists(situationJson);
            }
            return z;
        } else if (situation.mStations == null || situation.mStations.isEmpty()) {
            return false;
        } else {
            boolean z2 = true;
            for (SyncableRadioStation syncableRadioStation : situation.mStations) {
                z2 &= syncableRadioStation.mContentTypes != null && syncableRadioStation.mContentTypes.contains(2);
            }
            return z2;
        }
    }

    public static Object[] project(StationCategoryJson categoryJson, String[] cols) {
        if (categoryJson == null) {
            return null;
        }
        ColumnMappings columnMappings = sProjectionMaps.get(categoryJson.getClass());
        Object[] objArr = new Object[cols.length];
        for (int i = 0; i < cols.length; i++) {
            if (columnMappings.hasColumn(cols[i])) {
                objArr[i] = columnMappings.evaluate(categoryJson, cols[i]);
            } else if ("category_has_sub_categories".equals(cols[i])) {
                objArr[i] = Integer.valueOf(!categoryJson.isEmpty() ? 1 : 0);
            } else if ("_id".equals(cols[i])) {
                objArr[i] = categoryJson.mId;
            }
        }
        return objArr;
    }

    public static Object[] project(SyncableRadioStation radioStation, String[] cols) {
        if (radioStation == null) {
            return null;
        }
        ColumnMappings columnMappings = sProjectionMaps.get(radioStation.getClass());
        Object[] objArr = new Object[cols.length];
        for (int i = 0; i < cols.length; i++) {
            if (columnMappings.hasColumn(cols[i])) {
                objArr[i] = columnMappings.evaluate(radioStation, cols[i]);
            } else if ("radio_id".equals(cols[i])) {
                objArr[i] = radioStation.mRemoteId;
            } else if ("radio_art".equals(cols[i]) || "artworkUrl".equals(cols[i])) {
                if (!putEncodedArtUrlsInRow(objArr, i, radioStation.mImageUrls) && !TextUtils.isEmpty(radioStation.mImageUrl)) {
                    objArr[i] = radioStation.mImageUrl;
                }
            } else if ("radio_seed_source_id".equals(cols[i])) {
                objArr[i] = radioStation.mSeed.getSourceIdAndType().first;
            } else if ("radio_seed_source_type".equals(cols[i])) {
                objArr[i] = radioStation.mSeed.getSourceIdAndType().second;
            } else if ("radio_is_in_library".equals(cols[i])) {
                objArr[i] = Integer.valueOf(radioStation.mIsInLibrary ? 1 : 0);
            } else if ("radio_art_composite_square".equals(cols[i])) {
                ImageRefJson findImage = ImageRefJson.findImage(radioStation.mArtComposites, 1);
                objArr[i] = findImage == null ? null : findImage.mUrl;
            } else if ("radio_art_composite_wide".equals(cols[i])) {
                ImageRefJson findImage2 = ImageRefJson.findImage(radioStation.mArtComposites, 2);
                if (findImage2 == null) {
                    findImage2 = ImageRefJson.findImage(radioStation.mArtComposites, 4);
                }
                objArr[i] = findImage2 == null ? null : findImage2.mUrl;
            } else if ("radio_content_type".equals(cols[i])) {
                if (radioStation.mContentTypes != null) {
                    objArr[i] = Integer.valueOf(MusicContent.RadioStations.getRadioContentTypeFromServerContentType(radioStation.mContentTypes.get(0).intValue()));
                } else {
                    objArr[i] = null;
                }
            } else if ("radio_content_category".equals(cols[i])) {
                if (radioStation.mAdTargeting != null && radioStation.mAdTargeting.mKeywords != null) {
                    objArr[i] = radioStation.mAdTargeting.mKeywords.get(0);
                } else {
                    objArr[i] = null;
                }
            }
        }
        return objArr;
    }

    public static Object[] project(YoutubeVideoJson video, String[] cols) {
        if (video == null) {
            return null;
        }
        Object[] objArr = new Object[cols.length];
        for (int i = 0; i < cols.length; i++) {
            if ("Vid".equals(cols[i])) {
                if (!TextUtils.isEmpty(video.mId)) {
                    objArr[i] = video.mId;
                }
            } else if ("VThumbnailUrl".equals(cols[i])) {
                if (!TextUtils.isEmpty(video.mId) && video.mThumbnails != null && !video.mThumbnails.isEmpty() && !TextUtils.isEmpty(video.mThumbnails.get(0).mUrl)) {
                    objArr[i] = video.mThumbnails.get(0).mUrl;
                }
            } else if ("videoTitle".equals(cols[i])) {
                if (!TextUtils.isEmpty(video.mTitle)) {
                    objArr[i] = video.mTitle;
                }
            } else if ("_id".equals(cols[i])) {
                if (!TextUtils.isEmpty(video.mId)) {
                    objArr[i] = Long.valueOf(Store.generateId(video.mId));
                }
            } else if ("searchType".equals(cols[i])) {
                objArr[i] = 13;
            }
        }
        return objArr;
    }

    public static Object[] project(FetchRadioStationAnnotationResponseJson.StationAnnotation stationAnnotation, String[] cols) {
        ImageRefJson findImage;
        if (stationAnnotation == null) {
            return null;
        }
        ColumnMappings columnMappings = sProjectionMaps.get(stationAnnotation.getClass());
        Object[] objArr = new Object[cols.length];
        String str = null;
        Integer num = null;
        for (int i = 0; i < cols.length; i++) {
            String str2 = cols[i];
            if (columnMappings.hasColumn(str2)) {
                objArr[i] = columnMappings.evaluate(stationAnnotation, str2);
            } else if ("station_image_url".equals(str2)) {
                List<ImageRefJson> list = stationAnnotation.mStationImageRefs;
                List<ImageRefJson> findImages = ImageRefJson.findImages(list, 1);
                if (findImages != null) {
                    objArr[i] = MusicUtils.encodeImageRef(findImages);
                } else if (list != null && list.get(0) != null) {
                    objArr[i] = list.get(0).mUrl;
                }
            } else if ("radio_profile_image".equals(str2) || "podlist_creator_image".equals(str2)) {
                List<ImageRefJson> list2 = stationAnnotation.mProfileOwnerImages;
                ImageRefJson findImage2 = ImageRefJson.findImage(list2, 1);
                if (findImage2 != null) {
                    objArr[i] = findImage2.mUrl;
                } else if (list2 != null && list2.get(0) != null) {
                    objArr[i] = list2.get(0).mUrl;
                }
            } else if ("header_art_image".equals(str2)) {
                List<ImageRefJson> findImages2 = ImageRefJson.findImages(stationAnnotation.mHeaderArtImages, 2);
                if (!findImages2.isEmpty()) {
                    objArr[i] = MusicUtils.encodeImageRef(findImages2);
                } else {
                    objArr[i] = null;
                }
            } else if ("background_image_square_url".equals(str2) || "podlist_composite_art_square".equals(str2)) {
                if (stationAnnotation.mAlbumQuilt != null && (findImage = ImageRefJson.findImage(stationAnnotation.mAlbumQuilt.mArtworks, 1)) != null) {
                    objArr[i] = findImage.mUrl;
                }
            } else if ("background_image_wide_url".equals(str2) || "podlist_composite_art_wide".equals(str2)) {
                if (stationAnnotation.mAlbumQuilt != null) {
                    List<ImageRefJson> list3 = stationAnnotation.mAlbumQuilt.mArtworks;
                    ImageRefJson findImage3 = ImageRefJson.findImage(list3, 2);
                    if (findImage3 != null) {
                        objArr[i] = findImage3.mUrl;
                    } else {
                        ImageRefJson findImage4 = ImageRefJson.findImage(list3, 4);
                        if (findImage4 != null) {
                            objArr[i] = findImage4.mUrl;
                        }
                    }
                }
            } else if ("radio_art".equals(cols[i]) || "podlist_artwork_location".equals(str2)) {
                putEncodedArtUrlsInRow(objArr, i, stationAnnotation.mStationImageRefs);
            } else if ("radio_content_type".equals(cols[i])) {
                if (stationAnnotation.mSeedMetadata != null && stationAnnotation.mSeedMetadata.mStation != null && stationAnnotation.mSeedMetadata.mStation.mContentTypes != null) {
                    objArr[i] = Integer.valueOf(MusicContent.RadioStations.getRadioContentTypeFromServerContentType(stationAnnotation.mSeedMetadata.mStation.mContentTypes.get(0).intValue()));
                } else {
                    objArr[i] = null;
                }
            } else if ("radio_content_category".equals(cols[i])) {
                if (stationAnnotation.mSeedMetadata != null && stationAnnotation.mSeedMetadata.mStation != null && stationAnnotation.mSeedMetadata.mStation.mAdTargeting != null && stationAnnotation.mSeedMetadata.mStation.mAdTargeting.mKeywords != null) {
                    objArr[i] = stationAnnotation.mSeedMetadata.mStation.mAdTargeting.mKeywords.get(0);
                } else {
                    objArr[i] = null;
                }
            } else if ("seedMetadata".equals(str2) && stationAnnotation.mSeedMetadata != null && stationAnnotation.mSeedMetadata.mStation != null && stationAnnotation.mSeedMetadata.mStation.mSeed != null) {
                RadioSeed radioSeed = stationAnnotation.mSeedMetadata.mStation.mSeed;
                String str3 = radioSeed.mCuratedStationId;
                num = Integer.valueOf(radioSeed.mSeedType);
                str = str3;
            }
        }
        addValueToRow(objArr, cols, "radio_seed_source_id", str);
        addValueToRow(objArr, cols, "radio_seed_source_type", num);
        return objArr;
    }

    private static void addValueToRow(final Object[] row, final String[] cols, final String key, final Object val) {
        int indexOf;
        if (val != null && (indexOf = Arrays.asList(cols).indexOf(key)) != -1 && row[indexOf] == null) {
            row[indexOf] = val;
        }
    }

    public static Object[] project(FetchRadioStationAnnotationResponseJson.RelatedGroup group, String[] cols) {
        if (group == null) {
            return null;
        }
        ColumnMappings columnMappings = sProjectionMaps.get(group.getClass());
        Object[] objArr = new Object[cols.length];
        for (int i = 0; i < cols.length; i++) {
            String str = cols[i];
            if (columnMappings.hasColumn(str)) {
                objArr[i] = columnMappings.evaluate(group, str);
            }
        }
        return objArr;
    }

    public static Object[] project(TopChartHeaderJson topChartHeaderJson, String[] cols) {
        ImageRefJson imageRefJson;
        if (topChartHeaderJson == null) {
            return null;
        }
        Object[] objArr = new Object[cols.length];
        for (int i = 0; i < cols.length; i++) {
            if ("header_art_url".equals(cols[i]) && (imageRefJson = topChartHeaderJson.mHeaderImage) != null) {
                objArr[i] = imageRefJson.mUrl;
            }
        }
        return objArr;
    }

    public static Object[] project(ListenNowBestGuessResponseJson bestGuess, String[] cols) {
        if (bestGuess == null || bestGuess.mBestGuess == null || !bestGuess.mBestGuess.isValid()) {
            return null;
        }
        Object[] objArr = new Object[cols.length];
        for (int i = 0; i < cols.length; i++) {
            if ("itemType".equals(cols[i])) {
                objArr[i] = Integer.valueOf(BestGuessContract.getItemTypeFromServerType(bestGuess.mBestGuess.mType));
            } else if ("StoreAlbumId".equals(cols[i])) {
                if (bestGuess.mBestGuess.mType == 2) {
                    objArr[i] = bestGuess.mBestGuess.mBestGuessItem.mBestGuessAlbum.mAlbumId.mMetajamId;
                } else {
                    objArr[i] = null;
                }
            } else if ("playlist_share_token".equals(cols[i])) {
                if (bestGuess.mBestGuess.mType == 3) {
                    objArr[i] = bestGuess.mBestGuess.mBestGuessItem.mBestGuessPlaylist.mPlaylistId.mShareToken;
                } else {
                    objArr[i] = null;
                }
            } else if ("radio_seed_source_id".equals(cols[i])) {
                if (bestGuess.mBestGuess.mType == 1) {
                    objArr[i] = bestGuess.mBestGuess.mBestGuessItem.mBestGuessRadio.mRadioStationId.mSeeds.get(0).getSourceIdAndType().first;
                } else {
                    objArr[i] = null;
                }
            } else if ("radio_seed_source_type".equals(cols[i])) {
                if (bestGuess.mBestGuess.mType == 1) {
                    objArr[i] = bestGuess.mBestGuess.mBestGuessItem.mBestGuessRadio.mRadioStationId.mSeeds.get(0).getSourceIdAndType().second;
                } else {
                    objArr[i] = null;
                }
            }
        }
        return objArr;
    }

    public static boolean isHasDifferentArtistProjection(String[] cols) {
        return cols != null && cols.length == 1 && cols[0].equals("HasDifferentTrackArtists");
    }

    public static boolean isFauxNautilusId(long id) {
        return id <= -100;
    }

    public static int generateFakeNumericIdForServerContent() {
        return (-((int) (Math.random() * 10000.0d))) - 100;
    }

    public static int generateStableFakeNumericIdForServerContent(String stableBaseString) {
        if (stableBaseString == null) {
            return generateFakeNumericIdForServerContent();
        }
        return ((Math.abs(stableBaseString.hashCode()) * (-1)) % 10000) - 100;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class ColumnMappings {
        private HashMap<String, String> mFieldsMap;
        private HashMap<String, Object> mValuesMap;

        private ColumnMappings() {
            this.mFieldsMap = new HashMap<>();
            this.mValuesMap = new HashMap<>();
        }

        public void putField(String column, String field) {
            if (TextUtils.isEmpty(column) || TextUtils.isEmpty(field)) {
                StringBuilder sb = new StringBuilder(String.valueOf(column).length() + 43 + String.valueOf(field).length());
                sb.append("Invalid ColumnMapping for column ");
                sb.append(column);
                sb.append(" to field ");
                sb.append(field);
                throw new IllegalArgumentException(sb.toString());
            }
            String upperCase = field.substring(0, 1).toUpperCase();
            String substring = field.length() > 1 ? field.substring(1) : "";
            StringBuilder sb2 = new StringBuilder(String.valueOf(upperCase).length() + 1 + String.valueOf(substring).length());
            sb2.append("m");
            sb2.append(upperCase);
            sb2.append(substring);
            this.mFieldsMap.put(column, sb2.toString());
        }

        public void putUnprefixedField(String column, String field) {
            if (TextUtils.isEmpty(column) || TextUtils.isEmpty(field)) {
                StringBuilder sb = new StringBuilder(String.valueOf(column).length() + 43 + String.valueOf(field).length());
                sb.append("Invalid ColumnMapping for column ");
                sb.append(column);
                sb.append(" to field ");
                sb.append(field);
                throw new IllegalArgumentException(sb.toString());
            }
            this.mFieldsMap.put(column, field);
        }

        public void putValue(String column, Object value) {
            if (TextUtils.isEmpty(column) || value == null) {
                String valueOf = String.valueOf(value);
                StringBuilder sb = new StringBuilder(String.valueOf(column).length() + 43 + String.valueOf(valueOf).length());
                sb.append("Invalid ColumnMapping for column ");
                sb.append(column);
                sb.append(" to value ");
                sb.append(valueOf);
                throw new IllegalArgumentException(sb.toString());
            }
            this.mValuesMap.put(column, value);
        }

        public boolean hasColumn(String column) {
            return this.mFieldsMap.containsKey(column) || this.mValuesMap.containsKey(column) || "_id".equals(column);
        }

        public Object evaluate(Object obj, String column) {
            if (obj == null) {
                throw new IllegalArgumentException("Source object is null.");
            }
            if (TextUtils.isEmpty(column)) {
                throw new IllegalArgumentException("Column name is empty.");
            }
            if (this.mValuesMap.containsKey(column)) {
                return this.mValuesMap.get(column);
            }
            if (this.mFieldsMap.containsKey(column)) {
                String str = this.mFieldsMap.get(column);
                try {
                    return obj.getClass().getField(str).get(obj);
                } catch (NoSuchFieldException e) {
                    Log.w("ProjectionUtils", String.format("Field %s doesn't exist on class %s", str, obj.getClass().getCanonicalName()));
                } catch (Exception e2) {
                    Log.w("ProjectionUtils", String.format("Couldn't get the value for field %s from an object of class %s", str, obj.getClass().getCanonicalName()));
                }
            }
            if ("_id".equals(column)) {
                return Integer.valueOf(ProjectionUtils.generateFakeNumericIdForServerContent());
            }
            return null;
        }
    }
}
