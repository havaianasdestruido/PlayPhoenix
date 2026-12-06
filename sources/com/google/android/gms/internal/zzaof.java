package com.google.android.gms.internal;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.Map;

/* loaded from: classes.dex */
public interface zzaof extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class zza extends Binder implements zzaof {

        /* renamed from: com.google.android.gms.internal.zzaof$zza$zza  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0044zza implements zzaof {
            private IBinder zzrj;

            C0044zza(IBinder iBinder) {
                this.zzrj = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.zzrj;
            }

            @Override // com.google.android.gms.internal.zzaof
            public void close() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.droidguard.internal.IDroidGuardHandle");
                    this.zzrj.transact(3, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzaof
            public byte[] zzab(Map map) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.droidguard.internal.IDroidGuardHandle");
                    obtain.writeMap(map);
                    this.zzrj.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.createByteArray();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzaof
            public void zzdL(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.droidguard.internal.IDroidGuardHandle");
                    obtain.writeString(str);
                    this.zzrj.transact(1, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }
        }

        public static zzaof zzdW(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.droidguard.internal.IDroidGuardHandle");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof zzaof)) ? new C0044zza(iBinder) : (zzaof) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface("com.google.android.gms.droidguard.internal.IDroidGuardHandle");
                zzdL(parcel.readString());
                return true;
            } else if (i == 2) {
                parcel.enforceInterface("com.google.android.gms.droidguard.internal.IDroidGuardHandle");
                byte[] zzab = zzab(parcel.readHashMap(getClass().getClassLoader()));
                parcel2.writeNoException();
                parcel2.writeByteArray(zzab);
                return true;
            } else if (i == 3) {
                parcel.enforceInterface("com.google.android.gms.droidguard.internal.IDroidGuardHandle");
                close();
                return true;
            } else if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                parcel2.writeString("com.google.android.gms.droidguard.internal.IDroidGuardHandle");
                return true;
            }
        }
    }

    void close() throws RemoteException;

    byte[] zzab(Map map) throws RemoteException;

    void zzdL(String str) throws RemoteException;
}
