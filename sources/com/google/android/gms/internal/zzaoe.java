package com.google.android.gms.internal;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public interface zzaoe extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class zza extends Binder implements zzaoe {

        /* renamed from: com.google.android.gms.internal.zzaoe$zza$zza  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0043zza implements zzaoe {
            private IBinder zzrj;

            C0043zza(IBinder iBinder) {
                this.zzrj = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.zzrj;
            }

            @Override // com.google.android.gms.internal.zzaoe
            public void zzz(byte[] bArr) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.droidguard.internal.IDroidGuardCallbacks");
                    obtain.writeByteArray(bArr);
                    this.zzrj.transact(1, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }
        }

        public zza() {
            attachInterface(this, "com.google.android.gms.droidguard.internal.IDroidGuardCallbacks");
        }

        public static zzaoe zzdV(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.droidguard.internal.IDroidGuardCallbacks");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof zzaoe)) ? new C0043zza(iBinder) : (zzaoe) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface("com.google.android.gms.droidguard.internal.IDroidGuardCallbacks");
                zzz(parcel.createByteArray());
                return true;
            } else if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                parcel2.writeString("com.google.android.gms.droidguard.internal.IDroidGuardCallbacks");
                return true;
            }
        }
    }

    void zzz(byte[] bArr) throws RemoteException;
}
