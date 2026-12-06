package com.google.android.gms.internal;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.contextmanager.ContextData;

/* loaded from: classes.dex */
public interface zzael extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class zza extends Binder implements zzael {

        /* renamed from: com.google.android.gms.internal.zzael$zza$zza  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0039zza implements zzael {
            private IBinder zzrj;

            C0039zza(IBinder iBinder) {
                this.zzrj = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.zzrj;
            }

            @Override // com.google.android.gms.internal.zzael
            public void zzc(ContextData contextData) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.contextmanager.internal.IContextListener");
                    if (contextData != null) {
                        obtain.writeInt(1);
                        contextData.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public static zzael zzdw(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.contextmanager.internal.IContextListener");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof zzael)) ? new C0039zza(iBinder) : (zzael) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i != 1) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.google.android.gms.contextmanager.internal.IContextListener");
                return true;
            }
            parcel.enforceInterface("com.google.android.gms.contextmanager.internal.IContextListener");
            zzc(parcel.readInt() != 0 ? ContextData.CREATOR.createFromParcel(parcel) : null);
            parcel2.writeNoException();
            return true;
        }
    }

    void zzc(ContextData contextData) throws RemoteException;
}
