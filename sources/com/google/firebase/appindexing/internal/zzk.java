package com.google.firebase.appindexing.internal;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public interface zzk extends IInterface {

    /* loaded from: classes2.dex */
    public static abstract class zza extends Binder implements zzk {

        /* renamed from: com.google.firebase.appindexing.internal.zzk$zza$zza  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        private static class C0203zza implements zzk {
            private IBinder zzrj;

            C0203zza(IBinder iBinder) {
                this.zzrj = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.zzrj;
            }

            @Override // com.google.firebase.appindexing.internal.zzk
            public void zza(zzi zziVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.firebase.appindexing.internal.IAppIndexingCallback");
                    if (zziVar != null) {
                        obtain.writeInt(1);
                        zziVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(2, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }
        }

        public static zzk zzjC(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.firebase.appindexing.internal.IAppIndexingCallback");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof zzk)) ? new C0203zza(iBinder) : (zzk) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 2) {
                parcel.enforceInterface("com.google.firebase.appindexing.internal.IAppIndexingCallback");
                zza(parcel.readInt() != 0 ? zzi.CREATOR.createFromParcel(parcel) : null);
                return true;
            } else if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                parcel2.writeString("com.google.firebase.appindexing.internal.IAppIndexingCallback");
                return true;
            }
        }
    }

    void zza(zzi zziVar) throws RemoteException;
}
