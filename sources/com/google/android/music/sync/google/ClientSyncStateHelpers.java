package com.google.android.music.sync.google;

import android.accounts.Account;
import android.content.ContentValues;
import android.util.Log;
import com.google.android.music.nano.MusicMetadataSyncState;
import com.google.android.music.store.DatabaseWrapper;
import com.google.android.music.sync.common.ProviderException;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import com.google.protobuf.nano.MessageNano;

/* loaded from: classes2.dex */
public class ClientSyncStateHelpers {
    public static MusicMetadataSyncState.ClientSyncState get(DatabaseWrapper db, Account account) throws ProviderException {
        ColumnIndexableCursor query = db.query("_sync_state", new String[]{"data"}, "account_name=? AND account_type=?", new String[]{account.name, account.type}, (String) null, (String) null, (String) null);
        try {
            try {
                if (!query.moveToFirst()) {
                    return null;
                } else if (query.getCount() <= 1) {
                    return MusicMetadataSyncState.ClientSyncState.parseFrom(query.getBlob(0));
                } else {
                    throw new ProviderException("There are multiple sync state entries for this account.");
                }
            } catch (InvalidProtocolBufferNanoException e) {
                throw new ProviderException(e);
            }
        } finally {
            IOUtils.safeClose(query);
        }
    }

    public static Account get(DatabaseWrapper db, int accountHash) throws ProviderException {
        ColumnIndexableCursor query = db.query("_sync_state", new String[]{"data", "account_name", "account_type"}, (String) null, (String[]) null, (String) null, (String) null, (String) null);
        if (query != null) {
            do {
                try {
                    {
                        if (query.moveToNext()) {
                        }
                    }
                } finally {
                    IOUtils.safeClose(query);
                }
            } while (parseAccountHashSafe(query.getBlob(0)) != accountHash);
            return new Account(query.getString(1), query.getString(2));
        }
        StringBuilder sb = new StringBuilder(52);
        sb.append("Sync state for account hash ");
        sb.append(accountHash);
        sb.append(" is not found");
        throw new ProviderException(sb.toString());
    }

    public static void set(DatabaseWrapper db, Account account, MusicMetadataSyncState.ClientSyncState state) throws ProviderException {
        ContentValues contentValues = new ContentValues();
        contentValues.put("account_name", account.name);
        contentValues.put("account_type", account.type);
        contentValues.put("data", MessageNano.toByteArray(state));
        db.replace("_sync_state", "data", contentValues);
        if (Log.isLoggable("MusicSyncAdapter", 2)) {
            String valueOf = String.valueOf(state.toString());
            Log.v("MusicSyncAdapter", valueOf.length() != 0 ? "Setting sync state: ".concat(valueOf) : new String("Setting sync state: "));
        }
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public static Builder newBuilder(MusicMetadataSyncState.ClientSyncState clone) {
        return new Builder(clone);
    }

    /* loaded from: classes2.dex */
    public static class Builder {
        private MusicMetadataSyncState.ClientSyncState mClientSyncState;

        private Builder() {
            this.mClientSyncState = new MusicMetadataSyncState.ClientSyncState();
        }

        private Builder(MusicMetadataSyncState.ClientSyncState clone) {
            this.mClientSyncState = (MusicMetadataSyncState.ClientSyncState) MusicUtils.copyProto(clone);
        }

        public Builder setRemoteAccount(int remoteAccount) {
            this.mClientSyncState.setRemoteAccount(remoteAccount);
            return this;
        }

        public Builder setRemoteTrackVersion(long remoteVersion) {
            this.mClientSyncState.setRemoteTrackVersion(remoteVersion);
            return this;
        }

        public Builder setRemotePlaylistVersion(long remoteVersion) {
            this.mClientSyncState.setRemotePlaylistVersion(remoteVersion);
            return this;
        }

        public Builder setRemotePlentryVersion(long remoteVersion) {
            this.mClientSyncState.setRemotePlentryVersion(remoteVersion);
            return this;
        }

        public Builder setRemoteRadioStationVersion(long remoteVersion) {
            this.mClientSyncState.setRemoteRadioStationVersion(remoteVersion);
            return this;
        }

        public Builder setRemoteBlacklistItemVersion(long remoteVersion) {
            this.mClientSyncState.setRemoteBlacklistItemVersion(remoteVersion);
            return this;
        }

        public Builder setRemotePodcastEpisodeToken(String remoteToken) {
            if (remoteToken == null) {
                this.mClientSyncState.clearRemotePodcastEpisodeToken();
            } else {
                this.mClientSyncState.setRemotePodcastEpisodeToken(remoteToken);
            }
            return this;
        }

        public Builder setRemotePodcastSeriesToken(String remoteToken) {
            if (remoteToken == null) {
                this.mClientSyncState.clearRemotePodcastSeriesToken();
            } else {
                this.mClientSyncState.setRemotePodcastSeriesToken(remoteToken);
            }
            return this;
        }

        public Builder setEtagTrack(String etagTrack) {
            if (etagTrack == null) {
                this.mClientSyncState.clearEtagTrack();
            } else {
                this.mClientSyncState.setEtagTrack(etagTrack);
            }
            return this;
        }

        public Builder setEtagPlaylist(String etagPlaylist) {
            if (etagPlaylist == null) {
                this.mClientSyncState.clearEtagPlaylist();
            } else {
                this.mClientSyncState.setEtagPlaylist(etagPlaylist);
            }
            return this;
        }

        public Builder setEtagPlaylistEntry(String etagPlaylistEntry) {
            if (etagPlaylistEntry == null) {
                this.mClientSyncState.clearEtagPlaylistEntry();
            } else {
                this.mClientSyncState.setEtagPlaylistEntry(etagPlaylistEntry);
            }
            return this;
        }

        public MusicMetadataSyncState.ClientSyncState build() {
            return this.mClientSyncState;
        }
    }

    private static int parseAccountHashSafe(byte[] b) { try { return MusicMetadataSyncState.ClientSyncState.parseFrom(b).getRemoteAccount(); } catch (com.google.protobuf.nano.InvalidProtocolBufferNanoException e) { return Integer.MIN_VALUE; } }
}
