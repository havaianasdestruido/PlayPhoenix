package com.google.android.music.medialist;

import android.accounts.Account;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.music.cloudclient.LegacyJsonUtils;
import com.google.android.music.cloudclient.MixJson;
import com.google.android.music.document.Document;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.log.Log;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.store.Store;
import com.google.android.music.store.TagNormalizer;
import com.google.android.music.sync.google.model.Track;
import java.io.IOException;
import java.util.List;

/* loaded from: classes2.dex */
public class TracksSongList extends ExternalSongList {
    public static final Parcelable.Creator<TracksSongList> CREATOR = newParcelableCreator(TracksSongList.class);
    private static final String TAG = "TracksSongList";
    private final ContainerDescriptor mContainerDescriptor;
    private final List<Track> mTracks;

    public static TracksSongList createList(List<Track> tracks, ContainerDescriptor containerDescriptor) {
        return new TracksSongList(encodeAsString(tracks), containerDescriptor);
    }

    private static String encodeAsString(List<Track> tracks) {
        MixJson mixJson = new MixJson();
        mixJson.mTracks = tracks;
        return LegacyJsonUtils.toJsonString(mixJson);
    }

    private TracksSongList(String json, ContainerDescriptor containerDescriptor) {
        super(ContentIdentifier.Domain.NAUTILUS);
        try {
            this.mTracks = ((MixJson) LegacyJsonUtils.parseFromJsonString(MixJson.class, json)).mTracks;
            this.mContainerDescriptor = containerDescriptor;
        } catch (IOException e) {
            throw new RuntimeException("Failed to parse json", e);
        }
    }

    public TracksSongList(Parcel in) {
        super(in);
        try {
            this.mTracks = ((MixJson) LegacyJsonUtils.parseFromJsonString(MixJson.class, in.readString())).mTracks;
            this.mContainerDescriptor = (ContainerDescriptor) in.readParcelable(ContainerDescriptor.class.getClassLoader());
        } catch (IOException e) {
            throw new IllegalStateException("Failed to parse json", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.medialist.SongList, com.google.android.music.medialist.MediaList
    public void writeToParcelInternal(Parcel dest, int flags) {
        super.writeToParcelInternal(dest, flags);
        dest.writeString(encodeAsString(this.mTracks));
        dest.writeParcelable(this.mContainerDescriptor, 0);
    }

    public List<Track> getTracks() {
        return this.mTracks;
    }

    @Override // com.google.android.music.medialist.SongList
    public ContainerDescriptor getContainerDescriptor(Context context) {
        return this.mContainerDescriptor;
    }

    @Override // com.google.android.music.medialist.SongList
    public Document makeDocument(Context context) {
        String valueOf = String.valueOf(getClass().getName());
        throw new UnsupportedOperationException(valueOf.length() != 0 ? "Document creation is not supported for ".concat(valueOf) : new String("Document creation is not supported for "));
    }

    @Override // com.google.android.music.medialist.SongList
    public String getCanonicalId(Context context, TagNormalizer tagNormalizer) {
        return null;
    }

    @Override // com.google.android.music.medialist.ExternalSongList, com.google.android.music.medialist.SongList
    public boolean isRadioStation() {
        return false;
    }

    @Override // com.google.android.music.medialist.ExternalSongList, com.google.android.music.medialist.SongList
    public MixDescriptor getMixDescriptor(Context context) {
        return null;
    }

    @Override // com.google.android.music.medialist.MediaList
    public String[] getArgs() {
        return new String[]{encodeAsString(this.mTracks), this.mContainerDescriptor.toString()};
    }

    @Override // com.google.android.music.medialist.ExternalSongList
    public boolean isAddToStoreSupported() {
        return true;
    }

    @Override // com.google.android.music.medialist.ExternalSongList
    public long[] addToStore(Context context, boolean addToLibrary) {
        try {
            Account streamingAccount = MusicPreferences.getMusicPreferences(context, this).getStreamingAccount();
            MusicPreferences.releaseMusicPreferences(this);
            long[] jArr = null;
            if (streamingAccount == null) {
                return null;
            }
            List<Long> insertSongs = Store.getInstance(context).insertSongs(this, streamingAccount, addToLibrary);
            if (insertSongs != null) {
                jArr = new long[insertSongs.size()];
                int i = 0;
                for (Long l : insertSongs) {
                    jArr[i] = l.longValue();
                    i++;
                }
            } else {
                Log.w(TAG, "No songs were inserted");
            }
            return jArr;
        } catch (Throwable th) {
            MusicPreferences.releaseMusicPreferences(this);
            throw th;
        }
    }
}
