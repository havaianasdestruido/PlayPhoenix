package com.google.firebase.appindexing.builders;

import android.os.Bundle;
import android.os.Parcelable;
import com.google.android.gms.common.internal.zzac;
import com.google.firebase.appindexing.Indexable;
import com.google.firebase.appindexing.builders.IndexableBuilder;
import com.google.firebase.appindexing.internal.Thing;
import com.google.firebase.appindexing.internal.zzm;
import com.google.firebase.appindexing.internal.zzs;
import java.util.Arrays;

/* loaded from: classes2.dex */
public abstract class IndexableBuilder<T extends IndexableBuilder<?>> {
    private Thing.zza ic;
    private String zzD;
    private final String zzUm;
    private final Bundle zzaiD;

    /* JADX INFO: Access modifiers changed from: protected */
    public IndexableBuilder(String str) {
        zzac.zzC(str);
        zzac.zzdc(str);
        this.zzaiD = new Bundle();
        this.zzUm = str;
    }

    private T zza(String str, Thing... thingArr) {
        zzac.zzC(str);
        zzac.zzC(thingArr);
        if (thingArr.length > 0) {
            int i = 0;
            for (int i2 = 0; i2 < thingArr.length; i2++) {
                thingArr[i] = thingArr[i2];
                if (thingArr[i2] == null) {
                    StringBuilder sb = new StringBuilder(58);
                    sb.append("Thing at ");
                    sb.append(i2);
                    sb.append(" is null and is ignored by put method.");
                    zzm.zzlj(sb.toString());
                } else {
                    i++;
                }
            }
            if (i > 0) {
                this.zzaiD.putParcelableArray(str, (Parcelable[]) zze((Thing[]) Arrays.copyOfRange(thingArr, 0, i)));
            }
        } else {
            zzm.zzlj("Thing array is empty and is ignored by put method.");
        }
        return zzadz();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private T zzadz() {
        return (T) this;
    }

    private static long[] zzb(long[] jArr) {
        if (jArr.length < 100) {
            return jArr;
        }
        zzm.zzlj("Input Array of elements is too big, cutting off.");
        return Arrays.copyOf(jArr, 100);
    }

    private static <S> S[] zze(S[] sArr) {
        if (sArr.length < 100) {
            return sArr;
        }
        zzm.zzlj("Input Array of elements is too big, cutting off.");
        return (S[]) Arrays.copyOf(sArr, 100);
    }

    public final Indexable build() {
        Bundle bundle = new Bundle(this.zzaiD);
        Thing.zza zzaVar = this.ic;
        if (zzaVar == null) {
            zzaVar = Indexable.Metadata.hY;
        }
        return new Thing(bundle, zzaVar, this.zzD, this.zzUm);
    }

    public T put(String str, long... jArr) {
        zzac.zzC(str);
        zzac.zzC(jArr);
        if (jArr.length > 0) {
            this.zzaiD.putLongArray(str, zzb(jArr));
        } else {
            zzm.zzlj("Long array is empty and is ignored by put method.");
        }
        return zzadz();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public <S extends IndexableBuilder> T put(String str, S... sArr) {
        zzac.zzC(str);
        zzac.zzC(sArr);
        if (sArr.length > 0) {
            int length = sArr.length;
            Thing[] thingArr = new Thing[length];
            for (int i = 0; i < sArr.length; i++) {
                if (sArr[i] == null) {
                    StringBuilder sb = new StringBuilder(60);
                    sb.append("Builder at ");
                    sb.append(i);
                    sb.append(" is null and is ignored by put method.");
                    zzm.zzlj(sb.toString());
                } else {
                    thingArr[i] = (Thing) sArr[i].build();
                }
            }
            if (length > 0) {
                zza(str, thingArr);
            }
        } else {
            zzm.zzlj("Builder array is empty and is ignored by put method.");
        }
        return zzadz();
    }

    public T put(String str, String... strArr) {
        zzac.zzC(str);
        zzac.zzC(strArr);
        if (strArr.length > 0) {
            int i = 0;
            for (int i2 = 0; i2 < Math.min(strArr.length, 100); i2++) {
                strArr[i] = strArr[i2];
                if (strArr[i2] == null) {
                    StringBuilder sb = new StringBuilder(59);
                    sb.append("String at ");
                    sb.append(i2);
                    sb.append(" is null and is ignored by put method.");
                    zzm.zzlj(sb.toString());
                } else {
                    if (strArr[i].length() > 20000) {
                        StringBuilder sb2 = new StringBuilder(53);
                        sb2.append("String at ");
                        sb2.append(i2);
                        sb2.append(" is too long, truncating string.");
                        zzm.zzlj(sb2.toString());
                        strArr[i] = zzs.zzJ(strArr[i], 20000);
                    }
                    i++;
                }
            }
            if (i > 0) {
                this.zzaiD.putStringArray(str, (String[]) zze((String[]) Arrays.copyOfRange(strArr, 0, i)));
            }
        } else {
            zzm.zzlj("String array is empty and is ignored by put method.");
        }
        return zzadz();
    }

    public final T setDescription(String str) {
        zzac.zzC(str);
        return put("description", str);
    }

    public final T setImage(String str) {
        zzac.zzC(str);
        return put("image", str);
    }

    public T setMetadata(Indexable.Metadata.Builder builder) {
        zzac.zza(this.ic == null, "setMetadata may only be called once");
        zzac.zzC(builder);
        this.ic = builder.zzady();
        return zzadz();
    }

    public final T setName(String str) {
        zzac.zzC(str);
        return put("name", str);
    }

    public final T setUrl(String str) {
        zzac.zzC(str);
        this.zzD = str;
        return zzadz();
    }
}
