package com.google.android.music.utils;

import android.app.Dialog;
import android.content.ContentValues;
import android.content.Context;
import android.content.DialogInterface;
import android.support.v7.app.AlertDialog;
import android.support.v7.widget.PopupMenu;
import android.support.v7.widget.SwitchCompat;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.music.R;
import com.google.android.music.log.Log;
import com.google.android.music.medialist.PodcastSeriesEpisodeList;
import com.google.android.music.utils.async.AsyncRunner;
import com.google.android.music.utils.async.AsyncWorkers;

/* loaded from: classes2.dex */
public class PodcastDialogProvider {
    private SwitchCompat mAutodownloadSwitch;
    private View mChildView;
    private Context mContext;
    private boolean mDownload;
    private boolean mNotify;
    private SwitchCompat mNotifySwitch;
    private PodcastSeriesEpisodeList mSongList;
    private String mSortType = "reverseChronological";

    public PodcastDialogProvider(Context context, PodcastSeriesEpisodeList songList) {
        this.mContext = context;
        this.mSongList = songList;
    }

    protected void retrieveSwitchState() {
        this.mNotify = this.mNotifySwitch.isChecked();
        this.mDownload = this.mAutodownloadSwitch.isChecked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class SubscribeClickListener implements DialogInterface.OnClickListener {
        private SubscribeClickListener() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            PodcastDialogProvider.this.retrieveSwitchState();
            AsyncWorkers.runAsync(AsyncWorkers.getUIBackgroundWorker(), new Runnable() { // from class: com.google.android.music.utils.PodcastDialogProvider.SubscribeClickListener.1
                @Override // java.lang.Runnable
                public void run() {
                    if (!MusicUtils.isContextValid(PodcastDialogProvider.this.mContext)) {
                        Log.w("PodcastDialogProvider", "Unable to handle subscribe click, invalid context.");
                    } else if (PodcastDialogProvider.this.mContext.getContentResolver().update(PodcastDialogProvider.this.mSongList.getSeriesSubscribeUri(PodcastDialogProvider.this.mDownload, PodcastDialogProvider.this.mNotify, PodcastDialogProvider.this.mSortType), new ContentValues(), "", new String[0]) == 0) {
                        Log.w("PodcastDialogProvider", "Unable to subscribe");
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class OkayClickListener implements DialogInterface.OnClickListener {
        private OkayClickListener() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            PodcastDialogProvider.this.retrieveSwitchState();
            AsyncWorkers.runAsync(AsyncWorkers.getUIBackgroundWorker(), new Runnable() { // from class: com.google.android.music.utils.PodcastDialogProvider.OkayClickListener.1
                @Override // java.lang.Runnable
                public void run() {
                    if (!MusicUtils.isContextValid(PodcastDialogProvider.this.mContext)) {
                        Log.w("PodcastDialogProvider", "Unable to handle okay click, invalid context.");
                    } else if (PodcastDialogProvider.this.mContext.getContentResolver().update(PodcastDialogProvider.this.mSongList.getSeriesUpdateUri(PodcastDialogProvider.this.mDownload, PodcastDialogProvider.this.mNotify, PodcastDialogProvider.this.mSortType), new ContentValues(), "", new String[0]) == 0) {
                        Log.w("PodcastDialogProvider", "Unable to update subscription");
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class UnsubscribeClickListener implements DialogInterface.OnClickListener {
        private UnsubscribeClickListener() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            AsyncWorkers.runAsync(AsyncWorkers.getUIBackgroundWorker(), new Runnable() { // from class: com.google.android.music.utils.PodcastDialogProvider.UnsubscribeClickListener.1
                @Override // java.lang.Runnable
                public void run() {
                    if (!MusicUtils.isContextValid(PodcastDialogProvider.this.mContext)) {
                        Log.w("PodcastDialogProvider", "Unable to handle unsubscribe click, invalid context.");
                    } else if (PodcastDialogProvider.this.mContext.getContentResolver().update(PodcastDialogProvider.this.mSongList.getSeriesUnsubscribeUri(), new ContentValues(), "", new String[0]) == 0) {
                        Log.w("PodcastDialogProvider", "Unable to unsubscribe");
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlaybackOrder(String direction) {
        String string;
        this.mSortType = direction;
        TextView textView = (TextView) this.mChildView.findViewById(R.id.subtitle_order);
        if ("chronological".equals(direction)) {
            string = this.mContext.getResources().getString(R.string.subdlg_oldesttonewest);
        } else {
            string = this.mContext.getResources().getString(R.string.subdlg_newesttooldest);
        }
        textView.setText(string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class PlayOrderClickListener implements View.OnClickListener {
        private PlayOrderClickListener() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PopupMenu popupMenu = new PopupMenu(PodcastDialogProvider.this.mContext, view);
            popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() { // from class: com.google.android.music.utils.PodcastDialogProvider.PlayOrderClickListener.1
                @Override // android.support.v7.widget.PopupMenu.OnMenuItemClickListener
                public boolean onMenuItemClick(MenuItem item) {
                    if (item.getItemId() == R.string.subdlg_newesttooldest) {
                        PodcastDialogProvider.this.setPlaybackOrder("reverseChronological");
                        return true;
                    } else if (item.getItemId() == R.string.subdlg_oldesttonewest) {
                        PodcastDialogProvider.this.setPlaybackOrder("chronological");
                        return true;
                    } else {
                        return false;
                    }
                }
            });
            Menu menu = popupMenu.getMenu();
            menu.add(0, R.string.subdlg_newesttooldest, 0, R.string.subdlg_newesttooldest);
            menu.add(0, R.string.subdlg_oldesttonewest, 0, R.string.subdlg_oldesttonewest);
            popupMenu.show();
        }
    }

    public void showSubscribeDialog() {
        MusicUtils.runAsyncWithCallback(new AsyncRunner() { // from class: com.google.android.music.utils.PodcastDialogProvider.1
            private boolean mAutoDownloadChecked;
            private boolean mHasData;
            private String mName;
            private boolean mNotifyChecked;
            private String mSortType;
            private boolean mSubscribed;

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void backgroundTask() {
                if (MusicUtils.isContextValid(PodcastDialogProvider.this.mContext)) {
                    this.mHasData = PodcastDialogProvider.this.mSongList.getDataIfNeeded(PodcastDialogProvider.this.mContext);
                    this.mName = PodcastDialogProvider.this.mSongList.getName(PodcastDialogProvider.this.mContext);
                    this.mSubscribed = PodcastDialogProvider.this.mSongList.isSubscribed(PodcastDialogProvider.this.mContext);
                    this.mNotifyChecked = PodcastDialogProvider.this.mSongList.getNotify(PodcastDialogProvider.this.mContext);
                    this.mAutoDownloadChecked = PodcastDialogProvider.this.mSongList.getAutodownload(PodcastDialogProvider.this.mContext);
                    this.mSortType = PodcastDialogProvider.this.mSongList.getSortType(PodcastDialogProvider.this.mContext);
                }
            }

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void taskCompleted() {
                if (!MusicUtils.isContextValid(PodcastDialogProvider.this.mContext)) {
                    return;
                }
                if (!this.mHasData) {
                    Toast.makeText(PodcastDialogProvider.this.mContext, R.string.subdlg_failure, 1).show();
                } else {
                    PodcastDialogProvider.this.buildSubscribeDialog(this.mName, this.mSubscribed, this.mNotifyChecked, this.mAutoDownloadChecked, this.mSortType).show();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Dialog buildSubscribeDialog(String title, boolean subscribed, boolean notify, boolean autoDownload, String sortOrder) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this.mContext);
        View inflate = LayoutInflater.from(this.mContext).inflate(R.layout.podcast_subscribe_dialog, (ViewGroup) null);
        this.mChildView = inflate;
        builder.setView(inflate);
        SwitchCompat switchCompat = (SwitchCompat) this.mChildView.findViewById(R.id.notify_switch);
        this.mNotifySwitch = switchCompat;
        switchCompat.setChecked(notify);
        SwitchCompat switchCompat2 = (SwitchCompat) this.mChildView.findViewById(R.id.autodownload_switch);
        this.mAutodownloadSwitch = switchCompat2;
        switchCompat2.setChecked(autoDownload);
        this.mChildView.findViewById(R.id.playback_order_button).setOnClickListener(new PlayOrderClickListener());
        setPlaybackOrder(sortOrder);
        TextView textView = (TextView) this.mChildView.findViewById(R.id.subscribe_title);
        TypefaceUtil.setMediumOrBold(textView);
        if (subscribed) {
            textView.setText(String.format(this.mContext.getResources().getString(R.string.unsubdlg_title), title));
            builder.setPositiveButton(R.string.subdlg_ok, new OkayClickListener());
            builder.setNegativeButton(R.string.subdlg_unsubscribe, new UnsubscribeClickListener());
        } else {
            textView.setText(String.format(this.mContext.getResources().getString(R.string.subdlg_title), title));
            builder.setPositiveButton(R.string.subdlg_subscribe, new SubscribeClickListener());
            builder.setNegativeButton(R.string.subdlg_cancel, (DialogInterface.OnClickListener) null);
        }
        return builder.create();
    }
}
