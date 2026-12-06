package com.google.android.gms.internal;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.zzbes;
import com.google.android.gms.search.administration.zzd;
import com.google.android.gms.search.administration.zzi;
import com.google.android.gms.search.administration.zzl;
import com.google.android.gms.search.administration.zzo;
import com.google.android.gms.search.administration.zzs;

/* loaded from: classes.dex */
public interface zzbet extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class zza extends Binder implements zzbet {

        /* renamed from: com.google.android.gms.internal.zzbet$zza$zza  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0051zza implements zzbet {
            private IBinder zzrj;

            C0051zza(IBinder iBinder) {
                this.zzrj = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.zzrj;
            }

            @Override // com.google.android.gms.internal.zzbet
            public void zza(Bundle bundle, zzbes zzbesVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.search.administration.internal.ISearchAdministrationService");
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(zzbesVar != null ? zzbesVar.asBinder() : null);
                    this.zzrj.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbet
            public void zza(zzbes zzbesVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.search.administration.internal.ISearchAdministrationService");
                    obtain.writeStrongBinder(zzbesVar != null ? zzbesVar.asBinder() : null);
                    this.zzrj.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbet
            public void zza(zzd.zza zzaVar, zzbes zzbesVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.search.administration.internal.ISearchAdministrationService");
                    if (zzaVar != null) {
                        obtain.writeInt(1);
                        zzaVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(zzbesVar != null ? zzbesVar.asBinder() : null);
                    this.zzrj.transact(8, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbet
            public void zza(zzi.zza zzaVar, zzbes zzbesVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.search.administration.internal.ISearchAdministrationService");
                    if (zzaVar != null) {
                        obtain.writeInt(1);
                        zzaVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(zzbesVar != null ? zzbesVar.asBinder() : null);
                    this.zzrj.transact(6, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbet
            public void zza(zzl.zza zzaVar, zzbes zzbesVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.search.administration.internal.ISearchAdministrationService");
                    if (zzaVar != null) {
                        obtain.writeInt(1);
                        zzaVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(zzbesVar != null ? zzbesVar.asBinder() : null);
                    this.zzrj.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbet
            public void zza(zzo.zzb zzbVar, zzbes zzbesVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.search.administration.internal.ISearchAdministrationService");
                    if (zzbVar != null) {
                        obtain.writeInt(1);
                        zzbVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(zzbesVar != null ? zzbesVar.asBinder() : null);
                    this.zzrj.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbet
            public void zza(zzs.zza zzaVar, zzbes zzbesVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.search.administration.internal.ISearchAdministrationService");
                    if (zzaVar != null) {
                        obtain.writeInt(1);
                        zzaVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(zzbesVar != null ? zzbesVar.asBinder() : null);
                    this.zzrj.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public static zzbet zzhR(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.search.administration.internal.ISearchAdministrationService");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof zzbet)) ? new C0051zza(iBinder) : (zzbet) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString("com.google.android.gms.search.administration.internal.ISearchAdministrationService");
                return true;
            }
            switch (i) {
                case 2:
                    parcel.enforceInterface("com.google.android.gms.search.administration.internal.ISearchAdministrationService");
                    zza(parcel.readInt() != 0 ? zzo.zzb.CREATOR.createFromParcel(parcel) : null, zzbes.zza.zzhQ(parcel.readStrongBinder()));
                    break;
                case 3:
                    parcel.enforceInterface("com.google.android.gms.search.administration.internal.ISearchAdministrationService");
                    zza(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null, zzbes.zza.zzhQ(parcel.readStrongBinder()));
                    break;
                case 4:
                    parcel.enforceInterface("com.google.android.gms.search.administration.internal.ISearchAdministrationService");
                    zza(zzbes.zza.zzhQ(parcel.readStrongBinder()));
                    break;
                case 5:
                    parcel.enforceInterface("com.google.android.gms.search.administration.internal.ISearchAdministrationService");
                    zza(parcel.readInt() != 0 ? zzl.zza.CREATOR.createFromParcel(parcel) : null, zzbes.zza.zzhQ(parcel.readStrongBinder()));
                    break;
                case 6:
                    parcel.enforceInterface("com.google.android.gms.search.administration.internal.ISearchAdministrationService");
                    zza(parcel.readInt() != 0 ? zzi.zza.CREATOR.createFromParcel(parcel) : null, zzbes.zza.zzhQ(parcel.readStrongBinder()));
                    break;
                case 7:
                    parcel.enforceInterface("com.google.android.gms.search.administration.internal.ISearchAdministrationService");
                    zza(parcel.readInt() != 0 ? zzs.zza.CREATOR.createFromParcel(parcel) : null, zzbes.zza.zzhQ(parcel.readStrongBinder()));
                    break;
                case 8:
                    parcel.enforceInterface("com.google.android.gms.search.administration.internal.ISearchAdministrationService");
                    zza(parcel.readInt() != 0 ? zzd.zza.CREATOR.createFromParcel(parcel) : null, zzbes.zza.zzhQ(parcel.readStrongBinder()));
                    break;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.writeNoException();
            return true;
        }
    }

    void zza(Bundle bundle, zzbes zzbesVar) throws RemoteException;

    void zza(zzbes zzbesVar) throws RemoteException;

    void zza(zzd.zza zzaVar, zzbes zzbesVar) throws RemoteException;

    void zza(zzi.zza zzaVar, zzbes zzbesVar) throws RemoteException;

    void zza(zzl.zza zzaVar, zzbes zzbesVar) throws RemoteException;

    void zza(zzo.zzb zzbVar, zzbes zzbesVar) throws RemoteException;

    void zza(zzs.zza zzaVar, zzbes zzbesVar) throws RemoteException;
}
