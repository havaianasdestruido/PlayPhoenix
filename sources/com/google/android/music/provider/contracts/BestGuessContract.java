package com.google.android.music.provider.contracts;

import android.net.Uri;
import com.google.android.music.store.MusicContent;

/* loaded from: classes2.dex */
public final class BestGuessContract {
    public static final Uri CONTENT_URI = Uri.withAppendedPath(MusicContent.CONTENT_URI, "bestguess");

    public static int getItemTypeFromServerType(int serverType) {
        if (serverType != 1) {
            if (serverType != 2) {
                return serverType != 3 ? 0 : 2;
            }
            return 1;
        }
        return 3;
    }
}
