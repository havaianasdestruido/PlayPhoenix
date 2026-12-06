package com.google.android.gms.internal;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.zzjv;

/* loaded from: classes.dex */
public interface zzex extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class zza extends Binder implements zzex {

        /* renamed from: com.google.android.gms.internal.zzex$zza$zza  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0079zza implements zzex {
            private IBinder zzrj;

            C0079zza(IBinder iBinder) {
                this.zzrj = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.zzrj;
            }

            @Override // com.google.android.gms.internal.zzex
            public IBinder zza(IObjectWrapper iObjectWrapper, zzej zzejVar, String str, zzjv zzjvVar, int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.ads.internal.client.IAdManagerCreator");
                    obtain.writeStrongBinder(iObjectWrapper != null ? iObjectWrapper.asBinder() : null);
                    if (zzejVar != null) {
                        obtain.writeInt(1);
                        zzejVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeString(str);
                    obtain.writeStrongBinder(zzjvVar != null ? zzjvVar.asBinder() : null);
                    obtain.writeInt(i);
                    this.zzrj.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readStrongBinder();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzex
            public IBinder zza(IObjectWrapper iObjectWrapper, zzej zzejVar, String str, zzjv zzjvVar, int i, int i2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.ads.internal.client.IAdManagerCreator");
                    obtain.writeStrongBinder(iObjectWrapper != null ? iObjectWrapper.asBinder() : null);
                    if (zzejVar != null) {
                        obtain.writeInt(1);
                        zzejVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeString(str);
                    obtain.writeStrongBinder(zzjvVar != null ? zzjvVar.asBinder() : null);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    this.zzrj.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readStrongBinder();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public static zzex zzr(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManagerCreator");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof zzex)) ? new C0079zza(iBinder) : (zzex) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            IBinder zza;
            if (i == 1) {
                parcel.enforceInterface("com.google.android.gms.ads.internal.client.IAdManagerCreator");
                zza = zza(IObjectWrapper.zza.zzdZ(parcel.readStrongBinder()), parcel.readInt() != 0 ? zzej.CREATOR.createFromParcel(parcel) : null, parcel.readString(), zzjv.zza.zzM(parcel.readStrongBinder()), parcel.readInt());
            } else if (i != 2) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.google.android.gms.ads.internal.client.IAdManagerCreator");
                return true;
            } else {
                parcel.enforceInterface("com.google.android.gms.ads.internal.client.IAdManagerCreator");
                zza = zza(IObjectWrapper.zza.zzdZ(parcel.readStrongBinder()), parcel.readInt() != 0 ? zzej.CREATOR.createFromParcel(parcel) : null, parcel.readString(), zzjv.zza.zzM(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
            }
            parcel2.writeNoException();
            parcel2.writeStrongBinder(zza);
            return true;
        }
    }

    IBinder zza(IObjectWrapper iObjectWrapper, zzej zzejVar, String str, zzjv zzjvVar, int i) throws RemoteException;

    IBinder zza(IObjectWrapper iObjectWrapper, zzej zzejVar, String str, zzjv zzjvVar, int i, int i2) throws RemoteException;
}
