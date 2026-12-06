package com.google.android.music.ui.mylibrary;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Toast;
import com.google.android.music.R;
import com.google.android.music.document.Document;
import com.google.android.music.log.Log;
import com.google.android.music.medialist.PodcastPodlistEpisodeList;
import com.google.android.music.medialist.PodcastSeriesEpisodeList;
import com.google.android.music.medialist.SongList;
import com.google.android.music.sync.google.gcm.IntentUtils;
import com.google.android.music.ui.BaseTrackListFragment;
import com.google.android.music.ui.PlayableObjectContainerActivity;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.PodcastUtils;
import com.google.android.music.utils.async.AsyncRunner;
import java.util.UUID;

/* loaded from: classes2.dex */
public class PodcastEpisodeContainerActivity extends PlayableObjectContainerActivity {
    @Override // com.google.android.music.ui.PlayableObjectContainerActivity
    protected BaseTrackListFragment makePlayableObjectContainerFragment(Intent intent) {
        SongList songList = (SongList) IntentUtils.getParcelable(intent, "medialist");
        boolean z = TextUtils.isEmpty(intent.getStringExtra("episodeId")) && intent.getBooleanExtra("autoplay", false);
        new Document();
        TextUtils.isEmpty(intent.getStringExtra("seriesId"));
        return TrackContainerFragment.newInstance(songList, null, -1L, null, z);
    }

    public static final void showSeries(Context context, String seriesId) {
        showSeries(context, seriesId, false);
    }

    public static final void showSeries(Context context, String seriesId, boolean autoPlaySeries) {
        showSeries(context, seriesId, autoPlaySeries, false);
    }

    public static final void showSeries(Context context, String seriesId, boolean autoPlaySeries, boolean newTask) {
        context.startActivity(getSeriesIntent(context, seriesId, null, autoPlaySeries, newTask));
    }

    public static final void showEpisode(Context context, String seriesId, String episodeId, boolean autoPlayEpisode) {
        Intent showEpisodeIntent = getShowEpisodeIntent(context, seriesId, episodeId, autoPlayEpisode);
        showEpisodeIntent.addFlags(268435456);
        context.startActivity(showEpisodeIntent);
    }

    public static final Intent getShowEpisodeIntent(Context context, String seriesId, String episodeId, boolean autoPlayEpisode) {
        return getSeriesIntent(context, seriesId, episodeId, autoPlayEpisode, false);
    }

    @Override // com.google.android.music.ui.BaseActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, androidx.activity.ComponentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onSaveInstanceState(Bundle savedInstanceState) {
        super.onSaveInstanceState(savedInstanceState);
        savedInstanceState.putBoolean("autoplay", false);
    }

    public static final Intent getSeriesIntent(Context context, String seriesId, String episodeId, boolean autoPlay, boolean newTask) {
        PodcastSeriesEpisodeList podcastSeriesEpisodeList = new PodcastSeriesEpisodeList(seriesId);
        Intent intent = new Intent(context, PodcastEpisodeContainerActivity.class);
        intent.setData(Uri.fromParts("data", UUID.randomUUID().toString(), null));
        IntentUtils.setParcelable(intent, "medialist", podcastSeriesEpisodeList);
        intent.putExtra("seriesId", seriesId);
        intent.putExtra("autoplay", autoPlay);
        intent.putExtra("episodeId", episodeId);
        if (newTask) {
            intent.addFlags(268435456);
        }
        return intent;
    }

    public static final void showEpisode(final Context context, final String episodeId, final boolean autoPlayEpisode) {
        MusicUtils.runAsyncWithCallback(new AsyncRunner() { // from class: com.google.android.music.ui.mylibrary.PodcastEpisodeContainerActivity.1
            String seriesId = null;

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void backgroundTask() {
                this.seriesId = PodcastUtils.getSeriesIdForEpisode(context, episodeId);
            }

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void taskCompleted() {
                String str;
                if (!MusicUtils.isContextValid(context) || (str = this.seriesId) == null) {
                    String valueOf = String.valueOf(episodeId);
                    Log.e("MusicEpisodeContainer", valueOf.length() != 0 ? "Failed to navigate to episode ".concat(valueOf) : new String("Failed to navigate to episode "));
                    return;
                }
                PodcastEpisodeContainerActivity.showEpisode(context, str, episodeId, autoPlayEpisode);
            }
        });
    }

    public static final void showPodlist(Context context, String podlistId) {
        showPodlist(context, podlistId, false, null, false);
    }

    public static final void showValidatedPodlist(Context context, PodcastPodlistEpisodeList podcastPodlistEpisodeList) {
        context.startActivity(getShowPodlistIntent(context, podcastPodlistEpisodeList, false, true));
    }

    private static final void showPodlist(final Context context, final String podlistId, final boolean autoPlayPodlist, final Activity activityToClose, final boolean newTask) {
        MusicUtils.runAsyncWithCallback(new AsyncRunner() { // from class: com.google.android.music.ui.mylibrary.PodcastEpisodeContainerActivity.2
            boolean isValidPodlist;
            PodcastPodlistEpisodeList podcastPodlistSongList;

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void backgroundTask() {
                PodcastPodlistEpisodeList podcastPodlistEpisodeList = new PodcastPodlistEpisodeList(podlistId);
                this.podcastPodlistSongList = podcastPodlistEpisodeList;
                this.isValidPodlist = podcastPodlistEpisodeList.hasValidMetadata(context);
            }

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void taskCompleted() {
                if (!MusicUtils.isContextValid(context)) {
                    String valueOf = String.valueOf(podlistId);
                    Log.e("MusicEpisodeContainer", valueOf.length() != 0 ? "Failed to navigate to podlist ".concat(valueOf) : new String("Failed to navigate to podlist "));
                } else if (!this.isValidPodlist) {
                    Log.w("MusicEpisodeContainer", "Podlist metadata couldn't be loaded - probably disconnected.");
                    Toast.makeText(context, R.string.content_not_available_offline, 1).show();
                    Activity activity = activityToClose;
                    if (activity != null) {
                        activity.finish();
                    }
                } else {
                    context.startActivity(PodcastEpisodeContainerActivity.getShowPodlistIntent(context, this.podcastPodlistSongList, autoPlayPodlist, newTask));
                    Activity activity2 = activityToClose;
                    if (activity2 != null) {
                        activity2.finish();
                    }
                }
            }
        });
    }

    public static Intent getShowPodlistIntent(Context context, PodcastPodlistEpisodeList podcastPodlistEpisodeList, boolean autoPlay, boolean newTask) {
        Intent intent = new Intent(context, PodcastEpisodeContainerActivity.class);
        IntentUtils.setParcelable(intent, "medialist", podcastPodlistEpisodeList);
        intent.putExtra("autoplay", autoPlay);
        if (newTask) {
            intent.addFlags(268435456);
        }
        return intent;
    }
}
