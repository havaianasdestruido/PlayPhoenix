package com.google.android.music.sync.google;

import android.accounts.Account;
import android.accounts.AuthenticatorException;
import android.content.ContentValues;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.music.Factory;
import com.google.android.music.api.PublicContentProviderConstants;
import com.google.android.music.firebase.appindex.AppIndex;
import com.google.android.music.store.DataNotFoundException;
import com.google.android.music.store.DatabaseWrapper;
import com.google.android.music.store.InvalidDataException;
import com.google.android.music.store.MusicFile;
import com.google.android.music.store.PlayList;
import com.google.android.music.store.PlayListDatabaseRepository;
import com.google.android.music.store.RadioStation;
import com.google.android.music.store.Store;
import com.google.android.music.sync.api.BadRequestException;
import com.google.android.music.sync.api.ConflictException;
import com.google.android.music.sync.api.ForbiddenException;
import com.google.android.music.sync.api.MusicApiClient;
import com.google.android.music.sync.api.NotModifiedException;
import com.google.android.music.sync.api.ResourceNotFoundException;
import com.google.android.music.sync.api.ServiceUnavailableException;
import com.google.android.music.sync.common.AbstractSyncAdapter;
import com.google.android.music.sync.common.ConflictDetectedException;
import com.google.android.music.sync.common.HardSyncException;
import com.google.android.music.sync.common.QueueableSyncEntity;
import com.google.android.music.sync.common.SoftSyncException;
import com.google.android.music.sync.common.SyncHttpException;
import com.google.android.music.sync.common.UpstreamSender;
import com.google.android.music.sync.google.MusicDownstreamMerger;
import com.google.android.music.sync.google.model.BatchMutateResponse;
import com.google.android.music.sync.google.model.MusicQueueableSyncEntity;
import com.google.android.music.sync.google.model.SyncableBlacklistItem;
import com.google.android.music.sync.google.model.SyncablePlaylist;
import com.google.android.music.sync.google.model.SyncablePlaylistEntry;
import com.google.android.music.sync.google.model.SyncablePodcastSeries;
import com.google.android.music.sync.google.model.SyncableRadioStation;
import com.google.android.music.sync.google.model.Track;
import com.google.android.music.sync.google.model.TrackTombstone;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.IOUtils;
import com.google.common.base.Optional;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* loaded from: classes2.dex */
public class MusicUpstreamSender extends UpstreamSender {
    private final Account mAccount;
    private final int mAccountHash;
    private AppIndex mAppIndex;
    private final MusicApiClient mClient;
    private final Context mContext;
    private final PlayListDatabaseRepository mPlayListDatabaseRepository;
    private final Map<String, Object> mProtocolState;
    private final Store mStore;
    private final String mTag;
    private final boolean mUseVerboseLogging;
    private final ContentValues mValues;

    public MusicUpstreamSender(AbstractSyncAdapter.UpstreamQueue queue, int upstreamPageSize, Context context, Map<String, Object> protocolState, String logTag, MusicApiClient client, AppIndex appIndex) {
        super(queue, upstreamPageSize, logTag);
        this.mTag = logTag;
        this.mAppIndex = appIndex;
        this.mUseVerboseLogging = DebugUtils.isLoggable(DebugUtils.MusicTag.SYNC);
        this.mContext = context;
        this.mStore = Store.getInstance(context);
        this.mClient = client;
        this.mValues = new ContentValues();
        this.mProtocolState = protocolState;
        this.mAccount = (Account) Account.class.cast(protocolState.get(PublicContentProviderConstants.Account.PATH));
        this.mAccountHash = ((Integer) Integer.class.cast(protocolState.get("remote_account"))).intValue();
        this.mPlayListDatabaseRepository = new PlayListDatabaseRepository(context);
    }

    @Override // com.google.android.music.sync.common.UpstreamSender
    protected void processUpstreamEntityBlock(List<QueueableSyncEntity> block) throws AuthenticatorException, ServiceUnavailableException, HardSyncException, SoftSyncException, ConflictDetectedException {
        ListPartitioner listPartitioner = new ListPartitioner();
        listPartitioner.addPartitioningClass(SyncablePlaylist.class);
        listPartitioner.addPartitioningClass(SyncablePlaylistEntry.class);
        listPartitioner.addPartitioningClass(Track.class);
        listPartitioner.addPartitioningClass(TrackTombstone.class);
        listPartitioner.addPartitioningClass(SyncableRadioStation.class);
        listPartitioner.addPartitioningClass(SyncableBlacklistItem.class);
        listPartitioner.addPartitioningClass(SyncablePodcastSeries.class);
        try {
            int i = 0;
            for (List list : (Iterable<List>) (Iterable) (listPartitioner.partition(block))) {
                if (((QueueableSyncEntity) list.get(0)) instanceof SyncableBlacklistItem) {
                    try {
                        handleMutations((List) List.class.cast(list));
                    } catch (Exception e) {
                        Log.e(this.mTag, "Exception when sending blacklist items", e);
                    }
                } else {
                    try {
                        handleMutations((List) List.class.cast(list));
                    } catch (ConflictException e2) {
                        i += e2.getConflictCount();
                    }
                }
            }
            if (i != 0) {
                ConflictDetectedException conflictDetectedException = new ConflictDetectedException();
                conflictDetectedException.setConflictCount(i);
                throw conflictDetectedException;
            }
        } catch (IllegalArgumentException e3) {
            Log.wtf(this.mTag, "Unable to partition the client changes into syncable entities:", e3);
            throw new HardSyncException(e3);
        }
    }

    private BatchMutateResponse.MutateResponse.ResponseCode mapStringResponseCodeToEnum(String s) throws HardSyncException {
        BatchMutateResponse.MutateResponse.ResponseCode[] values;
        for (BatchMutateResponse.MutateResponse.ResponseCode responseCode : BatchMutateResponse.MutateResponse.ResponseCode.values()) {
            if (responseCode.name().equals(s)) {
                return responseCode;
            }
        }
        StringBuilder sb = new StringBuilder(String.valueOf(s).length() + 73);
        sb.append("Unable to map a batch-mutate response code string ");
        sb.append(s);
        sb.append(" to a known enum value!");
        throw new HardSyncException(sb.toString());
    }

