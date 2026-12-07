package com.google.android.gms.wearable;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.internal.zzbtd;
import com.google.android.gms.internal.zzbte;
import com.google.android.gms.internal.zzcgf;
import com.google.android.gms.internal.zzcgg;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public class DataMap {
    private final HashMap<String, Object> zzrF = new HashMap<>();

    public static DataMap fromByteArray(byte[] bArr) {
        try {
            return zzbtd.zza(new zzbtd.zza(zzbte.zzae(bArr), new ArrayList()));
        } catch (zzcgf e) {
            throw new IllegalArgumentException("Unable to convert data", e);
        }
    }

    private void zza(String str, Object obj, String str2, ClassCastException classCastException) {
        zza(str, obj, str2, "<null>", classCastException);
    }

    private void zza(String str, Object obj, String str2, Object obj2, ClassCastException classCastException) {
        Log.w("DataMap", "Key " + str + " expected " + str2 + " but value was a " + obj.getClass().getName() + ".  The default value " + obj2 + " was returned.");
        Log.w("DataMap", "Attempt to cast generated internal exception:", classCastException);
    }

    private static boolean zza(Asset asset, Asset asset2) {
        return (asset == null || asset2 == null) ? asset == asset2 : !TextUtils.isEmpty(asset.getDigest()) ? asset.getDigest().equals(asset2.getDigest()) : Arrays.equals(asset.getData(), asset2.getData());
    }

    private static boolean zza(DataMap dataMap, DataMap dataMap2) {
        if (dataMap.size() != dataMap2.size()) {
            return false;
        }
        for (String str : dataMap.keySet()) {
            Object obj = dataMap.get(str);
            Object obj2 = dataMap2.get(str);
            if (obj instanceof Asset) {
                if (!(obj2 instanceof Asset) || !zza((Asset) obj, (Asset) obj2)) {
                    return false;
                }
            } else if (obj instanceof String[]) {
                if (!(obj2 instanceof String[]) || !Arrays.equals((String[]) obj, (String[]) obj2)) {
                    return false;
                }
            } else if (obj instanceof long[]) {
                if (!(obj2 instanceof long[]) || !Arrays.equals((long[]) obj, (long[]) obj2)) {
                    return false;
                }
            } else if (obj instanceof float[]) {
                if (!(obj2 instanceof float[]) || !Arrays.equals((float[]) obj, (float[]) obj2)) {
                    return false;
                }
            } else if (obj instanceof byte[]) {
                if (!(obj2 instanceof byte[]) || !Arrays.equals((byte[]) obj, (byte[]) obj2)) {
                    return false;
                }
            } else if (obj == null || obj2 == null) {
                return obj == obj2;
            } else if (!obj.equals(obj2)) {
                return false;
            }
        }
        return true;
    }

    private static void zzb(Bundle bundle, String str, Object obj) {
        Parcelable bundle2;
        if (obj instanceof String) {
            bundle.putString(str, (String) obj);
        } else if (obj instanceof Integer) {
            bundle.putInt(str, ((Integer) obj).intValue());
        } else if (obj instanceof Long) {
            bundle.putLong(str, ((Long) obj).longValue());
        } else if (obj instanceof Double) {
            bundle.putDouble(str, ((Double) obj).doubleValue());
        } else if (obj instanceof Float) {
            bundle.putFloat(str, ((Float) obj).floatValue());
        } else if (obj instanceof Boolean) {
            bundle.putBoolean(str, ((Boolean) obj).booleanValue());
        } else if (obj instanceof Byte) {
            bundle.putByte(str, ((Byte) obj).byteValue());
        } else if (obj instanceof byte[]) {
            bundle.putByteArray(str, (byte[]) obj);
        } else if (obj instanceof String[]) {
            bundle.putStringArray(str, (String[]) obj);
        } else if (obj instanceof long[]) {
            bundle.putLongArray(str, (long[]) obj);
        } else if (obj instanceof float[]) {
            bundle.putFloatArray(str, (float[]) obj);
        } else {
            if (obj instanceof Asset) {
                bundle2 = (Asset) obj;
            } else if (!(obj instanceof DataMap)) {
                if (obj instanceof ArrayList) {
                    ArrayList<String> arrayList = (ArrayList) obj;
                    int zzl = zzl(arrayList);
                    if (zzl != 0 && zzl != 1) {
                        if (zzl == 2) {
                            bundle.putIntegerArrayList(str, (ArrayList<Integer>) (ArrayList) arrayList);
                            return;
                        } else if (zzl != 3) {
                            if (zzl != 4) {
                                return;
                            }
                            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                            Iterator<String> it = arrayList.iterator();
                            while (it.hasNext()) {
                                ((ArrayList) arrayList2).add(((DataMap) (Object) it.next()).toBundle());
                            }
                            bundle.putParcelableArrayList(str, arrayList2);
                            return;
                        }
                    }
                    bundle.putStringArrayList(str, arrayList);
                    return;
                }
                return;
            } else {
                bundle2 = ((DataMap) obj).toBundle();
            }
            bundle.putParcelable(str, bundle2);
        }
    }

    private static int zzl(ArrayList<?> arrayList) {
        if (arrayList.isEmpty()) {
            return 0;
        }
        Iterator<?> it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next != null) {
                if (next instanceof Integer) {
                    return 2;
                }
                if (next instanceof String) {
                    return 3;
                }
                if (next instanceof DataMap) {
                    return 4;
                }
                if (next instanceof Bundle) {
                    return 5;
                }
            }
        }
        return 1;
    }

    public boolean containsKey(String str) {
        return this.zzrF.containsKey(str);
    }

    public boolean equals(Object obj) {
        if (obj instanceof DataMap) {
            return zza(this, (DataMap) obj);
        }
        return false;
    }

    public <T> T get(String str) {
        return (T) this.zzrF.get(str);
    }

    public boolean getBoolean(String str) {
        return getBoolean(str, false);
    }

    public boolean getBoolean(String str, boolean z) {
        Object obj = this.zzrF.get(str);
        if (obj == null) {
            return z;
        }
        try {
            return ((Boolean) obj).booleanValue();
        } catch (ClassCastException e) {
            zza(str, obj, "Boolean", Boolean.valueOf(z), e);
            return z;
        }
    }

    public DataMap getDataMap(String str) {
        Object obj = this.zzrF.get(str);
        if (obj == null) {
            return null;
        }
        try {
            return (DataMap) obj;
        } catch (ClassCastException e) {
            zza(str, obj, "DataMap", e);
            return null;
        }
    }

    public int getInt(String str) {
        return getInt(str, 0);
    }

    public int getInt(String str, int i) {
        Object obj = this.zzrF.get(str);
        if (obj == null) {
            return i;
        }
        try {
            return ((Integer) obj).intValue();
        } catch (ClassCastException e) {
            zza(str, obj, "Integer", e);
            return i;
        }
    }

    public long getLong(String str) {
        return getLong(str, 0L);
    }

    public long getLong(String str, long j) {
        Object obj = this.zzrF.get(str);
        if (obj == null) {
            return j;
        }
        try {
            return ((Long) obj).longValue();
        } catch (ClassCastException e) {
            zza(str, obj, "long", e);
            return j;
        }
    }

    public String getString(String str) {
        Object obj = this.zzrF.get(str);
        if (obj == null) {
            return null;
        }
        try {
            return (String) obj;
        } catch (ClassCastException e) {
            zza(str, obj, "String", e);
            return null;
        }
    }

    public String[] getStringArray(String str) {
        Object obj = this.zzrF.get(str);
        if (obj == null) {
            return null;
        }
        try {
            return (String[]) obj;
        } catch (ClassCastException e) {
            zza(str, obj, "String[]", e);
            return null;
        }
    }

    public int hashCode() {
        return this.zzrF.hashCode() * 29;
    }

    public Set<String> keySet() {
        return this.zzrF.keySet();
    }

    public void putAll(DataMap dataMap) {
        for (String str : dataMap.keySet()) {
            this.zzrF.put(str, dataMap.get(str));
        }
    }

    public void putAsset(String str, Asset asset) {
        this.zzrF.put(str, asset);
    }

    public void putBoolean(String str, boolean z) {
        this.zzrF.put(str, Boolean.valueOf(z));
    }

    public void putByte(String str, byte b) {
        this.zzrF.put(str, Byte.valueOf(b));
    }

    public void putByteArray(String str, byte[] bArr) {
        this.zzrF.put(str, bArr);
    }

    public void putDataMap(String str, DataMap dataMap) {
        this.zzrF.put(str, dataMap);
    }

    public void putDataMapArrayList(String str, ArrayList<DataMap> arrayList) {
        this.zzrF.put(str, arrayList);
    }

    public void putDouble(String str, double d) {
        this.zzrF.put(str, Double.valueOf(d));
    }

    public void putFloat(String str, float f) {
        this.zzrF.put(str, Float.valueOf(f));
    }

    public void putFloatArray(String str, float[] fArr) {
        this.zzrF.put(str, fArr);
    }

    public void putInt(String str, int i) {
        this.zzrF.put(str, Integer.valueOf(i));
    }

    public void putIntegerArrayList(String str, ArrayList<Integer> arrayList) {
        this.zzrF.put(str, arrayList);
    }

    public void putLong(String str, long j) {
        this.zzrF.put(str, Long.valueOf(j));
    }

    public void putLongArray(String str, long[] jArr) {
        this.zzrF.put(str, jArr);
    }

    public void putString(String str, String str2) {
        this.zzrF.put(str, str2);
    }

    public void putStringArray(String str, String[] strArr) {
        this.zzrF.put(str, strArr);
    }

    public void putStringArrayList(String str, ArrayList<String> arrayList) {
        this.zzrF.put(str, arrayList);
    }

    public int size() {
        return this.zzrF.size();
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        for (String str : this.zzrF.keySet()) {
            zzb(bundle, str, this.zzrF.get(str));
        }
        return bundle;
    }

    public byte[] toByteArray() {
        return zzcgg.zzf(zzbtd.zza(this).eU);
    }

    public String toString() {
        return this.zzrF.toString();
    }
}
