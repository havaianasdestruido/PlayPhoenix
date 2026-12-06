package com.google.android.music.provider.repositories;

import android.content.Context;
import android.os.Bundle;
import com.google.android.music.provider.contracts.UserQuizContract;
import com.google.android.music.provider.utils.CallUtils;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes2.dex */
public class UserQuizContentProviderRepository {
    private CallUtils mCallUtils;

    public UserQuizContentProviderRepository(Context context) {
        this.mCallUtils = new CallUtils(context);
    }

    public boolean fetchAndSaveRecommendations(Collection<String> selectedGenreIds, Collection<String> selectedArtistIds, Collection<String> blacklistArtistIds) {
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("selected-genre-ids", collectionToArrayList(selectedGenreIds));
        bundle.putStringArrayList("selected-artist-ids", collectionToArrayList(selectedArtistIds));
        bundle.putStringArrayList("blacklist-artist-ids", collectionToArrayList(blacklistArtistIds));
        return this.mCallUtils.callWithBooleanReturnValue(UserQuizContract.CONTENT_URI, "user-quiz/fetch-and-save-recommendations", bundle);
    }

    private <T> ArrayList<T> collectionToArrayList(Collection<T> collection) {
        ArrayList<T> arrayList = new ArrayList<>();
        arrayList.addAll(collection);
        return arrayList;
    }
}
