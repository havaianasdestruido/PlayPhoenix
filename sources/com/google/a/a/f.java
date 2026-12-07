package com.google.a.a;

import android.content.Context;
import com.google.a.a.e;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import java.io.IOException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public class f extends e {
    private static AdvertisingIdClient e = null;
    private static CountDownLatch f = new CountDownLatch(1);
    private static volatile boolean g;
    private boolean h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IMASDK */
    /* loaded from: classes.dex */
    public class a {
        private String b;
        private boolean c;

        public a(String str, boolean z) {
            this.b = str;
            this.c = z;
        }

        public String a() {
            return this.b;
        }

        public boolean b() {
            return this.c;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: IMASDK */
    /* loaded from: classes.dex */
    public static final class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private Context f24a;

        public b(Context context) {
            Context applicationContext = context.getApplicationContext();
            this.f24a = applicationContext;
            if (applicationContext == null) {
                this.f24a = context;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            CountDownLatch countDownLatch;
            synchronized (f.class) {
                try {
                    try {
                        if (com.google.a.a.f.e == null) {
                            AdvertisingIdClient advertisingIdClient = new AdvertisingIdClient(this.f24a);
                            advertisingIdClient.start();
                            AdvertisingIdClient unused = com.google.a.a.f.e = advertisingIdClient;
                        }
                        countDownLatch = com.google.a.a.f.f;
                    } catch (GooglePlayServicesNotAvailableException e) {
                        boolean unused2 = com.google.a.a.f.g = true;
                        countDownLatch = com.google.a.a.f.f;
                    } catch (IOException e2) {
                        countDownLatch = com.google.a.a.f.f;
                    }
                } catch (GooglePlayServicesRepairableException e3) {
                    countDownLatch = com.google.a.a.f.f;
                }
                countDownLatch.countDown();
            }
        }
    }

    public static f a(String str, Context context) {
        return a(str, context, true);
    }

    public static f a(String str, Context context, boolean z) {
        com.google.a.a.a aVar = new com.google.a.a.a();
        a(str, context, aVar);
        if (z) {
            synchronized (f.class) {
                if (e == null) {
                    new Thread(new b(context)).start();
                }
            }
        }
        return new f(context, aVar, new l(239), z);
    }

    protected f(Context context, i iVar, j jVar, boolean z) {
        super(context, iVar, jVar);
        this.h = z;
    }

    a e() throws IOException {
        try {
            if (!f.await(2L, TimeUnit.SECONDS)) {
                return new a(null, false);
            }
            synchronized (f.class) {
                if (e == null) {
                    return new a(null, false);
                }
                AdvertisingIdClient.Info info = e.getInfo();
                return new a(a(info.getId()), info.isLimitAdTrackingEnabled());
            }
        } catch (InterruptedException e2) {
            return new a(null, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.a.a.e, com.google.a.a.d
    public void b(Context context) {
        super.b(context);
        try {
            if (!g && this.h) {
                a e2 = e();
                String a2 = e2.a();
                if (a2 != null) {
                    a(28, e2.b() ? 1L : 0L);
                    a(26, 5L);
                    a(24, a2);
                    return;
                }
                return;
            }
            a(24, d(context));
        } catch (e.a e3) {
        } catch (IOException e4) {
        }
    }
}
