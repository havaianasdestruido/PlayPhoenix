package org.codehaus.jackson;

/* loaded from: classes2.dex */
public abstract class JsonStreamContext {
    protected int _index;
    protected int _type;

    public final boolean inArray() {
        return this._type == 1;
    }

    public final boolean inRoot() {
        return this._type == 0;
    }

    public final boolean inObject() {
        return this._type == 2;
    }

    public final String getTypeDesc() {
        int i = this._type;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return "OBJECT";
                }
                return "?";
            }
            return "ARRAY";
        }
        return "ROOT";
    }

    public final int getEntryCount() {
        return this._index + 1;
    }

    public final int getCurrentIndex() {
        int i = this._index;
        if (i < 0) {
            return 0;
        }
        return i;
    }
}
