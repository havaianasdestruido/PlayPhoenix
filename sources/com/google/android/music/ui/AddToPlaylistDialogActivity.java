package com.google.android.music.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.FragmentManager;
import com.google.android.music.lifecycle.LifecycleLoggedFragmentActivity;
import com.google.android.music.log.Log;
import com.google.android.music.medialist.SongList;
import com.google.android.music.ui.dialogs.AddToPlaylistFragment;

/* loaded from: classes2.dex */
public class AddToPlaylistDialogActivity extends LifecycleLoggedFragmentActivity {
    public static Intent getAddToPlaylistIntent(Context context, SongList songlist) {
        Intent intent = new Intent(context, AddToPlaylistDialogActivity.class);
        intent.setAction("ACTION_ADD_TO_PLAYLIST");
        intent.putExtra("songList", songlist);
        return intent;
    }

    @Override // com.google.android.music.lifecycle.LifecycleLoggedFragmentActivity, android.support.v4.app.FragmentActivity, androidx.activity.ComponentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        String action = intent.getAction();
        if ("ACTION_ADD_TO_PLAYLIST".equals(action)) {
            SongList songList = (SongList) intent.getParcelableExtra("songList");
            if (songList != null) {
                showPlaylistSelector(songList);
                return;
            }
            Log.w("TransparentDialog", "no songlist specified.");
            finish();
            return;
        }
        String valueOf = String.valueOf(action);
        Log.w("TransparentDialog", valueOf.length() != 0 ? "unexpected action=".concat(valueOf) : new String("unexpected action="));
        finish();
    }

    private void showPlaylistSelector(SongList songList) {
        AddToPlaylistFragment createInstance = AddToPlaylistFragment.createInstance(songList, -1L);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        DialogResultHandlerFragment dialogResultHandlerFragment = (DialogResultHandlerFragment) supportFragmentManager.findFragmentByTag("HandlerFragment");
        if (dialogResultHandlerFragment == null) {
            dialogResultHandlerFragment = DialogResultHandlerFragment.create();
            supportFragmentManager.beginTransaction().add(dialogResultHandlerFragment, "HandlerFragment").commit();
        }
        createInstance.setTargetFragment(dialogResultHandlerFragment, 362541);
        createInstance.show(supportFragmentManager, "AddToPlaylistDialog");
    }

    /* loaded from: classes2.dex */
    public static class DialogResultHandlerFragment extends Fragment {
        static DialogResultHandlerFragment create() {
            return new DialogResultHandlerFragment();
        }

        @Override // android.support.v4.app.Fragment
        public void onActivityResult(int requestCode, int result, Intent intent) {
            super.onActivityResult(requestCode, result, intent);
            FragmentActivity activity = (FragmentActivity) getActivity();
            if (activity != null && requestCode == 362541) {
                activity.finish();
            }
        }
    }
}
