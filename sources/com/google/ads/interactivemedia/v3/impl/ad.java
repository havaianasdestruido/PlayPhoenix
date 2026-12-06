package com.google.ads.interactivemedia.v3.impl;

import com.google.ads.interactivemedia.v3.api.StreamDisplayContainer;
import com.google.ads.interactivemedia.v3.api.StreamRequest;
import java.util.Map;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public class ad implements StreamRequest {

    /* renamed from: a  reason: collision with root package name */
    private StreamDisplayContainer f136a;
    private String b;
    private StreamRequest.AssetType c;
    private String d;
    private boolean e;
    private Map<String, String> f;
    private transient Object g;

    public void a(String str) {
        this.b = str;
    }

    @Override // com.google.ads.interactivemedia.v3.api.StreamRequest
    public String getAssetKey() {
        return this.b;
    }

    public void a(StreamRequest.AssetType assetType) {
        this.c = assetType;
    }

    @Override // com.google.ads.interactivemedia.v3.api.StreamRequest
    public StreamRequest.AssetType getAssetType() {
        return this.c;
    }

    @Override // com.google.ads.interactivemedia.v3.api.StreamRequest
    public void setPrerollRequested(boolean z) {
        this.e = z;
    }

    @Override // com.google.ads.interactivemedia.v3.api.StreamRequest
    public boolean isPrerollRequested() {
        return this.e;
    }

    public void b(String str) {
        this.d = str;
    }

    @Override // com.google.ads.interactivemedia.v3.api.StreamRequest
    public String getApiKey() {
        return this.d;
    }

    @Override // com.google.ads.interactivemedia.v3.api.StreamRequest
    public void setUserRequestContext(Object obj) {
        this.g = obj;
    }

    @Override // com.google.ads.interactivemedia.v3.api.StreamRequest
    public Object getUserRequestContext() {
        return this.g;
    }

    @Override // com.google.ads.interactivemedia.v3.api.StreamRequest
    public StreamDisplayContainer getStreamDisplayContainer() {
        return this.f136a;
    }

    public void a(StreamDisplayContainer streamDisplayContainer) {
        this.f136a = streamDisplayContainer;
    }

    @Override // com.google.ads.interactivemedia.v3.api.StreamRequest
    public void setCustomParameters(Map<String, String> map) {
        this.f = map;
    }

    @Override // com.google.ads.interactivemedia.v3.api.StreamRequest
    public Map<String, String> getCustomParameters() {
        return this.f;
    }
}
