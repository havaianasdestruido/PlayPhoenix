package com.google.android.music.cloudclient;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.droidguard.DroidGuardClient;
import com.google.android.music.log.Log;
import com.google.android.music.utils.DebugUtils;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.UnmodifiableIterator;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes.dex */
public class MusicDroidGuardClient {
    static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.DROIDGUARD);
    private static final ImmutableList<String> URL_PARAMS_TO_PROTECT = ImmutableList.of("mjck", "songid", "wentryid", "sesstok");
    private final Context mContext;
    private final ExecutorService mExecutor;

    public MusicDroidGuardClient(final Context context, ExecutorService executorService) {
        this.mContext = context;
        this.mExecutor = executorService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ImmutableMap<String, String> getSnapShotArgsFromUrl(String url) {
        Uri parse = Uri.parse(url);
        ImmutableMap.Builder builder = new ImmutableMap.Builder();
        UnmodifiableIterator<String> it = URL_PARAMS_TO_PROTECT.iterator();
        while (it.hasNext()) {
            String next = it.next();
            String queryParameter = parse.getQueryParameter(next);
            if (!TextUtils.isEmpty(queryParameter)) {
                builder.put(next, queryParameter);
            }
        }
        return builder.build();
    }

    public String getDroidGuardResults(final String url) throws DroidGuardException {
        Future submit = this.mExecutor.submit(new Callable<String>() { // from class: com.google.android.music.cloudclient.MusicDroidGuardClient.1
            @Override // java.util.concurrent.Callable
            public String call() throws Exception {
                return DroidGuardClient.getResults(MusicDroidGuardClient.this.mContext, "music-play", MusicDroidGuardClient.this.getSnapShotArgsFromUrl(url));
            }
        });
        long currentTimeMillis = System.currentTimeMillis();
        try {
            try {
                try {
                    String str = (String) submit.get(120L, TimeUnit.MILLISECONDS);
                    if (!submit.isDone()) {
                        submit.cancel(true);
                    }
                    long currentTimeMillis2 = System.currentTimeMillis();
                    if (str != null) {
                        if (LOGV) {
                            StringBuilder sb = new StringBuilder(47);
                            sb.append("DG snapshot completed in ");
                            sb.append(currentTimeMillis2 - currentTimeMillis);
                            sb.append("ms");
                            Log.i("MusicDGClient", sb.toString());
                        }
                    } else if (LOGV) {
                        StringBuilder sb2 = new StringBuilder(47);
                        sb2.append("DG snapshot failed after ");
                        sb2.append(currentTimeMillis2 - currentTimeMillis);
                        sb2.append("ms");
                        Log.i("MusicDGClient", sb2.toString());
                    }
                    return str;
                } catch (InterruptedException e) {
                    Log.e("MusicDGClient", "DG Snapshot failed due to InterruptedException", e);
                    throw new DroidGuardException(DroidGuardException.FailureType.INTERRUPTED, e);
                } catch (ExecutionException e2) {
                    Log.e("MusicDGClient", "DG Snapshot failed due to ExecutionException", e2);
                    throw new DroidGuardException(DroidGuardException.FailureType.EXECUTION_EXCEPTION, e2);
                }
            } catch (TimeoutException e3) {
                if (LOGV) {
                    Log.w("MusicDGClient", "DG Snapshot failed due to timeout", e3);
                }
                throw new DroidGuardException(DroidGuardException.FailureType.TIMEOUT, e3);
            }
        } catch (Throwable th) {
            if (!submit.isDone()) {
                submit.cancel(true);
            }
            long currentTimeMillis3 = System.currentTimeMillis();
            if (LOGV) {
                StringBuilder sb3 = new StringBuilder(47);
                sb3.append("DG snapshot failed after ");
                sb3.append(currentTimeMillis3 - currentTimeMillis);
                sb3.append("ms");
                Log.i("MusicDGClient", sb3.toString());
            }
            throw th;
        }
    }

    /* loaded from: classes.dex */
    public static class DroidGuardException extends Exception {
        public final FailureType failureType;

        /* loaded from: classes.dex */
        public enum FailureType {
            UNKNOWN_FAILURE,
            TIMEOUT,
            INTERRUPTED,
            EXECUTION_EXCEPTION
        }

        public DroidGuardException(FailureType failureType, Throwable cause) {
            super(cause);
            this.failureType = failureType;
        }
    }
}
