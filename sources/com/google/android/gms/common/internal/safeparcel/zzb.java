package com.google.android.gms.common.internal.safeparcel;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class zzb {

    /* loaded from: classes.dex */
    public static class zza extends RuntimeException {
        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public zza(java.lang.String r4, android.os.Parcel r5) {
            /*
                r3 = this;
                int r0 = r5.dataPosition()
                int r5 = r5.dataSize()
                java.lang.String r1 = java.lang.String.valueOf(r4)
                int r1 = r1.length()
                int r1 = r1 + 41
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>(r1)
                r2.append(r4)
                java.lang.String r4 = " Parcel: pos="
                r2.append(r4)
                r2.append(r0)
                java.lang.String r4 = " size="
                r2.append(r4)
                r2.append(r5)
                java.lang.String r4 = r2.toString()
                r3.<init>(r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.safeparcel.zzb.zza.<init>(java.lang.String, android.os.Parcel):void");
        }
    }

    public static double[] zzA(Parcel parcel, int i) {
        int zza2 = zza(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (zza2 == 0) {
            return null;
        }
        double[] createDoubleArray = parcel.createDoubleArray();
        parcel.setDataPosition(dataPosition + zza2);
        return createDoubleArray;
    }

    public static BigDecimal[] zzB(Parcel parcel, int i) {
        int zza2 = zza(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (zza2 == 0) {
            return null;
        }
        int readInt = parcel.readInt();
        BigDecimal[] bigDecimalArr = new BigDecimal[readInt];
        for (int i2 = 0; i2 < readInt; i2++) {
            byte[] createByteArray = parcel.createByteArray();
            bigDecimalArr[i2] = new BigDecimal(new BigInteger(createByteArray), parcel.readInt());
        }
        parcel.setDataPosition(dataPosition + zza2);
        return bigDecimalArr;
    }

    public static String[] zzC(Parcel parcel, int i) {
        int zza2 = zza(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (zza2 == 0) {
            return null;
        }
        String[] createStringArray = parcel.createStringArray();
        parcel.setDataPosition(dataPosition + zza2);
        return createStringArray;
    }

    public static ArrayList<Integer> zzD(Parcel parcel, int i) {
        int zza2 = zza(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (zza2 == 0) {
            return null;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        int readInt = parcel.readInt();
        for (int i2 = 0; i2 < readInt; i2++) {
            arrayList.add(Integer.valueOf(parcel.readInt()));
        }
        parcel.setDataPosition(dataPosition + zza2);
        return arrayList;
    }

    public static SparseArray<byte[]> zzE(Parcel parcel, int i) {
        int zza2 = zza(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (zza2 == 0) {
            return null;
        }
        int readInt = parcel.readInt();
        SparseArray<byte[]> sparseArray = new SparseArray<>(readInt);
        for (int i2 = 0; i2 < readInt; i2++) {
            sparseArray.append(parcel.readInt(), parcel.createByteArray());
        }
        parcel.setDataPosition(dataPosition + zza2);
        return sparseArray;
    }

    public static ArrayList<String> zzF(Parcel parcel, int i) {
        int zza2 = zza(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (zza2 == 0) {
            return null;
        }
        ArrayList<String> createStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(dataPosition + zza2);
        return createStringArrayList;
    }

    public static Parcel zzG(Parcel parcel, int i) {
        int zza2 = zza(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (zza2 == 0) {
            return null;
        }
        Parcel obtain = Parcel.obtain();
        obtain.appendFrom(parcel, dataPosition, zza2);
        parcel.setDataPosition(dataPosition + zza2);
        return obtain;
    }

    public static Parcel[] zzH(Parcel parcel, int i) {
        int zza2 = zza(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (zza2 == 0) {
            return null;
        }
        int readInt = parcel.readInt();
        Parcel[] parcelArr = new Parcel[readInt];
        for (int i2 = 0; i2 < readInt; i2++) {
            int readInt2 = parcel.readInt();
            if (readInt2 != 0) {
                int dataPosition2 = parcel.dataPosition();
                Parcel obtain = Parcel.obtain();
                obtain.appendFrom(parcel, dataPosition2, readInt2);
                parcelArr[i2] = obtain;
                parcel.setDataPosition(dataPosition2 + readInt2);
            } else {
                parcelArr[i2] = null;
            }
        }
        parcel.setDataPosition(dataPosition + zza2);
        return parcelArr;
    }

    public static int zza(Parcel parcel, int i) {
        return (i & (-65536)) != -65536 ? (i >> 16) & 65535 : parcel.readInt();
    }

    public static <T extends Parcelable> T zza(Parcel parcel, int i, Parcelable.Creator<T> creator) {
        int zza2 = zza(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (zza2 == 0) {
            return null;
        }
        T createFromParcel = creator.createFromParcel(parcel);
        parcel.setDataPosition(dataPosition + zza2);
        return createFromParcel;
    }

    private static void zza(Parcel parcel, int i, int i2) {
        int zza2 = zza(parcel, i);
        if (zza2 == i2) {
            return;
        }
        String valueOf = String.valueOf(Integer.toHexString(zza2));
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 46);
        sb.append("Expected size ");
        sb.append(i2);
        sb.append(" got ");
        sb.append(zza2);
        sb.append(" (0x");
        sb.append(valueOf);
        sb.append(")");
        throw new zza(sb.toString(), parcel);
    }

    private static void zza(Parcel parcel, int i, int i2, int i3) {
        if (i2 == i3) {
            return;
        }
        String valueOf = String.valueOf(Integer.toHexString(i2));
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 46);
        sb.append("Expected size ");
        sb.append(i3);
        sb.append(" got ");
        sb.append(i2);
        sb.append(" (0x");
        sb.append(valueOf);
        sb.append(")");
        throw new zza(sb.toString(), parcel);
    }

    public static void zza(Parcel parcel, int i, List list, ClassLoader classLoader) {
        int zza2 = zza(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (zza2 == 0) {
            return;
        }
        parcel.readList(list, classLoader);
        parcel.setDataPosition(dataPosition + zza2);
    }

    public static void zzb(Parcel parcel, int i) {
        parcel.setDataPosition(parcel.dataPosition() + zza(parcel, i));
    }

    public static <T> T[] zzb(Parcel parcel, int i, Parcelable.Creator<T> creator) {
        int zza2 = zza(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (zza2 == 0) {
            return null;
        }
        T[] tArr = (T[]) parcel.createTypedArray(creator);
        parcel.setDataPosition(dataPosition + zza2);
        return tArr;
    }

    public static <T> ArrayList<T> zzc(Parcel parcel, int i, Parcelable.Creator<T> creator) {
        int zza2 = zza(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (zza2 == 0) {
            return null;
        }
        ArrayList<T> createTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(dataPosition + zza2);
        return createTypedArrayList;
    }

    public static boolean zzc(Parcel parcel, int i) {
        zza(parcel, i, 4);
        return parcel.readInt() != 0;
    }

    public static Boolean zzd(Parcel parcel, int i) {
        int zza2 = zza(parcel, i);
        if (zza2 == 0) {
            return null;
        }
        zza(parcel, i, zza2, 4);
        return Boolean.valueOf(parcel.readInt() != 0);
    }

    public static int zzdA(Parcel parcel) {
        int zzdz = zzdz(parcel);
        int zza2 = zza(parcel, zzdz);
        int dataPosition = parcel.dataPosition();
        if (zzgg(zzdz) != 20293) {
            String valueOf = String.valueOf(Integer.toHexString(zzdz));
            throw new zza(valueOf.length() != 0 ? "Expected object header. Got 0x".concat(valueOf) : new String("Expected object header. Got 0x"), parcel);
        }
        int i = zza2 + dataPosition;
        if (i < dataPosition || i > parcel.dataSize()) {
            StringBuilder sb = new StringBuilder(54);
            sb.append("Size read is invalid start=");
            sb.append(dataPosition);
            sb.append(" end=");
            sb.append(i);
            throw new zza(sb.toString(), parcel);
        }
        return i;
    }

    public static int zzdz(Parcel parcel) {
        return parcel.readInt();
    }

    public static byte zze(Parcel parcel, int i) {
        zza(parcel, i, 4);
        return (byte) parcel.readInt();
    }

    public static short zzf(Parcel parcel, int i) {
        zza(parcel, i, 4);
        return (short) parcel.readInt();
    }

    public static int zzg(Parcel parcel, int i) {
        zza(parcel, i, 4);
        return parcel.readInt();
    }

    public static int zzgg(int i) {
        return i & 65535;
    }

    public static Integer zzh(Parcel parcel, int i) {
        int zza2 = zza(parcel, i);
        if (zza2 == 0) {
            return null;
        }
        zza(parcel, i, zza2, 4);
        return Integer.valueOf(parcel.readInt());
    }

    public static long zzi(Parcel parcel, int i) {
        zza(parcel, i, 8);
        return parcel.readLong();
    }

    public static Long zzj(Parcel parcel, int i) {
        int zza2 = zza(parcel, i);
        if (zza2 == 0) {
            return null;
        }
        zza(parcel, i, zza2, 8);
        return Long.valueOf(parcel.readLong());
    }

    public static BigInteger zzk(Parcel parcel, int i) {
        int zza2 = zza(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (zza2 == 0) {
            return null;
        }
        byte[] createByteArray = parcel.createByteArray();
        parcel.setDataPosition(dataPosition + zza2);
        return new BigInteger(createByteArray);
    }

    public static float zzl(Parcel parcel, int i) {
        zza(parcel, i, 4);
        return parcel.readFloat();
    }

    public static Float zzm(Parcel parcel, int i) {
        int zza2 = zza(parcel, i);
        if (zza2 == 0) {
            return null;
        }
        zza(parcel, i, zza2, 4);
        return Float.valueOf(parcel.readFloat());
    }

    public static double zzn(Parcel parcel, int i) {
        zza(parcel, i, 8);
        return parcel.readDouble();
    }

    public static BigDecimal zzp(Parcel parcel, int i) {
        int zza2 = zza(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (zza2 == 0) {
            return null;
        }
        byte[] createByteArray = parcel.createByteArray();
        int readInt = parcel.readInt();
        parcel.setDataPosition(dataPosition + zza2);
        return new BigDecimal(new BigInteger(createByteArray), readInt);
    }

    public static String zzq(Parcel parcel, int i) {
        int zza2 = zza(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (zza2 == 0) {
            return null;
        }
        String readString = parcel.readString();
        parcel.setDataPosition(dataPosition + zza2);
        return readString;
    }

    public static IBinder zzr(Parcel parcel, int i) {
        int zza2 = zza(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (zza2 == 0) {
            return null;
        }
        IBinder readStrongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(dataPosition + zza2);
        return readStrongBinder;
    }

    public static Bundle zzs(Parcel parcel, int i) {
        int zza2 = zza(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (zza2 == 0) {
            return null;
        }
        Bundle readBundle = parcel.readBundle();
        parcel.setDataPosition(dataPosition + zza2);
        return readBundle;
    }

    public static byte[] zzt(Parcel parcel, int i) {
        int zza2 = zza(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (zza2 == 0) {
            return null;
        }
        byte[] createByteArray = parcel.createByteArray();
        parcel.setDataPosition(dataPosition + zza2);
        return createByteArray;
    }

    public static byte[][] zzu(Parcel parcel, int i) {
        int zza2 = zza(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (zza2 == 0) {
            return null;
        }
        int readInt = parcel.readInt();
        byte[][] bArr = new byte[readInt][];
        for (int i2 = 0; i2 < readInt; i2++) {
            bArr[i2] = parcel.createByteArray();
        }
        parcel.setDataPosition(dataPosition + zza2);
        return bArr;
    }

    public static boolean[] zzv(Parcel parcel, int i) {
        int zza2 = zza(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (zza2 == 0) {
            return null;
        }
        boolean[] createBooleanArray = parcel.createBooleanArray();
        parcel.setDataPosition(dataPosition + zza2);
        return createBooleanArray;
    }

    public static int[] zzw(Parcel parcel, int i) {
        int zza2 = zza(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (zza2 == 0) {
            return null;
        }
        int[] createIntArray = parcel.createIntArray();
        parcel.setDataPosition(dataPosition + zza2);
        return createIntArray;
    }

    public static long[] zzx(Parcel parcel, int i) {
        int zza2 = zza(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (zza2 == 0) {
            return null;
        }
        long[] createLongArray = parcel.createLongArray();
        parcel.setDataPosition(dataPosition + zza2);
        return createLongArray;
    }

    public static BigInteger[] zzy(Parcel parcel, int i) {
        int zza2 = zza(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (zza2 == 0) {
            return null;
        }
        int readInt = parcel.readInt();
        BigInteger[] bigIntegerArr = new BigInteger[readInt];
        for (int i2 = 0; i2 < readInt; i2++) {
            bigIntegerArr[i2] = new BigInteger(parcel.createByteArray());
        }
        parcel.setDataPosition(dataPosition + zza2);
        return bigIntegerArr;
    }

    public static float[] zzz(Parcel parcel, int i) {
        int zza2 = zza(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (zza2 == 0) {
            return null;
        }
        float[] createFloatArray = parcel.createFloatArray();
        parcel.setDataPosition(dataPosition + zza2);
        return createFloatArray;
    }
}
