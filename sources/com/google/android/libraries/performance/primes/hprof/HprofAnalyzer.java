package com.google.android.libraries.performance.primes.hprof;

import com.android.ahat.dominators.Dominators;
import com.google.android.libraries.performance.primes.leak.LeakInfo;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class HprofAnalyzer {
    static final List<String> NON_LEAK_CONTAINER = Collections.unmodifiableList(Arrays.asList("boolean", "boolean[]", "boolean[][]", "byte", "byte[]", "byte[][]", "byte[][][]", "char", "char[]", "char[][]", "short", "short[]", "short[][]", "int", "int[]", "int[][]", "int[][][]", "long", "long[]", "long[][]", "float", "float[]", "float[][]", "double", "double[]", "double[][]", "java.lang.Class", "java.lang.Class[]", "java.lang.Class[][]", "java.lang.Byte", "java.lang.Byte[]", "java.lang.Character", "java.lang.Character[]", "java.lang.Boolean", "java.lang.Boolean[]", "java.lang.Short", "java.lang.Short[]", "java.lang.Integer", "java.lang.Integer[]", "java.lang.Long", "java.lang.Long[]", "java.lang.Float", "java.lang.Float[]", "java.lang.Double", "java.lang.Double[]", "java.lang.String", "java.lang.String[]", "java.lang.String[][]", "java.lang.String[][][]"));
    static final List<Integer> NON_LEAK_ROOT_TAGS = Collections.unmodifiableList(Arrays.asList(139, 138, 137, 255, 144));
    private final File hprofFile;
    private final boolean quantifyLeakSizeEnabled;

    public HprofAnalyzer(File hprofFile, boolean quantifyLeakSizeEnabled) {
        this.hprofFile = hprofFile;
        this.quantifyLeakSizeEnabled = quantifyLeakSizeEnabled;
    }

    public List<LeakInfo> checkTrackedObjectsForLeak(String refClassName) throws IOException {
        ParseContext prepareContext = ParseContext.prepareContext(this.hprofFile);
        ParseResult parseBuffer = HprofParser.parseBuffer(prepareContext, NON_LEAK_ROOT_TAGS, getInstancesToExclude(), Collections.singleton(refClassName));
        List<HprofObject> list = parseBuffer.getInstancesFound().get(refClassName);
        if (list == null) {
            return Collections.emptyList();
        }
        return extractLeaks(prepareContext, parseBuffer, getCandidates(prepareContext, parseBuffer, list));
    }

    private List<HprofObject> getCandidates(ParseContext parseContext, ParseResult result, List<HprofObject> refInstances) {
        String str;
        ArrayList arrayList = new ArrayList();
        for (HprofObject hprofObject : refInstances) {
            HprofObject hprofObject2 = result.getClassInstances().get(hprofObject.getChildValue(parseContext, "referent"));
            if (hprofObject2 != null) {
                if (hprofObject2 instanceof HprofClassInstance) {
                    str = ((HprofClassInstance) hprofObject2).clazz.getClassName(parseContext);
                } else if (!(hprofObject2 instanceof HprofArrayInstance)) {
                    str = "";
                } else {
                    str = ((HprofArrayInstance) hprofObject2).clazz.getClassName(parseContext);
                }
                if (!NON_LEAK_CONTAINER.contains(str)) {
                    arrayList.add(hprofObject2);
                }
            }
        }
        return arrayList;
    }

    private List<LeakInfo> extractLeaks(ParseContext parseContext, ParseResult result, List<HprofObject> candidates) {
        if (candidates.isEmpty()) {
            return Collections.emptyList();
        }
        if (this.quantifyLeakSizeEnabled) {
            new Dominators(HprofGraph.newInstance(parseContext, result)).computeDominators(new SuperRoot(result.getRoots()));
        }
        HprofTraverser.addShortestPathParent(parseContext, result);
        ArrayList arrayList = new ArrayList();
        for (HprofObject hprofObject : candidates) {
            if (hprofObject.parent != null && (hprofObject instanceof HprofClassInstance)) {
                String buildLeakPath = buildLeakPath(parseContext, hprofObject);
                int i = 0;
                if (this.quantifyLeakSizeEnabled) {
                    HprofObject.computeRetainedSizes(hprofObject, parseContext);
                    i = hprofObject.retainedHeapSize;
                }
                arrayList.add(LeakInfo.newInstance(buildLeakPath, i));
            }
        }
        return arrayList;
    }

    private String buildLeakPath(ParseContext parseContext, HprofObject object) {
        StringBuilder sb = new StringBuilder();
        sb.append(object.buildLeakSegment(parseContext, -1));
        while (object.parent != null) {
            sb.append('\n');
            sb.append(object.parent.buildLeakSegment(parseContext, object.parent.findChildIndex(parseContext, object.getId(parseContext))));
            object = object.parent;
        }
        return sb.toString();
    }

    private List<String> getInstancesToExclude() {
        return this.quantifyLeakSizeEnabled ? Collections.emptyList() : NON_LEAK_CONTAINER;
    }
}
