package com.google.android.music.cloudclient;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import java.util.List;

/* loaded from: classes.dex */
public class GetNewReleaseGenresResponseJson extends GenericJson {
    @Key("genres")
    public List<GenreRefJson> mNewReleaseGenres;
}
