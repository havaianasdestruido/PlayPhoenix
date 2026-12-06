package com.google.android.gms.internal;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.zzbfg;
import com.google.android.gms.search.global.GetCurrentExperimentIdsCall;
import com.google.android.gms.search.global.GetGlobalSearchSourcesCall;
import com.google.android.gms.search.global.GetPendingExperimentIdsCall;
import com.google.android.gms.search.global.SetExperimentIdsCall;
import com.google.android.gms.search.global.SetIncludeInGlobalSearchCall;

/* loaded from: classes.dex */
public interface zzbfh extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class zza extends Binder implements zzbfh {

        /* renamed from: com.google.android.gms.internal.zzbfh$zza$zza  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0055zza implements zzbfh {
            private IBinder zzrj;

            C0055zza(IBinder iBinder) {
                this.zzrj = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.zzrj;
            }

            @Override // com.google.android.gms.internal.zzbfh
            public void zza(GetCurrentExperimentIdsCall.Request request, zzbfg zzbfgVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.search.global.internal.IGlobalSearchAdminService");
                    if (request != null) {
                        obtain.writeInt(1);
                        request.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(zzbfgVar != null ? zzbfgVar.asBinder() : null);
                    this.zzrj.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbfh
            public void zza(GetGlobalSearchSourcesCall.Request request, zzbfg zzbfgVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.search.global.internal.IGlobalSearchAdminService");
                    if (request != null) {
                        obtain.writeInt(1);
                        request.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(zzbfgVar != null ? zzbfgVar.asBinder() : null);
                    this.zzrj.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbfh
            public void zza(GetPendingExperimentIdsCall.Request request, zzbfg zzbfgVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.search.global.internal.IGlobalSearchAdminService");
                    if (request != null) {
                        obtain.writeInt(1);
                        request.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(zzbfgVar != null ? zzbfgVar.asBinder() : null);
                    this.zzrj.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbfh
            public void zza(SetExperimentIdsCall.Request request, zzbfg zzbfgVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.search.global.internal.IGlobalSearchAdminService");
                    if (request != null) {
                        obtain.writeInt(1);
                        request.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(zzbfgVar != null ? zzbfgVar.asBinder() : null);
                    this.zzrj.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbfh
            public void zza(SetIncludeInGlobalSearchCall.Request request, zzbfg zzbfgVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.search.global.internal.IGlobalSearchAdminService");
                    if (request != null) {
                        obtain.writeInt(1);
                        request.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(zzbfgVar != null ? zzbfgVar.asBinder() : null);
                    this.zzrj.transact(8, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public static zzbfh zzhY(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.search.global.internal.IGlobalSearchAdminService");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof zzbfh)) ? new C0055zza(iBinder) : (zzbfh) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 2) {
                parcel.enforceInterface("com.google.android.gms.search.global.internal.IGlobalSearchAdminService");
                zza(parcel.readInt() != 0 ? GetGlobalSearchSourcesCall.Request.CREATOR.createFromParcel(parcel) : null, zzbfg.zza.zzhX(parcel.readStrongBinder()));
            } else if (i == 3) {
                parcel.enforceInterface("com.google.android.gms.search.global.internal.IGlobalSearchAdminService");
                zza(parcel.readInt() != 0 ? SetExperimentIdsCall.Request.CREATOR.createFromParcel(parcel) : null, zzbfg.zza.zzhX(parcel.readStrongBinder()));
            } else if (i == 4) {
                parcel.enforceInterface("com.google.android.gms.search.global.internal.IGlobalSearchAdminService");
                zza(parcel.readInt() != 0 ? GetCurrentExperimentIdsCall.Request.CREATOR.createFromParcel(parcel) : null, zzbfg.zza.zzhX(parcel.readStrongBinder()));
            } else if (i == 5) {
                parcel.enforceInterface("com.google.android.gms.search.global.internal.IGlobalSearchAdminService");
                zza(parcel.readInt() != 0 ? GetPendingExperimentIdsCall.Request.CREATOR.createFromParcel(parcel) : null, zzbfg.zza.zzhX(parcel.readStrongBinder()));
            } else if (i != 8) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.google.android.gms.search.global.internal.IGlobalSearchAdminService");
                return true;
            } else {
                parcel.enforceInterface("com.google.android.gms.search.global.internal.IGlobalSearchAdminService");
                zza(parcel.readInt() != 0 ? SetIncludeInGlobalSearchCall.Request.CREATOR.createFromParcel(parcel) : null, zzbfg.zza.zzhX(parcel.readStrongBinder()));
            }
            parcel2.writeNoException();
            return true;
        }
    }

    void zza(GetCurrentExperimentIdsCall.Request request, zzbfg zzbfgVar) throws RemoteException;

    void zza(GetGlobalSearchSourcesCall.Request request, zzbfg zzbfgVar) throws RemoteException;

    void zza(GetPendingExperimentIdsCall.Request request, zzbfg zzbfgVar) throws RemoteException;

    void zza(SetExperimentIdsCall.Request request, zzbfg zzbfgVar) throws RemoteException;

    void zza(SetIncludeInGlobalSearchCall.Request request, zzbfg zzbfgVar) throws RemoteException;
}
