package com.google.ads.interactivemedia.v3.a.b2.a2;

/* renamed from: com.google.ads.interactivemedia.v3.a.b.a.k reason: Phase01 Java package rename for package/type collision */

import com.google.ads.interactivemedia.v3.a.t;
import com.google.ads.interactivemedia.v3.a.w;
import com.google.ads.interactivemedia.v3.a.x;
import java.io.IOException;
import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public final class k extends w<Time> {

    /* renamed from: a  reason: collision with root package name */
    public static final x f45a = new x() { // from class: com.google.ads.interactivemedia.v3.a.b2.a2.k.1
        @Override // com.google.ads.interactivemedia.v3.a.x
        public <T> w<T> a(com.google.ads.interactivemedia.v3.a.f fVar, com.google.ads.interactivemedia.v3.a.c2.a<T> aVar) {
            if (aVar.a() == Time.class) {
                return new k();
            }
            return null;
        }
    };
    private final DateFormat b = new SimpleDateFormat("hh:mm:ss a");

    @Override // com.google.ads.interactivemedia.v3.a.w
    /* renamed from: a */
    public synchronized Time read(com.google.ads.interactivemedia.v3.a.d2.a aVar) throws IOException {
        if (aVar.f() == com.google.ads.interactivemedia.v3.a.d2.b.NULL) {
            aVar.j();
            return null;
        }
        try {
            return new Time(this.b.parse(aVar.h()).getTime());
        } catch (ParseException e) {
            throw new t(e);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.a.w
    /* renamed from: a */
    public synchronized void write(com.google.ads.interactivemedia.v3.a.d2.c cVar, Time time) throws IOException {
        cVar.b(time == null ? null : this.b.format((Date) time));
    }
}
