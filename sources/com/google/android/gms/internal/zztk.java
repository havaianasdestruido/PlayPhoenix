package com.google.android.gms.internal;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.api.proxy.ProxyRequest;
import com.google.android.gms.internal.zztj;

/* loaded from: classes.dex */
public interface zztk extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class zza extends Binder implements zztk {

        /* renamed from: com.google.android.gms.internal.zztk$zza$zza  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0142zza implements zztk {
            private IBinder zzrj;

            C0142zza(IBinder iBinder) {
                this.zzrj = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.zzrj;
            }

            @Override // com.google.android.gms.internal.zztk
            public void zza(zztj zztjVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.auth.api.internal.IAuthService");
                    obtain.writeStrongBinder(zztjVar != null ? zztjVar.asBinder() : null);
                    this.zzrj.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zztk
            public void zza(zztj zztjVar, ProxyRequest proxyRequest) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.auth.api.internal.IAuthService");
                    obtain.writeStrongBinder(zztjVar != null ? zztjVar.asBinder() : null);
                    if (proxyRequest != null) {
                        obtain.writeInt(1);
                        proxyRequest.writeToParcel(obtain, 0);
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

            @Override // com.google.android.gms.internal.zztk
            public void zza(zztj zztjVar, com.google.android.gms.auth.api.proxy.zza zzaVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.auth.api.internal.IAuthService");
                    obtain.writeStrongBinder(zztjVar != null ? zztjVar.asBinder() : null);
                    if (zzaVar != null) {
                        obtain.writeInt(1);
                        zzaVar.writeToParcel(obtain, 0);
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
        }

        public static zztk zzaV(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.internal.IAuthService");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof zztk)) ? new C0142zza(iBinder) : (zztk) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface("com.google.android.gms.auth.api.internal.IAuthService");
                zza(zztj.zza.zzaU(parcel.readStrongBinder()), parcel.readInt() != 0 ? ProxyRequest.CREATOR.createFromParcel(parcel) : null);
            } else if (i == 2) {
                parcel.enforceInterface("com.google.android.gms.auth.api.internal.IAuthService");
                zza(zztj.zza.zzaU(parcel.readStrongBinder()), parcel.readInt() != 0 ? com.google.android.gms.auth.api.proxy.zza.CREATOR.createFromParcel(parcel) : null);
            } else if (i != 3) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.google.android.gms.auth.api.internal.IAuthService");
                return true;
            } else {
                parcel.enforceInterface("com.google.android.gms.auth.api.internal.IAuthService");
                zza(zztj.zza.zzaU(parcel.readStrongBinder()));
            }
            parcel2.writeNoException();
            return true;
        }
    }

    void zza(zztj zztjVar) throws RemoteException;

    void zza(zztj zztjVar, ProxyRequest proxyRequest) throws RemoteException;

    void zza(zztj zztjVar, com.google.android.gms.auth.api.proxy.zza zzaVar) throws RemoteException;
}
