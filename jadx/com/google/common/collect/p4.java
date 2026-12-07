package com.google.common.collect;

import com.google.common.collect.a8;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: FilteredMultimapValues.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
final class p4<K, V> extends AbstractCollection<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @f7.m
    private final o4<K, V> f83147a;

    p4(o4<K, V> multimap) {
        multimap.getClass();
        this.f83147a = multimap;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.f83147a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(@tb.a Object o10) {
        return this.f83147a.containsValue(o10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<V> iterator() {
        return new a8.f(this.f83147a.entries().iterator());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(@tb.a Object o10) {
        com.google.common.base.k0<? super Map.Entry<K, V>> k0VarR1 = this.f83147a.R1();
        Iterator<Map.Entry<K, V>> it = this.f83147a.i().entries().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (k0VarR1.apply(next) && com.google.common.base.d0.a(next.getValue(), o10)) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection<?> c10) {
        return n7.J(this.f83147a.i().entries(), com.google.common.base.l0.d(this.f83147a.R1(), com.google.common.base.l0.h(com.google.common.base.l0.n(c10), a8.r.VALUE)));
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection<?> c10) {
        return n7.J(this.f83147a.i().entries(), com.google.common.base.l0.d(this.f83147a.R1(), com.google.common.base.l0.h(com.google.common.base.l0.q(com.google.common.base.l0.n(c10)), a8.r.VALUE)));
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return this.f83147a.size();
    }
}