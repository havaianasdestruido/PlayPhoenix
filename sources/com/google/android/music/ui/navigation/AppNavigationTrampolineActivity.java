package com.google.android.music.ui.navigation;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.app.TaskStackBuilder;
import com.google.android.music.Factory;
import com.google.android.music.log.Log;
import com.google.android.music.medialist.ArtistAlbumList;
import com.google.android.music.medialist.ArtistSongList;
import com.google.android.music.medialist.NautilusAlbumSongList;
import com.google.android.music.medialist.NautilusArtistAlbumList;
import com.google.android.music.medialist.NautilusArtistSongList;
import com.google.android.music.medialist.SongList;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.store.TagNormalizer;
import com.google.android.music.store.ids.CanonicalIdConverter;
import com.google.android.music.ui.HomeActivity;
import com.google.android.music.ui.MusicUrlHandlerActivity;
import com.google.android.music.ui.TrackContainerActivity;
import com.google.android.music.ui.mylibrary.ArtistPageActivity;
import com.google.android.music.ui.mylibrary.RadioPageActivity;
import com.google.android.music.ui.settings.DownloadContainerActivity;
import com.google.android.music.ui.settings.ManageDevicesActivity;
import com.google.android.music.ui.settings.MusicSettingsActivity;
import com.google.android.music.ui.youtube.VideoPlayerActivity;
import com.google.android.music.ui.youtube.VideoSearchActivity;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.async.ContextAwareRunnable;

/* loaded from: classes2.dex */
public class AppNavigationTrampolineActivity extends Activity {
    MusicPreferences mMusicPreferences;

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        injectDependencies();
        final Uri data = getIntent().getData();
        if (data == null) {
            Log.e("AppNavActivity", "AppNavigationTrampolineActivity needs a uri to launch.");
            finish();
            return;
        }
        MusicUtils.runAsync(new ContextAwareRunnable<TaskStackBuilder>(this) { // from class: com.google.android.music.ui.navigation.AppNavigationTrampolineActivity.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.android.music.utils.async.ContextAwareRunnable
            public TaskStackBuilder runInBackground(Context context) {
                AppNavigationTrampolineActivity appNavigationTrampolineActivity = AppNavigationTrampolineActivity.this;
                return AppNavigationTrampolineActivity.getOutgoingIntents(appNavigationTrampolineActivity, appNavigationTrampolineActivity.mMusicPreferences, data);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.music.utils.async.ContextAwareRunnable
            public void runInForeground(Context context, TaskStackBuilder result) {
                if (result == null || result.getIntentCount() == 0) {
                    Log.d("AppNavActivity", "TaskStackBuilder was null or empty");
                    AppNavigationTrampolineActivity.this.finish();
                    return;
                }
                result.startActivities();
                AppNavigationTrampolineActivity.this.finish();
            }
        });
    }

    private void injectDependencies() {
        if (this.mMusicPreferences == null) {
            this.mMusicPreferences = Factory.getMusicPreferences(this);
        }
    }

