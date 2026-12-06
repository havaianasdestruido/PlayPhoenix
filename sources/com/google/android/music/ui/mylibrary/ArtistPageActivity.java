package com.google.android.music.ui.mylibrary;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.appdatasearch.DocumentId;
import com.google.android.music.medialist.AlbumList;
import com.google.android.music.medialist.ArtistAlbumList;
import com.google.android.music.medialist.NautilusArtistAlbumList;
import com.google.android.music.sync.google.gcm.IntentUtils;
import com.google.android.music.ui.TrackUsageActivity;

/* loaded from: classes2.dex */
public class ArtistPageActivity extends TrackUsageActivity {
    @Override // com.google.android.music.ui.TrackUsageActivity, com.google.android.music.ui.BaseActivity, com.google.android.music.lifecycle.LifecycleLoggedAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, androidx.activity.ComponentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        ArtistContainerFragment newInstance;
        super.onCreate(savedInstanceState);
        if (getContent() == null) {
            if (getIntent().hasExtra("albumMetajamId")) {
                newInstance = ArtistContainerFragment.newInstance(getIntent().getStringExtra("albumMetajamId"));
            } else {
                newInstance = ArtistContainerFragment.newInstance((AlbumList) IntentUtils.getParcelable(getIntent(), "albumlist"), getIntent().getBooleanExtra("autoplay", false));
            }
            replaceContent(newInstance, false);
        }
    }

    @Override // com.google.android.music.ui.TrackUsageActivity
    protected DocumentId getDocumentId() {
        AlbumList albumList = (AlbumList) IntentUtils.getParcelable(getIntent(), "albumlist");
        if (albumList == null) {
            return null;
        }
        return albumList.getSearchDocumentId(this);
    }

    public static final void showArtist(Context context, long artistId) {
        showArtist(context, artistId, false);
    }

    public static final void showArtist(Context context, long artistId, boolean newTask) {
        context.startActivity(buildStartIntent(context, new ArtistAlbumList(artistId, true), newTask, false));
    }

    public static final void showNautilusArtist(Context context, String nautilusId) {
        showNautilusArtist(context, nautilusId, false);
    }

    public static final void showNautilusArtist(Context context, String nautilusId, boolean newTask) {
        if (TextUtils.isEmpty(nautilusId)) {
            return;
        }
        context.startActivity(buildStartIntent(context, new NautilusArtistAlbumList(nautilusId), newTask, false));
    }

    public static final void showArtistForAlbum(Context context, String albumMetajamId) {
        Intent intent = new Intent(context, ArtistPageActivity.class);
        intent.putExtra("albumMetajamId", albumMetajamId);
        context.startActivity(intent);
    }

    public static final void showAndPlayArtist(Context context, final AlbumList albumList) {
        context.startActivity(buildStartIntent(context, albumList, true, true));
    }

    public static final Intent buildStartIntent(Context context, AlbumList songList, boolean newTask, boolean autoPlay) {
        Intent intent = new Intent(context, ArtistPageActivity.class);
        IntentUtils.setParcelable(intent, "albumlist", songList);
        if (newTask) {
            intent.addFlags(268435456);
        }
        if (autoPlay) {
            intent.putExtra("autoplay", true);
        }
        return intent;
    }
}
