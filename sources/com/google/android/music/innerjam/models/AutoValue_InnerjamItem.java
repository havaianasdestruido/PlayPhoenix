package com.google.android.music.innerjam.models;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class AutoValue_InnerjamItem extends C$AutoValue_InnerjamItem {
    public static final Parcelable.Creator<AutoValue_InnerjamItem> CREATOR = new Parcelable.Creator<AutoValue_InnerjamItem>() { // from class: com.google.android.music.innerjam.models.AutoValue_InnerjamItem.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_InnerjamItem createFromParcel(Parcel in) {
            return new AutoValue_InnerjamItem(in.readInt(), in.readArrayList(InnerjamItem.class.getClassLoader()), (InnerjamPlayButton) in.readParcelable(InnerjamItem.class.getClassLoader()), in.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_InnerjamItem[] newArray(int size) {
            return new AutoValue_InnerjamItem[size];
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_InnerjamItem(int cursorIndex, List<InnerjamContextMenuItem> contextMenuItemList, InnerjamPlayButton playButton, int cardType) {
        super(cursorIndex, contextMenuItemList, playButton, cardType);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(getCursorIndex());
        dest.writeList(getContextMenuItemList());
        dest.writeParcelable(getPlayButton(), flags);
        dest.writeInt(getCardType());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
