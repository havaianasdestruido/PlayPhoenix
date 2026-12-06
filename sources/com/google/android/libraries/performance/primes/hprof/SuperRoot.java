package com.google.android.libraries.performance.primes.hprof;

import com.android.ahat.dominators.DominatorsComputation;
import java.util.List;

/* loaded from: classes.dex */
public final class SuperRoot extends HprofObject {
    private final List<HprofObject> roots;

    /* JADX INFO: Access modifiers changed from: protected */
    public SuperRoot(List<HprofObject> roots) {
        super(0);
        this.roots = roots;
    }

    @Override // com.google.android.libraries.performance.primes.hprof.HprofObject
    public int getChildCount(ParseContext parseContext) {
        return -1;
    }

    @Override // com.google.android.libraries.performance.primes.hprof.HprofObject
    public int getChildValue(ParseContext parseContext, int index) {
        return -1;
    }

    @Override // com.google.android.libraries.performance.primes.hprof.HprofObject, com.android.ahat.dominators.DominatorsComputation.Node
    public Iterable<? extends DominatorsComputation.Node> getReferencesForDominators() {
        return this.roots;
    }

    @Override // com.google.android.libraries.performance.primes.hprof.HprofObject
    public String getChildName(ParseContext parseContext, int index) {
        return null;
    }

    @Override // com.google.android.libraries.performance.primes.hprof.HprofObject
    public String buildLeakSegment(ParseContext parseContext, int fieldIndex) {
        return null;
    }

    @Override // com.google.android.libraries.performance.primes.hprof.HprofObject
    public int computeShallowSize(ParseContext parseContext) {
        return 0;
    }
}
