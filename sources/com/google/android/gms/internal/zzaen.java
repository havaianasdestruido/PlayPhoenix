package com.google.android.gms.internal;

import android.app.PendingIntent;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.zzael;
import com.google.android.gms.internal.zzaem;

/* loaded from: classes.dex */
public interface zzaen extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class zza extends Binder implements zzaen {

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: com.google.android.gms.internal.zzaen$zza$zza  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0041zza implements zzaen {
            private IBinder zzrj;

            C0041zza(IBinder iBinder) {
                this.zzrj = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.zzrj;
            }

            @Override // com.google.android.gms.internal.zzaen
            public void zza(zzaem zzaemVar, String str, String str2, String str3, zzada zzadaVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.contextmanager.internal.IContextManagerService");
                    obtain.writeStrongBinder(zzaemVar != null ? zzaemVar.asBinder() : null);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    if (zzadaVar != null) {
                        obtain.writeInt(1);
                        zzadaVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(17, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzaen
            public void zza(zzaem zzaemVar, String str, String str2, String str3, zzadc zzadcVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.contextmanager.internal.IContextManagerService");
                    obtain.writeStrongBinder(zzaemVar != null ? zzaemVar.asBinder() : null);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    if (zzadcVar != null) {
                        obtain.writeInt(1);
                        zzadcVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(16, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzaen
            public void zza(zzaem zzaemVar, String str, String str2, String str3, zzadk zzadkVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.contextmanager.internal.IContextManagerService");
                    obtain.writeStrongBinder(zzaemVar != null ? zzaemVar.asBinder() : null);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    if (zzadkVar != null) {
                        obtain.writeInt(1);
                        zzadkVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(13, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzaen
            public void zza(zzaem zzaemVar, String str, String str2, String str3, zzaed zzaedVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.contextmanager.internal.IContextManagerService");
                    obtain.writeStrongBinder(zzaemVar != null ? zzaemVar.asBinder() : null);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    if (zzaedVar != null) {
                        obtain.writeInt(1);
                        zzaedVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(14, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzaen
            public void zza(zzaem zzaemVar, String str, String str2, String str3, zzaed zzaedVar, zzaex zzaexVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.contextmanager.internal.IContextManagerService");
                    obtain.writeStrongBinder(zzaemVar != null ? zzaemVar.asBinder() : null);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    if (zzaedVar != null) {
                        obtain.writeInt(1);
                        zzaedVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (zzaexVar != null) {
                        obtain.writeInt(1);
                        zzaexVar.writeToParcel(obtain, 0);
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

            @Override // com.google.android.gms.internal.zzaen
            public void zza(zzaem zzaemVar, String str, String str2, String str3, zzaed zzaedVar, zzaex zzaexVar, zzael zzaelVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.contextmanager.internal.IContextManagerService");
                    obtain.writeStrongBinder(zzaemVar != null ? zzaemVar.asBinder() : null);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    if (zzaedVar != null) {
                        obtain.writeInt(1);
                        zzaedVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (zzaexVar != null) {
                        obtain.writeInt(1);
                        zzaexVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(zzaelVar != null ? zzaelVar.asBinder() : null);
                    this.zzrj.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzaen
            public void zza(zzaem zzaemVar, String str, String str2, String str3, zzaed zzaedVar, zzaex zzaexVar, zzael zzaelVar, PendingIntent pendingIntent) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.contextmanager.internal.IContextManagerService");
                    obtain.writeStrongBinder(zzaemVar != null ? zzaemVar.asBinder() : null);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    if (zzaedVar != null) {
                        obtain.writeInt(1);
                        zzaedVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (zzaexVar != null) {
                        obtain.writeInt(1);
                        zzaexVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(zzaelVar != null ? zzaelVar.asBinder() : null);
                    if (pendingIntent != null) {
                        obtain.writeInt(1);
                        pendingIntent.writeToParcel(obtain, 0);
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

            @Override // com.google.android.gms.internal.zzaen
            public void zza(zzaem zzaemVar, String str, String str2, String str3, zzael zzaelVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.contextmanager.internal.IContextManagerService");
                    obtain.writeStrongBinder(zzaemVar != null ? zzaemVar.asBinder() : null);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    obtain.writeStrongBinder(zzaelVar != null ? zzaelVar.asBinder() : null);
                    this.zzrj.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzaen
            public void zza(zzaem zzaemVar, String str, String str2, String str3, zzael zzaelVar, PendingIntent pendingIntent) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.contextmanager.internal.IContextManagerService");
                    obtain.writeStrongBinder(zzaemVar != null ? zzaemVar.asBinder() : null);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    obtain.writeStrongBinder(zzaelVar != null ? zzaelVar.asBinder() : null);
                    if (pendingIntent != null) {
                        obtain.writeInt(1);
                        pendingIntent.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(6, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzaen
            public void zza(zzaem zzaemVar, String str, String str2, String str3, zzaeo zzaeoVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.contextmanager.internal.IContextManagerService");
                    obtain.writeStrongBinder(zzaemVar != null ? zzaemVar.asBinder() : null);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    if (zzaeoVar != null) {
                        obtain.writeInt(1);
                        zzaeoVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(12, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzaen
            public void zza(zzaem zzaemVar, String str, String str2, String str3, zzafb zzafbVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.contextmanager.internal.IContextManagerService");
                    obtain.writeStrongBinder(zzaemVar != null ? zzaemVar.asBinder() : null);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    if (zzafbVar != null) {
                        obtain.writeInt(1);
                        zzafbVar.writeToParcel(obtain, 0);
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

            @Override // com.google.android.gms.internal.zzaen
            public void zza(zzaem zzaemVar, String str, String str2, String str3, zzup zzupVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.contextmanager.internal.IContextManagerService");
                    obtain.writeStrongBinder(zzaemVar != null ? zzaemVar.asBinder() : null);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    if (zzupVar != null) {
                        obtain.writeInt(1);
                        zzupVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(15, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public static zzaen zzdy(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.contextmanager.internal.IContextManagerService");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof zzaen)) ? new C0041zza(iBinder) : (zzaen) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString("com.google.android.gms.contextmanager.internal.IContextManagerService");
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.google.android.gms.contextmanager.internal.IContextManagerService");
                    zza(zzaem.zza.zzdx(parcel.readStrongBinder()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? zzafb.CREATOR.createFromParcel(parcel) : null);
                    break;
                case 2:
                    parcel.enforceInterface("com.google.android.gms.contextmanager.internal.IContextManagerService");
                    zza(zzaem.zza.zzdx(parcel.readStrongBinder()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? zzaed.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? zzaex.CREATOR.createFromParcel(parcel) : null);
                    break;
                case 3:
                    parcel.enforceInterface("com.google.android.gms.contextmanager.internal.IContextManagerService");
                    zza(zzaem.zza.zzdx(parcel.readStrongBinder()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? zzaed.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? zzaex.CREATOR.createFromParcel(parcel) : null, zzael.zza.zzdw(parcel.readStrongBinder()));
                    break;
                case 4:
                    parcel.enforceInterface("com.google.android.gms.contextmanager.internal.IContextManagerService");
                    zza(zzaem.zza.zzdx(parcel.readStrongBinder()), parcel.readString(), parcel.readString(), parcel.readString(), zzael.zza.zzdw(parcel.readStrongBinder()));
                    break;
                case 5:
                    parcel.enforceInterface("com.google.android.gms.contextmanager.internal.IContextManagerService");
                    zza(zzaem.zza.zzdx(parcel.readStrongBinder()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? zzaed.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? zzaex.CREATOR.createFromParcel(parcel) : null, zzael.zza.zzdw(parcel.readStrongBinder()), parcel.readInt() != 0 ? (PendingIntent) PendingIntent.CREATOR.createFromParcel(parcel) : null);
                    break;
                case 6:
                    parcel.enforceInterface("com.google.android.gms.contextmanager.internal.IContextManagerService");
                    zza(zzaem.zza.zzdx(parcel.readStrongBinder()), parcel.readString(), parcel.readString(), parcel.readString(), zzael.zza.zzdw(parcel.readStrongBinder()), parcel.readInt() != 0 ? (PendingIntent) PendingIntent.CREATOR.createFromParcel(parcel) : null);
                    break;
                default:
                    switch (i) {
                        case 12:
                            parcel.enforceInterface("com.google.android.gms.contextmanager.internal.IContextManagerService");
                            zza(zzaem.zza.zzdx(parcel.readStrongBinder()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? zzaeo.CREATOR.createFromParcel(parcel) : null);
                            break;
                        case 13:
                            parcel.enforceInterface("com.google.android.gms.contextmanager.internal.IContextManagerService");
                            zza(zzaem.zza.zzdx(parcel.readStrongBinder()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? zzadk.CREATOR.createFromParcel(parcel) : null);
                            break;
                        case 14:
                            parcel.enforceInterface("com.google.android.gms.contextmanager.internal.IContextManagerService");
                            zza(zzaem.zza.zzdx(parcel.readStrongBinder()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? zzaed.CREATOR.createFromParcel(parcel) : null);
                            break;
                        case 15:
                            parcel.enforceInterface("com.google.android.gms.contextmanager.internal.IContextManagerService");
                            zza(zzaem.zza.zzdx(parcel.readStrongBinder()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? zzup.CREATOR.createFromParcel(parcel) : null);
                            break;
                        case 16:
                            parcel.enforceInterface("com.google.android.gms.contextmanager.internal.IContextManagerService");
                            zza(zzaem.zza.zzdx(parcel.readStrongBinder()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? zzadc.CREATOR.createFromParcel(parcel) : null);
                            break;
                        case 17:
                            parcel.enforceInterface("com.google.android.gms.contextmanager.internal.IContextManagerService");
                            zza(zzaem.zza.zzdx(parcel.readStrongBinder()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? zzada.CREATOR.createFromParcel(parcel) : null);
                            break;
                        default:
                            return super.onTransact(i, parcel, parcel2, i2);
                    }
            }
            parcel2.writeNoException();
            return true;
        }
    }

    void zza(zzaem zzaemVar, String str, String str2, String str3, zzada zzadaVar) throws RemoteException;

    void zza(zzaem zzaemVar, String str, String str2, String str3, zzadc zzadcVar) throws RemoteException;

    void zza(zzaem zzaemVar, String str, String str2, String str3, zzadk zzadkVar) throws RemoteException;

    void zza(zzaem zzaemVar, String str, String str2, String str3, zzaed zzaedVar) throws RemoteException;

    void zza(zzaem zzaemVar, String str, String str2, String str3, zzaed zzaedVar, zzaex zzaexVar) throws RemoteException;

    void zza(zzaem zzaemVar, String str, String str2, String str3, zzaed zzaedVar, zzaex zzaexVar, zzael zzaelVar) throws RemoteException;

    void zza(zzaem zzaemVar, String str, String str2, String str3, zzaed zzaedVar, zzaex zzaexVar, zzael zzaelVar, PendingIntent pendingIntent) throws RemoteException;

    void zza(zzaem zzaemVar, String str, String str2, String str3, zzael zzaelVar) throws RemoteException;

    void zza(zzaem zzaemVar, String str, String str2, String str3, zzael zzaelVar, PendingIntent pendingIntent) throws RemoteException;

    void zza(zzaem zzaemVar, String str, String str2, String str3, zzaeo zzaeoVar) throws RemoteException;

    void zza(zzaem zzaemVar, String str, String str2, String str3, zzafb zzafbVar) throws RemoteException;

    void zza(zzaem zzaemVar, String str, String str2, String str3, zzup zzupVar) throws RemoteException;
}
