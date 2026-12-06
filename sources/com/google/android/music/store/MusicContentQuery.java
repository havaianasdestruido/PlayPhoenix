package com.google.android.music.store;

import android.net.Uri;
import android.os.CancellationSignal;

@Deprecated
/* loaded from: classes2.dex */
class MusicContentQuery {
    CancellationSignal cancellationSignal;
    String[] projectionIn;
    String selection;
    String[] selectionArgs;
    String sortOrder;
    Uri uri;

    /* JADX INFO: Access modifiers changed from: package-private */
    @Deprecated
    public MusicContentQuery(Uri uri, String[] projectionIn, String selection, String[] selectionArgs, String sortOrder, CancellationSignal cancellationSignal) {
        this.uri = uri;
        this.projectionIn = projectionIn;
        this.selection = selection;
        this.selectionArgs = selectionArgs;
        this.sortOrder = sortOrder;
        this.cancellationSignal = cancellationSignal;
    }
}
