package com.google.ads.interactivemedia.v3.a.b2.a2;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;

/* renamed from: com.google.ads.interactivemedia.v3.a.b.a.c reason: Phase01 Java package rename for package/type collision */

import com.google.ads.interactivemedia.v3.a.t;
import com.google.ads.interactivemedia.v3.a.w;
import com.google.ads.interactivemedia.v3.a.x;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public final class c extends w<Date>{

    /* renamed from: a  reason: collision with root package name */
    public static final x f33a = new x() { // from class: com.google.ads.interactivemedia.v3.a.b2.a2.c.1
        @Override // com.google.ads.interactivemedia.v3.a.x
        public <T> w<T> a(com.google.ads.interactivemedia.v3.a.f fVar, com.google.ads.interactivemedia.v3.a.c2.a<T> aVar) {
            if (aVar.a() == Date.class) {
                return new c();
            }
            return null;
        }
    };
    private final DateFormat b = DateFormat.getDateTimeInstance(2, 2, Locale.US);
    private final DateFormat c = DateFormat.getDateTimeInstance(2, 2);
    private final DateFormat d = a();

    private static DateFormat a() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        return simpleDateFormat;
    }

    @Override // com.google.ads.interactivemedia.v3.a.w
    /* renamed from: a */
    public Date read(com.google.ads.interactivemedia.v3.a.d2.a aVar) throws IOException {
        if (aVar.f() == com.google.ads.interactivemedia.v3.a.d2.b.NULL) {
            aVar.j();
            return null;
        }
        return a(aVar.h());
    }

    private synchronized Date a(String str) {
        {
        }
            // try {
                // return this.b.parse(str);
            // } catch (ParseException e2) {
                // try {
                    // return this.d.parse(str);
                // } catch (ParseException e3) {
                    // throw new t(str, e3);
                // }
            // }
        // }
        try {
            return this.c.parse(str);
        } catch (ParseException e2) {
        }
        return null;
    }

    @Override // com.google.ads.interactivemedia.v3.a.w
    /* renamed from: a */
    public synchronized void write(com.google.ads.interactivemedia.v3.a.d2.c cVar, Date date) throws IOException {
        if (date == null) {
            cVar.f();
        } else {
            cVar.b(this.b.format(date));
        }
    }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class a extends ExtendableMessageNano<a> {
        public a clear() {
            return this;
        }

        @Override
        public a mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        }
}
