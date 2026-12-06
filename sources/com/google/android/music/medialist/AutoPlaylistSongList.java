package com.google.android.music.medialist;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Parcel;
import android.util.Log;
import com.google.android.music.activitymanagement.KeepOnManager;
import com.google.android.music.document.Document;
import com.google.android.music.document.DocumentFactory;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.store.MusicContent;
import com.google.android.music.store.TagNormalizer;
import com.google.android.music.store.ids.CanonicalIdConverter;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.LabelUtils;
import com.google.android.music.utils.MusicUtils;

/* loaded from: classes2.dex */
public abstract class AutoPlaylistSongList extends SongList {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.MEDIA_LIST);
    private static final String TAG = "AutoPlaylist";
    private final long mId;

    protected abstract int getListingNameResourceId();

    protected abstract int getTitleResourceId();

    public AutoPlaylistSongList(Parcel in) {
        super(in);
        this.mId = in.readLong();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.medialist.SongList, com.google.android.music.medialist.MediaList
    public void writeToParcelInternal(Parcel dest, int flags) {
        super.writeToParcelInternal(dest, flags);
        dest.writeLong(this.mId);
    }

    public static final AutoPlaylistSongList getAutoPlaylist(long autoPlaylistId, boolean preferenceSort, MusicPreferences prefs) {
        int i = 0;
        if (autoPlaylistId == -1) {
            if (preferenceSort) {
                i = prefs.getRecentlyAddedSongsSortOrder();
            }
            return new RecentlyAddedSongList(i);
        } else if (autoPlaylistId == -2) {
            if (preferenceSort) {
                i = prefs.getAllSongsSortOrder();
            }
            return new AllSongsList(i);
        } else if (autoPlaylistId == -3) {
            if (preferenceSort) {
                i = prefs.getStoreSongsSortOrder();
            }
            return new StoreSongList(i, true);
        } else if (autoPlaylistId == -4) {
            if (preferenceSort) {
                i = prefs.getThumbsUpSongsSortOrder();
            }
            return new ThumbsUpSongList(i);
        } else if (autoPlaylistId == -5) {
            if (preferenceSort) {
                i = prefs.getCachedMusicSongsSortOrder();
            }
            return new CachedMusicSongList(i);
        } else if (autoPlaylistId == -6) {
            if (preferenceSort) {
                i = prefs.getCachedMusicSongsSortOrder();
            }
            return new AllKeptAndCachedSongList(i);
        } else if (autoPlaylistId == -7) {
            if (preferenceSort) {
                i = prefs.getCachedMusicSongsSortOrder();
            }
            return new AllSideloadedSongsList(i);
        } else {
            StringBuilder sb = new StringBuilder(48);
            sb.append("Unexpected auto-playlist id:");
            sb.append(autoPlaylistId);
            throw new IllegalArgumentException(sb.toString());
        }
    }

    protected AutoPlaylistSongList(long id) {
        super(0, true, LOGV);
        this.mId = id;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AutoPlaylistSongList(int sortOrder, long id) {
        super(sortOrder, true, LOGV);
        this.mId = id;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AutoPlaylistSongList(int sortOrder, long id, boolean includeExternal) {
        super(sortOrder, true, includeExternal);
        this.mId = id;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AutoPlaylistSongList(int sortOrder, long id, boolean includeExternal, boolean shouldFilter) {
        super(sortOrder, shouldFilter, includeExternal);
        this.mId = id;
    }

    public long getId() {
        return this.mId;
    }

    public String getListingName(Context context) {
        return context.getString(getListingNameResourceId());
    }

    @Override // com.google.android.music.medialist.MediaList
    public String getName(Context context) {
        return context.getString(getTitleResourceId());
    }

    @Override // com.google.android.music.medialist.SongList
    public ContainerDescriptor getContainerDescriptor(Context context) {
        ContainerDescriptor.Type type;
        String name = getName(context);
        long j = this.mId;
        if (j == -3) {
            type = ContainerDescriptor.Type.STORE_PLAYLIST;
        } else if (j == -4) {
            type = ContainerDescriptor.Type.THUMBS_UP_PLAYLIST;
        } else if (j == -1) {
            type = ContainerDescriptor.Type.RECENTLY_ADDED_PLAYLIST;
        } else if (j == -2) {
            type = ContainerDescriptor.Type.ALL_SONGS_MY_LIBRARY;
        } else if (j == -5) {
            type = ContainerDescriptor.Type.CACHED_MUSIC_PLAYLIST;
        } else if (j == -6) {
            type = ContainerDescriptor.Type.KEPT_AND_CACHED_MUSIC_PLAYLIST;
        } else if (j == -7) {
            type = ContainerDescriptor.Type.ALL_SIDELOADED;
        } else {
            long j2 = this.mId;
            StringBuilder sb = new StringBuilder(50);
            sb.append("Unsupported auto playlist: id=");
            sb.append(j2);
            throw new IllegalStateException(sb.toString());
        }
        return ContainerDescriptor.newAutoPlaylistDescriptor(type, name);
    }

    @Override // com.google.android.music.medialist.MediaList
    public String getSecondaryName(Context context) {
        return LabelUtils.getPlaylistSecondaryLabel(context, 100);
    }

    @Override // com.google.android.music.medialist.MediaList
    public String[] getArgs() {
        return new String[]{Integer.toString(getSortOrder())};
    }

    @Override // com.google.android.music.medialist.MediaList
    public Uri getContentUri(Context context) {
        return MusicContent.AutoPlaylists.Members.getAutoPlaylistItemsUri(this.mId, getSortParam());
    }

    @Override // com.google.android.music.medialist.SongList
    public boolean supportsOfflineCaching(Context context) {
        if (LOGV) {
            long j = this.mId;
            StringBuilder sb = new StringBuilder(48);
            sb.append("supportsOfflineCaching: mId=");
            sb.append(j);
            Log.d(TAG, sb.toString());
            return true;
        }
        return true;
    }

    @Override // com.google.android.music.medialist.SongList
    public boolean containsRemoteItems(Context context) {
        if (LOGV) {
            long j = this.mId;
            StringBuilder sb = new StringBuilder(45);
            sb.append("containsRemoteItems: mId=");
            sb.append(j);
            Log.d(TAG, sb.toString());
        }
        return containsItems(context, new String[]{"hasRemote"});
    }

    private boolean containsItems(Context context, String[] cols) {
        ColumnIndexableCursor query = MusicUtils.query(context, MusicContent.AutoPlaylists.getAutoPlaylistUri(this.mId), cols, null, null, null);
        boolean z = LOGV;
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    if (query.getInt(0) == 1) {
                        z = true;
                    }
                    return z;
                }
            } finally {
                IOUtils.safeClose(query);
            }
        }
        long j = this.mId;
        StringBuilder sb = new StringBuilder(41);
        sb.append("Unknown playlist id: ");
        sb.append(j);
        Log.e(TAG, sb.toString());
        return LOGV;
    }

    @Override // com.google.android.music.medialist.SongList
    public KeepOnManager.Item getKeepOnManagerItem(Context context) {
        return KeepOnManager.Item.newBuilder().setType(2).setId(this.mId).build();
    }

    @Override // com.google.android.music.medialist.SongList
    public boolean hasMetaData() {
        return true;
    }

    @Override // com.google.android.music.medialist.SongList
    public void refreshMetaData(Context context) {
    }

    @Override // com.google.android.music.medialist.SongList
    public void registerMetaDataObserver(Context context, ContentObserver observer) {
        context.getContentResolver().registerContentObserver(MusicContent.CONTENT_URI, true, observer);
    }

    @Override // com.google.android.music.medialist.MediaList
    public boolean supportsArt() {
        return true;
    }

    @Override // com.google.android.music.medialist.SongList
    public Document makeDocument(Context context) {
        return DocumentFactory.makeAutoPlaylistDocument(this.mId);
    }

    @Override // com.google.android.music.medialist.SongList
    public String getCanonicalId(Context context, TagNormalizer tagNormalizer) {
        long id = getId();
        return new CanonicalIdConverter(context, tagNormalizer).generateNewCanonicalId(ContainerDescriptor.getAutoPlaylistTypeFromId(id), id, null, null);
    }

    @Override // com.google.android.music.medialist.SongList
    public boolean isRadioStation() {
        return LOGV;
    }

    @Override // com.google.android.music.medialist.SongList
    public MixDescriptor getMixDescriptor(Context context) {
        return null;
    }
}
