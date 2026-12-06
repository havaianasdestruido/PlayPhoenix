package com.google.ads.interactivemedia.v3.impl;

import com.google.ads.interactivemedia.v3.api.Ad;
import com.google.ads.interactivemedia.v3.api.AdEvent;
import java.util.Iterator;
import java.util.Map;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public class d implements AdEvent {

    /* renamed from: a  reason: collision with root package name */
    private AdEvent.AdEventType f141a;
    private Ad b;
    private Map<String, String> c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(AdEvent.AdEventType adEventType, Ad ad, Map<String, String> map) {
        this.f141a = adEventType;
        this.b = ad;
        this.c = map;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdEvent
    public AdEvent.AdEventType getType() {
        return this.f141a;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdEvent
    public Ad getAd() {
        return this.b;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdEvent
    public Map<String, String> getAdData() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            return this.f141a == dVar.f141a && com.google.c.a.d.a(this.b, dVar.b) && com.google.c.a.d.a(this.c, dVar.c);
        }
        return false;
    }

    public int hashCode() {
        return com.google.c.a.d.a(this.f141a, this.b, this.c);
    }

    public String toString() {
        String valueOf = String.valueOf(String.format("AdEvent[type=%s, ad=%s", this.f141a, this.b));
        String valueOf2 = String.valueOf(this.c == null ? "]" : String.format(", adData=%s]", a()));
        return valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
    }

    private String a() {
        if (this.c == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder("{");
        Iterator<Map.Entry<String, String>> it = this.c.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, String> next = it.next();
            sb.append(next.getKey());
            sb.append(": ");
            sb.append(next.getValue());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append("}");
        return sb.toString();
    }
}
