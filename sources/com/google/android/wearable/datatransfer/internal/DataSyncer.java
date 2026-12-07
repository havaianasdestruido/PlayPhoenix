package com.google.android.wearable.datatransfer.internal;

import android.util.Log;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.wearable.datatransfer.Connection;
import com.google.android.wearable.datatransfer.DataTransferApi;
import com.google.android.wearable.datatransfer.WearableData;
import com.google.android.wearable.datatransfer.WearableDataApiClient;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class DataSyncer implements Callable<DataSyncer.Result> {
    private final GoogleApiClient mApiClient;
    private boolean mCancelled;
    private final WearableDataApiClient mClient;
    private final Object mLock = new Object();
    private final PeerProvider mPeerProvider;
    private Thread mProcessingThread;
    private final DataSyncRequest mRequest;
    private final RetryPolicy mRetryPolicy;

    public DataSyncer(GoogleApiClient apiClient, WearableDataApiClient client, DataSyncRequest request, PeerProvider peerProvider, RetryPolicy retryPolicy) {
        this.mApiClient = (GoogleApiClient) Preconditions.checkNotNull(apiClient, "apiClient");
        this.mClient = (WearableDataApiClient) Preconditions.checkNotNull(client, "client");
        this.mRequest = (DataSyncRequest) Preconditions.checkNotNull(request, "request");
        this.mPeerProvider = (PeerProvider) Preconditions.checkNotNull(peerProvider, "peerProvider");
        this.mRetryPolicy = (RetryPolicy) Preconditions.checkNotNull(retryPolicy, "retryPolicy");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public Result call() {
        synchronized (this.mLock) {
            if (this.mCancelled) {
                Thread.currentThread().interrupt();
                return Result.forInterrupted();
            }
            this.mProcessingThread = Thread.currentThread();
            return download();
        }
    }

    private Result download() {
        Closeable closeable;
        Connection connection;
        byte[] bArr = new byte[1024];
        InputStream inputStream = null;
        try {
            if (Thread.currentThread().isInterrupted()) {
                Result forInterrupted = Result.forInterrupted();
                Utils.closeQuietly(null);
                Utils.closeQuietly(null);
                Utils.closeQuietly(null);
                return forInterrupted;
            }
            long length = this.mRequest.targetFile.length();
            DataTransferApi.OpenConnectionResult openRemoteConnection = openRemoteConnection(length);
            if (openRemoteConnection.getCommonStatusCode() == 14) {
                Thread.currentThread().interrupt();
                Result forInterrupted2 = Result.forInterrupted();
                Utils.closeQuietly(null);
                Utils.closeQuietly(null);
                Utils.closeQuietly(null);
                return forInterrupted2;
            }
            boolean z = true;
            if (openRemoteConnection.getCommonStatusCode() != 0) {
                Log.w("DataSyncer", "Failed to open connection");
                try {
                    z = true ^ this.mPeerProvider.isPeerConnected(this.mApiClient, this.mRequest.remoteNodeId);
                } catch (InterruptedException e) {
                    if (DebugLog.isLoggable("DataSyncer")) {
                        Log.d("DataSyncer", "interrupted while querying for connected peers", e);
                    }
                    Result forInterrupted3 = Result.forInterrupted();
                    Utils.closeQuietly(null);
                    Utils.closeQuietly(null);
                    Utils.closeQuietly(null);
                    return forInterrupted3;
                } catch (TimeoutException e2) {
                    Log.w("DataSyncer", "timed out while querying for connected peers");
                    if (DebugLog.isLoggable("DataSyncer")) {
                        Log.d("DataSyncer", "Timeout stack trace", e2);
                    }
                }
                if (z) {
                    Result forTransientFailure = Result.forTransientFailure(openRemoteConnection.getCommonStatusCode(), openRemoteConnection.getAppStatusCode());
                    Utils.closeQuietly(null);
                    Utils.closeQuietly(null);
                    Utils.closeQuietly(null);
                    return forTransientFailure;
                }
                Result forPermanentFailure = Result.forPermanentFailure(openRemoteConnection.getCommonStatusCode(), openRemoteConnection.getAppStatusCode());
                Utils.closeQuietly(null);
                Utils.closeQuietly(null);
                Utils.closeQuietly(null);
                return forPermanentFailure;
            } else if (Thread.currentThread().isInterrupted()) {
                Result forInterrupted4 = Result.forInterrupted();
                Utils.closeQuietly(null);
                Utils.closeQuietly(null);
                Utils.closeQuietly(null);
                return forInterrupted4;
            } else {
                connection = openRemoteConnection.getConnection();
                try {
                    if (connection == null) {
                        Log.e("DataSyncer", "Successful open connection, but connection is null");
                        Result forPermanentFailure2 = Result.forPermanentFailure(8, 0);
                        Utils.closeQuietly(null);
                        Utils.closeQuietly(connection);
                        Utils.closeQuietly(null);
                        return forPermanentFailure2;
                    }
                    InputStream inputStream2 = connection.getInputStream();
                    try {
                        if (Thread.currentThread().isInterrupted()) {
                            Result forInterrupted5 = Result.forInterrupted();
                            Utils.closeQuietly(inputStream2);
                            Utils.closeQuietly(connection);
                            Utils.closeQuietly(null);
                            return forInterrupted5;
                        } else if (this.mClient.getDataSyncDatabase().getRequest(this.mRequest.targetFile) == null) {
                            Result forInterrupted6 = Result.forInterrupted();
                            Utils.closeQuietly(inputStream2);
                            Utils.closeQuietly(connection);
                            Utils.closeQuietly(null);
                            return forInterrupted6;
                        } else {
                            try {
                                OutputStream openLocalFile = openLocalFile(connection.getSize(), length);
                                if (Thread.currentThread().isInterrupted()) {
                                    Result forInterrupted7 = Result.forInterrupted();
                                    Utils.closeQuietly(inputStream2);
                                    Utils.closeQuietly(connection);
                                    Utils.closeQuietly(openLocalFile);
                                    return forInterrupted7;
                                }
                                boolean z2 = false;
                                while (true) {
                                    try {
                                        int read = inputStream2.read(bArr);
                                        if (read == -1) {
                                            Result forSuccess = Result.forSuccess();
                                            Utils.closeQuietly(inputStream2);
                                            Utils.closeQuietly(connection);
                                            Utils.closeQuietly(openLocalFile);
                                            return forSuccess;
                                        } else if (Thread.currentThread().isInterrupted()) {
                                            Result forInterrupted8 = Result.forInterrupted();
                                            Utils.closeQuietly(inputStream2);
                                            Utils.closeQuietly(connection);
                                            Utils.closeQuietly(openLocalFile);
                                            return forInterrupted8;
                                        } else if (read != 0) {
                                            openLocalFile.write(bArr, 0, read);
                                            z2 = true;
                                        }
                                    } catch (IOException e3) {
                                        if (DataTransferApi.IOExceptionUtils.isExtendedIOException(e3) && DataTransferApi.IOExceptionUtils.isOpenError(e3)) {
                                            Result forPermanentFailure3 = Result.forPermanentFailure(13, DataTransferApi.IOExceptionUtils.getOpenErrorAppStatusCode(e3));
                                            Utils.closeQuietly(inputStream2);
                                            Utils.closeQuietly(connection);
                                            Utils.closeQuietly(openLocalFile);
                                            return forPermanentFailure3;
                                        }
                                        Result scheduleRetry = scheduleRetry(z2, e3);
                                        Utils.closeQuietly(inputStream2);
                                        Utils.closeQuietly(connection);
                                        Utils.closeQuietly(openLocalFile);
                                        return scheduleRetry;
                                    }
                                }
                            } catch (IOException e4) {
                                String valueOf = String.valueOf(e4.getMessage());
                                Log.w("DataSyncer", valueOf.length() != 0 ? "Failed to open target file: ".concat(valueOf) : new String("Failed to open target file: "));
                                Result forPermanentFailure4 = Result.forPermanentFailure(13, (DataTransferApi.IOExceptionUtils.isExtendedIOException(e4) && DataTransferApi.IOExceptionUtils.isOpenError(e4)) ? DataTransferApi.IOExceptionUtils.getOpenErrorAppStatusCode(e4) : 0);
                                Utils.closeQuietly(inputStream2);
                                Utils.closeQuietly(connection);
                                Utils.closeQuietly(null);
                                return forPermanentFailure4;
                            }
                        }
                    } catch (RuntimeException e5) {
                        closeable = null;
                        inputStream = inputStream2;
                        try {
                            Log.e("DataSyncer", "Unexpected exception while downloading", e5);
                            Result forPermanentFailure5 = Result.forPermanentFailure(8, 0);
                            Utils.closeQuietly(inputStream);
                            Utils.closeQuietly(connection);
                            Utils.closeQuietly(closeable);
                            return forPermanentFailure5;
                        } catch (Throwable th) {
                            th = th;
                            Utils.closeQuietly(inputStream);
                            Utils.closeQuietly(connection);
                            Utils.closeQuietly(closeable);
                            throw th;
                        }
                    } catch (Throwable th) {
                        closeable = null;
                        inputStream = inputStream2;
                        Utils.closeQuietly(inputStream);
                        Utils.closeQuietly(connection);
                        Utils.closeQuietly(closeable);
                        throw th;
                    }
                } catch (RuntimeException e6) {
                    /* JADX unused: e = e6; */
                    closeable = null;
                } catch (Throwable th3) {
                    /* JADX unused: th = th3; */
                    closeable = null;
                }
            }
        } catch (RuntimeException e7) {
            /* JADX unused: e = e7; */
            closeable = null;
            connection = null;
        } catch (Throwable th4) {
            /* JADX unused: th = th4; */
            closeable = null;
            connection = null;
        }
        return null;
    }

    public final void cancel() {
        synchronized (this.mLock) {
            this.mCancelled = true;
            if (this.mProcessingThread != null) {
                this.mProcessingThread.interrupt();
            }
        }
    }

    private DataTransferApi.OpenConnectionResult openRemoteConnection(long offset) {
        return WearableData.DataTransferApi.openConnection(this.mClient, this.mRequest.remoteNodeId, this.mRequest.path, offset).await(30000L, TimeUnit.MILLISECONDS);
    }

    private OutputStream openLocalFile(long transferSize, long offset) throws IOException {
        File parentFile = this.mRequest.targetFile.getParentFile();
        if (!parentFile.exists() && !parentFile.mkdirs()) {
            String valueOf = String.valueOf(parentFile.getAbsolutePath());
            throw new IOException(valueOf.length() != 0 ? "Unable to create directory ".concat(valueOf) : new String("Unable to create directory "));
        }
        checkAvailableSpaceInDirectory(parentFile, transferSize, offset);
        return new FileOutputStream(this.mRequest.targetFile, true);
    }

    private void checkAvailableSpaceInDirectory(File dir, long transferSize, long offset) throws IOException {
        long max = Math.max(transferSize - offset, 0L) + 157286400;
        long usableSpace = dir.getUsableSpace();
        if (usableSpace < max) {
            throw new IOException(String.format("Not enough space on partition to sync file. Required: %d bytes, usable: %d bytes.", Long.valueOf(max), Long.valueOf(usableSpace)));
        }
    }

    private Result scheduleRetry(boolean madeProgress, Throwable cause) {
        int i = madeProgress ? 0 : this.mRequest.retryCount;
        if (i >= this.mRetryPolicy.retryCountMax) {
            Log.w("DataSyncer", "error fetching data. aborting.");
            if (cause != null && DebugLog.isLoggable("DataSyncer")) {
                Log.d("DataSyncer", "Failure stack trace", cause);
            }
            return Result.forPermanentFailure(13, 0);
        }
        long retryDelayMillis = getRetryDelayMillis(this.mRequest.retryCount);
        long currentTimeMillis = System.currentTimeMillis() + retryDelayMillis;
        StringBuilder sb = new StringBuilder(65);
        sb.append("error fetching data. scheduling a retry in ");
        sb.append(retryDelayMillis);
        sb.append("ms");
        Log.w("DataSyncer", sb.toString());
        if (cause != null && DebugLog.isLoggable("DataSyncer")) {
            Log.d("DataSyncer", "Failure stack trace", cause);
        }
        this.mClient.getDataSyncDatabase().scheduleRetry(this.mRequest.targetFile, i + 1, currentTimeMillis);
        return Result.forTransientFailure(13, 0);
    }

    private long getRetryDelayMillis(int retryCount) {
        return this.mRetryPolicy.retryIntervalCalculator.getNextRetryDelay(retryCount);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class Result {
        public final int appStatusCode;
        public final int commonStatusCode;
        public final boolean interrupted;
        public final boolean permanentFailure;
        public final boolean success;

        static Result forSuccess() {
            return new Result(true, false, false, 0, 0);
        }

        static Result forPermanentFailure(int commonStatusCode, int appStatusCode) {
            return new Result(false, false, true, commonStatusCode, appStatusCode);
        }

        static Result forTransientFailure(int commonStatusCode, int appStatusCode) {
            return new Result(false, false, false, commonStatusCode, appStatusCode);
        }

        static Result forInterrupted() {
            return new Result(false, true, false, 0, 0);
        }

        private Result(boolean success, boolean interrupted, boolean permanentFailure, int commonStatusCode, int appStatusCode) {
            this.success = success;
            this.interrupted = interrupted;
            this.permanentFailure = permanentFailure;
            this.commonStatusCode = commonStatusCode;
            this.appStatusCode = appStatusCode;
        }

        public String toString() {
            boolean z = this.success;
            boolean z2 = this.interrupted;
            int i = this.commonStatusCode;
            int i2 = this.appStatusCode;
            StringBuilder sb = new StringBuilder(97);
            sb.append("Result{success=");
            sb.append(z);
            sb.append(", interrupted=");
            sb.append(z2);
            sb.append(", commonStatusCode=");
            sb.append(i);
            sb.append(", appStatusCode=");
            sb.append(i2);
            sb.append('}');
            return sb.toString();
        }
    }
}
