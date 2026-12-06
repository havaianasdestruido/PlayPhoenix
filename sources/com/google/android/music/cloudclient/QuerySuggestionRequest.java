package com.google.android.music.cloudclient;

import java.io.IOException;
import java.util.List;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class QuerySuggestionRequest extends GenericJson {
    @Key("capabilities")
    public SuggestCapabilities capabilities;
    @Key("query")
    public String query;

    /* loaded from: classes.dex */
    public static class SuggestCapabilities extends GenericJson {
        @Key("content_types")
        public List<Integer> contentTypes;
        @Key("entity_suggest")
        public boolean entitySuggest;
    }

    public byte[] serialize() throws IOException {
        return LegacyJsonUtils.toJsonByteArray(this);
    }

    public static byte[] serialize(String query, SuggestCapabilities capabilities) throws IOException {
        QuerySuggestionRequest querySuggestionRequest = new QuerySuggestionRequest();
        querySuggestionRequest.query = query;
        querySuggestionRequest.capabilities = capabilities;
        return querySuggestionRequest.serialize();
    }
}
