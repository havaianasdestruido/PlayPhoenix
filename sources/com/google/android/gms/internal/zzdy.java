package com.google.android.gms.internal;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public interface zzdy extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class zza extends Binder implements zzdy {

        /* renamed from: com.google.android.gms.internal.zzdy$zza$zza  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0072zza implements zzdy {
            private IBinder zzrj;

            C0072zza(IBinder iBinder) {
                this.zzrj = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.zzrj;
            }

            @Override // com.google.android.gms.internal.zzdy
            public zzds zza(zzdv zzdvVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.ads.internal.cache.ICacheService");
                    if (zzdvVar != null) {
                        obtain.writeInt(1);
                        zzdvVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0 ? zzds.CREATOR.createFromParcel(obtain2) : null;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public static zzdy zzi(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.cache.ICacheService");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof zzdy)) ? new C0072zza(iBinder) : (zzdy) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i != 1) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.google.android.gms.ads.internal.cache.ICacheService");
                return true;
            }
            parcel.enforceInterface("com.google.android.gms.ads.internal.cache.ICacheService");
            zzds zza = zza(parcel.readInt() != 0 ? zzdv.CREATOR.createFromParcel(parcel) : null);
            parcel2.writeNoException();
            if (zza != null) {
                parcel2.writeInt(1);
                zza.writeToParcel(parcel2, 1);
            } else {
                parcel2.writeInt(0);
            }
            return true;
        }
    }

    zzds zza(zzdv zzdvVar) throws RemoteException;
}
