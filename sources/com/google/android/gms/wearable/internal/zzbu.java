package com.google.android.gms.wearable.internal;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;

/* loaded from: classes.dex */
public interface zzbu extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class zza extends Binder implements zzbu {

        /* renamed from: com.google.android.gms.wearable.internal.zzbu$zza$zza  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0157zza implements zzbu {
            private IBinder zzrj;

            C0157zza(IBinder iBinder) {
                this.zzrj = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.zzrj;
            }

            @Override // com.google.android.gms.wearable.internal.zzbu
            public void zza(StorageInfoResponse storageInfoResponse) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableCallbacks");
                    if (storageInfoResponse != null) {
                        obtain.writeInt(1);
                        storageInfoResponse.writeToParcel(obtain, 0);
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

            @Override // com.google.android.gms.wearable.internal.zzbu
            public void zza(zzaa zzaaVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableCallbacks");
                    if (zzaaVar != null) {
                        obtain.writeInt(1);
                        zzaaVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(20, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbu
            public void zza(zzae zzaeVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableCallbacks");
                    if (zzaeVar != null) {
                        obtain.writeInt(1);
                        zzaeVar.writeToParcel(obtain, 0);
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

            @Override // com.google.android.gms.wearable.internal.zzbu
            public void zza(zzar zzarVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableCallbacks");
                    if (zzarVar != null) {
                        obtain.writeInt(1);
                        zzarVar.writeToParcel(obtain, 0);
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

            @Override // com.google.android.gms.wearable.internal.zzbu
            public void zza(zzat zzatVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableCallbacks");
                    if (zzatVar != null) {
                        obtain.writeInt(1);
                        zzatVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(23, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbu
            public void zza(zzav zzavVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableCallbacks");
                    if (zzavVar != null) {
                        obtain.writeInt(1);
                        zzavVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(22, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbu
            public void zza(zzax zzaxVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableCallbacks");
                    if (zzaxVar != null) {
                        obtain.writeInt(1);
                        zzaxVar.writeToParcel(obtain, 0);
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

            @Override // com.google.android.gms.wearable.internal.zzbu
            public void zza(zzaz zzazVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableCallbacks");
                    if (zzazVar != null) {
                        obtain.writeInt(1);
                        zzazVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(18, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbu
            public void zza(zzbc zzbcVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableCallbacks");
                    if (zzbcVar != null) {
                        obtain.writeInt(1);
                        zzbcVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(28, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbu
            public void zza(zzbe zzbeVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableCallbacks");
                    if (zzbeVar != null) {
                        obtain.writeInt(1);
                        zzbeVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(30, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbu
            public void zza(zzbg zzbgVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableCallbacks");
                    if (zzbgVar != null) {
                        obtain.writeInt(1);
                        zzbgVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(29, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbu
            public void zza(zzbh zzbhVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableCallbacks");
                    if (zzbhVar != null) {
                        obtain.writeInt(1);
                        zzbhVar.writeToParcel(obtain, 0);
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

            @Override // com.google.android.gms.wearable.internal.zzbu
            public void zza(zzbj zzbjVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableCallbacks");
                    if (zzbjVar != null) {
                        obtain.writeInt(1);
                        zzbjVar.writeToParcel(obtain, 0);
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

            @Override // com.google.android.gms.wearable.internal.zzbu
            public void zza(zzbl zzblVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableCallbacks");
                    if (zzblVar != null) {
                        obtain.writeInt(1);
                        zzblVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(10, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbu
            public void zza(zzbn zzbnVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableCallbacks");
                    if (zzbnVar != null) {
                        obtain.writeInt(1);
                        zzbnVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbu
            public void zza(zzbp zzbpVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableCallbacks");
                    if (zzbpVar != null) {
                        obtain.writeInt(1);
                        zzbpVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(8, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbu
            public void zza(zzbr zzbrVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableCallbacks");
                    if (zzbrVar != null) {
                        obtain.writeInt(1);
                        zzbrVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(9, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbu
            public void zza(zzce zzceVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableCallbacks");
                    if (zzceVar != null) {
                        obtain.writeInt(1);
                        zzceVar.writeToParcel(obtain, 0);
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

            @Override // com.google.android.gms.wearable.internal.zzbu
            public void zza(zzch zzchVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableCallbacks");
                    if (zzchVar != null) {
                        obtain.writeInt(1);
                        zzchVar.writeToParcel(obtain, 0);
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

            @Override // com.google.android.gms.wearable.internal.zzbu
            public void zza(zzcl zzclVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableCallbacks");
                    if (zzclVar != null) {
                        obtain.writeInt(1);
                        zzclVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(27, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbu
            public void zza(zzcn zzcnVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableCallbacks");
                    if (zzcnVar != null) {
                        obtain.writeInt(1);
                        zzcnVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbu
            public void zza(zze zzeVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableCallbacks");
                    if (zzeVar != null) {
                        obtain.writeInt(1);
                        zzeVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(26, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbu
            public void zza(zzy zzyVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableCallbacks");
                    if (zzyVar != null) {
                        obtain.writeInt(1);
                        zzyVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(19, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbu
            public void zzaC(DataHolder dataHolder) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableCallbacks");
                    if (dataHolder != null) {
                        obtain.writeInt(1);
                        dataHolder.writeToParcel(obtain, 0);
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

            @Override // com.google.android.gms.wearable.internal.zzbu
            public void zzb(zzae zzaeVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableCallbacks");
                    if (zzaeVar != null) {
                        obtain.writeInt(1);
                        zzaeVar.writeToParcel(obtain, 0);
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

            @Override // com.google.android.gms.wearable.internal.zzbu
            public void zzc(Status status) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableCallbacks");
                    if (status != null) {
                        obtain.writeInt(1);
                        status.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(11, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public zza() {
            attachInterface(this, "com.google.android.gms.wearable.internal.IWearableCallbacks");
        }

        public static zzbu zzjw(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IWearableCallbacks");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof zzbu)) ? new C0157zza(iBinder) : (zzbu) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 22) {
                parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableCallbacks");
                zza(parcel.readInt() != 0 ? zzav.CREATOR.createFromParcel(parcel) : null);
            } else if (i == 23) {
                parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableCallbacks");
                zza(parcel.readInt() != 0 ? zzat.CREATOR.createFromParcel(parcel) : null);
            } else if (i == 1598968902) {
                parcel2.writeString("com.google.android.gms.wearable.internal.IWearableCallbacks");
                return true;
            } else {
                switch (i) {
                    case 2:
                        parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableCallbacks");
                        zza(parcel.readInt() != 0 ? zzbh.CREATOR.createFromParcel(parcel) : null);
                        break;
                    case 3:
                        parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableCallbacks");
                        zza(parcel.readInt() != 0 ? zzch.CREATOR.createFromParcel(parcel) : null);
                        break;
                    case 4:
                        parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableCallbacks");
                        zza(parcel.readInt() != 0 ? zzbn.CREATOR.createFromParcel(parcel) : null);
                        break;
                    case 5:
                        parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableCallbacks");
                        zzaC(parcel.readInt() != 0 ? DataHolder.CREATOR.createFromParcel(parcel) : null);
                        break;
                    case 6:
                        parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableCallbacks");
                        zza(parcel.readInt() != 0 ? zzar.CREATOR.createFromParcel(parcel) : null);
                        break;
                    case 7:
                        parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableCallbacks");
                        zza(parcel.readInt() != 0 ? zzcn.CREATOR.createFromParcel(parcel) : null);
                        break;
                    case 8:
                        parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableCallbacks");
                        zza(parcel.readInt() != 0 ? zzbp.CREATOR.createFromParcel(parcel) : null);
                        break;
                    case 9:
                        parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableCallbacks");
                        zza(parcel.readInt() != 0 ? zzbr.CREATOR.createFromParcel(parcel) : null);
                        break;
                    case 10:
                        parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableCallbacks");
                        zza(parcel.readInt() != 0 ? zzbl.CREATOR.createFromParcel(parcel) : null);
                        break;
                    case 11:
                        parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableCallbacks");
                        zzc(parcel.readInt() != 0 ? Status.CREATOR.createFromParcel(parcel) : null);
                        break;
                    case 12:
                        parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableCallbacks");
                        zza(parcel.readInt() != 0 ? StorageInfoResponse.CREATOR.createFromParcel(parcel) : null);
                        break;
                    case 13:
                        parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableCallbacks");
                        zza(parcel.readInt() != 0 ? zzbj.CREATOR.createFromParcel(parcel) : null);
                        break;
                    case 14:
                        parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableCallbacks");
                        zza(parcel.readInt() != 0 ? zzce.CREATOR.createFromParcel(parcel) : null);
                        break;
                    case 15:
                        parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableCallbacks");
                        zza(parcel.readInt() != 0 ? zzae.CREATOR.createFromParcel(parcel) : null);
                        break;
                    case 16:
                        parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableCallbacks");
                        zzb(parcel.readInt() != 0 ? zzae.CREATOR.createFromParcel(parcel) : null);
                        break;
                    case 17:
                        parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableCallbacks");
                        zza(parcel.readInt() != 0 ? zzax.CREATOR.createFromParcel(parcel) : null);
                        break;
                    case 18:
                        parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableCallbacks");
                        zza(parcel.readInt() != 0 ? zzaz.CREATOR.createFromParcel(parcel) : null);
                        break;
                    case 19:
                        parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableCallbacks");
                        zza(parcel.readInt() != 0 ? zzy.CREATOR.createFromParcel(parcel) : null);
                        break;
                    case 20:
                        parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableCallbacks");
                        zza(parcel.readInt() != 0 ? zzaa.CREATOR.createFromParcel(parcel) : null);
                        break;
                    default:
                        switch (i) {
                            case 26:
                                parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableCallbacks");
                                zza(parcel.readInt() != 0 ? zze.CREATOR.createFromParcel(parcel) : null);
                                break;
                            case 27:
                                parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableCallbacks");
                                zza(parcel.readInt() != 0 ? zzcl.CREATOR.createFromParcel(parcel) : null);
                                break;
                            case 28:
                                parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableCallbacks");
                                zza(parcel.readInt() != 0 ? zzbc.CREATOR.createFromParcel(parcel) : null);
                                break;
                            case 29:
                                parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableCallbacks");
                                zza(parcel.readInt() != 0 ? zzbg.CREATOR.createFromParcel(parcel) : null);
                                break;
                            case 30:
                                parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableCallbacks");
                                zza(parcel.readInt() != 0 ? zzbe.CREATOR.createFromParcel(parcel) : null);
                                break;
                            default:
                                return super.onTransact(i, parcel, parcel2, i2);
                        }
                }
            }
            parcel2.writeNoException();
            return true;
        }
    }

    void zza(StorageInfoResponse storageInfoResponse) throws RemoteException;

    void zza(zzaa zzaaVar) throws RemoteException;

    void zza(zzae zzaeVar) throws RemoteException;

    void zza(zzar zzarVar) throws RemoteException;

    void zza(zzat zzatVar) throws RemoteException;

    void zza(zzav zzavVar) throws RemoteException;

    void zza(zzax zzaxVar) throws RemoteException;

    void zza(zzaz zzazVar) throws RemoteException;

    void zza(zzbc zzbcVar) throws RemoteException;

    void zza(zzbe zzbeVar) throws RemoteException;

    void zza(zzbg zzbgVar) throws RemoteException;

    void zza(zzbh zzbhVar) throws RemoteException;

    void zza(zzbj zzbjVar) throws RemoteException;

    void zza(zzbl zzblVar) throws RemoteException;

    void zza(zzbn zzbnVar) throws RemoteException;

    void zza(zzbp zzbpVar) throws RemoteException;

    void zza(zzbr zzbrVar) throws RemoteException;

    void zza(zzce zzceVar) throws RemoteException;

    void zza(zzch zzchVar) throws RemoteException;

    void zza(zzcl zzclVar) throws RemoteException;

    void zza(zzcn zzcnVar) throws RemoteException;

    void zza(zze zzeVar) throws RemoteException;

    void zza(zzy zzyVar) throws RemoteException;

    void zzaC(DataHolder dataHolder) throws RemoteException;

    void zzb(zzae zzaeVar) throws RemoteException;

    void zzc(Status status) throws RemoteException;
}
