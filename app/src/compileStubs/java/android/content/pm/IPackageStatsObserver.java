package android.content.pm;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/**
 * Compile-only stub for Android's hidden {@code android.content.pm.IPackageStatsObserver}
 * AIDL interface (removed from the public SDK; invoked reflectively by Primes
 * {@code PackageStatsCapture} on pre-API 26 devices). Never packaged into the APK.
 */
public interface IPackageStatsObserver extends IInterface {
    void onGetStatsCompleted(PackageStats pStats, boolean succeeded) throws RemoteException;

    abstract class Stub extends Binder implements IPackageStatsObserver {
        public Stub() {
            throw new UnsupportedOperationException("compile-only stub");
        }

        public static IPackageStatsObserver asInterface(IBinder obj) {
            throw new UnsupportedOperationException("compile-only stub");
        }

        @Override
        public IBinder asBinder() {
            throw new UnsupportedOperationException("compile-only stub");
        }

        @Override
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags)
                throws RemoteException {
            throw new UnsupportedOperationException("compile-only stub");
        }
    }
}
