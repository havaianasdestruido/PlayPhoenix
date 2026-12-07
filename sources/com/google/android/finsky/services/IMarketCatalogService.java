package com.google.android.finsky.services;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.aidl.BaseProxy;
import com.google.android.aidl.BaseStub;
import com.google.android.aidl.Codecs;

/* loaded from: classes.dex */
public interface IMarketCatalogService extends IInterface {
    boolean isBackendEnabled(String account, int backendId) throws RemoteException;

    /* loaded from: classes.dex */
    public static abstract class Stub extends BaseStub implements IMarketCatalogService {
        public Stub() {
            super("com.google.android.finsky.services.IMarketCatalogService");
        }
        public static IMarketCatalogService asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface queryLocalInterface = obj.queryLocalInterface("com.google.android.finsky.services.IMarketCatalogService");
            if (queryLocalInterface instanceof IMarketCatalogService) {
                return (IMarketCatalogService) queryLocalInterface;
            }
            return new Proxy(obj);
        }

        /* loaded from: classes.dex */
        public static class Proxy extends BaseProxy implements IMarketCatalogService {
            Proxy(IBinder remote) {
                super(remote, "com.google.android.finsky.services.IMarketCatalogService");
            }

            @Override // com.google.android.finsky.services.IMarketCatalogService
            public boolean isBackendEnabled(String account, int backendId) throws RemoteException {
                Parcel obtainAndWriteInterfaceToken = obtainAndWriteInterfaceToken();
                obtainAndWriteInterfaceToken.writeString(account);
                obtainAndWriteInterfaceToken.writeInt(backendId);
                Parcel transactAndReadException = transactAndReadException(1, obtainAndWriteInterfaceToken);
                boolean createBoolean = Codecs.createBoolean(transactAndReadException);
                transactAndReadException.recycle();
                return createBoolean;
            }
        }
    }
}
