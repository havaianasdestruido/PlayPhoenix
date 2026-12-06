package com.google.android.gms.internal;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.zzbfi;
import com.google.android.gms.search.ime.GetCorpusHandlesRegisteredForIMECall;
import com.google.android.gms.search.ime.GetIMEUpdatesCall;

/* loaded from: classes.dex */
public interface zzbfj extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class zza extends Binder implements zzbfj {

        /* renamed from: com.google.android.gms.internal.zzbfj$zza$zza  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0057zza implements zzbfj {
            private IBinder zzrj;

            C0057zza(IBinder iBinder) {
                this.zzrj = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.zzrj;
            }

            @Override // com.google.android.gms.internal.zzbfj
            public void zza(GetCorpusHandlesRegisteredForIMECall.Request request, zzbfi zzbfiVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.search.ime.internal.IIMEUpdatesService");
                    if (request != null) {
                        obtain.writeInt(1);
                        request.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(zzbfiVar != null ? zzbfiVar.asBinder() : null);
                    this.zzrj.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbfj
            public void zza(GetIMEUpdatesCall.Request request, zzbfi zzbfiVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.search.ime.internal.IIMEUpdatesService");
                    if (request != null) {
                        obtain.writeInt(1);
                        request.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(zzbfiVar != null ? zzbfiVar.asBinder() : null);
                    this.zzrj.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public static zzbfj zzia(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.search.ime.internal.IIMEUpdatesService");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof zzbfj)) ? new C0057zza(iBinder) : (zzbfj) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 2) {
                parcel.enforceInterface("com.google.android.gms.search.ime.internal.IIMEUpdatesService");
                zza(parcel.readInt() != 0 ? GetCorpusHandlesRegisteredForIMECall.Request.CREATOR.createFromParcel(parcel) : null, zzbfi.zza.zzhZ(parcel.readStrongBinder()));
            } else if (i != 3) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.google.android.gms.search.ime.internal.IIMEUpdatesService");
                return true;
            } else {
                parcel.enforceInterface("com.google.android.gms.search.ime.internal.IIMEUpdatesService");
                zza(parcel.readInt() != 0 ? GetIMEUpdatesCall.Request.CREATOR.createFromParcel(parcel) : null, zzbfi.zza.zzhZ(parcel.readStrongBinder()));
            }
            parcel2.writeNoException();
            return true;
        }
    }

    void zza(GetCorpusHandlesRegisteredForIMECall.Request request, zzbfi zzbfiVar) throws RemoteException;

    void zza(GetIMEUpdatesCall.Request request, zzbfi zzbfiVar) throws RemoteException;
}
