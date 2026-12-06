package com.google.android.wearable.datatransfer.internal;

import com.google.android.wearable.datatransfer.Connection;
import com.google.android.wearable.datatransfer.DataTransferApi;

/* loaded from: classes2.dex */
public final class OpenConnectionResultImpl implements DataTransferApi.OpenConnectionResult {
    private final int mAppStatusCode;
    private final int mCommonStatusCode;
    private final Connection mConnection;
    private final int mStatusCode;

    public OpenConnectionResultImpl(Connection connection, int commonStatusCode, int statusCode, int appStatusCode) {
        this.mConnection = connection;
        this.mCommonStatusCode = commonStatusCode;
        this.mStatusCode = statusCode;
        this.mAppStatusCode = appStatusCode;
    }

    @Override // com.google.android.wearable.datatransfer.DataTransferApi.OpenConnectionResult
    public int getCommonStatusCode() {
        return this.mCommonStatusCode;
    }

    @Override // com.google.android.wearable.datatransfer.DataTransferApi.OpenConnectionResult
    public int getAppStatusCode() {
        return this.mAppStatusCode;
    }

    @Override // com.google.android.wearable.datatransfer.DataTransferApi.OpenConnectionResult
    public Connection getConnection() {
        return this.mConnection;
    }

    public String toString() {
        int i = this.mCommonStatusCode;
        int i2 = this.mStatusCode;
        int i3 = this.mAppStatusCode;
        String valueOf = String.valueOf(this.mConnection);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 118);
        sb.append("OpenConnectionResultImpl{commonStatusCode=");
        sb.append(i);
        sb.append(", statusCode=");
        sb.append(i2);
        sb.append(", appStatusCode=");
        sb.append(i3);
        sb.append(", connection=");
        sb.append(valueOf);
        sb.append('}');
        return sb.toString();
    }

    @Override // com.google.android.gms.common.api.Releasable
    public void release() {
        Connection connection = this.mConnection;
        if (connection != null) {
            Utils.closeQuietly(connection);
        }
    }
}
