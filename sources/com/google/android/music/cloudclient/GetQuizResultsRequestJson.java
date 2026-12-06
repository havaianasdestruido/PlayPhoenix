package com.google.android.music.cloudclient;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class GetQuizResultsRequestJson extends GenericJson {
    @Key("quiz_results")
    QuizResultsJson mRequest;

    public static byte[] serialize(Collection<String> selectedGenresIds, Collection<String> selectedArtistIds, Collection<String> artistBlackListIds) throws IOException {
        QuizResultsJson quizResultsJson = new QuizResultsJson();
        quizResultsJson.mSelectedGenres = new ArrayList();
        for (String str : selectedGenresIds) {
            QuizGenreJson quizGenreJson = new QuizGenreJson();
            quizGenreJson.mType = str;
            quizResultsJson.mSelectedGenres.add(quizGenreJson);
        }
        quizResultsJson.mSelectedArtistIds = new ArrayList();
        for (String str2 : selectedArtistIds) {
            quizResultsJson.mSelectedArtistIds.add(str2);
        }
        quizResultsJson.mUnselectedArtistIds = new ArrayList();
        for (String str3 : artistBlackListIds) {
            quizResultsJson.mUnselectedArtistIds.add(str3);
        }
        GetQuizResultsRequestJson getQuizResultsRequestJson = new GetQuizResultsRequestJson();
        getQuizResultsRequestJson.mRequest = quizResultsJson;
        return LegacyJsonUtils.toJsonByteArray(getQuizResultsRequestJson);
    }

    /* loaded from: classes.dex */
    private static class QuizResultsJson extends GenericJson {
        @Key("selected_artists")
        List<String> mSelectedArtistIds;
        @Key("selected_genres")
        List<QuizGenreJson> mSelectedGenres;
        @Key("unselected_artists")
        List<String> mUnselectedArtistIds;

        private QuizResultsJson() {
        }
    }
}
