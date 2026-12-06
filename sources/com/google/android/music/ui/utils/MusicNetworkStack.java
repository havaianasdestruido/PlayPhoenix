package com.google.android.music.ui.utils;

import android.content.Context;
import com.google.android.music.utils.IOUtils;
import com.google.android.play.image.BasicBitmapLoader;
import com.google.android.play.image.BitmapLoader;
import com.google.android.play.utils.NetworkInfoUtil;
import com.google.android.play.utils.PlayCommonNetworkStack;

/* loaded from: classes2.dex */
public class MusicNetworkStack extends PlayCommonNetworkStack {
    private final BitmapLoader mWrappedLoader;

    public MusicNetworkStack(Context context, NetworkInfoUtil.NetworkInfoCache cache, boolean clearCache) {
        super(context, cache, clearCache);
        this.mWrappedLoader = new BasicBitmapLoader(null, 0, 0, null) { // from class: com.google.android.music.ui.utils.MusicNetworkStack.1
            @Override // com.google.android.play.image.BasicBitmapLoader, com.google.android.play.image.BitmapLoader
            public BitmapLoader.BitmapContainer get(String requestUrl, final int requestWidth, final int requestHeight, boolean useCachedPlaceholder, final BitmapLoader.BitmapLoadedHandler bitmapLoadedHandler, final boolean skipImageCache) {
                return MusicNetworkStack.this.getOriginalBitmapLoader().get(IOUtils.rewriteArtUri(requestUrl), requestWidth, requestHeight, useCachedPlaceholder, bitmapLoadedHandler, skipImageCache);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public BitmapLoader getOriginalBitmapLoader() {
        return super.getBitmapLoader();
    }

    @Override // com.google.android.play.utils.PlayCommonNetworkStack
    public BitmapLoader getBitmapLoader() {
        return this.mWrappedLoader;
    }
}
