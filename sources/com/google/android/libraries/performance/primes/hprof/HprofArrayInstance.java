package com.google.android.libraries.performance.primes.hprof;

import com.google.android.libraries.stitch.util.Preconditions;

/* loaded from: classes.dex */
public final class HprofArrayInstance extends HprofObject {
    public final HprofClass clazz;

    /* JADX INFO: Access modifiers changed from: package-private */
    public HprofArrayInstance(int position, HprofClass clazz) {
        super(position);
        this.clazz = clazz;
    }

    @Override // com.google.android.libraries.performance.primes.hprof.HprofObject
    public int getChildCount(ParseContext parseContext) {
        return parseContext.getBuffer().getInt(this.position + parseContext.getIdSize() + 4);
    }

    @Override // com.google.android.libraries.performance.primes.hprof.HprofObject
    public int getChildValue(ParseContext parseContext, int index) {
        Preconditions.checkElementIndex(index, getChildCount(parseContext));
        return parseContext.readId(this.position + parseContext.getIdSize() + 4 + 4 + parseContext.getIdSize() + (index * parseContext.getIdSize()));
    }

    @Override // com.google.android.libraries.performance.primes.hprof.HprofObject
    public String getChildName(ParseContext parseContext, int index) {
        Preconditions.checkElementIndex(index, getChildCount(parseContext));
        StringBuilder sb = new StringBuilder(13);
        sb.append("[");
        sb.append(index);
        sb.append("]");
        return sb.toString();
    }

    @Override // com.google.android.libraries.performance.primes.hprof.HprofObject
    public String buildLeakSegment(ParseContext parseContext, int fieldIndex) {
        int childCount = getChildCount(parseContext);
        StringBuilder sb = new StringBuilder(31);
        sb.append("Object[");
        sb.append(fieldIndex);
        sb.append("/");
        sb.append(childCount);
        sb.append("]");
        return sb.toString();
    }

    @Override // com.google.android.libraries.performance.primes.hprof.HprofObject
    public int computeShallowSize(ParseContext parseContext) {
        return parseContext.getIdSize() * getChildCount(parseContext);
    }
}
