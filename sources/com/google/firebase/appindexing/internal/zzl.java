package com.google.firebase.appindexing.internal;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.zzzp;
import com.google.firebase.appindexing.internal.zzk;

/* loaded from: classes2.dex */
public interface zzl extends IInterface {

    /* loaded from: classes2.dex */
    public static abstract class zza extends Binder implements zzl {

        /* renamed from: com.google.firebase.appindexing.internal.zzl$zza$zza  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        private static class C0204zza implements zzl {
            private IBinder zzrj;

            C0204zza(IBinder iBinder) {
                this.zzrj = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.zzrj;
            }

            @Override // com.google.firebase.appindexing.internal.zzl
            public void zza(zzzp zzzpVar, zzq zzqVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.firebase.appindexing.internal.IAppIndexingService");
                    obtain.writeStrongBinder(zzzpVar != null ? zzzpVar.asBinder() : null);
                    if (zzqVar != null) {
                        obtain.writeInt(1);
                        zzqVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.firebase.appindexing.internal.zzl
            public void zza(zzzp zzzpVar, Thing[] thingArr) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.firebase.appindexing.internal.IAppIndexingService");
                    obtain.writeStrongBinder(zzzpVar != null ? zzzpVar.asBinder() : null);
                    obtain.writeTypedArray(thingArr, 0);
                    this.zzrj.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.firebase.appindexing.internal.zzl
            public void zza(zzzp zzzpVar, String[] strArr) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.firebase.appindexing.internal.IAppIndexingService");
                    obtain.writeStrongBinder(zzzpVar != null ? zzzpVar.asBinder() : null);
                    obtain.writeStringArray(strArr);
                    this.zzrj.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.firebase.appindexing.internal.zzl
            public void zza(zzk zzkVar, zzg zzgVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.firebase.appindexing.internal.IAppIndexingService");
                    obtain.writeStrongBinder(zzkVar != null ? zzkVar.asBinder() : null);
                    if (zzgVar != null) {
                        obtain.writeInt(1);
                        zzgVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.firebase.appindexing.internal.zzl
            public void zze(zzzp zzzpVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.firebase.appindexing.internal.IAppIndexingService");
                    obtain.writeStrongBinder(zzzpVar != null ? zzzpVar.asBinder() : null);
                    this.zzrj.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public static zzl zzjD(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.firebase.appindexing.internal.IAppIndexingService");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof zzl)) ? new C0204zza(iBinder) : (zzl) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface("com.google.firebase.appindexing.internal.IAppIndexingService");
                zza(zzzp.zza.zzcX(parcel.readStrongBinder()), (Thing[]) parcel.createTypedArray(Thing.CREATOR));
            } else if (i == 2) {
                parcel.enforceInterface("com.google.firebase.appindexing.internal.IAppIndexingService");
                zza(zzzp.zza.zzcX(parcel.readStrongBinder()), parcel.createStringArray());
            } else if (i != 3) {
                if (i == 4) {
                    parcel.enforceInterface("com.google.firebase.appindexing.internal.IAppIndexingService");
                    zza(zzzp.zza.zzcX(parcel.readStrongBinder()), parcel.readInt() != 0 ? zzq.CREATOR.createFromParcel(parcel) : null);
                } else if (i != 5) {
                    if (i != 1598968902) {
                        return super.onTransact(i, parcel, parcel2, i2);
                    }
                    parcel2.writeString("com.google.firebase.appindexing.internal.IAppIndexingService");
                    return true;
                } else {
                    parcel.enforceInterface("com.google.firebase.appindexing.internal.IAppIndexingService");
                    zza(zzk.zza.zzjC(parcel.readStrongBinder()), parcel.readInt() != 0 ? zzg.CREATOR.createFromParcel(parcel) : null);
                }
            } else {
                parcel.enforceInterface("com.google.firebase.appindexing.internal.IAppIndexingService");
                zze(zzzp.zza.zzcX(parcel.readStrongBinder()));
            }
            parcel2.writeNoException();
            return true;
        }
    }

    void zza(zzzp zzzpVar, zzq zzqVar) throws RemoteException;

    void zza(zzzp zzzpVar, Thing[] thingArr) throws RemoteException;

    void zza(zzzp zzzpVar, String[] strArr) throws RemoteException;

    void zza(zzk zzkVar, zzg zzgVar) throws RemoteException;

    void zze(zzzp zzzpVar) throws RemoteException;
}
