package com.google.android.music.store;

import android.accounts.Account;
import android.content.ContentValues;
import android.content.Context;
import android.database.ContentObserver;
import android.util.Log;
import com.google.android.gsf.Gservices;
import com.google.android.music.Factory;
import com.google.android.music.cloudclient.RadioEditStationsResponse;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.store.MusicContent;
import com.google.android.music.sync.google.model.RadioSeed;
import com.google.android.music.sync.google.model.SyncableRadioStation;
import com.google.android.music.utils.MusicUtils;
import java.io.IOException;

/* loaded from: classes2.dex */
public class DownloadRadioStationHelper {
    public static RadioEditStationsResponse createRemoteRadioStation(Context context, RadioStation radioStation) {
        MusicUtils.assertNotMainThreadIfDev();
        Object obj = new Object();
        MusicPreferences musicPreferences = MusicPreferences.getMusicPreferences(context, obj);
        try {
            int contentFilter = musicPreferences.getContentFilter();
            Account streamingAccount = musicPreferences.getStreamingAccount();
            MusicPreferences.releaseMusicPreferences(obj);
            if (streamingAccount == null) {
                Log.e("RadioStationHelper", "Failed to get account");
                return null;
            }
            int i = Gservices.getInt(context.getContentResolver(), "music_radio_feed_size", 25);
            try {
                SyncableRadioStation syncableRadioStation = new SyncableRadioStation();
                syncableRadioStation.mClientId = radioStation.getClientId();
                syncableRadioStation.mLastModifiedTimestamp = System.currentTimeMillis() * 1000;
                syncableRadioStation.mImageType = 1;
                syncableRadioStation.mIsInLibrary = true;
                syncableRadioStation.mSeed = RadioSeed.createRadioSeed(radioStation.getSeedSourceId(), radioStation.getSeedSourceType());
                RadioEditStationsResponse createRadioStation = Factory.getMusicCloud(context).createRadioStation(syncableRadioStation, false, i, contentFilter);
                if (createRadioStation != null && createRadioStation.mMutateResponses != null && !createRadioStation.mMutateResponses.isEmpty()) {
                    updateRecommendedRadioRemoteId(context, radioStation, createRadioStation);
                    return createRadioStation;
                }
                return null;
            } catch (IOException e) {
                Log.e("RadioStationHelper", "Failed to create radio station: ", e);
                return null;
            } catch (InterruptedException e2) {
                Log.w("RadioStationHelper", "Interrupted while creating radio station");
                return null;
            }
        } catch (Throwable th) {
            MusicPreferences.releaseMusicPreferences(obj);
            throw th;
        }
    }

    private static void updateRecommendedRadioRemoteId(Context context, RadioStation station, RadioEditStationsResponse result) {
        Store store = Store.getInstance(context);
        DatabaseWrapper beginRead = store.beginRead();
        try {
            ContentValues contentValues = new ContentValues(1);
            contentValues.put("IsInLibrary", (Integer) 1);
            contentValues.put("SourceId", result.mMutateResponses.get(0).mId);
            if (beginRead.update("RADIO_STATIONS", contentValues, "Id=?", new String[]{String.valueOf(station.getId())}) == 1) {
                context.getContentResolver().notifyChange(MusicContent.RadioStations.CONTENT_URI, (ContentObserver) null, true);
            }
        } finally {
            store.endRead(beginRead);
        }
    }
}
