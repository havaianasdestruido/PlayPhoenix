package com.google.android.gms.internal;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.search.administration.zzd;
import com.google.android.gms.search.administration.zzi;
import com.google.android.gms.search.administration.zzl;
import com.google.android.gms.search.administration.zzo;
import com.google.android.gms.search.administration.zzs;

/* loaded from: classes.dex */
public interface zzbes extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class zza extends Binder implements zzbes {

        /* renamed from: com.google.android.gms.internal.zzbes$zza$zza  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0050zza implements zzbes {
            private IBinder zzrj;

            C0050zza(IBinder iBinder) {
                this.zzrj = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.zzrj;
            }

            @Override // com.google.android.gms.internal.zzbes
            public void zza(com.google.android.gms.search.administration.zzb zzbVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.search.administration.internal.ISearchAdministrationCallbacks");
                    if (zzbVar != null) {
                        obtain.writeInt(1);
                        zzbVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(3, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbes
            public void zza(zzd.zzb zzbVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.search.administration.internal.ISearchAdministrationCallbacks");
                    if (zzbVar != null) {
                        obtain.writeInt(1);
                        zzbVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(8, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbes
            public void zza(zzi.zzb zzbVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.search.administration.internal.ISearchAdministrationCallbacks");
                    if (zzbVar != null) {
                        obtain.writeInt(1);
                        zzbVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(6, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbes
            public void zza(zzl.zzb zzbVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.search.administration.internal.ISearchAdministrationCallbacks");
                    if (zzbVar != null) {
                        obtain.writeInt(1);
                        zzbVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(5, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbes
            public void zza(zzo.zzc zzcVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.search.administration.internal.ISearchAdministrationCallbacks");
                    if (zzcVar != null) {
                        obtain.writeInt(1);
                        zzcVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(2, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbes
            public void zza(zzs.zzb zzbVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.search.administration.internal.ISearchAdministrationCallbacks");
                    if (zzbVar != null) {
                        obtain.writeInt(1);
                        zzbVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(7, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbes
            public void zzdT(Status status) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.search.administration.internal.ISearchAdministrationCallbacks");
                    if (status != null) {
                        obtain.writeInt(1);
                        status.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(4, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }
        }

        public static zzbes zzhQ(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.search.administration.internal.ISearchAdministrationCallbacks");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof zzbes)) ? new C0050zza(iBinder) : (zzbes) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString("com.google.android.gms.search.administration.internal.ISearchAdministrationCallbacks");
                return true;
            }
            switch (i) {
                case 2:
                    parcel.enforceInterface("com.google.android.gms.search.administration.internal.ISearchAdministrationCallbacks");
                    zza(parcel.readInt() != 0 ? zzo.zzc.CREATOR.createFromParcel(parcel) : null);
                    return true;
                case 3:
                    parcel.enforceInterface("com.google.android.gms.search.administration.internal.ISearchAdministrationCallbacks");
                    zza(parcel.readInt() != 0 ? com.google.android.gms.search.administration.zzb.CREATOR.createFromParcel(parcel) : null);
                    return true;
                case 4:
                    parcel.enforceInterface("com.google.android.gms.search.administration.internal.ISearchAdministrationCallbacks");
                    zzdT(parcel.readInt() != 0 ? Status.CREATOR.createFromParcel(parcel) : null);
                    return true;
                case 5:
                    parcel.enforceInterface("com.google.android.gms.search.administration.internal.ISearchAdministrationCallbacks");
                    zza(parcel.readInt() != 0 ? zzl.zzb.CREATOR.createFromParcel(parcel) : null);
                    return true;
                case 6:
                    parcel.enforceInterface("com.google.android.gms.search.administration.internal.ISearchAdministrationCallbacks");
                    zza(parcel.readInt() != 0 ? zzi.zzb.CREATOR.createFromParcel(parcel) : null);
                    return true;
                case 7:
                    parcel.enforceInterface("com.google.android.gms.search.administration.internal.ISearchAdministrationCallbacks");
                    zza(parcel.readInt() != 0 ? zzs.zzb.CREATOR.createFromParcel(parcel) : null);
                    return true;
                case 8:
                    parcel.enforceInterface("com.google.android.gms.search.administration.internal.ISearchAdministrationCallbacks");
                    zza(parcel.readInt() != 0 ? zzd.zzb.CREATOR.createFromParcel(parcel) : null);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    void zza(com.google.android.gms.search.administration.zzb zzbVar) throws RemoteException;

    void zza(zzd.zzb zzbVar) throws RemoteException;

    void zza(zzi.zzb zzbVar) throws RemoteException;

    void zza(zzl.zzb zzbVar) throws RemoteException;

    void zza(zzo.zzc zzcVar) throws RemoteException;

    void zza(zzs.zzb zzbVar) throws RemoteException;

    void zzdT(Status status) throws RemoteException;
}