    static TaskStackBuilder getOutgoingIntents(Context context, MusicPreferences musicPreferences, Uri data) {
        TaskStackBuilder create = TaskStackBuilder.create(context);
        String packageName = context.getPackageName();
        CanonicalIdConverter canonicalIdConverter = new CanonicalIdConverter(context, TagNormalizer.getDefaultInstance());
        for (String str : data.getPathSegments()) {
            char c = 65535;
            switch (str.hashCode()) {
                case -1980522643:
                    if (str.equals("deep_link")) {
                        c = 16;
                        break;
                    }
                    break;
                case -1409097913:
                    if (str.equals("artist")) {
                        c = '\b';
                        break;
                    }
                    break;
                case -1336732930:
                    if (str.equals("metajamAlbum")) {
                        c = 11;
                        break;
                    }
                    break;
                case -222417027:
                    if (str.equals("youtube_player")) {
                        c = 6;
                        break;
                    }
                    break;
                case -165299197:
                    if (str.equals("manage_devices")) {
                        c = 4;
                        break;
                    }
                    break;
                case -143001020:
                    if (str.equals("youtube_search")) {
                        c = 7;
                        break;
                    }
                    break;
                case 3208415:
                    if (str.equals("home")) {
                        c = 2;
                        break;
                    }
                    break;
                case 92896879:
                    if (str.equals("album")) {
                        c = '\n';
                        break;
                    }
                    break;
                case 108270587:
                    if (str.equals("radio")) {
                        c = 15;
                        break;
                    }
                    break;
                case 546749333:
                    if (str.equals("launch_app")) {
                        c = 0;
                        break;
                    }
                    break;
                case 1091627973:
                    if (str.equals("now_playing")) {
                        c = 1;
                        break;
                    }
                    break;
                case 1348740753:
                    if (str.equals("manage_downloads")) {
                        c = 5;
                        break;
                    }
                    break;
                case 1402559831:
                    if (str.equals("sharedPlaylist")) {
                        c = 14;
                        break;
                    }
                    break;
                case 1434631203:
                    if (str.equals("settings")) {
                        c = 3;
                        break;
                    }
                    break;
                case 1517018264:
                    if (str.equals("metajamArtist")) {
                        c = '\t';
                        break;
                    }
                    break;
                case 1640972417:
                    if (str.equals("autoplaylist")) {
                        c = '\r';
                        break;
                    }
                    break;
                case 1879474642:
                    if (str.equals("playlist")) {
                        c = '\f';
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    Intent makeMainActivity = Intent.makeMainActivity(new ComponentName(context, HomeActivity.class));
                    makeMainActivity.setFlags(268435456);
                    create.addNextIntent(makeMainActivity);
                    break;
                case 1:
                    create.addNextIntent(AppNavigation.getNowPlayingLaunchDelegateIntent(context));
                    break;
                case 2:
                    Intent createHomeScreenIntent = HomeActivity.createHomeScreenIntent(context);
                    createHomeScreenIntent.addFlags(335544320);
                    create.addNextIntent(createHomeScreenIntent);
                    break;
                case 3:
                    Intent createHomeScreenIntent2 = HomeActivity.createHomeScreenIntent(context, HomeActivity.Screen.MY_LIBRARY);
                    createHomeScreenIntent2.setPackage(packageName);
                    create.addNextIntent(createHomeScreenIntent2);
                    Intent intent = new Intent(context, MusicSettingsActivity.class);
                    intent.setPackage(packageName);
                    intent.putExtra("show_manage_fop_dialog", data.getBooleanQueryParameter("show_manage_fop_dialog", false));
                    create.addNextIntent(intent);
                    break;
                case 4:
                    Intent intent2 = new Intent(context, ManageDevicesActivity.class);
                    intent2.putExtra("showReturnDialogOnDeauth", data.getBooleanQueryParameter("showReturnDialogOnDeauth", false));
                    intent2.setPackage(packageName);
                    create.addNextIntent(intent2);
                    break;
                case 5:
                    Intent intent3 = new Intent(context, DownloadContainerActivity.class);
                    intent3.setFlags(67108864);
                    create.addNextIntent(intent3);
                    break;
                case 6:
                    Intent intent4 = new Intent(context, VideoPlayerActivity.class);
                    intent4.putExtra("videoId", data.getQueryParameter("videoId"));
                    create.addNextIntent(intent4);
                    break;
                case 7:
                    Intent intent5 = new Intent(context, VideoSearchActivity.class);
                    intent5.putExtra("trackName", data.getQueryParameter("trackName"));
                    intent5.putExtra("artistName", data.getQueryParameter("artistName"));
                    create.addNextIntent(intent5);
                    break;
                case '\b':
                    SongList songListFromCanonicalId = canonicalIdConverter.getSongListFromCanonicalId(data.toString(), musicPreferences, true);
                    create.addNextIntent(ArtistPageActivity.buildStartIntent(context, new ArtistAlbumList(songListFromCanonicalId.getArtistId(context), songListFromCanonicalId.getName(context), true), true, data.getBooleanQueryParameter("shouldPlay", false)));
                    break;
                case '\t':
                    SongList songListFromCanonicalId2 = canonicalIdConverter.getSongListFromCanonicalId(data.toString(), musicPreferences, true);
                    if (songListFromCanonicalId2 instanceof ArtistSongList) {
                        create.addNextIntent(ArtistPageActivity.buildStartIntent(context, new ArtistAlbumList(songListFromCanonicalId2.getArtistId(context), songListFromCanonicalId2.getName(context), false), true, data.getBooleanQueryParameter("shouldPlay", false)));
                        break;
                    } else if (songListFromCanonicalId2 instanceof NautilusArtistSongList) {
                        create.addNextIntent(ArtistPageActivity.buildStartIntent(context, new NautilusArtistAlbumList(((NautilusArtistSongList) songListFromCanonicalId2).getNautilusId(), songListFromCanonicalId2.getName(context)), true, data.getBooleanQueryParameter("shouldPlay", false)));
                        break;
                    } else {
                        String valueOf = String.valueOf(songListFromCanonicalId2);
                        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 21);
                        sb.append("Unsupported SongList ");
                        sb.append(valueOf);
                        Log.wtf("AppNavActivity", sb.toString(), new Throwable());
                        break;
                    }
                case '\n':
                    SongList songListFromCanonicalId3 = canonicalIdConverter.getSongListFromCanonicalId(data.toString(), musicPreferences, true);
                    if (songListFromCanonicalId3 == null) {
                        String valueOf2 = String.valueOf(data.toString());
                        Log.wtf("AppNavActivity", valueOf2.length() != 0 ? "No SongList for canonical ID ".concat(valueOf2) : new String("No SongList for canonical ID "));
                        break;
                    } else if (!data.getBooleanQueryParameter("shouldPlay", false)) {
                        create.addNextIntent(TrackContainerActivity.buildStartIntent(context, songListFromCanonicalId3, null));
                        break;
                    } else {
                        create.addNextIntent(TrackContainerActivity.getShowAndPlayAlbumIntent(context, songListFromCanonicalId3, -1L));
                        break;
                    }
                case 11:
                    SongList songListFromCanonicalId4 = canonicalIdConverter.getSongListFromCanonicalId(data.toString(), musicPreferences, true);
                    if (!(songListFromCanonicalId4 instanceof NautilusAlbumSongList)) {
                        String valueOf3 = String.valueOf(songListFromCanonicalId4);
                        StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf3).length() + 21);
                        sb2.append("Unsupported SongList ");
                        sb2.append(valueOf3);
                        Log.wtf("AppNavActivity", sb2.toString());
                        break;
                    } else if (data.getBooleanQueryParameter("shouldPlay", false)) {
                        create.addNextIntent(TrackContainerActivity.getShowAndPlayAlbumIntent(context, songListFromCanonicalId4, -1L));
                        break;
                    } else {
                        create.addNextIntent(TrackContainerActivity.getShowNautilusAlbumIntent(context, ((NautilusAlbumSongList) songListFromCanonicalId4).getNautilusId(), null, null, true));
                        break;
                    }
                case '\f':
                case '\r':
                case 14:
                    create.addNextIntent(getIntentForPlaylistPath(context, musicPreferences, data));
                    break;
                case 15:
                    Intent intentForRadioPath = getIntentForRadioPath(context, musicPreferences, data);
                    if (intentForRadioPath != null) {
                        create.addNextIntent(intentForRadioPath);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    create.addNextIntent(getDeepLinkIntent(context, data));
                    break;
                default:
                    String valueOf4 = String.valueOf(str);
                    throw new IllegalArgumentException(valueOf4.length() != 0 ? "Unsupported path segment ".concat(valueOf4) : new String("Unsupported path segment "));
            }
        }
        return create;
    }

    private static Intent getIntentForPlaylistPath(Context context, MusicPreferences musicPreferences, Uri data) {
        SongList songListFromCanonicalId = new CanonicalIdConverter(context, TagNormalizer.getDefaultInstance()).getSongListFromCanonicalId(data.toString(), musicPreferences, true);
        if (data.getBooleanQueryParameter("shouldPlay", false)) {
            return TrackContainerActivity.buildStartIntentWithAutoPlay(context, songListFromCanonicalId);
        }
        return TrackContainerActivity.buildStartIntent(context, songListFromCanonicalId);
    }

    private static Intent getDeepLinkIntent(Context context, Uri data) {
        return MusicUrlHandlerActivity.newLinkIntent(context, Uri.parse(data.getQueryParameter("deepLinkUrl")));
    }

    private static Intent getIntentForRadioPath(Context context, MusicPreferences musicPreferences, Uri data) {
        SongList songListFromCanonicalId = new CanonicalIdConverter(context, TagNormalizer.getDefaultInstance()).getSongListFromCanonicalId(data.toString(), musicPreferences, true);
        if (songListFromCanonicalId.isRadioStation()) {
            MixDescriptor mixDescriptor = songListFromCanonicalId.getMixDescriptor(context);
            return RadioPageActivity.getLaunchRadioPageActivityForSeedIntent(context, mixDescriptor.getType(), mixDescriptor.getRemoteSeedId(), true, mixDescriptor.getName(), data.getBooleanQueryParameter("shouldPlay", false), false);
        }
        Log.wtf("AppNavActivity", "Radio path didn't return a RadioStationSongList or NautilusRadioStationSongList");
        return null;
    }
}
