package com.google.android.gms.dynamite;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* loaded from: classes.dex */
public interface zzb extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class zza extends Binder implements zzb {

        /* renamed from: com.google.android.gms.dynamite.zzb$zza$zza  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0030zza implements zzb {
            private IBinder zzrj;

            C0030zza(IBinder iBinder) {
                this.zzrj = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.zzrj;
            }

            @Override // com.google.android.gms.dynamite.zzb
            public IObjectWrapper zza(IObjectWrapper iObjectWrapper, String str, byte[] bArr) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                    obtain.writeStrongBinder(iObjectWrapper != null ? iObjectWrapper.asBinder() : null);
                    obtain.writeString(str);
                    obtain.writeByteArray(bArr);
                    this.zzrj.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return IObjectWrapper.zza.zzdZ(obtain2.readStrongBinder());
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public static zzb zzeb(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof zzb)) ? new C0030zza(iBinder) : (zzb) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i != 1) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                return true;
            }
            parcel.enforceInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
            IObjectWrapper zza = zza(IObjectWrapper.zza.zzdZ(parcel.readStrongBinder()), parcel.readString(), parcel.createByteArray());
            parcel2.writeNoException();
            parcel2.writeStrongBinder(zza != null ? zza.asBinder() : null);
            return true;
        }
    }

    IObjectWrapper zza(IObjectWrapper iObjectWrapper, String str, byte[] bArr) throws RemoteException;
}
