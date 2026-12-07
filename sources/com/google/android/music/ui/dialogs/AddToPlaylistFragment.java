package com.google.android.music.ui.dialogs;

import android.app.Dialog;
import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.LoaderManager;
import android.view.View;
import android.widget.AdapterView;
import com.google.android.music.R;
import com.google.android.music.log.Log;
import com.google.android.music.medialist.SongList;
import com.google.android.music.ui.ModifyPlaylistFragment;
import com.google.android.music.ui.UIStateManager;
import com.google.android.music.ui.dialogs.PlaylistDialogFragment;
import com.google.android.music.ui.utils.FragmentUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.async.AsyncRunner;
import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public class AddToPlaylistFragment extends PlaylistDialogFragment implements LoaderManager.LoaderCallbacks<Cursor> {
    final AdapterView.OnItemClickListener mItemClickListener;
    final PlaylistDialogFragment.NewPlaylistClickListener mNewPlaylistListener = new PlaylistDialogFragment.NewPlaylistClickListener() { // from class: com.google.android.music.ui.dialogs.AddToPlaylistFragment.1
        @Override // com.google.android.music.ui.dialogs.PlaylistDialogFragment.NewPlaylistClickListener
        public void onNewPlaylistClicked() {
            FragmentActivity activity = (FragmentActivity) AddToPlaylistFragment.this.getActivity();
            ModifyPlaylistFragment newPlaylistDialog = ModifyPlaylistFragment.newPlaylistDialog(AddToPlaylistFragment.this.mSongsToAdd, !UIStateManager.getInstance(activity).getPrefs().hasStreamingAccount());
            newPlaylistDialog.show(activity.getSupportFragmentManager(), "ModifyPlaylistFragment");
            FragmentUtils.copyTargetFragment(AddToPlaylistFragment.this, newPlaylistDialog);
        }
    };
    private SongList mSongsToAdd;

    public AddToPlaylistFragment() {
        AdapterView.OnItemClickListener onItemClickListener = new AdapterView.OnItemClickListener() { // from class: com.google.android.music.ui.dialogs.AddToPlaylistFragment.2
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> parent, View view, final int position, final long itemId) {
                AddToPlaylistFragment.this.mSongsToAdd.setDupeAction(0);
                AddToPlaylistFragment.this.appendToPlaylist(position);
            }
        };
        this.mItemClickListener = onItemClickListener;
        setOnItemClickListener(onItemClickListener);
        setNewPlaylistListener(this.mNewPlaylistListener);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.dialogs.PlaylistDialogFragment
    public void initFromArgs(Bundle args) {
        Preconditions.checkArgument(args.containsKey("songList"), "args must contain songs to add");
        this.mSongsToAdd = (SongList) args.getParcelable("songList");
        args.putInt("dialogTitle", R.string.add_to_playlist);
        args.putBoolean("excludeFollowed", true);
        super.initFromArgs(args);
    }

    public static AddToPlaylistFragment createInstance(SongList songList, long excludedPlaylistId) {
        AddToPlaylistFragment addToPlaylistFragment = new AddToPlaylistFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("songList", songList);
        bundle.putLong("excludePlaylist", excludedPlaylistId);
        addToPlaylistFragment.setArguments(bundle);
        return addToPlaylistFragment;
    }

    @Override // com.google.android.music.ui.dialogs.PlaylistDialogFragment, android.support.v4.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        if (this.mSongsToAdd == null) {
            Log.e("AddToPlaylistFragment", "mSongsToAdd must not be null", new Exception());
        }
        Preconditions.checkState(this.mSongsToAdd != null, "mSongsToAdd must be provided before we create the dialog");
        return super.onCreateDialog(savedInstanceState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void appendToPlaylist(final int position) {
        MusicUtils.runAsyncWithCallback(new AsyncRunner() { // from class: com.google.android.music.ui.dialogs.AddToPlaylistFragment.3
            final Context context;
            final PlaylistDialogFragment.PlayListInfo item;
            private int mSongsAddedCount = 0;

            {
                this.context = AddToPlaylistFragment.this.getContext();
                this.item = (PlaylistDialogFragment.PlayListInfo) AddToPlaylistFragment.this.getAdapterItem(position);
            }

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void backgroundTask() {
                this.mSongsAddedCount = AddToPlaylistFragment.this.mSongsToAdd.appendToPlaylist(this.context, this.item.id);
            }

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void taskCompleted() {
                if (MusicUtils.isContextValid(this.context) && AddToPlaylistFragment.this.isAdded()) {
                    int i = this.mSongsAddedCount;
                    if (i == Integer.MAX_VALUE) {
                        AddToPlaylistFragment.this.showDuplicateSongWarning(this.item);
                    } else {
                        MusicUtils.showSongsAddedToPlaylistToast(this.context, i, this.item.name);
                        FragmentUtils.sendResult(AddToPlaylistFragment.this, -1, null);
                    }
                    AddToPlaylistFragment.this.dismissAllowingStateLoss();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showDuplicateSongWarning(final PlaylistDialogFragment.PlayListInfo item) {
        int i = (!this.mSongsToAdd.hasMultipleEntries()) ? 1 : 0;
        AddDuplicateSongWarningFragment newInstance = AddDuplicateSongWarningFragment.newInstance(this.mSongsToAdd, getResources().getQuantityString(R.plurals.Nadding_dupe_song_to_playlist_dialog_title, i), getResources().getQuantityString(R.plurals.Nadding_dupe_song_to_playlist_dialog_message, i), item.id, item.name);
        FragmentUtils.copyTargetFragment(this, newInstance);
        FragmentUtils.addFragment(getActivity(), newInstance, null);
    }
}
