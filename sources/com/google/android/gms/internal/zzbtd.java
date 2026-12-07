package com.google.android.gms.internal;

import com.google.android.gms.internal.zzbte;
import com.google.android.gms.wearable.Asset;
import com.google.android.gms.wearable.DataMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* loaded from: classes.dex */
public final class zzbtd {

    /* loaded from: classes.dex */
    public static class zza {
        public final zzbte eU;
        public final List<Asset> eV;

        public zza(zzbte zzbteVar, List<Asset> list) {
            this.eU = zzbteVar;
            this.eV = list;
        }
    }

    private static int zza(String str, zzbte.zza.C0066zza[] c0066zzaArr) {
        int i = 14;
        for (zzbte.zza.C0066zza c0066zza : c0066zzaArr) {
            int i2 = c0066zza.type;
            if (i == 14) {
                if (i2 == 9 || c0066zza.type == 2 || c0066zza.type == 6) {
                    i = c0066zza.type;
                } else if (c0066zza.type != 14) {
                    int i3 = c0066zza.type;
                    StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 48);
                    sb.append("Unexpected TypedValue type: ");
                    sb.append(i3);
                    sb.append(" for key ");
                    sb.append(str);
                    throw new IllegalArgumentException(sb.toString());
                }
            } else if (i2 != i) {
                int i4 = c0066zza.type;
                StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 126);
                sb2.append("The ArrayList elements should all be the same type, but ArrayList with key ");
                sb2.append(str);
                sb2.append(" contains items of type ");
                sb2.append(i);
                sb2.append(" and ");
                sb2.append(i4);
                throw new IllegalArgumentException(sb2.toString());
            }
        }
        return i;
    }

    static int zza(List<Asset> list, Asset asset) {
        list.add(asset);
        return list.size() - 1;
    }

    public static zza zza(DataMap dataMap) {
        zzbte zzbteVar = new zzbte();
        ArrayList arrayList = new ArrayList();
        zzbteVar.eW = zza(dataMap, arrayList);
        return new zza(zzbteVar, arrayList);
    }

    private static zzbte.zza.C0066zza zza(List<Asset> list, Object obj) {
        zzbte.zza.C0066zza c0066zza = new zzbte.zza.C0066zza();
        if (obj == null) {
            c0066zza.type = 14;
            return c0066zza;
        }
        c0066zza.fa = new zzbte.zza.C0066zza.C0067zza();
        if (obj instanceof String) {
            c0066zza.type = 2;
            c0066zza.fa.fc = (String) obj;
        } else if (obj instanceof Integer) {
            c0066zza.type = 6;
            c0066zza.fa.fg = ((Integer) obj).intValue();
        } else if (obj instanceof Long) {
            c0066zza.type = 5;
            c0066zza.fa.ff = ((Long) obj).longValue();
        } else if (obj instanceof Double) {
            c0066zza.type = 3;
            c0066zza.fa.fd = ((Double) obj).doubleValue();
        } else if (obj instanceof Float) {
            c0066zza.type = 4;
            c0066zza.fa.fe = ((Float) obj).floatValue();
        } else if (obj instanceof Boolean) {
            c0066zza.type = 8;
            c0066zza.fa.fi = ((Boolean) obj).booleanValue();
        } else if (obj instanceof Byte) {
            c0066zza.type = 7;
            c0066zza.fa.fh = ((Byte) obj).byteValue();
        } else if (obj instanceof byte[]) {
            c0066zza.type = 1;
            c0066zza.fa.fb = (byte[]) obj;
        } else if (obj instanceof String[]) {
            c0066zza.type = 11;
            c0066zza.fa.fl = (String[]) obj;
        } else if (obj instanceof long[]) {
            c0066zza.type = 12;
            c0066zza.fa.fm = (long[]) obj;
        } else if (obj instanceof float[]) {
            c0066zza.type = 15;
            c0066zza.fa.fn = (float[]) obj;
        } else if (obj instanceof Asset) {
            c0066zza.type = 13;
            c0066zza.fa.fo = zza(list, (Asset) obj);
        } else {
            int i = 0;
            if (obj instanceof DataMap) {
                c0066zza.type = 9;
                DataMap dataMap = (DataMap) obj;
                TreeSet treeSet = new TreeSet(dataMap.keySet());
                zzbte.zza[] zzaVarArr = new zzbte.zza[treeSet.size()];
                Iterator it = treeSet.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    zzaVarArr[i] = new zzbte.zza();
                    zzaVarArr[i].name = str;
                    zzaVarArr[i].eY = zza(list, (Object) dataMap.get(str));
                    i++;
                }
                c0066zza.fa.fj = zzaVarArr;
            } else if (!(obj instanceof ArrayList)) {
                String valueOf = String.valueOf(obj.getClass().getSimpleName());
                throw new RuntimeException(valueOf.length() != 0 ? "newFieldValueFromValue: unexpected value ".concat(valueOf) : new String("newFieldValueFromValue: unexpected value "));
            } else {
                c0066zza.type = 10;
                ArrayList arrayList = (ArrayList) obj;
                zzbte.zza.C0066zza[] c0066zzaArr = new zzbte.zza.C0066zza[arrayList.size()];
                int size = arrayList.size();
                Object obj2 = null;
                int i2 = 14;
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    zzbte.zza.C0066zza zza2 = zza(list, obj3);
                    if (zza2.type != 14 && zza2.type != 2 && zza2.type != 6 && zza2.type != 9) {
                        String valueOf2 = String.valueOf(obj3.getClass());
                        StringBuilder sb = new StringBuilder(String.valueOf(valueOf2).length() + 130);
                        sb.append("The only ArrayList element types supported by DataBundleUtil are String, Integer, Bundle, and null, but this ArrayList contains a ");
                        sb.append(valueOf2);
                        throw new IllegalArgumentException(sb.toString());
                    }
                    if (i2 == 14 && zza2.type != 14) {
                        i2 = zza2.type;
                        obj2 = obj3;
                    } else if (zza2.type != i2) {
                        String valueOf3 = String.valueOf(obj2.getClass());
                        String valueOf4 = String.valueOf(obj3.getClass());
                        StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf3).length() + 80 + String.valueOf(valueOf4).length());
                        sb2.append("ArrayList elements must all be of the sameclass, but this one contains a ");
                        sb2.append(valueOf3);
                        sb2.append(" and a ");
                        sb2.append(valueOf4);
                        throw new IllegalArgumentException(sb2.toString());
                    }
                    c0066zzaArr[i] = zza2;
                    i++;
                }
                c0066zza.fa.fk = c0066zzaArr;
            }
        }
        return c0066zza;
    }

    public static DataMap zza(zza zzaVar) {
        zzbte.zza[] zzaVarArr;
        DataMap dataMap = new DataMap();
        for (zzbte.zza zzaVar2 : zzaVar.eU.eW) {
            zza(zzaVar.eV, dataMap, zzaVar2.name, zzaVar2.eY);
        }
        return dataMap;
    }

    private static ArrayList zza(List<Asset> list, zzbte.zza.C0066zza.C0067zza c0067zza, int i) {
        zzbte.zza.C0066zza[] c0066zzaArr;
        Object valueOf = null;
        zzbte.zza[] zzaVarArr;
        ArrayList arrayList = new ArrayList(c0067zza.fk.length);
        for (zzbte.zza.C0066zza c0066zza : c0067zza.fk) {
            if (c0066zza.type == 14) {
                valueOf = null;
            } else if (i == 9) {
                DataMap dataMap = new DataMap();
                for (zzbte.zza zzaVar : c0066zza.fa.fj) {
                    zza(list, dataMap, zzaVar.name, zzaVar.eY);
                }
                arrayList.add(dataMap);
            } else if (i == 2) {
                valueOf = c0066zza.fa.fc;
            } else if (i != 6) {
                StringBuilder sb = new StringBuilder(39);
                sb.append("Unexpected typeOfArrayList: ");
                sb.append(i);
                throw new IllegalArgumentException(sb.toString());
            } else {
                valueOf = Integer.valueOf(c0066zza.fa.fg);
            }
            arrayList.add(valueOf);
        }
        return arrayList;
    }

    private static void zza(List<Asset> list, DataMap dataMap, String str, zzbte.zza.C0066zza c0066zza) {
        zzbte.zza[] zzaVarArr;
        int i = c0066zza.type;
        if (i == 14) {
            dataMap.putString(str, null);
            return;
        }
        zzbte.zza.C0066zza.C0067zza c0067zza = c0066zza.fa;
        if (i == 1) {
            dataMap.putByteArray(str, c0067zza.fb);
        } else if (i == 11) {
            dataMap.putStringArray(str, c0067zza.fl);
        } else if (i == 12) {
            dataMap.putLongArray(str, c0067zza.fm);
        } else if (i == 15) {
            dataMap.putFloatArray(str, c0067zza.fn);
        } else if (i == 2) {
            dataMap.putString(str, c0067zza.fc);
        } else if (i == 3) {
            dataMap.putDouble(str, c0067zza.fd);
        } else if (i == 4) {
            dataMap.putFloat(str, c0067zza.fe);
        } else if (i == 5) {
            dataMap.putLong(str, c0067zza.ff);
        } else if (i == 6) {
            dataMap.putInt(str, c0067zza.fg);
        } else if (i == 7) {
            dataMap.putByte(str, (byte) c0067zza.fh);
        } else if (i == 8) {
            dataMap.putBoolean(str, c0067zza.fi);
        } else if (i == 13) {
            if (list == null) {
                String valueOf = String.valueOf(str);
                throw new RuntimeException(valueOf.length() != 0 ? "populateBundle: unexpected type for: ".concat(valueOf) : new String("populateBundle: unexpected type for: "));
            }
            dataMap.putAsset(str, list.get((int) c0067zza.fo));
        } else if (i == 9) {
            DataMap dataMap2 = new DataMap();
            for (zzbte.zza zzaVar : c0067zza.fj) {
                zza(list, dataMap2, zzaVar.name, zzaVar.eY);
            }
            dataMap.putDataMap(str, dataMap2);
        } else if (i != 10) {
            StringBuilder sb = new StringBuilder(43);
            sb.append("populateBundle: unexpected type ");
            sb.append(i);
            throw new RuntimeException(sb.toString());
        } else {
            int zza2 = zza(str, c0067zza.fk);
            ArrayList zza3 = zza(list, c0067zza, zza2);
            if (zza2 != 14) {
                if (zza2 == 9) {
                    dataMap.putDataMapArrayList(str, zza3);
                    return;
                } else if (zza2 != 2) {
                    if (zza2 == 6) {
                        dataMap.putIntegerArrayList(str, zza3);
                        return;
                    }
                    StringBuilder sb2 = new StringBuilder(39);
                    sb2.append("Unexpected typeOfArrayList: ");
                    sb2.append(zza2);
                    throw new IllegalStateException(sb2.toString());
                }
            }
            dataMap.putStringArrayList(str, zza3);
        }
    }

    private static zzbte.zza[] zza(DataMap dataMap, List<Asset> list) {
        TreeSet treeSet = new TreeSet(dataMap.keySet());
        zzbte.zza[] zzaVarArr = new zzbte.zza[treeSet.size()];
        Iterator it = treeSet.iterator();
        int i = 0;
        while (it.hasNext()) {
            String str = (String) it.next();
            Object obj = dataMap.get(str);
            zzaVarArr[i] = new zzbte.zza();
            zzaVarArr[i].name = str;
            zzaVarArr[i].eY = zza(list, obj);
            i++;
        }
        return zzaVarArr;
    }
}
