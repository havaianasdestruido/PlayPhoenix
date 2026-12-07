package com.google.android.gms.common.internal;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.internal.zzu;

/* loaded from: classes.dex */
public interface zzv extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class zza extends Binder implements zzv {

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: com.google.android.gms.common.internal.zzv$zza$zza  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0023zza implements zzv {
            private final IBinder zzrj;

            C0023zza(IBinder iBinder) {
                this.zzrj = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.zzrj;
            }

            @Override // com.google.android.gms.common.internal.zzv
            public void zza(zzu zzuVar, zzj zzjVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
                    obtain.writeStrongBinder(zzuVar != null ? zzuVar.asBinder() : null);
                    if (zzjVar != null) {
                        obtain.writeInt(1);
                        zzjVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(46, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public static zzv zzdh(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof zzv)) ? new C0023zza(iBinder) : (zzv) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            String[] createStringArray = null;
            Bundle bundle = null;
            IBinder iBinder = null;
            String str = null;
            String str2 = null;
            String str3 = null;
            if (i > 16777215) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            zzu zzdg = zzu.zza.zzdg(parcel.readStrongBinder());
            if (i == 46) {
                zza(zzdg, parcel.readInt() != 0 ? zzj.CREATOR.createFromParcel(parcel) : null);
            } else if (i == 47) {
                zza(zzdg, parcel.readInt() != 0 ? zzan.CREATOR.createFromParcel(parcel) : null);
            } else {
                int readInt = parcel.readInt();
                String readString = i != 4 ? parcel.readString() : null;
                if (i == 1) {
                    str2 = parcel.readString();
                    createStringArray = parcel.createStringArray();
                    str3 = parcel.readString();
                    if (parcel.readInt() != 0) {
                        bundle = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                    }
                } else if (i == 2 || i == 23 || i == 25 || i == 27 || i == 37 || i == 38 || i == 41 || i == 43) {
                    if (parcel.readInt() != 0) {
                        bundle = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                    }
                } else if (i == 30 || i == 20) {
                    createStringArray = parcel.createStringArray();
                    str3 = parcel.readString();
                    if (parcel.readInt() != 0) {
                        bundle = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                    }
                } else if (i == 34) {
                    str3 = parcel.readString();
                } else if (i == 9) {
                    str3 = parcel.readString();
                    createStringArray = parcel.createStringArray();
                    str2 = parcel.readString();
                    iBinder = parcel.readStrongBinder();
                    str = parcel.readString();
                    if (parcel.readInt() != 0) {
                        bundle = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                    }
                } else if (i == 10) {
                    str3 = parcel.readString();
                    createStringArray = parcel.createStringArray();
                } else if (i == 19) {
                    iBinder = parcel.readStrongBinder();
                    if (parcel.readInt() != 0) {
                        bundle = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                    }
                } else if (i >= 5 && i <= 18 && i != 9 && i != 10) {
                    if (parcel.readInt() != 0) {
                        bundle = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                    }
                }
                zza(i, zzdg, readInt, readString, str3, createStringArray, bundle, iBinder, str2, str);
            }
            parcel2.writeNoException();
            return true;
        }

        protected void zza(int i, zzu zzuVar, int i2, String str, String str2, String[] strArr, Bundle bundle, IBinder iBinder, String str3, String str4) throws RemoteException {
            throw new UnsupportedOperationException();
        }

        protected void zza(zzu zzuVar, zzan zzanVar) throws RemoteException {
            throw new UnsupportedOperationException();
        }
    }

    void zza(zzu zzuVar, zzj zzjVar) throws RemoteException;
}
