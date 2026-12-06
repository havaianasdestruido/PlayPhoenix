package com.google.android.music.cloudclient;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class GetRecommendedArtistsRequestJson extends GenericJson {
    @Key("artist_blacklist")
    List<String> mArtistBlackListIds;
    @Key("selected_artists")
    List<String> mSelectedArtistIds;
    @Key("selected_genres")
    List<QuizGenreJson> mSelectedGenres;

    public static byte[] serialize(Collection<String> selectedGenresIds, Collection<String> selectedArtistIds, Collection<String> artistBlackListIds) throws IOException {
        GetRecommendedArtistsRequestJson getRecommendedArtistsRequestJson = new GetRecommendedArtistsRequestJson();
        ArrayList arrayList = new ArrayList();
        for (String str : selectedGenresIds) {
            QuizGenreJson quizGenreJson = new QuizGenreJson();
            quizGenreJson.mType = str;
            arrayList.add(quizGenreJson);
        }
        getRecommendedArtistsRequestJson.mSelectedGenres = arrayList;
        ArrayList arrayList2 = new ArrayList();
        for (String str2 : selectedArtistIds) {
            arrayList2.add(str2);
        }
        getRecommendedArtistsRequestJson.mSelectedArtistIds = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        for (String str3 : artistBlackListIds) {
            arrayList3.add(str3);
        }
        getRecommendedArtistsRequestJson.mArtistBlackListIds = arrayList3;
        return LegacyJsonUtils.toJsonByteArray(getRecommendedArtistsRequestJson);
    }
}
