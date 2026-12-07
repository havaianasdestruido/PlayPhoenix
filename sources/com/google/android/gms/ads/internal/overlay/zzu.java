package com.google.android.gms.ads.internal.overlay;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import java.io.IOException;

import android.app.Activity;
import android.widget.RelativeLayout;
import com.google.android.gms.internal.zzlz;
import com.google.android.gms.internal.zzqr;

@zzlz
/* loaded from: classes.dex */
public class zzu implements zzn {
    @Override // com.google.android.gms.ads.internal.overlay.zzn
    public zzm zza(Activity activity, zzqr zzqrVar, RelativeLayout relativeLayout) {
        return new zzt();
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
