package com.android.vending.contentfilters;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.aidl.BaseProxy;
import com.google.android.aidl.BaseStub;
import com.google.android.aidl.Codecs;

/* loaded from: classes.dex */
public interface IContentFiltersService extends IInterface {
    Bundle getContentFiltersAndIntent(int[] document_types) throws RemoteException;

    /* loaded from: classes.dex */
    public static abstract class Stub extends BaseStub implements IContentFiltersService {
        public Stub() {
            super("com.android.vending.contentfilters.IContentFiltersService");
        }
        public static IContentFiltersService asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface queryLocalInterface = obj.queryLocalInterface("com.android.vending.contentfilters.IContentFiltersService");
            if (queryLocalInterface instanceof IContentFiltersService) {
                return (IContentFiltersService) queryLocalInterface;
            }
            return new Proxy(obj);
        }

        /* loaded from: classes.dex */
        public static class Proxy extends BaseProxy implements IContentFiltersService {
            Proxy(IBinder remote) {
                super(remote, "com.android.vending.contentfilters.IContentFiltersService");
            }

            @Override // com.android.vending.contentfilters.IContentFiltersService
            public Bundle getContentFiltersAndIntent(int[] document_types) throws RemoteException {
                Parcel obtainAndWriteInterfaceToken = obtainAndWriteInterfaceToken();
                obtainAndWriteInterfaceToken.writeIntArray(document_types);
                Parcel transactAndReadException = transactAndReadException(1, obtainAndWriteInterfaceToken);
                Bundle bundle = (Bundle) Codecs.createParcelable(transactAndReadException, Bundle.CREATOR);
                transactAndReadException.recycle();
                return bundle;
            }
        }
    }
}
