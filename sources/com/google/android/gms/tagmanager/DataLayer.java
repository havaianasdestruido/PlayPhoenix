package com.google.android.gms.tagmanager;

import android.support.v4.app.NotificationCompat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public class DataLayer {
    public static final Object OBJECT_NOT_PRESENT = new Object();
    static final String[] zzctL = "gtm.lifetime".toString().split("\\.");
    private static final Pattern zzctM = Pattern.compile("(\\d+)\\s*([smhd]?)");
    private final ConcurrentHashMap<zzb, Integer> zzctN;
    private final Map<String, Object> zzctO;
    private final ReentrantLock zzctP;
    private final LinkedList<Map<String, Object>> zzctQ;
    private final zzc zzctR;
    private final CountDownLatch zzctS;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class zza {
        public final Object mValue;
        public final String zzBp;

        /* JADX INFO: Access modifiers changed from: package-private */
        public zza(String str, Object obj) {
            this.zzBp = str;
            this.mValue = obj;
        }

        public boolean equals(Object obj) {
            if (obj instanceof zza) {
                zza zzaVar = (zza) obj;
                return this.zzBp.equals(zzaVar.zzBp) && this.mValue.equals(zzaVar.mValue);
            }
            return false;
        }

        public int hashCode() {
            return Arrays.hashCode(new Integer[]{Integer.valueOf(this.zzBp.hashCode()), Integer.valueOf(this.mValue.hashCode())});
        }

        public String toString() {
            String str = this.zzBp;
            String valueOf = String.valueOf(this.mValue.toString());
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 13 + String.valueOf(valueOf).length());
            sb.append("Key: ");
            sb.append(str);
            sb.append(" value: ");
            sb.append(valueOf);
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface zzb {
        void zzae(Map<String, Object> map);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface zzc {

        /* loaded from: classes.dex */
        public interface zza {
            void zzae(List<DataLayer.zza> list);
        }

        void zza(zza zzaVar);

        void zza(List<DataLayer.zza> list, long j);

        void zzjJ(String str);
    }

    DataLayer() {
        this(new zzc() { // from class: com.google.android.gms.tagmanager.DataLayer.1
            @Override // com.google.android.gms.tagmanager.DataLayer.zzc
            public void zza(zzc.zza zzaVar) {
                zzaVar.zzae(new ArrayList());
            }

            @Override // com.google.android.gms.tagmanager.DataLayer.zzc
            public void zza(List<DataLayer.zza> list, long j) {
            }

            @Override // com.google.android.gms.tagmanager.DataLayer.zzc
            public void zzjJ(String str) {
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DataLayer(zzc zzcVar) {
        this.zzctR = zzcVar;
        this.zzctN = new ConcurrentHashMap<>();
        this.zzctO = new HashMap();
        this.zzctP = new ReentrantLock();
        this.zzctQ = new LinkedList<>();
        this.zzctS = new CountDownLatch(1);
        zzXs();
    }

    public static Map<String, Object> mapOf(Object... objArr) {
        if (objArr.length % 2 == 0) {
            HashMap hashMap = new HashMap();
            for (int i = 0; i < objArr.length; i += 2) {
                if (!(objArr[i] instanceof String)) {
                    String valueOf = String.valueOf(objArr[i]);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 21);
                    sb.append("key is not a string: ");
                    sb.append(valueOf);
                    throw new IllegalArgumentException(sb.toString());
                }
                hashMap.put((String) objArr[i], objArr[i + 1]);
            }
            return hashMap;
        }
        throw new IllegalArgumentException("expected even number of key-value pairs");
    }

    private void zzXs() {
        this.zzctR.zza(new zzc.zza() { // from class: com.google.android.gms.tagmanager.DataLayer.2
            @Override // com.google.android.gms.tagmanager.DataLayer.zzc.zza
            public void zzae(List<DataLayer.zza> list) {
                for (DataLayer.zza zzaVar : list) {
                    DataLayer dataLayer = DataLayer.this;
                    dataLayer.zzaf(dataLayer.zzr(zzaVar.zzBp, zzaVar.mValue));
                }
                DataLayer.this.zzctS.countDown();
            }
        });
    }

    private void zzXt() {
        int i = 0;
        do {
            Map<String, Object> poll = this.zzctQ.poll();
            if (poll == null) {
                return;
            }
            zzak(poll);
            i++;
        } while (i <= 500);
        this.zzctQ.clear();
        throw new RuntimeException("Seems like an infinite loop of pushing to the data layer");
    }

    private void zza(Map<String, Object> map, String str, Collection<zza> collection) {
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String str2 = str.length() == 0 ? "" : ".";
            String key = entry.getKey();
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + String.valueOf(str2).length() + String.valueOf(key).length());
            sb.append(str);
            sb.append(str2);
            sb.append(key);
            String sb2 = sb.toString();
            if (entry.getValue() instanceof Map) {
                zza((Map) entry.getValue(), sb2, collection);
            } else if (!sb2.equals("gtm.lifetime")) {
                collection.add(new zza(sb2, entry.getValue()));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzaf(Map<String, Object> map) {
        this.zzctP.lock();
        try {
            this.zzctQ.offer(map);
            if (this.zzctP.getHoldCount() == 1) {
                zzXt();
            }
            zzag(map);
        } finally {
            this.zzctP.unlock();
        }
    }

    private void zzag(Map<String, Object> map) {
        Long zzah = zzah(map);
        if (zzah == null) {
            return;
        }
        this.zzctR.zza(zzaj(map), zzah.longValue());
    }

    private Long zzah(Map<String, Object> map) {
        Object zzai = zzai(map);
        if (zzai == null) {
            return null;
        }
        return zzjI(zzai.toString());
    }

    private Object zzai(Map<String, Object> map) {
        String[] strArr = zzctL;
        int length = strArr.length;
        int i = 0;
        Map<String, Object> map2 = map;
        while (i < length) {
            String str = strArr[i];
            if (!(map2 instanceof Map)) {
                return null;
            }
            i++;
            map2 = (Map<String, Object>) map2.get(str);
        }
        return map2;
    }

    private List<DataLayer.zza> zzaj(Map<String, Object> map) {
        ArrayList arrayList = new ArrayList();
        zza(map, "", arrayList);
        return arrayList;
    }

    private void zzak(Map<String, Object> map) {
        synchronized (this.zzctO) {
            for (String str : map.keySet()) {
                zzd(zzr(str, map.get(str)), this.zzctO);
            }
        }
        zzal(map);
    }

    private void zzal(Map<String, Object> map) {
        for (zzb zzbVar : this.zzctN.keySet()) {
            zzbVar.zzae(map);
        }
    }

    static Long zzjI(String str) {
        long j;
        long j2;
        long j3 = 0L;
        Matcher matcher = zzctM.matcher(str);
        if (!matcher.matches()) {
            String valueOf = String.valueOf(str);
            Log.i(valueOf.length() != 0 ? "unknown _lifetime: ".concat(valueOf) : new String("unknown _lifetime: "));
            return null;
        }
        try {
            j = Long.parseLong(matcher.group(1));
        } catch (NumberFormatException e) {
            String valueOf2 = String.valueOf(str);
            Log.w(valueOf2.length() != 0 ? "illegal number in _lifetime value: ".concat(valueOf2) : new String("illegal number in _lifetime value: "));
            j = 0;
        }
        if (j <= 0) {
            String valueOf3 = String.valueOf(str);
            Log.i(valueOf3.length() != 0 ? "non-positive _lifetime: ".concat(valueOf3) : new String("non-positive _lifetime: "));
            return null;
        }
        String group = matcher.group(2);
        if (group.length() == 0) {
            return Long.valueOf(j);
        }
        char charAt = group.charAt(0);
        if (charAt != 'd') {
            if (charAt == 'h') {
                j3 = j * 1000 * 60;
            } else if (charAt == 'm') {
                j3 = j * 1000;
            } else if (charAt != 's') {
                String valueOf4 = String.valueOf(str);
                Log.w(valueOf4.length() != 0 ? "unknown units in _lifetime: ".concat(valueOf4) : new String("unknown units in _lifetime: "));
                return null;
            } else {
                j2 = j * 1000;
            }
            j2 = j3 * 60;
        } else {
            j2 = j * 1000 * 60 * 60 * 24;
        }
        return Long.valueOf(j2);
    }

    public Object get(String str) {
        String[] split;
        synchronized (this.zzctO) {
            Object obj = this.zzctO;
            for (String str2 : str.split("\\.")) {
                if (!(obj instanceof Map)) {
                    return null;
                }
                obj = ((Map) obj).get(str2);
                if (obj == null) {
                    return null;
                }
            }
            return obj;
        }
    }

    public void push(String str, Object obj) {
        push(zzr(str, obj));
    }

    public void push(Map<String, Object> map) {
        try {
            this.zzctS.await();
        } catch (InterruptedException e) {
            Log.w("DataLayer.push: unexpected InterruptedException");
        }
        zzaf(map);
    }

    public void pushEvent(String str, Map<String, Object> map) {
        HashMap hashMap = new HashMap(map);
        hashMap.put(NotificationCompat.CATEGORY_EVENT, str);
        push(hashMap);
    }

    public String toString() {
        String sb;
        synchronized (this.zzctO) {
            StringBuilder sb2 = new StringBuilder();
            for (Map.Entry<String, Object> entry : this.zzctO.entrySet()) {
                sb2.append(String.format("{\n\tKey: %s\n\tValue: %s\n}\n", entry.getKey(), entry.getValue()));
            }
            sb = sb2.toString();
        }
        return sb;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void zza(zzb zzbVar) {
        this.zzctN.put(zzbVar, 0);
    }

    void zzb(List<Object> list, List<Object> list2) {
        while (list2.size() < list.size()) {
            list2.add(null);
        }
        for (int i = 0; i < list.size(); i++) {
            Object obj = list.get(i);
            if (obj instanceof List) {
                if (!(list2.get(i) instanceof List)) {
                    list2.set(i, new ArrayList());
                }
                zzb((List) obj, (List) list2.get(i));
            } else if (obj instanceof Map) {
                if (!(list2.get(i) instanceof Map)) {
                    list2.set(i, new HashMap());
                }
                zzd((Map) obj, (Map) list2.get(i));
            } else if (obj != OBJECT_NOT_PRESENT) {
                list2.set(i, obj);
            }
        }
    }

    void zzd(Map<String, Object> map, Map<String, Object> map2) {
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj instanceof List) {
                if (!(map2.get(str) instanceof List)) {
                    map2.put(str, new ArrayList());
                }
                zzb((List) obj, (List) map2.get(str));
            } else if (obj instanceof Map) {
                if (!(map2.get(str) instanceof Map)) {
                    map2.put(str, new HashMap());
                }
                zzd((Map) obj, (Map) map2.get(str));
            } else {
                map2.put(str, obj);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void zzjH(String str) {
        push(str, null);
        this.zzctR.zzjJ(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Map<String, Object> zzr(String str, Object obj) {
        HashMap hashMap = new HashMap();
        String[] split = str.toString().split("\\.");
        int i = 0;
        HashMap hashMap2 = hashMap;
        while (i < split.length - 1) {
            HashMap hashMap3 = new HashMap();
            hashMap2.put(split[i], hashMap3);
            i++;
            hashMap2 = hashMap3;
        }
        hashMap2.put(split[split.length - 1], obj);
        return hashMap;
    }
}
