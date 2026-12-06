package com.google.android.music.tombstone;

import android.content.DialogInterface;

/* loaded from: classes.dex */
final /* synthetic */ class TombstoneWebViewActivity$WebAppInterface$$Lambda$1 implements DialogInterface.OnClickListener {
    static final DialogInterface.OnClickListener $instance = new TombstoneWebViewActivity$WebAppInterface$$Lambda$1();

    private TombstoneWebViewActivity$WebAppInterface$$Lambda$1() {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        dialogInterface.cancel();
    }
}
