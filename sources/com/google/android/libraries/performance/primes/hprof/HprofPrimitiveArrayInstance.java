package com.google.android.libraries.performance.primes.hprof;

/* loaded from: classes.dex */
public final class HprofPrimitiveArrayInstance extends HprofObject {
    /* JADX INFO: Access modifiers changed from: protected */
    public HprofPrimitiveArrayInstance(int position) {
        super(position);
    }

    public int getType(ParseContext parseContext) {
        return parseContext.readByte(this.position + parseContext.getIdSize() + 4 + 4);
    }

    @Override // com.google.android.libraries.performance.primes.hprof.HprofObject
    public int getChildCount(ParseContext parseContext) {
        return parseContext.readInt(this.position + parseContext.getIdSize() + 4);
    }

    @Override // com.google.android.libraries.performance.primes.hprof.HprofObject
    public int getChildValue(ParseContext parseContext, int index) {
        return 0;
    }

    @Override // com.google.android.libraries.performance.primes.hprof.HprofObject
    public String getChildName(ParseContext parseContext, int index) {
        return "";
    }

    @Override // com.google.android.libraries.performance.primes.hprof.HprofObject
    public String buildLeakSegment(ParseContext parseContext, int fieldIndex) {
        return "";
    }

    @Override // com.google.android.libraries.performance.primes.hprof.HprofObject
    public int computeShallowSize(ParseContext parseContext) {
        return parseContext.getTypeSize(getType(parseContext)) * getChildCount(parseContext);
    }
}
