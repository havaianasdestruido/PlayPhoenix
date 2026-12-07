package com.google.android.music.ui.playback;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.support.v4.util.Pair;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.music.Factory;
import com.google.android.music.Feature;
import com.google.android.music.ads.ContainerStartContext;
import com.google.android.music.document.Document;
import com.google.android.music.medialist.ArtistSongList;
import com.google.android.music.medialist.NautilusArtistSongList;
import com.google.android.music.medialist.SongList;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.playback2.client.PlaybackClient;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.store.MusicContent;
import com.google.android.music.store.RadioStation;
import com.google.android.music.sync.google.gcm.IntentUtils;
import com.google.android.music.ui.CreateArtistShuffleActivity;
import com.google.android.music.ui.CreateWSInstantMixActivity;
import com.google.android.music.ui.mylibrary.RadioPageActivity;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.async.AsyncRunner;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public final class PlaybackUtils {
    public static void playArtistShuffle(final Context context, final SongList songList, MusicPreferences prefs) {
        Preconditions.checkNotNull(songList);
        if ((songList instanceof NautilusArtistSongList) || (songList instanceof ArtistSongList)) {
            if (!prefs.isArtistShuffleRadioEnabled() || prefs.isDownloadedOnlyMode()) {
                PlaybackClient.getInstance(context).playSongList(songList, 0, true, true);
                return;
            }
            final Context applicationContext = context.getApplicationContext();
            MusicUtils.runAsyncWithCallback(new AsyncRunner() { // from class: com.google.android.music.ui.playback.PlaybackUtils.1
                MixDescriptor mMixDescriptor;

                @Override // com.google.android.music.utils.async.AsyncRunner
                public void backgroundTask() {
                    this.mMixDescriptor = MusicUtils.getSongListRadioMixDescriptor(applicationContext, songList, true);
                }

                @Override // com.google.android.music.utils.async.AsyncRunner
                public void taskCompleted() {
                    if (MusicUtils.isContextValid(context) && this.mMixDescriptor != null) {
                        Intent intent = new Intent(context, CreateArtistShuffleActivity.class);
                        String remoteSeedId = this.mMixDescriptor.getRemoteSeedId();
                        long localSeedId = this.mMixDescriptor.getLocalSeedId();
                        if (!TextUtils.isEmpty(remoteSeedId)) {
                            intent.putExtra("remoteId", remoteSeedId);
                        } else if (localSeedId != -1) {
                            intent.putExtra("localId", localSeedId);
                        } else {
                            throw new IllegalStateException("Missing seed id");
                        }
                        intent.putExtra("name", this.mMixDescriptor.getName());
                        IntentUtils.setParcelable(intent, "songlist", songList);
                        context.startActivity(intent);
                    }
                }
            });
            return;
        }
        Log.wtf("PlaybackUtils", "Unexpected songList type to play artist shuffle");
    }

    public static void launchRadioPage(final Context context, final long radioId, final String name, final Document doc) {
        final Context applicationContext = context.getApplicationContext();
        MusicUtils.runAsyncWithCallback(new AsyncRunner() { // from class: com.google.android.music.ui.playback.PlaybackUtils.2
            String displayRadioSeedId;
            int displayRadioSeedType;
            Pair<String, Integer> seed;

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void backgroundTask() {
                Pair<String, Integer> radioPageSeed = MusicContent.RadioStations.getRadioPageSeed(applicationContext, radioId);
                this.seed = radioPageSeed;
                if (radioPageSeed != null) {
                    this.displayRadioSeedId = radioPageSeed.first;
                    this.displayRadioSeedType = this.seed.second.intValue();
                }
            }

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void taskCompleted() {
                if (MusicUtils.isContextValid(context) && this.seed != null) {
                    Intent intent = new Intent(context, RadioPageActivity.class);
                    intent.putExtra("mixType", MixDescriptor.Type.RADIO.ordinal());
                    intent.putExtra("radioLocalId", radioId);
                    intent.putExtra("seedRemoteId", this.seed.first);
                    intent.putExtra("name", name);
                    intent.putExtra("contentCategory", doc.getRadioContentCategory().orNull());
                    intent.putExtra("displayRadioSeedId", this.displayRadioSeedId);
                    intent.putExtra("displayRadioSeedType", this.displayRadioSeedType);
                    IntentUtils.setParcelable(intent, "radioDocument", doc);
                    context.startActivity(intent);
                }
            }
        });
    }

    public static void launchSuggestedMixRadioPage(final Context context, final Document doc) {
        int suggestedRadioSeedType = RadioStation.getSuggestedRadioSeedType(doc.getRadioSeedId());
        String title = doc.getTitle();
        Intent radioIntent = getRadioIntent(context, 1);
        radioIntent.putExtra("mixType", MusicContent.RadioStations.getMixDescriptorSeedType(suggestedRadioSeedType).ordinal());
        radioIntent.putExtra("seedRemoteId", doc.getRadioSeedId());
        radioIntent.putExtra("name", title);
        IntentUtils.setParcelable(radioIntent, "suggestedMixSonglist", doc.getSongList(context));
        launchRadioBasedOnMode(context, radioIntent, null, 1);
    }

    public static void playWSInstantMix(final Context context, final SongList songList, MusicPreferences prefs) {
        Preconditions.checkNotNull(songList);
        if (prefs.isDownloadedOnlyMode()) {
            PlaybackClient.getInstance(context).playSongList(songList, 0, true, true);
            return;
        }
        final Context applicationContext = context.getApplicationContext();
        MusicUtils.runAsyncWithCallback(new AsyncRunner() { // from class: com.google.android.music.ui.playback.PlaybackUtils.3
            MixDescriptor mMixDescriptor;

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void backgroundTask() {
                this.mMixDescriptor = MusicUtils.getSongListRadioMixDescriptor(applicationContext, songList, true);
            }

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void taskCompleted() {
                if (MusicUtils.isContextValid(context) && this.mMixDescriptor != null) {
                    Intent intent = new Intent(context, CreateWSInstantMixActivity.class);
                    intent.putExtra("name", this.mMixDescriptor.getName());
                    IntentUtils.setParcelable(intent, "songlist", songList);
                    context.startActivity(intent);
                }
            }
        });
    }

    public static void playRadio(Context context, long radioId, String seedRemoteId, String name, String contentCategory, boolean hasLocal) {
        Intent intent = new Intent(context, CreateMixActivity.class);
        intent.putExtra("mixType", MixDescriptor.Type.RADIO.ordinal());
        intent.putExtra("radioLocalId", radioId);
        intent.putExtra("seedRemoteId", seedRemoteId);
        intent.putExtra("name", name);
        intent.putExtra("contentCategory", contentCategory);
        intent.putExtra("hasLocal", hasLocal);
        startCreateMixActivityMayPlayVideoAds(context, intent, false);
    }

    public static void playImFeelingLuckyRadio(Context context, boolean skipAds) {
        Intent intent = new Intent(context, CreateMixActivity.class);
        intent.putExtra("mixType", MixDescriptor.Type.LUCKY_RADIO.ordinal());
        startCreateMixActivityMayPlayVideoAds(context, intent, skipAds);
    }

    public static Intent getIflStartIntentIfAvailable(Context context) {
        if (MusicUtils.canStartImFeelingLucky(context)) {
            Intent intent = new Intent(context, CreateMixActivity.class);
            intent.putExtra("mixType", MixDescriptor.Type.LUCKY_RADIO.ordinal());
            intent.putExtra("skipPrerollAds", false);
            if (Feature.get().isVideoAdsEnabled(context)) {
                intent.putExtra("autoplay", false);
            }
            return intent;
        }
        return null;
    }

    public static void startCreateMixActivityMayPlayVideoAds(Context context, Intent mixIntent, boolean skipAds) {
        Factory.getMusicEventLogger(context).logTimingEvent(PlayMusicLogClient.PlaylogMusicClientExtension.TimingEventInfo.EventType.UI_REQUEST_PLAYBACK, PlayMusicLogClient.PlaylogMusicClientExtension.TimingEventInfo.TimingType.BEFORE);
        mixIntent.putExtra("skipPrerollAds", skipAds);
        if (Feature.get().isVideoAdsEnabled(context) && !skipAds) {
            mixIntent.putExtra("autoplay", false);
        }
        context.startActivity(mixIntent);
    }

    public static Intent getRadioIntent(Context context, final int launchAndPlayMode) {
        if (launchAndPlayMode == 1) {
            return new Intent(context, RadioPageActivity.class);
        }
        if (launchAndPlayMode == 2) {
            return new Intent(context, CreateMixActivity.class);
        }
        if (launchAndPlayMode == 3) {
            Intent intent = new Intent(context, RadioPageActivity.class);
            intent.putExtra("autoplay", true);
            intent.putExtra("skipAds", true);
            return intent;
        }
        Intent intent2 = new Intent(context, RadioPageActivity.class);
        Log.wtf("PlaybackUtils", "Invalid launchAndPlayMode");
        return intent2;
    }

    private static void playOrLaunchGenreRadio(Context context, String name, String genreId, String artLocation, Document doc, final int launchAndPlayMode) {
        if (TextUtils.isEmpty(name)) {
            throw new IllegalArgumentException("Missing mix name");
        }
        if (TextUtils.isEmpty(genreId)) {
            throw new IllegalArgumentException("Missing genre id");
        }
        Intent radioIntent = getRadioIntent(context, launchAndPlayMode);
        radioIntent.putExtra("seedRemoteId", genreId);
        radioIntent.putExtra("mixType", MixDescriptor.Type.GENRE_SEED.ordinal());
        radioIntent.putExtra("name", name);
        radioIntent.putExtra("artLocation", artLocation);
        launchRadioBasedOnMode(context, radioIntent, doc, launchAndPlayMode);
    }

    public static void launchRadioBasedOnMode(Context context, Intent i, Document doc, final int launchAndPlayMode) {
        if (launchAndPlayMode == 2) {
            startCreateMixActivityMayPlayVideoAds(context, i, false);
            return;
        }
        if (doc != null) {
            IntentUtils.setParcelable(i, "radioDocument", doc);
        }
        context.startActivity(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void playOrLaunchRadio(final Context context, final Activity activityToClose, final MixDescriptor mixDescriptor, final Document doc, final int launchAndPlayMode) {
        if (MusicUtils.isContextValid(context) && mixDescriptor != null) {
            Intent radioIntent = getRadioIntent(context, launchAndPlayMode);
            String remoteSeedId = mixDescriptor.getRemoteSeedId();
            long localSeedId = mixDescriptor.getLocalSeedId();
            if (!TextUtils.isEmpty(remoteSeedId)) {
                radioIntent.putExtra("seedRemoteId", remoteSeedId);
            } else if (localSeedId != -1) {
                radioIntent.putExtra("seedLocalId", localSeedId);
            } else {
                throw new IllegalStateException("Missing seed id");
            }
            radioIntent.putExtra("mixType", mixDescriptor.getType().ordinal());
            radioIntent.putExtra("name", mixDescriptor.getName());
            radioIntent.putExtra("artLocation", mixDescriptor.getArtLocation());
            launchRadioBasedOnMode(context, radioIntent, doc, launchAndPlayMode);
        }
        if (activityToClose != null) {
            activityToClose.finish();
        }
    }

    public static void launchGenreRadioPage(Context context, String name, String genreId, String artLocation, Document doc) {
        playOrLaunchGenreRadio(context, name, genreId, artLocation, doc, 1);
    }

    public static void launchAndPlayGenreRadio(Context context, String name, String genreId, String artLocation) {
        playOrLaunchGenreRadio(context, name, genreId, artLocation, null, 3);
    }

    public static void launchAndPlayRadioAndCloseActivity(final Context context, final Activity activityToClose, final MixDescriptor mixDescriptor) {
        Preconditions.checkNotNull(mixDescriptor, "MixDescriptor cannot be null!");
        playOrLaunchRadio(context, activityToClose, mixDescriptor, (Document) null, 3);
    }

    private static void playOrLaunchRadio(final Context context, final Activity activityToClose, final SongList songList, final Document doc, final int launchAndPlayMode) {
        Preconditions.checkNotNull(songList);
        final Context applicationContext = context.getApplicationContext();
        MusicUtils.runAsyncWithCallback(new AsyncRunner() { // from class: com.google.android.music.ui.playback.PlaybackUtils.4
            private MixDescriptor mMixDescriptor;

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void backgroundTask() {
                this.mMixDescriptor = MusicUtils.getSongListRadioMixDescriptor(applicationContext, songList);
            }

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void taskCompleted() {
                PlaybackUtils.playOrLaunchRadio(context, activityToClose, this.mMixDescriptor, doc, launchAndPlayMode);
            }
        });
    }

    public static void playRadio(Context context, SongList songList) {
        playOrLaunchRadio(context, (Activity) null, songList, (Document) null, 2);
    }

    public static void playRecommendedRadio(Context context, String seedId, int seedType, String name, String artUrl, String contentCategory, String searchEntryContext, Optional<ContainerStartContext> containerStartContext) {
        playOrLaunchRecommendedRadio(context, seedId, seedType, name, artUrl, contentCategory, (Document) null, searchEntryContext, containerStartContext, 2);
    }

    public static void launchAndPlayRecommendedRadio(Context context, String seedId, int seedType, String name, String artUrl, String contentCategory, Optional<ContainerStartContext> containerStartContext) {
        playOrLaunchRecommendedRadio(context, seedId, seedType, name, artUrl, contentCategory, (Document) null, (String) null, containerStartContext, 3);
    }

    private static void playOrLaunchRecommendedRadio(Context context, String seedId, int seedType, String name, String artUrl, String contentCategory, Document doc, String searchEntryContext, Optional<ContainerStartContext> containerStartContext, final int launchAndPlayMode) {
        playOrLaunchRecommendedRadio(context, seedId, MusicContent.RadioStations.getMixDescriptorSeedType(seedType), name, artUrl, contentCategory, searchEntryContext, containerStartContext, doc, launchAndPlayMode);
    }

    private static void playOrLaunchRecommendedRadio(Context context, String seedId, MixDescriptor.Type seedType, String name, String artUrl, String contentCategory, String searchEntryContext, Optional<ContainerStartContext> containerStartContext, Document doc, final int launchAndPlayMode) {
        if (TextUtils.isEmpty(name)) {
            throw new IllegalArgumentException("Missing mix name");
        }
        launchRadioBasedOnMode(context, getPlayOrLaunchRecommendedRadioIntent(context, seedId, seedType, name, artUrl, contentCategory, searchEntryContext, containerStartContext, launchAndPlayMode), doc, launchAndPlayMode);
    }

    public static Intent getPlayOrLaunchRecommendedRadioIntent(Context context, String seedId, MixDescriptor.Type seedType, String name, String artUrl, String contentCategory, String searchEntryContext, Optional<ContainerStartContext> containerStartContext, final int launchAndPlayMode) {
        Intent radioIntent = getRadioIntent(context, launchAndPlayMode);
        radioIntent.putExtra("mixType", seedType.ordinal());
        radioIntent.putExtra("seedRemoteId", seedId);
        radioIntent.putExtra("name", name);
        radioIntent.putExtra("artLocation", artUrl);
        radioIntent.putExtra("isRecommendation", true);
        radioIntent.putExtra("searchEntryContext", searchEntryContext);
        radioIntent.putExtra("contentCategory", contentCategory);
        if (containerStartContext.isPresent()) {
            IntentUtils.setParcelable(radioIntent, "stationStartContext", containerStartContext.get());
        }
        return radioIntent;
    }

    public static void launchRecommendedRadioPage(Context context, String seedId, int seedType, String name, String artUrl, String contentCategory, Optional<ContainerStartContext> containerStartContext, Document doc) {
        playOrLaunchRecommendedRadio(context, seedId, seedType, name, artUrl, contentCategory, doc, (String) null, containerStartContext, 1);
    }
}
