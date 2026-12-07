package com.google.common.collect;

import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Queue;

/* JADX INFO: compiled from: EvictingQueue.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
public final class g4<E> extends m5<E> implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f82602c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Queue<E> f82603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @com.google.common.annotations.e
    final int f82604b;

    private g4(int maxSize) {
        com.google.common.base.j0.k(maxSize >= 0, "maxSize (%s) must >= 0", maxSize);
        this.f82603a = new ArrayDeque(maxSize);
        this.f82604b = maxSize;
    }

    public static <E> g4<E> f5(int maxSize) {
        return new g4<>(maxSize);
    }

    @Override // com.google.common.collect.m5, com.google.common.collect.u4, com.google.common.collect.l5
    /* JADX INFO: renamed from: O4 */
    protected Object b5() {
        return this.f82603a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.m5, com.google.common.collect.u4
    /* JADX INFO: renamed from: P4 */
    public Collection b5() {
        return this.f82603a;
    }

    @Override // com.google.common.collect.u4, java.util.Collection, java.util.Set
    @y5.a
    public boolean add(E e10) {
        e10.getClass();
        if (this.f82604b == 0) {
            return true;
        }
        if (size() == this.f82604b) {
            this.f82603a.remove();
        }
        this.f82603a.add(e10);
        return true;
    }

    @Override // com.google.common.collect.u4, java.util.Collection, java.util.Set
    @y5.a
    public boolean addAll(Collection<? extends E> collection) {
        int size = collection.size();
        if (size < this.f82604b) {
            return o7.a(this, collection.iterator());
        }
        clear();
        return n7.a(this, n7.N(collection, size - this.f82604b));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.m5
    /* JADX INFO: renamed from: b5 */
    public Queue<E> P4() {
        return this.f82603a;
    }

    @Override // com.google.common.collect.m5, java.util.Queue
    @y5.a
    public boolean offer(E e10) {
        add(e10);
        return true;
    }

    public int remainingCapacity() {
        return this.f82604b - size();
    }

    @Override // com.google.common.collect.u4, java.util.Collection, java.util.Set
    @com.google.common.annotations.d
    public Object[] toArray() {
        return super.toArray();
    }
}