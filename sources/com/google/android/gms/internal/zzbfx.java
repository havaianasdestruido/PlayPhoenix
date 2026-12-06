package com.google.android.gms.internal;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.zzbfw;
import com.google.android.gms.search.queries.AnnotateCall;
import com.google.android.gms.search.queries.GetDocumentsCall;
import com.google.android.gms.search.queries.GetPhraseAffinityCall;
import com.google.android.gms.search.queries.GlobalQueryCall;
import com.google.android.gms.search.queries.QueryCall;
import com.google.android.gms.search.queries.QuerySuggestCall;

/* loaded from: classes.dex */
public interface zzbfx extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class zza extends Binder implements zzbfx {

        /* renamed from: com.google.android.gms.internal.zzbfx$zza$zza  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0061zza implements zzbfx {
            private IBinder zzrj;

            C0061zza(IBinder iBinder) {
                this.zzrj = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.zzrj;
            }

            @Override // com.google.android.gms.internal.zzbfx
            public void zza(AnnotateCall.zzb zzbVar, zzbfw zzbfwVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.search.queries.internal.ISearchQueriesService");
                    if (zzbVar != null) {
                        obtain.writeInt(1);
                        zzbVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(zzbfwVar != null ? zzbfwVar.asBinder() : null);
                    this.zzrj.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbfx
            public void zza(GetDocumentsCall.zzb zzbVar, zzbfw zzbfwVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.search.queries.internal.ISearchQueriesService");
                    if (zzbVar != null) {
                        obtain.writeInt(1);
                        zzbVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(zzbfwVar != null ? zzbfwVar.asBinder() : null);
                    this.zzrj.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbfx
            public void zza(GetPhraseAffinityCall.zzb zzbVar, zzbfw zzbfwVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.search.queries.internal.ISearchQueriesService");
                    if (zzbVar != null) {
                        obtain.writeInt(1);
                        zzbVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(zzbfwVar != null ? zzbfwVar.asBinder() : null);
                    this.zzrj.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbfx
            public void zza(GlobalQueryCall.zzb zzbVar, zzbfw zzbfwVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.search.queries.internal.ISearchQueriesService");
                    if (zzbVar != null) {
                        obtain.writeInt(1);
                        zzbVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(zzbfwVar != null ? zzbfwVar.asBinder() : null);
                    this.zzrj.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbfx
            public void zza(QueryCall.zzb zzbVar, zzbfw zzbfwVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.search.queries.internal.ISearchQueriesService");
                    if (zzbVar != null) {
                        obtain.writeInt(1);
                        zzbVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(zzbfwVar != null ? zzbfwVar.asBinder() : null);
                    this.zzrj.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzbfx
            public void zza(QuerySuggestCall.zzb zzbVar, zzbfw zzbfwVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.search.queries.internal.ISearchQueriesService");
                    if (zzbVar != null) {
                        obtain.writeInt(1);
                        zzbVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(zzbfwVar != null ? zzbfwVar.asBinder() : null);
                    this.zzrj.transact(6, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public static zzbfx zzij(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.search.queries.internal.ISearchQueriesService");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof zzbfx)) ? new C0061zza(iBinder) : (zzbfx) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString("com.google.android.gms.search.queries.internal.ISearchQueriesService");
                return true;
            }
            switch (i) {
                case 2:
                    parcel.enforceInterface("com.google.android.gms.search.queries.internal.ISearchQueriesService");
                    zza(parcel.readInt() != 0 ? QueryCall.zzb.CREATOR.createFromParcel(parcel) : null, zzbfw.zza.zzii(parcel.readStrongBinder()));
                    break;
                case 3:
                    parcel.enforceInterface("com.google.android.gms.search.queries.internal.ISearchQueriesService");
                    zza(parcel.readInt() != 0 ? GlobalQueryCall.zzb.CREATOR.createFromParcel(parcel) : null, zzbfw.zza.zzii(parcel.readStrongBinder()));
                    break;
                case 4:
                    parcel.enforceInterface("com.google.android.gms.search.queries.internal.ISearchQueriesService");
                    zza(parcel.readInt() != 0 ? GetDocumentsCall.zzb.CREATOR.createFromParcel(parcel) : null, zzbfw.zza.zzii(parcel.readStrongBinder()));
                    break;
                case 5:
                    parcel.enforceInterface("com.google.android.gms.search.queries.internal.ISearchQueriesService");
                    zza(parcel.readInt() != 0 ? GetPhraseAffinityCall.zzb.CREATOR.createFromParcel(parcel) : null, zzbfw.zza.zzii(parcel.readStrongBinder()));
                    break;
                case 6:
                    parcel.enforceInterface("com.google.android.gms.search.queries.internal.ISearchQueriesService");
                    zza(parcel.readInt() != 0 ? QuerySuggestCall.zzb.CREATOR.createFromParcel(parcel) : null, zzbfw.zza.zzii(parcel.readStrongBinder()));
                    break;
                case 7:
                    parcel.enforceInterface("com.google.android.gms.search.queries.internal.ISearchQueriesService");
                    zza(parcel.readInt() != 0 ? AnnotateCall.zzb.CREATOR.createFromParcel(parcel) : null, zzbfw.zza.zzii(parcel.readStrongBinder()));
                    break;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.writeNoException();
            return true;
        }
    }

    void zza(AnnotateCall.zzb zzbVar, zzbfw zzbfwVar) throws RemoteException;

    void zza(GetDocumentsCall.zzb zzbVar, zzbfw zzbfwVar) throws RemoteException;

    void zza(GetPhraseAffinityCall.zzb zzbVar, zzbfw zzbfwVar) throws RemoteException;

    void zza(GlobalQueryCall.zzb zzbVar, zzbfw zzbfwVar) throws RemoteException;

    void zza(QueryCall.zzb zzbVar, zzbfw zzbfwVar) throws RemoteException;

    void zza(QuerySuggestCall.zzb zzbVar, zzbfw zzbfwVar) throws RemoteException;
}
