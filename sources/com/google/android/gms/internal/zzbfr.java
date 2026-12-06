package com.google.android.gms.internal;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.search.nativeapi.GetNativeApiInfoCall;

/* loaded from: classes.dex */
public interface zzbfr extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class zza extends Binder implements zzbfr {

        /* renamed from: com.google.android.gms.internal.zzbfr$zza$zza  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0058zza implements zzbfr {
            private IBinder zzrj;

            C0058zza(IBinder iBinder) {
                this.zzrj = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.zzrj;
            }

            @Override // com.google.android.gms.internal.zzbfr
            public void zza(GetNativeApiInfoCall.Response response) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.search.nativeapi.internal.INativeApiCallbacks");
                    if (response != null) {
                        obtain.writeInt(1);
                        response.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(2, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }
        }

        public static zzbfr zzif(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.search.nativeapi.internal.INativeApiCallbacks");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof zzbfr)) ? new C0058zza(iBinder) : (zzbfr) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 2) {
                parcel.enforceInterface("com.google.android.gms.search.nativeapi.internal.INativeApiCallbacks");
                zza(parcel.readInt() != 0 ? GetNativeApiInfoCall.Response.CREATOR.createFromParcel(parcel) : null);
                return true;
            } else if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                parcel2.writeString("com.google.android.gms.search.nativeapi.internal.INativeApiCallbacks");
                return true;
            }
        }
    }

    void zza(GetNativeApiInfoCall.Response response) throws RemoteException;
}
