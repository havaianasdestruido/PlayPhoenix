package com.google.android.libraries.performance.primes.hprof;

import com.google.android.libraries.performance.primes.hprof.collect.IntObjectMap;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

/* loaded from: classes.dex */
public final class HprofTraverser {

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface BfsCallback {
        void edgeExplored(HprofObject parent, HprofObject child);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void addShortestPathParent(ParseContext parseContext, ParseResult parseResult) {
        bfs(parseContext, parseResult.getClassInstances(), parseResult.getClasses(), getRootsQueue(parseResult.getRoots()), new BfsCallback() { // from class: com.google.android.libraries.performance.primes.hprof.HprofTraverser.1
            @Override // com.google.android.libraries.performance.primes.hprof.HprofTraverser.BfsCallback
            public void edgeExplored(HprofObject parent, HprofObject child) {
                if (child.parent == null && !HprofObject.isRoot(child) && !HprofObject.isRef(child)) {
                    child.parent = parent;
                }
            }
        });
    }

    private static void bfs(ParseContext parseContext, IntObjectMap<HprofObject> instances, IntObjectMap<HprofClass> classes, Deque<HprofObject> queue, BfsCallback bfsCallback) {
        while (!queue.isEmpty()) {
            HprofObject removeFirst = queue.removeFirst();
            int childCount = removeFirst.getChildCount(parseContext);
            for (int i = 0; i < childCount; i++) {
                int childValue = removeFirst.getChildValue(parseContext, i);
                HprofClass hprofClass = (HprofClass) instances.get(childValue);
                if (hprofClass == null) {
                    hprofClass = classes.get(childValue);
                }
                if (hprofClass != null) {
                    if (!hprofClass.visited && !HprofObject.isRoot(hprofClass) && !HprofObject.isRef(hprofClass)) {
                        queue.addLast(hprofClass);
                    }
                    hprofClass.visited = true;
                    bfsCallback.edgeExplored(removeFirst, hprofClass);
                }
            }
        }
    }

    private static Deque<HprofObject> getRootsQueue(List<HprofObject> roots) {
        ArrayDeque arrayDeque = new ArrayDeque();
        for (HprofObject hprofObject : roots) {
            if (!HprofObject.isRef(hprofObject)) {
                arrayDeque.addLast(hprofObject);
            }
        }
        return arrayDeque;
    }
}
