package com.google.android.music.ui.cardlib;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.music.medialist.AlbumSongList;
import com.google.android.music.medialist.MediaList;
import com.google.android.music.medialist.NautilusAlbumSongList;
import com.google.android.music.medialist.PodcastPodlistEpisodeList;
import com.google.android.music.medialist.PodcastSeriesEpisodeList;
import com.google.android.music.medialist.SongList;
import com.google.android.music.ui.cardlib.ContainerMetadata;
import com.google.android.music.utils.MusicUtils;

/* loaded from: classes2.dex */
public class TrackContainerMetadata extends ContainerMetadata {
    public static final Parcelable.Creator<ContainerMetadata> CREATOR = new Parcelable.Creator<ContainerMetadata>() { // from class: com.google.android.music.ui.cardlib.TrackContainerMetadata.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ContainerMetadata createFromParcel(Parcel in) {
            return new TrackContainerMetadata(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ContainerMetadata[] newArray(int size) {
            return new TrackContainerMetadata[size];
        }
    };
    public long albumId;
    public int albumYear;
    public long artistId;
    public String metajamAlbumId;
    public String metajamArtistId;

    @Override // com.google.android.music.ui.cardlib.ContainerMetadata, android.os.Parcelable
    public void writeToParcel(Parcel out, int i) {
        super.writeToParcel(out, i);
        out.writeLong(this.albumId);
        out.writeString(this.metajamAlbumId);
        out.writeLong(this.artistId);
        out.writeString(this.metajamArtistId);
        out.writeInt(this.albumYear);
    }

    private TrackContainerMetadata(Parcel in) {
        super(in);
        this.albumId = -1L;
        this.artistId = -1L;
        this.albumYear = 0;
        this.albumId = in.readLong();
        this.metajamAlbumId = in.readString();
        this.artistId = in.readLong();
        this.metajamArtistId = in.readString();
        this.albumYear = in.readInt();
        this.containerMetadataType = ContainerMetadata.ContainerMetadataType.TRACK_CONTAINER;
    }

    public static TrackContainerMetadata create(Context context, SongList songList) {
        if (songList instanceof PodcastSeriesEpisodeList) {
            return new TrackContainerMetadata(context, (PodcastSeriesEpisodeList) songList);
        }
        if (songList instanceof NautilusAlbumSongList) {
            return new TrackContainerMetadata(context, (NautilusAlbumSongList) songList);
        }
        if (songList instanceof AlbumSongList) {
            return new TrackContainerMetadata(context, (AlbumSongList) songList);
        }
        if (songList instanceof PodcastPodlistEpisodeList) {
            return new TrackContainerMetadata(context, (PodcastPodlistEpisodeList) songList);
        }
        return new TrackContainerMetadata(context, songList);
    }

    private TrackContainerMetadata(Context context, SongList songList) {
        this.albumId = -1L;
        this.artistId = -1L;
        this.albumYear = 0;
        this.containerMetadataType = ContainerMetadata.ContainerMetadataType.TRACK_CONTAINER;
        this.albumId = songList.getAlbumId(context);
        this.artistId = songList.getArtistId(context);
        this.primaryTitle = songList.getName(context);
        this.secondaryTitle = songList.getSecondaryName(context);
        this.description = songList.getDescription(context);
        MediaList.DescriptionAttribution descriptionAttribution = songList.getDescriptionAttribution(context);
        if (descriptionAttribution != null) {
            this.descriptionAttrSourceTitle = descriptionAttribution.sourceTitle;
            this.descriptionAttrSourceUrl = descriptionAttribution.sourceUrl;
            this.descriptionAttrLicenseTitle = descriptionAttribution.licenseTitle;
            this.descriptionAttrLicenseUrl = descriptionAttribution.licenseUrl;
        }
        this.profileImageUrl = MusicUtils.getArtistArtUrl(context, songList.getArtistId(context));
    }

    private TrackContainerMetadata(Context context, PodcastSeriesEpisodeList podcastSeriesEpisodeList) {
        this(context, (SongList) podcastSeriesEpisodeList);
        this.profileImageUrl = podcastSeriesEpisodeList.getArt(context);
        this.isSubscribed = podcastSeriesEpisodeList.isSubscribed(context);
        this.hasMoreContent = podcastSeriesEpisodeList.hasMoreEpisodes(context);
        this.totalNumItems = podcastSeriesEpisodeList.getTotalNumEpisodes(context);
        this.explicitType = podcastSeriesEpisodeList.getExplicitType(context);
    }

    private TrackContainerMetadata(Context context, NautilusAlbumSongList nautilusAlbumSongList) {
        this(context, (SongList) nautilusAlbumSongList);
        this.metajamAlbumId = nautilusAlbumSongList.getNautilusId();
        this.metajamArtistId = nautilusAlbumSongList.getArtistMetajamId(context);
        this.profileImageUrl = MusicUtils.getNautilusArtistArtUrl(context, nautilusAlbumSongList.getArtistMetajamId(context));
        this.albumYear = nautilusAlbumSongList.getAlbumYear(context);
    }

    private TrackContainerMetadata(Context context, AlbumSongList albumSongList) {
        this(context, (SongList) albumSongList);
        this.albumYear = albumSongList.getAlbumYear(context);
    }

    private TrackContainerMetadata(Context context, PodcastPodlistEpisodeList podcastPodlistEpisodeList) {
        this(context, (SongList) podcastPodlistEpisodeList);
        this.primaryTitle = podcastPodlistEpisodeList.getName(context);
        this.secondaryTitle = podcastPodlistEpisodeList.getSecondaryName(context);
        this.description = podcastPodlistEpisodeList.getDescription(context);
        this.profileImageUrl = podcastPodlistEpisodeList.getAvatar(context);
        this.hasMoreContent = false;
    }
}
