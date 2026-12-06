package com.google.android.music.innerjam.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.music.models.innerjam.renderers.TextButtonDescriptor;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class AutoValue_InnerjamPage extends C$AutoValue_InnerjamPage {
    public static final Parcelable.Creator<AutoValue_InnerjamPage> CREATOR = new Parcelable.Creator<AutoValue_InnerjamPage>() { // from class: com.google.android.music.innerjam.models.AutoValue_InnerjamPage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_InnerjamPage createFromParcel(Parcel in) {
            return new AutoValue_InnerjamPage(in.readInt() == 0 ? in.readString() : null, in.readInt() == 0 ? in.readString() : null, in.readArrayList(InnerjamPage.class.getClassLoader()), in.readInt(), in.readInt() == 0 ? in.readString() : null, in.readInt() == 0 ? in.readString() : null, in.readInt(), in.readInt(), in.readInt(), in.readInt(), in.readInt() == 0 ? in.readString() : null, in.readInt(), in.readInt(), in.readInt() == 0 ? in.readString() : null, in.readInt() == 1, in.readInt() == 1, in.readArrayList(InnerjamPage.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_InnerjamPage[] newArray(int size) {
            return new AutoValue_InnerjamPage[size];
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_InnerjamPage(String logToken, String moduleToken, List<InnerjamCluster> clusterList, int pageDisplayType, String a11yText, String title, int titleColor, int underlineColor, int paginationActiveColor, int paginationInactiveColor, String subtitle, int subtitleColor, int backgroundColor, String backgroundArtUrl, boolean showShuffleButton, boolean isLandingPage, List<TextButtonDescriptor> textButtons) {
        super(logToken, moduleToken, clusterList, pageDisplayType, a11yText, title, titleColor, underlineColor, paginationActiveColor, paginationInactiveColor, subtitle, subtitleColor, backgroundColor, backgroundArtUrl, showShuffleButton, isLandingPage, textButtons);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        if (getLogToken() == null) {
            dest.writeInt(1);
        } else {
            dest.writeInt(0);
            dest.writeString(getLogToken());
        }
        if (getModuleToken() == null) {
            dest.writeInt(1);
        } else {
            dest.writeInt(0);
            dest.writeString(getModuleToken());
        }
        dest.writeList(getClusterList());
        dest.writeInt(getPageDisplayType());
        if (getA11yText() == null) {
            dest.writeInt(1);
        } else {
            dest.writeInt(0);
            dest.writeString(getA11yText());
        }
        if (getTitle() == null) {
            dest.writeInt(1);
        } else {
            dest.writeInt(0);
            dest.writeString(getTitle());
        }
        dest.writeInt(getTitleColor());
        dest.writeInt(getUnderlineColor());
        dest.writeInt(getPaginationActiveColor());
        dest.writeInt(getPaginationInactiveColor());
        if (getSubtitle() == null) {
            dest.writeInt(1);
        } else {
            dest.writeInt(0);
            dest.writeString(getSubtitle());
        }
        dest.writeInt(getSubtitleColor());
        dest.writeInt(getBackgroundColor());
        if (getBackgroundArtUrl() == null) {
            dest.writeInt(1);
        } else {
            dest.writeInt(0);
            dest.writeString(getBackgroundArtUrl());
        }
        dest.writeInt(getShowShuffleButton() ? 1 : 0);
        dest.writeInt(getIsLandingPage() ? 1 : 0);
        dest.writeList(getTextButtons());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
