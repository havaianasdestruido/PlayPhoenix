package com.google.android.gms.internal;

import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.config.Flags;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

@zzlz
/* loaded from: classes.dex */
public class zzga {
    final Context mContext;
    String zzFo;
    BlockingQueue<zzgg> zzFq;
    LinkedHashMap<String, String> zzFr = new LinkedHashMap<>();
    Map<String, zzgd> zzFs = new HashMap();
    private AtomicBoolean zzFt;
    private File zzFu;
    ExecutorService zzsz;
    final String zzww;

    public zzga(Context context, String str, String str2, Map<String, String> map) {
        File externalStorageDirectory;
        this.mContext = context;
        this.zzww = str;
        this.zzFo = str2;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.zzFt = atomicBoolean;
        atomicBoolean.set(Flags.zzCr.get().booleanValue());
        if (this.zzFt.get() && (externalStorageDirectory = Environment.getExternalStorageDirectory()) != null) {
            this.zzFu = new File(externalStorageDirectory, "sdk_csi_data.txt");
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            this.zzFr.put(entry.getKey(), entry.getValue());
        }
        this.zzFq = new ArrayBlockingQueue(30);
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
        this.zzsz = newSingleThreadExecutor;
        newSingleThreadExecutor.execute(new Runnable() { // from class: com.google.android.gms.internal.zzga.1
            @Override // java.lang.Runnable
            public void run() {
                zzga.this.zzfG();
            }
        });
        this.zzFs.put("action", zzgd.zzFx);
        this.zzFs.put("ad_format", zzgd.zzFx);
        this.zzFs.put("e", zzgd.zzFy);
    }

    private void zzb(Map<String, String> map, String str) {
        String zza = zza(this.zzFo, map, str);
        if (this.zzFt.get()) {
            zzc(this.zzFu, zza);
        } else {
            com.google.android.gms.ads.internal.zzw.zzcX().zzf(this.mContext, this.zzww, zza);
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0030 -> B:32:0x0044). Please submit an issue!!! */
    private void zzc(File file, String str) {
        if (file == null) {
            zzpf.w("CsiReporter: File doesn't exists. Cannot write CSI data to file.");
            return;
        }
        FileOutputStream fileOutputStream = null;
        try {
        } catch (IOException e) {
            zzpf.w("CsiReporter: Cannot close file: sdk_csi_data.txt.", e);
        }
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file, true);
                try {
                    fileOutputStream2.write(str.getBytes());
                    fileOutputStream2.write(10);
                    fileOutputStream2.close();
                } catch (IOException e2) {
                    fileOutputStream = fileOutputStream2;
                    zzpf.w("CsiReporter: Cannot write to file: sdk_csi_data.txt.", e2);
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e3) {
                            zzpf.w("CsiReporter: Cannot close file: sdk_csi_data.txt.", e3);
                        }
                    }
                    throw th;
                }
            } catch (IOException e4) {
                /* JADX unused: e = e4; */
            }
        } catch (Throwable th2) {
            /* JADX unused: th = th2; */
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzfG() {
        while (true) {
            try {
                zzgg take = this.zzFq.take();
                String zzfM = take.zzfM();
                if (!TextUtils.isEmpty(zzfM)) {
                    zzb(zza(this.zzFr, take.zzfN()), zzfM);
                }
            } catch (InterruptedException e) {
                zzpf.w("CsiReporter:reporter interrupted", e);
                return;
            }
        }
    }

    public zzgd zzU(String str) {
        zzgd zzgdVar = this.zzFs.get(str);
        return zzgdVar != null ? zzgdVar : zzgd.zzFw;
    }

    String zza(String str, Map<String, String> map, String str2) {
        Uri.Builder buildUpon = Uri.parse(str).buildUpon();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            buildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
        }
        return buildUpon.build().toString() + "&it=" + str2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Map<String, String> zza(Map<String, String> map, Map<String, String> map2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        if (map2 == null) {
            return linkedHashMap;
        }
        for (Map.Entry<String, String> entry : map2.entrySet()) {
            String key = entry.getKey();
            String str = (String) linkedHashMap.get(key);
            linkedHashMap.put(key, zzU(key).zzg(str, entry.getValue()));
        }
        return linkedHashMap;
    }

    public boolean zza(zzgg zzggVar) {
        return this.zzFq.offer(zzggVar);
    }

    public void zzc(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        this.zzFr.put("e", TextUtils.join(",", list));
    }
}
