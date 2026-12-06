package com.google.android.music.ui.wear;

import android.os.AsyncTask;
import android.util.Log;
import com.google.android.music.ui.wear.LoadDataTask;
import com.google.android.music.wear.WearMediaList;
import com.google.android.music.wear.WearTrack;
import com.google.android.music.wear.WearUiDataProvider;
import com.google.android.music.wear.util.AbstractImmutableObject;
import com.google.android.music.wear.util.AsyncTaskRunner;
import com.google.android.music.wear.util.Logging;
import com.google.android.music.wear.util.MinimalHandler;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.UnmodifiableIterator;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class ManageWearDownloadsOneDeviceController {
    private final AsyncTaskRunner mDiskIoTaskRunner;
    private Runnable mFetchLatestDataRunnable;
    private final Set<Integer> mFileTypesSupportedByWatch;
    private final MinimalHandler mHandler;
    private final WearUiDataProvider mMusicDataProvider;
    private final AsyncTaskRunner mNetworkIoTaskRunner;
    private final PollingPeriodProvider mPollingPeriodProvider;
    private final SyncServiceStarter mSyncServiceStarter;
    private WearSyncStatus mSyncStatus;
    private final SyncStatusProvider mSyncStatusProvider;
    LoadDataTask mTask;
    private final Ui mUi;
    private final UnpinWarningPolicy mUnpinWarningPolicy;
    private final String mWatchNodeId;
    private final LoadDataReceiver mUiUpdater = new LoadDataReceiver(this, null);
    private final Set<OptOutFlipperTask> mOptOutFlipperTasks = new HashSet();
    private ImmutableMultimap<WearMediaList, WearTrack> mTracksByList = ImmutableMultimap.of();
    private Set<WearMediaList> mOptedOutLists = new HashSet();
    private boolean mLoadDataResultOptOutsStale = false;
    private boolean mNautilusStatusStale = false;

    /* loaded from: classes2.dex */
    interface PollingPeriodProvider {
        int getPollingPeriodMs();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public interface Ui {
        void setMediaLists(List<ListItem> downloadedItems, List<ListItem> sideloadedItems);

        void setNautilusStatusStaleWarningVisible(boolean visible);

        void setStorageGraphValues(long otherBytes, long musicBytes, long freeBytes);

        void setSyncState(UiSyncState syncState);

        void showAlbumActivity(long albumId);

        void showAutoPlaylistActivity(long autoPlaylistId);

        void showPlaylistActivity(long playlistId, String playlistTitle);

        void showUnpinConfirmationDialog(ListItem listItem);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public enum UiSyncState {
        NOT_PAUSED,
        CHARGE_WATCH_TO_SYNC,
        CHARGE_PHONE_TO_SYNC
    }

    /* loaded from: classes2.dex */
    interface UnpinWarningPolicy {
        void disableUnpinWarnings();

        boolean shouldShowUnpinWarningIfTapped(ListItem listItem);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class ListItem extends AbstractImmutableObject {
        public final float completionPercentage;
        public final WearMediaList list;
        public final long sizeBytes;
        public final boolean syncEnabled;

        public ListItem(WearMediaList list, float completionPercentage, long sizeBytes, boolean syncEnabled) {
            this.list = list;
            this.completionPercentage = completionPercentage;
            this.sizeBytes = sizeBytes;
            this.syncEnabled = syncEnabled;
        }

        @Override // com.google.android.music.wear.util.AbstractImmutableObject
        protected void describe(AbstractImmutableObject.DescriptionReceiver receiver) {
            receiver.add("list", this.list).add("completionPercentage", Float.valueOf(this.completionPercentage)).add("sizeBytes", Long.valueOf(this.sizeBytes)).add("syncEnabled", Boolean.valueOf(this.syncEnabled));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ManageWearDownloadsOneDeviceController(SyncStatusProvider syncStatusProvider, WearUiDataProvider musicDataProvider, Set<Integer> fileTypesSupportedByWatch, String watchNodeId, MinimalHandler handler, SyncServiceStarter syncServiceStarter, AsyncTaskRunner networkIoTaskRunner, AsyncTaskRunner diskIoTaskRunner, UnpinWarningPolicy unpinWarningPolicy, PollingPeriodProvider pollingPeriodProvider, Ui ui) {
        this.mSyncStatusProvider = (SyncStatusProvider) Preconditions.checkNotNull(syncStatusProvider);
        this.mMusicDataProvider = (WearUiDataProvider) Preconditions.checkNotNull(musicDataProvider);
        this.mFileTypesSupportedByWatch = ImmutableSet.copyOf((Collection) fileTypesSupportedByWatch);
        this.mWatchNodeId = (String) Preconditions.checkNotNull(watchNodeId);
        this.mHandler = (MinimalHandler) Preconditions.checkNotNull(handler);
        this.mSyncServiceStarter = (SyncServiceStarter) Preconditions.checkNotNull(syncServiceStarter);
        this.mNetworkIoTaskRunner = (AsyncTaskRunner) Preconditions.checkNotNull(networkIoTaskRunner);
        this.mDiskIoTaskRunner = (AsyncTaskRunner) Preconditions.checkNotNull(diskIoTaskRunner);
        this.mUnpinWarningPolicy = (UnpinWarningPolicy) Preconditions.checkNotNull(unpinWarningPolicy);
        this.mPollingPeriodProvider = (PollingPeriodProvider) Preconditions.checkNotNull(pollingPeriodProvider);
        this.mUi = (Ui) Preconditions.checkNotNull(ui);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void init() {
        UpdateUiRunnable updateUiRunnable = new UpdateUiRunnable(this.mPollingPeriodProvider.getPollingPeriodMs());
        this.mFetchLatestDataRunnable = updateUiRunnable;
        updateUiRunnable.run();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void suspend() {
        LoadDataTask loadDataTask = this.mTask;
        if (loadDataTask != null) {
            loadDataTask.cancel(true);
            this.mTask = null;
        }
        for (OptOutFlipperTask optOutFlipperTask : this.mOptOutFlipperTasks) {
            optOutFlipperTask.cancel(true);
        }
        this.mOptOutFlipperTasks.clear();
        this.mHandler.removeCallbacks(this.mFetchLatestDataRunnable);
        this.mFetchLatestDataRunnable = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onDownloadTapped(ListItem listItem) {
        if (listItem.syncEnabled && this.mUnpinWarningPolicy.shouldShowUnpinWarningIfTapped(listItem)) {
            if (Logging.isLoggable(3)) {
                String valueOf = String.valueOf(listItem.list.getCollectionIdUsedOnWatch());
                Log.d("ManageWearDownloads", valueOf.length() != 0 ? "Showing unpin confirmation dialog for ".concat(valueOf) : new String("Showing unpin confirmation dialog for "));
            }
            this.mUi.showUnpinConfirmationDialog(listItem);
            return;
        }
        toggleDownload(listItem);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onUnpinConfirmed(ListItem listItem, boolean neverShowAgain) {
        if (neverShowAgain) {
            if (Logging.isLoggable(3)) {
                Log.d("ManageWearDownloads", "User requested not to see wear unpin dialogs in future");
            }
            this.mUnpinWarningPolicy.disableUnpinWarnings();
        }
        toggleDownload(listItem);
    }

    private void toggleDownload(ListItem listItem) {
        if (Logging.isLoggable(3)) {
            String str = this.mWatchNodeId;
            String collectionIdUsedOnWatch = listItem.list.getCollectionIdUsedOnWatch();
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 22 + String.valueOf(collectionIdUsedOnWatch).length());
            sb.append("Flipping sync to ");
            sb.append(str);
            sb.append(" for ");
            sb.append(collectionIdUsedOnWatch);
            Log.d("ManageWearDownloads", sb.toString());
        }
        OptOutFlipperTask optOutFlipperTask = new OptOutFlipperTask(listItem);
        this.mOptOutFlipperTasks.add(optOutFlipperTask);
        this.mDiskIoTaskRunner.execute("OptOutFlipper", optOutFlipperTask, new Void[0]);
        if (listItem.syncEnabled) {
            this.mOptedOutLists.add(listItem.list);
        } else {
            this.mOptedOutLists.remove(listItem.list);
        }
        this.mLoadDataResultOptOutsStale = true;
        updateUi();
    }

    /* renamed from: com.google.android.music.ui.wear.ManageWearDownloadsOneDeviceController$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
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
                $SwitchMap$com$google$android$music$wear$WearMediaList$MediaListType[WearMediaList.MediaListType.AUTO_PLAYLIST.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$android$music$wear$WearMediaList$MediaListType[WearMediaList.MediaListType.RADIO.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onItemClicked(ListItem listItem) {
        switch (AnonymousClass1.$SwitchMap$com$google$android$music$wear$WearMediaList$MediaListType[listItem.list.type.ordinal()]) {
            case 1:
            case 2:
                this.mUi.showAlbumActivity(listItem.list.id);
                return;
            case 3:
            case 4:
                this.mUi.showPlaylistActivity(listItem.list.id, listItem.list.title);
                return;
            case 5:
                this.mUi.showAutoPlaylistActivity(listItem.list.id);
                return;
            case 6:
                return;
            default:
                Log.w("ManageWearDownloads", "Invalid download type");
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public final class OptOutFlipperTask extends AsyncTask<Void, Void, Void> {
        private final ListItem mListItem;

        public OptOutFlipperTask(ListItem listItem) {
            this.mListItem = (ListItem) Preconditions.checkNotNull(listItem);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public Void doInBackground(Void... params) {
            ManageWearDownloadsOneDeviceController.this.mMusicDataProvider.setSyncToWearEnabledForList(ManageWearDownloadsOneDeviceController.this.mWatchNodeId, this.mListItem.list, !this.mListItem.syncEnabled);
            return null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(Void result) {
            ManageWearDownloadsOneDeviceController.this.mOptOutFlipperTasks.remove(this);
            ManageWearDownloadsOneDeviceController.this.mSyncServiceStarter.startSyncService();
        }
    }

    /* loaded from: classes2.dex */
    private final class LoadDataReceiver implements LoadDataTask.Listener {
        private LoadDataReceiver() {
        }

        /* synthetic */ LoadDataReceiver(ManageWearDownloadsOneDeviceController manageWearDownloadsOneDeviceController, AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // com.google.android.music.ui.wear.LoadDataTask.Listener
        public void onResult(LoadDataTask.LoadDataResult result) {
            ManageWearDownloadsOneDeviceController.this.mTask = null;
            if (!ManageWearDownloadsOneDeviceController.this.mLoadDataResultOptOutsStale) {
                ManageWearDownloadsOneDeviceController.this.mOptedOutLists = new HashSet(result.optedOutLists);
            }
            ManageWearDownloadsOneDeviceController.this.mSyncStatus = result.syncStatus;
            ManageWearDownloadsOneDeviceController.this.mTracksByList = result.tracksByList;
            ManageWearDownloadsOneDeviceController.this.mNautilusStatusStale = result.nautilusStatusStale;
            ManageWearDownloadsOneDeviceController.this.updateUi();
        }

        @Override // com.google.android.music.ui.wear.LoadDataTask.Listener
        public void onError() {
            ManageWearDownloadsOneDeviceController.this.mTask = null;
            String valueOf = String.valueOf(ManageWearDownloadsOneDeviceController.this.mWatchNodeId);
            Log.w("ManageWearDownloads", valueOf.length() != 0 ? "Error getting data for watch ".concat(valueOf) : new String("Error getting data for watch "));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateUi() {
        if (this.mSyncStatus == null) {
            Log.w("ManageWearDownloads", "Can't update UI -- sync status not known");
            return;
        }
        HashSet hashSet = new HashSet();
        ImmutableList.Builder builder = ImmutableList.builder();
        ImmutableList.Builder builder2 = ImmutableList.builder();
        UnmodifiableIterator<WearMediaList> it = this.mTracksByList.keySet().iterator();
        while (it.hasNext()) {
            WearMediaList next = it.next();
            boolean z = !this.mOptedOutLists.contains(next);
            UnmodifiableIterator<WearTrack> it2 = this.mTracksByList.get(next).iterator();
            long j = 0;
            long j2 = 0;
            while (it2.hasNext()) {
                WearTrack next2 = it2.next();
                long j3 = j + next2.sizeBytes;
                if (this.mSyncStatus.downloadedTrackIds.contains(Long.valueOf(next2.id))) {
                    j2 += next2.sizeBytes;
                }
                if (z) {
                    hashSet.add(next2);
                }
                j = j3;
            }
            ListItem listItem = new ListItem(next, j > 0 ? (((float) j2) * 100.0f) / ((float) j) : 0.0f, j, z);
            if (next.isSideloaded()) {
                builder2.add((ImmutableList.Builder) listItem);
            } else {
                builder.add((ImmutableList.Builder) listItem);
            }
        }
        updateStorageGraphValues(hashSet);
        updateSyncState();
        this.mUi.setMediaLists(builder.build(), builder2.build());
        this.mUi.setNautilusStatusStaleWarningVisible(this.mNautilusStatusStale);
    }

    private void updateSyncState() {
        if (this.mSyncStatus.syncPausedLowWatchBattery) {
            this.mUi.setSyncState(UiSyncState.CHARGE_WATCH_TO_SYNC);
        } else if (this.mSyncStatus.syncPausedLowPhoneBattery) {
            this.mUi.setSyncState(UiSyncState.CHARGE_PHONE_TO_SYNC);
        } else {
            this.mUi.setSyncState(UiSyncState.NOT_PAUSED);
        }
    }

    private void updateStorageGraphValues(Set<WearTrack> syncEnabledTracks) {
        long maximumMusicStorageBytes = getMaximumMusicStorageBytes(syncEnabledTracks);
        this.mUi.setStorageGraphValues(this.mSyncStatus.otherBytes, maximumMusicStorageBytes, (this.mSyncStatus.totalBytes - this.mSyncStatus.otherBytes) - maximumMusicStorageBytes);
    }

    private long getMaximumMusicStorageBytes(Set<WearTrack> tracks) {
        long j = 0;
        for (WearTrack wearTrack : tracks) {
            j += wearTrack.sizeBytes;
        }
        return Math.min(this.mSyncStatus.totalBytes - this.mSyncStatus.otherBytes, j);
    }

    /* loaded from: classes2.dex */
    private final class UpdateUiRunnable implements Runnable {
        private final int mPollingPeriodMs;

        public UpdateUiRunnable(int pollingPeriodMs) {
            this.mPollingPeriodMs = pollingPeriodMs;
        }

        @Override // java.lang.Runnable
        public void run() {
            ManageWearDownloadsOneDeviceController.this.mHandler.removeCallbacks(this);
            if (ManageWearDownloadsOneDeviceController.this.mTask != null) {
                ManageWearDownloadsOneDeviceController.this.mTask.cancel(true);
            }
            ManageWearDownloadsOneDeviceController manageWearDownloadsOneDeviceController = ManageWearDownloadsOneDeviceController.this;
            manageWearDownloadsOneDeviceController.mLoadDataResultOptOutsStale = true ^ manageWearDownloadsOneDeviceController.mOptOutFlipperTasks.isEmpty();
            ManageWearDownloadsOneDeviceController.this.mTask = new LoadDataTask(ManageWearDownloadsOneDeviceController.this.mWatchNodeId, ManageWearDownloadsOneDeviceController.this.mUiUpdater, ManageWearDownloadsOneDeviceController.this.mMusicDataProvider, ManageWearDownloadsOneDeviceController.this.mSyncStatusProvider, ManageWearDownloadsOneDeviceController.this.mFileTypesSupportedByWatch);
            ManageWearDownloadsOneDeviceController.this.mNetworkIoTaskRunner.execute("LoadDataTask", ManageWearDownloadsOneDeviceController.this.mTask, new Void[0]);
            ManageWearDownloadsOneDeviceController.this.mHandler.postDelayed(this, this.mPollingPeriodMs);
        }
    }
}
