package com.google.android.gms.internal;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public interface zzadm extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class zza extends Binder implements zzadm {

        /* renamed from: com.google.android.gms.internal.zzadm$zza$zza  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0038zza implements zzadm {
            private IBinder zzrj;

            C0038zza(IBinder iBinder) {
                this.zzrj = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.zzrj;
            }

            @Override // com.google.android.gms.internal.zzadm
            public void zza(zzade zzadeVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.contextmanager.fence.internal.IContextFenceListener");
                    if (zzadeVar != null) {
                        obtain.writeInt(1);
                        zzadeVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzadm
            public void zza(zzadi zzadiVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.contextmanager.fence.internal.IContextFenceListener");
                    if (zzadiVar != null) {
                        obtain.writeInt(1);
                        zzadiVar.writeToParcel(obtain, 0);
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

        public zza() {
            attachInterface(this, "com.google.android.gms.contextmanager.fence.internal.IContextFenceListener");
        }

        public static zzadm zzdu(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.contextmanager.fence.internal.IContextFenceListener");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof zzadm)) ? new C0038zza(iBinder) : (zzadm) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface("com.google.android.gms.contextmanager.fence.internal.IContextFenceListener");
                zza(parcel.readInt() != 0 ? zzadi.CREATOR.createFromParcel(parcel) : null);
            } else if (i != 2) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.google.android.gms.contextmanager.fence.internal.IContextFenceListener");
                return true;
            } else {
                parcel.enforceInterface("com.google.android.gms.contextmanager.fence.internal.IContextFenceListener");
                zza(parcel.readInt() != 0 ? zzade.CREATOR.createFromParcel(parcel) : null);
            }
            parcel2.writeNoException();
            return true;
        }
    }

    void zza(zzade zzadeVar) throws RemoteException;

    void zza(zzadi zzadiVar) throws RemoteException;
}
