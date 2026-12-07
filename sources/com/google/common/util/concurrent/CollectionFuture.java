package com.google.common.util.concurrent;

import com.google.common.base.Optional;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.google.common.util.concurrent.AggregateFuture;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
abstract class CollectionFuture<V, C> extends AggregateFuture<V, C> {
    private List<Optional<V>> values;

    abstract C combine(List<Optional<V>> values);

    CollectionFuture(ImmutableCollection<? extends ListenableFuture<? extends V>> futures, boolean allMustSucceed) {
        super(futures, allMustSucceed, true);
        List<Optional<V>> newArrayListWithCapacity;
        if (futures.isEmpty()) {
            newArrayListWithCapacity = ImmutableList.of();
        } else {
            newArrayListWithCapacity = Lists.newArrayListWithCapacity(futures.size());
        }
        this.values = newArrayListWithCapacity;
        for (int i = 0; i < futures.size(); i++) {
            this.values.add(null);
        }
    }

    @Override // com.google.common.util.concurrent.AggregateFuture
    final void collectOneValue(int index, V returnValue) {
        List<Optional<V>> list = this.values;
        if (list != null) {
            list.set(index, Optional.fromNullable(returnValue));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.util.concurrent.AggregateFuture
    final void handleAllCompleted() {
        List<Optional<V>> list = this.values;
        if (list != null) {
            set(combine(list));
        }
    }

    @Override // com.google.common.util.concurrent.AggregateFuture
    public void releaseResources(AggregateFuture.ReleaseResourcesReason reason) {
        super.releaseResources(reason);
        this.values = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class ListFuture<V> extends CollectionFuture<V, List<V>> {
        /* JADX INFO: Access modifiers changed from: package-private */
        public ListFuture(ImmutableCollection<? extends ListenableFuture<? extends V>> futures, boolean allMustSucceed) {
            super(futures, allMustSucceed);
            init();
        }

        @Override // com.google.common.util.concurrent.CollectionFuture
        public List<V> combine(List<Optional<V>> values) {
            ArrayList newArrayListWithCapacity = Lists.newArrayListWithCapacity(values.size());
            Iterator<Optional<V>> it = values.iterator();
            while (it.hasNext()) {
                Optional<V> next = it.next();
                newArrayListWithCapacity.add(next != null ? next.orNull() : null);
            }
            return Collections.unmodifiableList(newArrayListWithCapacity);
        }
    }
}
