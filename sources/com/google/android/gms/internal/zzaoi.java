package com.google.android.gms.internal;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.feedback.ErrorReport;

/* loaded from: classes.dex */
public interface zzaoi extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class zza extends Binder implements zzaoi {

        /* renamed from: com.google.android.gms.internal.zzaoi$zza$zza  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0046zza implements zzaoi {
            private IBinder zzrj;

            C0046zza(IBinder iBinder) {
                this.zzrj = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.zzrj;
            }

            @Override // com.google.android.gms.internal.zzaoi
            public void zzC(int i, int i2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.feedback.internal.IFeedbackService");
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    this.zzrj.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzaoi
            public boolean zza(ErrorReport errorReport) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.feedback.internal.IFeedbackService");
                    if (errorReport != null) {
                        obtain.writeInt(1);
                        errorReport.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.gms.internal.zzaoi
            public boolean zzb(ErrorReport errorReport) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.feedback.internal.IFeedbackService");
                    if (errorReport != null) {
                        obtain.writeInt(1);
                        errorReport.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public static zzaoi zzed(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.feedback.internal.IFeedbackService");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof zzaoi)) ? new C0046zza(iBinder) : (zzaoi) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface("com.google.android.gms.feedback.internal.IFeedbackService");
                boolean zza = zza(parcel.readInt() != 0 ? ErrorReport.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                parcel2.writeInt(zza ? 1 : 0);
                return true;
            } else if (i == 2) {
                parcel.enforceInterface("com.google.android.gms.feedback.internal.IFeedbackService");
                zzC(parcel.readInt(), parcel.readInt());
                parcel2.writeNoException();
                return true;
            } else if (i != 3) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.google.android.gms.feedback.internal.IFeedbackService");
                return true;
            } else {
                parcel.enforceInterface("com.google.android.gms.feedback.internal.IFeedbackService");
                boolean zzb = zzb(parcel.readInt() != 0 ? ErrorReport.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                parcel2.writeInt(zzb ? 1 : 0);
                return true;
            }
        }
    }

    void zzC(int i, int i2) throws RemoteException;

    boolean zza(ErrorReport errorReport) throws RemoteException;

    boolean zzb(ErrorReport errorReport) throws RemoteException;
}
