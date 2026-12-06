package com.google.android.volley.elegant;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import org.apache.http.conn.ClientConnectionOperator;
import org.apache.http.conn.ClientConnectionRequest;
import org.apache.http.conn.ConnectionPoolTimeoutException;
import org.apache.http.conn.ManagedClientConnection;
import org.apache.http.conn.routing.HttpRoute;
import org.apache.http.conn.scheme.SchemeRegistry;
import org.apache.http.impl.conn.AbstractPoolEntry;
import org.apache.http.impl.conn.tsccm.AbstractConnPool;
import org.apache.http.impl.conn.tsccm.BasicPoolEntry;
import org.apache.http.impl.conn.tsccm.BasicPooledConnAdapter;
import org.apache.http.impl.conn.tsccm.ConnPoolByRoute;
import org.apache.http.impl.conn.tsccm.PoolEntryRequest;
import org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager;
import org.apache.http.impl.conn.tsccm.WaitingThreadAborter;
import org.apache.http.params.HttpParams;

/* loaded from: classes2.dex */
public class ElegantThreadSafeConnManager extends ThreadSafeClientConnManager {
    public ElegantThreadSafeConnManager(HttpParams httpParams, SchemeRegistry schemeRegistry) {
        super(httpParams, schemeRegistry);
    }

    protected AbstractConnPool createConnectionPool(HttpParams httpParams) {
        ElegantPool elegantPool = new ElegantPool(this.connOperator, httpParams);
        elegantPool.enableConnectionGC();
        return elegantPool;
    }

    public ClientConnectionRequest requestConnection(final HttpRoute httpRoute, Object obj) {
        final PoolEntryRequest requestPoolEntry = this.connectionPool.requestPoolEntry(httpRoute, obj);
        return new ClientConnectionRequest() { // from class: com.google.android.volley.elegant.ElegantThreadSafeConnManager.1
            public void abortRequest() {
                requestPoolEntry.abortRequest();
            }

            public ManagedClientConnection getConnection(long j, TimeUnit timeUnit) throws InterruptedException, ConnectionPoolTimeoutException {
                if (httpRoute == null) {
                    throw new IllegalArgumentException("Route may not be null.");
                }
                return new ElegantBasicPooledConnAdapter(ElegantThreadSafeConnManager.this, requestPoolEntry.getPoolEntry(j, timeUnit));
            }
        };
    }

    public void releaseConnection(ManagedClientConnection managedClientConnection, long j, TimeUnit timeUnit) {
        if ((managedClientConnection instanceof ElegantBasicPooledConnAdapter) && managedClientConnection.getRoute() != null) {
            if (System.currentTimeMillis() - ((ElegantBasicPooledConnAdapter) managedClientConnection).startTime > (managedClientConnection.getRoute().isSecure() ? 5000L : 2500L)) {
                try {
                    managedClientConnection.close();
                } catch (IOException e) {
                }
            }
        }
        super.releaseConnection(managedClientConnection, j, timeUnit);
    }

    /* loaded from: classes2.dex */
    public static class ElegantBasicPooledConnAdapter extends BasicPooledConnAdapter {
        public final long startTime;

        protected ElegantBasicPooledConnAdapter(ThreadSafeClientConnManager threadSafeClientConnManager, AbstractPoolEntry abstractPoolEntry) {
            super(threadSafeClientConnManager, abstractPoolEntry);
            this.startTime = System.currentTimeMillis();
        }
    }

    /* loaded from: classes2.dex */
    public static class ElegantPool extends ConnPoolByRoute {
        public ElegantPool(ClientConnectionOperator clientConnectionOperator, HttpParams httpParams) {
            super(clientConnectionOperator, httpParams);
        }

        public PoolEntryRequest requestPoolEntry(final HttpRoute httpRoute, final Object obj) {
            final WaitingThreadAborter waitingThreadAborter = new WaitingThreadAborter();
            return new PoolEntryRequest() { // from class: com.google.android.volley.elegant.ElegantThreadSafeConnManager.ElegantPool.1
                public void abortRequest() {
                    ElegantPool.this.poolLock.lock();
                    try {
                        waitingThreadAborter.abort();
                    } finally {
                        ElegantPool.this.poolLock.unlock();
                    }
                }

                public BasicPoolEntry getPoolEntry(long j, TimeUnit timeUnit) throws InterruptedException, ConnectionPoolTimeoutException {
                    return ElegantPool.this.getEntryBlocking(httpRoute, obj, j, timeUnit, waitingThreadAborter);
                }
            };
        }

        /* JADX WARN: Code restructure failed: missing block: B:47:0x00d9, code lost:
            r19.poolLock.unlock();
            r5 = java.lang.System.currentTimeMillis() - r2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x00e5, code lost:
            if (r5 <= 10) goto L49;
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x00e7, code lost:
            com.android.volley.VolleyLog.v("GetEntryBlocking() took %s ms", java.lang.Long.valueOf(r5));
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x00f4, code lost:
            return r13;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        protected org.apache.http.impl.conn.tsccm.BasicPoolEntry getEntryBlocking(org.apache.http.conn.routing.HttpRoute r20, java.lang.Object r21, long r22, java.util.concurrent.TimeUnit r24, org.apache.http.impl.conn.tsccm.WaitingThreadAborter r25) throws org.apache.http.conn.ConnectionPoolTimeoutException, java.lang.InterruptedException {
            /*
                Method dump skipped, instructions count: 275
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.volley.elegant.ElegantThreadSafeConnManager.ElegantPool.getEntryBlocking(org.apache.http.conn.routing.HttpRoute, java.lang.Object, long, java.util.concurrent.TimeUnit, org.apache.http.impl.conn.tsccm.WaitingThreadAborter):org.apache.http.impl.conn.tsccm.BasicPoolEntry");
        }
    }
}
