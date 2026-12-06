package com.google.android.music.ui.dialogs;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.support.v4.app.DialogFragment;
import android.support.v7.app.AlertDialog;
import com.google.android.music.R;
import com.google.android.music.medialist.SongList;
import com.google.android.music.ui.utils.FragmentUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.async.AsyncRunner;
import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public class AddDuplicateSongWarningFragment extends DialogFragment {
    private String mMessage;
    private long mPlaylistId;
    private String mPlaylistName;
    private SongList mSongsToAdd;
    private String mTitle;

    public static AddDuplicateSongWarningFragment newInstance(SongList songlist, String title, final String message, long playlistId, String playlistName) {
        AddDuplicateSongWarningFragment addDuplicateSongWarningFragment = new AddDuplicateSongWarningFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("songsToAdd", songlist);
        bundle.putString("title", title);
        bundle.putString("message", message);
        bundle.putLong("playlistId", playlistId);
        bundle.putString("playlistName", playlistName);
        addDuplicateSongWarningFragment.setArguments(bundle);
        return addDuplicateSongWarningFragment;
    }

    protected void initFromArgs(Bundle args) {
        Preconditions.checkNotNull(args, "arguments must not be null");
        Preconditions.checkArgument(args.containsKey("songsToAdd"), "songlist argument missing");
        Preconditions.checkArgument(args.containsKey("title"), "title argument missing");
        Preconditions.checkArgument(args.containsKey("message"), "message argument missing");
        Preconditions.checkArgument(args.containsKey("playlistId"), "Playlist id argument missing");
        Preconditions.checkArgument(args.containsKey("playlistName"), "Playlist name missing");
        SongList songList = (SongList) args.getParcelable("songsToAdd");
        this.mSongsToAdd = songList;
        Preconditions.checkNotNull(songList, "mSongsToAdd cannot be null");
        this.mTitle = args.getString("title");
        this.mMessage = args.getString("message");
        this.mPlaylistId = args.getLong("playlistId");
        this.mPlaylistName = args.getString("playlistName");
    }

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initFromArgs(getArguments());
    }

    @Override // android.support.v4.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle(this.mTitle);
        builder.setMessage(this.mMessage);
        builder.setPositiveButton(R.string.add_duplicate_song_button, new DialogInterface.OnClickListener() { // from class: com.google.android.music.ui.dialogs.AddDuplicateSongWarningFragment.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                AddDuplicateSongWarningFragment.this.mSongsToAdd.setDupeAction(1);
                AddDuplicateSongWarningFragment.this.appendToPlaylist();
            }
        });
        builder.setNegativeButton(R.string.skip_duplicate_song_button, new DialogInterface.OnClickListener() { // from class: com.google.android.music.ui.dialogs.AddDuplicateSongWarningFragment.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                AddDuplicateSongWarningFragment.this.mSongsToAdd.setDupeAction(2);
                AddDuplicateSongWarningFragment.this.appendToPlaylist();
            }
        });
        return builder.create();
    }

    @Override // android.support.v4.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        super.onCancel(dialogInterface);
        FragmentUtils.sendResult(this, 0, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void appendToPlaylist() {
        MusicUtils.runAsyncWithCallback(new AsyncRunner() { // from class: com.google.android.music.ui.dialogs.AddDuplicateSongWarningFragment.3
            final Context context;
            private int mSongsAddedCount = 0;

            {
                this.context = AddDuplicateSongWarningFragment.this.getContext();
            }

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void backgroundTask() {
                this.mSongsAddedCount = AddDuplicateSongWarningFragment.this.mSongsToAdd.appendToPlaylist(this.context, AddDuplicateSongWarningFragment.this.mPlaylistId);
            }

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void taskCompleted() {
                int i;
                if (MusicUtils.isContextValid(this.context)) {
                    MusicUtils.showSongsAddedToPlaylistToast(this.context, this.mSongsAddedCount, AddDuplicateSongWarningFragment.this.mPlaylistName);
                    AddDuplicateSongWarningFragment addDuplicateSongWarningFragment = AddDuplicateSongWarningFragment.this;
                    if (addDuplicateSongWarningFragment.mSongsToAdd.getDupeAction() == 1) {
                        i = -1;
                    } else {
                        i = 0;
                    }
                    FragmentUtils.sendResult(addDuplicateSongWarningFragment, i, null);
                    AddDuplicateSongWarningFragment.this.dismiss();
                }
            }
        });
    }
}
