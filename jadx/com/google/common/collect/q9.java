package com.google.common.collect;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: compiled from: RegularImmutableSortedSet.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true, serializable = true)
final class q9<E> extends i7<E> {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final q9<Comparable> f83236m = new q9<>(k6.I(), s8.f83305e);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @com.google.common.annotations.e
    final transient k6<E> f83237l;

    q9(k6<E> elements, Comparator<? super E> comparator) {
        super(comparator);
        this.f83237l = elements;
    }

    private int c1(Object key) throws ClassCastException {
        return Collections.binarySearch(this.f83237l, key, this.f82679i);
    }

    @Override // com.google.common.collect.i7
    i7<E> S0(E fromElement, boolean fromInclusive, E toElement, boolean toInclusive) {
        return V0(fromElement, fromInclusive).y0(toElement, toInclusive);
    }

    @Override // com.google.common.collect.i7
    i7<E> V0(E fromElement, boolean inclusive) {
        return Z0(b1(fromElement, inclusive), this.f83237l.size());
    }

    q9<E> Z0(int newFromIndex, int newToIndex) {
        return (newFromIndex == 0 && newToIndex == this.f83237l.size()) ? this : newFromIndex < newToIndex ? new q9<>(this.f83237l.subList(newFromIndex, newToIndex), this.f82679i) : i7.u0(this.f82679i);
    }

    int a1(E toElement, boolean inclusive) {
        k6<E> k6Var = this.f83237l;
        toElement.getClass();
        int iBinarySearch = Collections.binarySearch(k6Var, toElement, this.f82679i);
        return iBinarySearch >= 0 ? inclusive ? iBinarySearch + 1 : iBinarySearch : ~iBinarySearch;
    }

    @Override // com.google.common.collect.y6, com.google.common.collect.g6
    public k6<E> b() {
        return this.f83237l;
    }

    int b1(E fromElement, boolean inclusive) {
        k6<E> k6Var = this.f83237l;
        fromElement.getClass();
        int iBinarySearch = Collections.binarySearch(k6Var, fromElement, this.f82679i);
        return iBinarySearch >= 0 ? inclusive ? iBinarySearch : iBinarySearch + 1 : ~iBinarySearch;
    }

    @Override // com.google.common.collect.g6
    int c(Object[] dst, int offset) {
        return this.f83237l.c(dst, offset);
    }

    @Override // com.google.common.collect.i7, java.util.NavigableSet
    @tb.a
    public E ceiling(E element) {
        int iB1 = b1(element, true);
        if (iB1 == this.f83237l.size()) {
            return null;
        }
        return this.f83237l.get(iB1);
    }

    @Override // com.google.common.collect.g6, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@tb.a Object o10) {
        if (o10 != null) {
            try {
                if (c1(o10) >= 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> targets) {
        if (targets instanceof p8) {
            targets = ((p8) targets).d();
        }
        if (!ca.b(this.f82679i, targets) || targets.size() <= 1) {
            return super.containsAll(targets);
        }
        mb<E> it = this.f83237l.iterator();
        Iterator<?> it2 = targets.iterator();
        if (!it.hasNext()) {
            return false;
        }
        Object next = it2.next();
        E next2 = it.next();
        while (true) {
            try {
                int iCompare = this.f82679i.compare(next2, next);
                if (iCompare < 0) {
                    if (!it.hasNext()) {
                        return false;
                    }
                    next2 = it.next();
                } else if (iCompare == 0) {
                    if (!it2.hasNext()) {
                        return true;
                    }
                    next = it2.next();
                } else if (iCompare > 0) {
                    return false;
                }
            } catch (ClassCastException | NullPointerException unused) {
                return false;
            }
        }
    }

    Comparator<Object> d1() {
        return this.f82679i;
    }

    @Override // com.google.common.collect.g6
    @tb.a
    Object[] e() {
        return this.f83237l.e();
    }

    @Override // com.google.common.collect.y6, java.util.Collection, java.util.Set
    public boolean equals(@tb.a Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof Set)) {
            return false;
        }
        Set set = (Set) object;
        if (this.f83237l.size() != set.size()) {
            return false;
        }
        if (isEmpty()) {
            return true;
        }
        if (!ca.b(this.f82679i, set)) {
            return containsAll(set);
        }
        Iterator<E> it = set.iterator();
        try {
            mb<E> it2 = this.f83237l.iterator();
            while (it2.hasNext()) {
                E next = it2.next();
                E next2 = it.next();
                if (next2 == null || this.f82679i.compare(next, next2) != 0) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NoSuchElementException unused) {
            return false;
        }
    }

    @Override // com.google.common.collect.g6
    int f() {
        return this.f83237l.f();
    }

    @Override // com.google.common.collect.i7, java.util.SortedSet
    public E first() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.f83237l.get(0);
    }

    @Override // com.google.common.collect.i7, java.util.NavigableSet
    @tb.a
    public E floor(E element) {
        int iA1 = a1(element, true) - 1;
        if (iA1 == -1) {
            return null;
        }
        return this.f83237l.get(iA1);
    }

    @Override // com.google.common.collect.i7, java.util.NavigableSet
    @tb.a
    public E higher(E element) {
        int iB1 = b1(element, false);
        if (iB1 == this.f83237l.size()) {
            return null;
        }
        return this.f83237l.get(iB1);
    }

    @Override // com.google.common.collect.g6
    int i() {
        return this.f83237l.i();
    }

    @Override // com.google.common.collect.i7
    int indexOf(@tb.a Object target) {
        int iBinarySearch;
        if (target == null) {
            return -1;
        }
        try {
            iBinarySearch = Collections.binarySearch(this.f83237l, target, this.f82679i);
        } catch (ClassCastException unused) {
        }
        if (iBinarySearch >= 0) {
            return iBinarySearch;
        }
        return -1;
    }

    @Override // com.google.common.collect.i7, com.google.common.collect.y6, com.google.common.collect.g6, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet, com.google.common.collect.ba
    public Iterator iterator() {
        return this.f83237l.iterator();
    }

    @Override // com.google.common.collect.g6
    boolean j() {
        return this.f83237l.j();
    }

    @Override // com.google.common.collect.i7, com.google.common.collect.y6, com.google.common.collect.g6
    /* JADX INFO: renamed from: l */
    public mb<E> iterator() {
        return this.f83237l.iterator();
    }

    @Override // com.google.common.collect.i7, java.util.SortedSet
    public E last() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.f83237l.get(r0.size() - 1);
    }

    @Override // com.google.common.collect.i7, java.util.NavigableSet
    @tb.a
    public E lower(E element) {
        int iA1 = a1(element, false) - 1;
        if (iA1 == -1) {
            return null;
        }
        return this.f83237l.get(iA1);
    }

    @Override // com.google.common.collect.i7, com.google.common.collect.y6, com.google.common.collect.g6
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    Object n() {
        return super.n();
    }

    @Override // com.google.common.collect.i7
    i7<E> q0() {
        Comparator comparatorReverseOrder = Collections.reverseOrder(this.f82679i);
        return isEmpty() ? i7.u0(comparatorReverseOrder) : new q9(this.f83237l.f0(), comparatorReverseOrder);
    }

    @Override // com.google.common.collect.i7, java.util.NavigableSet
    @com.google.common.annotations.c
    /* JADX INFO: renamed from: r0 */
    public mb<E> descendingIterator() {
        return this.f83237l.f0().iterator();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f83237l.size();
    }

    @Override // com.google.common.collect.i7
    i7<E> y0(E toElement, boolean inclusive) {
        return Z0(0, a1(toElement, inclusive));
    }
}