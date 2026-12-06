package com.google.ads.interactivemedia.v3.impl.data;

/* compiled from: IMASDK */
@com.google.b.a(a = f.class)
/* loaded from: classes.dex */
public abstract class CompanionData {
    private String companionId;

    /* compiled from: IMASDK */
    /* loaded from: classes.dex */
    public enum a {
        Html,
        Static,
        IFrame
    }

    public abstract String clickThroughUrl();

    public abstract String size();

    public abstract String src();

    public abstract a type();

    public static CompanionData create(String str, String str2, String str3, String str4, a aVar) {
        CompanionData create = create(str2, str3, str4, aVar);
        create.companionId = str;
        return create;
    }

    private static CompanionData create(String str, String str2, String str3, a aVar) {
        return new f(str, str2, str3, aVar);
    }

    public String companionId() {
        return this.companionId;
    }

    public String toString() {
        String valueOf = String.valueOf(companionId());
        String valueOf2 = String.valueOf(size());
        String valueOf3 = String.valueOf(src());
        String valueOf4 = String.valueOf(clickThroughUrl());
        String valueOf5 = String.valueOf(type());
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 66 + String.valueOf(valueOf2).length() + String.valueOf(valueOf3).length() + String.valueOf(valueOf4).length() + String.valueOf(valueOf5).length());
        sb.append("CompanionData [companionId=");
        sb.append(valueOf);
        sb.append(", size=");
        sb.append(valueOf2);
        sb.append(", src=");
        sb.append(valueOf3);
        sb.append(", clickThroughUrl=");
        sb.append(valueOf4);
        sb.append(", type=");
        sb.append(valueOf5);
        sb.append("]");
        return sb.toString();
    }
}
