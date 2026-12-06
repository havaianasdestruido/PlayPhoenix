package com.google.android.gms.internal;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.zzbrk;
import com.google.android.gms.udc.UdcCacheRequest;
import com.google.android.gms.udc.UdcSettingsListActivityRequest;

/* loaded from: classes.dex */
public interface zzbrl extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class zza extends Binder implements zzbrl {

        /* renamed from: com.google.android.gms.internal.zzbrl$zza$zza  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0065zza implements zzbrl {
            private IBinder zzrj;

            C0065zza(IBinder iBinder) {
                this.zzrj = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.zzrj;
            }

            @Override // com.google.android.gms.internal.zzbrl
            public void zza(zzbrk zzbrkVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.udc.internal.IUdcService");
                    obtain.writeStrongBinder(zzbrkVar != null ? zzbrkVar.asBinder() : null);
                    this.zzrj.transact(6, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbrl
            public void zza(zzbrk zzbrkVar, UdcCacheRequest udcCacheRequest) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.udc.internal.IUdcService");
                    obtain.writeStrongBinder(zzbrkVar != null ? zzbrkVar.asBinder() : null);
                    if (udcCacheRequest != null) {
                        obtain.writeInt(1);
                        udcCacheRequest.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(8, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbrl
            public void zza(zzbrk zzbrkVar, UdcSettingsListActivityRequest udcSettingsListActivityRequest) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.udc.internal.IUdcService");
                    obtain.writeStrongBinder(zzbrkVar != null ? zzbrkVar.asBinder() : null);
                    if (udcSettingsListActivityRequest != null) {
                        obtain.writeInt(1);
                        udcSettingsListActivityRequest.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(9, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbrl
            public void zza(zzbrk zzbrkVar, byte[] bArr) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.udc.internal.IUdcService");
                    obtain.writeStrongBinder(zzbrkVar != null ? zzbrkVar.asBinder() : null);
                    obtain.writeByteArray(bArr);
                    this.zzrj.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbrl
            public void zzb(zzbrk zzbrkVar, byte[] bArr) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.udc.internal.IUdcService");
                    obtain.writeStrongBinder(zzbrkVar != null ? zzbrkVar.asBinder() : null);
                    obtain.writeByteArray(bArr);
                    this.zzrj.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbrl
            public void zzc(zzbrk zzbrkVar, byte[] bArr) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.udc.internal.IUdcService");
                    obtain.writeStrongBinder(zzbrkVar != null ? zzbrkVar.asBinder() : null);
                    obtain.writeByteArray(bArr);
                    this.zzrj.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbrl
            public void zzd(zzbrk zzbrkVar, byte[] bArr) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.udc.internal.IUdcService");
                    obtain.writeStrongBinder(zzbrkVar != null ? zzbrkVar.asBinder() : null);
                    obtain.writeByteArray(bArr);
                    this.zzrj.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbrl
            public void zze(zzbrk zzbrkVar, byte[] bArr) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.udc.internal.IUdcService");
                    obtain.writeStrongBinder(zzbrkVar != null ? zzbrkVar.asBinder() : null);
                    obtain.writeByteArray(bArr);
                    this.zzrj.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbrl
            public void zzf(zzbrk zzbrkVar, byte[] bArr) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.udc.internal.IUdcService");
                    obtain.writeStrongBinder(zzbrkVar != null ? zzbrkVar.asBinder() : null);
                    obtain.writeByteArray(bArr);
                    this.zzrj.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public static zzbrl zziV(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.udc.internal.IUdcService");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof zzbrl)) ? new C0065zza(iBinder) : (zzbrl) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString("com.google.android.gms.udc.internal.IUdcService");
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.google.android.gms.udc.internal.IUdcService");
                    zza(zzbrk.zza.zziU(parcel.readStrongBinder()), parcel.createByteArray());
                    break;
                case 2:
                    parcel.enforceInterface("com.google.android.gms.udc.internal.IUdcService");
                    zzb(zzbrk.zza.zziU(parcel.readStrongBinder()), parcel.createByteArray());
                    break;
                case 3:
                    parcel.enforceInterface("com.google.android.gms.udc.internal.IUdcService");
                    zzc(zzbrk.zza.zziU(parcel.readStrongBinder()), parcel.createByteArray());
                    break;
                case 4:
                    parcel.enforceInterface("com.google.android.gms.udc.internal.IUdcService");
                    zzd(zzbrk.zza.zziU(parcel.readStrongBinder()), parcel.createByteArray());
                    break;
                case 5:
                    parcel.enforceInterface("com.google.android.gms.udc.internal.IUdcService");
                    zze(zzbrk.zza.zziU(parcel.readStrongBinder()), parcel.createByteArray());
                    break;
                case 6:
                    parcel.enforceInterface("com.google.android.gms.udc.internal.IUdcService");
                    zza(zzbrk.zza.zziU(parcel.readStrongBinder()));
                    break;
                case 7:
                    parcel.enforceInterface("com.google.android.gms.udc.internal.IUdcService");
                    zzf(zzbrk.zza.zziU(parcel.readStrongBinder()), parcel.createByteArray());
                    break;
                case 8:
                    parcel.enforceInterface("com.google.android.gms.udc.internal.IUdcService");
                    zza(zzbrk.zza.zziU(parcel.readStrongBinder()), parcel.readInt() != 0 ? UdcCacheRequest.CREATOR.createFromParcel(parcel) : null);
                    break;
                case 9:
                    parcel.enforceInterface("com.google.android.gms.udc.internal.IUdcService");
                    zza(zzbrk.zza.zziU(parcel.readStrongBinder()), parcel.readInt() != 0 ? UdcSettingsListActivityRequest.CREATOR.createFromParcel(parcel) : null);
                    break;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.writeNoException();
            return true;
        }
    }

    void zza(zzbrk zzbrkVar) throws RemoteException;

    void zza(zzbrk zzbrkVar, UdcCacheRequest udcCacheRequest) throws RemoteException;

    void zza(zzbrk zzbrkVar, UdcSettingsListActivityRequest udcSettingsListActivityRequest) throws RemoteException;

    void zza(zzbrk zzbrkVar, byte[] bArr) throws RemoteException;

    void zzb(zzbrk zzbrkVar, byte[] bArr) throws RemoteException;

    void zzc(zzbrk zzbrkVar, byte[] bArr) throws RemoteException;

    void zzd(zzbrk zzbrkVar, byte[] bArr) throws RemoteException;

    void zze(zzbrk zzbrkVar, byte[] bArr) throws RemoteException;

    void zzf(zzbrk zzbrkVar, byte[] bArr) throws RemoteException;
}
