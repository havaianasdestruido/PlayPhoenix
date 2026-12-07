package com.google.ads.interactivemedia.v3.impl.data;

import com.google.ads.interactivemedia.v3.api.ImaSdkSettings;
import com.google.ads.interactivemedia.v3.impl.data.i;
import com.google.ads.interactivemedia.v3.impl.l;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import java.io.IOException;
import java.util.Map;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
final class g extends i {
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class b extends ExtendableMessageNano<b> {
        public java.lang.String adId;
        public com.google.ads.interactivemedia.v3.impl.data.c adPodInfo;
        public java.lang.String adSystem;
        public java.lang.String[] adWrapperIds;
        public java.lang.String[] adWrapperSystems;
        public java.lang.String clickThroughUrl;
        public java.lang.String contentType;
        public java.lang.String description;
        public double duration;
        public int height;
        public boolean linear;
        public boolean skippable;
        public java.lang.String title;
        public java.lang.String traffickingParameters;
        public java.util.Set uiElements;
        public int width;
        public b clear() {
            return this;
        }
    
        @Override
        public b mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
    }
    private final String adTagUrl;
    private final String adsResponse;
    private final String apiKey;
    private final String assetKey;
    private final String assetType;
    private final Boolean attemptPreroll;
    private final Map<String, String> companionSlots;
    private final Map<String, String> customParameters;
    private final String env;
    private final Map<String, String> extraParameters;
    private final Boolean isTv;
    private final g.b marketAppInfo;
    private final String network;
    private final ImaSdkSettings settings;
    private final l.a videoPlayActivation;

