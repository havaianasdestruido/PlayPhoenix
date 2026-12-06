package com.google.android.gms.internal;

import java.io.File;
import java.io.IOException;
import java.text.DecimalFormat;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

@zzlz
/* loaded from: classes.dex */
public class zziq extends zzin {
    private static final Set<String> zzIy = Collections.synchronizedSet(new HashSet());
    private static final DecimalFormat zzIz = new DecimalFormat("#,###");
    private File zzIA;
    private boolean zzIB;

    public zziq(zzqr zzqrVar) {
        super(zzqrVar);
        File cacheDir = this.mContext.getCacheDir();
        if (cacheDir == null) {
            zzpf.w("Context.getCacheDir() returned null");
            return;
        }
        File file = new File(cacheDir, "admobVideoStreams");
        this.zzIA = file;
        if (!file.isDirectory() && !this.zzIA.mkdirs()) {
            String valueOf = String.valueOf(this.zzIA.getAbsolutePath());
            zzpf.w(valueOf.length() != 0 ? "Could not create preload cache directory at ".concat(valueOf) : new String("Could not create preload cache directory at "));
            this.zzIA = null;
        } else if (this.zzIA.setReadable(true, false) && this.zzIA.setExecutable(true, false)) {
        } else {
            String valueOf2 = String.valueOf(this.zzIA.getAbsolutePath());
            zzpf.w(valueOf2.length() != 0 ? "Could not set cache file permissions at ".concat(valueOf2) : new String("Could not set cache file permissions at "));
            this.zzIA = null;
        }
    }

    private File zzb(File file) {
        return new File(this.zzIA, String.valueOf(file.getName()).concat(".done"));
    }

    private static void zzc(File file) {
        if (file.isFile()) {
            file.setLastModified(System.currentTimeMillis());
            return;
        }
        try {
            file.createNewFile();
        } catch (IOException e) {
        }
    }

    @Override // com.google.android.gms.internal.zzin
    public void abort() {
        this.zzIB = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:113:0x02f3, code lost:
        r20 = r4;
        r14 = "downloadTimeout";
        r0 = java.lang.String.valueOf(java.lang.Long.toString(r9));
        r2 = new java.lang.StringBuilder(java.lang.String.valueOf(r0).length() + 29);
        r2.append("Timeout exceeded. Limit: ");
        r2.append(r0);
        r2.append(" sec");
        r10 = r2.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0326, code lost:
        throw new java.io.IOException("stream cache time limit exceeded");
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0327, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x032a, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0254, code lost:
        r14 = "sizeExceeded";
        r1 = java.lang.String.valueOf(java.lang.Integer.toString(r12));
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0264, code lost:
        if (r1.length() == 0) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0266, code lost:
        r10 = "File too big for full file cache. Size: ".concat(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0271, code lost:
        r10 = new java.lang.String("File too big for full file cache. Size: ");
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0279, code lost:
        throw new java.io.IOException("stream cache file size limit exceeded");
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x027a, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x027d, code lost:
        r1 = r0;
        r20 = r4;
     */
    /* JADX WARN: Removed duplicated region for block: B:143:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0418  */
    @Override // com.google.android.gms.internal.zzin
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean zzac(java.lang.String r27) {
        /*
            Method dump skipped, instructions count: 1076
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.zziq.zzac(java.lang.String):boolean");
    }

    public int zzgB() {
        File file = this.zzIA;
        if (file == null) {
            return 0;
        }
        int i = 0;
        for (File file2 : file.listFiles()) {
            if (!file2.getName().endsWith(".done")) {
                i++;
            }
        }
        return i;
    }

    public boolean zzgC() {
        File[] listFiles;
        File file = this.zzIA;
        if (file == null) {
            return false;
        }
        long j = Long.MAX_VALUE;
        File file2 = null;
        for (File file3 : file.listFiles()) {
            if (!file3.getName().endsWith(".done")) {
                long lastModified = file3.lastModified();
                if (lastModified < j) {
                    file2 = file3;
                    j = lastModified;
                }
            }
        }
        if (file2 != null) {
            boolean delete = file2.delete();
            File zzb = zzb(file2);
            return zzb.isFile() ? delete & zzb.delete() : delete;
        }
        return false;
    }
}
