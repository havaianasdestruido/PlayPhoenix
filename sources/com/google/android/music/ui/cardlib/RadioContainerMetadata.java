package com.google.android.music.ui.cardlib;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.music.ui.cardlib.ContainerMetadata;
import com.google.android.music.utils.MusicUtils;

/* loaded from: classes2.dex */
public class RadioContainerMetadata extends ContainerMetadata {
    public static final Parcelable.Creator<ContainerMetadata> CREATOR = new Parcelable.Creator<ContainerMetadata>() { // from class: com.google.android.music.ui.cardlib.RadioContainerMetadata.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ContainerMetadata createFromParcel(Parcel in) {
            return new RadioContainerMetadata(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ContainerMetadata[] newArray(int size) {
            return new RadioContainerMetadata[size];
        }
    };
    public float albumQuiltAspectRatio;
    public String backgroundColor;
    public String backgroundImageSquareUrl;
    public String backgroundImageWideUrl;
    public String[] headerArtImageUrls;
    public long id;
    public boolean isEmpty;
    public String stationImageUrl;

    public RadioContainerMetadata() {
        this.id = -1L;
        this.containerMetadataType = ContainerMetadata.ContainerMetadataType.RADIO;
        this.isEmpty = true;
    }

    @Override // com.google.android.music.ui.cardlib.ContainerMetadata, android.os.Parcelable
    public void writeToParcel(Parcel out, int i) {
        super.writeToParcel(out, i);
        out.writeLong(this.id);
        out.writeString(this.stationImageUrl);
        out.writeFloat(this.albumQuiltAspectRatio);
        out.writeString(this.backgroundImageSquareUrl);
        out.writeString(this.backgroundImageWideUrl);
        out.writeString(this.backgroundColor);
        out.writeString(MusicUtils.encodeStringArray(this.headerArtImageUrls));
        out.writeInt(this.isEmpty ? 1 : 0);
    }

    private RadioContainerMetadata(Parcel in) {
        super(in);
        this.id = in.readLong();
        this.stationImageUrl = in.readString();
        this.albumQuiltAspectRatio = in.readFloat();
        this.backgroundImageSquareUrl = in.readString();
        this.backgroundImageWideUrl = in.readString();
        this.backgroundColor = in.readString();
        this.containerMetadataType = ContainerMetadata.ContainerMetadataType.RADIO;
        this.headerArtImageUrls = MusicUtils.decodeStringArray(in.readString());
        this.isEmpty = in.readInt() == 1;
    }
}
