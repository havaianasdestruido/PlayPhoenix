package com.google.android.music.wear.util;

import android.net.Uri;
import com.google.android.gms.wearable.DataMap;
import com.google.android.gms.wearable.PutDataRequest;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes2.dex */
public interface DataApiWrapper {
    void deleteDataItems(List<Uri> uri) throws IOException;

    Map<Uri, DataMap> getAllDataItems(long timeout, TimeUnit unit) throws InterruptedException, TimeoutException, GmsApiException;

    void putDataItems(List<PutDataRequest> request) throws IOException;
}
