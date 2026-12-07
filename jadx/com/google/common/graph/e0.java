package com.google.common.graph;

import com.google.common.collect.mb;
import com.google.common.collect.o7;
import com.google.common.collect.y6;
import java.util.AbstractSet;
import java.util.Map;

/* JADX INFO: compiled from: EdgesConnecting.java */
/* JADX INFO: loaded from: classes4.dex */
@g0
final class e0<E> extends AbstractSet<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<?, E> f83862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f83863b;

    e0(Map<?, E> nodeToEdgeMap, Object targetNode) {
        nodeToEdgeMap.getClass();
        this.f83862a = nodeToEdgeMap;
        targetNode.getClass();
        this.f83863b = targetNode;
    }

    @tb.a
    private E b() {
        return this.f83862a.get(this.f83863b);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public mb<E> iterator() {
        E eB = b();
        return eB == null ? y6.J().iterator() : o7.X(eB);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@tb.a Object edge) {
        E eB = b();
        return eB != null && eB.equals(edge);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return b() == null ? 0 : 1;
    }
}