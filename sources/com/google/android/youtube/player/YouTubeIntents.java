package com.google.android.youtube.player;

import android.content.Context;
import android.content.Intent;
import com.google.android.youtube.player.internal.z;

/* loaded from: classes2.dex */
public final class YouTubeIntents {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static Intent a(Intent intent, Context context) {
        intent.putExtra("app_package", context.getPackageName()).putExtra("app_version", z.d(context)).putExtra("client_library_version", z.a());
        return intent;
    }
}
