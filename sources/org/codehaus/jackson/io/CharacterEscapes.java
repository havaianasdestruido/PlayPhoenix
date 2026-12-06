package org.codehaus.jackson.io;

import org.codehaus.jackson.SerializableString;

/* loaded from: classes2.dex */
public abstract class CharacterEscapes {
    public abstract int[] getEscapeCodesForAscii();

    public abstract SerializableString getEscapeSequence(int i);
}
