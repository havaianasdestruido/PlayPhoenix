package com.google.common.hash;

import java.nio.charset.Charset;

/* loaded from: classes.dex */
public interface HashFunction {
    HashCode hashString(CharSequence charSequence, Charset charset);
}
