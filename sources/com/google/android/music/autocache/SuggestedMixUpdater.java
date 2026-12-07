package com.google.android.music.autocache;

import android.accounts.Account;
import android.content.ContentResolver;
import android.content.Context;
import android.text.TextUtils;
import com.google.android.gsf.Gservices;
import com.google.android.music.Factory;
import com.google.android.music.Feature;
import com.google.android.music.cloudclient.MusicCloud;
import com.google.android.music.cloudclient.RadioFeedResponse;
import com.google.android.music.log.Log;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.store.MusicFileDatabaseRepository;
import com.google.android.music.store.Store;
import com.google.android.music.sync.api.MusicUrl;
import com.google.android.music.sync.google.model.SyncableRadioStation;
import com.google.android.music.sync.google.model.Track;
import java.io.IOException;
import java.util.List;

/* loaded from: classes.dex */
class SuggestedMixUpdater {
    private final MusicCloud mCloudClient;
    private final Context mContext;
    private final MusicFileDatabaseRepository mMusicFileDatabaseRepository;
    private final MusicPreferences mPrefs;
    private final Store mStore;
    private static final String TAG = AutoCacheLog.TAG;
    private static final boolean LOGV = AutoCacheLog.LOGV;

    /* JADX INFO: Access modifiers changed from: package-private */
    public SuggestedMixUpdater(Context context, MusicPreferences prefs) {
        this.mContext = context;
        this.mCloudClient = Factory.getMusicCloud(context);
        this.mStore = Store.getInstance(context);
        this.mMusicFileDatabaseRepository = new MusicFileDatabaseRepository(this.mStore);
        this.mPrefs = prefs;
    }

    private static int getMaxNumberOfSeeds(ContentResolver resolver) {
        return Gservices.getInt(resolver, "music_max_suggested_mixes", 4);
    }

    private static int getMaxMixSize(ContentResolver resolver) {
        return Gservices.getInt(resolver, "music_suggested_mix_size", 25);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean cleanupIfDisabled(Context context) {
        ContentResolver contentResolver = context.getContentResolver();
        int maxNumberOfSeeds = getMaxNumberOfSeeds(contentResolver);
        int maxMixSize = getMaxMixSize(contentResolver);
        boolean z = true;
        if (maxNumberOfSeeds <= 0 || maxMixSize <= 0) {
            if (LOGV) {
                Log.d(TAG, String.format("Suggested mixes turned off via GSerives. Seeds: %d, Mix size: %d", Integer.valueOf(maxNumberOfSeeds), Integer.valueOf(maxMixSize)));
            }
        } else {
            int i = Gservices.getInt(contentResolver, "music_suggested_mixes_min_locker_tracks", 200);
            if (i > 0 && !this.mMusicFileDatabaseRepository.hasRemoteSongs(i)) {
                if (LOGV) {
                    String str = TAG;
                    StringBuilder sb = new StringBuilder(60);
                    sb.append("Suggested mixes turned off. Locker has less than ");
                    sb.append(i);
                    Log.d(str, sb.toString());
                }
            } else {
                z = false;
            }
        }
        if (z && Feature.get().isNonUiTestSafeDbOperationsAllowed(context)) {
            Store.getInstance(context).removeAllSuggestedMixes();
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean updateMixes() {
        Account streamingAccount = null;
        boolean z = false;
        try {
            if (false) { throw (IOException) null; }
            if (false) { throw (InterruptedException) null; }
            streamingAccount = this.mPrefs.getStreamingAccount();
        } catch (IOException e) {
            String str = TAG;
            String valueOf = String.valueOf(e.getMessage());
            Log.e(str, valueOf.length() != 0 ? "IOException while updating suggested mixes. ".concat(valueOf) : new String("IOException while updating suggested mixes. "));
            if (LOGV) {
                Log.e(TAG, "IOException", e);
            }
        } catch (InterruptedException e2) {
            String str2 = TAG;
            String valueOf2 = String.valueOf(e2.getMessage());
            Log.e(str2, valueOf2.length() != 0 ? "InterruptedException while updating suggested mixes. ".concat(valueOf2) : new String("InterruptedException while updating suggested mixes. "));
            if (LOGV) {
                Log.e(TAG, "InterruptedException", e2);
            }
        }
        if (streamingAccount == null) {
            Log.w(TAG, "No valid streaming account configured");
            return false;
        }
        if (LOGV) {
            String str3 = TAG;
            String valueOf3 = String.valueOf(streamingAccount);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf3).length() + 37);
            sb.append("Updating suggested mixes for account=");
            sb.append(valueOf3);
            Log.v(str3, sb.toString());
        }
        if (cleanupIfDisabled(this.mContext)) {
            return false;
        }
        int computeAccountHash = Store.computeAccountHash(streamingAccount);
        int maxNumberOfSeeds = getMaxNumberOfSeeds(this.mContext.getContentResolver());
        int maxMixSize = getMaxMixSize(this.mContext.getContentResolver());
        if (maxNumberOfSeeds > 0 && maxMixSize > 0) {
            RadioFeedResponse mixesFeed;
            try {
                mixesFeed = this.mCloudClient.getMixesFeed(maxNumberOfSeeds, maxMixSize, this.mPrefs.getContentFilter(), MusicUrl.RadioFeedReason.AUTO_CACHE);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return false;
            } catch (java.io.IOException e) {
                Log.e(TAG, "Failed to fetch suggested mixes", e);
                return false;
            }
            if (mixesFeed != null && mixesFeed.mRadioData != null && mixesFeed.mRadioData.mRadioStations != null && mixesFeed.mRadioData.mRadioStations.size() >= 1) {
                z = storeMixes(computeAccountHash, mixesFeed);
                return z;
            }
            Log.e(TAG, "Failed to get suggested mixes content.");
            return false;
        }
        Log.wtf(TAG, String.format("Invalid  number of seeds (%d) or mix size (%d)", Integer.valueOf(maxNumberOfSeeds), Integer.valueOf(maxMixSize)));
        return false;
    }

    private boolean storeMixes(final int sourceAccount, final RadioFeedResponse radioFeedJson) {
        List<SyncableRadioStation> list = radioFeedJson.mRadioData.mRadioStations;
        int size = radioFeedJson.mRadioData.mRadioStations.size();
        String[] strArr = new String[size];
        String[] strArr2 = new String[size];
        List<Track>[] listArr = new List[size];
        String[] strArr3 = new String[size];
        int i = 0;
        for (SyncableRadioStation syncableRadioStation : list) {
            List<Track> list2 = syncableRadioStation.mTracks;
            if (list2.isEmpty()) {
                Log.e(TAG, "Empty suggested mix");
                return false;
            }
            Track track = list2.get(0);
            strArr[i] = track.getEffectiveRemoteId();
            if (TextUtils.isEmpty(strArr[i])) {
                String str = TAG;
                String valueOf = String.valueOf(track.toString());
                Log.wtf(str, valueOf.length() != 0 ? "Empty id for seed track: ".concat(valueOf) : new String("Empty id for seed track: "), new Exception());
                return false;
            }
            strArr2[i] = track.mTitle;
            listArr[i] = list2;
            if (track.mAlbumArtRef != null && !track.mAlbumArtRef.isEmpty()) {
                strArr3[i] = track.mAlbumArtRef.get(0).mUrl;
            }
            i++;
        }
        this.mStore.updateSuggestedMixes(sourceAccount, strArr, strArr2, listArr, strArr3);
        return true;
    }
}
