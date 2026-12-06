package com.google.android.music.keepon.models;

import com.google.android.music.activitymanagement.KeepOnManager;
import com.google.android.music.keepon.models.KeepOnToggleResult;
import com.google.android.music.medialist.SongList;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class AutoValue_KeepOnToggleResult_Success extends KeepOnToggleResult.Success {
    private final String informationalMessage;
    private final KeepOnManager.Item item;
    private final KeepOnManager.ItemState itemState;
    private final SongList replacementSongList;
    private final SongList songList;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_KeepOnToggleResult_Success(SongList songList, KeepOnManager.Item item, KeepOnManager.ItemState itemState, SongList replacementSongList, String informationalMessage) {
        if (songList == null) {
            throw new NullPointerException("Null songList");
        }
        this.songList = songList;
        if (item == null) {
            throw new NullPointerException("Null item");
        }
        this.item = item;
        if (itemState == null) {
            throw new NullPointerException("Null itemState");
        }
        this.itemState = itemState;
        this.replacementSongList = replacementSongList;
        this.informationalMessage = informationalMessage;
    }

    @Override // com.google.android.music.keepon.models.KeepOnToggleResult.Success
    public SongList songList() {
        return this.songList;
    }

    @Override // com.google.android.music.keepon.models.KeepOnToggleResult.Success
    public KeepOnManager.Item item() {
        return this.item;
    }

    @Override // com.google.android.music.keepon.models.KeepOnToggleResult.Success
    public KeepOnManager.ItemState itemState() {
        return this.itemState;
    }

    @Override // com.google.android.music.keepon.models.KeepOnToggleResult.Success
    public SongList replacementSongList() {
        return this.replacementSongList;
    }

    @Override // com.google.android.music.keepon.models.KeepOnToggleResult.Success
    public String informationalMessage() {
        return this.informationalMessage;
    }

    public String toString() {
        String valueOf = String.valueOf(this.songList);
        String valueOf2 = String.valueOf(this.item);
        String valueOf3 = String.valueOf(this.itemState);
        String valueOf4 = String.valueOf(this.replacementSongList);
        String str = this.informationalMessage;
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 82 + String.valueOf(valueOf2).length() + String.valueOf(valueOf3).length() + String.valueOf(valueOf4).length() + String.valueOf(str).length());
        sb.append("Success{songList=");
        sb.append(valueOf);
        sb.append(", item=");
        sb.append(valueOf2);
        sb.append(", itemState=");
        sb.append(valueOf3);
        sb.append(", replacementSongList=");
        sb.append(valueOf4);
        sb.append(", informationalMessage=");
        sb.append(str);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        SongList songList;
        if (o == this) {
            return true;
        }
        if (o instanceof KeepOnToggleResult.Success) {
            KeepOnToggleResult.Success success = (KeepOnToggleResult.Success) o;
            if (this.songList.equals(success.songList()) && this.item.equals(success.item()) && this.itemState.equals(success.itemState()) && ((songList = this.replacementSongList) != null ? songList.equals(success.replacementSongList()) : success.replacementSongList() == null)) {
                String str = this.informationalMessage;
                if (str == null) {
                    if (success.informationalMessage() == null) {
                        return true;
                    }
                } else if (str.equals(success.informationalMessage())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (((((this.songList.hashCode() ^ 1000003) * 1000003) ^ this.item.hashCode()) * 1000003) ^ this.itemState.hashCode()) * 1000003;
        SongList songList = this.replacementSongList;
        int hashCode2 = (hashCode ^ (songList == null ? 0 : songList.hashCode())) * 1000003;
        String str = this.informationalMessage;
        return hashCode2 ^ (str != null ? str.hashCode() : 0);
    }
}
