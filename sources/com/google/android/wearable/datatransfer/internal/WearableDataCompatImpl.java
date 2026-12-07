package com.google.android.wearable.datatransfer.internal;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.api.Releasable;
import com.google.android.wearable.datatransfer.WearableDataCompat;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public interface WearableDataCompatImpl {

    /* loaded from: classes2.dex */
    public interface ICancelToken {
        void cancel();
    }

    /* loaded from: classes2.dex */
    public static abstract class AbstractPendingResult<R> implements WearableDataCompat.PendingResult<R> {
        private WearableDataCompat.ResultCallback<? super R> mCallback;
        private ICancelToken mCancelToken;
        private boolean mCanceled;
        private volatile boolean mConsumed;
        private final CallbackHandler<R> mHandler;
        private volatile R mResult;
        private boolean mTimedOutOrInterrupted;
        private final Object mSyncToken = new Object();
        private final CountDownLatch mLatch = new CountDownLatch(1);

        protected abstract R createFailedResult(int commonStatusCode);

        public AbstractPendingResult(Looper looper) {
            this.mHandler = new CallbackHandler<>(looper);
        }

        public final boolean isReady() {
            return this.mLatch.getCount() == 0;
        }

        private R get() {
            R r;
            synchronized (this.mSyncToken) {
                Preconditions.checkState(!this.mConsumed, "Result has already been consumed.");
                Preconditions.checkState(isReady(), "Result is not ready.");
                r = this.mResult;
                consumeResult();
            }
            return r;
        }

        @Override // com.google.android.wearable.datatransfer.WearableDataCompat.PendingResult
        public final R await(long time, TimeUnit units) {
            Preconditions.checkState(time <= 0 || Looper.myLooper() != Looper.getMainLooper(), "await must not be called on the UI thread when time is greater than zero.");
            Preconditions.checkState(true ^ this.mConsumed, "Result has already been consumed.");
            try {
                if (!this.mLatch.await(time, units)) {
                    setTimeoutResult();
                }
            } catch (InterruptedException e) {
                setInterruptedResult();
            }
            Preconditions.checkState(isReady(), "Result is not ready.");
            return get();
        }

        public void setCancelToken(ICancelToken cancelToken) {
            synchronized (this.mSyncToken) {
                this.mCancelToken = cancelToken;
            }
        }

        public final void setResult(R result) {
            synchronized (this.mSyncToken) {
                if (!this.mTimedOutOrInterrupted && !this.mCanceled) {
                    boolean z = true;
                    Preconditions.checkState(!isReady(), "Results have already been set");
                    if (this.mConsumed) {
                        z = false;
                    }
                    Preconditions.checkState(z, "Result has already been consumed");
                    setResultAndNotifyListeners(result);
                    return;
                }
                maybeReleaseResult(result);
            }
        }

        protected void consumeResult() {
            this.mConsumed = true;
            this.mResult = null;
            this.mCallback = null;
        }

        private void setInterruptedResult() {
            synchronized (this.mSyncToken) {
                if (!isReady()) {
                    setResult(createFailedResult(14));
                    this.mTimedOutOrInterrupted = true;
                }
            }
        }

        void setTimeoutResult() {
            synchronized (this.mSyncToken) {
                if (!isReady()) {
                    setResult(createFailedResult(15));
                    this.mTimedOutOrInterrupted = true;
                }
            }
        }

        private void setResultAndNotifyListeners(R result) {
            this.mResult = result;
            this.mCancelToken = null;
            this.mLatch.countDown();
            if (this.mCallback != null) {
                this.mHandler.removeTimeoutMessages();
                if (!this.mCanceled) {
                    this.mHandler.sendResultCallback(this.mCallback, get());
                }
            }
        }

        private void maybeReleaseResult(R result) {
            if (result instanceof Releasable) {
                try {
                    ((Releasable) result).release();
                } catch (RuntimeException e) {
                    String valueOf = String.valueOf(result);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 18);
                    sb.append("Unable to release ");
                    sb.append(valueOf);
                    Log.w("AbstractPendingResult", sb.toString(), e);
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class CallbackHandler<R> extends Handler {
        public CallbackHandler() {
            this(Looper.getMainLooper());
        }

        public CallbackHandler(Looper looper) {
            super(looper);
        }

        public void sendResultCallback(WearableDataCompat.ResultCallback<? super R> callback, R result) {
            sendMessage(obtainMessage(1, new Pair(callback, result)));
        }

        public void removeTimeoutMessages() {
            removeMessages(2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            int i = msg.what;
            if (i == 1) {
                Pair pair = (Pair) msg.obj;
                deliverResultCallback((WearableDataCompat.ResultCallback) pair.first, (R) pair.second);
            } else if (i == 2) {
                ((AbstractPendingResult) msg.obj).setTimeoutResult();
            } else {
                Log.wtf("CallbackHandler", "Don't know how to handle this message.");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        void deliverResultCallback(WearableDataCompat.ResultCallback<? super R> callback, R result) {
            try {
                callback.onResult(result);
            } catch (RuntimeException e) {
                maybeReleaseResult(result);
                throw e;
            }
        }

        private void maybeReleaseResult(R result) {
            if (result instanceof Releasable) {
                try {
                    ((Releasable) result).release();
                } catch (RuntimeException e) {
                    String valueOf = String.valueOf(result);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 18);
                    sb.append("Unable to release ");
                    sb.append(valueOf);
                    Log.w("CallbackHandler", sb.toString(), e);
                }
            }
        }
    }
}
