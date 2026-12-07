package com.google.android.music;

import android.accounts.Account;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.v4.util.LongSparseArray;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gsf.Gservices;
import com.google.android.music.download.cache.CacheUtils;
import com.google.android.music.lifecycle.LifecycleLoggedService;
import com.google.android.music.medialist.AlbumSongList;
import com.google.android.music.medialist.PlaylistSongList;
import com.google.android.music.medialist.SongList;
import com.google.android.music.navigation.AppNavigationHelper;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.provider.contracts.AlbumArtContract;
import com.google.android.music.provider.contracts.PlaylistArtContract;
import com.google.android.music.store.MusicContent;
import com.google.android.music.store.Store;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.play.IUserContentService;
import com.google.common.base.Optional;
import com.google.common.collect.Lists;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes.dex */
public class MusicUserContentBinder extends IUserContentService.Stub {
    private final Context mContext;
    private final MusicUserContentNotifier mNotifier;

    public MusicUserContentBinder(Context context) {
        this.mContext = context;
        this.mNotifier = new MusicUserContentNotifier(context);
    }

    @Override // com.google.android.play.IUserContentService
    public List<Bundle> getDocuments(int dataTypeToFetch, int numItemsToReturn) throws RemoteException {
        if (dataTypeToFetch == 0) {
            long clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                boolean shouldPromoteNautilus = shouldPromoteNautilus(this.mContext);
                Binder.restoreCallingIdentity(clearCallingIdentity);
                this.mNotifier.setPrevShouldPromoteNautilus(shouldPromoteNautilus);
                if (shouldPromoteNautilus) {
                    return getPromoteNautilus();
                }
                return getWhatsNext(numItemsToReturn);
            } catch (Throwable th) {
                Binder.restoreCallingIdentity(clearCallingIdentity);
                throw th;
            }
        }
        StringBuilder sb = new StringBuilder(36);
        sb.append("Unknown dataTypeToFetch: ");
        sb.append(dataTypeToFetch);
        Log.e("MusicUserContentService", sb.toString());
        throw new RemoteException();
    }

    private List<Bundle> getPromoteNautilus() {
        ArrayList arrayList = new ArrayList();
        Bundle bundle = new Bundle();
        Intent homeIntent = AppNavigationHelper.getHomeIntent();
        homeIntent.setAction("android.intent.action.MAIN");
        bundle.putParcelable("Play.ViewIntent", homeIntent);
        bundle.putLong("Play.LastUpdateTimeMillis", new Date().getTime());
        bundle.putParcelable("Play.ImageUri", MusicContent.MusicUserContentArt.getPromoteNautilusArtUri());
        bundle.putBoolean("Play.IsGenerated", false);
        bundle.putString("Play.Reason", this.mContext.getString(R.string.play_widget_promote_nautilus));
        arrayList.add(bundle);
        this.mNotifier.unregisterListeners();
        this.mNotifier.registerPromoteNautilusListeners();
        return arrayList;
    }

    private List<Bundle> getWhatsNext(int numItems) throws RemoteException {
        LinkedList newLinkedList = Lists.newLinkedList();
        populateRecents(newLinkedList, numItems);
        if (newLinkedList.size() == 0) {
            try {
                Account streamingAccount = MusicPreferences.getMusicPreferences(this.mContext, this).getStreamingAccount();
                if (streamingAccount != null && isSyncPendingOrActive(streamingAccount)) {
                    return null;
                }
            } finally {
                MusicPreferences.releaseMusicPreferences(this);
            }
        }
        return newLinkedList;
    }

    private static boolean isSyncPendingOrActive(Account account) {
        return ContentResolver.isSyncActive(account, "com.google.android.music.MusicContent") || ContentResolver.isSyncPending(account, "com.google.android.music.MusicContent");
    }

    private void populateRecents(List<Bundle> bundleToAddTo, int numToRetrieve) {
        long j;
        long j2;
        long j3;
        int i;
        SongList albumSongList = null;
        boolean z;
        Uri albumArtUri = null;
        boolean z2 = false;
        int i2 = 2;
        boolean isLoggable = Log.isLoggable("MusicUserContentService", 2);
        int i3 = 0;
        int i4 = 3;
        int i5 = 5;
        int i6 = 6;
        int i7 = 7;
        Cursor recentsJoinedWithArtwork = Store.getInstance(this.mContext).getRecentsJoinedWithArtwork(new String[]{"RECENT.RecentAlbumId", "MUSIC.Album", "MUSIC.AlbumArtist", "RECENT.RecentListId", "LISTS.Name", "LISTS.ListType", "RECENT.ItemDate", "MUSIC.AlbumArtLocation", "ARTWORK_CACHE.LocalLocation", "ARTWORK_CACHE.LocalLocationStorageType", "ARTWORK_CACHE.VolumeUUID"});
        if (recentsJoinedWithArtwork == null) {
            Log.w("MusicUserContentService", "Recent URI returned a null cursor.  Not returning any recents");
            return;
        }
        try {
            int size = bundleToAddTo.size() + numToRetrieve;
            LongSparseArray<String> longSparseArray = new LongSparseArray<>();
            while (recentsJoinedWithArtwork.moveToNext() && bundleToAddTo.size() < size) {
                long j4 = recentsJoinedWithArtwork.getLong(i6);
                if (recentsJoinedWithArtwork.isNull(i3)) {
                    j = j4;
                    j2 = -1;
                } else {
                    j2 = recentsJoinedWithArtwork.getLong(i3);
                    j = j4;
                }
                if (recentsJoinedWithArtwork.isNull(i4)) {
                    j3 = -1;
                } else {
                    j3 = recentsJoinedWithArtwork.getLong(i4);
                }
                if (recentsJoinedWithArtwork.isNull(i5)) {
                    i = -1;
                } else {
                    i = recentsJoinedWithArtwork.getInt(i5);
                }
                if (j2 != -1) {
                    albumSongList = new AlbumSongList(j2, recentsJoinedWithArtwork.getString(1), recentsJoinedWithArtwork.getString(i2), false);
                    if (!recentsJoinedWithArtwork.isNull(i7)) {
                        String string = recentsJoinedWithArtwork.getString(i7);
                        if (TextUtils.isEmpty(string)) {
                            z = true;
                        } else if (CacheUtils.isRemoteLocationSideLoaded(string)) {
                            z = false;
                        } else {
                            if (!recentsJoinedWithArtwork.isNull(8) && !recentsJoinedWithArtwork.isNull(9)) {
                                String string2 = recentsJoinedWithArtwork.getString(8);
                                int i8 = recentsJoinedWithArtwork.getInt(9);
                                String string3 = recentsJoinedWithArtwork.getString(10);
                                File resolveArtPath = CacheUtils.resolveArtPath(this.mContext, string2, i8, string3 == null ? null : MusicUtils.getUUIDFromString(string3));
                                if (resolveArtPath.exists() && resolveArtPath.length() != 0) {
                                    z = false;
                                }
                                longSparseArray.put(j2, string);
                                z = true;
                            }
                            longSparseArray.put(j2, string);
                            z = true;
                        }
                    } else {
                        z = true;
                    }
                    if (z) {
                        albumArtUri = AlbumArtContract.getFauxAlbumArtUri(j2, -1, -1);
                    } else {
                        albumArtUri = AlbumArtContract.getAlbumArtUri(j2, true, -1, -1);
                    }
                    z2 = z;
                } else {
                    long j5 = j3;
                    if (j5 == -1) {
                        StringBuilder sb = new StringBuilder(104);
                        sb.append("Recents must return an album or playlist (albumId:");
                        sb.append(j2);
                        sb.append(" playlistId: ");
                        sb.append(j5);
                        sb.append(")");
                        Log.wtf("MusicUserContentService", sb.toString());
                        i2 = 2;
                        i3 = 0;
                        i4 = 3;
                        i5 = 5;
                        i6 = 6;
                        i7 = 7;
                    } else if (i == 10) {
                        if (!isLoggable) {
                            i2 = 2;
                            i3 = 0;
                            i4 = 3;
                            i5 = 5;
                            i6 = 6;
                            i7 = 7;
                        } else {
                            Log.w("MusicUserContentService", "Recents should not contain the play queue.");
                            i2 = 2;
                            i3 = 0;
                            i4 = 3;
                            i5 = 5;
                            i6 = 6;
                            i7 = 7;
                        }
                    } else {
                        SongList playlistSongList = new PlaylistSongList(recentsJoinedWithArtwork.getLong(3), recentsJoinedWithArtwork.getString(4), recentsJoinedWithArtwork.getInt(5), null, null, null, null, null, false);
                        albumArtUri = PlaylistArtContract.getPlaylistArtUri(j5, -1, -1);
                        albumSongList = playlistSongList;
                        z2 = true;
                    }
                }
                Optional<Intent> showSonglistIntent = AppNavigationHelper.getShowSonglistIntent(this.mContext, albumSongList);
                if (showSonglistIntent.isPresent()) {
                    Bundle bundle = new Bundle();
                    bundle.putParcelable("Play.ViewIntent", showSonglistIntent.get());
                    bundle.putLong("Play.LastUpdateTimeMillis", j);
                    bundle.putParcelable("Play.ImageUri", albumArtUri);
                    bundle.putBoolean("Play.IsGenerated", z2);
                    bundleToAddTo.add(bundle);
                    if (isLoggable) {
                        String valueOf = String.valueOf(bundle);
                        StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf).length() + 25);
                        sb2.append("Adding bundle to return: ");
                        sb2.append(valueOf);
                        Log.v("MusicUserContentService", sb2.toString());
                    }
                }
                i2 = 2;
                i3 = 0;
                i4 = 3;
                i5 = 5;
                i6 = 6;
                i7 = 7;
            }
            this.mNotifier.unregisterListeners();
            this.mNotifier.registerArtListeners(longSparseArray);
            this.mNotifier.registerPromoteNautilusListeners();
        } finally {
            recentsJoinedWithArtwork.close();
        }
    }

    public static boolean shouldPromoteNautilus(Context context) {
        Object obj = new Object();
        MusicPreferences musicPreferences = MusicPreferences.getMusicPreferences(context, obj);
        try {
            boolean isNautilusEnabled = musicPreferences.isNautilusEnabled();
            boolean wasTutorialViewed = musicPreferences.wasTutorialViewed();
            boolean z = false;
            boolean z2 = Gservices.getBoolean(context.getContentResolver(), "music_play_widget_promote_nautilus", false);
            boolean isPlayWidgetPromoteNautilusEnabled = ConfigUtils.isPlayWidgetPromoteNautilusEnabled();
            boolean isNautilusFreeTrialAvailable = ConfigUtils.isNautilusFreeTrialAvailable();
            if (!isNautilusEnabled && isNautilusFreeTrialAvailable && !wasTutorialViewed && z2 && isPlayWidgetPromoteNautilusEnabled) {
                z = true;
            }
            return z;
        } finally {
            MusicPreferences.releaseMusicPreferences(obj);
        }
    }

    /* loaded from: classes.dex */
    public static class MusicUserContentService extends LifecycleLoggedService {
        private MusicUserContentBinder mBinder;

        @Override // com.google.android.music.lifecycle.LifecycleLoggedService, android.app.Service
        public void onCreate() {
            super.onCreate();
            this.mBinder = new MusicUserContentBinder(this);
        }

        @Override // android.app.Service
        public IBinder onBind(Intent intent) {
            return this.mBinder;
        }
    }
}
