package com.google.android.wearable.datatransfer;

import com.google.android.gms.common.api.Releasable;
import com.google.android.gms.wearable.ChannelIOException;
import com.google.android.wearable.datatransfer.WearableDataCompat;
import java.io.IOException;

/* loaded from: classes2.dex */
public interface DataTransferApi {

    /* loaded from: classes2.dex */
    public interface OpenConnectionResult extends Releasable {
        int getAppStatusCode();

        int getCommonStatusCode();

        Connection getConnection();
    }

    WearableDataCompat.PendingResult<OpenConnectionResult> openConnection(WearableDataApiClient client, String nodeId, String path, long offset);

    /* loaded from: classes2.dex */
    public static final class IOExceptionUtils {
        public static boolean isExtendedIOException(IOException e) {
            return e instanceof ChannelIOException;
        }

        public static boolean isOpenError(IOException e) {
            if (isExtendedIOException(e)) {
                return (((ChannelIOException) e).getAppSpecificErrorCode() & 1) == 1;
            }
            throw new IllegalArgumentException();
        }

        public static int getOpenErrorAppStatusCode(IOException e) {
            return ((ChannelIOException) e).getAppSpecificErrorCode() >> 1;
        }

        public static int getOpenAppStatusCode(int appStatusCode) {
            return (appStatusCode << 1) | 1;
        }
    }
}
