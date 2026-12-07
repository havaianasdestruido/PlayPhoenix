package com.google.android.music.store;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import android.accounts.Account;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.util.Log;
import com.google.android.gsf.Gservices;
import com.google.android.music.cloudclient.GetSharedPlaylistEntriesResponseJson;
import com.google.android.music.cloudclient.MusicCloud;
import com.google.android.music.cloudclient.Throttler;
import com.google.android.music.eventlog.MusicEventLogger;
import com.google.android.music.sync.google.model.SyncablePlaylist;
import com.google.android.music.sync.google.model.SyncablePlaylistEntry;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.DebugUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class SharedContentProviderHelper {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.CONTENT_PROVIDER);
    private static volatile boolean sLoggedThrottleEvent = false;
    private static Throttler sThrottler;
    private ContentCache mContentCache;
    private Context mContext;
    private MusicCloud mMusicCloud;
    private MusicEventLogger mMusicEventLogger;
    private Store mStore;

    public SharedContentProviderHelper(Context context, ContentCache contentCache, MusicCloud musicCloud, MusicEventLogger musicEventLogger, Store store) {
        this.mContext = context;
        this.mContentCache = contentCache;
        this.mMusicCloud = musicCloud;
        this.mMusicEventLogger = musicEventLogger;
        this.mStore = store;
    }

    private static synchronized Throttler getThrottler() {
        Throttler throttler;
        synchronized (SharedContentProviderHelper.class) {
            if (sThrottler == null) {
                sThrottler = new Throttler(ConfigUtils.getSharedPlaylistThrottleMillis(), ConfigUtils.getMaxNumberThrottledSharedPlaylists());
            }
            throttler = sThrottler;
        }
        return throttler;
    }

    public Cursor query(Uri uri, int matchUri, String[] projection) {
        SyncablePlaylist sharedSyncablePlaylist;
        MatrixCursor matrixCursor = new MatrixCursor(projection);
        String lastPathSegment = uri.getLastPathSegment();
        if (matchUri == 1901) {
            List<SyncablePlaylistEntry> sharedSyncablePlaylistEntries = getSharedSyncablePlaylistEntries(lastPathSegment);
            if (sharedSyncablePlaylistEntries == null) {
                return null;
            }
            if (MusicContentProvider.hasCount(projection)) {
                matrixCursor.addRow(new Object[]{Integer.valueOf(sharedSyncablePlaylistEntries.size())});
            } else {
                for (SyncablePlaylistEntry syncablePlaylistEntry : sharedSyncablePlaylistEntries) {
                    matrixCursor.addRow(ProjectionUtils.project(syncablePlaylistEntry, projection));
                }
            }
        } else if (matchUri == 1900 && (sharedSyncablePlaylist = getSharedSyncablePlaylist(lastPathSegment)) != null) {
            matrixCursor.addRow(ProjectionUtils.project(sharedSyncablePlaylist, projection));
        }
        return matrixCursor;
    }

    public Uri insert(int type, Uri uri) {
        Uri uri2;
        boolean parseBoolean = Boolean.parseBoolean(uri.getQueryParameter("addToLibrary"));
        String lastPathSegment = uri.getLastPathSegment();
        if (type != 1901) {
            uri2 = null;
        } else {
            List<SyncablePlaylistEntry> sharedSyncablePlaylistEntries = getSharedSyncablePlaylistEntries(lastPathSegment);
            if (sharedSyncablePlaylistEntries == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (SyncablePlaylistEntry syncablePlaylistEntry : sharedSyncablePlaylistEntries) {
                arrayList.add(syncablePlaylistEntry.mTrack);
            }
            uri2 = NautilusContentProviderHelper.insertTracks(this.mContext, this.mStore, arrayList, parseBoolean);
        }
        if (uri2 != null && parseBoolean) {
            this.mContext.getContentResolver().notifyChange(MusicContent.CONTENT_URI, null);
            RecentItemsManager.updateRecentItemsAsync(this.mContext);
        }
        return uri2;
    }

    public long createFollowedSharedPlaylist(Account account, String listName, String listDescription, String listOwnerName, String shareToken, String artUrl, String ownerProfilePhotoUrl, String editorArtwork) {
        List<SyncablePlaylistEntry> sharedSyncablePlaylistEntries = getSharedSyncablePlaylistEntries(shareToken);
        if (sharedSyncablePlaylistEntries == null) {
            return 0L;
        }
        return this.mStore.createFollowedSharedPlaylist(account, listName, listDescription, listOwnerName, shareToken, artUrl, ownerProfilePhotoUrl, editorArtwork, sharedSyncablePlaylistEntries);
    }

    public void updateFollowedSharedPlaylist(Context context, Account account, long playlistId, String shareToken) {
        Store store = Store.getInstance(context);
        long sharedEntryLastUpdateTimeMs = store.getSharedEntryLastUpdateTimeMs(playlistId);
        if (LOGV) {
            StringBuilder sb = new StringBuilder(35);
            sb.append("lastUpdateTime=");
            sb.append(sharedEntryLastUpdateTimeMs);
            Log.d("SharedContProviderHlpr", sb.toString());
        }
        if ((System.currentTimeMillis() - sharedEntryLastUpdateTimeMs) / 1000 < Gservices.getLong(context.getContentResolver(), "music_shared_playlist_update_delay_sec", 900L)) {
            if (LOGV) {
                Log.d("SharedContProviderHlpr", "Not updating shared playlist as the request came too soon");
            }
        } else if (!getThrottler().isAllowed(shareToken)) {
            String valueOf = String.valueOf(shareToken);
            Log.w("SharedContProviderHlpr", valueOf.length() != 0 ? "Skip update request for ".concat(valueOf) : new String("Skip update request for "));
            if (!sLoggedThrottleEvent) {
                sLoggedThrottleEvent = true;
                this.mMusicEventLogger.logAndroidDebugEvent(PlayMusicLogClient.PlaylogMusicClientExtension.AndroidDebugEventInfo.AndroidDebugEventType.SHARED_PLAYLIST_FREQUENT_UPDATE);
            }
        } else {
            this.mContentCache.removeSharedPlaylistEntries(shareToken);
            List<SyncablePlaylistEntry> sharedSyncablePlaylistEntries = getSharedSyncablePlaylistEntries(shareToken);
            if (sharedSyncablePlaylistEntries == null) {
                return;
            }
            store.updateFollowedSharedPlaylistItems(account, shareToken, sharedSyncablePlaylistEntries);
        }
    }

    private GetSharedPlaylistEntriesResponseJson getSharedEntries(String shareToken, int maxNum, String continuationToken) {
        try {
            return this.mMusicCloud.getSharedEntries(shareToken, maxNum, continuationToken, 0);
        } catch (IOException e) {
            Log.w("SharedContProviderHlpr", e.getMessage(), e);
            return null;
        } catch (InterruptedException e2) {
            Log.w("SharedContProviderHlpr", e2.getMessage(), e2);
            return null;
        }
    }

    private SyncablePlaylist getSharedSyncablePlaylist(String shareToken) {
        try {
            return this.mMusicCloud.getPlaylist(shareToken);
        } catch (IOException | InterruptedException e) {
            String valueOf = String.valueOf(shareToken);
            Log.e("SharedContProviderHlpr", valueOf.length() != 0 ? "error fetching playlist with share token: ".concat(valueOf) : new String("error fetching playlist with share token: "), e);
            return null;
        }
    }

    private List<SyncablePlaylistEntry> getSharedSyncablePlaylistEntries(String shareToken) {
        List<SyncablePlaylistEntry> sharedPlaylistEntriesResponse = this.mContentCache.getSharedPlaylistEntriesResponse(shareToken);
        if (sharedPlaylistEntriesResponse != null) {
            return sharedPlaylistEntriesResponse;
        }
        int i = Gservices.getInt(this.mContext.getContentResolver(), "music_downstream_page_size", 250);
        int i2 = Gservices.getInt(this.mContext.getContentResolver(), "music_max_shared_playlist_size", 1000);
        String str = null;
        while (true) {
            GetSharedPlaylistEntriesResponseJson sharedEntries = getSharedEntries(shareToken, i, str);
            if (sharedEntries != null && sharedEntries.mEntries != null && !sharedEntries.mEntries.isEmpty() && sharedEntries.mEntries.get(0).mPlaylistEntry != null && !sharedEntries.mEntries.get(0).mPlaylistEntry.isEmpty()) {
                if (sharedPlaylistEntriesResponse == null) {
                    sharedPlaylistEntriesResponse = sharedEntries.mEntries.get(0).mPlaylistEntry;
                } else if (sharedPlaylistEntriesResponse.size() + sharedEntries.mEntries.get(0).mPlaylistEntry.size() > i2) {
                    Log.w("SharedContProviderHlpr", String.format("Shared playlists is larger than the max allowed: %s shareToken=%s", Integer.valueOf(i2), shareToken));
                    break;
                } else {
                    sharedPlaylistEntriesResponse.addAll(sharedEntries.mEntries.get(0).mPlaylistEntry);
                }
                str = sharedEntries.mEntries.get(0).mNextPageToken;
                if (str == null) {
                    break;
                }
            } else {
                break;
            }
        }
        Log.w("SharedContProviderHlpr", "Failed to get playlist entries response");
        if (sharedPlaylistEntriesResponse != null && !sharedPlaylistEntriesResponse.isEmpty()) {
            this.mContentCache.putSharedPlaylistEntriesResponse(shareToken, sharedPlaylistEntriesResponse);
        }
        return sharedPlaylistEntriesResponse;
    }
}
