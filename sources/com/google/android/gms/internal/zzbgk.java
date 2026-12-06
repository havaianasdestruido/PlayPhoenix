package com.google.android.gms.internal;

import android.accounts.Account;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.internal.zzr;
import com.google.android.gms.common.internal.zzx;
import com.google.android.gms.internal.zzbgj;

/* loaded from: classes.dex */
public interface zzbgk extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class zza extends Binder implements zzbgk {

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: com.google.android.gms.internal.zzbgk$zza$zza  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0063zza implements zzbgk {
            private IBinder zzrj;

            C0063zza(IBinder iBinder) {
                this.zzrj = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.zzrj;
            }

            @Override // com.google.android.gms.internal.zzbgk
            public void zza(int i, Account account, zzbgj zzbgjVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.signin.internal.ISignInService");
                    obtain.writeInt(i);
                    if (account != null) {
                        obtain.writeInt(1);
                        account.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(zzbgjVar != null ? zzbgjVar.asBinder() : null);
                    this.zzrj.transact(8, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbgk
            public void zza(com.google.android.gms.common.internal.zzad zzadVar, com.google.android.gms.common.internal.zzx zzxVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.signin.internal.ISignInService");
                    if (zzadVar != null) {
                        obtain.writeInt(1);
                        zzadVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(zzxVar != null ? zzxVar.asBinder() : null);
                    this.zzrj.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbgk
            public void zza(com.google.android.gms.common.internal.zzd zzdVar, zzbgj zzbgjVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.signin.internal.ISignInService");
                    if (zzdVar != null) {
                        obtain.writeInt(1);
                        zzdVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(zzbgjVar != null ? zzbgjVar.asBinder() : null);
                    this.zzrj.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbgk
            public void zza(com.google.android.gms.common.internal.zzr zzrVar, int i, boolean z) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.signin.internal.ISignInService");
                    obtain.writeStrongBinder(zzrVar != null ? zzrVar.asBinder() : null);
                    obtain.writeInt(i);
                    obtain.writeInt(z ? 1 : 0);
                    this.zzrj.transact(9, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbgk
            public void zza(zzbgh zzbghVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.signin.internal.ISignInService");
                    if (zzbghVar != null) {
                        obtain.writeInt(1);
                        zzbghVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbgk
            public void zza(zzbgl zzbglVar, zzbgj zzbgjVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.signin.internal.ISignInService");
                    if (zzbglVar != null) {
                        obtain.writeInt(1);
                        zzbglVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(zzbgjVar != null ? zzbgjVar.asBinder() : null);
                    this.zzrj.transact(10, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbgk
            public void zza(zzbgo zzbgoVar, zzbgj zzbgjVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.signin.internal.ISignInService");
                    if (zzbgoVar != null) {
                        obtain.writeInt(1);
                        zzbgoVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(zzbgjVar != null ? zzbgjVar.asBinder() : null);
                    this.zzrj.transact(12, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbgk
            public void zzb(zzbgj zzbgjVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.signin.internal.ISignInService");
                    obtain.writeStrongBinder(zzbgjVar != null ? zzbgjVar.asBinder() : null);
                    this.zzrj.transact(11, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbgk
            public void zzbq(boolean z) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.signin.internal.ISignInService");
                    obtain.writeInt(z ? 1 : 0);
                    this.zzrj.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbgk
            public void zzbr(boolean z) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.signin.internal.ISignInService");
                    obtain.writeInt(z ? 1 : 0);
                    this.zzrj.transact(13, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbgk
            public void zzvG(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.signin.internal.ISignInService");
                    obtain.writeInt(i);
                    this.zzrj.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public static zzbgk zzim(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof zzbgk)) ? new C0063zza(iBinder) : (zzbgk) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 2) {
                parcel.enforceInterface("com.google.android.gms.signin.internal.ISignInService");
                zza(parcel.readInt() != 0 ? com.google.android.gms.common.internal.zzd.CREATOR.createFromParcel(parcel) : null, zzbgj.zza.zzil(parcel.readStrongBinder()));
            } else if (i != 3) {
                if (i == 4) {
                    parcel.enforceInterface("com.google.android.gms.signin.internal.ISignInService");
                    zzbq(parcel.readInt() != 0);
                } else if (i == 5) {
                    parcel.enforceInterface("com.google.android.gms.signin.internal.ISignInService");
                    zza(parcel.readInt() != 0 ? com.google.android.gms.common.internal.zzad.CREATOR.createFromParcel(parcel) : null, zzx.zza.zzdj(parcel.readStrongBinder()));
                } else if (i == 1598968902) {
                    parcel2.writeString("com.google.android.gms.signin.internal.ISignInService");
                    return true;
                } else {
                    switch (i) {
                        case 7:
                            parcel.enforceInterface("com.google.android.gms.signin.internal.ISignInService");
                            zzvG(parcel.readInt());
                            break;
                        case 8:
                            parcel.enforceInterface("com.google.android.gms.signin.internal.ISignInService");
                            zza(parcel.readInt(), parcel.readInt() != 0 ? (Account) Account.CREATOR.createFromParcel(parcel) : null, zzbgj.zza.zzil(parcel.readStrongBinder()));
                            break;
                        case 9:
                            parcel.enforceInterface("com.google.android.gms.signin.internal.ISignInService");
                            zza(zzr.zza.zzde(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0);
                            break;
                        case 10:
                            parcel.enforceInterface("com.google.android.gms.signin.internal.ISignInService");
                            zza(parcel.readInt() != 0 ? zzbgl.CREATOR.createFromParcel(parcel) : null, zzbgj.zza.zzil(parcel.readStrongBinder()));
                            break;
                        case 11:
                            parcel.enforceInterface("com.google.android.gms.signin.internal.ISignInService");
                            zzb(zzbgj.zza.zzil(parcel.readStrongBinder()));
                            break;
                        case 12:
                            parcel.enforceInterface("com.google.android.gms.signin.internal.ISignInService");
                            zza(parcel.readInt() != 0 ? zzbgo.CREATOR.createFromParcel(parcel) : null, zzbgj.zza.zzil(parcel.readStrongBinder()));
                            break;
                        case 13:
                            parcel.enforceInterface("com.google.android.gms.signin.internal.ISignInService");
                            zzbr(parcel.readInt() != 0);
                            break;
                        default:
                            return super.onTransact(i, parcel, parcel2, i2);
                    }
                }
            } else {
                parcel.enforceInterface("com.google.android.gms.signin.internal.ISignInService");
                zza(parcel.readInt() != 0 ? zzbgh.CREATOR.createFromParcel(parcel) : null);
            }
            parcel2.writeNoException();
            return true;
        }
    }

    void zza(int i, Account account, zzbgj zzbgjVar) throws RemoteException;

    void zza(com.google.android.gms.common.internal.zzad zzadVar, com.google.android.gms.common.internal.zzx zzxVar) throws RemoteException;

    void zza(com.google.android.gms.common.internal.zzd zzdVar, zzbgj zzbgjVar) throws RemoteException;

    void zza(com.google.android.gms.common.internal.zzr zzrVar, int i, boolean z) throws RemoteException;

    void zza(zzbgh zzbghVar) throws RemoteException;

    void zza(zzbgl zzbglVar, zzbgj zzbgjVar) throws RemoteException;

    void zza(zzbgo zzbgoVar, zzbgj zzbgjVar) throws RemoteException;

    void zzb(zzbgj zzbgjVar) throws RemoteException;

    void zzbq(boolean z) throws RemoteException;

    void zzbr(boolean z) throws RemoteException;

    void zzvG(int i) throws RemoteException;
}
