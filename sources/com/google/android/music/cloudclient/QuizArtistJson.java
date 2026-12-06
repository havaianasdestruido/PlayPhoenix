package com.google.android.music.cloudclient;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class QuizArtistJson extends GenericJson {
    @Key("artistArtRef")
    public String mArtistArtUrl;
    @Key("id")
    public String mArtistId;
    @Key("name")
    public String mName;

    public static ArrayList<ParcelableQuizArtist> toParcelableArrayList(ArrayList<QuizArtistJson> array) {
        if (array == null) {
            return null;
        }
        ArrayList<ParcelableQuizArtist> arrayList = new ArrayList<>(array.size());
        Iterator<QuizArtistJson> it = array.iterator();
        while (it.hasNext()) {
            QuizArtistJson next = it.next();
            arrayList.add(new ParcelableQuizArtist(next.mName, next.mArtistId, next.mArtistArtUrl));
        }
        return arrayList;
    }

    public static ArrayList<QuizArtistJson> fromParcelableArrayList(ArrayList<ParcelableQuizArtist> array) {
        if (array == null) {
            return null;
        }
        ArrayList<QuizArtistJson> arrayList = new ArrayList<>(array.size());
        Iterator<ParcelableQuizArtist> it = array.iterator();
        while (it.hasNext()) {
            ParcelableQuizArtist next = it.next();
            QuizArtistJson quizArtistJson = new QuizArtistJson();
            quizArtistJson.mName = next.name;
            quizArtistJson.mArtistId = next.artistId;
            quizArtistJson.mArtistArtUrl = next.artistArtUrl;
            arrayList.add(quizArtistJson);
        }
        return arrayList;
    }

    /* loaded from: classes.dex */
    public static class ParcelableQuizArtist implements Parcelable {
        public static final Parcelable.Creator<ParcelableQuizArtist> CREATOR = new Parcelable.Creator<ParcelableQuizArtist>() { // from class: com.google.android.music.cloudclient.QuizArtistJson.ParcelableQuizArtist.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ParcelableQuizArtist createFromParcel(Parcel source) {
                return new ParcelableQuizArtist(source);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ParcelableQuizArtist[] newArray(int size) {
                return new ParcelableQuizArtist[size];
            }
        };
        public String artistArtUrl;
        public String artistId;
        public String name;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        ParcelableQuizArtist(String name, String artistId, String artistArtUrl) {
            this.name = name;
            this.artistId = artistId;
            this.artistArtUrl = artistArtUrl;
        }

        private ParcelableQuizArtist(Parcel parcel) {
            this.name = parcel.readString();
            this.artistId = parcel.readString();
            this.artistArtUrl = parcel.readString();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.name);
            dest.writeString(this.artistId);
            dest.writeString(this.artistArtUrl);
        }
    }
}
