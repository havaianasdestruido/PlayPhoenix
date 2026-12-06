package com.google.android.music.search;

import com.google.android.music.search.FirebaseLocalSearchSuggestHandler;

/* loaded from: classes2.dex */
final /* synthetic */ class FirebaseLocalSearchSuggestHandler$$Lambda$0 implements FirebaseLocalSearchSuggestHandler.DataConverter {
    static final FirebaseLocalSearchSuggestHandler.DataConverter $instance = new FirebaseLocalSearchSuggestHandler$$Lambda$0();

    private FirebaseLocalSearchSuggestHandler$$Lambda$0() {
    }

    @Override // com.google.android.music.search.FirebaseLocalSearchSuggestHandler.DataConverter
    public Object getValue(FirebaseLocalSearchSuggestHandler.ThingMap thingMap, String str) {
        Object string;
        string = thingMap.getString("name", "");
        return string;
    }
}
