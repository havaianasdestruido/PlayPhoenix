package com.google.android.gms.internal;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.zzbey;
import com.google.android.gms.search.corpora.ClearCorpusCall;
import com.google.android.gms.search.corpora.DeleteUsageReportCall;
import com.google.android.gms.search.corpora.GetCorpusInfoCall;
import com.google.android.gms.search.corpora.GetCorpusStatusCall;
import com.google.android.gms.search.corpora.RegisterCorpusInfoCall;
import com.google.android.gms.search.corpora.RequestIndexingCall;

/* loaded from: classes.dex */
public interface zzbez extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class zza extends Binder implements zzbez {

        /* renamed from: com.google.android.gms.internal.zzbez$zza$zza  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0053zza implements zzbez {
            private IBinder zzrj;

            C0053zza(IBinder iBinder) {
                this.zzrj = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.zzrj;
            }

            @Override // com.google.android.gms.internal.zzbez
            public void zza(ClearCorpusCall.zzb zzbVar, zzbey zzbeyVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.search.corpora.internal.ISearchCorporaService");
                    if (zzbVar != null) {
                        obtain.writeInt(1);
                        zzbVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(zzbeyVar != null ? zzbeyVar.asBinder() : null);
                    this.zzrj.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbez
            public void zza(DeleteUsageReportCall.zzb zzbVar, zzbey zzbeyVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.search.corpora.internal.ISearchCorporaService");
                    if (zzbVar != null) {
                        obtain.writeInt(1);
                        zzbVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(zzbeyVar != null ? zzbeyVar.asBinder() : null);
                    this.zzrj.transact(6, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbez
            public void zza(GetCorpusInfoCall.zzb zzbVar, zzbey zzbeyVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.search.corpora.internal.ISearchCorporaService");
                    if (zzbVar != null) {
                        obtain.writeInt(1);
                        zzbVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(zzbeyVar != null ? zzbeyVar.asBinder() : null);
                    this.zzrj.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbez
            public void zza(GetCorpusStatusCall.zzb zzbVar, zzbey zzbeyVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.search.corpora.internal.ISearchCorporaService");
                    if (zzbVar != null) {
                        obtain.writeInt(1);
                        zzbVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(zzbeyVar != null ? zzbeyVar.asBinder() : null);
                    this.zzrj.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbez
            public void zza(RegisterCorpusInfoCall.zza zzaVar, zzbey zzbeyVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.search.corpora.internal.ISearchCorporaService");
                    if (zzaVar != null) {
                        obtain.writeInt(1);
                        zzaVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(zzbeyVar != null ? zzbeyVar.asBinder() : null);
                    this.zzrj.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbez
            public void zza(RequestIndexingCall.zzb zzbVar, zzbey zzbeyVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.search.corpora.internal.ISearchCorporaService");
                    if (zzbVar != null) {
                        obtain.writeInt(1);
                        zzbVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(zzbeyVar != null ? zzbeyVar.asBinder() : null);
                    this.zzrj.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public static zzbez zzhU(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.search.corpora.internal.ISearchCorporaService");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof zzbez)) ? new C0053zza(iBinder) : (zzbez) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString("com.google.android.gms.search.corpora.internal.ISearchCorporaService");
                return true;
            }
            switch (i) {
                case 2:
                    parcel.enforceInterface("com.google.android.gms.search.corpora.internal.ISearchCorporaService");
                    zza(parcel.readInt() != 0 ? RequestIndexingCall.zzb.CREATOR.createFromParcel(parcel) : null, zzbey.zza.zzhT(parcel.readStrongBinder()));
                    break;
                case 3:
                    parcel.enforceInterface("com.google.android.gms.search.corpora.internal.ISearchCorporaService");
                    zza(parcel.readInt() != 0 ? ClearCorpusCall.zzb.CREATOR.createFromParcel(parcel) : null, zzbey.zza.zzhT(parcel.readStrongBinder()));
                    break;
                case 4:
                    parcel.enforceInterface("com.google.android.gms.search.corpora.internal.ISearchCorporaService");
                    zza(parcel.readInt() != 0 ? GetCorpusStatusCall.zzb.CREATOR.createFromParcel(parcel) : null, zzbey.zza.zzhT(parcel.readStrongBinder()));
                    break;
                case 5:
                    parcel.enforceInterface("com.google.android.gms.search.corpora.internal.ISearchCorporaService");
                    zza(parcel.readInt() != 0 ? GetCorpusInfoCall.zzb.CREATOR.createFromParcel(parcel) : null, zzbey.zza.zzhT(parcel.readStrongBinder()));
                    break;
                case 6:
                    parcel.enforceInterface("com.google.android.gms.search.corpora.internal.ISearchCorporaService");
                    zza(parcel.readInt() != 0 ? DeleteUsageReportCall.zzb.CREATOR.createFromParcel(parcel) : null, zzbey.zza.zzhT(parcel.readStrongBinder()));
                    break;
                case 7:
                    parcel.enforceInterface("com.google.android.gms.search.corpora.internal.ISearchCorporaService");
                    zza(parcel.readInt() != 0 ? RegisterCorpusInfoCall.zza.CREATOR.createFromParcel(parcel) : null, zzbey.zza.zzhT(parcel.readStrongBinder()));
                    break;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.writeNoException();
            return true;
        }
    }

    void zza(ClearCorpusCall.zzb zzbVar, zzbey zzbeyVar) throws RemoteException;

    void zza(DeleteUsageReportCall.zzb zzbVar, zzbey zzbeyVar) throws RemoteException;

    void zza(GetCorpusInfoCall.zzb zzbVar, zzbey zzbeyVar) throws RemoteException;

    void zza(GetCorpusStatusCall.zzb zzbVar, zzbey zzbeyVar) throws RemoteException;

    void zza(RegisterCorpusInfoCall.zza zzaVar, zzbey zzbeyVar) throws RemoteException;

    void zza(RequestIndexingCall.zzb zzbVar, zzbey zzbeyVar) throws RemoteException;
}
