package android.content.pm;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/**
 * Compile-time stub matching the hidden Android framework AIDL interface
 * {@code android.content.pm.IPackageStatsObserver} (Apache-2.0, AOSP API 16–25),
 * referenced by embedded Google Primes {@code PackageStatsCapture}.
 * On Android devices the platform bootclasspath provides the real definition.
 */
public interface IPackageStatsObserver extends IInterface {
    void onGetStatsCompleted(PackageStats pStats, boolean succeeded) throws RemoteException;

    abstract class Stub extends Binder implements IPackageStatsObserver {
        private static final String DESCRIPTOR = "android.content.pm.IPackageStatsObserver";
        static final int TRANSACTION_onGetStatsCompleted = IBinder.FIRST_CALL_TRANSACTION;

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IPackageStatsObserver asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin instanceof IPackageStatsObserver) {
                return (IPackageStatsObserver) iin;
            }
            return new Proxy(obj);
        }

        @Override
        public IBinder asBinder() {
            return this;
        }

        @Override
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            switch (code) {
                case INTERFACE_TRANSACTION:
                    reply.writeString(DESCRIPTOR);
                    return true;
                case TRANSACTION_onGetStatsCompleted:
                    data.enforceInterface(DESCRIPTOR);
                    PackageStats stats = data.readInt() != 0
                            ? PackageStats.CREATOR.createFromParcel(data)
                            : null;
                    boolean succeeded = data.readInt() != 0;
                    onGetStatsCompleted(stats, succeeded);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static final class Proxy implements IPackageStatsObserver {
            private final IBinder mRemote;

            Proxy(IBinder remote) {
                mRemote = remote;
            }

            @Override
            public IBinder asBinder() {
                return mRemote;
            }

            @Override
            public void onGetStatsCompleted(PackageStats pStats, boolean succeeded) throws RemoteException {
                Parcel data = Parcel.obtain();
                try {
                    data.writeInterfaceToken(DESCRIPTOR);
                    if (pStats != null) {
                        data.writeInt(1);
                        pStats.writeToParcel(data, 0);
                    } else {
                        data.writeInt(0);
                    }
                    data.writeInt(succeeded ? 1 : 0);
                    mRemote.transact(TRANSACTION_onGetStatsCompleted, data, null, IBinder.FLAG_ONEWAY);
                } finally {
                    data.recycle();
                }
            }
        }
    }
}
