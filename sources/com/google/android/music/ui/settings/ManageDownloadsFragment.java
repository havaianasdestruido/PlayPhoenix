package com.google.android.music.ui.settings;

import android.content.Context;
import android.content.res.Resources;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.os.Bundle;
import android.os.RemoteException;
import android.support.v4.content.CursorLoader;
import android.support.v4.content.Loader;
import android.support.v4.util.Pair;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import com.google.android.music.R;
import com.google.android.music.document.Document;
import com.google.android.music.download.cache.ICacheManager;
import com.google.android.music.download.cache.StorageSizes;
import com.google.android.music.medialist.MediaList;
import com.google.android.music.provider.contracts.DownloadedContainerContract;
import com.google.android.music.ui.UIStateManager;
import com.google.android.music.ui.common.MediaListRecyclerAdapter;
import com.google.android.music.ui.common.MediaListRecyclerFragment;
import com.google.android.music.ui.common.SegmentedRecyclerAdapter;
import com.google.android.music.ui.common.viewholders.GenericAnimatedViewHolder;
import com.google.android.music.utils.AccessibilityUtils;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.async.AsyncRunner;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class ManageDownloadsFragment extends MediaListRecyclerFragment {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.UI);
    private static final String[] QUERY_PROJECTION = {"container_type", "_id", "title", "subtitle", "subtype", "artUrls", "remoteId", "containerSizeBytes"};
    private AccessibilityManager mAccessibilityManager;
    private Button mDownloadButton;
    private ManageDownloadsHeaderSegment mHeaderSegment;
    private ManageDownloadsAdapterSegment mMusicAdapterSegment;
    private ManageDownloadsAdapterSegment mPodcastsAdapterSegment;
    private StorageUsageView mStorageUsageView;
    private final int STORAGE_USAGE_HEADER_SEGMENT_ID = 100;
    private final int MUSIC_DOWNLOADS_LIST_SEGMENT_ID = 101;
    private final int PODCAST_DOWNLOADS_LIST_SEGMENT_ID = 102;

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected int[] getSegmentIds() {
        return new int[]{100, 101, 102};
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected SegmentedRecyclerAdapter.AdapterSegment getAdapterSegment(int id) {
        switch (id) {
            case 100:
                if (this.mHeaderSegment == null) {
                    this.mHeaderSegment = new ManageDownloadsHeaderSegment(getContext());
                }
                return this.mHeaderSegment;
            case 101:
                if (this.mMusicAdapterSegment == null) {
                    this.mMusicAdapterSegment = new ManageDownloadsAdapterSegment(getContext(), getResources().getString(R.string.manage_downloads_music_header), id);
                }
                return this.mMusicAdapterSegment;
            case 102:
                if (this.mPodcastsAdapterSegment == null) {
                    this.mPodcastsAdapterSegment = new ManageDownloadsAdapterSegment(getContext(), getResources().getString(R.string.manage_downloads_podcasts_header), id);
                }
                return this.mPodcastsAdapterSegment;
            default:
                return null;
        }
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected String[] getAdapterProjection(int id) {
        if (id == 101 || id == 102) {
            return QUERY_PROJECTION;
        }
        return null;
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected MediaList getAdapterMediaList(int id) {
        return null;
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected boolean isAdapterAsync(int id) {
        return false;
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected Loader<Cursor> createLoaderForNonMediaListAdapter(int id, String[] projection) {
        switch (id) {
            case 100:
                StringBuilder sb = new StringBuilder(30);
                sb.append("Invalid loader id: ");
                sb.append(id);
                throw new IllegalArgumentException(sb.toString());
            case 101:
                return new CursorLoader(getActivity(), DownloadedContainerContract.MUSIC_DOWNLOAD_QUEUE_CONTENT_URI, projection, null, null, null);
            case 102:
                return new CursorLoader(getActivity(), DownloadedContainerContract.PODCAST_DOWNLOAD_QUEUE_CONTENT_URI, projection, null, null, null);
            default:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append("Unexpected loader id=");
                sb2.append(id);
                throw new IllegalStateException(sb2.toString());
        }
    }

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        injectDependencies();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.BaseFragment
    public void injectDependencies() {
        super.injectDependencies();
        if (this.mAccessibilityManager == null) {
            this.mAccessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment, android.support.v4.app.LoaderManager.LoaderCallbacks
    public void onLoadFinished(Loader<Cursor> cursorLoader, Cursor cursor) {
        super.onLoadFinished(cursorLoader, cursor);
        updateStorageUsageView();
        updateHeaderButton();
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    protected boolean hasPhll() {
        return true;
    }

    @Override // android.support.v4.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater inflater) {
        if (showMenuInActionBar()) {
            inflater.inflate(R.menu.download_fragment, menu);
            updatePauseDownloadsMenuItem(menu.findItem(R.id.manage_download));
        }
    }

    @Override // android.support.v4.app.Fragment
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.manage_download) {
            handlePauseResumeToggle();
            updatePauseDownloadsMenuItem(item);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void updatePauseDownloadsMenuItem(MenuItem item) {
        if (getPreferences().isKeepOnDownloadingPaused()) {
            item.setTitle(R.string.resume_download_all_caps);
            item.setIcon(R.drawable.ic_resume_on_actionbar);
            return;
        }
        item.setTitle(R.string.pause_download_all_caps);
        item.setIcon(R.drawable.ic_pause_on_actionbar);
    }

    /* loaded from: classes2.dex */
    private class ManageDownloadsHeaderSegment extends SegmentedRecyclerAdapter.BaseAdapterSegment {
        public ManageDownloadsHeaderSegment(Context context) {
            super(context);
            sendChangeNotifications(1);
        }

        @Override // com.google.android.music.ui.common.SegmentedRecyclerAdapter.AdapterSegment
        public int getItemViewType(int position) {
            return 2010;
        }

        @Override // com.google.android.music.ui.common.SegmentedRecyclerAdapter.AdapterSegment
        public void bind(RecyclerView.ViewHolder holder, int position) {
            View view = ((GenericAnimatedViewHolder) holder).itemView;
            ManageDownloadsFragment.this.mStorageUsageView = (StorageUsageView) view.findViewById(R.id.storage_usage_view);
            ManageDownloadsFragment.this.updateStorageUsageView();
            ManageDownloadsFragment.this.mDownloadButton = (Button) view.findViewById(R.id.pause_resume_button);
            ManageDownloadsFragment.this.mDownloadButton.setOnClickListener(new onDownloadButtonClickListener());
            ManageDownloadsFragment.this.updateHeaderButton();
        }

        @Override // com.google.android.music.ui.common.SegmentedRecyclerAdapter.AdapterSegment
        public int getSegmentId() {
            return 100;
        }

        /* loaded from: classes2.dex */
        final class onDownloadButtonClickListener implements View.OnClickListener {
            onDownloadButtonClickListener() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                int i;
                ManageDownloadsFragment.this.handlePauseResumeToggle();
                ManageDownloadsFragment.this.updateHeaderButton();
                Resources resources = ManageDownloadsFragment.this.getResources();
                if (ManageDownloadsFragment.this.getPreferences().isKeepOnDownloadingPaused()) {
                    i = R.string.accessibility_download_paused;
                } else {
                    i = R.string.accessibility_download_resumed;
                }
                AccessibilityUtils.announceTextForAccessibility(ManageDownloadsFragment.this.mAccessibilityManager, view, resources.getString(i), ManageDownloadsFragment.class.getName(), ManageDownloadsFragment.this.getActivity().getPackageName());
            }
        }
    }

    public void updateStorageUsageView() {
        if (this.mStorageUsageView == null) {
            return;
        }
        MusicUtils.runAsyncWithCallback(new AsyncRunner() { // from class: com.google.android.music.ui.settings.ManageDownloadsFragment.1
            private volatile long mFreeBytes;
            private volatile long mMusicBytes;
            private volatile long mNotDownloaded = 0;
            private volatile long mOtherBytes;

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void backgroundTask() {
                ICacheManager cacheManager = UIStateManager.getInstance().getCacheManager();
                if (cacheManager != null) {
                    try {
                        StorageSizes storageSizes = cacheManager.getStorageSizes();
                        long totalBytes = storageSizes.getTotalBytes();
                        this.mFreeBytes = Math.min(storageSizes.getFreeBytes(), totalBytes);
                        this.mMusicBytes = Math.min(storageSizes.getMusicBytes(), totalBytes - this.mFreeBytes);
                        this.mOtherBytes = (totalBytes - this.mMusicBytes) - this.mFreeBytes;
                        this.mNotDownloaded = storageSizes.getNotDownloadedBytes();
                        if (ManageDownloadsFragment.LOGV) {
                            long j = this.mOtherBytes;
                            long j2 = this.mMusicBytes;
                            long j3 = this.mFreeBytes;
                            StringBuilder sb = new StringBuilder(82);
                            sb.append("other: ");
                            sb.append(j);
                            sb.append(" music: ");
                            sb.append(j2);
                            sb.append(" free: ");
                            sb.append(j3);
                            Log.d("ManageDownloads", sb.toString());
                        }
                    } catch (RemoteException e) {
                        String valueOf = String.valueOf(e.getMessage());
                        Log.w("ManageDownloads", valueOf.length() != 0 ? "Failed to get cache sizes: ".concat(valueOf) : new String("Failed to get cache sizes: "));
                    }
                }
            }

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void taskCompleted() {
                if (MusicUtils.isContextValid(ManageDownloadsFragment.this.getContext())) {
                    if (ManageDownloadsFragment.this.showMenuInActionBar()) {
                        ManageDownloadsFragment.this.mDownloadButton.setVisibility(8);
                    } else if (this.mNotDownloaded == 0) {
                        ManageDownloadsFragment.this.mDownloadButton.setVisibility(8);
                    } else {
                        ManageDownloadsFragment.this.mDownloadButton.setVisibility(0);
                    }
                    ManageDownloadsFragment.this.mStorageUsageView.setOtherBytes(this.mOtherBytes);
                    ManageDownloadsFragment.this.mStorageUsageView.setMusicBytes(this.mMusicBytes);
                    ManageDownloadsFragment.this.mStorageUsageView.setFreeBytes(this.mFreeBytes);
                }
            }
        });
    }

    public void updateHeaderButton() {
        if (this.mDownloadButton == null) {
            return;
        }
        if (getPreferences().isKeepOnDownloadingPaused()) {
            this.mDownloadButton.setText(R.string.resume_download);
        } else {
            this.mDownloadButton.setText(R.string.pause_download);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handlePauseResumeToggle() {
        getPreferences().setKeepOnDownloadPaused(!getPreferences().isKeepOnDownloadingPaused());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean showMenuInActionBar() {
        return getPreferences().isTabletMusicExperience();
    }

    /* loaded from: classes2.dex */
    private class ManageDownloadsAdapterSegment extends MediaListRecyclerAdapter {
        private final long REMOVAL_DELAY_MS;
        private List<Document> mListBackingData;
        private LinkedHashSet<Document> mProcessedData;
        private final int mSegmentId;

        public ManageDownloadsAdapterSegment(Context context, String title, int segmentId) {
            super(context, title, null, null);
            this.REMOVAL_DELAY_MS = TimeUnit.SECONDS.toMillis(3L);
            this.mProcessedData = new LinkedHashSet<>();
            this.mListBackingData = new ArrayList();
            this.mSegmentId = segmentId;
        }

        @Override // com.google.android.music.ui.common.MediaListRecyclerAdapter
        protected Document getDocument(Cursor cursor, int position) {
            return this.mListBackingData.get(position);
        }

        @Override // com.google.android.music.ui.common.MediaListRecyclerAdapter
        protected int getAdapterViewType() {
            return 113;
        }

        @Override // com.google.android.music.ui.common.SegmentedRecyclerAdapter.AdapterSegment
        public int getSegmentId() {
            return this.mSegmentId;
        }

        @Override // com.google.android.music.ui.common.MediaListRecyclerAdapter
        public void swapCursor(Cursor newCursor) {
            if (newCursor == null) {
                super.swapCursor(null);
            }
            LinkedHashSet<Document> loadFromCursor = loadFromCursor(newCursor);
            if (this.mProcessedData.isEmpty()) {
                this.mProcessedData = loadFromCursor;
                ArrayList arrayList = new ArrayList(this.mProcessedData);
                this.mListBackingData = arrayList;
                super.swapCursor(generateFakeCursorForDocuments(arrayList));
            } else if (!this.mProcessedData.equals(loadFromCursor)) {
                LinkedHashSet linkedHashSet = (LinkedHashSet) loadFromCursor.clone();
                linkedHashSet.removeAll(this.mProcessedData);
                final LinkedHashSet linkedHashSet2 = (LinkedHashSet) this.mProcessedData.clone();
                linkedHashSet2.removeAll(loadFromCursor);
                if (!linkedHashSet2.isEmpty()) {
                    MusicUtils.runDelayedOnUiThread(new Runnable() { // from class: com.google.android.music.ui.settings.ManageDownloadsFragment.ManageDownloadsAdapterSegment.1
                        @Override // java.lang.Runnable
                        public void run() {
                            ManageDownloadsAdapterSegment.this.mProcessedData.removeAll(linkedHashSet2);
                            ManageDownloadsAdapterSegment.this.mListBackingData = new ArrayList(ManageDownloadsAdapterSegment.this.mProcessedData);
                            ManageDownloadsAdapterSegment manageDownloadsAdapterSegment = ManageDownloadsAdapterSegment.this;
                            ManageDownloadsAdapterSegment.super.swapCursor(manageDownloadsAdapterSegment.generateFakeCursorForDocuments(manageDownloadsAdapterSegment.mListBackingData));
                        }
                    }, ManageDownloadsFragment.this.getActivity(), this.REMOVAL_DELAY_MS);
                }
                if (!linkedHashSet.isEmpty()) {
                    this.mProcessedData.addAll(linkedHashSet);
                    ArrayList arrayList2 = new ArrayList(this.mProcessedData);
                    this.mListBackingData = arrayList2;
                    super.swapCursor(generateFakeCursorForDocuments(arrayList2));
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Cursor generateFakeCursorForDocuments(List<Document> docList) {
            MatrixCursor matrixCursor = new MatrixCursor(new String[]{"_id"});
            for (Document document : docList) {
                matrixCursor.addRow(ImmutableList.of(Long.valueOf(document.getId())));
            }
            return matrixCursor;
        }

        private LinkedHashSet<Document> loadFromCursor(Cursor c) {
            long j;
            String str;
            String string;
            int i;
            LinkedHashSet<Document> linkedHashSet = new LinkedHashSet<>();
            if (c == null) {
                return linkedHashSet;
            }
            ColumnIndexableCursor maybeWrapCursor = ColumnIndexableCursor.maybeWrapCursor(c);
            c.moveToPosition(-1);
            while (c.moveToNext()) {
                int i2 = maybeWrapCursor.getInt("container_type");
                long j2 = maybeWrapCursor.getLong("_id");
                String string2 = maybeWrapCursor.getString("title", (String) null);
                int i3 = maybeWrapCursor.getInt("subtype", RecyclerView.UNDEFINED_DURATION);
                String string3 = maybeWrapCursor.getString("artUrls", (String) null);
                if (maybeWrapCursor.isNull("containerSizeBytes")) {
                    j = j2;
                    str = null;
                } else {
                    j = j2;
                    Pair<String, String> readableFileSize = IOUtils.readableFileSize(maybeWrapCursor.getLong("containerSizeBytes"), IOUtils.getSizeUnitStrings(ManageDownloadsFragment.this.getActivity()));
                    str = ManageDownloadsFragment.this.getString(R.string.space_formatting, readableFileSize.first, readableFileSize.second);
                }
                String string4 = maybeWrapCursor.getString("remoteId", (String) null);
                if (i2 == 1) {
                    string = maybeWrapCursor.getString("subtitle", (String) null);
                } else if (i2 == 2 || i2 == 3) {
                    string = ManageDownloadsFragment.this.getActivity().getResources().getString(R.string.download_type_playlist);
                } else if (i2 != 4) {
                    string = i2 != 5 ? null : maybeWrapCursor.getString("subtitle", (String) null);
                } else {
                    Resources resources = ManageDownloadsFragment.this.getActivity().getResources();
                    if (ManageDownloadsFragment.this.getPreferences().displayRadioAsInstantMix()) {
                        i = R.string.download_type_instant_mix;
                    } else {
                        i = R.string.download_type_radio;
                    }
                    string = resources.getString(i);
                }
                if (!TextUtils.isEmpty(string)) {
                    str = ManageDownloadsFragment.this.getResources().getString(R.string.manage_downloads_entry_subtitle, str, string);
                }
                linkedHashSet.add(createDocumentForDownloadedItem(j, i3, string2, str, i2, string3, string4));
            }
            return linkedHashSet;
        }

        private Document createDocumentForDownloadedItem(long id, int listType, String title, String subtitle, int containerType, String artUrls, String remoteId) {
            Document document = new Document();
            document.setId(id);
            document.setTitle(title);
            document.setSubTitle(subtitle);
            if (containerType == 1) {
                document.setType(Document.Type.ALBUM);
                document.setAlbumId(id);
                document.setAlbumName(title);
                document.setArtistName(subtitle);
            } else if (containerType == 4) {
                document.setType(Document.Type.RADIO);
                document.setRadioRemoteId(remoteId);
                document.setArtUrl(artUrls);
            } else if (containerType == 5) {
                document.setType(Document.Type.PODCAST_EPISODE);
                document.setPodcastEpisodeId(remoteId);
                document.setTitle(title);
                document.setArtUrl(artUrls);
            } else {
                document.setType(Document.Type.PLAYLIST);
                document.setPlaylistName(title);
                if (containerType == 3) {
                    document.setPlaylistType(100);
                } else {
                    document.setPlaylistType(listType);
                }
            }
            return document;
        }
    }
}
