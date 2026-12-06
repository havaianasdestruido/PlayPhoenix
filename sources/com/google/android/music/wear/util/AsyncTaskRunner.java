package com.google.android.music.wear.util;

import android.os.AsyncTask;

/* loaded from: classes2.dex */
public interface AsyncTaskRunner {
    <Params> void execute(String tag, AsyncTask<Params, ?, ?> asyncTask, Params... params);
}
