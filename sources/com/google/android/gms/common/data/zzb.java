package com.google.android.gms.common.data;

import com.google.android.gms.common.internal.zzac;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public class zzb<T> implements Iterator<T> {
    protected final DataBuffer<T> zzaPE;
    protected int zzaPF = -1;

    public zzb(DataBuffer<T> dataBuffer) {
        this.zzaPE = (DataBuffer) zzac.zzC(dataBuffer);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.zzaPF < this.zzaPE.getCount() - 1;
    }

    @Override // java.util.Iterator
    public T next() {
        if (hasNext()) {
            DataBuffer<T> dataBuffer = this.zzaPE;
            int i = this.zzaPF + 1;
            this.zzaPF = i;
            return dataBuffer.get(i);
        }
        int i2 = this.zzaPF;
        StringBuilder sb = new StringBuilder(46);
        sb.append("Cannot advance the iterator beyond ");
        sb.append(i2);
        throw new NoSuchElementException(sb.toString());
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Cannot remove elements from a DataBufferIterator");
    }
}
