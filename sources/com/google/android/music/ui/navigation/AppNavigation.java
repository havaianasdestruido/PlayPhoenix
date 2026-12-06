package com.google.android.music.ui.navigation;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Toast;
import com.google.android.music.Factory;
import com.google.android.music.R;
import com.google.android.music.api.MusicLinks;
import com.google.android.music.document.Document;
import com.google.android.music.download.IntentConstants;
import com.google.android.music.log.Log;
import com.google.android.music.medialist.NautilusAlbumSongList;
import com.google.android.music.medialist.SongList;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.models.SignupNavigationContext;
import com.google.android.music.navigation.AppNavigationHelper;
import com.google.android.music.navigation.OpenMetajamItemCallback;
import com.google.android.music.playback2.client.PlaybackClient;
import com.google.android.music.store.MusicContent;
import com.google.android.music.ui.AppNavigationMetajamHelper;
import com.google.android.music.ui.BaseActivity;
import com.google.android.music.ui.HomeActivity;
import com.google.android.music.ui.TrackContainerActivity;
import com.google.android.music.ui.UIStateManager;
import com.google.android.music.ui.mylibrary.RadioPageActivity;
import com.google.android.music.ui.quiz.GenreQuizActivity;
import com.google.android.music.ui.quiz.QuizActivity;
import com.google.android.music.ui.settings.MusicSettingsActivity;
import com.google.android.music.ui.sharing.SharedSongsActivity;
import com.google.android.music.ui.tutorial.TutorialUtils;
import com.google.android.music.ui.utils.HelpFeedbackUtil;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.OpenMetajamItemInfo;
import com.google.android.music.utils.async.AsyncWorkers;
import com.google.android.music.utils.async.HandlerExecutorService;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListeningExecutorService;
import com.google.common.util.concurrent.MoreExecutors;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public class AppNavigation {
    private static final Set<String> NEW_HOME_INTENT_KEYS_WHITELIST;

    static {
        HashSet hashSet = new HashSet();
        hashSet.add("music:home:screen");
        hashSet.add("metajamIdDestination");
        hashSet.add("playlistShareTokenDestination");
        hashSet.add("isRadioDestination");
        hashSet.add("autoPlay");
        hashSet.add("showMyPodcasts");
        hashSet.add("myLibraryTab");
        NEW_HOME_INTENT_KEYS_WHITELIST = ImmutableSet.copyOf((Collection) hashSet);
    }

    public static boolean areHomeIntentsEqual(Intent oldIntent, Intent newIntent) {
        if (newIntent == null) {
            return oldIntent == null;
        }
        Intent cloneIntentForHomeComparison = cloneIntentForHomeComparison(oldIntent);
        Intent cloneIntentForHomeComparison2 = cloneIntentForHomeComparison(newIntent);
        HashSet<String> hashSet = new HashSet();
        hashSet.addAll(cloneIntentForHomeComparison2.getExtras().keySet());
        hashSet.addAll(cloneIntentForHomeComparison.getExtras().keySet());
        for (String str : hashSet) {
            if ("music:home:screen".equals(str)) {
                String string = cloneIntentForHomeComparison.getExtras().getString(str);
                String string2 = cloneIntentForHomeComparison2.getExtras().getString(str);
                if (string2 != null || string == null) {
                    if (!Objects.equal(string, string2)) {
                        return false;
                    }
                }
            } else if (!Objects.equal(cloneIntentForHomeComparison2.getExtras().get(str), cloneIntentForHomeComparison.getExtras().get(str))) {
                return false;
            }
        }
        return true;
    }

    private static Intent cloneIntentForHomeComparison(Intent source) {
        if (source == null) {
            return null;
        }
        Intent intent = new Intent(source);
        Bundle extras = source.getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        Bundle bundle = new Bundle(extras);
        for (String str : extras.keySet()) {
            if (!NEW_HOME_INTENT_KEYS_WHITELIST.contains(str)) {
                bundle.remove(str);
            }
        }
        intent.replaceExtras(bundle);
        return intent;
    }

    public static void showHomeScreen(final BaseActivity activity, HomeActivity.Screen screenToShow, boolean openMenu) {
        if (screenToShow == HomeActivity.Screen.SHOP) {
            Intent musicStoreIntent = IntentConstants.getMusicStoreIntent(UIStateManager.getInstance().getPrefs());
            if (activity.getPackageManager().resolveActivity(musicStoreIntent, 0) != null) {
                activity.startActivity(musicStoreIntent);
            } else {
                Toast.makeText(activity, R.string.install_play_store, 1).show();
            }
        } else if (screenToShow == HomeActivity.Screen.SETTINGS) {
            activity.closeSideDrawer();
            activity.startActivity(new Intent(activity, MusicSettingsActivity.class));
        } else if (screenToShow == HomeActivity.Screen.HELP) {
            activity.closeSideDrawer(false);
            HelpFeedbackUtil.launchHelpFeedback(activity);
        } else if (screenToShow == HomeActivity.Screen.UPGRADE_TO_FAMILY) {
            TutorialUtils.launchUpsell((Activity) activity, SignupNavigationContext.FROM_DRAWER, false);
        } else {
            Intent createHomeScreenIntent = HomeActivity.createHomeScreenIntent(activity, screenToShow);
            BaseActivity.putExtraDrawerState(createHomeScreenIntent, openMenu, true);
            activity.startActivity(createHomeScreenIntent);
        }
    }

    public static void showMyLibraryScreen(final Context context, int tabToSelect) {
        Intent createHomeScreenIntent = HomeActivity.createHomeScreenIntent(context, HomeActivity.Screen.MY_LIBRARY);
        createHomeScreenIntent.putExtra("myLibraryTab", tabToSelect);
        createHomeScreenIntent.addFlags(335544320);
        context.startActivity(createHomeScreenIntent);
    }

    public static int getHelpLinkResId(Context context) {
        if (Factory.getMusicPreferences(context).isDownloadedOnlyMode()) {
            return R.string.offline_help_link;
        }
        return R.string.general_help_link;
    }

    public static void startQuiz(Context context) {
        startQuiz(context, null, null, false, false);
    }

    public static void startQuiz(Context context, String metajamIdDestination, String playlistShareTokenDestination, boolean isRadioDestination, boolean autoPlay) {
        Intent genreQuizIntent = getGenreQuizIntent(context, getGoListenNowIntent(context, metajamIdDestination, playlistShareTokenDestination, isRadioDestination, autoPlay));
        if (genreQuizIntent != null) {
            context.startActivity(genreQuizIntent);
        }
    }

    public static void startQuizForResult(Activity activity, int requestCode) {
        activity.startActivityForResult(getGenreQuizIntent(activity, null), requestCode);
    }

    public static void goHome(Context context) {
        goHome(context, false);
    }

    public static void goHome(Context context, boolean allowTutorial) {
        Intent createHomeScreenIntent = HomeActivity.createHomeScreenIntent(context, allowTutorial);
        createHomeScreenIntent.addFlags(335544320);
        context.startActivity(createHomeScreenIntent);
    }

    public static void goHome(Context context, boolean allowTutorial, boolean fromLink) {
        Intent createHomeScreenIntent = HomeActivity.createHomeScreenIntent(context, allowTutorial, fromLink);
        createHomeScreenIntent.addFlags(335544320);
        context.startActivity(createHomeScreenIntent);
    }

    public static void goListenNow(Context context) {
        goListenNow(context, null, null, false, false);
    }

    public static void goListenNow(Context context, String metajamIdDestination, String playlistShareTokenDestination, boolean isRadioDestination, boolean autoPlay) {
        context.startActivity(getGoListenNowIntent(context, metajamIdDestination, playlistShareTokenDestination, isRadioDestination, autoPlay));
    }

    public static Intent getGoListenNowIntent(Context context, String metajamIdDestination, String playlistShareTokenDestination, boolean isRadioDestination, boolean autoPlay) {
        Intent createHomeScreenIntent = HomeActivity.createHomeScreenIntent(context, HomeActivity.Screen.getHomeScreen());
        createHomeScreenIntent.addFlags(335544320);
        createHomeScreenIntent.putExtra("metajamIdDestination", metajamIdDestination);
        createHomeScreenIntent.putExtra("playlistShareTokenDestination", playlistShareTokenDestination);
        createHomeScreenIntent.putExtra("isRadioDestination", isRadioDestination);
        createHomeScreenIntent.putExtra("autoPlay", autoPlay);
        return createHomeScreenIntent;
    }

    public static Intent getShowSonglistIntent(Context context, SongList songList) {
        return TrackContainerActivity.buildStartIntent(context, songList);
    }

    public static Intent getShowPodcastsScreenIntent(Context context) {
        return HomeActivity.createHomeScreenIntent(context, HomeActivity.Screen.PODCASTS);
    }

    public static Intent getShowTopChartsScreenIntent(Context context) {
        return HomeActivity.createHomeScreenIntent(context, HomeActivity.Screen.TOP_CHARTS);
    }

    public static Intent getShowNewReleasesScreenIntent(Context context) {
        return HomeActivity.createHomeScreenIntent(context, HomeActivity.Screen.NEW_RELEASES);
    }

    public static Intent getShowRecentsScreenIntent(Context context) {
        return HomeActivity.createHomeScreenIntent(context, HomeActivity.Screen.RECENTS);
    }

    public static Intent getShowLibraryScreenIntent(Context context) {
        return HomeActivity.createHomeScreenIntent(context, HomeActivity.Screen.MY_LIBRARY);
    }

    public static Intent getShowBrowseStationsScreenIntent(Context context) {
        return HomeActivity.createHomeScreenIntent(context, HomeActivity.Screen.BROWSE_STATIONS);
    }

    public static Intent getShowMyPodcastsScreenIntent(Context context) {
        Intent showPodcastsScreenIntent = getShowPodcastsScreenIntent(context);
        showPodcastsScreenIntent.putExtra("showMyPodcasts", true);
        return showPodcastsScreenIntent;
    }

    public static void openHelpLink(Context context, String url) {
        AppNavigationHelper.openHelpLink(context, url);
    }

    public static void openMetajamItem(BaseActivity activity, String metajamIdDestination, boolean isRadioDestination, boolean autoPlay) {
        OpenMetajamItemInfo openMetajamItemInfo = new OpenMetajamItemInfo();
        openMetajamItemInfo.setItemId(metajamIdDestination);
        openMetajamItemInfo.setAutoPlay(autoPlay);
        openMetajamItemInfo.setIsRadio(isRadioDestination);
        openMetajamItem(activity, openMetajamItemInfo, new NoOpOpenMetajamItemCallback());
    }

    public static void openMetajamItem(Activity activity, OpenMetajamItemInfo openMetajamItemInfo, OpenMetajamItemCallback openMetajamItemCallback) {
        new AppNavigationMetajamHelper(activity, PlaybackClient.getInstance(activity), UIStateManager.getInstance(activity).getPrefs()).openMetajamItem(openMetajamItemInfo, openMetajamItemCallback);
    }

    public static void openPlaylist(Activity activity, String playlistShareTokenDestination, boolean isRadioDestination, boolean autoPlay) {
        if (isRadioDestination) {
            RadioPageActivity.launchRadioPageActivityForPlaylist(activity, playlistShareTokenDestination, true, null, autoPlay);
            return;
        }
        Uri.Builder appendPath = Uri.parse("https://play.google.com/music/playlist/").buildUpon().appendPath(playlistShareTokenDestination);
        Intent intent = new Intent(activity, SharedSongsActivity.class);
        intent.setData(appendPath.build());
        activity.startActivity(intent);
    }

    private static void fetchAlbumArtistAndShareAsync(final Context context, final Document albumDoc) {
        ListeningExecutorService listeningDecorator = MoreExecutors.listeningDecorator(new HandlerExecutorService(AsyncWorkers.getUIBackgroundWorker()));
        final SongList songList = albumDoc.getSongList(context);
        Futures.addCallback(listeningDecorator.submit((Callable) new Callable<String>() { // from class: com.google.android.music.ui.navigation.AppNavigation.1
            @Override // java.util.concurrent.Callable
            public String call() throws Exception {
                SongList songList2 = SongList.this;
                if (songList2 instanceof NautilusAlbumSongList) {
                    return ((NautilusAlbumSongList) songList2).getAlbumArtist(context);
                }
                return null;
            }
        }), new FutureCallback<String>() { // from class: com.google.android.music.ui.navigation.AppNavigation.2
            @Override // com.google.common.util.concurrent.FutureCallback
            public void onSuccess(String result) {
                if (!TextUtils.isEmpty(result)) {
                    Document.this.setArtistName(result);
                }
                AppNavigation.shareAlbum(context, Document.this);
            }

            @Override // com.google.common.util.concurrent.FutureCallback
            public void onFailure(Throwable t) {
                Log.w("AppNavigation", "Problem fetching album artist", t);
                AppNavigation.shareAlbum(context, Document.this);
            }
        }, MoreExecutors.directExecutor());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void shareAlbum(Context context, Document albumDoc) {
        String string = context.getResources().getString(R.string.music_url_share_album_email_subject, albumDoc.getAlbumName(), albumDoc.getArtistName());
        Uri.Builder appendPath = Uri.parse("https://play.google.com/music/m/").buildUpon().appendPath(albumDoc.getAlbumMetajamId());
        MusicLinks.appendLinkText(albumDoc, appendPath);
        MusicUtils.shareWithExternalApps(context, string, appendPath.toString());
    }

    public static void shareMetajamItem(Context context, Document doc) {
        String string;
        Uri.Builder appendPath;
        String radioSeedId;
        if (doc.getType() == Document.Type.TRACK) {
            String trackMetajamId = doc.getTrackMetajamId();
            string = context.getResources().getString(R.string.music_url_share_track_email_subject, doc.getTitle(), doc.getArtistName());
            appendPath = Uri.parse("https://play.google.com/music/m/").buildUpon().appendPath(trackMetajamId);
        } else if (doc.getType() == Document.Type.ALBUM) {
            if (!doc.hasKnownArtistName()) {
                fetchAlbumArtistAndShareAsync(context, doc);
                return;
            } else {
                shareAlbum(context, doc);
                return;
            }
        } else if (doc.getType() == Document.Type.ARTIST) {
            String artistMetajamId = doc.getArtistMetajamId();
            string = context.getResources().getString(R.string.music_url_share_artist_email_subject, doc.getArtistName());
            appendPath = Uri.parse("https://play.google.com/music/m/").buildUpon().appendPath(artistMetajamId);
        } else if (doc.getType() == Document.Type.PODCAST_SERIES) {
            String podcastSeriesId = doc.getPodcastSeriesId();
            string = context.getResources().getString(R.string.music_url_share_series_email_subject, doc.getTitle());
            appendPath = Uri.parse("https://play.google.com/music/m/").buildUpon().appendPath(podcastSeriesId);
        } else if (doc.getType() == Document.Type.PODCAST_EPISODE) {
            String podcastEpisodeId = doc.getPodcastEpisodeId();
            string = context.getResources().getString(R.string.music_url_share_episode_email_subject, doc.getTitle(), doc.getPodcastSeriesTitle());
            appendPath = Uri.parse("https://play.google.com/music/m/").buildUpon().appendPath(podcastEpisodeId);
        } else if (doc.getType() == Document.Type.PODCAST_PODLIST) {
            String podcastPodlistId = doc.getPodcastPodlistId();
            string = context.getResources().getString(R.string.music_url_share_podlist_email_subject, doc.getTitle());
            appendPath = Uri.parse("https://play.google.com/music/m/").buildUpon().appendPath(podcastPodlistId);
        } else if (doc.getType() == Document.Type.RADIO) {
            int i = AnonymousClass3.$SwitchMap$com$google$android$music$mix$MixDescriptor$Type[MusicContent.RadioStations.getMixDescriptorSeedType(doc.getRadioSeedType()).ordinal()];
            if (i == 1 || i == 2 || i == 3 || i == 4) {
                appendPath = Uri.parse("https://play.google.com/music/r/m/").buildUpon();
            } else if (i == 5) {
                appendPath = Uri.parse("https://play.google.com/music/r/playlist/").buildUpon();
            } else {
                int radioSeedType = doc.getRadioSeedType();
                StringBuilder sb = new StringBuilder(38);
                sb.append("Bad seed type for sharing: ");
                sb.append(radioSeedType);
                throw new IllegalStateException(sb.toString());
            }
            if (doc.getRadioSeedType() == 1) {
                radioSeedId = doc.getRadioTrackSeedMetajamId();
                if (TextUtils.isEmpty(radioSeedId)) {
                    throw new IllegalStateException("Radio seed id missing");
                }
            } else {
                radioSeedId = doc.getRadioSeedId();
            }
            String string2 = context.getResources().getString(R.string.music_url_share_radio_station_email_subject, doc.getTitle());
            appendPath.appendPath(radioSeedId);
            string = string2;
        } else if (doc.getType() == Document.Type.SITUATION) {
            String situationId = doc.getSituationId();
            string = context.getResources().getString(R.string.music_url_share_situation_email_subject, doc.getTitle());
            appendPath = Uri.parse("https://play.google.com/music/m/").buildUpon().appendPath(situationId);
        } else {
            throw new IllegalArgumentException("Unexpected doc type");
        }
        MusicLinks.appendLinkText(doc, appendPath);
        MusicUtils.shareWithExternalApps(context, string, appendPath.toString());
    }

    /* renamed from: com.google.android.music.ui.navigation.AppNavigation$3  reason: invalid class name */
    /* loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass3 {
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
                $SwitchMap$com$google$android$music$mix$MixDescriptor$Type[MixDescriptor.Type.CURATED_SEED.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$android$music$mix$MixDescriptor$Type[MixDescriptor.Type.PLAYLIST_SEED.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
        }
    }

    public static void openMusicPreview(Context context, String metajamId) {
        context.startActivity(getOpenMusicPreviewIntent(metajamId));
    }

    public static Intent getOpenMusicPreviewIntent(String metajamId) {
        return new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/music/preview/").buildUpon().appendPath(metajamId).build());
    }

    public static void openRadioStationPreview(Context context, String seedId, int seedType, String linkText) {
        context.startActivity(newRadioStationPreviewIntent(seedId, seedType, linkText));
    }

    public static Intent newRadioStationPreviewIntent(String seedId, int seedType, String linkText) {
        Uri.Builder buildUpon;
        if (seedType == MixDescriptor.Type.PLAYLIST_SEED.ordinal()) {
            buildUpon = Uri.parse("https://play.google.com/music/preview/r/pl/").buildUpon();
        } else {
            buildUpon = Uri.parse("https://play.google.com/music/preview/r/").buildUpon();
        }
        buildUpon.appendPath(seedId);
        if (!TextUtils.isEmpty(linkText)) {
            buildUpon.appendQueryParameter("t", linkText);
        }
        return new Intent("android.intent.action.VIEW", buildUpon.build());
    }

    static Intent getGenreQuizIntent(Context context, Intent destinationIntent) {
        Intent intent = new Intent(context, GenreQuizActivity.class);
        intent.addFlags(335544320);
        if (destinationIntent != null) {
            QuizActivity.setDestinationIntent(intent, destinationIntent);
        }
        return intent;
    }

    public static Intent getNowPlayingLaunchDelegateIntent(Context context) {
        Class<? extends Activity> nowPlayingLaunchDelegateActivity = UiAppNavigationHelper.getNowPlayingLaunchDelegateActivity();
        if (nowPlayingLaunchDelegateActivity != null) {
            return new Intent(context, nowPlayingLaunchDelegateActivity).addFlags(1073741824).addFlags(536870912).addFlags(67108864).addFlags(268435456);
        }
        return UiAppNavigationHelper.getImplicitIntentForNotification();
    }
}
