package com.google.android.music.store;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.util.Log;
import com.google.android.music.medialist.AlbumSongList;
import com.google.android.music.medialist.AutoPlaylistSongList;
import com.google.android.music.medialist.ExternalSongList;
import com.google.android.music.medialist.NautilusAlbumSongList;
import com.google.android.music.medialist.PlaylistSongList;
import com.google.android.music.medialist.PodcastSeriesEpisodeList;
import com.google.android.music.medialist.SelectedSongList;
import com.google.android.music.medialist.SharedWithMeSongList;
import com.google.android.music.medialist.SongList;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.store.MusicContent;

/* loaded from: classes2.dex */
public class QueueUtils {

    /* loaded from: classes2.dex */
    public static class ItemIdAndOrders {
        public final long mId;
        public final long mOrder;
        public final long mUnshuffledOrder;

        public ItemIdAndOrders(long id, long order, long unshuffledOrder) {
            this.mId = id;
            this.mOrder = order;
            this.mUnshuffledOrder = unshuffledOrder;
        }
    }

    public static void notifyChange(Context context) {
        context.getContentResolver().notifyChange(MusicContent.Queue.CONTENT_URI, (ContentObserver) null, false);
    }

    private static void logGetSongsNotImplemented(ContainerDescriptor.Type containerType) {
        Log.w("QueueUtils", String.format("getSongList for type=%s NOT IMPLEMENTED", containerType));
    }

    public static SongList getSongList(Context context, ContainerDescriptor.Type containerType, long containerId, String containerExtId, String name) {
        if (containerType == ContainerDescriptor.Type.SHARED_WITH_ME_PLAYLIST) {
            SharedWithMeSongList sharedWithMeSongList = new SharedWithMeSongList(-1L, containerExtId, name, null, null, null, null);
            addToDatabase(context, sharedWithMeSongList);
            return sharedWithMeSongList;
        }
        return getSongList(context, containerType, containerId, containerExtId);
    }

    public static SongList getSongList(Context context, ContainerDescriptor.Type containerType, long containerId, String containerExtId) {
        switch (AnonymousClass1.$SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[containerType.ordinal()]) {
            case 1:
                return new PlaylistSongList(containerId, null, 0, null, null, null, null, null, true);
            case 2:
                try {
                    return AutoPlaylistSongList.getAutoPlaylist(-4L, false, MusicPreferences.getMusicPreferences(context, new Object()));
                } finally {
                }
            case 3:
                try {
                    return AutoPlaylistSongList.getAutoPlaylist(-1L, false, MusicPreferences.getMusicPreferences(context, new Object()));
                } finally {
                }
            case 4:
                try {
                    return AutoPlaylistSongList.getAutoPlaylist(-5L, false, MusicPreferences.getMusicPreferences(context, new Object()));
                } finally {
                }
            case 5:
                try {
                    return AutoPlaylistSongList.getAutoPlaylist(-3L, false, MusicPreferences.getMusicPreferences(context, new Object()));
                } finally {
                }
            case 6:
                try {
                    return AutoPlaylistSongList.getAutoPlaylist(-2L, false, MusicPreferences.getMusicPreferences(context, new Object()));
                } finally {
                }
            case 7:
                return addToDatabase(context, new SharedWithMeSongList(-1L, containerExtId, null, null, null, null, null));
            case 8:
                return new AlbumSongList(containerId, true);
            case 9:
                return addToDatabase(context, new NautilusAlbumSongList(containerExtId));
            case 10:
                return addToDatabase(context, new PodcastSeriesEpisodeList(containerExtId));
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                logGetSongsNotImplemented(containerType);
                break;
            default:
                String valueOf = String.valueOf(containerType);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 25);
                sb.append("Unhandled containerType: ");
                sb.append(valueOf);
                Log.wtf("QueueUtils", sb.toString(), new Throwable());
                break;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.store.QueueUtils$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type;

        static {
            int[] iArr = new int[ContainerDescriptor.Type.values().length];
            $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type = iArr;
            try {
                iArr[ContainerDescriptor.Type.PLAYLIST.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.THUMBS_UP_PLAYLIST.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.RECENTLY_ADDED_PLAYLIST.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.CACHED_MUSIC_PLAYLIST.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.STORE_PLAYLIST.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.ALL_SONGS_MY_LIBRARY.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.SHARED_WITH_ME_PLAYLIST.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.ALBUM.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.NAUTILUS_ALBUM.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.PODCAST_SERIES.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.ARTIST.ordinal()] = 11;
            } catch (NoSuchFieldError e11) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.NAUTILUS_ARTIST.ordinal()] = 12;
            } catch (NoSuchFieldError e12) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.RADIO.ordinal()] = 13;
            } catch (NoSuchFieldError e13) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.LUCKY_RADIO.ordinal()] = 14;
            } catch (NoSuchFieldError e14) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.ALL_SONGS_IN_A_GENRE.ordinal()] = 15;
            } catch (NoSuchFieldError e15) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.ARTIST_SHUFFLE.ordinal()] = 16;
            } catch (NoSuchFieldError e16) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.WS_INSTANT_MIX.ordinal()] = 17;
            } catch (NoSuchFieldError e17) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.TOP_SONGS_ARTIST.ordinal()] = 18;
            } catch (NoSuchFieldError e18) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.TOP_SONGS_GENRE.ordinal()] = 19;
            } catch (NoSuchFieldError e19) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.TOP_SONGS_IN_ALL_ACCESS.ordinal()] = 20;
            } catch (NoSuchFieldError e20) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.SEARCH_RESULTS.ordinal()] = 21;
            } catch (NoSuchFieldError e21) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.SINGLE_SONG.ordinal()] = 22;
            } catch (NoSuchFieldError e22) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.NAUTILUS_SINGLE_SONG.ordinal()] = 23;
            } catch (NoSuchFieldError e23) {
            }
        }
    }

    private static SongList addToDatabase(Context context, ExternalSongList externalSongList) {
        long[] addToStore = externalSongList.addToStore(context, false);
        if (addToStore != null && addToStore.length > 0) {
            return new SelectedSongList(externalSongList.getContainerDescriptor(context), addToStore);
        }
        return null;
    }

    public static Cursor getTracksCursor(Context context, ContainerDescriptor.Type containerType, long containerId, String containerExtId) {
        SongList songList = getSongList(context, containerType, containerId, containerExtId);
        if (songList == null) {
            Log.w("QueueUtils", String.format("getTracksCursor: Failed to handle containerType=%s containerId=%s", containerType, Long.valueOf(containerId)));
            return null;
        }
        return songList.getSyncMediaCursor(context, new String[]{"audio_id"});
    }
}
