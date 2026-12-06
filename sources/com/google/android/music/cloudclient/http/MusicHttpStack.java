package com.google.android.music.cloudclient.http;

import java.io.IOException;
import org.apache.http.HttpResponse;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.methods.HttpUriRequest;

/* loaded from: classes.dex */
public interface MusicHttpStack {
    void close();

    HttpResponse execute(HttpUriRequest request) throws IOException, ClientProtocolException;
}
