package com.google.android.music.utils;

import android.accounts.Account;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.RemoteException;
import android.support.v4.util.Pair;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Toast;
import androidx.mediarouter.media.MediaRouter;
import com.google.android.gsf.Gservices;
import com.google.android.music.AsyncCursor;
import com.google.android.music.Factory;
import com.google.android.music.ProcessTypeHolder;
import com.google.android.music.R;
import com.google.android.music.cast.CastUtils;
import com.google.android.music.cloudclient.ImageRefJson;
import com.google.android.music.document.Document;
import com.google.android.music.download.DownloadUtils;
import com.google.android.music.download.cache.CacheUtils;
import com.google.android.music.lifecycle.LifecycleLoggedAppCompatActivity;
import com.google.android.music.medialist.AlbumSongList;
import com.google.android.music.medialist.ArtistSongList;
import com.google.android.music.medialist.CaqPlayQueueSongList;
import com.google.android.music.medialist.MediaList;
import com.google.android.music.medialist.NautilusAlbumSongList;
import com.google.android.music.medialist.NautilusArtistSongList;
import com.google.android.music.medialist.NautilusSingleSongList;
import com.google.android.music.medialist.NautilusSongList;
import com.google.android.music.medialist.PlaylistSongList;
import com.google.android.music.medialist.SharedWithMeSongList;
import com.google.android.music.medialist.SingleSongList;
import com.google.android.music.medialist.SongList;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.navigation.AppNavigationHelper;
import com.google.android.music.playback2.client.PlaybackClient;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.provider.contracts.ArtistContract;
import com.google.android.music.provider.contracts.AudioContract;
import com.google.android.music.store.MusicContent;
import com.google.android.music.utils.async.AsyncRunner;
import com.google.android.music.utils.async.AsyncWorkers;
import com.google.android.music.utils.async.TraceableRunnable;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.base.Strings;
import com.google.common.collect.Lists;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import com.google.protobuf.nano.MessageNano;
import com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public class MusicUtils {
    private static boolean sThreadAssertionsThrowExceptions = true;
    private static volatile int sVersionCode = -1;
    private static final AtomicReference<String> sProcessName = new AtomicReference<>(null);
    private static boolean sProcessNameRetrieved = false;
    private static volatile ArrayList<String> sSoundAds = null;
    private static LogEntry[] sMusicLog = new LogEntry[200];
    private static int sLogPtr = 0;

    /* loaded from: classes2.dex */
    static class LogEntry {
    }

    /* loaded from: classes2.dex */
    public interface QueryCallback {
        void onQueryComplete(ColumnIndexableCursor cursor);
    }

    public static boolean isUnknown(String name) {
        return name == null || name.length() == 0 || "<unknown>".equals(name);
    }

    /* loaded from: classes2.dex */
    public static class QueryException extends Exception {
        public QueryException(String message) {
            super(message);
        }
    }

    public static boolean isSoundAd(String metajamId) {
        ArrayList<String> arrayList = sSoundAds;
        return arrayList != null && arrayList.contains(metajamId);
    }

    public static boolean isInCloudQueueModeUiProcess(Context context) {
        assertUiProcess(context, "must be called in UI process only");
        return PlaybackClient.getInstance(context).getPlaybackState().isInCloudQueue();
    }

    public static void runIfInCloudQueueMode(final Context context, final Runnable runnable) {
        final boolean isChromecastCloudQueueEnabled = CastUtils.isChromecastCloudQueueEnabled(context);
        final boolean isDialCloudQueueEnabled = CastUtils.isDialCloudQueueEnabled(context);
        if (!isChromecastCloudQueueEnabled && !isDialCloudQueueEnabled) {
            return;
        }
        new Handler(context.getMainLooper()).post(new Runnable() { // from class: com.google.android.music.utils.MusicUtils.1
            @Override // java.lang.Runnable
            public void run() {
                MediaRouter.RouteInfo selectedRoute = MediaRouterWrapper.getInstance().getMediaRouter(context).getSelectedRoute();
                if ((isChromecastCloudQueueEnabled && CastUtils.isCastV2Route(selectedRoute)) || (isDialCloudQueueEnabled && CastUtils.isDialRoute(selectedRoute))) {
                    AsyncWorkers.runAsync(AsyncWorkers.getBackendServiceWorker(), runnable);
                }
            }
        });
    }

    public static boolean isDifferentialSyncEnabled(Context context) {
        return Gservices.getBoolean(context.getContentResolver(), "music_enable_cloud_queue_diffs", true);
    }

    public static int getAudioSessionId(Context context) {
        return PlaybackClient.getInstance(context).getPlaybackState().audioSessionId;
    }

    public static void showSongsAddedToPlaylistToast(Context context, int quantity, String name) {
        String format;
        if (quantity >= 0) {
            format = context.getResources().getQuantityString(R.plurals.NNNtrackstoplaylist, quantity, Integer.valueOf(quantity), name);
        } else {
            format = String.format(context.getResources().getString(R.string.playlist_too_many_songs), 1000);
        }
        Toast.makeText(context, format, 1).show();
    }

    public static void shareWithExternalApps(Context context, String emailSubject, String shareUrl) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.TEXT", shareUrl);
        intent.putExtra("android.intent.extra.SUBJECT", emailSubject);
        intent.setType("text/plain");
        context.startActivity(Intent.createChooser(intent, context.getResources().getString(R.string.music_url_share_activity_picker_title)));
    }

    public static void sharePlaylistWithExternalApps(Context context, Document doc) {
        Preconditions.checkArgument(doc.getType() == Document.Type.PLAYLIST);
        String playlistShareToken = doc.getPlaylistShareToken();
        String string = context.getResources().getString(R.string.music_url_share_playlist_email_subject, doc.getPlaylistName(), doc.getPlaylistOwnerName());
        Uri.Builder buildUpon = Uri.parse("https://play.google.com/music/playlist/").buildUpon();
        buildUpon.appendPath(playlistShareToken);
        shareWithExternalApps(context, string, buildUpon.toString());
    }

    public static void runAsync(Runnable r) {
        AsyncWorkers.runAsync(AsyncWorkers.getUIBackgroundWorker(), r);
    }

    public static void runOnUiThread(Runnable r, Context context) {
        if (context == null) {
            return;
        }
        new Handler(context.getMainLooper()).post(new TraceableRunnable(r));
    }

    public static Handler runDelayedOnUiThread(Runnable r, Context context, long delay) {
        Handler handler = new Handler(context.getMainLooper());
        handler.postDelayed(new TraceableRunnable(r), delay);
        return handler;
    }

    public static void runAsyncWithCallback(final AsyncRunner runner) {
        AsyncWorkers.runAsyncWithCallback(AsyncWorkers.getUIBackgroundWorker(), runner);
    }

    public static void query(final Context context, final Uri uri, final String[] projection, final String selection, final String[] selectionArgs, final String sortOrder, final boolean shouldFilter, final boolean shouldIncludeExternal, final QueryCallback cb) {
        final Handler handler = new Handler();
        AsyncWorkers.runAsync(AsyncWorkers.getUIBackgroundWorker(), new Runnable() { // from class: com.google.android.music.utils.MusicUtils.2
            @Override // java.lang.Runnable
            public void run() {
                final ColumnIndexableCursor query = MusicUtils.query(context, uri, projection, selection, selectionArgs, sortOrder, shouldFilter, shouldIncludeExternal);
                handler.post(new Runnable() { // from class: com.google.android.music.utils.MusicUtils.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        cb.onQueryComplete(query);
                    }
                });
            }
        });
    }

    public static ColumnIndexableCursor query(Context context, Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {
        return query(context, uri, projection, selection, selectionArgs, sortOrder, false, true);
    }

    public static ColumnIndexableCursor query(Context context, Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder, boolean shouldFilter, boolean shouldIncludeExternal) {
        try {
            ContentResolver contentResolver = context.getContentResolver();
            if (contentResolver == null) {
                return null;
            }
            assertNotMainThreadIfDev();
            Cursor query = contentResolver.query(MusicContent.appendFilter(context, uri, shouldFilter, shouldIncludeExternal), projection, selection, selectionArgs, sortOrder);
            if (query == null) {
                return null;
            }
            return ColumnIndexableCursor.newCursor(query);
        } catch (UnsupportedOperationException e) {
            String valueOf = String.valueOf(e);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 31);
            sb.append("UnsupportedOperationException: ");
            sb.append(valueOf);
            Log.e("MusicUtils", sb.toString());
            return null;
        }
    }

    public static boolean delete(Context context, Uri uri, String selection, String[] selectionArgs) {
        try {
            ContentResolver contentResolver = context.getContentResolver();
            if (contentResolver == null) {
                return false;
            }
            assertNotMainThreadIfDev();
            return contentResolver.delete(uri, selection, selectionArgs) > 0;
        } catch (UnsupportedOperationException e) {
            String valueOf = String.valueOf(e);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 31);
            sb.append("UnsupportedOperationException: ");
            sb.append(valueOf);
            Log.e("MusicUtils", sb.toString());
            return false;
        }
    }

    public static ColumnIndexableCursor safeQuery(Context context, Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) throws QueryException {
        ColumnIndexableCursor query = query(context, uri, projection, selection, selectionArgs, sortOrder);
        if (query == null) {
            throw new QueryException(String.format("Cursor for %s was null", uri));
        }
        return ColumnIndexableCursor.newCursor(query);
    }

    public static ColumnIndexableCursor safeQuery(Context context, Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder, boolean shouldFilter, boolean shouldIncludeExternal) throws QueryException {
        ColumnIndexableCursor query = query(context, uri, projection, selection, selectionArgs, sortOrder, shouldFilter, shouldIncludeExternal);
        if (query == null) {
            throw new QueryException(String.format("Cursor for %s was null", uri));
        }
        return query;
    }

    private static Pair<Long, String> getFirstTrackMusicIdAndArt(Context context, SongList songlist) {
        ColumnIndexableCursor columnIndexableCursor;
        String str = null;
        try {
            columnIndexableCursor = query(context, songlist.getFullContentUri(context), new String[]{"audio_id", "artworkUrl"}, null, null, null);
            if (columnIndexableCursor != null) {
                try {
                    if (columnIndexableCursor.moveToFirst() && !columnIndexableCursor.isNull(0)) {
                        if (!columnIndexableCursor.isNull(1)) {
                            str = columnIndexableCursor.getString(1);
                        }
                        Pair<Long, String> pair = new Pair<>(Long.valueOf(columnIndexableCursor.getLong(0)), str);
                        IOUtils.safeClose(columnIndexableCursor);
                        return pair;
                    }
                } catch (Throwable th) {
                    th = th;
                    IOUtils.safeClose(columnIndexableCursor);
                    throw th;
                }
            }
            IOUtils.safeClose(columnIndexableCursor);
            return null;
        } catch (Throwable th2) {
            /* JADX unused: th = th2; */
            columnIndexableCursor = null;
        }
        return null;
    }

    private static Pair<String, String> getFirstTrackMetajamIdAndArt(Context context, NautilusSongList nautilusList) {
        ColumnIndexableCursor columnIndexableCursor;
        String str = null;
        try {
            columnIndexableCursor = query(context, nautilusList.getFullContentUri(context), new String[]{"Nid", "artworkUrl"}, null, null, null);
            if (columnIndexableCursor != null) {
                try {
                    if (columnIndexableCursor.moveToFirst() && !columnIndexableCursor.isNull(0)) {
                        String string = columnIndexableCursor.getString(0);
                        if (!columnIndexableCursor.isNull(1)) {
                            str = columnIndexableCursor.getString(1);
                        }
                        Pair<String, String> pair = new Pair<>(string, str);
                        IOUtils.safeClose(columnIndexableCursor);
                        return pair;
                    }
                } catch (Throwable th) {
                    th = th;
                    IOUtils.safeClose(columnIndexableCursor);
                    throw th;
                }
            }
            IOUtils.safeClose(columnIndexableCursor);
            return null;
        } catch (Throwable th2) {
            /* JADX unused: th = th2; */
            columnIndexableCursor = null;
        }
        return null;
    }

    public static MixDescriptor getSongListRadioMixDescriptor(Context context, SongList songList) {
        return getSongListRadioMixDescriptor(context, songList, false);
    }

    public static MixDescriptor getSongListRadioMixDescriptor(Context context, SongList songList, boolean artistShuffle) {
        String shareToken;
        String artUrl;
        MixDescriptor.Type type;
        String str;
        long j;
        MixDescriptor.Type type2;
        MixDescriptor.Type type3;
        Preconditions.checkNotNull(songList);
        if (songList instanceof ArtistSongList) {
            ArtistSongList artistSongList = (ArtistSongList) songList;
            String artistMetajamId = artistSongList.getArtistMetajamId(context);
            if (artistShuffle) {
                type3 = MixDescriptor.Type.ARTIST_SHUFFLE_SEED;
            } else {
                type3 = MixDescriptor.Type.ARTIST_SEED;
            }
            str = artistSongList.getName(context);
            j = -1;
            type = type3;
            artUrl = artistSongList.getArtUrl(context);
            shareToken = artistMetajamId;
        } else if (songList instanceof AlbumSongList) {
            AlbumSongList albumSongList = (AlbumSongList) songList;
            shareToken = albumSongList.getAlbumMetajamId(context);
            type = MixDescriptor.Type.ALBUM_SEED;
            str = albumSongList.getName(context);
            artUrl = albumSongList.getArtUrl(context);
            j = -1;
        } else if (songList instanceof SingleSongList) {
            SingleSongList singleSongList = (SingleSongList) songList;
            long id = singleSongList.getId();
            MixDescriptor.Type type4 = MixDescriptor.Type.TRACK_SEED;
            String name = singleSongList.getName(context);
            artUrl = singleSongList.getArtUrl(context);
            type = type4;
            shareToken = null;
            str = name;
            j = id;
        } else if (songList instanceof NautilusArtistSongList) {
            NautilusArtistSongList nautilusArtistSongList = (NautilusArtistSongList) songList;
            String nautilusId = nautilusArtistSongList.getNautilusId();
            if (artistShuffle) {
                type2 = MixDescriptor.Type.ARTIST_SHUFFLE_SEED;
            } else {
                type2 = MixDescriptor.Type.ARTIST_SEED;
            }
            str = nautilusArtistSongList.getName(context);
            j = -1;
            type = type2;
            artUrl = nautilusArtistSongList.getAlbumArtUrl(context);
            shareToken = nautilusId;
        } else if (songList instanceof NautilusAlbumSongList) {
            NautilusAlbumSongList nautilusAlbumSongList = (NautilusAlbumSongList) songList;
            shareToken = nautilusAlbumSongList.getNautilusId();
            type = MixDescriptor.Type.ALBUM_SEED;
            str = nautilusAlbumSongList.getName(context);
            artUrl = nautilusAlbumSongList.getAlbumArtUrl(context);
            j = -1;
        } else if (songList instanceof NautilusSingleSongList) {
            NautilusSingleSongList nautilusSingleSongList = (NautilusSingleSongList) songList;
            shareToken = nautilusSingleSongList.getNautilusId();
            type = MixDescriptor.Type.TRACK_SEED;
            str = nautilusSingleSongList.getName(context);
            artUrl = nautilusSingleSongList.getAlbumArtUrl(context);
            j = -1;
        } else if (songList instanceof SharedWithMeSongList) {
            SharedWithMeSongList sharedWithMeSongList = (SharedWithMeSongList) songList;
            shareToken = sharedWithMeSongList.getShareToken();
            type = MixDescriptor.Type.PLAYLIST_SEED;
            str = sharedWithMeSongList.getName(context);
            artUrl = sharedWithMeSongList.getAlbumArtUrl(context);
            j = -1;
        } else if (songList instanceof PlaylistSongList) {
            PlaylistSongList playlistSongList = (PlaylistSongList) songList;
            long id2 = playlistSongList.getId();
            shareToken = playlistSongList.getShareToken();
            MixDescriptor.Type type5 = MixDescriptor.Type.PLAYLIST_SEED;
            String name2 = playlistSongList.getName(context);
            artUrl = playlistSongList.getArtUrl();
            type = type5;
            str = name2;
            j = id2;
        } else {
            String valueOf = String.valueOf(songList);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 32);
            sb.append("Unexpected song list for radio: ");
            sb.append(valueOf);
            throw new IllegalStateException(sb.toString());
        }
        if (TextUtils.isEmpty(str)) {
            String valueOf2 = String.valueOf(songList);
            StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 23);
            sb2.append("Missing radio name for ");
            sb2.append(valueOf2);
            throw new IllegalStateException(sb2.toString());
        }
        if (TextUtils.isEmpty(shareToken) && j == -1) {
            if (songList instanceof NautilusSongList) {
                Pair<String, String> firstTrackMetajamIdAndArt = getFirstTrackMetajamIdAndArt(context, (NautilusSongList) songList);
                if (firstTrackMetajamIdAndArt != null) {
                    shareToken = firstTrackMetajamIdAndArt.first;
                    artUrl = firstTrackMetajamIdAndArt.second;
                }
            } else {
                Pair<Long, String> firstTrackMusicIdAndArt = getFirstTrackMusicIdAndArt(context, songList);
                if (firstTrackMusicIdAndArt != null) {
                    j = firstTrackMusicIdAndArt.first.longValue();
                    artUrl = firstTrackMusicIdAndArt.second;
                }
            }
            type = MixDescriptor.Type.TRACK_SEED;
        }
        if (!TextUtils.isEmpty(artUrl) && CacheUtils.isRemoteLocationSideLoaded(artUrl)) {
            artUrl = null;
        }
        if (j != -1 || !TextUtils.isEmpty(shareToken)) {
            return MixDescriptor.builder().setLocalSeedId(j).setRemoteSeedId(shareToken).setType(type).setName(str).setArtLocation(artUrl).build();
        }
        String valueOf3 = String.valueOf(songList);
        StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf3).length() + 29);
        sb3.append("Missing seed id for songlist ");
        sb3.append(valueOf3);
        throw new IllegalStateException(sb3.toString());
    }

    public static void playPlaylistRadioAndGoListenNow(Activity activity, String seedId) {
        playRadioAndGoListenNow(activity, seedId, MixDescriptor.Type.PLAYLIST_SEED);
    }

    private static void playRadioAndGoListenNow(final Activity activity, final String seedId, final MixDescriptor.Type seedType) {
        runAsyncWithCallback(new AsyncRunner() { // from class: com.google.android.music.utils.MusicUtils.3
            Cursor c;
            String[] cols = {"radio_name", "radio_art"};
            final int RADIO_NAME_IDX = 0;
            final int RADIO_ARTWORK_LOCATION_IDX = 1;

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void backgroundTask() {
                this.c = MusicUtils.query(activity, MusicContent.RadioStations.getRadioStationAnnotationUri(seedId, seedType), this.cols, null, null, null);
            }

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void taskCompleted() {
                Cursor cursor = this.c;
                if (cursor != null) {
                    if (!cursor.moveToFirst() && MusicUtils.isContextValid(activity)) {
                        return;
                    }
                    String string = this.c.isNull(0) ? null : this.c.getString(0);
                    String string2 = this.c.isNull(1) ? null : this.c.getString(1);
                    AppNavigationHelper.tryStartHome(activity);
                    MixDescriptor forRemoteSeed = MixDescriptor.forRemoteSeed(seedId, seedType, string, string2, true, null);
                    Factory.getMusicEventLogger(activity).logTimingEvent(PlayMusicLogClient.PlaylogMusicClientExtension.TimingEventInfo.EventType.UI_REQUEST_PLAYBACK, PlayMusicLogClient.PlaylogMusicClientExtension.TimingEventInfo.TimingType.BEFORE);
                    PlaybackClient.getInstance(activity).loadRadio(forRemoteSeed, true);
                    activity.finish();
                }
            }
        });
    }

    public static void startVideoSearchActivity(Context context, String trackName, String artistName) {
        AppNavigationHelper.tryStartYouTubeSearch(context, trackName, artistName);
    }

    public static void startVideoPlayerActivity(Context context, String videoId) {
        AppNavigationHelper.tryStartYouTubePlayer(context, videoId);
    }

    public static void moveQueueItem(final Context context, final int fromPos, final int toPos) {
        PlaybackClient.getInstance(context).moveItem(fromPos, toPos);
    }

    public static void movePlaylistItem(final Context context, Cursor cursor, final PlaylistSongList playlist, int from, int to) {
        final long j;
        assertUiThread();
        if (from != to) {
            int columnIndexOrThrow = cursor.getColumnIndexOrThrow("_id");
            if (!cursor.moveToPosition(from)) {
                int count = cursor.getCount();
                StringBuilder sb = new StringBuilder(82);
                sb.append("Failed to move item. Invalid \"from\" position: ");
                sb.append(from);
                sb.append(". Cursor size:");
                sb.append(count);
                Log.e("MusicUtils", sb.toString());
                return;
            }
            final long j2 = cursor.getLong(columnIndexOrThrow);
            if (to > 0) {
                if (from > to) {
                    to--;
                }
                if (!cursor.moveToPosition(to)) {
                    int count2 = cursor.getCount();
                    StringBuilder sb2 = new StringBuilder(80);
                    sb2.append("Failed to move item. Invalid \"to\" position: ");
                    sb2.append(to);
                    sb2.append(". Cursor size:");
                    sb2.append(count2);
                    Log.e("MusicUtils", sb2.toString());
                    return;
                }
                j = cursor.getLong(columnIndexOrThrow);
            } else {
                j = 0;
            }
            runAsync(new Runnable() { // from class: com.google.android.music.utils.MusicUtils.4
                @Override // java.lang.Runnable
                public void run() {
                    MusicContent.Playlists.movePlaylistItem(context.getContentResolver(), playlist.getId(), j2, j);
                }
            });
        }
    }

    public static void getRadioStationNameFromIdAsync(final long id, final Function<String, Void> callback, Context context) {
        final Context applicationContext = context.getApplicationContext();
        runAsyncWithCallback(new AsyncRunner() { // from class: com.google.android.music.utils.MusicUtils.5
            String mStationName;

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void backgroundTask() {
                ColumnIndexableCursor columnIndexableCursor = null;
                try {
                    columnIndexableCursor = MusicUtils.query(applicationContext, MusicContent.RadioStations.getRadioStationUri(id), new String[]{"radio_name"}, null, null, null);
                    if (columnIndexableCursor != null && columnIndexableCursor.moveToNext()) {
                        this.mStationName = columnIndexableCursor.isNull(0) ? "" : columnIndexableCursor.getString(0);
                    }
                } finally {
                    IOUtils.safeClose(columnIndexableCursor);
                }
            }

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void taskCompleted() {
                callback.apply(this.mStationName);
            }
        });
    }

    public static <T extends MessageNano> T copyProto(T original) {
        try {
            T t = (T) original.getClass().newInstance();
            MessageNano.mergeFrom(t, MessageNano.toByteArray(original));
            return t;
        } catch (InvalidProtocolBufferNanoException | IllegalAccessException | InstantiationException e) {
            Log.w("MusicUtils", "Unable to copy proto", e);
            return null;
        }
    }

    public static boolean isMainThread() {
        return Looper.getMainLooper().equals(Looper.myLooper());
    }

    public static void assertUiThread() {
        if (!isMainThread() && sThreadAssertionsThrowExceptions) {
            throw new RuntimeException("not in UI thread!");
        }
    }

    public static void assertMainThread() {
        if (!isMainThread() && sThreadAssertionsThrowExceptions) {
            throw new RuntimeException("not in main thread!");
        }
    }

    public static void assertNotMainThreadIfDev() {
    }

    public static void assertNotMainThread() {
        if (isMainThread() && sThreadAssertionsThrowExceptions) {
            throw new RuntimeException("in main thread!");
        }
    }

    public static long getRefreshDelay(View view) {
        if (view == null) {
            return Long.MAX_VALUE;
        }
        Rect rect = new Rect();
        view.getWindowVisibleDisplayFrame(rect);
        long j = 150000 / (rect.right - rect.left);
        if (j < 125) {
            return 100L;
        }
        if (j < 200) {
            return 125L;
        }
        if (j < 250) {
            return 200L;
        }
        if (j < 500) {
            return 250L;
        }
        if (j < 1000) {
            return 500L;
        }
        return 1000L;
    }

    private static String getProcessName(Context context) {
        synchronized (sProcessName) {
            if (sProcessNameRetrieved) {
                return sProcessName.get();
            }
            sProcessNameRetrieved = true;
            int myPid = Process.myPid();
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) Preconditions.checkNotNull(context.getSystemService("activity"), "ActivityManager must not be null")).getRunningAppProcesses();
            if (runningAppProcesses == null) {
                Log.w("MusicUtils", "No running processes returned.");
                return null;
            }
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.pid == myPid) {
                    sProcessName.set(runningAppProcessInfo.processName);
                    return sProcessName.get();
                }
            }
            return null;
        }
    }

    public static ProcessTypeHolder getProcessTypeHolder(Context context) {
        if (context instanceof ProcessTypeHolder) {
            return (ProcessTypeHolder) context;
        }
        Context applicationContext = context.getApplicationContext();
        if (!(applicationContext instanceof ProcessTypeHolder)) {
            String valueOf = String.valueOf(applicationContext);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 52);
            sb.append("Application class must extend MusicApplication. ctx=");
            sb.append(valueOf);
            throw new IllegalStateException(sb.toString());
        }
        return (ProcessTypeHolder) applicationContext;
    }

    public static boolean isUIProcess(Context context) {
        return processEquals(context, ProcessTypeHolder.ProcessType.UI);
    }

    public static boolean isMainProcess(Context context) {
        return processEquals(context, ProcessTypeHolder.ProcessType.MAIN);
    }

    private static boolean processEquals(Context context, ProcessTypeHolder.ProcessType process) {
        String nullToEmpty = Strings.nullToEmpty(getProcessName(context));
        if (!isProcessNameValid(nullToEmpty)) {
            StringBuilder sb = new StringBuilder(String.valueOf(nullToEmpty).length() + 43);
            sb.append("Unexpected process name='");
            sb.append(nullToEmpty);
            sb.append("', using fallback.");
            Log.i("MusicUtils", sb.toString());
            return process.equals(getProcessTypeHolder(context).getProcessType());
        }
        return nullToEmpty.endsWith(process.getProcessName());
    }

    private static boolean isProcessNameValid(String processName) {
        return !TextUtils.isEmpty(processName) && (processName.endsWith(":main") || processName.endsWith(":ui"));
    }

    public static void assertMainProcess(Context context, String message) {
    }

    public static void assertUiProcess(Context context, String message) {
    }

    public static boolean hasCount(Cursor c) {
        if (c == null) {
            return false;
        }
        if (c instanceof AsyncCursor) {
            return ((AsyncCursor) c).hasCount();
        }
        if (c instanceof MediaList.MediaCursor) {
            return ((MediaList.MediaCursor) c).hasCount();
        }
        return true;
    }

    public static PackageInfo getPackageInfo(Context context) {
        String packageName = context.getPackageName();
        try {
            return context.getPackageManager().getPackageInfo(packageName, 0);
        } catch (PackageManager.NameNotFoundException e) {
            String valueOf = String.valueOf(packageName);
            throw new RuntimeException(valueOf.length() != 0 ? "Failed to get package info for own package: ".concat(valueOf) : new String("Failed to get package info for own package: "), e);
        }
    }

    public static int getBuildNumber(Context context) {
        if (sVersionCode == -1) {
            sVersionCode = getPackageInfo(context).versionCode;
        }
        return sVersionCode;
    }

    public static boolean areUpstreamTrackDeletesEnabled(Context context) {
        return Gservices.getBoolean(context.getContentResolver(), "music_enable_tracks_upsync_deletion", false);
    }

    public static Uri buildUriWithAccountName(String url, String accountName) {
        Uri parse = Uri.parse(url);
        if (TextUtils.isEmpty(accountName)) {
            return parse;
        }
        Uri.Builder buildUpon = parse.buildUpon();
        buildUpon.appendQueryParameter("authuser", accountName);
        return buildUpon.build();
    }

    public static boolean isLandscape(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    public static String getNautilusArtistArtUrl(Context context, String nautilusArtistId) {
        String r1 = null;
        ColumnIndexableCursor query;
        if (!TextUtils.isEmpty(nautilusArtistId) && (query = query(context, ArtistContract.getArtistArtUrlUri(nautilusArtistId), new String[]{"artworkUrl"}, null, null, null)) != null) {
            try {
                
                r1 = query.moveToFirst() ? query.getString(0) : null;
            } finally {
                IOUtils.safeClose(query);
            }
        }
        return r1;
    }

    public static String getArtistArtUrl(Context context, long artistid) {
        ColumnIndexableCursor query;
        String str = null;
        if (artistid > 0 && (query = query(context, ArtistContract.getArtistsUri(artistid), new String[]{"artworkUrl"}, null, null, null)) != null) {
            try {
                if (query.moveToFirst()) {
                    str = query.getString(0);
                }
            } finally {
                IOUtils.safeClose(query);
            }
        }
        return str;
    }

    public static String encodeImageRef(List<ImageRefJson> imageRefs) {
        if (imageRefs != null && !imageRefs.isEmpty()) {
            int size = imageRefs.size();
            String[] strArr = new String[size];
            for (int i = 0; i < size; i++) {
                strArr[i] = imageRefs.get(i).mUrl;
            }
            return encodeStringArray(strArr);
        }
        return null;
    }

    public static String encodeStringArray(String[] strings) {
        if (strings == null) {
            return "<null>";
        }
        if (strings.length == 0) {
            return "";
        }
        return TextUtils.join(Character.toString((char) 31), strings);
    }

    public static String[] decodeStringArray(String encoded) {
        if (encoded == null || "<null>".equals(encoded)) {
            return null;
        }
        if (encoded.length() == 0) {
            return new String[0];
        }
        return encoded.split(Character.toString((char) 31));
    }

    public static boolean isNautilusId(String id) {
        return !TextUtils.isDigitsOnly(id);
    }

    public static final UUID getUUIDFromString(String uuidString) {
        if (uuidString == null) {
            return null;
        }
        try {
            return UUID.fromString(uuidString);
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    public static Account[] getAvailableAccounts(Context context) {
        Account[] accountArr = new Account[0];
        try {
            accountArr = MusicGoogleAuthUtil.getAccounts(context, "com.google", false);
        } catch (RemoteException e) {
            Log.v("MusicUtils", "Unable to get accounts: unable to query accounts content provider");
        }
        if (accountArr != null && accountArr.length != 0) {
            ArrayList newArrayList = Lists.newArrayList();
            for (Account account : accountArr) {
                if (!account.name.endsWith("@youtube.com")) {
                    newArrayList.add(account);
                }
            }
            if (newArrayList.size() != accountArr.length && newArrayList.size() > 0) {
                return (Account[]) newArrayList.toArray(new Account[newArrayList.size()]);
            }
            return accountArr;
        }
        return accountArr;
    }

    public static long getTrackLocalIdByMetajamId(Context context, String metajamId) {
        Uri insert;
        if (MetajamIdUtils.isTrack(metajamId) && (insert = context.getContentResolver().insert(AudioContract.getNautilusSelectedAudioUri(new String[]{metajamId}), new ContentValues())) != null) {
            try {
                return Long.valueOf(insert.getLastPathSegment()).longValue();
            } catch (NumberFormatException e) {
                String valueOf = String.valueOf(insert);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 25);
                sb.append("Cannot parse result. Uri=");
                sb.append(valueOf);
                Log.w("MusicUtils", sb.toString());
                return -1L;
            }
        }
        return -1L;
    }

    public static boolean canStartImFeelingLucky(Context context) {
        Object obj = new Object();
        MusicPreferences musicPreferences = MusicPreferences.getMusicPreferences(context, obj);
        try {
            return canStartImFeelingLucky(context, musicPreferences.isStreamOnlyOnWifi(), musicPreferences.isDownloadedOnlyMode());
        } finally {
            MusicPreferences.releaseMusicPreferences(obj);
        }
    }

    public static boolean canStartImFeelingLucky(Context context, boolean isStreamOnWifiOnly, boolean isDownloadedOnlyMode) {
        return DownloadUtils.isStreamingAvailable(context, isStreamOnWifiOnly, true) && !isDownloadedOnlyMode;
    }

    public static void performDelete(ArrayList<Long> trackIds, SongList songList, Context context) {
        for (int i = 0; i < trackIds.size(); i++) {
            Long l = trackIds.get(i);
            boolean z = true;
            if (i != trackIds.size() - 1) {
                z = false;
            }
            performDelete(l, z, songList, context);
        }
    }

    public static void performDelete(Long trackId, boolean notifyOnDelete, SongList songList, Context context) {
        final ContentResolver contentResolver = context.getContentResolver();
        if (songList instanceof CaqPlayQueueSongList) {
            PlaybackClient.getInstance(context).deleteByQueueItemId(trackId.longValue());
            return;
        }
        Uri playlistItemUri = MusicContent.Playlists.Members.getPlaylistItemUri(((PlaylistSongList) songList).getId(), trackId.longValue());
        if (!notifyOnDelete) {
            playlistItemUri = MusicContent.addNotifyParam(playlistItemUri);
        }
        final Uri finalPlaylistItemUri = playlistItemUri;
        AsyncWorkers.runAsync(AsyncWorkers.getUIBackgroundWorker(), new Runnable() { // from class: com.google.android.music.utils.MusicUtils.6
            @Override // java.lang.Runnable
            public void run() {
                if (contentResolver.delete(finalPlaylistItemUri, null, null) == 0) {
                    Log.w("MusicUtils", "Could not remove item from playlist");
                }
            }
        });
    }

    public static boolean isDialMediaRouteSupportEnabled(Context context) {
        boolean z;
        Object obj = new Object();
        MusicPreferences musicPreferences = MusicPreferences.getMusicPreferences(context, obj);
        try {
            if (musicPreferences.isMediaRouteSupportEnabled()) {
                if (musicPreferences.isDialMediaRouteSupportEnabled()) {
                    z = true;
                    return z;
                }
            }
            z = false;
            return z;
        } finally {
            MusicPreferences.releaseMusicPreferences(obj);
        }
    }

    public static Account getStreamingAccount(Context context) {
        Object obj = new Object();
        try {
            return MusicPreferences.getMusicPreferences(context, obj).getStreamingAccount();
        } finally {
            MusicPreferences.releaseMusicPreferences(obj);
        }
    }

    public static boolean isContextValid(Context context) {
        if (context == null) {
            return false;
        }
        if (context instanceof Activity) {
            if ((context instanceof LifecycleLoggedAppCompatActivity) && ((LifecycleLoggedAppCompatActivity) context).isActivityDestroyed()) {
                return false;
            }
            Activity activity = (Activity) context;
            if (Build.VERSION.SDK_INT >= 17 && activity.isDestroyed()) {
                return false;
            }
            return !activity.isFinishing();
        }
        return true;
    }
}
