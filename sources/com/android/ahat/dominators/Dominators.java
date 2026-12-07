package com.android.ahat.dominators;

import com.android.ahat.progress.NullProgress;
import com.android.ahat.progress.Progress;
import java.util.ArrayDeque;
import java.util.Arrays;

/* loaded from: classes.dex */
public class Dominators<Node> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final Graph<Node> graph;
    private Progress progress = new NullProgress();
    private long numNodes = 0;

    /* loaded from: classes.dex */
    public interface Graph<Node> {
        Object getDominatorsComputationState(Node node);

        Iterable<? extends Node> getReferencesForDominators(Node node);

        void setDominator(Node node, Node dominator);

        void setDominatorsComputationState(Node node, Object state);
    }

    public Dominators(Graph graph) {
        this.graph = graph;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class NodeS {
        public long depth;
        public NodeS domS;
        public NodeSet dominated;
        public long id;
        public IdSet inRefIds;
        public long maxReachableId;
        public Object node;
        public NodeS oldDomS;
        public NodeSet revisit;

        private NodeS() {
            this.inRefIds = new IdSet();
            this.dominated = new NodeSet();
            this.revisit = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class IdSet {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private long[] ids;
        private int size;

        private IdSet() {
            this.size = 0;
            this.ids = new long[4];
        }

        public void add(long id) {
            int i = this.size;
            long[] jArr = this.ids;
            if (i == jArr.length) {
                this.ids = Arrays.copyOf(jArr, i * 2);
            }
            long[] jArr2 = this.ids;
            int i2 = this.size;
            this.size = i2 + 1;
            jArr2[i2] = id;
        }

        public long last() {
            return this.ids[this.size - 1];
        }

        public boolean hasIdInRange(long low, long high) {
            for (int i = 0; i < this.size; i++) {
                long[] jArr = this.ids;
                if (low <= jArr[i] && jArr[i] <= high) {
                    return true;
                }
            }
            return false;
        }
    }

    /* loaded from: classes.dex */
    private static class NodeSet {
        public NodeS[] nodes;
        public int size;

        private NodeSet() {
            this.size = 0;
            this.nodes = new NodeS[4];
        }

        public void add(NodeS nodeS) {
            int i = this.size;
            NodeS[] nodeSArr = this.nodes;
            if (i == nodeSArr.length) {
                this.nodes = (NodeS[]) Arrays.copyOf(nodeSArr, i * 2);
            }
            NodeS[] nodeSArr2 = this.nodes;
            int i2 = this.size;
            this.size = i2 + 1;
            nodeSArr2[i2] = nodeS;
        }

        public void remove(NodeS nodeS) {
            for (int i = 0; i < this.size; i++) {
                if (this.nodes[i] == nodeS) {
                    remove(i);
                    return;
                }
            }
        }

        public void remove(int index) {
            NodeS[] nodeSArr = this.nodes;
            int i = this.size - 1;
            this.size = i;
            nodeSArr[index] = nodeSArr[i];
            nodeSArr[i] = null;
        }
    }

    /* loaded from: classes.dex */
    private static class Link<Node> {
        public final Node dst;
        public final NodeS srcS;

        public Link(NodeS srcS, Node dst) {
            this.srcS = srcS;
            this.dst = dst;
        }

        public Link(NodeS srcS) {
            this.srcS = srcS;
            this.dst = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void computeDominators(Node root) {
        ArrayDeque arrayDeque = new ArrayDeque();
        Object anonymousClass1 = null;
        NodeS nodeS = new NodeS();
        nodeS.node = root;
        long j = 0;
        nodeS.id = 0L;
        nodeS.depth = 0L;
        this.graph.setDominatorsComputationState(root, nodeS);
        ArrayDeque arrayDeque2 = new ArrayDeque();
        arrayDeque2.push(new Link(nodeS));
        for (Node node : this.graph.getReferencesForDominators(root)) {
            arrayDeque2.push(new Link(nodeS, node));
        }
        this.progress.start("Initializing dominators", this.numNodes);
        long j2 = 1;
        long j3 = 1;
        while (!arrayDeque2.isEmpty()) {
            Link link = (Link) arrayDeque2.pop();
            if (link.dst == null) {
                link.srcS.maxReachableId = j3 - j2;
                this.progress.advance();
            } else {
                NodeS nodeS2 = (NodeS) this.graph.getDominatorsComputationState((Node) link.dst);
                if (nodeS2 == null) {
                    NodeS nodeS3 = new NodeS();
                    this.graph.setDominatorsComputationState((Node) link.dst, nodeS3);
                    nodeS3.node = link.dst;
                    long j4 = j3 + j2;
                    nodeS3.id = j3;
                    long j5 = j;
                    nodeS3.inRefIds.add(link.srcS.id);
                    nodeS3.domS = link.srcS;
                    nodeS3.domS.dominated.add(nodeS3);
                    nodeS3.oldDomS = link.srcS;
                    nodeS3.depth = link.srcS.depth + j2;
                    arrayDeque2.push(new Link(nodeS3));
                    for (Node node2 : this.graph.getReferencesForDominators((Node) link.dst)) {
                        arrayDeque2.push(new Link(nodeS3, node2));
                    }
                    j3 = j4;
                    j = j5;
                } else {
                    long j6 = j;
                    if (nodeS2.inRefIds.size == 1) {
                        j6 = nodeS2.oldDomS.depth + j6;
                    }
                    long last = nodeS2.inRefIds.last();
                    nodeS2.inRefIds.add(link.srcS.id);
                    NodeS nodeS4 = link.srcS;
                    while (nodeS4.id > last) {
                        nodeS4 = nodeS4.domS;
                    }
                    long j7 = nodeS4.id;
                    if (nodeS2.domS.id > j7) {
                        if (nodeS2.domS == nodeS2.oldDomS) {
                            if (nodeS2.oldDomS.revisit == null) {
                                nodeS2.oldDomS.revisit = new NodeSet();
                                arrayDeque.add(nodeS2.oldDomS);
                            }
                            nodeS2.oldDomS.revisit.add(nodeS2);
                        }
                        nodeS2.domS.dominated.remove(nodeS2);
                        do {
                            nodeS2.domS = nodeS2.domS.domS;
                        } while (nodeS2.domS.id > j7);
                        nodeS2.domS.dominated.add(nodeS2);
                    }
                    j = j6;
                }
            }
            anonymousClass1 = null;
            j2 = 1;
        }
        this.progress.done();
        this.progress.start("Resolving dominators", j);
        while (true) {
            if (arrayDeque.isEmpty()) {
                break;
            }
            NodeS nodeS5 = (NodeS) arrayDeque.poll();
            NodeSet nodeSet = nodeS5.revisit;
            nodeS5.revisit = null;
            int i = 0;
            while (i < nodeS5.dominated.size) {
                NodeS nodeS6 = nodeS5.dominated.nodes[i];
                int i2 = 0;
                while (true) {
                    if (i2 < nodeSet.size) {
                        NodeS nodeS7 = nodeSet.nodes[i2];
                        if (!isReachableAscending(nodeS7, nodeS6)) {
                            i2++;
                        } else {
                            if (nodeS6.domS == nodeS6.oldDomS) {
                                if (nodeS6.oldDomS.revisit == null) {
                                    nodeS6.oldDomS.revisit = new NodeSet();
                                    arrayDeque.add(nodeS6.oldDomS);
                                }
                                nodeS6.oldDomS.revisit.add(nodeS6);
                            }
                            nodeS5.dominated.remove(i);
                            nodeS6.domS = nodeS7.domS;
                            nodeS6.domS.dominated.add(nodeS6);
                            i--;
                            break;
                        }
                    } else {
                        break;
                    }
                }
                i++;
            }
            for (int i3 = 0; i3 < nodeSet.size; i3++) {
                NodeS nodeS8 = nodeSet.nodes[i3];
                nodeS8.oldDomS = nodeS5.oldDomS;
                if (nodeS8.oldDomS != nodeS8.domS) {
                    if (nodeS8.oldDomS.revisit == null) {
                        nodeS8.oldDomS.revisit = new NodeSet();
                        arrayDeque.add(nodeS8.oldDomS);
                    }
                    nodeS8.oldDomS.revisit.add(nodeS8);
                }
            }
            this.progress.advance((nodeS5.depth - nodeS5.oldDomS.depth) * nodeSet.size);
        }
        this.progress.done();
        arrayDeque.add(nodeS);
        while (!arrayDeque.isEmpty()) {
            NodeS nodeS9 = (NodeS) arrayDeque.poll();
            this.graph.setDominatorsComputationState((Node) nodeS9.node, null);
            for (int i4 = 0; i4 < nodeS9.dominated.size; i4++) {
                NodeS nodeS10 = nodeS9.dominated.nodes[i4];
                this.graph.setDominator((Node) nodeS10.node, (Node) nodeS9.node);
                arrayDeque.add(nodeS10);
            }
        }
    }

    private static boolean isReachableAscending(NodeS srcS, NodeS dstS) {
        if (dstS.id < srcS.id) {
            return dstS.inRefIds.hasIdInRange(srcS.id, srcS.maxReachableId);
        }
        return dstS.id <= srcS.maxReachableId;
    }
}
