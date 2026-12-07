package com.google.common.collect;

import com.google.common.collect.ha;
import com.google.common.collect.p8;
import com.google.common.collect.q8;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;

/* JADX INFO: compiled from: ForwardingSortedMultiset.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true)
public abstract class q5<E> extends i5<E> implements fa<E> {

    /* JADX INFO: compiled from: ForwardingSortedMultiset.java */
    protected abstract class a extends x3<E> {
        public a() {
        }

        @Override // com.google.common.collect.x3
        fa<E> m5() {
            return q5.this;
        }
    }

    /* JADX INFO: compiled from: ForwardingSortedMultiset.java */
    protected class b extends ha.b<E> {
        public b() {
            super(q5.this);
        }
    }

    protected q5() {
    }

    @Override // com.google.common.collect.fa
    public fa<E> K1() {
        return P4().K1();
    }

    @Override // com.google.common.collect.fa
    public fa<E> N3(@a9 E lowerBound, x lowerBoundType, @a9 E upperBound, x upperBoundType) {
        return P4().N3(lowerBound, lowerBoundType, upperBound, upperBoundType);
    }

    @Override // com.google.common.collect.fa
    public fa<E> a2(@a9 E upperBound, x boundType) {
        return P4().a2(upperBound, boundType);
    }

    @Override // com.google.common.collect.fa, com.google.common.collect.ba
    public Comparator<? super E> comparator() {
        return P4().comparator();
    }

    @Override // com.google.common.collect.fa
    @tb.a
    public p8.a<E> firstEntry() {
        return P4().firstEntry();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.i5
    /* JADX INFO: renamed from: k5, reason: merged with bridge method [inline-methods] */
    public abstract fa<E> P4();

    @tb.a
    protected p8.a<E> l5() {
        Iterator<E> it = entrySet().iterator();
        if (!it.hasNext()) {
            return null;
        }
        p8.a aVar = (p8.a) it.next();
        return new q8.k(aVar.a(), aVar.getCount());
    }

    @Override // com.google.common.collect.fa
    @tb.a
    public p8.a<E> lastEntry() {
        return P4().lastEntry();
    }

    @tb.a
    protected p8.a<E> m5() {
        Iterator<E> it = K1().entrySet().iterator();
        if (!it.hasNext()) {
            return null;
        }
        p8.a aVar = (p8.a) it.next();
        return new q8.k(aVar.a(), aVar.getCount());
    }

    @tb.a
    protected p8.a<E> n5() {
        Iterator<E> it = entrySet().iterator();
        if (!it.hasNext()) {
            return null;
        }
        p8.a aVar = (p8.a) it.next();
        q8.k kVar = new q8.k(aVar.a(), aVar.getCount());
        it.remove();
        return kVar;
    }

    @tb.a
    protected p8.a<E> o5() {
        Iterator<E> it = K1().entrySet().iterator();
        if (!it.hasNext()) {
            return null;
        }
        p8.a aVar = (p8.a) it.next();
        q8.k kVar = new q8.k(aVar.a(), aVar.getCount());
        it.remove();
        return kVar;
    }

    protected fa<E> p5(@a9 E lowerBound, x lowerBoundType, @a9 E upperBound, x upperBoundType) {
        return t4(lowerBound, lowerBoundType).a2(upperBound, upperBoundType);
    }

    @Override // com.google.common.collect.fa
    @tb.a
    public p8.a<E> pollFirstEntry() {
        return P4().pollFirstEntry();
    }

    @Override // com.google.common.collect.fa
    @tb.a
    public p8.a<E> pollLastEntry() {
        return P4().pollLastEntry();
    }

    @Override // com.google.common.collect.fa
    public fa<E> t4(@a9 E lowerBound, x boundType) {
        return P4().t4(lowerBound, boundType);
    }

    @Override // com.google.common.collect.i5, com.google.common.collect.p8
    public NavigableSet<E> d() {
        return P4().d();
    }
}