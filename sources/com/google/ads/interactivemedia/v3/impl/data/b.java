package com.google.ads.interactivemedia.v3.impl.data;

import com.google.ads.interactivemedia.v3.api.Ad;
import com.google.ads.interactivemedia.v3.api.AdPodInfo;
import com.google.ads.interactivemedia.v3.api.UiElement;
import java.util.Arrays;
import java.util.Set;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public class b implements Ad {
    private String adId;
    private c adPodInfo = new c();
    private String adSystem;
    private String[] adWrapperIds;
    private String[] adWrapperSystems;
    private String clickThroughUrl;
    private String contentType;
    private String description;
    private double duration;
    private int height;
    private boolean linear;
    private boolean skippable;
    private String title;
    private String traffickingParameters;
    private Set<UiElement> uiElements;
    private int width;

    @Override // com.google.ads.interactivemedia.v3.api.Ad
    public String getAdId() {
        return this.adId;
    }

    public void setAdId(String str) {
        this.adId = str;
    }

    @Override // com.google.ads.interactivemedia.v3.api.Ad
    public String getAdSystem() {
        return this.adSystem;
    }

    public void setAdSystem(String str) {
        this.adSystem = str;
    }

    @Override // com.google.ads.interactivemedia.v3.api.Ad
    public String[] getAdWrapperIds() {
        return this.adWrapperIds;
    }

    public void setAdWrapperIds(String[] strArr) {
        this.adWrapperIds = strArr;
    }

    @Override // com.google.ads.interactivemedia.v3.api.Ad
    public String[] getAdWrapperSystems() {
        return this.adWrapperSystems;
    }

    public void setAdWrapperSystems(String[] strArr) {
        this.adWrapperSystems = strArr;
    }

    @Override // com.google.ads.interactivemedia.v3.api.Ad
    public boolean isLinear() {
        return this.linear;
    }

    public void setLinear(boolean z) {
        this.linear = z;
    }

    @Override // com.google.ads.interactivemedia.v3.api.Ad
    public boolean isSkippable() {
        return this.skippable;
    }

    public void setSkippable(boolean z) {
        this.skippable = z;
    }

    @Override // com.google.ads.interactivemedia.v3.api.Ad
    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    @Override // com.google.ads.interactivemedia.v3.api.Ad
    public String getDescription() {
        return this.description;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    @Override // com.google.ads.interactivemedia.v3.api.Ad
    public String getContentType() {
        return this.contentType;
    }

    public void setContentType(String str) {
        this.contentType = str;
    }

    @Override // com.google.ads.interactivemedia.v3.api.Ad
    public int getWidth() {
        return this.width;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    @Override // com.google.ads.interactivemedia.v3.api.Ad
    public int getHeight() {
        return this.height;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    @Override // com.google.ads.interactivemedia.v3.api.Ad
    public String getTraffickingParameters() {
        return this.traffickingParameters;
    }

    public void setTraffickingParameters(String str) {
        this.traffickingParameters = str;
    }

    public String getClickThruUrl() {
        return this.clickThroughUrl;
    }

    public void setClickThruUrl(String str) {
        this.clickThroughUrl = str;
    }

    @Override // com.google.ads.interactivemedia.v3.api.Ad
    public double getDuration() {
        return this.duration;
    }

    public void setDuration(double d) {
        this.duration = d;
    }

    @Override // com.google.ads.interactivemedia.v3.api.Ad
    public AdPodInfo getAdPodInfo() {
        return this.adPodInfo;
    }

    public void setAdPodInfo(c cVar) {
        this.adPodInfo = cVar;
    }

    @Override // com.google.ads.interactivemedia.v3.api.Ad
    public Set<UiElement> getUiElements() {
        return this.uiElements;
    }

    public void setUiElements(Set<UiElement> set) {
        this.uiElements = set;
    }

    public int hashCode() {
        return a1.a.a.a.a2.c.a(this, new String[0]);
    }

    public boolean equals(Object obj) {
        return a1.a.a.a.a2.b.a(this, obj, new String[0]);
    }

    public String toString() {
        String str = this.adId;
        String str2 = this.title;
        String str3 = this.description;
        String str4 = this.contentType;
        String valueOf = String.valueOf(Arrays.toString(this.adWrapperIds));
        String valueOf2 = String.valueOf(Arrays.toString(this.adWrapperSystems));
        String str5 = this.adSystem;
        boolean z = this.linear;
        boolean z2 = this.skippable;
        int i = this.width;
        int i2 = this.height;
        String str6 = this.traffickingParameters;
        String str7 = this.clickThroughUrl;
        double d = this.duration;
        String valueOf3 = String.valueOf(this.adPodInfo);
        String valueOf4 = String.valueOf(this.uiElements);
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 263 + String.valueOf(str2).length() + String.valueOf(str3).length() + String.valueOf(str4).length() + String.valueOf(valueOf).length() + String.valueOf(valueOf2).length() + String.valueOf(str5).length() + String.valueOf(str6).length() + String.valueOf(str7).length() + String.valueOf(valueOf3).length() + String.valueOf(valueOf4).length());
        sb.append("Ad [adId=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", description=");
        sb.append(str3);
        sb.append(", contentType=");
        sb.append(str4);
        sb.append(", adWrapperIds=");
        sb.append(valueOf);
        sb.append(", adWrapperSystems=");
        sb.append(valueOf2);
        sb.append(", adSystem=");
        sb.append(str5);
        sb.append(", linear=");
        sb.append(z);
        sb.append(", skippable=");
        sb.append(z2);
        sb.append(", width=");
        sb.append(i);
        sb.append(", height=");
        sb.append(i2);
        sb.append(", traffickingParameters=");
        sb.append(str6);
        sb.append(", clickThroughUrl=");
        sb.append(str7);
        sb.append(", duration=");
        sb.append(d);
        sb.append(", adPodInfo=");
        sb.append(valueOf3);
        sb.append(", uiElements=");
        sb.append(valueOf4);
        sb.append("]");
        return sb.toString();
    }
}
