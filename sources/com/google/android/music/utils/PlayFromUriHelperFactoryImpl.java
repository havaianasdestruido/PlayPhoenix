package com.google.android.music.utils;

import com.google.android.music.deeplink.PlayFromUriHelper;

/* loaded from: classes2.dex */
public class PlayFromUriHelperFactoryImpl implements PlayFromUriHelperFactory {
    @Override // com.google.android.music.utils.PlayFromUriHelperFactory
    public PlayFromUriHelper create() {
        return new PlayFromUriHelper();
    }
}
