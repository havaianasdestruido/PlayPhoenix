package com.google.android.music.cloudclient;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class DeleteSuggestionRequest extends GenericJson {
    @Key("suggestions")
    public List<String> suggestions = new ArrayList();

    public byte[] serialize() throws IOException {
        return LegacyJsonUtils.toJsonByteArray(this);
    }

    public static byte[] serialize(String suggestion) throws IOException {
        DeleteSuggestionRequest deleteSuggestionRequest = new DeleteSuggestionRequest();
        deleteSuggestionRequest.suggestions.add(suggestion);
        return deleteSuggestionRequest.serialize();
    }
}
