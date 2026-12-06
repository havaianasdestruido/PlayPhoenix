package com.google.android.music.ui;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.app.DialogFragment;
import android.support.v7.app.AlertDialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.music.Factory;
import com.google.android.music.R;
import com.google.android.music.medialist.PlaylistSongList;
import com.google.android.music.medialist.SongList;
import com.google.android.music.net.NetworkConnectivityMonitor;
import com.google.android.music.provider.contracts.PlaylistShareStateContract;
import com.google.android.music.store.MusicContent;
import com.google.android.music.ui.utils.FragmentUtils;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.StringUtils;
import com.google.android.music.utils.async.AsyncRunner;
import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public class ModifyPlaylistFragment extends DialogFragment {
    private View childView;
    private boolean mDisablePositiveButton;
    private boolean mIsCreate;
    private boolean mIsDismissed;
    private boolean mIsSideloaded;
    private boolean mNetworkConnected;
    private NetworkConnectivityMonitor mNetworkConnectivityMonitor;
    private EditText mPlaylistDescriptionEditor;
    private EditText mPlaylistNameEditor;
    private PlaylistSongList mPlaylistSongList;
    final DialogInterface.OnClickListener mPositiveListener = new DialogInterface.OnClickListener() { // from class: com.google.android.music.ui.ModifyPlaylistFragment.3
        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            if (ModifyPlaylistFragment.this.mIsCreate) {
                if (!ModifyPlaylistFragment.this.handleCreate()) {
                    ModifyPlaylistFragment.this.getDialog().cancel();
                    return;
                } else {
                    ModifyPlaylistFragment.this.dismiss();
                    return;
                }
            }
            ModifyPlaylistFragment.this.handleEdit();
            ModifyPlaylistFragment.this.dismiss();
        }
    };
    private ProgressBar mShareSpinner;
    private int mShareState;
    private CompoundButton mShareSwitch;
    private SongList mSongsToAdd;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public enum ShareSwitchState {
        ENABLED,
        DISABLED,
        HIDDEN
    }

    public static ModifyPlaylistFragment newPlaylistDialog(SongList songlist, boolean isSideloaded) {
        Bundle bundle = new Bundle();
        if (songlist != null) {
            bundle.putParcelable("addSongList", songlist);
        }
        bundle.putBoolean("isCreate", true);
        bundle.putBoolean("isSideloaded", isSideloaded);
        ModifyPlaylistFragment modifyPlaylistFragment = new ModifyPlaylistFragment();
        modifyPlaylistFragment.setArguments(bundle);
        return modifyPlaylistFragment;
    }

    public static ModifyPlaylistFragment editPlaylistDialog(PlaylistSongList songlist, boolean isSideloaded) {
        Preconditions.checkNotNull(songlist, "PlaylistSongList must be provided when editing a playlist");
        Bundle bundle = new Bundle();
        bundle.putParcelable("editSongList", songlist);
        bundle.putBoolean("isCreate", false);
        bundle.putBoolean("isSideloaded", isSideloaded);
        ModifyPlaylistFragment modifyPlaylistFragment = new ModifyPlaylistFragment();
        modifyPlaylistFragment.setArguments(bundle);
        return modifyPlaylistFragment;
    }

    @Override // android.support.v4.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        super.onDismiss(dialog);
        this.mIsDismissed = true;
    }

    @Override // android.support.v4.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        super.onCancel(dialogInterface);
        this.mIsDismissed = true;
        FragmentUtils.sendResult(this, 0, null);
    }

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        injectDependencies();
        initFromArgs(getArguments());
    }

    @Override // android.support.v4.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        initializeViews();
        initializeShareState();
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        Resources resources = getResources();
        int i = this.mIsCreate ? R.string.new_playlist_title : R.string.edit_playlist_title;
        int i2 = this.mIsCreate ? R.string.create_playlist : R.string.save_playlist;
        builder.setTitle(resources.getText(i));
        builder.setPositiveButton(resources.getText(i2), this.mPositiveListener);
        builder.setNegativeButton(resources.getText(17039360), ModifyPlaylistFragment$$Lambda$0.$instance);
        builder.setView(this.childView);
        if (!this.mIsCreate && savedInstanceState == null) {
            launchSetPlaylistNameTask();
        }
        AlertDialog create = builder.create();
        create.getWindow().setSoftInputMode(4);
        return create;
    }

    private void initializeShareState() {
        ShareSwitchState shareSwitchState = getShareSwitchState();
        final Context applicationContext = getActivity().getApplicationContext();
        int i = AnonymousClass6.$SwitchMap$com$google$android$music$ui$ModifyPlaylistFragment$ShareSwitchState[shareSwitchState.ordinal()];
        if (i == 1) {
            this.mShareSpinner.setVisibility(8);
            this.mShareSwitch.setVisibility(8);
        } else if (i == 2) {
            this.mShareSpinner.setVisibility(8);
            this.mShareSwitch.setEnabled(false);
        } else if (i == 3) {
            if (this.mIsCreate) {
                this.mShareSpinner.setVisibility(8);
                this.mShareSwitch.setChecked(false);
                return;
            }
            this.mShareSwitch.setVisibility(8);
            this.mDisablePositiveButton = true;
            MusicUtils.runAsyncWithCallback(new AsyncRunner() { // from class: com.google.android.music.ui.ModifyPlaylistFragment.1
                private volatile int mState;

                @Override // com.google.android.music.utils.async.AsyncRunner
                public void backgroundTask() {
                    this.mState = PlaylistShareStateContract.getPlaylistShareState(applicationContext, ModifyPlaylistFragment.this.mPlaylistSongList.getId());
                }

                @Override // com.google.android.music.utils.async.AsyncRunner
                public void taskCompleted() {
                    AlertDialog alertDialog;
                    if (ModifyPlaylistFragment.this.getActivity() != null && (alertDialog = (AlertDialog) ModifyPlaylistFragment.this.getDialog()) != null) {
                        ModifyPlaylistFragment.this.mDisablePositiveButton = false;
                        ModifyPlaylistFragment.this.mShareSpinner.setVisibility(8);
                        alertDialog.getButton(-1).setEnabled(true);
                        ModifyPlaylistFragment.this.mShareState = this.mState;
                        int i2 = ModifyPlaylistFragment.this.mShareState;
                        if (i2 != 1) {
                            if (i2 == 2) {
                                ModifyPlaylistFragment.this.mShareSwitch.setVisibility(0);
                                ModifyPlaylistFragment.this.mShareSwitch.setChecked(true);
                            } else if (i2 == 3) {
                                ModifyPlaylistFragment.this.mShareSwitch.setVisibility(0);
                                ModifyPlaylistFragment.this.mShareSwitch.setChecked(false);
                            } else {
                                int i3 = ModifyPlaylistFragment.this.mShareState;
                                StringBuilder sb = new StringBuilder(43);
                                sb.append("Unhandled playlist share state: ");
                                sb.append(i3);
                                throw new IllegalArgumentException(sb.toString());
                            }
                        }
                    }
                }
            });
        } else {
            String valueOf = String.valueOf(shareSwitchState);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 30);
            sb.append("Unhandled share switch state: ");
            sb.append(valueOf);
            throw new IllegalStateException(sb.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.ui.ModifyPlaylistFragment$6  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass6 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$ui$ModifyPlaylistFragment$ShareSwitchState;

        static {
            int[] iArr = new int[ShareSwitchState.values().length];
            $SwitchMap$com$google$android$music$ui$ModifyPlaylistFragment$ShareSwitchState = iArr;
            try {
                iArr[ShareSwitchState.HIDDEN.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$ui$ModifyPlaylistFragment$ShareSwitchState[ShareSwitchState.DISABLED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$ui$ModifyPlaylistFragment$ShareSwitchState[ShareSwitchState.ENABLED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
        }
    }

    private void initFromArgs(Bundle args) {
        Preconditions.checkNotNull(args, "arguments must not be null");
        Preconditions.checkArgument(args.containsKey("isCreate"), "isCreate argument missing");
        this.mIsCreate = args.getBoolean("isCreate");
        Preconditions.checkArgument(args.containsKey("isSideloaded"), "isSideloaded argument missing");
        this.mIsSideloaded = args.getBoolean("isSideloaded");
        if (args.containsKey("addSongList")) {
            Preconditions.checkNotNull(args.getParcelable("addSongList"), "add songlist mode key present, but songlist is null");
            this.mSongsToAdd = (SongList) args.getParcelable("addSongList");
        }
        if (args.containsKey("editSongList")) {
            Preconditions.checkNotNull(args.getParcelable("editSongList"), "edit playlist mode key present, but playlist is null");
            this.mPlaylistSongList = (PlaylistSongList) args.getParcelable("editSongList");
        }
    }

    private void injectDependencies() {
        if (this.mNetworkConnectivityMonitor == null) {
            this.mNetworkConnectivityMonitor = Factory.getNetworkConnectivityMonitor(getContext());
        }
    }

    private void initializeViews() {
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.create_playlist_panel, (ViewGroup) null);
        this.childView = inflate;
        this.mPlaylistNameEditor = (EditText) inflate.findViewById(R.id.playlist_name);
        this.mPlaylistDescriptionEditor = (EditText) this.childView.findViewById(R.id.playlist_description);
        this.mNetworkConnected = this.mNetworkConnectivityMonitor.isConnected();
        this.mShareSpinner = (ProgressBar) this.childView.findViewById(R.id.spinner);
        this.mShareSwitch = (CompoundButton) this.childView.findViewById(R.id.switch_button);
        if (this.mIsSideloaded || !ConfigUtils.isPlaylistSharingEnabled()) {
            this.childView.findViewById(R.id.public_playlist_section).setVisibility(8);
        } else if (!this.mNetworkConnected) {
            TextView textView = (TextView) this.childView.findViewById(R.id.text_view_public_description);
            if (this.mIsCreate) {
                textView.setText(R.string.public_description_create_offline);
            } else {
                textView.setText(R.string.public_description_edit_offline);
            }
        }
    }

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onStart() {
        super.onStart();
        AlertDialog alertDialog = (AlertDialog) getDialog();
        if (this.mDisablePositiveButton && alertDialog != null) {
            alertDialog.getButton(-1).setEnabled(false);
        }
    }

    private ShareSwitchState getShareSwitchState() {
        if (this.mIsSideloaded) {
            return ShareSwitchState.HIDDEN;
        }
        if (!this.mNetworkConnected) {
            if (this.mIsCreate) {
                return ShareSwitchState.DISABLED;
            }
            return ShareSwitchState.HIDDEN;
        }
        return ShareSwitchState.ENABLED;
    }

    private void launchSetPlaylistNameTask() {
        final Context applicationContext = getActivity().getApplicationContext();
        MusicUtils.runAsyncWithCallback(new AsyncRunner() { // from class: com.google.android.music.ui.ModifyPlaylistFragment.2
            private volatile String mDescription;
            private volatile String mName;

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void backgroundTask() {
                ModifyPlaylistFragment.this.mPlaylistSongList.refreshMetaData(applicationContext);
                this.mName = ModifyPlaylistFragment.this.mPlaylistSongList.getName(applicationContext);
                this.mDescription = ModifyPlaylistFragment.this.mPlaylistSongList.getDescription(applicationContext);
            }

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void taskCompleted() {
                if (ModifyPlaylistFragment.this.mIsDismissed) {
                    return;
                }
                if (this.mName != null) {
                    ModifyPlaylistFragment.this.mPlaylistNameEditor.setText(this.mName);
                    ModifyPlaylistFragment.this.mPlaylistNameEditor.setSelection(this.mName.length());
                }
                if (this.mDescription != null) {
                    ModifyPlaylistFragment.this.mPlaylistDescriptionEditor.setText(this.mDescription);
                    ModifyPlaylistFragment.this.mPlaylistDescriptionEditor.setSelection(this.mDescription.length());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int idForplaylist(Context context, String name) {
        int i;
        ColumnIndexableCursor columnIndexableCursor = null;
        try {
            columnIndexableCursor = MusicUtils.query(context, MusicContent.Playlists.getPlaylistUri(name), new String[]{"_id"}, null, null, null);
            if (columnIndexableCursor != null && columnIndexableCursor.moveToFirst()) {
                i = columnIndexableCursor.getInt(0);
            } else {
                i = -1;
            }
            return i;
        } finally {
            IOUtils.safeClose(columnIndexableCursor);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean handleCreate() {
        final int i;
        final String obj = this.mPlaylistNameEditor.getText().toString();
        final String obj2 = this.mPlaylistDescriptionEditor.getText().toString();
        final Context applicationContext = getActivity().getApplicationContext();
        if (getShareSwitchState() != ShareSwitchState.ENABLED) {
            i = 1;
        } else {
            i = this.mShareSwitch.isChecked() ? 2 : 3;
        }
        if (!StringUtils.isBlank(obj)) {
            MusicUtils.runAsyncWithCallback(new AsyncRunner() { // from class: com.google.android.music.ui.ModifyPlaylistFragment.4
                private volatile int mSongsAddedCount = 0;
                private volatile long mPlaylistId = -1;

                @Override // com.google.android.music.utils.async.AsyncRunner
                public void backgroundTask() {
                    this.mPlaylistId = ModifyPlaylistFragment.this.idForplaylist(applicationContext, obj);
                    if (this.mPlaylistId >= 0) {
                        this.mPlaylistId = -1L;
                    } else {
                        Uri createPlaylist = MusicContent.Playlists.createPlaylist(applicationContext.getContentResolver(), obj, obj2, i);
                        if (createPlaylist != null) {
                            this.mPlaylistId = Long.parseLong(createPlaylist.getLastPathSegment());
                        }
                    }
                    if (ModifyPlaylistFragment.this.mSongsToAdd != null && this.mPlaylistId >= 0) {
                        ModifyPlaylistFragment.this.mSongsToAdd.setDupeAction(1);
                        this.mSongsAddedCount = ModifyPlaylistFragment.this.mSongsToAdd.appendToPlaylist(applicationContext, this.mPlaylistId);
                    }
                }

                @Override // com.google.android.music.utils.async.AsyncRunner
                public void taskCompleted() {
                    boolean z = true;
                    if (this.mPlaylistId >= 0 || !ModifyPlaylistFragment.this.mShareSwitch.isChecked()) {
                        if (ModifyPlaylistFragment.this.mSongsToAdd == null) {
                            Toast.makeText(applicationContext, String.format(applicationContext.getString(R.string.playlist_created_message), obj), 1).show();
                        } else {
                            MusicUtils.showSongsAddedToPlaylistToast(applicationContext, this.mSongsAddedCount, obj);
                        }
                    } else {
                        Toast.makeText(applicationContext, R.string.create_playlist_error, 1).show();
                        z = false;
                    }
                    FragmentUtils.sendResult(ModifyPlaylistFragment.this, z ? -1 : 0, null);
                }
            });
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0036, code lost:
        if (r8.mShareState == 2) goto L7;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void handleEdit() {
        /*
            r8 = this;
            android.widget.EditText r0 = r8.mPlaylistNameEditor
            android.text.Editable r0 = r0.getText()
            java.lang.String r4 = r0.toString()
            android.widget.EditText r0 = r8.mPlaylistDescriptionEditor
            android.text.Editable r0 = r0.getText()
            java.lang.String r5 = r0.toString()
            android.widget.CompoundButton r0 = r8.mShareSwitch
            boolean r0 = r0.isChecked()
            android.support.v4.app.FragmentActivity r1 = r8.getActivity()
            android.content.Context r3 = r1.getApplicationContext()
            boolean r1 = r8.mNetworkConnected
            r2 = 2
            r6 = 3
            r7 = 1
            if (r1 == 0) goto L39
            if (r0 == 0) goto L32
            int r1 = r8.mShareState
            if (r1 != r6) goto L32
            r6 = 2
            goto L3a
        L32:
            if (r0 != 0) goto L39
            int r0 = r8.mShareState
            if (r0 != r2) goto L39
            goto L3a
        L39:
            r6 = 1
        L3a:
            boolean r0 = com.google.android.music.utils.StringUtils.isBlank(r4)
            if (r0 != 0) goto L4c
            com.google.android.music.ui.ModifyPlaylistFragment$5 r0 = new com.google.android.music.ui.ModifyPlaylistFragment$5
            r1 = r0
            r2 = r8
            r1.<init>()
            com.google.android.music.utils.MusicUtils.runAsyncWithCallback(r0)
            goto L55
        L4c:
            int r0 = com.google.android.music.R.string.edit_playlist_error
            android.widget.Toast r0 = android.widget.Toast.makeText(r3, r0, r7)
            r0.show()
        L55:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.ui.ModifyPlaylistFragment.handleEdit():void");
    }
}