    private void cleanupBatchMutations(List<? extends MusicQueueableSyncEntity> subBlock, List<BatchMutateResponse.MutateResponse> batchMutateResponse) throws ConflictException, HardSyncException, SoftSyncException, ServiceUnavailableException, AuthenticatorException {
        String sb;
        DatabaseWrapper beginWriteTxn = this.mStore.beginWriteTxn();
        try {
            int size = subBlock.size();
            if (size > batchMutateResponse.size()) {
                int size2 = batchMutateResponse.size();
                StringBuilder sb2 = new StringBuilder(109);
                sb2.append("A batch mutate response to the server contained ");
                sb2.append(size);
                sb2.append(" mutations, but ");
                sb2.append(size2);
                sb2.append(" results were returned.");
                throw new HardSyncException(sb2.toString());
            }
            int i = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                MusicQueueableSyncEntity musicQueueableSyncEntity = subBlock.get(i3);
                BatchMutateResponse.MutateResponse mutateResponse = batchMutateResponse.get(i3);
                int i4 = AnonymousClass1.$SwitchMap$com$google$android$music$sync$google$model$BatchMutateResponse$MutateResponse$ResponseCode[mapStringResponseCodeToEnum(mutateResponse.mResponseCode).ordinal()];
                if (i4 == 1) {
                    i2++;
                } else if (i4 != 2) {
                    if (i4 == 3) {
                        i++;
                        if (musicQueueableSyncEntity.isInsert()) {
                            deleteMutatedRow(musicQueueableSyncEntity, beginWriteTxn);
                        } else if (musicQueueableSyncEntity.isUpdate()) {
                            Log.e(this.mTag, "TOO_MANY_ITEMS response code returned for an update. Likely a server side error.");
                            cleanupMutation(musicQueueableSyncEntity, beginWriteTxn);
                        } else if (musicQueueableSyncEntity.isDeleted()) {
                            Log.e(this.mTag, "TOO_MANY_ITEMS response code returned for a delete. Likely a server side error.");
                            deleteMutatedRow(musicQueueableSyncEntity, beginWriteTxn);
                        }
                    } else if (i4 == 4) {
                        if (this.mUseVerboseLogging) {
                            Log.v(this.mTag, "Upstream sender received invalid request on item in batch mutate.  Restoring from server.");
                        }
                        if (!musicQueueableSyncEntity.isInsert() && !TextUtils.isEmpty(musicQueueableSyncEntity.getRemoteId())) {
                            restoreItemFromServer(musicQueueableSyncEntity);
                        }
                        deleteMutatedRow(musicQueueableSyncEntity, beginWriteTxn);
                    }
                    beginWriteTxn.yieldIfContendedSafely();
                }
                if (musicQueueableSyncEntity.isInsert()) {
                    if (mutateResponse.mId == null) {
                        Log.e(this.mTag, "Insert response from server with null id.  Removing.");
                        deleteMutatedRow(musicQueueableSyncEntity, beginWriteTxn);
                    } else {
                        musicQueueableSyncEntity.setRemoteId(mutateResponse.mId);
                        cleanupInsert(musicQueueableSyncEntity, beginWriteTxn);
                    }
                } else if (musicQueueableSyncEntity.isUpdate()) {
                    cleanupUpdate(musicQueueableSyncEntity, beginWriteTxn);
                } else if (musicQueueableSyncEntity.isDeleted()) {
                    cleanupDelete(musicQueueableSyncEntity, beginWriteTxn);
                }
                beginWriteTxn.yieldIfContendedSafely();
            }
            this.mStore.endWriteTxn(beginWriteTxn, true);
            if (i > 0) {
                String str = this.mTag;
                if (i == 1) {
                    sb = "1 entry";
                } else {
                    StringBuilder sb3 = new StringBuilder(19);
                    sb3.append(i);
                    sb3.append(" entries");
                    sb = sb3.toString();
                }
                Log.w(str, String.valueOf(sb).concat(" rejected due to the constituent entity being too large."));
            }
            if (i2 != 0) {
                ConflictException conflictException = new ConflictException();
                conflictException.setConflictCount(i2);
                throw conflictException;
            }
        } catch (Throwable th) {
            this.mStore.endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.sync.google.MusicUpstreamSender$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$sync$google$model$BatchMutateResponse$MutateResponse$ResponseCode;

        static {
            int[] iArr = new int[BatchMutateResponse.MutateResponse.ResponseCode.values().length];
            $SwitchMap$com$google$android$music$sync$google$model$BatchMutateResponse$MutateResponse$ResponseCode = iArr;
            try {
                iArr[BatchMutateResponse.MutateResponse.ResponseCode.CONFLICT.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$sync$google$model$BatchMutateResponse$MutateResponse$ResponseCode[BatchMutateResponse.MutateResponse.ResponseCode.OK.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$sync$google$model$BatchMutateResponse$MutateResponse$ResponseCode[BatchMutateResponse.MutateResponse.ResponseCode.TOO_MANY_ITEMS.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$android$music$sync$google$model$BatchMutateResponse$MutateResponse$ResponseCode[BatchMutateResponse.MutateResponse.ResponseCode.INVALID_REQUEST.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
        }
    }

    private void deleteMutatedRow(MusicQueueableSyncEntity mutation, DatabaseWrapper db) {
        if (mutation.isDeleted()) {
            cleanupDelete(mutation, db);
            return;
        }
        long localId = mutation.getLocalId();
        if (mutation instanceof SyncablePlaylist) {
            this.mPlayListDatabaseRepository.deleteById(db, localId);
        } else if (mutation instanceof SyncablePlaylistEntry) {
            PlayListDatabaseRepository.Item.deleteById(db, localId);
        } else if (mutation instanceof Track) {
            this.mAppIndex.deleteTrack(localId);
            MusicFile.deleteByLocalId(this.mContext, localId);
        } else {
            Log.e(this.mTag, "Attempting to undo a mutation of unknown type.");
        }
    }

    private void cleanupMutation(MusicQueueableSyncEntity mutation, DatabaseWrapper db) {
        if (mutation.isDeleted()) {
            cleanupDelete(mutation, db);
        } else if (mutation.isUpdate()) {
            cleanupUpdate(mutation, db);
        } else {
            cleanupInsert(mutation, db);
        }
    }

    private void cleanupInsert(MusicQueueableSyncEntity mutation, DatabaseWrapper db) {
        this.mValues.clear();
        String str = null;
        String str2 = "Id";
        if (mutation instanceof SyncablePlaylist) {
            this.mValues.put("_sync_dirty", (Integer) 0);
            this.mValues.put("SourceId", mutation.getRemoteId());
            this.mValues.put("SourceAccount", Integer.valueOf(this.mAccountHash));
            str = "LISTS";
        } else if (mutation instanceof SyncablePlaylistEntry) {
            this.mValues.put("_sync_dirty", (Integer) 0);
            this.mValues.put("SourceId", mutation.getRemoteId());
            this.mValues.put("SourceAccount", Integer.valueOf(this.mAccountHash));
            str = "LISTITEMS";
        } else if (mutation instanceof Track) {
            this.mValues.put("_sync_dirty", (Integer) 0);
            this.mValues.put("SourceId", mutation.getRemoteId());
            this.mValues.put("SourceType", (Integer) 2);
            this.mValues.put("SourceAccount", Integer.valueOf(this.mAccountHash));
            str = "MUSIC";
        } else if (mutation instanceof SyncableRadioStation) {
            this.mValues.put("_sync_dirty", (Integer) 0);
            this.mValues.put("SourceId", mutation.getRemoteId());
            this.mValues.put("SourceAccount", Integer.valueOf(this.mAccountHash));
            str = "RADIO_STATIONS";
        } else if (mutation instanceof SyncableBlacklistItem) {
            this.mValues.put("_sync_dirty", (Integer) 0);
            this.mValues.put("SourceId", mutation.getRemoteId());
            this.mValues.put("SourceAccount", Integer.valueOf(this.mAccountHash));
            str = "MAINSTAGE_BLACKLIST";
        } else {
            str2 = null;
        }
        if (this.mUseVerboseLogging) {
            Log.v(this.mTag, "Upstream sender: Undirtying inserted entity.");
        }
        db.update(str, this.mValues, String.valueOf(str2).concat("=?"), new String[]{Long.toString(mutation.getLocalId())});
    }

    private void cleanupUpdate(MusicQueueableSyncEntity mutation, DatabaseWrapper db) {
        String str = null;
        String str2 = "Id";
        if (mutation instanceof SyncablePlaylist) {
            str = "LISTS";
        } else if (mutation instanceof SyncablePlaylistEntry) {
            str = "LISTITEMS";
        } else if (mutation instanceof Track) {
            str = "MUSIC";
        } else if (mutation instanceof SyncableRadioStation) {
            str = "RADIO_STATIONS";
        } else if (!(mutation instanceof SyncablePodcastSeries)) {
            str2 = null;
        } else {
            str = "PODCAST_SERIES";
        }
        if (this.mUseVerboseLogging) {
            Log.v(this.mTag, "Upstream sender: Undirtying updated entity.");
        }
        this.mValues.clear();
        this.mValues.put("_sync_dirty", (Integer) 0);
        db.update(str, this.mValues, String.valueOf(str2).concat("=?"), new String[]{Long.toString(mutation.getLocalId())});
    }

    private void cleanupDelete(MusicQueueableSyncEntity mutation, DatabaseWrapper db) {
        String str = null;
        String str2 = "Id";
        if (mutation instanceof SyncablePlaylist) {
            str = "LIST_TOMBSTONES";
        } else if (mutation instanceof SyncablePlaylistEntry) {
            str = "LISTITEM_TOMBSTONES";
        } else if (mutation instanceof TrackTombstone) {
            str = "MUSIC_TOMBSTONES";
        } else if (!(mutation instanceof SyncableRadioStation)) {
            str2 = null;
        } else {
            str = "RADIO_STATION_TOMBSTONES";
        }
        if (this.mUseVerboseLogging) {
            Log.v(this.mTag, "Upstream sender: Removing playlist entity.");
        }
        db.delete(str, String.valueOf(str2).concat("=?"), new String[]{Long.toString(mutation.getLocalId())});
    }

    private void validateEntryParentsAndRemoteTrackIds(List<? extends MusicQueueableSyncEntity> subBlock) {
        if (!(subBlock.get(0) instanceof SyncablePlaylistEntry)) {
            return;
        }
        LinkedList linkedList = null;
        int size = subBlock.size();
        for (int i = 0; i < size; i++) {
            SyncablePlaylistEntry syncablePlaylistEntry = (SyncablePlaylistEntry) SyncablePlaylistEntry.class.cast(subBlock.get(i));
            if (syncablePlaylistEntry.mRemotePlaylistId == null) {
                if (!fillInRemoteIdOfParentPlaylist(syncablePlaylistEntry)) {
                    if (linkedList == null) {
                        linkedList = new LinkedList();
                    }
                    linkedList.add(Integer.valueOf(i));
                }
                if (!fillInRemoteIdForTrack(syncablePlaylistEntry)) {
                    if (linkedList == null) {
                        linkedList = new LinkedList();
                    }
                    linkedList.add(Integer.valueOf(i));
                }
            }
        }
        if (linkedList != null) {
            ListIterator listIterator = linkedList.listIterator();
            while (listIterator.hasPrevious()) {
                Integer num = (Integer) listIterator.previous();
                if (num != null) {
                    subBlock.remove(num.intValue());
                }
            }
        }
    }

    private void handleMutations(List<? extends MusicQueueableSyncEntity> subBlock) throws AuthenticatorException, HardSyncException, ConflictException, SoftSyncException, ServiceUnavailableException {
        validateEntryParentsAndRemoteTrackIds(subBlock);
        int i = 0;
        boolean z = true;
        List<BatchMutateResponse.MutateResponse> list = null;
        try {
            list = this.mClient.mutateItems(this.mAccount, subBlock);
            z = false;
        } catch (InvalidDataException e) {
            Log.w(this.mTag, "At least one record was found with invalid data while handling a batched mutations.");
        } catch (BadRequestException e2) {
            Log.e(this.mTag, "Bad-request returned while handling batched mutations.", e2);
        } catch (ForbiddenException e3) {
            Log.e(this.mTag, "Forbidden returned while handling batched mutations.", e3);
        } catch (ResourceNotFoundException e4) {
            Log.e(this.mTag, "Not-found returned while handling batched mutations.", e4);
        } catch (SyncHttpException e5) {
            int statusCode = e5.getStatusCode();
            StringBuilder sb = new StringBuilder(52);
            sb.append("Http code ");
            sb.append(statusCode);
            sb.append(" on handling batched mutations.");
            throw new HardSyncException(sb.toString(), e5);
        } catch (IOException e6) {
            throw new SoftSyncException("IO error on handing batched mutations.", e6);
        }
        if (!z) {
            cleanupBatchMutations(subBlock, list);
            return;
        }
        if (this.mUseVerboseLogging) {
            Log.v(this.mTag, "Handling entity mutations individually due to one or more errors.");
        }
        for (MusicQueueableSyncEntity musicQueueableSyncEntity : subBlock) {
            try {
                if (musicQueueableSyncEntity instanceof SyncablePlaylist) {
                    SyncablePlaylist syncablePlaylist = (SyncablePlaylist) SyncablePlaylist.class.cast(musicQueueableSyncEntity);
                    if (syncablePlaylist.mIsDeleted) {
                        handleDeletePlaylist(syncablePlaylist);
                    } else if (syncablePlaylist.mRemoteId != null) {
                        handleUpdatePlaylist(syncablePlaylist);
                    } else {
                        handleInsertPlaylist(syncablePlaylist);
                    }
                } else if (musicQueueableSyncEntity instanceof SyncablePlaylistEntry) {
                    SyncablePlaylistEntry syncablePlaylistEntry = (SyncablePlaylistEntry) SyncablePlaylistEntry.class.cast(musicQueueableSyncEntity);
                    if (syncablePlaylistEntry.mIsDeleted) {
                        handleDeleteEntry(syncablePlaylistEntry);
                    } else if (syncablePlaylistEntry.mRemoteId != null) {
                        handleUpdateEntry(syncablePlaylistEntry);
                    } else {
                        handleInsertEntry(syncablePlaylistEntry);
                    }
                } else if (musicQueueableSyncEntity instanceof Track) {
                    Track track = (Track) Track.class.cast(musicQueueableSyncEntity);
                    if (track.isInsert()) {
                        handleInsertTrack(track);
                    } else {
                        handleUpdateTrack(track);
                    }
                } else if (musicQueueableSyncEntity instanceof TrackTombstone) {
                    handleDeleteTrack((TrackTombstone) TrackTombstone.class.cast(musicQueueableSyncEntity));
                } else if (musicQueueableSyncEntity instanceof SyncableRadioStation) {
                    SyncableRadioStation syncableRadioStation = (SyncableRadioStation) SyncableRadioStation.class.cast(musicQueueableSyncEntity);
                    if (syncableRadioStation.mIsDeleted) {
                        handleDeleteRadioStation(syncableRadioStation);
                    } else if (syncableRadioStation.mRemoteId != null) {
                        handleUpdateRadioStation(syncableRadioStation);
                    } else {
                        handleInsertRadioStation(syncableRadioStation);
                    }
                } else if (musicQueueableSyncEntity instanceof SyncableBlacklistItem) {
                    handleInsertBlacklistItem((SyncableBlacklistItem) SyncableBlacklistItem.class.cast(musicQueueableSyncEntity));
                } else if (musicQueueableSyncEntity instanceof SyncablePodcastSeries) {
                    handleUpdatePodcastSeries((SyncablePodcastSeries) SyncablePodcastSeries.class.cast(musicQueueableSyncEntity));
                }
            } catch (ConflictException e7) {
                i += e7.getConflictCount();
            }
        }
        if (i > 0) {
            StringBuilder sb2 = new StringBuilder(58);
            sb2.append(i);
            sb2.append(" conflicts detected during individual mutations");
            ConflictException conflictException = new ConflictException(sb2.toString());
            conflictException.setConflictCount(i);
            throw new ConflictException(conflictException);
        }
    }

    private void handleDeleteRadioStation(SyncableRadioStation radioStation) throws ServiceUnavailableException, AuthenticatorException, HardSyncException, SoftSyncException, ConflictException {
        if (this.mUseVerboseLogging) {
            Log.v(this.mTag, "Upstream sender: Sending deleted radio station to cloud.");
        }
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(radioStation);
            for (BatchMutateResponse.MutateResponse mutateResponse : (Iterable<BatchMutateResponse.MutateResponse>) (Iterable) (this.mClient.mutateItems(this.mAccount, arrayList))) {
                mutateResponse.throwExceptionFromResponseCode();
            }
        } catch (InvalidDataException e) {
            Log.e(this.mTag, "Invalid data on radio station delete.  Skipping item.", e);
        } catch (BadRequestException e2) {
            Log.w(this.mTag, "Server returned a bad request (400) error code for a radio station delete.  Ignoring.");
        } catch (ForbiddenException e3) {
            Log.w(this.mTag, "Server returned a forbidden (401) error code for a radio station delete.  Ignoring.");
        } catch (ResourceNotFoundException e4) {
            Log.w(this.mTag, "Server returned a not found (404) error code for a radio station delete.  Ignoring.");
        } catch (SyncHttpException e5) {
            int statusCode = e5.getStatusCode();
            StringBuilder sb = new StringBuilder(55);
            sb.append("Http code ");
            sb.append(statusCode);
            sb.append(" on upstream radio station delete.");
            throw new HardSyncException(sb.toString(), e5);
        } catch (IOException e6) {
            throw new SoftSyncException("IO error on upstream radio station delete.", e6);
        }
        DatabaseWrapper beginWriteTxn = this.mStore.beginWriteTxn();
        try {
            cleanupDelete(radioStation, beginWriteTxn);
            this.mStore.endWriteTxn(beginWriteTxn, true);
        } catch (Throwable th) {
            this.mStore.endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    private void handleUpdateRadioStation(SyncableRadioStation radioStation) throws ServiceUnavailableException, AuthenticatorException, HardSyncException, SoftSyncException, ConflictException {
        if (this.mUseVerboseLogging) {
            Log.v(this.mTag, "Upstream sender: Sending updated radio station to cloud.");
        }
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(radioStation);
            for (BatchMutateResponse.MutateResponse mutateResponse : (Iterable<BatchMutateResponse.MutateResponse>) (Iterable) (this.mClient.mutateItems(this.mAccount, arrayList))) {
                mutateResponse.throwExceptionFromResponseCode();
            }
        } catch (InvalidDataException e) {
            Log.e(this.mTag, "Invalid data on radio station update.  Skipping item.", e);
        } catch (BadRequestException e2) {
            if (this.mUseVerboseLogging) {
                Log.v(this.mTag, "Upstream sender received 400 on update. Restoring from server.", e2);
            }
            restoreItemFromServer(radioStation);
        } catch (ForbiddenException e3) {
            if (this.mUseVerboseLogging) {
                Log.v(this.mTag, "Upstream sender received 403 on update. Restoring from server.", e3);
            }
            restoreItemFromServer(radioStation);
        } catch (ResourceNotFoundException e4) {
            if (this.mUseVerboseLogging) {
                String str = this.mTag;
                long localId = radioStation.getLocalId();
                StringBuilder sb = new StringBuilder(89);
                sb.append("Upstream sender received 404 on update. Removing local radio station ");
                sb.append(localId);
                Log.v(str, sb.toString(), e4);
            }
            deleteRadioStation(radioStation.getLocalId());
        } catch (SyncHttpException e5) {
            int statusCode = e5.getStatusCode();
            StringBuilder sb2 = new StringBuilder(55);
            sb2.append("Http code ");
            sb2.append(statusCode);
            sb2.append(" on upstream radio station update.");
            throw new HardSyncException(sb2.toString(), e5);
        } catch (IOException e6) {
            throw new SoftSyncException("IO error on upstream radio station update.", e6);
        }
        DatabaseWrapper beginWriteTxn = this.mStore.beginWriteTxn();
        try {
            cleanupUpdate(radioStation, beginWriteTxn);
            this.mStore.endWriteTxn(beginWriteTxn, true);
        } catch (Throwable th) {
            this.mStore.endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    private void handleInsertRadioStation(SyncableRadioStation radioStation) throws ServiceUnavailableException, AuthenticatorException, HardSyncException, SoftSyncException, ConflictException {
        if (this.mUseVerboseLogging) {
            Log.v(this.mTag, "Upstream sender: Sending insert radio station to cloud.");
        }
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(radioStation);
            for (BatchMutateResponse.MutateResponse mutateResponse : (Iterable<BatchMutateResponse.MutateResponse>) (Iterable) (this.mClient.mutateItems(this.mAccount, arrayList))) {
                mutateResponse.throwExceptionFromResponseCode();
            }
        } catch (InvalidDataException e) {
            Log.e(this.mTag, "Invalid data on radio station insert.  Skipping item.", e);
        } catch (BadRequestException e2) {
            if (this.mUseVerboseLogging) {
                Log.v(this.mTag, "Upstream sender received 400 on insert. Removing local radio station ", e2);
            }
            deleteRadioStation(radioStation.getLocalId());
        } catch (ForbiddenException e3) {
            if (this.mUseVerboseLogging) {
                Log.v(this.mTag, "Upstream sender received 403 on insert. Removing local radio station ", e3);
            }
            deleteRadioStation(radioStation.getLocalId());
        } catch (ResourceNotFoundException e4) {
            if (this.mUseVerboseLogging) {
                String str = this.mTag;
                long localId = radioStation.getLocalId();
                StringBuilder sb = new StringBuilder(89);
                sb.append("Upstream sender received 404 on insert. Removing local radio station ");
                sb.append(localId);
                Log.v(str, sb.toString(), e4);
            }
            deleteRadioStation(radioStation.getLocalId());
        } catch (SyncHttpException e5) {
            int statusCode = e5.getStatusCode();
            StringBuilder sb2 = new StringBuilder(84);
            sb2.append("Http code ");
            sb2.append(statusCode);
            sb2.append(" on upstream radio station insert. Removing local radio station");
            throw new HardSyncException(sb2.toString(), e5);
        } catch (IOException e6) {
            throw new SoftSyncException("IO error on upstream radio station insert.", e6);
        }
        DatabaseWrapper beginWriteTxn = this.mStore.beginWriteTxn();
        try {
            cleanupInsert(radioStation, beginWriteTxn);
            this.mStore.endWriteTxn(beginWriteTxn, true);
        } catch (Throwable th) {
            this.mStore.endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    private void handleUpdateTrack(Track track) throws ServiceUnavailableException, AuthenticatorException, HardSyncException, SoftSyncException, ConflictException {
        if (this.mUseVerboseLogging) {
            Log.v(this.mTag, "Upstream sender: Sending updated track to cloud.");
        }
        try {
            this.mClient.mutateItem(this.mAccount, track, MusicApiClient.OpType.UPDATE);
        } catch (InvalidDataException e) {
            Log.e(this.mTag, "Invalid data on track update.  Skipping item.", e);
        } catch (BadRequestException e2) {
            if (this.mUseVerboseLogging) {
                Log.v(this.mTag, "Upstream sender received 400 on update. Restoring from server.", e2);
            }
            if (track.hasLockerId()) {
                restoreItemFromServer(track);
            } else {
                this.mAppIndex.deleteTrack(track.getLocalId());
                MusicFile.deleteByLocalId(this.mContext, track.getLocalId());
            }
        } catch (ForbiddenException e3) {
            if (this.mUseVerboseLogging) {
                Log.v(this.mTag, "Upstream sender received 403 on update. Restoring from server.", e3);
            }
            if (track.hasLockerId()) {
                restoreItemFromServer(track);
            } else {
                this.mAppIndex.deleteTrack(track.getLocalId());
                MusicFile.deleteByLocalId(this.mContext, track.getLocalId());
            }
        } catch (ResourceNotFoundException e4) {
            if (this.mUseVerboseLogging) {
                String str = this.mTag;
                long localId = track.getLocalId();
                StringBuilder sb = new StringBuilder(81);
                sb.append("Upstream sender received 404 on update. Removing local track ");
                sb.append(localId);
                Log.v(str, sb.toString(), e4);
            }
            this.mAppIndex.deleteTrack(track.getLocalId());
            MusicFile.deleteByLocalId(this.mContext, track.getLocalId());
        } catch (SyncHttpException e5) {
            int statusCode = e5.getStatusCode();
            StringBuilder sb2 = new StringBuilder(47);
            sb2.append("Http code ");
            sb2.append(statusCode);
            sb2.append(" on upstream track update.");
            throw new HardSyncException(sb2.toString(), e5);
        } catch (IOException e6) {
            throw new SoftSyncException("IO error on upstream track update.", e6);
        }
        DatabaseWrapper beginWriteTxn = this.mStore.beginWriteTxn();
        try {
            cleanupUpdate(track, beginWriteTxn);
            this.mStore.endWriteTxn(beginWriteTxn, true);
        } catch (Throwable th) {
            this.mStore.endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    private void handleInsertTrack(Track track) throws ServiceUnavailableException, AuthenticatorException, HardSyncException, SoftSyncException, ConflictException {
        if (this.mUseVerboseLogging) {
            Log.v(this.mTag, "Upstream sender: Sending insert track to cloud.");
        }
        try {
            this.mClient.mutateItem(this.mAccount, track, MusicApiClient.OpType.INSERT);
        } catch (InvalidDataException e) {
            Log.e(this.mTag, "Invalid data on track insert.  Skipping item.", e);
        } catch (BadRequestException e2) {
            if (this.mUseVerboseLogging) {
                Log.v(this.mTag, "Upstream sender received 400 on insert. Removing local track ", e2);
            }
            this.mAppIndex.deleteTrack(track.getLocalId());
            MusicFile.deleteByLocalId(this.mContext, track.getLocalId());
        } catch (ForbiddenException e3) {
            if (this.mUseVerboseLogging) {
                Log.v(this.mTag, "Upstream sender received 403 on insert. Removing local track ", e3);
            }
            this.mAppIndex.deleteTrack(track.getLocalId());
            MusicFile.deleteByLocalId(this.mContext, track.getLocalId());
        } catch (ResourceNotFoundException e4) {
            if (this.mUseVerboseLogging) {
                String str = this.mTag;
                long localId = track.getLocalId();
                StringBuilder sb = new StringBuilder(81);
                sb.append("Upstream sender received 404 on insert. Removing local track ");
                sb.append(localId);
                Log.v(str, sb.toString(), e4);
            }
            this.mAppIndex.deleteTrack(track.getLocalId());
            MusicFile.deleteByLocalId(this.mContext, track.getLocalId());
        } catch (SyncHttpException e5) {
            int statusCode = e5.getStatusCode();
            StringBuilder sb2 = new StringBuilder(68);
            sb2.append("Http code ");
            sb2.append(statusCode);
            sb2.append(" on upstream track insert. Removing local track");
            throw new HardSyncException(sb2.toString(), e5);
        } catch (IOException e6) {
            throw new SoftSyncException("IO error on upstream track insert.", e6);
        }
        DatabaseWrapper beginWriteTxn = this.mStore.beginWriteTxn();
        try {
            cleanupInsert(track, beginWriteTxn);
            this.mStore.endWriteTxn(beginWriteTxn, true);
        } catch (Throwable th) {
            this.mStore.endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    private boolean fillInRemoteIdOfParentPlaylist(SyncablePlaylistEntry entry) {
        PlayList playList = new PlayList();
        DatabaseWrapper beginRead = this.mStore.beginRead();
        try {
            this.mPlayListDatabaseRepository.readPlayList(beginRead, entry.mItem.getListId(), playList);
            if (playList.getSourceId() != null) {
                entry.mRemotePlaylistId = playList.getSourceId();
                this.mStore.endRead(beginRead);
                return true;
            }
            return false;
        } finally {
            this.mStore.endRead(beginRead);
        }
    }

    private boolean fillInRemoteIdForTrack(SyncablePlaylistEntry entry) {
        DatabaseWrapper beginRead = this.mStore.beginRead();
        try {
            MusicFile musicFile = new MusicFile();
            try {
                musicFile.load(beginRead, entry.mLocalMusicId);
                if (musicFile.getTrackType() != 5 || musicFile.getSourceType() == 2) {
                    entry.setTrackId(musicFile.getSourceId());
                    entry.setServerSourceFromClientSourceType(musicFile.getSourceType());
                    this.mStore.endRead(beginRead);
                    return true;
                }
                return false;
            } catch (DataNotFoundException e) {
                return false;
            }
        } finally {
            this.mStore.endRead(beginRead);
        }
    }

    private void deletePlaylist(long localId) {
        DatabaseWrapper beginWriteTxn = this.mStore.beginWriteTxn();
        try {
            this.mPlayListDatabaseRepository.deleteById(beginWriteTxn, localId);
        } finally {
            IOUtils.safeClose(null);
            this.mStore.endWriteTxn(beginWriteTxn, true);
        }
    }

    private void deletePlaylistEntry(long localId) {
        DatabaseWrapper beginWriteTxn = this.mStore.beginWriteTxn();
        try {
            PlayListDatabaseRepository.Item.deleteById(beginWriteTxn, localId);
        } finally {
            IOUtils.safeClose(null);
            this.mStore.endWriteTxn(beginWriteTxn, true);
        }
    }

    private void deleteRadioStation(long localId) {
        RadioStation.deleteById(this.mStore, localId);
    }

    private void restoreItemFromServer(MusicQueueableSyncEntity clientItem) throws ServiceUnavailableException, AuthenticatorException, HardSyncException, SoftSyncException {
        MusicQueueableSyncEntity musicQueueableSyncEntity;
        boolean z;
        MusicQueueableSyncEntity track;
        MusicDownstreamMerger.MusicBlockMerger musicBlockMerger = null;
        try {
            if (clientItem instanceof SyncablePlaylist) {
                track = this.mClient.getPlaylist(this.mAccount, clientItem.getRemoteId());
            } else if (clientItem instanceof SyncablePlaylistEntry) {
                track = this.mClient.getPlaylistEntry(this.mAccount, clientItem.getRemoteId());
            } else if (clientItem instanceof Track) {
                track = this.mClient.getTrack(this.mAccount, clientItem.getRemoteId());
            } else {
                return;
            }
            musicQueueableSyncEntity = track;
            z = false;
        } catch (AuthenticatorException e) {
            throw new AuthenticatorException("Unable to restore item due to auth error.", e);
        } catch (BadRequestException e2) {
            musicQueueableSyncEntity = null;
            z = true;
        } catch (ForbiddenException e3) {
            musicQueueableSyncEntity = null;
            z = true;
        } catch (NotModifiedException e4) {
            throw new HardSyncException("Received not-modified in response to a restore.", e4);
        } catch (ResourceNotFoundException e5) {
            musicQueueableSyncEntity = null;
            z = true;
        } catch (SyncHttpException e6) {
            throw new HardSyncException("Unable to restore item due to http error.", e6);
        } catch (IOException e7) {
            throw new SoftSyncException("Unable to restore item due to io error.", e7);
        }
        if (z) {
            try {
                musicQueueableSyncEntity = (MusicQueueableSyncEntity) clientItem.getClass().newInstance();
                musicQueueableSyncEntity.setIsDeleted(true);
                musicQueueableSyncEntity.setRemoteId(clientItem.getRemoteId());
            } catch (IllegalAccessException e8) {
                throw new HardSyncException(e8);
            } catch (InstantiationException e9) {
                throw new HardSyncException(e9);
            }
        }
        DatabaseWrapper beginWriteTxn = this.mStore.beginWriteTxn();
        try {
            MusicDownstreamMerger.MusicBlockMerger musicBlockMerger2 = new MusicDownstreamMerger.MusicBlockMerger(this.mContext, beginWriteTxn, this.mProtocolState, this.mUseVerboseLogging, this.mTag, this.mAccountHash, this.mStore.newDatabaseWrapperProvider());
            try {
                musicBlockMerger2.processMergeItem(musicQueueableSyncEntity, clientItem);
                musicBlockMerger2.safelyCloseStatements();
                this.mStore.endWriteTxn(beginWriteTxn, true);
                musicBlockMerger2.cleanupLocallyCachedFiles();
            } catch (Throwable th) {
                th = th;
                musicBlockMerger = musicBlockMerger2;
                if (musicBlockMerger != null) {
                    musicBlockMerger.safelyCloseStatements();
                }
                this.mStore.endWriteTxn(beginWriteTxn, false);
                if (musicBlockMerger != null) {
                }
                throw th;
            }
        } catch (Throwable th) {
        }
    }

    private void handleInsertPlaylist(SyncablePlaylist playlist) throws ServiceUnavailableException, AuthenticatorException, HardSyncException, SoftSyncException, ConflictException {
        if (this.mUseVerboseLogging) {
            Log.v(this.mTag, "Upstream sender: Sending inserted playlist to cloud.");
        }
        try {
            this.mClient.mutateItem(this.mAccount, playlist, MusicApiClient.OpType.INSERT);
        } catch (InvalidDataException e) {
            Log.e(this.mTag, "Invalid data on playlist insert.  Skipping item.", e);
        } catch (BadRequestException e2) {
            if (this.mUseVerboseLogging) {
                Log.v(this.mTag, "Upstream sender: Server returned 400 on insert. Removing local copy.", e2);
            }
            deletePlaylist(playlist.mLocalId);
        } catch (ForbiddenException e3) {
            if (this.mUseVerboseLogging) {
                Log.v(this.mTag, "Upstream sender: Server returned 403 on insert. Removing local copy.", e3);
            }
            deletePlaylist(playlist.mLocalId);
        } catch (ResourceNotFoundException e4) {
            Log.e(this.mTag, "Unexpected 404 on playlist insert.  Skipping.", e4);
            return;
        } catch (SyncHttpException e5) {
            int statusCode = e5.getStatusCode();
            StringBuilder sb = new StringBuilder(50);
            sb.append("Http code ");
            sb.append(statusCode);
            sb.append(" on upstream playlist insert.");
            throw new HardSyncException(sb.toString(), e5);
        } catch (IOException e6) {
            throw new SoftSyncException("IO error on upstream playlist insert.", e6);
        }
        if (playlist.mRemoteId == null) {
            Log.e(this.mTag, "An inserted playlist was returned without a server id.  Skipping.");
            return;
        }
        DatabaseWrapper beginWriteTxn = this.mStore.beginWriteTxn();
        try {
            cleanupInsert(playlist, beginWriteTxn);
            this.mStore.endWriteTxn(beginWriteTxn, true);
        } catch (Throwable th) {
            this.mStore.endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    private void handleInsertEntry(SyncablePlaylistEntry entry) throws ServiceUnavailableException, AuthenticatorException, HardSyncException, SoftSyncException, ConflictException {
        if (!fillInRemoteIdOfParentPlaylist(entry)) {
            if (this.mUseVerboseLogging) {
                String str = this.mTag;
                String valueOf = String.valueOf(entry.toString());
                Log.v(str, valueOf.length() != 0 ? "Upstream sender: Found an inserted playlist entry whose parent has no remote id.  Skipping it until the next sync.".concat(valueOf) : new String("Upstream sender: Found an inserted playlist entry whose parent has no remote id.  Skipping it until the next sync."));
            }
        } else if (!fillInRemoteIdForTrack(entry)) {
            if (this.mUseVerboseLogging) {
                String str2 = this.mTag;
                String valueOf2 = String.valueOf(entry.toString());
                Log.v(str2, valueOf2.length() != 0 ? "Upstream sender: Found an inserted playlist entry whose track has no remote id.  Skipping it until the next sync.".concat(valueOf2) : new String("Upstream sender: Found an inserted playlist entry whose track has no remote id.  Skipping it until the next sync."));
            }
        } else {
            entry.mAbsolutePosition = null;
            if (this.mUseVerboseLogging) {
                Log.v(this.mTag, "Upstream sender: Sending inserted playlist entry to cloud.");
            }
            try {
                this.mClient.mutateItem(this.mAccount, entry, MusicApiClient.OpType.INSERT);
            } catch (InvalidDataException e) {
                Log.e(this.mTag, "Invalid data on playlist entry insert.  Skipping item.", e);
            } catch (BadRequestException e2) {
                if (this.mUseVerboseLogging) {
                    Log.v(this.mTag, "Upstream sender: Server returned 400 on insert. Removing local copy.", e2);
                }
                deletePlaylistEntry(entry.mLocalId);
            } catch (ForbiddenException e3) {
                if (this.mUseVerboseLogging) {
                    Log.v(this.mTag, "Upstream sender: Server returned 403 on insert. Removing local copy.", e3);
                }
                deletePlaylistEntry(entry.mLocalId);
            } catch (ResourceNotFoundException e4) {
                Log.e(this.mTag, "Unexpected 404 on playlist entry insert.  Skipping.", e4);
                return;
            } catch (SyncHttpException e5) {
                int statusCode = e5.getStatusCode();
                StringBuilder sb = new StringBuilder(56);
                sb.append("Http code ");
                sb.append(statusCode);
                sb.append(" on upstream playlist entry insert.");
                throw new HardSyncException(sb.toString(), e5);
            } catch (IOException e6) {
                throw new SoftSyncException("IO error on upstream playlist entry insert.", e6);
            }
            if (entry.mRemoteId == null) {
                Log.e(this.mTag, "An inserted playlist entry was returned without a server id.  Skipping.");
                return;
            }
            DatabaseWrapper beginWriteTxn = this.mStore.beginWriteTxn();
            try {
                cleanupInsert(entry, beginWriteTxn);
                this.mStore.endWriteTxn(beginWriteTxn, true);
            } catch (Throwable th) {
                this.mStore.endWriteTxn(beginWriteTxn, false);
                throw th;
            }
        }
    }

    private void handleUpdatePlaylist(SyncablePlaylist playlist) throws ServiceUnavailableException, AuthenticatorException, HardSyncException, SoftSyncException, ConflictException {
        if (this.mUseVerboseLogging) {
            Log.v(this.mTag, "Upstream sender: Sending updated playlist to cloud.");
        }
        try {
            this.mClient.mutateItem(this.mAccount, playlist, MusicApiClient.OpType.UPDATE);
        } catch (InvalidDataException e) {
            Log.e(this.mTag, "Invalid data on playlist update.  Skipping item.", e);
        } catch (BadRequestException e2) {
            if (this.mUseVerboseLogging) {
                Log.v(this.mTag, "Upstream sender: Server returned 400 on update. Restoring from server.", e2);
            }
            restoreItemFromServer(playlist);
        } catch (ForbiddenException e3) {
            if (this.mUseVerboseLogging) {
                Log.v(this.mTag, "Upstream sender: Server returned 403 on update. Restoring from server.", e3);
            }
            restoreItemFromServer(playlist);
        } catch (ResourceNotFoundException e4) {
            if (this.mUseVerboseLogging) {
                Log.v(this.mTag, "Upstream sender: Server returned 404 on update. Removing local copy.", e4);
            }
            deletePlaylist(playlist.mLocalId);
        } catch (SyncHttpException e5) {
            int statusCode = e5.getStatusCode();
            StringBuilder sb = new StringBuilder(50);
            sb.append("Http code ");
            sb.append(statusCode);
            sb.append(" on upstream playlist update.");
            throw new HardSyncException(sb.toString(), e5);
        } catch (IOException e6) {
            throw new SoftSyncException("IO error on upstream playlist update.", e6);
        }
        DatabaseWrapper beginWriteTxn = this.mStore.beginWriteTxn();
        try {
            cleanupUpdate(playlist, beginWriteTxn);
            this.mStore.endWriteTxn(beginWriteTxn, true);
        } catch (Throwable th) {
            this.mStore.endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    private void handleUpdateEntry(SyncablePlaylistEntry entry) throws ServiceUnavailableException, AuthenticatorException, HardSyncException, SoftSyncException, ConflictException {
        if (!fillInRemoteIdOfParentPlaylist(entry)) {
            if (this.mUseVerboseLogging) {
                String str = this.mTag;
                String valueOf = String.valueOf(entry.toString());
                Log.v(str, valueOf.length() != 0 ? "Upstream sender: Found an updated playlist entry whose parent has no remote id.  Skipping it until the next sync.".concat(valueOf) : new String("Upstream sender: Found an updated playlist entry whose parent has no remote id.  Skipping it until the next sync."));
            }
        } else if (!fillInRemoteIdForTrack(entry)) {
            if (this.mUseVerboseLogging) {
                String str2 = this.mTag;
                String valueOf2 = String.valueOf(entry.toString());
                Log.v(str2, valueOf2.length() != 0 ? "Upstream sender: Found an updated playlist entry whose track has no remote id.  Skipping it until the next sync.".concat(valueOf2) : new String("Upstream sender: Found an updated playlist entry whose track has no remote id.  Skipping it until the next sync."));
            }
        } else {
            entry.mAbsolutePosition = null;
            if (this.mUseVerboseLogging) {
                Log.v(this.mTag, "Upstream sender: Sending updated playlist entry to cloud.");
            }
            try {
                this.mClient.mutateItem(this.mAccount, entry, MusicApiClient.OpType.UPDATE);
            } catch (InvalidDataException e) {
                Log.e(this.mTag, "Invalid data on playlist entry update.  Skipping item.", e);
            } catch (BadRequestException e2) {
                if (this.mUseVerboseLogging) {
                    Log.v(this.mTag, "Upstream sender: Server returned 400 on update. Restoring from server.", e2);
                }
                restoreItemFromServer(entry);
            } catch (ForbiddenException e3) {
                if (this.mUseVerboseLogging) {
                    Log.v(this.mTag, "Upstream sender: Server returned 403 on update. Restoring from server.", e3);
                }
                restoreItemFromServer(entry);
            } catch (ResourceNotFoundException e4) {
                if (this.mUseVerboseLogging) {
                    Log.v(this.mTag, "Upstream sender: Server returned 404 on update. Removing local copy.", e4);
                }
                deletePlaylistEntry(entry.mLocalId);
            } catch (SyncHttpException e5) {
                int statusCode = e5.getStatusCode();
                StringBuilder sb = new StringBuilder(56);
                sb.append("Http code ");
                sb.append(statusCode);
                sb.append(" on upstream playlist entry update.");
                throw new HardSyncException(sb.toString(), e5);
            } catch (IOException e6) {
                throw new SoftSyncException("IO error on upstream playlist entry update.", e6);
            }
            DatabaseWrapper beginWriteTxn = this.mStore.beginWriteTxn();
            try {
                cleanupUpdate(entry, beginWriteTxn);
                this.mStore.endWriteTxn(beginWriteTxn, true);
            } catch (Throwable th) {
                this.mStore.endWriteTxn(beginWriteTxn, false);
                throw th;
            }
        }
    }

    private void handleDeletePlaylist(SyncablePlaylist playlist) throws ServiceUnavailableException, AuthenticatorException, HardSyncException, SoftSyncException, ConflictException {
        if (this.mUseVerboseLogging) {
            Log.v(this.mTag, "Upstream sender: Sending deleted playlist to cloud.");
        }
        try {
            this.mClient.mutateItem(this.mAccount, playlist, MusicApiClient.OpType.DELETE);
        } catch (InvalidDataException e) {
            Log.e(this.mTag, "Invalid data on playlist delete.  Skipping item.", e);
        } catch (BadRequestException e2) {
            Log.d(this.mTag, "Server returned a bad request (400) error code for a playlist delete.  Ignoring.");
        } catch (ForbiddenException e3) {
            Log.d(this.mTag, "Server returned a forbidden (401) error code for a playlist delete.  Ignoring.");
        } catch (ResourceNotFoundException e4) {
            Log.d(this.mTag, "Server returned a not found (404) error code for a playlist delete.  Ignoring.");
        } catch (SyncHttpException e5) {
            int statusCode = e5.getStatusCode();
            StringBuilder sb = new StringBuilder(50);
            sb.append("Http code ");
            sb.append(statusCode);
            sb.append(" on upstream playlist delete.");
            throw new HardSyncException(sb.toString(), e5);
        } catch (IOException e6) {
            throw new SoftSyncException("IO error on upstream playlist delete.", e6);
        }
        DatabaseWrapper beginWriteTxn = this.mStore.beginWriteTxn();
        try {
            cleanupDelete(playlist, beginWriteTxn);
            this.mStore.endWriteTxn(beginWriteTxn, true);
        } catch (Throwable th) {
            this.mStore.endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    private void handleDeleteEntry(SyncablePlaylistEntry entry) throws ServiceUnavailableException, AuthenticatorException, HardSyncException, SoftSyncException, ConflictException {
        if (this.mUseVerboseLogging) {
            Log.v(this.mTag, "Upstream sender: Sending deleted playlist entry to cloud.");
        }
        try {
            this.mClient.mutateItem(this.mAccount, entry, MusicApiClient.OpType.DELETE);
        } catch (InvalidDataException e) {
            Log.e(this.mTag, "Invalid data on playlist entry delete.  Skipping item.", e);
        } catch (BadRequestException e2) {
            Log.w(this.mTag, "Server returned a bad request (400) error code for a playlist entry delete.  Ignoring.");
        } catch (ForbiddenException e3) {
            Log.w(this.mTag, "Server returned a forbidden (401) error code for a playlist entry delete.  Ignoring.");
        } catch (ResourceNotFoundException e4) {
            Log.w(this.mTag, "Server returned a not found (404) error code for a playlist entry delete.  Ignoring.");
        } catch (SyncHttpException e5) {
            int statusCode = e5.getStatusCode();
            StringBuilder sb = new StringBuilder(56);
            sb.append("Http code ");
            sb.append(statusCode);
            sb.append(" on upstream playlist entry delete.");
            throw new HardSyncException(sb.toString(), e5);
        } catch (IOException e6) {
            throw new SoftSyncException("IO error on upstream playlist entry delete.", e6);
        }
        DatabaseWrapper beginWriteTxn = this.mStore.beginWriteTxn();
        try {
            cleanupDelete(entry, beginWriteTxn);
            this.mStore.endWriteTxn(beginWriteTxn, true);
        } catch (Throwable th) {
            this.mStore.endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    private void handleDeleteTrack(TrackTombstone trackTombstone) throws ServiceUnavailableException, AuthenticatorException, HardSyncException, SoftSyncException, ConflictException {
        if (this.mUseVerboseLogging) {
            Log.v(this.mTag, "Upstream sender: Sending deleted track to cloud.");
        }
        try {
            this.mClient.mutateItem(this.mAccount, trackTombstone, MusicApiClient.OpType.DELETE);
        } catch (InvalidDataException e) {
            Log.e(this.mTag, "Invalid data on track delete.  Skipping item.", e);
        } catch (BadRequestException e2) {
            Log.w(this.mTag, "Server returned a bad request (400) error code for a track delete.  Ignoring.");
        } catch (ForbiddenException e3) {
            Log.w(this.mTag, "Server returned a forbidden (401) error code for a track delete.  Ignoring.");
        } catch (ResourceNotFoundException e4) {
            Log.w(this.mTag, "Server returned a not found (404) error code for a track delete.  Ignoring.");
        } catch (SyncHttpException e5) {
            int statusCode = e5.getStatusCode();
            StringBuilder sb = new StringBuilder(47);
            sb.append("Http code ");
            sb.append(statusCode);
            sb.append(" on upstream track delete.");
            throw new HardSyncException(sb.toString(), e5);
        } catch (IOException e6) {
            throw new SoftSyncException("IO error on upstream track delete.", e6);
        }
        DatabaseWrapper beginWriteTxn = this.mStore.beginWriteTxn();
        try {
            cleanupDelete(trackTombstone, beginWriteTxn);
            this.mStore.endWriteTxn(beginWriteTxn, true);
        } catch (Throwable th) {
            this.mStore.endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    private void handleInsertBlacklistItem(SyncableBlacklistItem blacklistItem) throws AuthenticatorException, ConflictException, ServiceUnavailableException, HardSyncException, SoftSyncException {
        if (this.mUseVerboseLogging) {
            Log.v(this.mTag, "Upstream sender: Sending inserted blacklist item to cloud.");
        }
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(blacklistItem);
            for (BatchMutateResponse.MutateResponse mutateResponse : (Iterable<BatchMutateResponse.MutateResponse>) (Iterable) (this.mClient.mutateItems(this.mAccount, arrayList))) {
                mutateResponse.throwExceptionFromResponseCode();
            }
        } catch (InvalidDataException e) {
            Log.e(this.mTag, "Invalid data on blacklistitem insert.  Skipping item.", e);
        } catch (BadRequestException e2) {
            if (this.mUseVerboseLogging) {
                Log.v(this.mTag, "Upstream sender: Server returned 400 on insert. Removing local copy.", e2);
            }
        } catch (ForbiddenException e3) {
            if (this.mUseVerboseLogging) {
                Log.v(this.mTag, "Upstream sender: Server returned 403 on insert. Removing local copy.", e3);
            }
        } catch (ResourceNotFoundException e4) {
            Log.e(this.mTag, "Unexpected 404 on blacklistitem insert.  Skipping.", e4);
            return;
        } catch (SyncHttpException e5) {
            int statusCode = e5.getStatusCode();
            StringBuilder sb = new StringBuilder(55);
            sb.append("Http code ");
            sb.append(statusCode);
            sb.append(" on upstream blacklistitem insert.");
            throw new HardSyncException(sb.toString(), e5);
        } catch (IOException e6) {
            throw new SoftSyncException("IO error on upstream blacklistitem insert.", e6);
        }
        DatabaseWrapper beginWriteTxn = this.mStore.beginWriteTxn();
        try {
            cleanupInsert(blacklistItem, beginWriteTxn);
            this.mStore.endWriteTxn(beginWriteTxn, true);
        } catch (Throwable th) {
            this.mStore.endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    private void handleUpdatePodcastSeries(SyncablePodcastSeries podcastSeries) throws ServiceUnavailableException, AuthenticatorException, HardSyncException, SoftSyncException, ConflictException {
        if (this.mUseVerboseLogging) {
            Log.v(this.mTag, "Upstream sender: Sending updated podcast series to cloud.");
        }
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(podcastSeries);
            for (BatchMutateResponse.MutateResponse mutateResponse : (Iterable<BatchMutateResponse.MutateResponse>) (Iterable) (this.mClient.mutateItems(this.mAccount, arrayList))) {
                mutateResponse.throwExceptionFromResponseCode();
            }
        } catch (InvalidDataException e) {
            Log.e(this.mTag, "Invalid data on podcast series update.  Skipping item.", e);
        } catch (BadRequestException e2) {
            if (this.mUseVerboseLogging) {
                Log.v(this.mTag, "Upstream sender received 400 on update. Restoring from server.", e2);
            }
            restoreItemFromServer(podcastSeries);
        } catch (ForbiddenException e3) {
            if (this.mUseVerboseLogging) {
                Log.v(this.mTag, "Upstream sender received 403 on update. Restoring from server.", e3);
            }
            restoreItemFromServer(podcastSeries);
        } catch (ResourceNotFoundException e4) {
            if (this.mUseVerboseLogging) {
                String str = this.mTag;
                long localId = podcastSeries.getLocalId();
                StringBuilder sb = new StringBuilder(90);
                sb.append("Upstream sender received 404 on update. Removing local podcast series ");
                sb.append(localId);
                Log.v(str, sb.toString(), e4);
            }
            deleteRadioStation(podcastSeries.getLocalId());
        } catch (SyncHttpException e5) {
            int statusCode = e5.getStatusCode();
            StringBuilder sb2 = new StringBuilder(56);
            sb2.append("Http code ");
            sb2.append(statusCode);
            sb2.append(" on upstream podcast series update.");
            throw new HardSyncException(sb2.toString(), e5);
        } catch (IOException e6) {
            throw new SoftSyncException("IO error on upstream podcast series update.", e6);
        }
        DatabaseWrapper beginWriteTxn = this.mStore.beginWriteTxn();
        try {
            cleanupUpdate(podcastSeries, beginWriteTxn);
            this.mStore.endWriteTxn(beginWriteTxn, true);
        } catch (Throwable th) {
            this.mStore.endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    @Override // com.google.android.music.sync.common.UpstreamSender
    protected void uploadEvents() throws AuthenticatorException, HardSyncException, SoftSyncException, ServiceUnavailableException {
        Factory.getActivityEventsSyncManager(this.mContext).sync(this.mAccount, Optional.absent());
    }
}
