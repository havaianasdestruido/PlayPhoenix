package com.google.android.libraries.performance.primes.hprof.collect;

import android.support.v4.util.SparseArrayCompat;
import com.google.android.libraries.stitch.util.Preconditions;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class TrieMap<E> {
    private final Edge<E> head = new Edge<>();

    /* loaded from: classes.dex */
    private static final class Edge<E> {
        private SparseArrayCompat<Edge<E>> edges;
        private E value;

        private Edge() {
        }
    }

    public E putIfAbsent(String key, E value) {
        Preconditions.checkArgument(key.length() > 0);
        Preconditions.checkNotNull(value);
        byte[] bytes = key.getBytes(Charset.defaultCharset());
        Edge<E> edge = this.head;
        for (byte b : bytes) {
            if (((Edge) edge).edges == null) {
                ((Edge) edge).edges = new SparseArrayCompat();
            }
            Edge<E> edge2 = (Edge) ((Edge) edge).edges.get(b);
            if (edge2 == null) {
                edge2 = new Edge<>();
                ((Edge) edge).edges.put(b, edge2);
            }
            edge = edge2;
        }
        if (((Edge) edge).value != null) {
            return (E) ((Edge) edge).value;
        }
        ((Edge) edge).value = value;
        return null;
    }

    public E get(ByteBuffer buffer, int position, int length) {
        Edge<E> edge = this.head;
        int i = length + position;
        while (position < i) {
            byte b = buffer.get(position);
            if (((Edge) edge).edges != null && (edge = (Edge) ((Edge) edge).edges.get(b)) != null) {
                position++;
            } else {
                return null;
            }
        }
        return (E) ((Edge) edge).value;
    }
}
