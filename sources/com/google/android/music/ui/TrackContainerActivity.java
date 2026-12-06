package com.google.android.music.ui;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import android.view.View;
import com.google.android.music.Factory;
import com.google.android.music.document.Document;
import com.google.android.music.medialist.AlbumSongList;
import com.google.android.music.medialist.AutoPlaylistSongList;
import com.google.android.music.medialist.NautilusAlbumSongList;
import com.google.android.music.medialist.PlaylistSongList;
import com.google.android.music.medialist.SongList;
import com.google.android.music.store.MusicContent;
import com.google.android.music.sync.google.gcm.IntentUtils;
import com.google.android.music.ui.mylibrary.TrackContainerFragment;
import com.google.android.music.ui.navigation.AppNavigation;
import com.google.android.music.utils.FeedbackBucketType;
import com.google.android.music.utils.SilentFeedbackType;
import com.google.common.base.Preconditions;
import java.util.UUID;

/* loaded from: classes2.dex */
public class TrackContainerActivity extends PlayableObjectContainerActivity {
    @Override // com.google.android.music.ui.PlayableObjectContainerActivity
    protected BaseTrackListFragment makePlayableObjectContainerFragment(Intent intent) {
        long longExtra;
        SongList playlistSongList;
        String action = intent.getAction();
        String type = intent.getType();
        long longExtra2 = intent.getLongExtra("highlightTrackSongId", -1L);
        String stringExtra = intent.getStringExtra("highlightTrackMetajamId");
        boolean booleanExtra = intent.getBooleanExtra("autoplay", false);
        Document document = (Document) IntentUtils.getParcelable(intent, "document");
        if ("android.intent.action.VIEW".equalsIgnoreCase(action)) {
            if ("vnd.android.cursor.dir/vnd.google.music.playlist".equals(type) || "vnd.android.cursor.dir/playlist".equals(type)) {
                String string = intent.getExtras().getString("playlist");
                if (string == null) {
                    longExtra = intent.getLongExtra("playlistId", -1L);
                } else {
                    longExtra = Long.parseLong(string);
                }
                if (MusicContent.AutoPlaylists.isAutoPlaylistId(longExtra)) {
                    playlistSongList = AutoPlaylistSongList.getAutoPlaylist(longExtra, true, getPreferences());
                } else {
                    playlistSongList = new PlaylistSongList(longExtra, null, 0, null, null, null, null, null, true);
                }
                TrackContainerFragment newInstance = TrackContainerFragment.newInstance(playlistSongList, document, longExtra2, stringExtra, booleanExtra);
                newInstance.getArguments().putBoolean("checkPlaylistId", true);
                return newInstance;
            }
            Log.wtf("TrackContainerActivity", "ACTION_VIEW with unregistered type requested. Finishing early.");
            return null;
        } else if (!"android.intent.action.MAIN".equalsIgnoreCase(action)) {
            SongList songList = (SongList) IntentUtils.getParcelable(intent, "medialist");
            if (songList == null) {
                String valueOf = String.valueOf(intent);
                String valueOf2 = String.valueOf(intent.getExtras());
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 53 + String.valueOf(valueOf2).length());
                sb.append("no songlist in intent = ");
                sb.append(valueOf);
                sb.append(", extras = ");
                sb.append(valueOf2);
                sb.append(". Finishing early.");
                Log.wtf("TrackContainerActivity", sb.toString());
                Factory.getSilentFeedbackHandler(getApplicationContext()).reportError(SilentFeedbackType.TRACK_CONTAINER_ACTIVITY_NULL_SONGLIST, FeedbackBucketType.OTHER_REPORT);
                return null;
            }
            return TrackContainerFragment.newInstance(songList, document, longExtra2, stringExtra, booleanExtra);
        } else {
            String valueOf3 = String.valueOf(intent);
            String valueOf4 = String.valueOf(intent.getExtras());
            StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf3).length() + 66 + String.valueOf(valueOf4).length());
            sb2.append("started with MAIN intent = ");
            sb2.append(valueOf3);
            sb2.append(", extras = ");
            sb2.append(valueOf4);
            sb2.append(". Returning to HomeActivity.");
            Log.wtf("TrackContainerActivity", sb2.toString());
            Factory.getSilentFeedbackHandler(getApplicationContext()).reportError(SilentFeedbackType.TRACK_CONTAINER_ACTIVITY_MAIN, FeedbackBucketType.OTHER_REPORT);
            AppNavigation.goHome(getApplicationContext());
            return null;
        }
    }

    @Override // com.google.android.music.ui.PlayableObjectContainerActivity, com.google.android.music.ui.TrackUsageActivity, com.google.android.music.ui.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        BaseTrackListFragment makePlayableObjectContainerFragment = makePlayableObjectContainerFragment(intent);
        if (makePlayableObjectContainerFragment != null) {
            replaceContent(makePlayableObjectContainerFragment, false);
        } else {
            finish();
        }
    }

    public static final void showAlbum(Context context, long albumId, Document albumDoc, boolean shouldFilter, View view) {
        SongList albumSongList;
        if (albumDoc != null) {
            albumSongList = albumDoc.getSongList(context, shouldFilter);
        } else {
            albumSongList = new AlbumSongList(albumId, shouldFilter);
        }
        SharedElementTransition.startActivity(context, buildStartIntent(context, albumSongList, albumDoc), view);
    }

    public static final void showAlbum(Context context, long albumId, Document albumDoc, boolean shouldFilter, long highlightTrackId, View view) {
        SharedElementTransition.startActivity(context, getShowAlbumIntent(context, albumId, albumDoc, shouldFilter, highlightTrackId), view);
    }

    public static final Intent getShowAlbumIntent(Context context, long albumId, Document albumDoc, boolean shouldFilter, long highlightTrackId) {
        SongList albumSongList;
        if (albumDoc != null) {
            albumSongList = albumDoc.getSongList(context, shouldFilter);
        } else {
            albumSongList = new AlbumSongList(albumId, shouldFilter);
        }
        Intent buildStartIntent = buildStartIntent(context, albumSongList, albumDoc);
        buildStartIntent.putExtra("highlightTrackSongId", highlightTrackId);
        buildStartIntent.addFlags(268435456);
        return buildStartIntent;
    }

    public static final void showAndPlayAlbum(Context context, final SongList songlist, long highlightTrackId) {
        SharedElementTransition.startActivity(context, getShowAndPlayAlbumIntent(context, songlist, highlightTrackId), null);
    }

    public static Intent getShowAndPlayAlbumIntent(Context context, SongList songlist, long highlightTrackId) {
        Intent buildStartIntent = buildStartIntent(context, songlist, null);
        buildStartIntent.putExtra("autoplay", true);
        if (highlightTrackId != -1) {
            buildStartIntent.putExtra("highlightTrackSongId", highlightTrackId);
        }
        buildStartIntent.addFlags(268435456);
        return buildStartIntent;
    }

    public static final void showNautilusAlbum(Context context, String albumNautilusId, Document albumDoc, View view) {
        showNautilusAlbum(context, albumNautilusId, albumDoc, view, false);
    }

    public static final void showNautilusAlbum(Context context, String albumNautilusId, Document albumDoc, View view, boolean newTask) {
        SharedElementTransition.startActivity(context, getShowNautilusAlbumIntent(context, albumNautilusId, albumDoc, null, newTask), view);
    }

    public static final void showNautilusAlbum(Context context, String albumNautilusId, Document albumDoc, String highlightTrackNautilusId, View view) {
        SharedElementTransition.startActivity(context, getShowNautilusAlbumIntent(context, albumNautilusId, albumDoc, highlightTrackNautilusId, true), view);
    }

    public static final Intent getShowNautilusAlbumIntent(Context context, String albumNautilusId, Document albumDoc, String highlightTrackNautilusId, boolean newTask) {
        SongList nautilusAlbumSongList;
        if (albumDoc != null) {
            nautilusAlbumSongList = albumDoc.getSongList(context);
        } else {
            nautilusAlbumSongList = new NautilusAlbumSongList(albumNautilusId);
        }
        Intent buildStartIntent = buildStartIntent(context, nautilusAlbumSongList, albumDoc);
        if (highlightTrackNautilusId != null) {
            buildStartIntent.putExtra("highlightTrackMetajamId", highlightTrackNautilusId);
        }
        if (newTask) {
            buildStartIntent.addFlags(268435456);
        }
        return buildStartIntent;
    }

    public static final void showPlaylist(Context context, SongList list) {
        if (list != null) {
            context.startActivity(buildStartIntent(context, list, null));
        }
    }

    public static final void showPlaylist(Context context, Document playlistDoc) {
        if (playlistDoc != null) {
            context.startActivity(buildStartIntent(context, playlistDoc.getSongList(context), playlistDoc));
        }
    }

    public static final void showAndPlayPlaylist(Context context, SongList list) {
        if (list != null) {
            Intent buildStartIntent = buildStartIntent(context, list, null);
            buildStartIntent.putExtra("autoplay", true);
            context.startActivity(buildStartIntent);
        }
    }

    public static Intent buildStartIntent(Context context, SongList songList) {
        return buildStartIntent(context, songList, null);
    }

    public static Intent buildStartIntentWithAutoPlay(Context context, SongList songList) {
        Intent buildStartIntent = buildStartIntent(context, songList, null);
        buildStartIntent.putExtra("autoplay", true);
        return buildStartIntent;
    }

    public static Intent buildStartIntent(Context context, SongList songList, Document doc) {
        Preconditions.checkNotNull(songList);
        Intent intent = new Intent(context, TrackContainerActivity.class);
        intent.setData(Uri.fromParts("data", UUID.randomUUID().toString(), null));
        IntentUtils.setParcelable(intent, "medialist", songList);
        if (doc != null) {
            IntentUtils.setParcelable(intent, "document", doc);
        }
        return intent;
    }
}
