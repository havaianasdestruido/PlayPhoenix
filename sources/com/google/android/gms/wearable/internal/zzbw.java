package com.google.android.gms.wearable.internal;

import android.net.Uri;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import com.google.android.gms.wearable.Asset;
import com.google.android.gms.wearable.ConnectionConfiguration;
import com.google.android.gms.wearable.PutDataRequest;
import com.google.android.gms.wearable.internal.zzbt;
import com.google.android.gms.wearable.internal.zzbu;

/* loaded from: classes.dex */
public interface zzbw extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class zza extends Binder implements zzbw {

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: com.google.android.gms.wearable.internal.zzbw$zza$zza  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0159zza implements zzbw {
            private IBinder zzrj;

            C0159zza(IBinder iBinder) {
                this.zzrj = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.zzrj;
            }

            @Override // com.google.android.gms.wearable.internal.zzbw
            public void zza(zzbu zzbuVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableService");
                    obtain.writeStrongBinder(zzbuVar != null ? zzbuVar.asBinder() : null);
                    this.zzrj.transact(22, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbw
            public void zza(zzbu zzbuVar, byte b) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableService");
                    obtain.writeStrongBinder(zzbuVar != null ? zzbuVar.asBinder() : null);
                    obtain.writeByte(b);
                    this.zzrj.transact(53, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbw
            public void zza(zzbu zzbuVar, int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableService");
                    obtain.writeStrongBinder(zzbuVar != null ? zzbuVar.asBinder() : null);
                    obtain.writeInt(i);
                    this.zzrj.transact(43, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbw
            public void zza(zzbu zzbuVar, Uri uri) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableService");
                    obtain.writeStrongBinder(zzbuVar != null ? zzbuVar.asBinder() : null);
                    if (uri != null) {
                        obtain.writeInt(1);
                        uri.writeToParcel(obtain, 0);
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

            @Override // com.google.android.gms.wearable.internal.zzbw
            public void zza(zzbu zzbuVar, Uri uri, int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableService");
                    obtain.writeStrongBinder(zzbuVar != null ? zzbuVar.asBinder() : null);
                    if (uri != null) {
                        obtain.writeInt(1);
                        uri.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeInt(i);
                    this.zzrj.transact(40, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbw
            public void zza(zzbu zzbuVar, Asset asset) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableService");
                    obtain.writeStrongBinder(zzbuVar != null ? zzbuVar.asBinder() : null);
                    if (asset != null) {
                        obtain.writeInt(1);
                        asset.writeToParcel(obtain, 0);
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

            @Override // com.google.android.gms.wearable.internal.zzbw
            public void zza(zzbu zzbuVar, ConnectionConfiguration connectionConfiguration) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableService");
                    obtain.writeStrongBinder(zzbuVar != null ? zzbuVar.asBinder() : null);
                    if (connectionConfiguration != null) {
                        obtain.writeInt(1);
                        connectionConfiguration.writeToParcel(obtain, 0);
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

            @Override // com.google.android.gms.wearable.internal.zzbw
            public void zza(zzbu zzbuVar, PutDataRequest putDataRequest) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableService");
                    obtain.writeStrongBinder(zzbuVar != null ? zzbuVar.asBinder() : null);
                    if (putDataRequest != null) {
                        obtain.writeInt(1);
                        putDataRequest.writeToParcel(obtain, 0);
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

            @Override // com.google.android.gms.wearable.internal.zzbw
            public void zza(zzbu zzbuVar, zzbt zzbtVar, String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableService");
                    obtain.writeStrongBinder(zzbuVar != null ? zzbuVar.asBinder() : null);
                    obtain.writeStrongBinder(zzbtVar != null ? zzbtVar.asBinder() : null);
                    obtain.writeString(str);
                    this.zzrj.transact(34, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbw
            public void zza(zzbu zzbuVar, zzc zzcVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableService");
                    obtain.writeStrongBinder(zzbuVar != null ? zzbuVar.asBinder() : null);
                    if (zzcVar != null) {
                        obtain.writeInt(1);
                        zzcVar.writeToParcel(obtain, 0);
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

            @Override // com.google.android.gms.wearable.internal.zzbw
            public void zza(zzbu zzbuVar, zzcj zzcjVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableService");
                    obtain.writeStrongBinder(zzbuVar != null ? zzbuVar.asBinder() : null);
                    if (zzcjVar != null) {
                        obtain.writeInt(1);
                        zzcjVar.writeToParcel(obtain, 0);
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

            @Override // com.google.android.gms.wearable.internal.zzbw
            public void zza(zzbu zzbuVar, zzk zzkVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableService");
                    obtain.writeStrongBinder(zzbuVar != null ? zzbuVar.asBinder() : null);
                    if (zzkVar != null) {
                        obtain.writeInt(1);
                        zzkVar.writeToParcel(obtain, 0);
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

            @Override // com.google.android.gms.wearable.internal.zzbw
            public void zza(zzbu zzbuVar, String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableService");
                    obtain.writeStrongBinder(zzbuVar != null ? zzbuVar.asBinder() : null);
                    obtain.writeString(str);
                    this.zzrj.transact(21, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbw
            public void zza(zzbu zzbuVar, String str, int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableService");
                    obtain.writeStrongBinder(zzbuVar != null ? zzbuVar.asBinder() : null);
                    obtain.writeString(str);
                    obtain.writeInt(i);
                    this.zzrj.transact(42, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbw
            public void zza(zzbu zzbuVar, String str, ParcelFileDescriptor parcelFileDescriptor) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableService");
                    obtain.writeStrongBinder(zzbuVar != null ? zzbuVar.asBinder() : null);
                    obtain.writeString(str);
                    if (parcelFileDescriptor != null) {
                        obtain.writeInt(1);
                        parcelFileDescriptor.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(38, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbw
            public void zza(zzbu zzbuVar, String str, ParcelFileDescriptor parcelFileDescriptor, long j, long j2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableService");
                    obtain.writeStrongBinder(zzbuVar != null ? zzbuVar.asBinder() : null);
                    obtain.writeString(str);
                    if (parcelFileDescriptor != null) {
                        obtain.writeInt(1);
                        parcelFileDescriptor.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeLong(j);
                    obtain.writeLong(j2);
                    this.zzrj.transact(39, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbw
            public void zza(zzbu zzbuVar, String str, String str2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableService");
                    obtain.writeStrongBinder(zzbuVar != null ? zzbuVar.asBinder() : null);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    this.zzrj.transact(31, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbw
            public void zza(zzbu zzbuVar, String str, String str2, byte[] bArr) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableService");
                    obtain.writeStrongBinder(zzbuVar != null ? zzbuVar.asBinder() : null);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeByteArray(bArr);
                    this.zzrj.transact(12, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbw
            public void zza(zzbu zzbuVar, boolean z) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableService");
                    obtain.writeStrongBinder(zzbuVar != null ? zzbuVar.asBinder() : null);
                    obtain.writeInt(z ? 1 : 0);
                    this.zzrj.transact(48, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbw
            public void zzb(zzbu zzbuVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableService");
                    obtain.writeStrongBinder(zzbuVar != null ? zzbuVar.asBinder() : null);
                    this.zzrj.transact(8, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbw
            public void zzb(zzbu zzbuVar, int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableService");
                    obtain.writeStrongBinder(zzbuVar != null ? zzbuVar.asBinder() : null);
                    obtain.writeInt(i);
                    this.zzrj.transact(28, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbw
            public void zzb(zzbu zzbuVar, Uri uri) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableService");
                    obtain.writeStrongBinder(zzbuVar != null ? zzbuVar.asBinder() : null);
                    if (uri != null) {
                        obtain.writeInt(1);
                        uri.writeToParcel(obtain, 0);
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

            @Override // com.google.android.gms.wearable.internal.zzbw
            public void zzb(zzbu zzbuVar, Uri uri, int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableService");
                    obtain.writeStrongBinder(zzbuVar != null ? zzbuVar.asBinder() : null);
                    if (uri != null) {
                        obtain.writeInt(1);
                        uri.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeInt(i);
                    this.zzrj.transact(41, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbw
            public void zzb(zzbu zzbuVar, ConnectionConfiguration connectionConfiguration) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableService");
                    obtain.writeStrongBinder(zzbuVar != null ? zzbuVar.asBinder() : null);
                    if (connectionConfiguration != null) {
                        obtain.writeInt(1);
                        connectionConfiguration.writeToParcel(obtain, 0);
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

            @Override // com.google.android.gms.wearable.internal.zzbw
            public void zzb(zzbu zzbuVar, zzbt zzbtVar, String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableService");
                    obtain.writeStrongBinder(zzbuVar != null ? zzbuVar.asBinder() : null);
                    obtain.writeStrongBinder(zzbtVar != null ? zzbtVar.asBinder() : null);
                    obtain.writeString(str);
                    this.zzrj.transact(35, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbw
            public void zzb(zzbu zzbuVar, String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableService");
                    obtain.writeStrongBinder(zzbuVar != null ? zzbuVar.asBinder() : null);
                    obtain.writeString(str);
                    this.zzrj.transact(23, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbw
            public void zzb(zzbu zzbuVar, String str, int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableService");
                    obtain.writeStrongBinder(zzbuVar != null ? zzbuVar.asBinder() : null);
                    obtain.writeString(str);
                    obtain.writeInt(i);
                    this.zzrj.transact(33, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbw
            public void zzb(zzbu zzbuVar, boolean z) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableService");
                    obtain.writeStrongBinder(zzbuVar != null ? zzbuVar.asBinder() : null);
                    obtain.writeInt(z ? 1 : 0);
                    this.zzrj.transact(50, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbw
            public void zzc(zzbu zzbuVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableService");
                    obtain.writeStrongBinder(zzbuVar != null ? zzbuVar.asBinder() : null);
                    this.zzrj.transact(14, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbw
            public void zzc(zzbu zzbuVar, int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableService");
                    obtain.writeStrongBinder(zzbuVar != null ? zzbuVar.asBinder() : null);
                    obtain.writeInt(i);
                    this.zzrj.transact(29, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbw
            public void zzc(zzbu zzbuVar, Uri uri) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableService");
                    obtain.writeStrongBinder(zzbuVar != null ? zzbuVar.asBinder() : null);
                    if (uri != null) {
                        obtain.writeInt(1);
                        uri.writeToParcel(obtain, 0);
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

            @Override // com.google.android.gms.wearable.internal.zzbw
            public void zzc(zzbu zzbuVar, String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableService");
                    obtain.writeStrongBinder(zzbuVar != null ? zzbuVar.asBinder() : null);
                    obtain.writeString(str);
                    this.zzrj.transact(24, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbw
            public void zzd(zzbu zzbuVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableService");
                    obtain.writeStrongBinder(zzbuVar != null ? zzbuVar.asBinder() : null);
                    this.zzrj.transact(15, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbw
            public void zzd(zzbu zzbuVar, String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableService");
                    obtain.writeStrongBinder(zzbuVar != null ? zzbuVar.asBinder() : null);
                    obtain.writeString(str);
                    this.zzrj.transact(46, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbw
            public void zze(zzbu zzbuVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableService");
                    obtain.writeStrongBinder(zzbuVar != null ? zzbuVar.asBinder() : null);
                    this.zzrj.transact(18, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbw
            public void zze(zzbu zzbuVar, String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableService");
                    obtain.writeStrongBinder(zzbuVar != null ? zzbuVar.asBinder() : null);
                    obtain.writeString(str);
                    this.zzrj.transact(47, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbw
            public void zzf(zzbu zzbuVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableService");
                    obtain.writeStrongBinder(zzbuVar != null ? zzbuVar.asBinder() : null);
                    this.zzrj.transact(19, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbw
            public void zzf(zzbu zzbuVar, String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableService");
                    obtain.writeStrongBinder(zzbuVar != null ? zzbuVar.asBinder() : null);
                    obtain.writeString(str);
                    this.zzrj.transact(32, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbw
            public void zzg(zzbu zzbuVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableService");
                    obtain.writeStrongBinder(zzbuVar != null ? zzbuVar.asBinder() : null);
                    this.zzrj.transact(25, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbw
            public void zzh(zzbu zzbuVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableService");
                    obtain.writeStrongBinder(zzbuVar != null ? zzbuVar.asBinder() : null);
                    this.zzrj.transact(26, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbw
            public void zzi(zzbu zzbuVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableService");
                    obtain.writeStrongBinder(zzbuVar != null ? zzbuVar.asBinder() : null);
                    this.zzrj.transact(30, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbw
            public void zzj(zzbu zzbuVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableService");
                    obtain.writeStrongBinder(zzbuVar != null ? zzbuVar.asBinder() : null);
                    this.zzrj.transact(37, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbw
            public void zzk(zzbu zzbuVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableService");
                    obtain.writeStrongBinder(zzbuVar != null ? zzbuVar.asBinder() : null);
                    this.zzrj.transact(49, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbw
            public void zzl(zzbu zzbuVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableService");
                    obtain.writeStrongBinder(zzbuVar != null ? zzbuVar.asBinder() : null);
                    this.zzrj.transact(51, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbw
            public void zzm(zzbu zzbuVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableService");
                    obtain.writeStrongBinder(zzbuVar != null ? zzbuVar.asBinder() : null);
                    this.zzrj.transact(52, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbw
            public void zzn(zzbu zzbuVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableService");
                    obtain.writeStrongBinder(zzbuVar != null ? zzbuVar.asBinder() : null);
                    this.zzrj.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbw
            public void zzo(zzbu zzbuVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableService");
                    obtain.writeStrongBinder(zzbuVar != null ? zzbuVar.asBinder() : null);
                    this.zzrj.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.wearable.internal.zzbw
            public void zzp(zzbu zzbuVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.wearable.internal.IWearableService");
                    obtain.writeStrongBinder(zzbuVar != null ? zzbuVar.asBinder() : null);
                    this.zzrj.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public static zzbw zzjy(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IWearableService");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof zzbw)) ? new C0159zza(iBinder) : (zzbw) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString("com.google.android.gms.wearable.internal.IWearableService");
                return true;
            }
            switch (i) {
                case 2:
                    parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableService");
                    zzb(zzbu.zza.zzjw(parcel.readStrongBinder()), parcel.readInt() != 0 ? ConnectionConfiguration.CREATOR.createFromParcel(parcel) : null);
                    break;
                case 3:
                    parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableService");
                    zzn(zzbu.zza.zzjw(parcel.readStrongBinder()));
                    break;
                case 4:
                    parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableService");
                    zzo(zzbu.zza.zzjw(parcel.readStrongBinder()));
                    break;
                case 5:
                    parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableService");
                    zzp(zzbu.zza.zzjw(parcel.readStrongBinder()));
                    break;
                case 6:
                    parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableService");
                    zza(zzbu.zza.zzjw(parcel.readStrongBinder()), parcel.readInt() != 0 ? PutDataRequest.CREATOR.createFromParcel(parcel) : null);
                    break;
                case 7:
                    parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableService");
                    zza(zzbu.zza.zzjw(parcel.readStrongBinder()), parcel.readInt() != 0 ? (Uri) Uri.CREATOR.createFromParcel(parcel) : null);
                    break;
                case 8:
                    parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableService");
                    zzb(zzbu.zza.zzjw(parcel.readStrongBinder()));
                    break;
                case 9:
                    parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableService");
                    zzb(zzbu.zza.zzjw(parcel.readStrongBinder()), parcel.readInt() != 0 ? (Uri) Uri.CREATOR.createFromParcel(parcel) : null);
                    break;
                default:
                    switch (i) {
                        case 11:
                            parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableService");
                            zzc(zzbu.zza.zzjw(parcel.readStrongBinder()), parcel.readInt() != 0 ? (Uri) Uri.CREATOR.createFromParcel(parcel) : null);
                            break;
                        case 12:
                            parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableService");
                            zza(zzbu.zza.zzjw(parcel.readStrongBinder()), parcel.readString(), parcel.readString(), parcel.createByteArray());
                            break;
                        case 13:
                            parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableService");
                            zza(zzbu.zza.zzjw(parcel.readStrongBinder()), parcel.readInt() != 0 ? Asset.CREATOR.createFromParcel(parcel) : null);
                            break;
                        case 14:
                            parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableService");
                            zzc(zzbu.zza.zzjw(parcel.readStrongBinder()));
                            break;
                        case 15:
                            parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableService");
                            zzd(zzbu.zza.zzjw(parcel.readStrongBinder()));
                            break;
                        case 16:
                            parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableService");
                            zza(zzbu.zza.zzjw(parcel.readStrongBinder()), parcel.readInt() != 0 ? zzc.CREATOR.createFromParcel(parcel) : null);
                            break;
                        case 17:
                            parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableService");
                            zza(zzbu.zza.zzjw(parcel.readStrongBinder()), parcel.readInt() != 0 ? zzcj.CREATOR.createFromParcel(parcel) : null);
                            break;
                        case 18:
                            parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableService");
                            zze(zzbu.zza.zzjw(parcel.readStrongBinder()));
                            break;
                        case 19:
                            parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableService");
                            zzf(zzbu.zza.zzjw(parcel.readStrongBinder()));
                            break;
                        case 20:
                            parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableService");
                            zza(zzbu.zza.zzjw(parcel.readStrongBinder()), parcel.readInt() != 0 ? ConnectionConfiguration.CREATOR.createFromParcel(parcel) : null);
                            break;
                        case 21:
                            parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableService");
                            zza(zzbu.zza.zzjw(parcel.readStrongBinder()), parcel.readString());
                            break;
                        case 22:
                            parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableService");
                            zza(zzbu.zza.zzjw(parcel.readStrongBinder()));
                            break;
                        case 23:
                            parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableService");
                            zzb(zzbu.zza.zzjw(parcel.readStrongBinder()), parcel.readString());
                            break;
                        case 24:
                            parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableService");
                            zzc(zzbu.zza.zzjw(parcel.readStrongBinder()), parcel.readString());
                            break;
                        case 25:
                            parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableService");
                            zzg(zzbu.zza.zzjw(parcel.readStrongBinder()));
                            break;
                        case 26:
                            parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableService");
                            zzh(zzbu.zza.zzjw(parcel.readStrongBinder()));
                            break;
                        case 27:
                            parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableService");
                            zza(zzbu.zza.zzjw(parcel.readStrongBinder()), parcel.readInt() != 0 ? zzk.CREATOR.createFromParcel(parcel) : null);
                            break;
                        case 28:
                            parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableService");
                            zzb(zzbu.zza.zzjw(parcel.readStrongBinder()), parcel.readInt());
                            break;
                        case 29:
                            parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableService");
                            zzc(zzbu.zza.zzjw(parcel.readStrongBinder()), parcel.readInt());
                            break;
                        case 30:
                            parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableService");
                            zzi(zzbu.zza.zzjw(parcel.readStrongBinder()));
                            break;
                        case 31:
                            parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableService");
                            zza(zzbu.zza.zzjw(parcel.readStrongBinder()), parcel.readString(), parcel.readString());
                            break;
                        case 32:
                            parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableService");
                            zzf(zzbu.zza.zzjw(parcel.readStrongBinder()), parcel.readString());
                            break;
                        case 33:
                            parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableService");
                            zzb(zzbu.zza.zzjw(parcel.readStrongBinder()), parcel.readString(), parcel.readInt());
                            break;
                        case 34:
                            parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableService");
                            zza(zzbu.zza.zzjw(parcel.readStrongBinder()), zzbt.zza.zzjv(parcel.readStrongBinder()), parcel.readString());
                            break;
                        case 35:
                            parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableService");
                            zzb(zzbu.zza.zzjw(parcel.readStrongBinder()), zzbt.zza.zzjv(parcel.readStrongBinder()), parcel.readString());
                            break;
                        default:
                            switch (i) {
                                case 37:
                                    parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableService");
                                    zzj(zzbu.zza.zzjw(parcel.readStrongBinder()));
                                    break;
                                case 38:
                                    parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableService");
                                    zza(zzbu.zza.zzjw(parcel.readStrongBinder()), parcel.readString(), parcel.readInt() != 0 ? (ParcelFileDescriptor) ParcelFileDescriptor.CREATOR.createFromParcel(parcel) : null);
                                    break;
                                case 39:
                                    parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableService");
                                    zza(zzbu.zza.zzjw(parcel.readStrongBinder()), parcel.readString(), parcel.readInt() != 0 ? (ParcelFileDescriptor) ParcelFileDescriptor.CREATOR.createFromParcel(parcel) : null, parcel.readLong(), parcel.readLong());
                                    break;
                                case 40:
                                    parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableService");
                                    zza(zzbu.zza.zzjw(parcel.readStrongBinder()), parcel.readInt() != 0 ? (Uri) Uri.CREATOR.createFromParcel(parcel) : null, parcel.readInt());
                                    break;
                                case 41:
                                    parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableService");
                                    zzb(zzbu.zza.zzjw(parcel.readStrongBinder()), parcel.readInt() != 0 ? (Uri) Uri.CREATOR.createFromParcel(parcel) : null, parcel.readInt());
                                    break;
                                case 42:
                                    parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableService");
                                    zza(zzbu.zza.zzjw(parcel.readStrongBinder()), parcel.readString(), parcel.readInt());
                                    break;
                                case 43:
                                    parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableService");
                                    zza(zzbu.zza.zzjw(parcel.readStrongBinder()), parcel.readInt());
                                    break;
                                default:
                                    switch (i) {
                                        case 46:
                                            parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableService");
                                            zzd(zzbu.zza.zzjw(parcel.readStrongBinder()), parcel.readString());
                                            break;
                                        case 47:
                                            parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableService");
                                            zze(zzbu.zza.zzjw(parcel.readStrongBinder()), parcel.readString());
                                            break;
                                        case 48:
                                            parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableService");
                                            zza(zzbu.zza.zzjw(parcel.readStrongBinder()), parcel.readInt() != 0);
                                            break;
                                        case 49:
                                            parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableService");
                                            zzk(zzbu.zza.zzjw(parcel.readStrongBinder()));
                                            break;
                                        case 50:
                                            parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableService");
                                            zzb(zzbu.zza.zzjw(parcel.readStrongBinder()), parcel.readInt() != 0);
                                            break;
                                        case 51:
                                            parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableService");
                                            zzl(zzbu.zza.zzjw(parcel.readStrongBinder()));
                                            break;
                                        case 52:
                                            parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableService");
                                            zzm(zzbu.zza.zzjw(parcel.readStrongBinder()));
                                            break;
                                        case 53:
                                            parcel.enforceInterface("com.google.android.gms.wearable.internal.IWearableService");
                                            zza(zzbu.zza.zzjw(parcel.readStrongBinder()), parcel.readByte());
                                            break;
                                        default:
                                            return super.onTransact(i, parcel, parcel2, i2);
                                    }
                            }
                    }
            }
            parcel2.writeNoException();
            return true;
        }
    }

    void zza(zzbu zzbuVar) throws RemoteException;

    void zza(zzbu zzbuVar, byte b) throws RemoteException;

    void zza(zzbu zzbuVar, int i) throws RemoteException;

    void zza(zzbu zzbuVar, Uri uri) throws RemoteException;

    void zza(zzbu zzbuVar, Uri uri, int i) throws RemoteException;

    void zza(zzbu zzbuVar, Asset asset) throws RemoteException;

    void zza(zzbu zzbuVar, ConnectionConfiguration connectionConfiguration) throws RemoteException;

    void zza(zzbu zzbuVar, PutDataRequest putDataRequest) throws RemoteException;

    void zza(zzbu zzbuVar, zzbt zzbtVar, String str) throws RemoteException;

    void zza(zzbu zzbuVar, zzc zzcVar) throws RemoteException;

    void zza(zzbu zzbuVar, zzcj zzcjVar) throws RemoteException;

    void zza(zzbu zzbuVar, zzk zzkVar) throws RemoteException;

    void zza(zzbu zzbuVar, String str) throws RemoteException;

    void zza(zzbu zzbuVar, String str, int i) throws RemoteException;

    void zza(zzbu zzbuVar, String str, ParcelFileDescriptor parcelFileDescriptor) throws RemoteException;

    void zza(zzbu zzbuVar, String str, ParcelFileDescriptor parcelFileDescriptor, long j, long j2) throws RemoteException;

    void zza(zzbu zzbuVar, String str, String str2) throws RemoteException;

    void zza(zzbu zzbuVar, String str, String str2, byte[] bArr) throws RemoteException;

    void zza(zzbu zzbuVar, boolean z) throws RemoteException;

    void zzb(zzbu zzbuVar) throws RemoteException;

    void zzb(zzbu zzbuVar, int i) throws RemoteException;

    void zzb(zzbu zzbuVar, Uri uri) throws RemoteException;

    void zzb(zzbu zzbuVar, Uri uri, int i) throws RemoteException;

    void zzb(zzbu zzbuVar, ConnectionConfiguration connectionConfiguration) throws RemoteException;

    void zzb(zzbu zzbuVar, zzbt zzbtVar, String str) throws RemoteException;

    void zzb(zzbu zzbuVar, String str) throws RemoteException;

    void zzb(zzbu zzbuVar, String str, int i) throws RemoteException;

    void zzb(zzbu zzbuVar, boolean z) throws RemoteException;

    void zzc(zzbu zzbuVar) throws RemoteException;

    void zzc(zzbu zzbuVar, int i) throws RemoteException;

    void zzc(zzbu zzbuVar, Uri uri) throws RemoteException;

    void zzc(zzbu zzbuVar, String str) throws RemoteException;

    void zzd(zzbu zzbuVar) throws RemoteException;

    void zzd(zzbu zzbuVar, String str) throws RemoteException;

    void zze(zzbu zzbuVar) throws RemoteException;

    void zze(zzbu zzbuVar, String str) throws RemoteException;

    void zzf(zzbu zzbuVar) throws RemoteException;

    void zzf(zzbu zzbuVar, String str) throws RemoteException;

    void zzg(zzbu zzbuVar) throws RemoteException;

    void zzh(zzbu zzbuVar) throws RemoteException;

    void zzi(zzbu zzbuVar) throws RemoteException;

    void zzj(zzbu zzbuVar) throws RemoteException;

    void zzk(zzbu zzbuVar) throws RemoteException;

    void zzl(zzbu zzbuVar) throws RemoteException;

    void zzm(zzbu zzbuVar) throws RemoteException;

    void zzn(zzbu zzbuVar) throws RemoteException;

    void zzo(zzbu zzbuVar) throws RemoteException;

    void zzp(zzbu zzbuVar) throws RemoteException;
}
