package com.google.android.libraries.directboot;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* loaded from: classes.dex */
public final class DirectBootHelperService extends Service {
    private DirectBootHelperService() {
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }
}