    private g(String str, String str2, String str3, String str4, String str5, Boolean bool, Map<String, String> map, String str6, String str7, l.a aVar, Map<String, String> map2, Map<String, String> map3, ImaSdkSettings imaSdkSettings, g.b bVar, Boolean bool2) {
        this.adsResponse = str;
        this.adTagUrl = str2;
        this.assetKey = str3;
        this.assetType = str4;
        this.apiKey = str5;
        this.attemptPreroll = bool;
        this.customParameters = map;
        this.env = str6;
        this.network = str7;
        this.videoPlayActivation = aVar;
        this.companionSlots = map2;
        this.extraParameters = map3;
        this.settings = imaSdkSettings;
        this.marketAppInfo = bVar;
        this.isTv = bool2;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.i
    public String adsResponse() {
        return this.adsResponse;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.i
    public String adTagUrl() {
        return this.adTagUrl;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.i
    public String assetKey() {
        return this.assetKey;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.i
    public String assetType() {
        return this.assetType;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.i
    public String apiKey() {
        return this.apiKey;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.i
    public Boolean attemptPreroll() {
        return this.attemptPreroll;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.i
    public Map<String, String> customParameters() {
        return this.customParameters;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.i
    public String env() {
        return this.env;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.i
    public String network() {
        return this.network;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.i
    public l.a videoPlayActivation() {
        return this.videoPlayActivation;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.i
    public Map<String, String> companionSlots() {
        return this.companionSlots;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.i
    public Map<String, String> extraParameters() {
        return this.extraParameters;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.i
    public ImaSdkSettings settings() {
        return this.settings;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.i
    public g.b marketAppInfo() {
        return this.marketAppInfo;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.i
    public Boolean isTv() {
        return this.isTv;
    }

    public String toString() {
        String valueOf = String.valueOf("GsonAdsRequest{adsResponse=");
        String str = this.adsResponse;
        String str2 = this.adTagUrl;
        String str3 = this.assetKey;
        String str4 = this.assetType;
        String str5 = this.apiKey;
        String valueOf2 = String.valueOf(this.attemptPreroll);
        String valueOf3 = String.valueOf(this.customParameters);
        String str6 = this.env;
        String str7 = this.network;
        String valueOf4 = String.valueOf(this.videoPlayActivation);
        String valueOf5 = String.valueOf(this.companionSlots);
        String valueOf6 = String.valueOf(this.extraParameters);
        String valueOf7 = String.valueOf(this.settings);
        String valueOf8 = String.valueOf(this.marketAppInfo);
        String valueOf9 = String.valueOf(this.isTv);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 187 + String.valueOf(str).length() + String.valueOf(str2).length() + String.valueOf(str3).length() + String.valueOf(str4).length() + String.valueOf(str5).length() + String.valueOf(valueOf2).length() + String.valueOf(valueOf3).length() + String.valueOf(str6).length() + String.valueOf(str7).length() + String.valueOf(valueOf4).length() + String.valueOf(valueOf5).length() + String.valueOf(valueOf6).length() + String.valueOf(valueOf7).length() + String.valueOf(valueOf8).length() + String.valueOf(valueOf9).length());
        sb.append(valueOf);
        sb.append(str);
        sb.append(", ");
        sb.append("adTagUrl=");
        sb.append(str2);
        sb.append(", ");
        sb.append("assetKey=");
        sb.append(str3);
        sb.append(", ");
        sb.append("assetType=");
        sb.append(str4);
        sb.append(", ");
        sb.append("apiKey=");
        sb.append(str5);
        sb.append(", ");
        sb.append("attemptPreroll=");
        sb.append(valueOf2);
        sb.append(", ");
        sb.append("customParameters=");
        sb.append(valueOf3);
        sb.append(", ");
        sb.append("env=");
        sb.append(str6);
        sb.append(", ");
        sb.append("network=");
        sb.append(str7);
        sb.append(", ");
        sb.append("videoPlayActivation=");
        sb.append(valueOf4);
        sb.append(", ");
        sb.append("companionSlots=");
        sb.append(valueOf5);
        sb.append(", ");
        sb.append("extraParameters=");
        sb.append(valueOf6);
        sb.append(", ");
        sb.append("settings=");
        sb.append(valueOf7);
        sb.append(", ");
        sb.append("marketAppInfo=");
        sb.append(valueOf8);
        sb.append(", ");
        sb.append("isTv=");
        sb.append(valueOf9);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            String str = this.adsResponse;
            if (str != null ? str.equals(iVar.adsResponse()) : iVar.adsResponse() == null) {
                String str2 = this.adTagUrl;
                if (str2 != null ? str2.equals(iVar.adTagUrl()) : iVar.adTagUrl() == null) {
                    String str3 = this.assetKey;
                    if (str3 != null ? str3.equals(iVar.assetKey()) : iVar.assetKey() == null) {
                        String str4 = this.assetType;
                        if (str4 != null ? str4.equals(iVar.assetType()) : iVar.assetType() == null) {
                            String str5 = this.apiKey;
                            if (str5 != null ? str5.equals(iVar.apiKey()) : iVar.apiKey() == null) {
                                Boolean bool = this.attemptPreroll;
                                if (bool != null ? bool.equals(iVar.attemptPreroll()) : iVar.attemptPreroll() == null) {
                                    Map<String, String> map = this.customParameters;
                                    if (map != null ? map.equals(iVar.customParameters()) : iVar.customParameters() == null) {
                                        String str6 = this.env;
                                        if (str6 != null ? str6.equals(iVar.env()) : iVar.env() == null) {
                                            String str7 = this.network;
                                            if (str7 != null ? str7.equals(iVar.network()) : iVar.network() == null) {
                                                l.a aVar = this.videoPlayActivation;
                                                if (aVar != null ? aVar.equals(iVar.videoPlayActivation()) : iVar.videoPlayActivation() == null) {
                                                    Map<String, String> map2 = this.companionSlots;
                                                    if (map2 != null ? map2.equals(iVar.companionSlots()) : iVar.companionSlots() == null) {
                                                        Map<String, String> map3 = this.extraParameters;
                                                        if (map3 != null ? map3.equals(iVar.extraParameters()) : iVar.extraParameters() == null) {
                                                            ImaSdkSettings imaSdkSettings = this.settings;
                                                            if (imaSdkSettings != null ? imaSdkSettings.equals(iVar.settings()) : iVar.settings() == null) {
                                                                g.b bVar = this.marketAppInfo;
                                                                if (bVar != null ? bVar.equals(iVar.marketAppInfo()) : iVar.marketAppInfo() == null) {
                                                                    Boolean bool2 = this.isTv;
                                                                    if (bool2 == null) {
                                                                        if (iVar.isTv() == null) {
                                                                            return true;
                                                                        }
                                                                    } else if (bool2.equals(iVar.isTv())) {
                                                                        return true;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        String str = this.adsResponse;
        int hashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.adTagUrl;
        int hashCode2 = (hashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.assetKey;
        int hashCode3 = (hashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.assetType;
        int hashCode4 = (hashCode3 ^ (str4 == null ? 0 : str4.hashCode())) * 1000003;
        String str5 = this.apiKey;
        int hashCode5 = (hashCode4 ^ (str5 == null ? 0 : str5.hashCode())) * 1000003;
        Boolean bool = this.attemptPreroll;
        int hashCode6 = (hashCode5 ^ (bool == null ? 0 : bool.hashCode())) * 1000003;
        Map<String, String> map = this.customParameters;
        int hashCode7 = (hashCode6 ^ (map == null ? 0 : map.hashCode())) * 1000003;
        String str6 = this.env;
        int hashCode8 = (hashCode7 ^ (str6 == null ? 0 : str6.hashCode())) * 1000003;
        String str7 = this.network;
        int hashCode9 = (hashCode8 ^ (str7 == null ? 0 : str7.hashCode())) * 1000003;
        l.a aVar = this.videoPlayActivation;
        int hashCode10 = (hashCode9 ^ (aVar == null ? 0 : aVar.hashCode())) * 1000003;
        Map<String, String> map2 = this.companionSlots;
        int hashCode11 = (hashCode10 ^ (map2 == null ? 0 : map2.hashCode())) * 1000003;
        Map<String, String> map3 = this.extraParameters;
        int hashCode12 = (hashCode11 ^ (map3 == null ? 0 : map3.hashCode())) * 1000003;
        ImaSdkSettings imaSdkSettings = this.settings;
        int hashCode13 = (hashCode12 ^ (imaSdkSettings == null ? 0 : imaSdkSettings.hashCode())) * 1000003;
        g.b bVar = this.marketAppInfo;
        int hashCode14 = (hashCode13 ^ (bVar == null ? 0 : bVar.hashCode())) * 1000003;
        Boolean bool2 = this.isTv;
        return hashCode14 ^ (bool2 != null ? bool2.hashCode() : 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IMASDK */
    /* loaded from: classes.dex */
    public static final class a implements i.a {
        private String adTagUrl;
        private String adsResponse;
        private String apiKey;
        private String assetKey;
        private String assetType;
        private Boolean attemptPreroll;
        private Map<String, String> companionSlots;
        private Map<String, String> customParameters;
        private String env;
        private Map<String, String> extraParameters;
        private Boolean isTv;
        private g.b marketAppInfo;
        private String network;
        private ImaSdkSettings settings;
        private l.a videoPlayActivation;

        /* JADX INFO: Access modifiers changed from: package-private */
        public a() {
        }

        a(i iVar) {
            this.adsResponse = iVar.adsResponse();
            this.adTagUrl = iVar.adTagUrl();
            this.assetKey = iVar.assetKey();
            this.assetType = iVar.assetType();
            this.apiKey = iVar.apiKey();
            this.attemptPreroll = iVar.attemptPreroll();
            this.customParameters = iVar.customParameters();
            this.env = iVar.env();
            this.network = iVar.network();
            this.videoPlayActivation = iVar.videoPlayActivation();
            this.companionSlots = iVar.companionSlots();
            this.extraParameters = iVar.extraParameters();
            this.settings = iVar.settings();
            this.marketAppInfo = iVar.marketAppInfo();
            this.isTv = iVar.isTv();
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.i.a
        public i.a adsResponse(String str) {
            this.adsResponse = str;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.i.a
        public i.a adTagUrl(String str) {
            this.adTagUrl = str;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.i.a
        public i.a assetKey(String str) {
            this.assetKey = str;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.i.a
        public i.a assetType(String str) {
            this.assetType = str;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.i.a
        public i.a apiKey(String str) {
            this.apiKey = str;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.i.a
        public i.a attemptPreroll(Boolean bool) {
            this.attemptPreroll = bool;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.i.a
        public i.a customParameters(Map<String, String> map) {
            this.customParameters = map;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.i.a
        public i.a env(String str) {
            this.env = str;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.i.a
        public i.a network(String str) {
            this.network = str;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.i.a
        public i.a videoPlayActivation(l.a aVar) {
            this.videoPlayActivation = aVar;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.i.a
        public i.a companionSlots(Map<String, String> map) {
            this.companionSlots = map;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.i.a
        public i.a extraParameters(Map<String, String> map) {
            this.extraParameters = map;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.i.a
        public i.a settings(ImaSdkSettings imaSdkSettings) {
            this.settings = imaSdkSettings;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.i.a
        public i.a marketAppInfo(g.b bVar) {
            this.marketAppInfo = bVar;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.i.a
        public i.a isTv(Boolean bool) {
            this.isTv = bool;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.i.a
        public i build() {
            return new g(this.adsResponse, this.adTagUrl, this.assetKey, this.assetType, this.apiKey, this.attemptPreroll, this.customParameters, this.env, this.network, this.videoPlayActivation, this.companionSlots, this.extraParameters, this.settings, this.marketAppInfo, this.isTv);
        }
    }
}
