package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Releasable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.BuildConstants;
import com.google.android.gms.common.internal.ICancelToken;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.libs.punchclock.threads.Propagation;
import com.google.android.gms.libs.punchclock.threads.TracingHandler;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public abstract class BasePendingResult<R extends Result> extends PendingResult<R> {
    static final ThreadLocal<Boolean> sTransformRunning = new ThreadLocal<Boolean>() { // from class: com.google.android.gms.common.api.internal.BasePendingResult.1
        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.lang.ThreadLocal
        public Boolean initialValue() {
            return false;
        }
    };
    private ResultCallback<? super R> mCallback;
    private ICancelToken mCancelToken;
    private boolean mCanceled;
    private volatile boolean mConsumed;
    private boolean mForcedFailure;
    private R mResult;
    private BasePendingResult<R>.ReleasableResultGuardian mResultGuardian;
    private Status mStatus;
    private final Object mSyncToken = new Object();
    private final CountDownLatch mLatch = new CountDownLatch(1);
    private final ArrayList<PendingResult.StatusListener> mStatusListeners = new ArrayList<>();
    private final AtomicReference<UnconsumedApiCalls$ResultConsumedCallback> mConsumedCallback = new AtomicReference<>();
    private boolean mIsInChain = false;
    protected final CallbackHandler<R> mHandler = new CallbackHandler<>(Looper.getMainLooper());
    protected final WeakReference<GoogleApiClient> mApiClient = new WeakReference<>(null);

    /* loaded from: classes.dex */
    public class CallbackHandler<R extends Result> extends TracingHandler {
        public CallbackHandler() {
            this(Looper.getMainLooper());
        }

        public CallbackHandler(Looper looper) {
            super(looper);
        }

        protected void deliverResultCallback(ResultCallback<? super R> resultCallback, R r) {
            try {
                resultCallback.onResult(r);
            } catch (RuntimeException e) {
                BasePendingResult.maybeReleaseResult(r);
                throw e;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 1:
                    Pair pair = (Pair) message.obj;
                    deliverResultCallback((ResultCallback) pair.first, (Result) pair.second);
                    return;
                case 2:
                    ((BasePendingResult) message.obj).forceFailureUnlessReady(Status.RESULT_TIMEOUT);
                    return;
                default:
                    Log.wtf("BasePendingResult", new StringBuilder(45).append("Don't know how to handle message: ").append(message.what).toString(), new Exception());
                    return;
            }
        }

        public void removeTimeoutMessages() {
            removeMessages(2);
        }

        public void sendResultCallback(ResultCallback<? super R> resultCallback, R r) {
            sendMessage(obtainMessage(1, new Pair((ResultCallback) Preconditions.checkNotNull(BasePendingResult.traceResultCallback(resultCallback)), r)));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public final class ReleasableResultGuardian {
        private ReleasableResultGuardian() {
        }

        protected void finalize() {
            BasePendingResult.maybeReleaseResult(BasePendingResult.this.mResult);
            super.finalize();
        }
    }

    @Deprecated
    BasePendingResult() {
    }

    private R get() {
        R r;
        synchronized (this.mSyncToken) {
            Preconditions.checkState(!this.mConsumed, "Result has already been consumed.");
            Preconditions.checkState(isReady(), "Result is not ready.");
            r = this.mResult;
            this.mResult = null;
            this.mCallback = null;
            this.mConsumed = true;
        }
        onResultConsumed();
        return (R) Preconditions.checkNotNull(r);
    }

    public static void maybeReleaseResult(Result result) {
        if (result instanceof Releasable) {
            try {
                ((Releasable) result).release();
            } catch (RuntimeException e) {
                String valueOf = String.valueOf(result);
                Log.w("BasePendingResult", new StringBuilder(String.valueOf(valueOf).length() + 18).append("Unable to release ").append(valueOf).toString(), e);
            }
        }
    }

    private void onResultConsumed() {
        UnconsumedApiCalls$ResultConsumedCallback andSet = this.mConsumedCallback.getAndSet(null);
        if (andSet != null) {
            andSet.onConsumed(this);
        }
    }

    private void setResultAndNotifyListeners(R r) {
        this.mResult = r;
        this.mStatus = r.getStatus();
        this.mCancelToken = null;
        this.mLatch.countDown();
        if (this.mCanceled) {
            this.mCallback = null;
        } else {
            ResultCallback<? super R> resultCallback = this.mCallback;
            if (resultCallback != null) {
                this.mHandler.removeTimeoutMessages();
                this.mHandler.sendResultCallback(resultCallback, get());
            } else if (this.mResult instanceof Releasable) {
                this.mResultGuardian = new ReleasableResultGuardian();
            }
        }
        ArrayList<PendingResult.StatusListener> arrayList = this.mStatusListeners;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            arrayList.get(i).onComplete(this.mStatus);
        }
        this.mStatusListeners.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <R extends Result> ResultCallback<R> traceResultCallback(final ResultCallback<R> resultCallback) {
        Propagation propagation;
        if (!BuildConstants.IS_PACKAGE_SIDE || resultCallback == null) {
            return resultCallback;
        }
        propagation = Propagation.Holder.instance;
        final Propagation.TraceResumer strongTrace = propagation.getStrongTrace();
        return new ResultCallback(strongTrace, resultCallback) { // from class: com.google.android.gms.common.api.internal.BasePendingResult$$Lambda$0
            private final Propagation.TraceResumer arg$1;
            private final ResultCallback arg$2;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = strongTrace;
                this.arg$2 = resultCallback;
            }

            @Override // com.google.android.gms.common.api.ResultCallback
            public void onResult(Result result) {
                this.arg$1.run(new Runnable(this.arg$2, result) { // from class: com.google.android.gms.common.api.internal.BasePendingResult$$Lambda$3
                    private final ResultCallback arg$1;
                    private final Result arg$2;

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.arg$1 = r1;
                        this.arg$2 = result;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        this.arg$1.onResult(this.arg$2);
                    }
                });
            }
        };
    }

    boolean allowMultipleSetResult() {
        throw null;
    }

    protected abstract R createFailedResult(Status status);

    @Deprecated
    public final void forceFailureUnlessReady(Status status) {
        synchronized (this.mSyncToken) {
            if (!isReady()) {
                setResult(createFailedResult(status));
                this.mForcedFailure = true;
            }
        }
    }

    public final boolean isReady() {
        return this.mLatch.getCount() == 0;
    }

    public final void setResult(R r) {
        synchronized (this.mSyncToken) {
            if (!this.mForcedFailure && !this.mCanceled && (!isReady() || !allowMultipleSetResult())) {
                Preconditions.checkState(!isReady(), "Results have already been set");
                Preconditions.checkState(!this.mConsumed, "Result has already been consumed");
                setResultAndNotifyListeners(r);
                return;
            }
            maybeReleaseResult(r);
        }
    }
}
