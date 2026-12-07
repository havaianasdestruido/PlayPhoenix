package com.google.android.music.sync.google;

import android.content.Context;
import android.support.v4.util.Pair;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.music.store.DatabaseWrapper;
import com.google.android.music.store.MusicFile;
import com.google.android.music.store.PlayList;
import com.google.android.music.store.PlayListDatabaseRepository;
import com.google.android.music.store.PodcastEpisode;
import com.google.android.music.store.PodcastSeries;
import com.google.android.music.store.RadioStation;
import com.google.android.music.store.Store;
import com.google.android.music.sync.common.AbstractSyncAdapter;
import com.google.android.music.sync.common.ClosableBlockingQueue;
import com.google.android.music.sync.common.DownstreamReader;
import com.google.android.music.sync.common.HardSyncException;
import com.google.android.music.sync.common.QueueableSyncEntity;
import com.google.android.music.sync.common.SoftSyncException;
import com.google.android.music.sync.google.model.SyncableBlacklistItem;
import com.google.android.music.sync.google.model.SyncablePlaylist;
import com.google.android.music.sync.google.model.SyncablePlaylistEntry;
import com.google.android.music.sync.google.model.SyncablePodcastEpisode;
import com.google.android.music.sync.google.model.SyncablePodcastSeries;
import com.google.android.music.sync.google.model.SyncableRadioStation;
import com.google.android.music.sync.google.model.Track;
import java.util.Map;

/* loaded from: classes2.dex */
class MusicDownstreamReader extends DownstreamReader {
    private final PlayListDatabaseRepository mPlayListDatabaseRepository;
    private Map<String, Object> mProtocolState;
    private String mRemoteAccount;
    private final Store mStore;

    public MusicDownstreamReader(AbstractSyncAdapter.DownstreamFetchQueue fetchQueue, int queueCapacity, Context context, Map<String, Object> protocolState, String logTag) {
        super(fetchQueue, queueCapacity, logTag);
        this.mStore = Store.getInstance(context);
        this.mRemoteAccount = ((Integer) Integer.class.cast(protocolState.get("remote_account"))).toString();
        this.mProtocolState = protocolState;
        this.mPlayListDatabaseRepository = new PlayListDatabaseRepository(context);
    }

