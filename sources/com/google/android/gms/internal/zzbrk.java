package com.google.android.gms.internal;

import android.app.PendingIntent;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.udc.SettingDisplayInfo;
import com.google.android.gms.udc.SettingState;
import com.google.android.gms.udc.UdcCacheResponse;
import java.util.List;

/* loaded from: classes.dex */
public interface zzbrk extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class zza extends Binder implements zzbrk {

        /* renamed from: com.google.android.gms.internal.zzbrk$zza$zza  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0064zza implements zzbrk {
            private IBinder zzrj;

            C0064zza(IBinder iBinder) {
                this.zzrj = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.zzrj;
            }

            @Override // com.google.android.gms.internal.zzbrk
            public void zza(Status status, SettingDisplayInfo settingDisplayInfo, PendingIntent pendingIntent) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.udc.internal.IUdcCallbacks");
                    if (status != null) {
                        obtain.writeInt(1);
                        status.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (settingDisplayInfo != null) {
                        obtain.writeInt(1);
                        settingDisplayInfo.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (pendingIntent != null) {
                        obtain.writeInt(1);
                        pendingIntent.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(7, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbrk
            public void zza(Status status, UdcCacheResponse udcCacheResponse) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.udc.internal.IUdcCallbacks");
                    if (status != null) {
                        obtain.writeInt(1);
                        status.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (udcCacheResponse != null) {
                        obtain.writeInt(1);
                        udcCacheResponse.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(8, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbrk
            public void zzb(Status status, PendingIntent pendingIntent) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.udc.internal.IUdcCallbacks");
                    if (status != null) {
                        obtain.writeInt(1);
                        status.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (pendingIntent != null) {
                        obtain.writeInt(1);
                        pendingIntent.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(6, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbrk
            public void zzb(Status status, byte[] bArr) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.udc.internal.IUdcCallbacks");
                    if (status != null) {
                        obtain.writeInt(1);
                        status.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeByteArray(bArr);
                    this.zzrj.transact(1, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbrk
            public void zzc(Status status, byte[] bArr) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.udc.internal.IUdcCallbacks");
                    if (status != null) {
                        obtain.writeInt(1);
                        status.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeByteArray(bArr);
                    this.zzrj.transact(2, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbrk
            public void zzd(Status status, byte[] bArr) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.udc.internal.IUdcCallbacks");
                    if (status != null) {
                        obtain.writeInt(1);
                        status.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeByteArray(bArr);
                    this.zzrj.transact(3, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbrk
            public void zze(Status status, List<SettingState> list) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.udc.internal.IUdcCallbacks");
                    if (status != null) {
                        obtain.writeInt(1);
                        status.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeTypedList(list);
                    this.zzrj.transact(5, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbrk
            public void zze(Status status, byte[] bArr) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.udc.internal.IUdcCallbacks");
                    if (status != null) {
                        obtain.writeInt(1);
                        status.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeByteArray(bArr);
                    this.zzrj.transact(4, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }
        }

        public zza() {
            attachInterface(this, "com.google.android.gms.udc.internal.IUdcCallbacks");
        }

        public static zzbrk zziU(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.udc.internal.IUdcCallbacks");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof zzbrk)) ? new C0064zza(iBinder) : (zzbrk) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString("com.google.android.gms.udc.internal.IUdcCallbacks");
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.google.android.gms.udc.internal.IUdcCallbacks");
                    zzb(parcel.readInt() != 0 ? Status.CREATOR.createFromParcel(parcel) : null, parcel.createByteArray());
                    return true;
                case 2:
                    parcel.enforceInterface("com.google.android.gms.udc.internal.IUdcCallbacks");
                    zzc(parcel.readInt() != 0 ? Status.CREATOR.createFromParcel(parcel) : null, parcel.createByteArray());
                    return true;
                case 3:
                    parcel.enforceInterface("com.google.android.gms.udc.internal.IUdcCallbacks");
                    zzd(parcel.readInt() != 0 ? Status.CREATOR.createFromParcel(parcel) : null, parcel.createByteArray());
                    return true;
                case 4:
                    parcel.enforceInterface("com.google.android.gms.udc.internal.IUdcCallbacks");
                    zze(parcel.readInt() != 0 ? Status.CREATOR.createFromParcel(parcel) : null, parcel.createByteArray());
                    return true;
                case 5:
                    parcel.enforceInterface("com.google.android.gms.udc.internal.IUdcCallbacks");
                    zze(parcel.readInt() != 0 ? Status.CREATOR.createFromParcel(parcel) : null, parcel.createTypedArrayList(SettingState.CREATOR));
                    return true;
                case 6:
                    parcel.enforceInterface("com.google.android.gms.udc.internal.IUdcCallbacks");
                    zzb(parcel.readInt() != 0 ? Status.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (PendingIntent) PendingIntent.CREATOR.createFromParcel(parcel) : null);
                    return true;
                case 7:
                    parcel.enforceInterface("com.google.android.gms.udc.internal.IUdcCallbacks");
                    zza(parcel.readInt() != 0 ? Status.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? SettingDisplayInfo.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (PendingIntent) PendingIntent.CREATOR.createFromParcel(parcel) : null);
                    return true;
                case 8:
                    parcel.enforceInterface("com.google.android.gms.udc.internal.IUdcCallbacks");
                    zza(parcel.readInt() != 0 ? Status.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? UdcCacheResponse.CREATOR.createFromParcel(parcel) : null);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    void zza(Status status, SettingDisplayInfo settingDisplayInfo, PendingIntent pendingIntent) throws RemoteException;

    void zza(Status status, UdcCacheResponse udcCacheResponse) throws RemoteException;

    void zzb(Status status, PendingIntent pendingIntent) throws RemoteException;

    void zzb(Status status, byte[] bArr) throws RemoteException;

    void zzc(Status status, byte[] bArr) throws RemoteException;

    void zzd(Status status, byte[] bArr) throws RemoteException;

    void zze(Status status, List<SettingState> list) throws RemoteException;

    void zze(Status status, byte[] bArr) throws RemoteException;
}
