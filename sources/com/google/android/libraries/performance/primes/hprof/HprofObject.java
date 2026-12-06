package com.google.android.libraries.performance.primes.hprof;

import com.android.ahat.dominators.DominatorsComputation;
import com.google.android.libraries.stitch.util.Preconditions;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class HprofObject implements DominatorsComputation.Node {
    int flags;
    String heapName;
    HprofObject immediateDominator;
    Object intermediateDominatorsComputationState;
    HprofObject parent;
    protected int position;
    int rootTag;
    Set<HprofObject> parents = new HashSet();
    boolean visited = false;
    int retainedHeapSize = -1;
    final List<HprofObject> immediatelyDominated = new ArrayList();

    public abstract String buildLeakSegment(ParseContext parseContext, int fieldIndex);

    public abstract int computeShallowSize(ParseContext parseContext);

    public abstract int getChildCount(ParseContext parseContext);

    public abstract String getChildName(ParseContext parseContext, int index);

    public abstract int getChildValue(ParseContext parseContext, int index);

    public static boolean isRef(HprofObject object) {
        return (object instanceof HprofClassInstance) && (((HprofClassInstance) object).clazz.flags & 2) != 0;
    }

    public static boolean isRoot(HprofObject object) {
        return (object.flags & 1) != 0;
    }

    public static void computeRetainedSizes(HprofObject object, ParseContext parseContext) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(object);
        while (!arrayDeque.isEmpty()) {
            HprofObject hprofObject = (HprofObject) arrayDeque.pop();
            if (hprofObject.isSizeInitialized()) {
                hprofObject.retainedHeapSize = hprofObject.computeShallowSize(parseContext);
                arrayDeque.push(hprofObject);
                for (HprofObject hprofObject2 : hprofObject.immediatelyDominated) {
                    arrayDeque.push(hprofObject2);
                }
            } else {
                for (HprofObject hprofObject3 : hprofObject.immediatelyDominated) {
                    hprofObject.retainedHeapSize += hprofObject3.retainedHeapSize;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public HprofObject(int position) {
        this.position = position;
    }

    public int getId(ParseContext parseContext) {
        return parseContext.readId(this.position);
    }

    public int getChildValue(ParseContext parseContext, String childName) {
        Preconditions.checkNotNull(childName);
        int childCount = getChildCount(parseContext);
        for (int i = 0; i < childCount; i++) {
            if (childName.equals(getChildName(parseContext, i))) {
                return getChildValue(parseContext, i);
            }
        }
        return 0;
    }

    public int findChildIndex(ParseContext parseContext, int valueId) {
        int childCount = getChildCount(parseContext);
        for (int i = 0; i < childCount; i++) {
            if (valueId == getChildValue(parseContext, i)) {
                return i;
            }
        }
        return -1;
    }

    @Override // com.android.ahat.dominators.DominatorsComputation.Node
    public void setDominatorsComputationState(Object state) {
        this.intermediateDominatorsComputationState = state;
    }

    @Override // com.android.ahat.dominators.DominatorsComputation.Node
    public Object getDominatorsComputationState() {
        return this.intermediateDominatorsComputationState;
    }

    @Override // com.android.ahat.dominators.DominatorsComputation.Node
    public void setDominator(DominatorsComputation.Node dominator) {
        HprofObject hprofObject = (HprofObject) dominator;
        this.immediateDominator = hprofObject;
        hprofObject.immediatelyDominated.add(this);
    }

    @Override // com.android.ahat.dominators.DominatorsComputation.Node
    public Iterable<? extends DominatorsComputation.Node> getReferencesForDominators() {
        return Collections.emptyList();
    }

    private boolean isSizeInitialized() {
        return this.retainedHeapSize == -1;
    }
}
