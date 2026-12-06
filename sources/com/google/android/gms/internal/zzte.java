package com.google.android.gms.internal;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.api.credentials.CredentialRequest;
import com.google.android.gms.internal.zztd;

/* loaded from: classes.dex */
public interface zzte extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class zza extends Binder implements zzte {

        /* renamed from: com.google.android.gms.internal.zzte$zza$zza  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0140zza implements zzte {
            private IBinder zzrj;

            C0140zza(IBinder iBinder) {
                this.zzrj = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.zzrj;
            }

            @Override // com.google.android.gms.internal.zzte
            public void zza(zztd zztdVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
                    obtain.writeStrongBinder(zztdVar != null ? zztdVar.asBinder() : null);
                    this.zzrj.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzte
            public void zza(zztd zztdVar, CredentialRequest credentialRequest) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
                    obtain.writeStrongBinder(zztdVar != null ? zztdVar.asBinder() : null);
                    if (credentialRequest != null) {
                        obtain.writeInt(1);
                        credentialRequest.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzte
            public void zza(zztd zztdVar, zzsy zzsyVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
                    obtain.writeStrongBinder(zztdVar != null ? zztdVar.asBinder() : null);
                    if (zzsyVar != null) {
                        obtain.writeInt(1);
                        zzsyVar.writeToParcel(obtain, 0);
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

            @Override // com.google.android.gms.internal.zzte
            public void zza(zztd zztdVar, zzta zztaVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
                    obtain.writeStrongBinder(zztdVar != null ? zztdVar.asBinder() : null);
                    if (zztaVar != null) {
                        obtain.writeInt(1);
                        zztaVar.writeToParcel(obtain, 0);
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

            @Override // com.google.android.gms.internal.zzte
            public void zza(zztd zztdVar, zztf zztfVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
                    obtain.writeStrongBinder(zztdVar != null ? zztdVar.asBinder() : null);
                    if (zztfVar != null) {
                        obtain.writeInt(1);
                        zztfVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public static zzte zzaS(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof zzte)) ? new C0140zza(iBinder) : (zzte) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
                zza(zztd.zza.zzaR(parcel.readStrongBinder()), parcel.readInt() != 0 ? CredentialRequest.CREATOR.createFromParcel(parcel) : null);
            } else if (i == 2) {
                parcel.enforceInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
                zza(zztd.zza.zzaR(parcel.readStrongBinder()), parcel.readInt() != 0 ? zztf.CREATOR.createFromParcel(parcel) : null);
            } else if (i == 3) {
                parcel.enforceInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
                zza(zztd.zza.zzaR(parcel.readStrongBinder()), parcel.readInt() != 0 ? zzsy.CREATOR.createFromParcel(parcel) : null);
            } else if (i == 4) {
                parcel.enforceInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
                zza(zztd.zza.zzaR(parcel.readStrongBinder()));
            } else if (i != 5) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
                return true;
            } else {
                parcel.enforceInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
                zza(zztd.zza.zzaR(parcel.readStrongBinder()), parcel.readInt() != 0 ? zzta.CREATOR.createFromParcel(parcel) : null);
            }
            parcel2.writeNoException();
            return true;
        }
    }

    void zza(zztd zztdVar) throws RemoteException;

    void zza(zztd zztdVar, CredentialRequest credentialRequest) throws RemoteException;

    void zza(zztd zztdVar, zzsy zzsyVar) throws RemoteException;

    void zza(zztd zztdVar, zzta zztaVar) throws RemoteException;

    void zza(zztd zztdVar, zztf zztfVar) throws RemoteException;
}
