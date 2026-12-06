package com.google.android.gms.internal;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.zzmp;

/* loaded from: classes.dex */
public interface zzmo extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class zza extends Binder implements zzmo {

        /* renamed from: com.google.android.gms.internal.zzmo$zza$zza  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0123zza implements zzmo {
            private IBinder zzrj;

            C0123zza(IBinder iBinder) {
                this.zzrj = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.zzrj;
            }

            @Override // com.google.android.gms.internal.zzmo
            public void zza(zzmf zzmfVar, zzmp zzmpVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.ads.internal.request.IAdRequestService");
                    if (zzmfVar != null) {
                        obtain.writeInt(1);
                        zzmfVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(zzmpVar != null ? zzmpVar.asBinder() : null);
                    this.zzrj.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzmo
            public zzmi zzd(zzmf zzmfVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.ads.internal.request.IAdRequestService");
                    if (zzmfVar != null) {
                        obtain.writeInt(1);
                        zzmfVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0 ? zzmi.CREATOR.createFromParcel(obtain2) : null;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public zza() {
            attachInterface(this, "com.google.android.gms.ads.internal.request.IAdRequestService");
        }

        public static zzmo zzae(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.request.IAdRequestService");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof zzmo)) ? new C0123zza(iBinder) : (zzmo) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface("com.google.android.gms.ads.internal.request.IAdRequestService");
                zzmi zzd = zzd(parcel.readInt() != 0 ? zzmf.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                if (zzd != null) {
                    parcel2.writeInt(1);
                    zzd.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            } else if (i != 2) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.google.android.gms.ads.internal.request.IAdRequestService");
                return true;
            } else {
                parcel.enforceInterface("com.google.android.gms.ads.internal.request.IAdRequestService");
                zza(parcel.readInt() != 0 ? zzmf.CREATOR.createFromParcel(parcel) : null, zzmp.zza.zzaf(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            }
        }
    }

    void zza(zzmf zzmfVar, zzmp zzmpVar) throws RemoteException;

    zzmi zzd(zzmf zzmfVar) throws RemoteException;
}
