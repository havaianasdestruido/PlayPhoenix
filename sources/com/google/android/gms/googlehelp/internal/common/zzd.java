package com.google.android.gms.googlehelp.internal.common;

import android.graphics.Bitmap;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.feedback.FeedbackOptions;
import com.google.android.gms.googlehelp.GoogleHelp;
import com.google.android.gms.googlehelp.internal.common.IGoogleHelpCallbacks;

/* loaded from: classes.dex */
public interface zzd extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class zza extends Binder implements zzd {

        /* renamed from: com.google.android.gms.googlehelp.internal.common.zzd$zza$zza  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0034zza implements zzd {
            private IBinder zzrj;

            C0034zza(IBinder iBinder) {
                this.zzrj = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.zzrj;
            }

            @Override // com.google.android.gms.googlehelp.internal.common.zzd
            public void zza(Bitmap bitmap, IGoogleHelpCallbacks iGoogleHelpCallbacks) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.googlehelp.internal.common.IGoogleHelpService");
                    if (bitmap != null) {
                        obtain.writeInt(1);
                        bitmap.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(iGoogleHelpCallbacks != null ? iGoogleHelpCallbacks.asBinder() : null);
                    this.zzrj.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.googlehelp.internal.common.zzd
            public void zza(Bundle bundle, long j, GoogleHelp googleHelp, IGoogleHelpCallbacks iGoogleHelpCallbacks) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.googlehelp.internal.common.IGoogleHelpService");
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeLong(j);
                    if (googleHelp != null) {
                        obtain.writeInt(1);
                        googleHelp.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(iGoogleHelpCallbacks != null ? iGoogleHelpCallbacks.asBinder() : null);
                    this.zzrj.transact(8, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.googlehelp.internal.common.zzd
            public void zza(FeedbackOptions feedbackOptions, Bundle bundle, long j, GoogleHelp googleHelp, IGoogleHelpCallbacks iGoogleHelpCallbacks) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.googlehelp.internal.common.IGoogleHelpService");
                    if (feedbackOptions != null) {
                        obtain.writeInt(1);
                        feedbackOptions.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeLong(j);
                    if (googleHelp != null) {
                        obtain.writeInt(1);
                        googleHelp.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(iGoogleHelpCallbacks != null ? iGoogleHelpCallbacks.asBinder() : null);
                    this.zzrj.transact(10, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.googlehelp.internal.common.zzd
            public void zza(GoogleHelp googleHelp, Bitmap bitmap, IGoogleHelpCallbacks iGoogleHelpCallbacks) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.googlehelp.internal.common.IGoogleHelpService");
                    if (googleHelp != null) {
                        obtain.writeInt(1);
                        googleHelp.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (bitmap != null) {
                        obtain.writeInt(1);
                        bitmap.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(iGoogleHelpCallbacks != null ? iGoogleHelpCallbacks.asBinder() : null);
                    this.zzrj.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.googlehelp.internal.common.zzd
            public void zza(GoogleHelp googleHelp, IGoogleHelpCallbacks iGoogleHelpCallbacks) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.googlehelp.internal.common.IGoogleHelpService");
                    if (googleHelp != null) {
                        obtain.writeInt(1);
                        googleHelp.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(iGoogleHelpCallbacks != null ? iGoogleHelpCallbacks.asBinder() : null);
                    this.zzrj.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.googlehelp.internal.common.zzd
            public void zza(IGoogleHelpCallbacks iGoogleHelpCallbacks) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.googlehelp.internal.common.IGoogleHelpService");
                    obtain.writeStrongBinder(iGoogleHelpCallbacks != null ? iGoogleHelpCallbacks.asBinder() : null);
                    this.zzrj.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.googlehelp.internal.common.zzd
            public void zza(String str, IGoogleHelpCallbacks iGoogleHelpCallbacks) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.googlehelp.internal.common.IGoogleHelpService");
                    obtain.writeString(str);
                    obtain.writeStrongBinder(iGoogleHelpCallbacks != null ? iGoogleHelpCallbacks.asBinder() : null);
                    this.zzrj.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.googlehelp.internal.common.zzd
            public void zzb(Bundle bundle, long j, GoogleHelp googleHelp, IGoogleHelpCallbacks iGoogleHelpCallbacks) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.googlehelp.internal.common.IGoogleHelpService");
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeLong(j);
                    if (googleHelp != null) {
                        obtain.writeInt(1);
                        googleHelp.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(iGoogleHelpCallbacks != null ? iGoogleHelpCallbacks.asBinder() : null);
                    this.zzrj.transact(9, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.googlehelp.internal.common.zzd
            public void zzb(IGoogleHelpCallbacks iGoogleHelpCallbacks) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.googlehelp.internal.common.IGoogleHelpService");
                    obtain.writeStrongBinder(iGoogleHelpCallbacks != null ? iGoogleHelpCallbacks.asBinder() : null);
                    this.zzrj.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.googlehelp.internal.common.zzd
            public void zzc(IGoogleHelpCallbacks iGoogleHelpCallbacks) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.googlehelp.internal.common.IGoogleHelpService");
                    obtain.writeStrongBinder(iGoogleHelpCallbacks != null ? iGoogleHelpCallbacks.asBinder() : null);
                    this.zzrj.transact(6, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public static zzd zzeZ(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.googlehelp.internal.common.IGoogleHelpService");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof zzd)) ? new C0034zza(iBinder) : (zzd) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString("com.google.android.gms.googlehelp.internal.common.IGoogleHelpService");
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.google.android.gms.googlehelp.internal.common.IGoogleHelpService");
                    zza(parcel.readInt() != 0 ? GoogleHelp.CREATOR.createFromParcel(parcel) : null, IGoogleHelpCallbacks.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface("com.google.android.gms.googlehelp.internal.common.IGoogleHelpService");
                    zza(parcel.readInt() != 0 ? GoogleHelp.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (Bitmap) Bitmap.CREATOR.createFromParcel(parcel) : null, IGoogleHelpCallbacks.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 3:
                    parcel.enforceInterface("com.google.android.gms.googlehelp.internal.common.IGoogleHelpService");
                    zza(parcel.readInt() != 0 ? (Bitmap) Bitmap.CREATOR.createFromParcel(parcel) : null, IGoogleHelpCallbacks.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 4:
                    parcel.enforceInterface("com.google.android.gms.googlehelp.internal.common.IGoogleHelpService");
                    zza(IGoogleHelpCallbacks.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 5:
                    parcel.enforceInterface("com.google.android.gms.googlehelp.internal.common.IGoogleHelpService");
                    zzb(IGoogleHelpCallbacks.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 6:
                    parcel.enforceInterface("com.google.android.gms.googlehelp.internal.common.IGoogleHelpService");
                    zzc(IGoogleHelpCallbacks.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 7:
                    parcel.enforceInterface("com.google.android.gms.googlehelp.internal.common.IGoogleHelpService");
                    zza(parcel.readString(), IGoogleHelpCallbacks.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 8:
                    parcel.enforceInterface("com.google.android.gms.googlehelp.internal.common.IGoogleHelpService");
                    zza(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null, parcel.readLong(), parcel.readInt() != 0 ? GoogleHelp.CREATOR.createFromParcel(parcel) : null, IGoogleHelpCallbacks.Stub.asInterface(parcel.readStrongBinder()));
                    return true;
                case 9:
                    parcel.enforceInterface("com.google.android.gms.googlehelp.internal.common.IGoogleHelpService");
                    zzb(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null, parcel.readLong(), parcel.readInt() != 0 ? GoogleHelp.CREATOR.createFromParcel(parcel) : null, IGoogleHelpCallbacks.Stub.asInterface(parcel.readStrongBinder()));
                    return true;
                case 10:
                    parcel.enforceInterface("com.google.android.gms.googlehelp.internal.common.IGoogleHelpService");
                    zza(parcel.readInt() != 0 ? FeedbackOptions.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null, parcel.readLong(), parcel.readInt() != 0 ? GoogleHelp.CREATOR.createFromParcel(parcel) : null, IGoogleHelpCallbacks.Stub.asInterface(parcel.readStrongBinder()));
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    void zza(Bitmap bitmap, IGoogleHelpCallbacks iGoogleHelpCallbacks) throws RemoteException;

    void zza(Bundle bundle, long j, GoogleHelp googleHelp, IGoogleHelpCallbacks iGoogleHelpCallbacks) throws RemoteException;

    void zza(FeedbackOptions feedbackOptions, Bundle bundle, long j, GoogleHelp googleHelp, IGoogleHelpCallbacks iGoogleHelpCallbacks) throws RemoteException;

    void zza(GoogleHelp googleHelp, Bitmap bitmap, IGoogleHelpCallbacks iGoogleHelpCallbacks) throws RemoteException;

    void zza(GoogleHelp googleHelp, IGoogleHelpCallbacks iGoogleHelpCallbacks) throws RemoteException;

    void zza(IGoogleHelpCallbacks iGoogleHelpCallbacks) throws RemoteException;

    void zza(String str, IGoogleHelpCallbacks iGoogleHelpCallbacks) throws RemoteException;

    void zzb(Bundle bundle, long j, GoogleHelp googleHelp, IGoogleHelpCallbacks iGoogleHelpCallbacks) throws RemoteException;

    void zzb(IGoogleHelpCallbacks iGoogleHelpCallbacks) throws RemoteException;

    void zzc(IGoogleHelpCallbacks iGoogleHelpCallbacks) throws RemoteException;
}
