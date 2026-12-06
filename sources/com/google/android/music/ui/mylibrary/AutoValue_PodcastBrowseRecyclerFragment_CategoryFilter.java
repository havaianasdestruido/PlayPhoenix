package com.google.android.music.ui.mylibrary;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class AutoValue_PodcastBrowseRecyclerFragment_CategoryFilter extends C$AutoValue_PodcastBrowseRecyclerFragment_CategoryFilter {
    public static final Parcelable.Creator<AutoValue_PodcastBrowseRecyclerFragment_CategoryFilter> CREATOR = new Parcelable.Creator<AutoValue_PodcastBrowseRecyclerFragment_CategoryFilter>() { // from class: com.google.android.music.ui.mylibrary.AutoValue_PodcastBrowseRecyclerFragment_CategoryFilter.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_PodcastBrowseRecyclerFragment_CategoryFilter createFromParcel(Parcel in) {
            return new AutoValue_PodcastBrowseRecyclerFragment_CategoryFilter(in.readString(), in.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_PodcastBrowseRecyclerFragment_CategoryFilter[] newArray(int size) {
            return new AutoValue_PodcastBrowseRecyclerFragment_CategoryFilter[size];
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_PodcastBrowseRecyclerFragment_CategoryFilter(String displayName, String id) {
        super(displayName, id);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(displayName());
        dest.writeString(id());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
