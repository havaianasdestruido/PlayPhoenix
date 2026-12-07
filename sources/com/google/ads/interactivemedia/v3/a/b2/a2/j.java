package com.google.ads.interactivemedia.v3.a.b2.a2;

/* renamed from: com.google.ads.interactivemedia.v3.a.b.a.j reason: Phase01 Java package rename for package/type collision */

import com.google.ads.interactivemedia.v3.a.t;
import com.google.ads.interactivemedia.v3.a.w;
import com.google.ads.interactivemedia.v3.a.x;
import java.io.IOException;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public final class j extends w<Date> {

    /* renamed from: a  reason: collision with root package name */
    public static final x f44a = new x() { // from class: com.google.ads.interactivemedia.v3.a.b2.a2.j.1
        @Override // com.google.ads.interactivemedia.v3.a.x
        public <T> w<T> a(com.google.ads.interactivemedia.v3.a.f fVar, com.google.ads.interactivemedia.v3.a.c2.a<T> aVar) {
            if (aVar.a() == Date.class) {
                return new j();
            }
            return null;
        }
    };
    private final DateFormat b = new SimpleDateFormat("MMM d, yyyy");

    @Override // com.google.ads.interactivemedia.v3.a.w
    /* renamed from: a */
    public synchronized Date read(com.google.ads.interactivemedia.v3.a.d2.a aVar) throws IOException {
        if (aVar.f() == com.google.ads.interactivemedia.v3.a.d2.b.NULL) {
            aVar.j();
            return null;
        }
        try {
            return new Date(this.b.parse(aVar.h()).getTime());
        } catch (ParseException e) {
            throw new t(e);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.a.w
    /* renamed from: a */
    public synchronized void write(com.google.ads.interactivemedia.v3.a.d2.c cVar, Date date) throws IOException {
        cVar.b(date == null ? null : this.b.format((java.util.Date) date));
    }
}
