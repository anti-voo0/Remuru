package com.google.common.collect;

import com.google.common.collect.ha;
import com.google.common.collect.ib;
import com.google.common.collect.p8;
import com.google.common.collect.q8;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;

/* JADX INFO: compiled from: AbstractSortedMultiset.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true)
abstract class o<E> extends i<E> implements fa<E> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @v5
    final Comparator<? super E> f83085c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @z5.b
    @tb.a
    private transient fa<E> f83086d;

    /* JADX INFO: compiled from: AbstractSortedMultiset.java */
    class a extends x3<E> {
        a() {
        }

        @Override // com.google.common.collect.x3, com.google.common.collect.u4, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<E> iterator() {
            return o.this.descendingIterator();
        }

        @Override // com.google.common.collect.x3
        Iterator<p8.a<E>> l5() {
            return o.this.m();
        }

        @Override // com.google.common.collect.x3
        fa<E> m5() {
            return o.this;
        }
    }

    o(Comparator<? super E> comparator) {
        comparator.getClass();
        this.f83085c = comparator;
    }

    public fa<E> K1() {
        fa<E> faVar = this.f83086d;
        if (faVar != null) {
            return faVar;
        }
        fa<E> faVarJ = j();
        this.f83086d = faVarJ;
        return faVarJ;
    }

    public fa<E> N3(@a9 E fromElement, x fromBoundType, @a9 E toElement, x toBoundType) {
        fromBoundType.getClass();
        toBoundType.getClass();
        return t4(fromElement, fromBoundType).a2(toElement, toBoundType);
    }

    public Comparator<? super E> comparator() {
        return this.f83085c;
    }

    Iterator<E> descendingIterator() {
        return q8.n(K1());
    }

    @tb.a
    public p8.a<E> firstEntry() {
        Iterator itI = i();
        if (itI.hasNext()) {
            return (p8.a) itI.next();
        }
        return null;
    }

    fa<E> j() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.i
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public NavigableSet<E> b() {
        return new ha.b(this);
    }

    @tb.a
    public p8.a<E> lastEntry() {
        ib.c cVar = (ib.c) m();
        if (cVar.hasNext()) {
            return cVar.next();
        }
        return null;
    }

    abstract Iterator<p8.a<E>> m();

    @tb.a
    public p8.a<E> pollFirstEntry() {
        Iterator itI = i();
        if (!itI.hasNext()) {
            return null;
        }
        p8.a aVar = (p8.a) itI.next();
        q8.k kVar = new q8.k(aVar.a(), aVar.getCount());
        itI.remove();
        return kVar;
    }

    @tb.a
    public p8.a<E> pollLastEntry() {
        ib.c cVar = (ib.c) m();
        if (!cVar.hasNext()) {
            return null;
        }
        p8.a<E> next = cVar.next();
        q8.k kVar = new q8.k(next.a(), next.getCount());
        cVar.remove();
        return kVar;
    }

    @Override // com.google.common.collect.i, com.google.common.collect.p8
    public NavigableSet<E> d() {
        return (NavigableSet) super.d();
    }

    o() {
        this(s8.f83305e);
    }
}