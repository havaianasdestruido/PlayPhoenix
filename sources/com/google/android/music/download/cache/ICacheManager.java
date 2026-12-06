package com.google.android.music.download.cache;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.aidl.BaseProxy;
import com.google.android.aidl.BaseStub;
import com.google.android.aidl.Codecs;

/* loaded from: classes.dex */
public interface ICacheManager extends IInterface {
    void clearCache() throws RemoteException;

    void clearOrphanedFiles() throws RemoteException;

    long getFreePersistentStorageSpaceInBytes() throws RemoteException;

    StorageSizes getStorageSizes() throws RemoteException;

    long getTotalPersistentStorageSpaceInBytes() throws RemoteException;

    /* loaded from: classes.dex */
    public static abstract class Stub extends BaseStub implements ICacheManager {
        public Stub() {
            super("com.google.android.music.download.cache.ICacheManager");
        }

        public static ICacheManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface queryLocalInterface = obj.queryLocalInterface("com.google.android.music.download.cache.ICacheManager");
            if (queryLocalInterface instanceof ICacheManager) {
                return (ICacheManager) queryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // com.google.android.aidl.BaseStub
        protected boolean dispatchTransaction(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code == 1) {
                long freePersistentStorageSpaceInBytes = getFreePersistentStorageSpaceInBytes();
                reply.writeNoException();
                reply.writeLong(freePersistentStorageSpaceInBytes);
            } else if (code == 2) {
                long totalPersistentStorageSpaceInBytes = getTotalPersistentStorageSpaceInBytes();
                reply.writeNoException();
                reply.writeLong(totalPersistentStorageSpaceInBytes);
            } else if (code == 3) {
                StorageSizes storageSizes = getStorageSizes();
                reply.writeNoException();
                Codecs.writeParcelableAsReturnValue(reply, storageSizes);
            } else if (code == 4) {
                clearCache();
                reply.writeNoException();
            } else if (code == 5) {
                clearOrphanedFiles();
                reply.writeNoException();
            } else {
                return false;
            }
            return true;
        }

        /* loaded from: classes.dex */
        public static class Proxy extends BaseProxy implements ICacheManager {
            Proxy(IBinder remote) {
                super(remote, "com.google.android.music.download.cache.ICacheManager");
            }

            @Override // com.google.android.music.download.cache.ICacheManager
            public long getFreePersistentStorageSpaceInBytes() throws RemoteException {
                Parcel transactAndReadException = transactAndReadException(1, obtainAndWriteInterfaceToken());
                long readLong = transactAndReadException.readLong();
                transactAndReadException.recycle();
                return readLong;
            }

            @Override // com.google.android.music.download.cache.ICacheManager
            public long getTotalPersistentStorageSpaceInBytes() throws RemoteException {
                Parcel transactAndReadException = transactAndReadException(2, obtainAndWriteInterfaceToken());
                long readLong = transactAndReadException.readLong();
                transactAndReadException.recycle();
                return readLong;
            }

            @Override // com.google.android.music.download.cache.ICacheManager
            public StorageSizes getStorageSizes() throws RemoteException {
                Parcel transactAndReadException = transactAndReadException(3, obtainAndWriteInterfaceToken());
                StorageSizes storageSizes = (StorageSizes) Codecs.createParcelable(transactAndReadException, StorageSizes.CREATOR);
                transactAndReadException.recycle();
                return storageSizes;
            }

            @Override // com.google.android.music.download.cache.ICacheManager
            public void clearCache() throws RemoteException {
                transactAndReadExceptionReturnVoid(4, obtainAndWriteInterfaceToken());
            }

            @Override // com.google.android.music.download.cache.ICacheManager
            public void clearOrphanedFiles() throws RemoteException {
                transactAndReadExceptionReturnVoid(5, obtainAndWriteInterfaceToken());
            }
        }
    }
}
