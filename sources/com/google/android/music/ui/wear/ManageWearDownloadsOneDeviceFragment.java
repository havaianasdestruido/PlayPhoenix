package com.google.android.music.ui.wear;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.support.v7.app.AlertDialog;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.gsf.Gservices;
import com.google.android.music.R;
import com.google.android.music.art.ArtType;
import com.google.android.music.document.Document;
import com.google.android.music.medialist.AutoPlaylistSongList;
import com.google.android.music.medialist.PlaylistSongList;
import com.google.android.music.ui.BaseFragment;
import com.google.android.music.ui.TrackContainerActivity;
import com.google.android.music.ui.UIStateManager;
import com.google.android.music.ui.art.SimpleArtView;
import com.google.android.music.ui.common.EmptyScreen;
import com.google.android.music.ui.settings.StorageUsageView;
import com.google.android.music.ui.utils.ViewUtils;
import com.google.android.music.ui.wear.DefaultUnpinWarningPolicy;
import com.google.android.music.ui.wear.ManageWearDownloadsOneDeviceController;
import com.google.android.music.wear.DefaultWearMusicDataProvider;
import com.google.android.music.wear.WearMediaList;
import com.google.android.music.wear.sync.BasicSupportedFileTypesProvider;
import com.google.android.music.wear.util.DefaultMinimalHandler;
import com.google.android.music.wear.util.DefaultWearRpcSender;
import com.google.android.music.wear.util.ExecutorAsyncTaskRunner;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.security.SecureRandom;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes2.dex */
public final class ManageWearDownloadsOneDeviceFragment extends BaseFragment {
    private MyAdapter mAdapter;
    private ManageWearDownloadsOneDeviceController mController;
    private EmptyScreen mEmptyScreen;
    private ListView mListView;
    private ExecutorService mNetworkThreadExecutor;
    private TextView mPausedView;
    private boolean mShownNautilusStaleWarning;
    private View mSpinner;
    private StorageUsageView mStorageUsageView;

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle savedState) {
        super.onCreate(savedState);
        setHasOptionsMenu(true);
        String string = getArguments().getString("node_id");
        Context applicationContext = getActivity().getApplicationContext();
        this.mNetworkThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("ManageWearDownloadsOneDeviceFragment worker thread: %d").build());
        this.mController = new ManageWearDownloadsOneDeviceController(new DefaultSyncStatusProvider(new DefaultWearRpcSender(applicationContext, new SecureRandom(), new GServicesTimeoutProvider(this, null))), new DefaultWearMusicDataProvider(applicationContext), new BasicSupportedFileTypesProvider().getSupportedFileTypes(), string, new DefaultMinimalHandler(new Handler()), new DefaultSyncServiceStarter(applicationContext), new ExecutorAsyncTaskRunner(this.mNetworkThreadExecutor), new ExecutorAsyncTaskRunner(AsyncTask.SERIAL_EXECUTOR), new DefaultUnpinWarningPolicy(new UnpinWarningSettings(null)), new GServicesPollingPeriodProvider(this, null), new MyUi(this, null));
        this.mAdapter = new MyAdapter(getResources());
    }

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        ViewGroup viewGroup = (ViewGroup) inflater.inflate(R.layout.wear_manage_downloads_list, container, false);
        this.mListView = (ListView) viewGroup.findViewById(R.id.wear_manage_downloads_list_view);
        View inflate = inflater.inflate(R.layout.wear_manage_downloads_header, (ViewGroup) this.mListView, false);
        inflate.findViewById(R.id.pause_resume_button).setVisibility(8);
        this.mPausedView = (TextView) inflate.findViewById(R.id.wear_manage_downloads_sync_paused);
        View findViewById = viewGroup.findViewById(R.id.wear_manage_downloads_spinner);
        this.mSpinner = findViewById;
        findViewById.setVisibility(0);
        this.mSpinner.setAlpha(0.0f);
        this.mSpinner.animate().setDuration(1000L).alpha(1.0f);
        this.mListView.addHeaderView(inflate);
        this.mListView.setAdapter((ListAdapter) this.mAdapter);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.manage_downloads_horizontal_padding);
        this.mListView.setPadding(dimensionPixelSize, 0, dimensionPixelSize, 0);
        StorageUsageView storageUsageView = (StorageUsageView) inflate.findViewById(R.id.storage_usage_view);
        this.mStorageUsageView = storageUsageView;
        storageUsageView.setVisibility(8);
        createEmptyScreen(viewGroup);
        return viewGroup;
    }

    private void createEmptyScreen(ViewGroup view) {
        EmptyScreen createDefaultEmptyScreen = EmptyScreen.createDefaultEmptyScreen((ViewGroup) View.inflate(getActivity(), R.layout.empty_screen, null));
        this.mEmptyScreen = createDefaultEmptyScreen;
        createDefaultEmptyScreen.setTopPadding(ViewUtils.getActionBarHeight(getContext()));
        this.mEmptyScreen.configureImageView(R.drawable.ic_grey_download_48px);
        this.mEmptyScreen.configureTextView(R.string.empty_screen_offline_text);
        this.mEmptyScreen.configureSubTextView(R.string.empty_wear_screen_offline_sub_text);
        setEmptyViewVisibility(false);
        view.addView(this.mEmptyScreen.root());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEmptyViewVisibility(boolean visible) {
        this.mEmptyScreen.showSpinner(!visible);
        this.mEmptyScreen.root().setVisibility(visible ? 0 : 8);
    }

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public void onStart() {
        super.onStart();
        this.mShownNautilusStaleWarning = false;
        this.mController.init();
    }

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public void onStop() {
        this.mController.suspend();
        super.onStop();
    }

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        this.mNetworkThreadExecutor.shutdown();
        super.onDestroy();
    }

    /* loaded from: classes2.dex */
    private final class MyUi implements ManageWearDownloadsOneDeviceController.Ui {
        private MyUi() {
        }

        /* synthetic */ MyUi(ManageWearDownloadsOneDeviceFragment manageWearDownloadsOneDeviceFragment, AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // com.google.android.music.ui.wear.ManageWearDownloadsOneDeviceController.Ui
        public void setStorageGraphValues(long otherBytes, long musicBytes, long freeBytes) {
            ManageWearDownloadsOneDeviceFragment.this.mStorageUsageView.setOtherBytes(otherBytes);
            ManageWearDownloadsOneDeviceFragment.this.mStorageUsageView.setMusicBytes(musicBytes);
            ManageWearDownloadsOneDeviceFragment.this.mStorageUsageView.setFreeBytes(freeBytes);
            ManageWearDownloadsOneDeviceFragment.this.mStorageUsageView.setVisibility(0);
        }

        @Override // com.google.android.music.ui.wear.ManageWearDownloadsOneDeviceController.Ui
        public void setMediaLists(List<ManageWearDownloadsOneDeviceController.ListItem> downloadedItems, List<ManageWearDownloadsOneDeviceController.ListItem> sideloadedItems) {
            ManageWearDownloadsOneDeviceFragment.this.mSpinner.setVisibility(8);
            ManageWearDownloadsOneDeviceFragment.this.mAdapter.setContents(downloadedItems, sideloadedItems);
            if (!downloadedItems.isEmpty() || !sideloadedItems.isEmpty()) {
                ManageWearDownloadsOneDeviceFragment.this.mListView.setVisibility(0);
                ManageWearDownloadsOneDeviceFragment.this.setEmptyViewVisibility(false);
                return;
            }
            ManageWearDownloadsOneDeviceFragment.this.mListView.setVisibility(8);
            ManageWearDownloadsOneDeviceFragment.this.setEmptyViewVisibility(true);
        }

        @Override // com.google.android.music.ui.wear.ManageWearDownloadsOneDeviceController.Ui
        public void setSyncState(ManageWearDownloadsOneDeviceController.UiSyncState syncState) {
            int i = AnonymousClass1.$SwitchMap$com$google$android$music$ui$wear$ManageWearDownloadsOneDeviceController$UiSyncState[syncState.ordinal()];
            if (i == 1) {
                ManageWearDownloadsOneDeviceFragment.this.mPausedView.setVisibility(0);
                ManageWearDownloadsOneDeviceFragment.this.mPausedView.setText(R.string.wear_manage_downloads_sync_paused_phone_battery);
            } else if (i != 2) {
                ManageWearDownloadsOneDeviceFragment.this.mPausedView.setVisibility(8);
            } else {
                ManageWearDownloadsOneDeviceFragment.this.mPausedView.setVisibility(0);
                ManageWearDownloadsOneDeviceFragment.this.mPausedView.setText(R.string.wear_manage_downloads_sync_paused_watch_battery);
            }
        }

        @Override // com.google.android.music.ui.wear.ManageWearDownloadsOneDeviceController.Ui
        public void setNautilusStatusStaleWarningVisible(boolean visible) {
            if (visible && !ManageWearDownloadsOneDeviceFragment.this.mShownNautilusStaleWarning) {
                ManageWearDownloadsOneDeviceFragment.this.mShownNautilusStaleWarning = true;
                Toast.makeText(ManageWearDownloadsOneDeviceFragment.this.getActivity(), ManageWearDownloadsOneDeviceFragment.this.getString(R.string.stream_error_stale_nautilus_state, Integer.valueOf(Gservices.getInt(ManageWearDownloadsOneDeviceFragment.this.getActivity().getContentResolver(), "music_nautlus_offline_status_ttl_days", 30))), 1).show();
            }
        }

        @Override // com.google.android.music.ui.wear.ManageWearDownloadsOneDeviceController.Ui
        public void showAlbumActivity(long albumId) {
            TrackContainerActivity.showAlbum(ManageWearDownloadsOneDeviceFragment.this.getActivity(), albumId, null, false, null);
        }

        @Override // com.google.android.music.ui.wear.ManageWearDownloadsOneDeviceController.Ui
        public void showPlaylistActivity(long playlistId, String playlistTitle) {
            TrackContainerActivity.showPlaylist(ManageWearDownloadsOneDeviceFragment.this.getActivity(), new PlaylistSongList(playlistId, playlistTitle, 0, null, null, null, null, null, false));
        }

        @Override // com.google.android.music.ui.wear.ManageWearDownloadsOneDeviceController.Ui
        public void showAutoPlaylistActivity(long autoPlaylistId) {
            TrackContainerActivity.showPlaylist(ManageWearDownloadsOneDeviceFragment.this.getActivity(), AutoPlaylistSongList.getAutoPlaylist(autoPlaylistId, false, ManageWearDownloadsOneDeviceFragment.this.getPreferences()));
        }

        @Override // com.google.android.music.ui.wear.ManageWearDownloadsOneDeviceController.Ui
        public void showUnpinConfirmationDialog(final ManageWearDownloadsOneDeviceController.ListItem listItem) {
            AlertDialog.Builder builder = new AlertDialog.Builder(ManageWearDownloadsOneDeviceFragment.this.getContext());
            ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(ManageWearDownloadsOneDeviceFragment.this.getContext()).inflate(R.layout.music_unpin_dialog, (ViewGroup) null);
            final CheckBox checkBox = (CheckBox) viewGroup.findViewById(R.id.do_not_ask_again_checkbox);
            ((TextView) viewGroup.findViewById(R.id.message)).setText(WearPresentationUtils.getUnpinConfirmationStringResId(listItem));
            builder.setView(viewGroup).setPositiveButton(R.string.wear_manage_downloads_unpin_music_dialog_ok, new DialogInterface.OnClickListener() { // from class: com.google.android.music.ui.wear.ManageWearDownloadsOneDeviceFragment.MyUi.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialog, int which) {
                    ManageWearDownloadsOneDeviceFragment.this.mController.onUnpinConfirmed(listItem, checkBox.isChecked());
                }
            }).setNegativeButton(R.string.wear_manage_downloads_unpin_music_dialog_cancel, new DialogInterface.OnClickListener(this) { // from class: com.google.android.music.ui.wear.ManageWearDownloadsOneDeviceFragment.MyUi.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialog, int which) {
                    dialog.dismiss();
                }
            }).create().show();
        }
    }

    /* loaded from: classes2.dex */
    private static final class UnpinWarningSettings implements DefaultUnpinWarningPolicy.Settings {
        private UnpinWarningSettings() {
        }

        /* synthetic */ UnpinWarningSettings(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // com.google.android.music.ui.wear.DefaultUnpinWarningPolicy.Settings
        public boolean getUnpinConfirmatonDialogEnabled() {
            return UIStateManager.getInstance().getPrefs().shouldShowWearUnpinDialog();
        }

        @Override // com.google.android.music.ui.wear.DefaultUnpinWarningPolicy.Settings
        public void setUnpinConfirmationDialogEnabled(boolean unpinConfirmationDialogEnabled) {
            UIStateManager.getInstance().getPrefs().setShowWearUnpinDialog(unpinConfirmationDialogEnabled);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class ViewHolder {
        final SimpleArtView art;
        final ImageView downloadToggleAndProgress;
        final TextView size;
        final TextView subtitle;
        final TextView title;

        public ViewHolder(View view) {
            this.art = (SimpleArtView) view.findViewById(R.id.icon);
            this.title = (TextView) view.findViewById(R.id.line1);
            this.subtitle = (TextView) view.findViewById(R.id.line2);
            this.size = (TextView) view.findViewById(R.id.line3);
            this.downloadToggleAndProgress = (ImageView) view.findViewById(R.id.wear_progress_pie);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class HeaderViewHolder {
        final TextView title;

        public HeaderViewHolder(View view) {
            this.title = (TextView) view.findViewById(R.id.title);
        }
    }

    /* loaded from: classes2.dex */
    private final class MyAdapter extends BaseAdapter {
        private final int mTouchExtensionPixels;
        private ImmutableList<ManageWearDownloadsOneDeviceController.ListItem> mDownloadedItems = ImmutableList.of();
        private ImmutableList<ManageWearDownloadsOneDeviceController.ListItem> mSideloadedItems = ImmutableList.of();
        private boolean mShowDownloadedHeader = false;
        private boolean mShowSideloadedHeader = false;

        MyAdapter(Resources resources) {
            this.mTouchExtensionPixels = (int) TypedValue.applyDimension(1, 16.0f, resources.getDisplayMetrics());
        }

        public void setContents(List<ManageWearDownloadsOneDeviceController.ListItem> downloadedItems, List<ManageWearDownloadsOneDeviceController.ListItem> sideloadedItems) {
            this.mDownloadedItems = ImmutableList.copyOf((Collection) downloadedItems);
            this.mSideloadedItems = ImmutableList.copyOf((Collection) sideloadedItems);
            this.mShowDownloadedHeader = !this.mDownloadedItems.isEmpty();
            this.mShowSideloadedHeader = !this.mSideloadedItems.isEmpty();
            notifyDataSetChanged();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            boolean z = this.mShowDownloadedHeader;
            return (z ? 1 : 0) + this.mDownloadedItems.size() + (this.mShowSideloadedHeader ? 1 : 0) + this.mSideloadedItems.size();
        }

        @Override // android.widget.Adapter
        public ManageWearDownloadsOneDeviceController.ListItem getItem(int position) {
            if (isDownloadedHeader(position) || isSideloadedHeader(position)) {
                return null;
            }
            if (position < getSideloadedHeaderPosition()) {
                return this.mDownloadedItems.get((position - getDownloadedHeaderPosition()) - 1);
            }
            return this.mSideloadedItems.get((position - getSideloadedHeaderPosition()) - 1);
        }

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            if (isDownloadedHeader(position)) {
                return -1L;
            }
            if (isSideloadedHeader(position)) {
                return -2L;
            }
            ManageWearDownloadsOneDeviceController.ListItem item = getItem(position);
            Preconditions.checkNotNull(item);
            return item.list.id;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getItemViewType(int position) {
            if (isSideloadedHeader(position) || isDownloadedHeader(position)) {
                return 0;
            }
            return 1;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getViewTypeCount() {
            return 2;
        }

        private Document getDocumentForMediaList(WearMediaList mediaList) {
            Document document = new Document();
            document.setId(mediaList.id);
            switch (AnonymousClass1.$SwitchMap$com$google$android$music$wear$WearMediaList$MediaListType[mediaList.type.ordinal()]) {
                case 1:
                case 2:
                    document.setType(Document.Type.ALBUM);
                    document.setAlbumName(mediaList.title);
                    document.setArtistName(mediaList.artistName);
                    break;
                case 3:
                case 4:
                    document.setType(Document.Type.PLAYLIST);
                    document.setPlaylistType(0);
                    document.setTitle(mediaList.title);
                    break;
                case 5:
                    document.setType(Document.Type.RADIO);
                    break;
                case 6:
                    document.setType(Document.Type.PLAYLIST);
                    document.setPlaylistType(100);
                    break;
                default:
                    String valueOf = String.valueOf(mediaList.type);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 28);
                    sb.append("Unsupported medialist type: ");
                    sb.append(valueOf);
                    throw new IllegalArgumentException(sb.toString());
            }
            return document;
        }

        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            if (isDownloadedHeader(position)) {
                return getHeaderView(convertView, parent, R.string.wear_manage_downloads_downloaded_title);
            }
            if (isSideloadedHeader(position)) {
                return getHeaderView(convertView, parent, R.string.wear_manage_downloads_device_storage_title);
            }
            return getItemView(convertView, parent, getItem(position));
        }

        private View getItemView(View convertView, ViewGroup parent, final ManageWearDownloadsOneDeviceController.ListItem item) {
            if (convertView == null) {
                convertView = ManageWearDownloadsOneDeviceFragment.this.getLayoutInflater(null).inflate(R.layout.wear_manage_download_item, parent, false);
                ViewHolder viewHolder = new ViewHolder(convertView);
                viewHolder.downloadToggleAndProgress.setBackground(new PieChartDrawable(ManageWearDownloadsOneDeviceFragment.this.getResources()));
                createTouchDelegate(convertView, viewHolder.downloadToggleAndProgress);
                convertView.setTag(viewHolder);
            }
            ViewHolder viewHolder2 = (ViewHolder) convertView.getTag();
            convertView.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.music.ui.wear.ManageWearDownloadsOneDeviceFragment.MyAdapter.1
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    ManageWearDownloadsOneDeviceFragment.this.mController.onItemClicked(item);
                }
            });
            viewHolder2.title.setText(item.list.title);
            viewHolder2.subtitle.setText(WearPresentationUtils.getSubtitleForMediaList(ManageWearDownloadsOneDeviceFragment.this.getContext(), item));
            viewHolder2.size.setText(WearPresentationUtils.byteCountToString(ManageWearDownloadsOneDeviceFragment.this.getContext(), item.sizeBytes));
            viewHolder2.art.bind(getDocumentForMediaList(item.list), ArtType.PLAY_CARD);
            float f = item.completionPercentage;
            if (item.syncEnabled && f < 3.0f) {
                f = 3.0f;
            } else if (!item.syncEnabled) {
                f = 0.0f;
            }
            viewHolder2.downloadToggleAndProgress.getBackground().setLevel((int) (f * 100.0f));
            convertView.setAlpha(item.syncEnabled ? 1.0f : 0.5f);
            viewHolder2.downloadToggleAndProgress.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.music.ui.wear.ManageWearDownloadsOneDeviceFragment.MyAdapter.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ManageWearDownloadsOneDeviceFragment.this.mController.onDownloadTapped(item);
                }
            });
            return convertView;
        }

        private void createTouchDelegate(final View parent, final View downloadToggle) {
            parent.post(new Runnable() { // from class: com.google.android.music.ui.wear.ManageWearDownloadsOneDeviceFragment.MyAdapter.3
                @Override // java.lang.Runnable
                public void run() {
                    Rect rect = new Rect();
                    downloadToggle.getHitRect(rect);
                    rect.inset(-MyAdapter.this.mTouchExtensionPixels, -MyAdapter.this.mTouchExtensionPixels);
                    parent.setTouchDelegate(new TouchDelegate(rect, downloadToggle));
                }
            });
        }

        private View getHeaderView(View convertView, ViewGroup parent, int titleResourceId) {
            if (convertView == null) {
                convertView = ManageWearDownloadsOneDeviceFragment.this.getLayoutInflater(null).inflate(R.layout.wear_manage_download_header, parent, false);
                convertView.setTag(new HeaderViewHolder(convertView));
            }
            ((HeaderViewHolder) convertView.getTag()).title.setText(titleResourceId);
            return convertView;
        }

        private boolean isDownloadedHeader(int position) {
            return position == getDownloadedHeaderPosition() && this.mShowDownloadedHeader;
        }

        private int getDownloadedHeaderPosition() {
            return 0;
        }

        private boolean isSideloadedHeader(int position) {
            return position == getSideloadedHeaderPosition() && this.mShowSideloadedHeader;
        }

        private int getSideloadedHeaderPosition() {
            boolean z = this.mShowDownloadedHeader;
            return (z ? 1 : 0) + this.mDownloadedItems.size();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.ui.wear.ManageWearDownloadsOneDeviceFragment$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$ui$wear$ManageWearDownloadsOneDeviceController$UiSyncState;
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$wear$WearMediaList$MediaListType;

        static {
            int[] iArr = new int[WearMediaList.MediaListType.values().length];
            $SwitchMap$com$google$android$music$wear$WearMediaList$MediaListType = iArr;
            try {
                iArr[WearMediaList.MediaListType.ALBUM.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$wear$WearMediaList$MediaListType[WearMediaList.MediaListType.SIDELOADED_ALBUM.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$wear$WearMediaList$MediaListType[WearMediaList.MediaListType.PLAYLIST.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$android$music$wear$WearMediaList$MediaListType[WearMediaList.MediaListType.SIDELOADED_PLAYLIST.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$android$music$wear$WearMediaList$MediaListType[WearMediaList.MediaListType.RADIO.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$android$music$wear$WearMediaList$MediaListType[WearMediaList.MediaListType.AUTO_PLAYLIST.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            int[] iArr2 = new int[ManageWearDownloadsOneDeviceController.UiSyncState.values().length];
            $SwitchMap$com$google$android$music$ui$wear$ManageWearDownloadsOneDeviceController$UiSyncState = iArr2;
            try {
                iArr2[ManageWearDownloadsOneDeviceController.UiSyncState.CHARGE_PHONE_TO_SYNC.ordinal()] = 1;
            } catch (NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$com$google$android$music$ui$wear$ManageWearDownloadsOneDeviceController$UiSyncState[ManageWearDownloadsOneDeviceController.UiSyncState.CHARGE_WATCH_TO_SYNC.ordinal()] = 2;
            } catch (NoSuchFieldError e8) {
            }
        }
    }

    /* loaded from: classes2.dex */
    private final class GServicesPollingPeriodProvider implements ManageWearDownloadsOneDeviceController.PollingPeriodProvider {
        private GServicesPollingPeriodProvider() {
        }

        /* synthetic */ GServicesPollingPeriodProvider(ManageWearDownloadsOneDeviceFragment manageWearDownloadsOneDeviceFragment, AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // com.google.android.music.ui.wear.ManageWearDownloadsOneDeviceController.PollingPeriodProvider
        public int getPollingPeriodMs() {
            return Gservices.getInt(ManageWearDownloadsOneDeviceFragment.this.getContext().getContentResolver(), "music_wear_sync_ui_polling_period_ms", 30000);
        }
    }

    /* loaded from: classes2.dex */
    private final class GServicesTimeoutProvider implements DefaultWearRpcSender.RpcTimeoutsProvider {
        private GServicesTimeoutProvider() {
        }

        /* synthetic */ GServicesTimeoutProvider(ManageWearDownloadsOneDeviceFragment manageWearDownloadsOneDeviceFragment, AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // com.google.android.music.wear.util.DefaultWearRpcSender.RpcTimeoutsProvider
        public int getConnectTimeoutMs() {
            return Gservices.getInt(ManageWearDownloadsOneDeviceFragment.this.getContext().getContentResolver(), "music_wear_phone_rpc_connection_timeout_ms", 5000);
        }

        @Override // com.google.android.music.wear.util.DefaultWearRpcSender.RpcTimeoutsProvider
        public int getSendTimeoutMs() {
            return Gservices.getInt(ManageWearDownloadsOneDeviceFragment.this.getContext().getContentResolver(), "music_wear_phone_rpc_send_timeout_ms", 5000);
        }

        @Override // com.google.android.music.wear.util.DefaultWearRpcSender.RpcTimeoutsProvider
        public int getReplyWaitTimeoutMs() {
            return Gservices.getInt(ManageWearDownloadsOneDeviceFragment.this.getContext().getContentResolver(), "music_wear_rpc_reply_wait_timeout_ms", 30000);
        }
    }
}
