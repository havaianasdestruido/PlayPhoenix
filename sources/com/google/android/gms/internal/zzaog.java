package com.google.android.gms.internal;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.droidguard.DroidGuardResultsRequest;
import com.google.android.gms.internal.zzaoe;
import com.google.android.gms.internal.zzaof;
import java.util.Map;

/* loaded from: classes.dex */
public interface zzaog extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class zza extends Binder implements zzaog {

        /* renamed from: com.google.android.gms.internal.zzaog$zza$zza  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0045zza implements zzaog {
            private IBinder zzrj;

            C0045zza(IBinder iBinder) {
                this.zzrj = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.zzrj;
            }

            @Override // com.google.android.gms.internal.zzaog
            public zzaof zzEP() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.droidguard.internal.IDroidGuardService");
                    this.zzrj.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    return zzaof.zza.zzdW(obtain2.readStrongBinder());
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzaog
            public int zzEQ() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.droidguard.internal.IDroidGuardService");
                    this.zzrj.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzaog
            public void zza(zzaoe zzaoeVar, String str, Map map) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.droidguard.internal.IDroidGuardService");
                    obtain.writeStrongBinder(zzaoeVar != null ? zzaoeVar.asBinder() : null);
                    obtain.writeString(str);
                    obtain.writeMap(map);
                    this.zzrj.transact(1, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzaog
            public void zza(zzaoe zzaoeVar, String str, Map map, DroidGuardResultsRequest droidGuardResultsRequest) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.droidguard.internal.IDroidGuardService");
                    obtain.writeStrongBinder(zzaoeVar != null ? zzaoeVar.asBinder() : null);
                    obtain.writeString(str);
                    obtain.writeMap(map);
                    if (droidGuardResultsRequest != null) {
                        obtain.writeInt(1);
                        droidGuardResultsRequest.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(4, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }
        }

        public static zzaog zzdX(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.droidguard.internal.IDroidGuardService");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof zzaog)) ? new C0045zza(iBinder) : (zzaog) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface("com.google.android.gms.droidguard.internal.IDroidGuardService");
                zza(zzaoe.zza.zzdV(parcel.readStrongBinder()), parcel.readString(), parcel.readHashMap(getClass().getClassLoader()));
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface("com.google.android.gms.droidguard.internal.IDroidGuardService");
                zzaof zzEP = zzEP();
                parcel2.writeNoException();
                parcel2.writeStrongBinder(zzEP != null ? zzEP.asBinder() : null);
                return true;
            } else if (i == 3) {
                parcel.enforceInterface("com.google.android.gms.droidguard.internal.IDroidGuardService");
                int zzEQ = zzEQ();
                parcel2.writeNoException();
                parcel2.writeInt(zzEQ);
                return true;
            } else if (i == 4) {
                parcel.enforceInterface("com.google.android.gms.droidguard.internal.IDroidGuardService");
                zza(zzaoe.zza.zzdV(parcel.readStrongBinder()), parcel.readString(), parcel.readHashMap(getClass().getClassLoader()), parcel.readInt() != 0 ? DroidGuardResultsRequest.CREATOR.createFromParcel(parcel) : null);
                return true;
            } else if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                parcel2.writeString("com.google.android.gms.droidguard.internal.IDroidGuardService");
                return true;
            }
        }
    }

    zzaof zzEP() throws RemoteException;

    int zzEQ() throws RemoteException;

    void zza(zzaoe zzaoeVar, String str, Map map) throws RemoteException;

    void zza(zzaoe zzaoeVar, String str, Map map, DroidGuardResultsRequest droidGuardResultsRequest) throws RemoteException;
}
