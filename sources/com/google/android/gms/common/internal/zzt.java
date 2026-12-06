package com.google.android.gms.common.internal;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* loaded from: classes.dex */
public interface zzt extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class zza extends Binder implements zzt {
        public zza() {
            attachInterface(this, "com.google.android.gms.common.internal.ICertData");
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface("com.google.android.gms.common.internal.ICertData");
                IObjectWrapper zzwM = zzwM();
                parcel2.writeNoException();
                parcel2.writeStrongBinder(zzwM != null ? zzwM.asBinder() : null);
                return true;
            } else if (i != 2) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.google.android.gms.common.internal.ICertData");
                return true;
            } else {
                parcel.enforceInterface("com.google.android.gms.common.internal.ICertData");
                int zzwN = zzwN();
                parcel2.writeNoException();
                parcel2.writeInt(zzwN);
                return true;
            }
        }
    }

    IObjectWrapper zzwM() throws RemoteException;

    int zzwN() throws RemoteException;
}
