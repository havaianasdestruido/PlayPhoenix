package com.google.android.music.search.models;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;


/* loaded from: classes2.dex */
public enum SearchSuggestionSource {
    UNKNOWN(0, PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SuggestionInfo.SuggestionSource.UNKNOWN_SUGGESTION_SOURCE, 0),
    HISTORICAL(2, PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SuggestionInfo.SuggestionSource.HISTORY, 2),
    LOCAL(3, PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SuggestionInfo.SuggestionSource.MY_LIBRARY, 0),
    POPULAR(1, PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SuggestionInfo.SuggestionSource.POPULAR_FROM_SERVER, 1);
    
    public final int canonicalValue;
    public final PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SuggestionInfo.SuggestionSource loggingValue;
    public final int serverValue;

    SearchSuggestionSource(int canonicalValue, PlayMusicLogClient.PlaylogMusicClientExtension.NavigationEventInfo.SearchInfo.SuggestionInfo.SuggestionSource loggingValue, int serverValue) {
        this.canonicalValue = canonicalValue;
        this.loggingValue = loggingValue;
        this.serverValue = serverValue;
    }

    public static SearchSuggestionSource fromCanonicalValue(int value) {
        if (value != 1) {
            if (value != 2) {
                if (value == 3) {
                    return LOCAL;
                }
                return UNKNOWN;
            }
            return HISTORICAL;
        }
        return POPULAR;
    }

    public static SearchSuggestionSource fromServerValue(int value) {
        if (value != 1) {
            if (value == 2) {
                return HISTORICAL;
            }
            return UNKNOWN;
        }
        return POPULAR;
    }
}
