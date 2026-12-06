package com.google.android.music.dial;

import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* loaded from: classes.dex */
public class DialTrustManager implements X509TrustManager {
    private final List<X509TrustManager> x509TrustManagers = new ArrayList();

    public void init(KeyStore... additionalKeyStores) throws NoSuchAlgorithmException, KeyStoreException {
        TrustManager[] trustManagers;
        ArrayList arrayList = new ArrayList();
        String defaultAlgorithm = TrustManagerFactory.getDefaultAlgorithm();
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(defaultAlgorithm);
        trustManagerFactory.init((KeyStore) null);
        arrayList.add(trustManagerFactory);
        for (KeyStore keyStore : additionalKeyStores) {
            TrustManagerFactory trustManagerFactory2 = TrustManagerFactory.getInstance(defaultAlgorithm);
            trustManagerFactory2.init(keyStore);
            arrayList.add(trustManagerFactory2);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            for (TrustManager trustManager : ((TrustManagerFactory) it.next()).getTrustManagers()) {
                if (trustManager instanceof X509TrustManager) {
                    this.x509TrustManagers.add((X509TrustManager) trustManager);
                }
            }
        }
        if (this.x509TrustManagers.size() == 0) {
            throw new RuntimeException("Couldn't find any X509TrustManagers");
        }
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkClientTrusted(X509Certificate[] chain, String authType) throws CertificateException {
        throw new RuntimeException("Checking of client certificates is not supported.");
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkServerTrusted(X509Certificate[] chain, String authType) throws CertificateException {
        for (X509TrustManager x509TrustManager : this.x509TrustManagers) {
            try {
                x509TrustManager.checkServerTrusted(chain, authType);
                return;
            } catch (CertificateException e) {
            }
        }
        throw new CertificateException();
    }

    @Override // javax.net.ssl.X509TrustManager
    public X509Certificate[] getAcceptedIssuers() {
        ArrayList arrayList = new ArrayList();
        for (X509TrustManager x509TrustManager : this.x509TrustManagers) {
            arrayList.addAll(Arrays.asList(x509TrustManager.getAcceptedIssuers()));
        }
        return (X509Certificate[]) arrayList.toArray(new X509Certificate[arrayList.size()]);
    }
}
