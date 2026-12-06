package com.google.android.gms.internal;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* loaded from: classes.dex */
public interface zzcr extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class zza extends Binder implements zzcr {

        /* renamed from: com.google.android.gms.internal.zzcr$zza$zza  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0070zza implements zzcr {
            private IBinder zzrj;

            C0070zza(IBinder iBinder) {
                this.zzrj = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.zzrj;
            }

            @Override // com.google.android.gms.internal.zzcr
            public IBinder zza(String str, IObjectWrapper iObjectWrapper) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.ads.adshield.internal.IAdShieldCreator");
                    obtain.writeString(str);
                    obtain.writeStrongBinder(iObjectWrapper != null ? iObjectWrapper.asBinder() : null);
                    this.zzrj.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readStrongBinder();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzcr
            public IBinder zzb(String str, IObjectWrapper iObjectWrapper) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.ads.adshield.internal.IAdShieldCreator");
                    obtain.writeString(str);
                    obtain.writeStrongBinder(iObjectWrapper != null ? iObjectWrapper.asBinder() : null);
                    this.zzrj.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readStrongBinder();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public static zzcr zze(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.adshield.internal.IAdShieldCreator");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof zzcr)) ? new C0070zza(iBinder) : (zzcr) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            IBinder zza;
            if (i == 1) {
                parcel.enforceInterface("com.google.android.gms.ads.adshield.internal.IAdShieldCreator");
                zza = zza(parcel.readString(), IObjectWrapper.zza.zzdZ(parcel.readStrongBinder()));
            } else if (i != 2) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.google.android.gms.ads.adshield.internal.IAdShieldCreator");
                return true;
            } else {
                parcel.enforceInterface("com.google.android.gms.ads.adshield.internal.IAdShieldCreator");
                zza = zzb(parcel.readString(), IObjectWrapper.zza.zzdZ(parcel.readStrongBinder()));
            }
            parcel2.writeNoException();
            parcel2.writeStrongBinder(zza);
            return true;
        }
    }

    IBinder zza(String str, IObjectWrapper iObjectWrapper) throws RemoteException;

    IBinder zzb(String str, IObjectWrapper iObjectWrapper) throws RemoteException;
}
