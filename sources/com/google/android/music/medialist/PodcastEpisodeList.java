package com.google.android.music.medialist;

import android.content.Context;
import android.os.Parcel;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.projection.PodcastEpisodeListProjection;

/* loaded from: classes2.dex */
public abstract class PodcastEpisodeList extends ExternalSongList implements NautilusMediaList {
    private int mType;

    /* JADX INFO: Access modifiers changed from: protected */
    public PodcastEpisodeList(int type) {
        super(ContentIdentifier.Domain.PODCASTS, false);
        this.mType = type;
    }

    public PodcastEpisodeList(Parcel in) {
        super(in);
        this.mType = in.readInt();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.medialist.SongList, com.google.android.music.medialist.MediaList
    public void writeToParcelInternal(Parcel dest, int flags) {
        super.writeToParcelInternal(dest, flags);
        dest.writeInt(this.mType);
    }

    public int getType() {
        return this.mType;
    }

    @Override // com.google.android.music.medialist.SongList
    public String[] getProjection() {
        return new PodcastEpisodeListProjection().getAsArray();
    }

    @Override // com.google.android.music.medialist.ExternalSongList, com.google.android.music.medialist.SongList
    public boolean isRadioStation() {
        return false;
    }

    @Override // com.google.android.music.medialist.ExternalSongList, com.google.android.music.medialist.SongList
    public MixDescriptor getMixDescriptor(Context context) {
        return null;
    }

    @Override // com.google.android.music.medialist.ExternalSongList
    public boolean isAddToStoreSupported() {
        return true;
    }
}
