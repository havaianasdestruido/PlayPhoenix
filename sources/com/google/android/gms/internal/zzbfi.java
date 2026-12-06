package com.google.android.gms.internal;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.search.ime.GetCorpusHandlesRegisteredForIMECall;
import com.google.android.gms.search.ime.GetIMEUpdatesCall;

/* loaded from: classes.dex */
public interface zzbfi extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class zza extends Binder implements zzbfi {

        /* renamed from: com.google.android.gms.internal.zzbfi$zza$zza  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0056zza implements zzbfi {
            private IBinder zzrj;

            C0056zza(IBinder iBinder) {
                this.zzrj = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.zzrj;
            }

            @Override // com.google.android.gms.internal.zzbfi
            public void zza(GetCorpusHandlesRegisteredForIMECall.Response response) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.search.ime.internal.IIMEUpdatesCallbacks");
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

            @Override // com.google.android.gms.internal.zzbfi
            public void zza(GetIMEUpdatesCall.Response response) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.search.ime.internal.IIMEUpdatesCallbacks");
                    if (response != null) {
                        obtain.writeInt(1);
                        response.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(3, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }
        }

        public static zzbfi zzhZ(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.search.ime.internal.IIMEUpdatesCallbacks");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof zzbfi)) ? new C0056zza(iBinder) : (zzbfi) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 2) {
                parcel.enforceInterface("com.google.android.gms.search.ime.internal.IIMEUpdatesCallbacks");
                zza(parcel.readInt() != 0 ? GetCorpusHandlesRegisteredForIMECall.Response.CREATOR.createFromParcel(parcel) : null);
                return true;
            } else if (i == 3) {
                parcel.enforceInterface("com.google.android.gms.search.ime.internal.IIMEUpdatesCallbacks");
                zza(parcel.readInt() != 0 ? GetIMEUpdatesCall.Response.CREATOR.createFromParcel(parcel) : null);
                return true;
            } else if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                parcel2.writeString("com.google.android.gms.search.ime.internal.IIMEUpdatesCallbacks");
                return true;
            }
        }
    }

    void zza(GetCorpusHandlesRegisteredForIMECall.Response response) throws RemoteException;

    void zza(GetIMEUpdatesCall.Response response) throws RemoteException;
}
