package com.google.android.music.store.ids;

import android.content.Context;
import android.net.Uri;
import com.google.android.music.medialist.SongList;
import com.google.android.music.preferences.MusicPreferences;

/* loaded from: classes2.dex */
public class LuckyRadioCanonicalIdParser extends CanonicalIdParser {
    public LuckyRadioCanonicalIdParser(Context context, MusicPreferences musicPreferences) {
        super(context, musicPreferences);
    }

    @Override // com.google.android.music.store.ids.CanonicalIdParser
    public SongList getSongList(Uri canonicalId, boolean shouldFilter) {
        return null;
    }
}
