package com.google.android.libraries.performance.primes.hprof;

import com.google.android.libraries.performance.primes.hprof.collect.IntObjectMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class ParseResult {
    private final IntObjectMap<HprofObject> classInstances;
    private final IntObjectMap<HprofClass> classes;
    private final Map<String, List<HprofObject>> instancesFound;
    private final List<HprofObject> roots;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ParseResult(IntObjectMap<HprofClass> classes, IntObjectMap<HprofObject> classInstances, List<HprofObject> roots, Map<String, List<HprofObject>> instancesFound) {
        this.classes = classes;
        this.classInstances = classInstances;
        this.roots = roots;
        this.instancesFound = instancesFound;
    }

    public IntObjectMap<HprofClass> getClasses() {
        return this.classes;
    }

    public IntObjectMap<HprofObject> getClassInstances() {
        return this.classInstances;
    }

    public List<HprofObject> getRoots() {
        return this.roots;
    }

    public Map<String, List<HprofObject>> getInstancesFound() {
        return this.instancesFound;
    }
}