    @Override // com.google.android.music.sync.common.DownstreamReader
    public void processServerEntity(QueueableSyncEntity serverEntity) throws HardSyncException, SoftSyncException {
        QueueableSyncEntity syncablePlaylistEntry;
        Track track;
        Pair<String, Integer> pair;
        SyncablePlaylistEntry syncablePlaylistEntry2;
        DatabaseWrapper beginRead = this.mStore.beginRead();
        try {
            if (serverEntity instanceof Track) {
                String str = ((Track) Track.class.cast(serverEntity)).mRemoteId;
                if (Log.isLoggable("MusicSyncAdapter", 2)) {
                    Log.v("MusicSyncAdapter", String.format("Reader has server track (remoteId=%s", str));
                }
                MusicFile readMusicFile = MusicFile.readMusicFile(beginRead, this.mRemoteAccount, str, null);
                if (readMusicFile == null) {
                    syncablePlaylistEntry = null;
                } else {
                    syncablePlaylistEntry = Track.parse(readMusicFile);
                }
                track = null;
            } else if (serverEntity instanceof SyncablePlaylist) {
                String str2 = ((SyncablePlaylist) SyncablePlaylist.class.cast(serverEntity)).mRemoteId;
                if (Log.isLoggable("MusicSyncAdapter", 2)) {
                    String valueOf = String.valueOf(str2);
                    Log.v("MusicSyncAdapter", valueOf.length() != 0 ? "Reader has server playlist ".concat(valueOf) : new String("Reader has server playlist "));
                }
                PlayList readPlayList = this.mPlayListDatabaseRepository.readPlayList(beginRead, this.mRemoteAccount, str2, null);
                if (readPlayList == null) {
                    SyncablePlaylist syncablePlaylist = (SyncablePlaylist) SyncablePlaylist.class.cast(serverEntity);
                    String str3 = syncablePlaylist.mShareToken;
                    if (!TextUtils.isEmpty(str3)) {
                        readPlayList = this.mPlayListDatabaseRepository.readPlayList(beginRead, str3, (PlayList) null);
                    } else {
                        String valueOf2 = String.valueOf(syncablePlaylist.toString());
                        Log.w("MusicSyncAdapter", valueOf2.length() != 0 ? "Missing share token for playlist: ".concat(valueOf2) : new String("Missing share token for playlist: "));
                    }
                }
                if (readPlayList == null) {
                    syncablePlaylistEntry = null;
                } else {
                    syncablePlaylistEntry = SyncablePlaylist.parse(readPlayList);
                }
                track = null;
            } else if (serverEntity instanceof SyncablePlaylistEntry) {
                SyncablePlaylistEntry syncablePlaylistEntry3 = (SyncablePlaylistEntry) serverEntity;
                String str4 = syncablePlaylistEntry3.mRemoteId;
                if (Log.isLoggable("MusicSyncAdapter", 2)) {
                    String valueOf3 = String.valueOf(str4);
                    Log.v("MusicSyncAdapter", valueOf3.length() != 0 ? "Reader has server plentry ".concat(valueOf3) : new String("Reader has server plentry "));
                }
                PlayListDatabaseRepository.Item readItem = PlayListDatabaseRepository.Item.readItem(beginRead, this.mRemoteAccount, str4, null);
                if (readItem == null) {
                    syncablePlaylistEntry2 = null;
                } else {
                    syncablePlaylistEntry2 = SyncablePlaylistEntry.parse(syncablePlaylistEntry3.mTrackId, SyncablePlaylistEntry.convertServerSourceToClientSourceType(syncablePlaylistEntry3.getSource()), readItem);
                }
                if (syncablePlaylistEntry3.isDeleted()) {
                    track = null;
                } else {
                    track = syncablePlaylistEntry3.getTrack();
                }
                if (syncablePlaylistEntry3.getSource() == 2 && track != null) {
                    String normalizedNautilusId = track.getNormalizedNautilusId();
                    if (Log.isLoggable("MusicSyncAdapter", 2)) {
                        String valueOf4 = String.valueOf(track);
                        StringBuilder sb = new StringBuilder(String.valueOf(valueOf4).length() + 24);
                        sb.append("nautilusTrackFromServer=");
                        sb.append(valueOf4);
                        Log.v("MusicSyncAdapter", sb.toString());
                    }
                    if (Log.isLoggable("MusicSyncAdapter", 2)) {
                        String valueOf5 = String.valueOf(normalizedNautilusId);
                        Log.v("MusicSyncAdapter", valueOf5.length() != 0 ? "Reader has server track with nid=".concat(valueOf5) : new String("Reader has server track with nid="));
                    }
                }
                syncablePlaylistEntry = syncablePlaylistEntry2;
            } else if (serverEntity instanceof SyncableRadioStation) {
                String str5 = ((SyncableRadioStation) SyncableRadioStation.class.cast(serverEntity)).mRemoteId;
                if (Log.isLoggable("MusicSyncAdapter", 2)) {
                    String valueOf6 = String.valueOf(str5);
                    Log.v("MusicSyncAdapter", valueOf6.length() != 0 ? "Reader has server radio station ".concat(valueOf6) : new String("Reader has server radio station "));
                }
                RadioStation read = RadioStation.read(beginRead, this.mRemoteAccount, str5);
                if (read == null) {
                    try {
                        pair = ((SyncableRadioStation) SyncableRadioStation.class.cast(serverEntity)).mSeed.getSourceIdAndType();
                    } catch (IllegalArgumentException e) {
                        String valueOf7 = String.valueOf(serverEntity);
                        StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf7).length() + 24);
                        sb2.append("Failed to get seed for: ");
                        sb2.append(valueOf7);
                        Log.w("MusicSyncAdapter", sb2.toString());
                        pair = null;
                    }
                    if (pair != null && !TextUtils.isEmpty(pair.first) && pair.second != null) {
                        read = RadioStation.readEphemeralStation(beginRead, pair.first, pair.second.intValue());
                    }
                    Log.w("MusicSyncAdapter", String.format("Ignoring radio station because of bad seed data: %s", serverEntity));
                }
                if (read == null) {
                    syncablePlaylistEntry = null;
                } else {
                    syncablePlaylistEntry = SyncableRadioStation.parse(read);
                }
                track = null;
            } else if (serverEntity instanceof SyncablePodcastEpisode) {
                PodcastEpisode read2 = PodcastEpisode.read(beginRead, ((SyncablePodcastEpisode) SyncablePodcastEpisode.class.cast(serverEntity)).getRemoteId());
                if (read2 == null) {
                    syncablePlaylistEntry = null;
                } else {
                    syncablePlaylistEntry = SyncablePodcastEpisode.parse(read2);
                }
                track = null;
            } else if (serverEntity instanceof SyncablePodcastSeries) {
                PodcastSeries read3 = PodcastSeries.read(beginRead, ((SyncablePodcastSeries) SyncablePodcastSeries.class.cast(serverEntity)).getRemoteId());
                if (read3 == null) {
                    syncablePlaylistEntry = null;
                } else {
                    syncablePlaylistEntry = SyncablePodcastSeries.parse(read3);
                }
                track = null;
            } else if (!(serverEntity instanceof SyncableBlacklistItem)) {
                throw new HardSyncException("Received a downstream server entity that is of unknown type.  Fatal error.");
            } else {
                syncablePlaylistEntry = null;
                track = null;
            }
            if (track != null) {
                try {
                    this.mMergeQueue.put(new AbstractSyncAdapter.DownstreamMergeQueueEntry(track, null));
                } catch (ClosableBlockingQueue.QueueClosedException e2) {
                    if (Log.isLoggable("MusicSyncAdapter", 2)) {
                        Log.v("MusicSyncAdapter", "Failed to put an entry into the merge queue.  Bailing.");
                        return;
                    }
                    return;
                } catch (InterruptedException e3) {
                    throw new SoftSyncException("Interrupted while putting into merge queue: ", e3);
                }
            }
            try { this.mMergeQueue.put(new AbstractSyncAdapter.DownstreamMergeQueueEntry(serverEntity, syncablePlaylistEntry)); } catch (InterruptedException e_int) { throw new SoftSyncException("Interrupted while putting into merge queue: ", e_int); }
        } finally {
            this.mStore.endRead(beginRead);
        }
    }
}
