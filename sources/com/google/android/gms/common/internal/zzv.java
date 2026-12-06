package com.google.android.gms.common.internal;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.internal.zzu;

/* loaded from: classes.dex */
public interface zzv extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class zza extends Binder implements zzv {

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: com.google.android.gms.common.internal.zzv$zza$zza  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0023zza implements zzv {
            private final IBinder zzrj;

            C0023zza(IBinder iBinder) {
                this.zzrj = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.zzrj;
            }

            @Override // com.google.android.gms.common.internal.zzv
            public void zza(zzu zzuVar, zzj zzjVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
                    obtain.writeStrongBinder(zzuVar != null ? zzuVar.asBinder() : null);
                    if (zzjVar != null) {
                        obtain.writeInt(1);
                        zzjVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.zzrj.transact(46, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public static zzv zzdh(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof zzv)) ? new C0023zza(iBinder) : (zzv) queryLocalInterface;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v11, types: [android.os.Bundle] */
        /* JADX WARN: Type inference failed for: r0v14, types: [android.os.Bundle] */
        /* JADX WARN: Type inference failed for: r0v2, types: [android.os.Bundle] */
        /* JADX WARN: Type inference failed for: r0v6, types: [android.os.Bundle] */
        /* JADX WARN: Type inference failed for: r0v8, types: [android.os.Bundle] */
        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            String[] createStringArray;
            IBinder iBinder;
            String str;
            String str2;
            String str3;
            IBinder iBinder2;
            String str4;
            String[] strArr;
            String str5;
            if (i > 16777215) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            zzu zzdg = zzu.zza.zzdg(parcel.readStrongBinder());
            if (i == 46) {
                zza(zzdg, parcel.readInt() != 0 ? zzj.CREATOR.createFromParcel(parcel) : null);
            } else if (i == 47) {
                zza(zzdg, parcel.readInt() != 0 ? zzan.CREATOR.createFromParcel(parcel) : null);
            } else {
                int readInt = parcel.readInt();
                String readString = i != 4 ? parcel.readString() : null;
                if (i != 1) {
                    if (i != 2 && i != 23 && i != 25 && i != 27) {
                        if (i != 30) {
                            if (i == 34) {
                                str3 = parcel.readString();
                                createStringArray = null;
                                iBinder2 = createStringArray;
                                iBinder = iBinder2;
                                IBinder iBinder3 = iBinder;
                                str = iBinder3;
                                str2 = iBinder3;
                                zza(i, zzdg, readInt, readString, str3, createStringArray, iBinder2, iBinder, str2, str);
                            } else if (i != 41 && i != 43 && i != 37 && i != 38) {
                                switch (i) {
                                    case 5:
                                    case 6:
                                    case 7:
                                    case 8:
                                    case 11:
                                    case 12:
                                    case 13:
                                    case 14:
                                    case 15:
                                    case 16:
                                    case 17:
                                    case 18:
                                        break;
                                    case 9:
                                        str3 = parcel.readString();
                                        createStringArray = parcel.createStringArray();
                                        String readString2 = parcel.readString();
                                        iBinder = parcel.readStrongBinder();
                                        String readString3 = parcel.readString();
                                        if (parcel.readInt() == 0) {
                                            str = readString3;
                                            str2 = readString2;
                                            iBinder2 = null;
                                            break;
                                        } else {
                                            str = readString3;
                                            str4 = readString2;
                                            strArr = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                                            iBinder2 = strArr;
                                            str2 = str4;
                                            break;
                                        }
                                    case 10:
                                        str3 = parcel.readString();
                                        createStringArray = parcel.createStringArray();
                                        iBinder2 = null;
                                        iBinder = iBinder2;
                                        IBinder iBinder32 = iBinder;
                                        str = iBinder32;
                                        str2 = iBinder32;
                                        break;
                                    case 19:
                                        IBinder readStrongBinder = parcel.readStrongBinder();
                                        if (parcel.readInt() != 0) {
                                            iBinder2 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                                            createStringArray = null;
                                            str5 = null;
                                        } else {
                                            createStringArray = null;
                                            iBinder2 = null;
                                            str5 = null;
                                        }
                                        str = str5;
                                        iBinder = readStrongBinder;
                                        str3 = str;
                                        str2 = str5;
                                        break;
                                    case 20:
                                        break;
                                    default:
                                        str3 = null;
                                        createStringArray = null;
                                        iBinder2 = createStringArray;
                                        iBinder = iBinder2;
                                        IBinder iBinder322 = iBinder;
                                        str = iBinder322;
                                        str2 = iBinder322;
                                        break;
                                }
                                zza(i, zzdg, readInt, readString, str3, createStringArray, iBinder2, iBinder, str2, str);
                            }
                        }
                        String[] createStringArray2 = parcel.createStringArray();
                        String readString4 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            iBinder2 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                            iBinder = null;
                        } else {
                            iBinder2 = null;
                            iBinder = null;
                        }
                        String str6 = iBinder;
                        str = str6;
                        createStringArray = createStringArray2;
                        str3 = readString4;
                        str2 = str6;
                        zza(i, zzdg, readInt, readString, str3, createStringArray, iBinder2, iBinder, str2, str);
                    }
                    if (parcel.readInt() != 0) {
                        iBinder2 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                        str3 = null;
                        createStringArray = null;
                        iBinder = null;
                        IBinder iBinder3222 = iBinder;
                        str = iBinder3222;
                        str2 = iBinder3222;
                        zza(i, zzdg, readInt, readString, str3, createStringArray, iBinder2, iBinder, str2, str);
                    }
                    str3 = null;
                    createStringArray = null;
                    iBinder2 = createStringArray;
                    iBinder = iBinder2;
                    IBinder iBinder32222 = iBinder;
                    str = iBinder32222;
                    str2 = iBinder32222;
                    zza(i, zzdg, readInt, readString, str3, createStringArray, iBinder2, iBinder, str2, str);
                } else {
                    String readString5 = parcel.readString();
                    createStringArray = parcel.createStringArray();
                    String readString6 = parcel.readString();
                    if (parcel.readInt() != 0) {
                        iBinder = null;
                        str = null;
                        str4 = readString5;
                        str3 = readString6;
                        strArr = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                        iBinder2 = strArr;
                        str2 = str4;
                        zza(i, zzdg, readInt, readString, str3, createStringArray, iBinder2, iBinder, str2, str);
                    } else {
                        iBinder = null;
                        str = null;
                        str2 = readString5;
                        str3 = readString6;
                        iBinder2 = null;
                        zza(i, zzdg, readInt, readString, str3, createStringArray, iBinder2, iBinder, str2, str);
                    }
                }
            }
            parcel2.writeNoException();
            return true;
        }

        protected void zza(int i, zzu zzuVar, int i2, String str, String str2, String[] strArr, Bundle bundle, IBinder iBinder, String str3, String str4) throws RemoteException {
            throw new UnsupportedOperationException();
        }

        protected void zza(zzu zzuVar, zzan zzanVar) throws RemoteException {
            throw new UnsupportedOperationException();
        }
    }

    void zza(zzu zzuVar, zzj zzjVar) throws RemoteException;
}
