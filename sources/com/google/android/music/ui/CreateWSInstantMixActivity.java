package com.google.android.music.ui;

import android.support.v4.util.Pair;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gsf.Gservices;
import com.google.android.music.Factory;
import com.google.android.music.R;
import com.google.android.music.cloudclient.MusicCloud;
import com.google.android.music.cloudclient.RadioFeedResponse;
import com.google.android.music.cloudclient.RemoteTrackId;
import com.google.android.music.medialist.TracksSongList;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.provider.contracts.AudioContract;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.sync.google.model.Track;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.MusicUtils;
import java.io.IOException;
import java.util.List;

/* loaded from: classes2.dex */
public class CreateWSInstantMixActivity extends CreateEphemeralMixActivity {
    private final String TAG = "MusicWSInstantMix";

    @Override // com.google.android.music.ui.CreateEphemeralMixActivity
    protected int getMixDialogDrawable() {
        return R.drawable.ic_instant_mix_gray;
    }

    @Override // com.google.android.music.ui.CreateEphemeralMixActivity
    protected String getMixDialogText() {
        return getString(R.string.preparing_instant_mix_with_seed_free, new Object[]{this.mName});
    }

    @Override // com.google.android.music.ui.CreateEphemeralMixActivity
    protected String getErrorText() {
        return getString(R.string.prepare_instant_mix_failed_free);
    }

    @Override // com.google.android.music.ui.CreateEphemeralMixActivity
    protected TracksSongList getSongListFromRadioFeed() {
        List<Track> list;
        Pair<String, Integer> seedFromMixDescriptor = getSeedFromMixDescriptor(MusicUtils.getSongListRadioMixDescriptor(getApplicationContext(), this.mSongListFromIntent));
        String str = seedFromMixDescriptor.first;
        int intValue = seedFromMixDescriptor.second.intValue();
        TracksSongList tracksSongList = null;
        if (TextUtils.isEmpty(str) || intValue == -1) {
            return null;
        }
        MusicCloud musicCloud = Factory.getMusicCloud(getApplicationContext());
        Object obj = new Object();
        try {
            try {
                RadioFeedResponse wSInstantMixFeed = musicCloud.getWSInstantMixFeed(str, intValue, Gservices.getInt(getContentResolver(), "music_ws_instant_mix_size", 25), MusicPreferences.getMusicPreferences(getApplicationContext(), obj).getContentFilter());
                if (wSInstantMixFeed.mRadioData != null && wSInstantMixFeed.mRadioData.mRadioStations != null && wSInstantMixFeed.mRadioData.mRadioStations.size() != 0) {
                    list = wSInstantMixFeed.mRadioData.mRadioStations.get(0).mTracks;
                } else {
                    list = null;
                }
                if (list == null || list.size() <= 1) {
                    Log.e("MusicWSInstantMix", "WS instant mix result is empty or too small.");
                } else {
                    tracksSongList = TracksSongList.createList(list, ContainerDescriptor.newWSInstantMixDescriptor(this.mName, str, intValue));
                }
            } catch (IOException e) {
                String valueOf = String.valueOf(e.getMessage());
                Log.e("MusicWSInstantMix", valueOf.length() != 0 ? "Failed to get WS instant mix entries: ".concat(valueOf) : new String("Failed to get WS instant mix entries: "));
            } catch (InterruptedException e2) {
                Log.w("MusicWSInstantMix", "Interrupted while getting WS instant mix entries");
            }
            return tracksSongList;
        } finally {
            MusicPreferences.releaseMusicPreferences(obj);
        }
    }

    private Pair<String, Integer> getSeedFromMixDescriptor(MixDescriptor mix) {
        String remoteSeedId;
        int i = 2;
        switch (AnonymousClass1.$SwitchMap$com$google$android$music$mix$MixDescriptor$Type[mix.getType().ordinal()]) {
            case 1:
                if (mix.hasLocalSeedId()) {
                    ColumnIndexableCursor query = MusicUtils.query(this, AudioContract.getAudioUri(mix.getLocalSeedId()), new String[]{"SourceId", "SourceType"}, null, null, null);
                    if (query == null || !query.moveToFirst()) {
                        return null;
                    }
                    RemoteTrackId createTrackId = RemoteTrackId.createTrackId(query.getString(0), query.getInt(1));
                    if (createTrackId == null) {
                        remoteSeedId = null;
                        i = -1;
                        break;
                    } else {
                        String remoteId = createTrackId.getRemoteId();
                        if (createTrackId.getType() == RemoteTrackId.Type.LOCKER) {
                            remoteSeedId = remoteId;
                            i = 1;
                            break;
                        } else {
                            remoteSeedId = remoteId;
                            break;
                        }
                    }
                } else {
                    remoteSeedId = mix.getRemoteSeedId();
                    break;
                }
                // break;
            // case 2:
                // i = 3;
                // remoteSeedId = mix.getRemoteSeedId();
                // break;
            // case 3:
                // i = 4;
                // remoteSeedId = mix.getRemoteSeedId();
                // break;
            // case 4:
                // i = 5;
                // remoteSeedId = mix.getRemoteSeedId();
                // break;
            // case 5:
                // i = 8;
                // remoteSeedId = mix.getRemoteSeedId();
                // break;
            // case 6:
                // i = 9;
                // remoteSeedId = mix.getRemoteSeedId();
                // break;
            // default:
                // throw new IllegalStateException("Unhandled seed type");
        }
        return new Pair<>(remoteSeedId, Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.ui.CreateWSInstantMixActivity$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$mix$MixDescriptor$Type;

        static {
            int[] iArr = new int[MixDescriptor.Type.values().length];
            $SwitchMap$com$google$android$music$mix$MixDescriptor$Type = iArr;
            try {
                iArr[MixDescriptor.Type.TRACK_SEED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$mix$MixDescriptor$Type[MixDescriptor.Type.ALBUM_SEED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$mix$MixDescriptor$Type[MixDescriptor.Type.ARTIST_SEED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$android$music$mix$MixDescriptor$Type[MixDescriptor.Type.GENRE_SEED.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$android$music$mix$MixDescriptor$Type[MixDescriptor.Type.PLAYLIST_SEED.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$android$music$mix$MixDescriptor$Type[MixDescriptor.Type.CURATED_SEED.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
        }
    }
}
