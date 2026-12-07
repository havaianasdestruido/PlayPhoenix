package com.google.android.gms.internal;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;

import com.google.android.gms.internal.zzb;
import java.io.IOException;
import java.io.InputStream;
import java.util.Date;
import java.util.Map;
import java.util.TreeMap;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.StatusLine;
import org.apache.http.impl.cookie.DateUtils;

/* loaded from: classes.dex */
public class zzu implements zzg {
    protected static final boolean DEBUG = zzt.DEBUG;
    private static int zzam = 3000;
    private static int zzan = 4096;
    protected final zzz zzao;
    protected final zzv zzap;

    public zzu(zzz zzzVar) {
        this(zzzVar, new zzv(zzan));
    }

    public zzu(zzz zzzVar, zzv zzvVar) {
        this.zzao = zzzVar;
        this.zzap = zzvVar;
    }

    protected static Map<String, String> zza(Header[] headerArr) {
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        for (int i = 0; i < headerArr.length; i++) {
            treeMap.put(headerArr[i].getName(), headerArr[i].getValue());
        }
        return treeMap;
    }

    private void zza(long j, zzl<?> zzlVar, byte[] bArr, StatusLine statusLine) {
        if (DEBUG || j > zzam) {
            Object[] objArr = new Object[5];
            objArr[0] = zzlVar;
            objArr[1] = Long.valueOf(j);
            objArr[2] = bArr != null ? Integer.valueOf(bArr.length) : "null";
            objArr[3] = Integer.valueOf(statusLine.getStatusCode());
            objArr[4] = Integer.valueOf(zzlVar.zzq().zzd());
            zzt.zzb("HTTP response for request=<%s> [lifetime=%d], [size=%s], [rc=%d], [retryCount=%s]", objArr);
        }
    }

    private static void zza(String str, zzl<?> zzlVar, zzs zzsVar) throws zzs {
        zzp zzq = zzlVar.zzq();
        int zzp = zzlVar.zzp();
        try {
            zzq.zza(zzsVar);
            zzlVar.zzc(String.format("%s-retry [timeout=%s]", str, Integer.valueOf(zzp)));
        } catch (zzs e) {
            zzlVar.zzc(String.format("%s-timeout-giveup [timeout=%s]", str, Integer.valueOf(zzp)));
            throw e;
        }
    }

    private void zza(Map<String, String> map, zzb.zza zzaVar) {
        if (zzaVar == null) {
            return;
        }
        if (zzaVar.zza != null) {
            map.put("If-None-Match", zzaVar.zza);
        }
        if (zzaVar.zzc > 0) {
            map.put("If-Modified-Since", DateUtils.formatDate(new Date(zzaVar.zzc)));
        }
    }

    private byte[] zza(HttpEntity httpEntity) throws IOException, zzq {
        zzab zzabVar = new zzab(this.zzap, (int) httpEntity.getContentLength());
        try {
            InputStream content = httpEntity.getContent();
            if (content != null) {
                byte[] zzb = this.zzap.zzb(1024);
                while (true) {
                    int read = content.read(zzb);
                    if (read == -1) {
                        break;
                    }
                    zzabVar.write(zzb, 0, read);
                }
                byte[] byteArray = zzabVar.toByteArray();
                try {
                    httpEntity.consumeContent();
                } catch (IOException e) {
                    zzt.zza("Error occured when calling consumingContent", new Object[0]);
                }
                this.zzap.zza(zzb);
                zzabVar.close();
                return byteArray;
            }
            throw new zzq();
        } catch (Throwable th) {
            try {
                httpEntity.consumeContent();
            } catch (IOException e2) {
                zzt.zza("Error occured when calling consumingContent", new Object[0]);
            }
            this.zzap.zza(null);
            zzabVar.close();
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b7, code lost:
        throw new java.io.IOException();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x013a A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r16v6 */
    @Override // com.google.android.gms.internal.zzg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.android.gms.internal.zzj zza(com.google.android.gms.internal.zzl<?> r23) throws com.google.android.gms.internal.zzs {
        /*
            Method dump skipped, instructions count: 370
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.zzu.zza(com.google.android.gms.internal.zzl):com.google.android.gms.internal.zzj");
    }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class zzb extends ExtendableMessageNano<zzb> {
        public zzb clear() {
            return this;
        }

        @Override
        public zzb mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        }
}
