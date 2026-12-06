package com.google.android.music.utils;

import android.content.Context;
import com.google.android.gsf.Gservices;
import com.google.android.music.cloudclient.MusicCloud;
import com.google.android.music.cloudclient.RadioFeedResponse;
import com.google.android.music.log.Log;
import com.google.android.music.medialist.TracksSongList;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.sync.google.model.Track;
import java.io.IOException;
import java.util.List;

/* loaded from: classes2.dex */
public final class ArtistShuffleUtils {
    public static TracksSongList getTracksSongListForArtist(Context context, MusicPreferences musicPreferences, MusicCloud musicCloud, String artistMetajamId, String artistName) {
        List<Track> list;
        try {
            RadioFeedResponse artistShuffleFeed = musicCloud.getArtistShuffleFeed(artistMetajamId, Gservices.getInt(context.getContentResolver(), "music_artist_shuffle_size", 100), musicPreferences.getContentFilter());
            if (artistShuffleFeed.mRadioData != null && !CollectionUtils.isEmpty(artistShuffleFeed.mRadioData.mRadioStations)) {
                list = artistShuffleFeed.mRadioData.mRadioStations.get(0).mTracks;
            } else {
                list = null;
            }
            if (list == null || list.size() <= 1) {
                Log.e("ArtistShuffleUtils", "Artist shuffle result is empty or too small.");
                return null;
            }
            return TracksSongList.createList(list, ContainerDescriptor.newArtistShuffleDescriptor(artistMetajamId, artistName));
        } catch (IOException e) {
            String valueOf = String.valueOf(e.getMessage());
            Log.e("ArtistShuffleUtils", valueOf.length() != 0 ? "Failed to get artist shuffle entries: ".concat(valueOf) : new String("Failed to get artist shuffle entries: "));
            return null;
        } catch (InterruptedException e2) {
            Log.w("ArtistShuffleUtils", "Interrupted while getting artist shuffle entries");
            return null;
        }
    }
}
