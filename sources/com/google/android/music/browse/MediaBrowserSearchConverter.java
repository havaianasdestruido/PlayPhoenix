package com.google.android.music.browse;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.media.MediaBrowserCompat;
import android.support.v4.media.MediaDescriptionCompat;
import android.text.TextUtils;
import com.google.android.music.Feature;
import com.google.android.music.R;
import com.google.android.music.document.Document;
import com.google.android.music.log.Log;
import com.google.android.music.provider.contracts.AlbumContract;
import com.google.android.music.provider.contracts.ArtistContract;
import com.google.android.music.provider.contracts.AudioContract;
import com.google.android.music.search.SearchClusterInfo;
import com.google.android.music.search.SearchCursor;
import com.google.android.music.store.ExplicitType;
import com.google.android.music.store.MediaArtUtils;
import com.google.android.music.store.MusicContent;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.MetajamIdUtils;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class MediaBrowserSearchConverter {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.BROWSE);
    private final Context mContext;

    public MediaBrowserSearchConverter(final Context context) {
        this.mContext = context;
    }

    public List<MediaBrowserCompat.MediaItem> convert(final ColumnIndexableCursor cursor, final boolean provideClusterMapping, int maxClusterSize) {
        ArrayList arrayList;
        int count = cursor.getCount();
        if (LOGV) {
            StringBuilder sb = new StringBuilder(37);
            sb.append("parseCursor, numResults = ");
            sb.append(count);
            Log.d("MediaBrowserSearchConverter", sb.toString());
        }
        if (count == 0) {
            return Collections.emptyList();
        }
        SearchCursor searchCursor = new SearchCursor(cursor);
        int clusterCount = searchCursor.getClusterCount();
        if (LOGV) {
            StringBuilder sb2 = new StringBuilder(25);
            sb2.append("numClusters = ");
            sb2.append(clusterCount);
            Log.d("MediaBrowserSearchConverter", sb2.toString());
        }
        if (provideClusterMapping) {
            arrayList = new ArrayList();
        } else {
            arrayList = null;
        }
        ArrayList arrayList2 = new ArrayList(cursor.getCount());
        int i = 0;
        for (int i2 = 0; i2 < clusterCount; i2++) {
            SearchClusterInfo clusterInfo = searchCursor.getClusterInfo(i2);
            if (LOGV) {
                String valueOf = String.valueOf(clusterInfo);
                StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf).length() + 10);
                sb3.append("cluster = ");
                sb3.append(valueOf);
                Log.d("MediaBrowserSearchConverter", sb3.toString());
            }
            if (supportClusterConversion(clusterInfo.getType())) {
                Iterator<Document> it = searchCursor.getClusterIterable(this.mContext, i2).iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    Document next = it.next();
                    MediaBrowserCompat.MediaItem buildMediaItemByDoc = buildMediaItemByDoc(next);
                    if (buildMediaItemByDoc == null) {
                        if (LOGV) {
                            String valueOf2 = String.valueOf(next);
                            StringBuilder sb4 = new StringBuilder(String.valueOf(valueOf2).length() + 40);
                            sb4.append("Cannot convert Document = ");
                            sb4.append(valueOf2);
                            sb4.append(", to MediaItem");
                            Log.w("MediaBrowserSearchConverter", sb4.toString());
                        }
                    } else {
                        i3++;
                        arrayList2.add(buildMediaItemByDoc);
                    }
                    if (maxClusterSize != -1 && i3 >= maxClusterSize) {
                        break;
                    }
                }
                if (provideClusterMapping) {
                    arrayList.add(MediaClusterMappingInfo.newBuilder().setTitle(clusterInfo.getName()).setStartIndex(i + 1).setEndIndex(i + i3).build());
                }
                i += i3;
            }
        }
        if (LOGV) {
            int size = arrayList2.size();
            StringBuilder sb5 = new StringBuilder(31);
            sb5.append("num of MediaItems = ");
            sb5.append(size);
            Log.d("MediaBrowserSearchConverter", sb5.toString());
        }
        ArrayList arrayList3 = new ArrayList(arrayList2.size());
        if (provideClusterMapping) {
            arrayList3.add(createClusterInfoMediaItem(arrayList));
        }
        arrayList3.addAll(arrayList2);
        return arrayList3;
    }

    private boolean supportClusterConversion(final int type) {
        return type == 3 || type == 2 || type == 4 || type == 1 || type == 6 || type == 9;
    }

    MediaBrowserCompat.MediaItem buildMediaItemByDoc(final Document doc) {
        MediaId newAlbumMediaId;
        Uri topSongsByArtistUri;
        Uri uri;
        Uri nautilusAudioUri;
        Uri stripUri;
        int matchMediaItemTypeByDocumentType = MediaItemExtras.matchMediaItemTypeByDocumentType(doc.getType());
        MediaDescriptionCompat.Builder builder = new MediaDescriptionCompat.Builder();
        ExplicitType explicitType = doc.getExplicitType();
        int i = 1;
        boolean z = explicitType != null && explicitType.getContentType() == 1;
        Bundle bundle = new Bundle();
        bundle.putBoolean("com.google.android.music.mediasession.extra.EXTRA_MEDIA_IS_EXPLICIT", z);
        if (MediaBrowserService.isAutoUiMode(this.mContext.getResources()) && Feature.isAutoMediaApiEnabled(this.mContext)) {
            bundle.putString("android.media.browse.CONTENT_STYLE_GROUP_TITLE_HINT", mapTypeToCategoryTitle(doc.getType()));
        }
        builder.setDescription(doc.getDescription()).setTitle(doc.getTitle()).setExtras(bundle);
        String artUrl = doc.getArtUrl();
        switch (AnonymousClass1.$SwitchMap$com$google$android$music$document$Document$Type[doc.getType().ordinal()]) {
            case 1:
                if (MetajamIdUtils.isAlbum(doc.getAlbumMetajamId())) {
                    newAlbumMediaId = MediaId.newNautilusAlbumMediaId(doc.getAlbumId(), doc.getAlbumMetajamId(), doc.getAlbumName(), AlbumContract.getAudioInNautilusAlbumUri(doc.getAlbumMetajamId()));
                } else if (doc.getAlbumId() > 0) {
                    newAlbumMediaId = MediaId.newAlbumMediaId(doc.getAlbumId(), doc.getAlbumMetajamId(), doc.getAlbumName(), AlbumContract.getAudioInAlbumUri(doc.getAlbumId()));
                } else {
                    String albumMetajamId = doc.getAlbumMetajamId();
                    StringBuilder sb = new StringBuilder(String.valueOf(albumMetajamId).length() + 50);
                    sb.append("supposed albumMetajamId = ");
                    sb.append(albumMetajamId);
                    sb.append(" is not album metajamId!");
                    Log.w("MediaBrowserSearchConverter", sb.toString());
                    newAlbumMediaId = MediaId.newAlbumMediaId(doc.getAlbumId(), "", doc.getAlbumName(), null);
                }
                builder.setSubtitle(doc.getAlbumName()).setDescription(doc.getArtistName());
                break;
            case 2:
                String artistMetajamId = doc.getArtistMetajamId();
                if (doc.getArtistId() > 0) {
                    topSongsByArtistUri = ArtistContract.getAudioByArtistUri(doc.getArtistId(), "name");
                } else {
                    topSongsByArtistUri = ArtistContract.getTopSongsByArtistUri(artistMetajamId);
                }
                if (artistMetajamId != null) {
                    uri = ArtistContract.getAlbumsByNautilusArtistsUri(artistMetajamId);
                } else {
                    uri = null;
                }
                newAlbumMediaId = MediaId.newArtistMediaId(doc.getArtistId(), doc.getArtistName(), artistMetajamId, topSongsByArtistUri, uri);
                builder.setSubtitle(doc.getArtistName());
                break;
            case 3:
                if (TextUtils.isEmpty(doc.getTrackMetajamId())) {
                    nautilusAudioUri = AudioContract.getAudioUri(doc.getId());
                } else {
                    nautilusAudioUri = AudioContract.getNautilusAudioUri(doc.getTrackMetajamId());
                }
                newAlbumMediaId = MediaId.newTrackMediaId(doc.getId(), 0, doc.getTitle(), BrowserUtil.getContainerId(nautilusAudioUri), String.valueOf(10), doc.getTrackMetajamId());
                builder.setSubtitle(doc.getArtistName()).setDescription(doc.getAlbumName());
                i = 2;
                break;
            case 4:
                newAlbumMediaId = BrowserUtil.getPlayableIdForPlaylist(doc.getPlaylistType(), doc.getId(), doc.getPlaylistName(), doc.getPlaylistShareToken(), artUrl, MusicContent.Playlists.getPlaylistTracksUri(doc.getId(), doc.getPlaylistShareToken(), doc.getPlaylistType()));
                builder.setSubtitle(doc.getPlaylistOwnerName());
                if (LOGV) {
                    String valueOf = String.valueOf(doc);
                    String valueOf2 = String.valueOf(newAlbumMediaId);
                    String exportAsString = newAlbumMediaId.exportAsString();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf).length() + 45 + String.valueOf(valueOf2).length() + String.valueOf(exportAsString).length());
                    sb2.append("Convert playlist, doc = ");
                    sb2.append(valueOf);
                    sb2.append(";\nmediaId = ");
                    sb2.append(valueOf2);
                    sb2.append(";\n val = ");
                    sb2.append(exportAsString);
                    Log.d("MediaBrowserSearchConverter", sb2.toString());
                    break;
                }
                break;
            case 5:
                newAlbumMediaId = MediaId.newRadioMediaId(doc.getId(), doc.getTitle(), doc.getRadioSeedId(), String.valueOf(doc.getRadioSeedType()));
                break;
            case 6:
                newAlbumMediaId = MediaId.newPodcastSeriesMediaId(doc.getPodcastSeriesTitle(), doc.getPodcastSeriesId());
                i = 2;
                break;
            case 7:
                newAlbumMediaId = MediaId.newPodlistMediaId(doc.getTitle(), doc.getPodcastPodlistId());
                i = 2;
                break;
            default:
                newAlbumMediaId = null;
                i = 0;
                break;
        }
        if (newAlbumMediaId == null) {
            return null;
        }
        builder.setMediaId(newAlbumMediaId.exportAsString());
        if (Feature.isAutoMediaApiEnabled(this.mContext)) {
            if (artUrl == null) {
                stripUri = MediaArtUtils.buildArtUri(newAlbumMediaId.exportAsString());
            } else {
                stripUri = stripUri(Uri.parse(artUrl));
            }
            builder.setIconUri(stripUri);
        }
        MediaDescriptionCompat build = builder.build();
        MediaItemExtras.addMediaType(build, matchMediaItemTypeByDocumentType);
        Preconditions.checkNotNull(build.getExtras(), "Extras must not be null.");
        if (!TextUtils.isEmpty(artUrl)) {
            BrowserUtil.addExtras(build.getExtras(), newAlbumMediaId, Uri.parse(artUrl));
        } else {
            BrowserUtil.addExtras(build.getExtras(), newAlbumMediaId);
        }
        if (Feature.isAutoMediaApiEnabled(this.mContext)) {
            i |= 2;
        }
        return new MediaBrowserCompat.MediaItem(build, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.browse.MediaBrowserSearchConverter$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$document$Document$Type;

        static {
            int[] iArr = new int[Document.Type.values().length];
            $SwitchMap$com$google$android$music$document$Document$Type = iArr;
            try {
                iArr[Document.Type.ALBUM.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.ARTIST.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.TRACK.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.PLAYLIST.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.RADIO.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.PODCAST_SERIES.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.PODCAST_PODLIST.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.NAUTILUS_GENRE.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.GENRE.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.ALL_SONGS_GENRE.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.ALL_SONGS_ARTIST.ordinal()] = 11;
            } catch (NoSuchFieldError e11) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.VIDEO.ordinal()] = 12;
            } catch (NoSuchFieldError e12) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.SITUATION.ordinal()] = 13;
            } catch (NoSuchFieldError e13) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.PODCAST_EPISODE.ordinal()] = 14;
            } catch (NoSuchFieldError e14) {
            }
        }
    }

    private String mapTypeToCategoryTitle(Document.Type type) {
        int mapTypeToStringResource = mapTypeToStringResource(type);
        if (mapTypeToStringResource == 0) {
            return "";
        }
        return this.mContext.getString(mapTypeToStringResource);
    }

    private int mapTypeToStringResource(Document.Type type) {
        switch (AnonymousClass1.$SwitchMap$com$google$android$music$document$Document$Type[type.ordinal()]) {
            case 1:
                return R.string.albums_title;
            case 2:
                return R.string.artists_title;
            case 3:
                return R.string.tracks_title;
            case 4:
                return R.string.playlists_title;
            case 5:
                return R.string.radio_stations_title;
            case 6:
            case 7:
            case 14:
                return R.string.mbs_podcasts_title;
            case 8:
            case 9:
                return R.string.genres_title;
            case 10:
            case 11:
                return R.string.mbs_all_songs_title;
            case 12:
                return R.string.videos_cluster_title;
            case 13:
                return R.string.situations_cluster_title;
            default:
                String valueOf = String.valueOf(type);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 16);
                sb.append("Unexpected type=");
                sb.append(valueOf);
                Log.w("MediaBrowserSearchConverter", sb.toString());
                return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static MediaBrowserCompat.MediaItem createClusterInfoMediaItem(final ArrayList<MediaClusterMappingInfo> clusters) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("EXTRA_SEARCH_CLUSTER_MAPPING", MediaClusterMappingInfo.toBundleArrayList(clusters));
        return new MediaBrowserCompat.MediaItem(new MediaDescriptionCompat.Builder().setMediaId("clustersInfo").setExtras(bundle).build(), 0);
    }

    private static Uri stripUri(Uri uri) {
        return Uri.parse(uri.toString().split("\u001f")[0]);
    }
}
