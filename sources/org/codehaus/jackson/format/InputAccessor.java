package org.codehaus.jackson.format;

import java.io.IOException;

/* loaded from: classes2.dex */
public interface InputAccessor {
    boolean hasMoreBytes() throws IOException;

    byte nextByte() throws IOException;
}
