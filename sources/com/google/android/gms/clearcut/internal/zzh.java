package com.google.android.gms.clearcut.internal;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.clearcut.LogEventParcelable;
import com.google.android.gms.clearcut.internal.zzg;

/* loaded from: classes.dex */
public interface zzh extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class zza extends Binder implements zzh {

        /* renamed from: com.google.android.gms.clearcut.internal.zzh$zza$zza  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0017zza implements zzh {
            private IBinder zzrj;

            C0017zza(IBinder iBinder) {
                this.zzrj = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.zzrj;
            }

            @Override // com.google.android.gms.clearcut.internal.zzh
            public void zza(zzg zzgVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.clearcut.internal.IClearcutLoggerService");
                    obtain.writeStrongBinder(zzgVar != null ? zzgVar.asBinder() : null);
                    this.zzrj.transact(2, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.clearcut.internal.zzh
            public void zza(zzg zzgVar, LogEventParcelable logEventParcelable) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.clearcut.internal.IClearcutLoggerService");
                    obtain.writeStrongBinder(zzgVar != null ? zzgVar.asBinder() : null);
                    if (logEventParcelable != null) {
                        obtain.writeInt(1);
                        logEventParcelable.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(1, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.clearcut.internal.zzh
            public void zzb(zzg zzgVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.clearcut.internal.IClearcutLoggerService");
                    obtain.writeStrongBinder(zzgVar != null ? zzgVar.asBinder() : null);
                    this.zzrj.transact(3, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.clearcut.internal.zzh
            public void zzc(zzg zzgVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.clearcut.internal.IClearcutLoggerService");
                    obtain.writeStrongBinder(zzgVar != null ? zzgVar.asBinder() : null);
                    this.zzrj.transact(4, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.clearcut.internal.zzh
            public void zzd(zzg zzgVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.clearcut.internal.IClearcutLoggerService");
                    obtain.writeStrongBinder(zzgVar != null ? zzgVar.asBinder() : null);
                    this.zzrj.transact(5, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }
        }

        public static zzh zzcW(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.clearcut.internal.IClearcutLoggerService");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof zzh)) ? new C0017zza(iBinder) : (zzh) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface("com.google.android.gms.clearcut.internal.IClearcutLoggerService");
                zza(zzg.zza.zzcV(parcel.readStrongBinder()), parcel.readInt() != 0 ? LogEventParcelable.CREATOR.createFromParcel(parcel) : null);
                return true;
            } else if (i == 2) {
                parcel.enforceInterface("com.google.android.gms.clearcut.internal.IClearcutLoggerService");
                zza(zzg.zza.zzcV(parcel.readStrongBinder()));
                return true;
            } else if (i == 3) {
                parcel.enforceInterface("com.google.android.gms.clearcut.internal.IClearcutLoggerService");
                zzb(zzg.zza.zzcV(parcel.readStrongBinder()));
                return true;
            } else if (i == 4) {
                parcel.enforceInterface("com.google.android.gms.clearcut.internal.IClearcutLoggerService");
                zzc(zzg.zza.zzcV(parcel.readStrongBinder()));
                return true;
            } else if (i == 5) {
                parcel.enforceInterface("com.google.android.gms.clearcut.internal.IClearcutLoggerService");
                zzd(zzg.zza.zzcV(parcel.readStrongBinder()));
                return true;
            } else if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                parcel2.writeString("com.google.android.gms.clearcut.internal.IClearcutLoggerService");
                return true;
            }
        }
    }

    void zza(zzg zzgVar) throws RemoteException;

    void zza(zzg zzgVar, LogEventParcelable logEventParcelable) throws RemoteException;

    void zzb(zzg zzgVar) throws RemoteException;

    void zzc(zzg zzgVar) throws RemoteException;

    void zzd(zzg zzgVar) throws RemoteException;
}
