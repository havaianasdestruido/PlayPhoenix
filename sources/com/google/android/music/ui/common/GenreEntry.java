package com.google.android.music.ui.common;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.music.cloudclient.GenreRefJson;
import com.google.android.music.utils.async.ContextAwareRunnable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class GenreEntry implements Parcelable {
    public static Parcelable.Creator<GenreEntry> CREATOR = new Parcelable.Creator<GenreEntry>() { // from class: com.google.android.music.ui.common.GenreEntry.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GenreEntry createFromParcel(Parcel parcel) {
            String readString = parcel.readString();
            if (TextUtils.isEmpty(readString)) {
                readString = null;
            }
            return new GenreEntry(readString, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GenreEntry[] newArray(int i) {
            return new GenreEntry[i];
        }
    };
    public final String genreId;
    public final String genreTitle;

    /* loaded from: classes2.dex */
    public interface GetGenreEntriesCallback {
        void setGenreEntries(List<GenreEntry> entries);
    }

    public static GenreEntry getRootGenre(Context context, int titleId) {
        return new GenreEntry(null, context.getString(titleId));
    }

    public GenreEntry(String genreId, String genreTitle) {
        this.genreId = genreId;
        this.genreTitle = genreTitle;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        String str = this.genreId;
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        parcel.writeString(str);
        parcel.writeString(this.genreTitle);
    }

    public String toString() {
        return this.genreTitle;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        GenreEntry genreEntry = (GenreEntry) o;
        String str = this.genreId;
        if (str == null ? genreEntry.genreId != null : !str.equals(genreEntry.genreId)) {
            return false;
        }
        return this.genreTitle.equals(genreEntry.genreTitle);
    }

    public int hashCode() {
        String str = this.genreId;
        return ((str != null ? str.hashCode() : 0) * 31) + this.genreTitle.hashCode();
    }

    /* loaded from: classes2.dex */
    public static abstract class GenreFetcherRunnable extends ContextAwareRunnable<List<GenreRefJson>> {
        protected final String TAG;
        private GetGenreEntriesCallback mGetGenreEntriesCallback;
        private int mRootGenreTitleId;

        protected abstract List<GenreRefJson> fetchGenres(Context context);

        public GenreFetcherRunnable(Context context, GetGenreEntriesCallback getGenreEntriesCallback, int rootGenreTitleId) {
            super(context);
            this.TAG = "GenreFetcherRunnable";
            this.mGetGenreEntriesCallback = getGenreEntriesCallback;
            this.mRootGenreTitleId = rootGenreTitleId;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.music.utils.async.ContextAwareRunnable
        public List<GenreRefJson> runInBackground(Context context) {
            return fetchGenres(context);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.music.utils.async.ContextAwareRunnable
        public void runInForeground(Context context, List<GenreRefJson> genreRefs) {
            ArrayList arrayList = new ArrayList();
            if (genreRefs != null && !genreRefs.isEmpty()) {
                arrayList.add(GenreEntry.getRootGenre(context, this.mRootGenreTitleId));
                for (GenreRefJson genreRefJson : genreRefs) {
                    arrayList.add(new GenreEntry(genreRefJson.mId, genreRefJson.mTitle));
                }
            } else {
                Log.w("GenreFetcherRunnable", "No genres available");
            }
            this.mGetGenreEntriesCallback.setGenreEntries(arrayList);
        }
    }
}
