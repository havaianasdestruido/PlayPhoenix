package com.google.android.music.soundsearch;

import android.content.Intent;
import android.net.Uri;
import com.google.android.music.provider.contracts.SoundSearchContract;

/* loaded from: classes2.dex */
public class SoundSearchResults {
    public static Uri fromIntentResult(Intent result) {
        if (result == null) {
            return SoundSearchContract.getUri(SoundSearchContract.SoundSearchResultStatus.CANCELED, null);
        }
        if (!result.hasExtra("android.speech.extra.URL")) {
            return SoundSearchContract.getUri(SoundSearchContract.SoundSearchResultStatus.COMPLETED_WITHOUT_MATCH, null);
        }
        String stringExtra = result.getStringExtra("android.speech.extra.URL");
        String lastPathSegment = stringExtra.isEmpty() ? null : Uri.parse(stringExtra).getLastPathSegment();
        if (lastPathSegment == null) {
            return SoundSearchContract.getUri(SoundSearchContract.SoundSearchResultStatus.OTHER_FAILURE, null);
        }
        return SoundSearchContract.getUri(SoundSearchContract.SoundSearchResultStatus.COMPLETED_WITH_MATCH, lastPathSegment);
    }

    public static Uri newEmpty() {
        return SoundSearchContract.getUri(SoundSearchContract.SoundSearchResultStatus.EMPTY, null);
    }

    public static String getMetajamId(Uri soundSearchResultUri) {
        if (soundSearchResultUri == null) {
            return null;
        }
        return soundSearchResultUri.getQueryParameter("metajamId");
    }

    public static boolean isSuccessfulMatch(Uri soundSearchResultUri) {
        return soundSearchResultUri != null && soundSearchResultUri.getQueryParameter("resultStatus").equals(SoundSearchContract.SoundSearchResultStatus.COMPLETED_WITH_MATCH.name());
    }

    public static boolean isEmpty(Uri soundSearchResultUri) {
        return soundSearchResultUri != null && soundSearchResultUri.getQueryParameter("resultStatus").equals(SoundSearchContract.SoundSearchResultStatus.EMPTY.name());
    }

    public static boolean isCanceled(Uri soundSearchResultUri) {
        return soundSearchResultUri != null && soundSearchResultUri.getQueryParameter("resultStatus").equals(SoundSearchContract.SoundSearchResultStatus.CANCELED.name());
    }
}
