package com.google.android.gms.internal;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.zzbfr;
import com.google.android.gms.search.nativeapi.GetNativeApiInfoCall;

/* loaded from: classes.dex */
public interface zzbfs extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class zza extends Binder implements zzbfs {

        /* renamed from: com.google.android.gms.internal.zzbfs$zza$zza  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0059zza implements zzbfs {
            private IBinder zzrj;

            C0059zza(IBinder iBinder) {
                this.zzrj = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.zzrj;
            }

            @Override // com.google.android.gms.internal.zzbfs
            public void zza(GetNativeApiInfoCall.Request request, zzbfr zzbfrVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.search.nativeapi.internal.INativeApiService");
                    if (request != null) {
                        obtain.writeInt(1);
                        request.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(zzbfrVar != null ? zzbfrVar.asBinder() : null);
                    this.zzrj.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public static zzbfs zzig(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.search.nativeapi.internal.INativeApiService");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof zzbfs)) ? new C0059zza(iBinder) : (zzbfs) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i != 2) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.google.android.gms.search.nativeapi.internal.INativeApiService");
                return true;
            }
            parcel.enforceInterface("com.google.android.gms.search.nativeapi.internal.INativeApiService");
            zza(parcel.readInt() != 0 ? GetNativeApiInfoCall.Request.CREATOR.createFromParcel(parcel) : null, zzbfr.zza.zzif(parcel.readStrongBinder()));
            parcel2.writeNoException();
            return true;
        }
    }

    void zza(GetNativeApiInfoCall.Request request, zzbfr zzbfrVar) throws RemoteException;
}
