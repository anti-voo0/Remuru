package com.google.common.collect;

import a0.d;
import com.google.common.collect.g6;
import com.google.common.collect.y6;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.SortedSet;
import java.util.stream.Collector;

/* JADX INFO: compiled from: ImmutableSortedSet.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true, serializable = true)
public abstract class i7<E> extends y6<E> implements NavigableSet<E>, ba<E> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final long f82678k = 912559;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final transient Comparator<? super E> f82679i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @com.google.common.annotations.c
    @z5.b
    @tb.a
    transient i7<E> f82680j;

    /* JADX INFO: compiled from: ImmutableSortedSet.java */
    @com.google.common.annotations.d
    private static class b<E> implements Serializable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f82682c = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Comparator<? super E> f82683a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Object[] f82684b;

        public b(Comparator<? super E> comparator, Object[] elements) {
            this.f82683a = comparator;
            this.f82684b = elements;
        }

        /* JADX WARN: Multi-variable type inference failed */
        Object a() {
            a aVar = new a(this.f82683a);
            aVar.r(this.f82684b);
            return aVar.e();
        }
    }

    i7(Comparator<? super E> comparator) {
        this.f82679i = comparator;
    }

    public static <E> i7<E> A0() {
        return q9.f83236m;
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;)Lcom/google/common/collect/i7<TE;>; */
    public static i7 B0(Comparable e12) {
        return new q9(k6.J(e12), s8.f83305e);
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;)Lcom/google/common/collect/i7<TE;>; */
    public static i7 C0(Comparable e12, Comparable e22) {
        return e0(s8.f83305e, 2, e12, e22);
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;)Lcom/google/common/collect/i7<TE;>; */
    public static i7 D0(Comparable e12, Comparable e22, Comparable e32) {
        return e0(s8.f83305e, 3, e12, e22, e32);
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;TE;)Lcom/google/common/collect/i7<TE;>; */
    public static i7 E0(Comparable e12, Comparable e22, Comparable e32, Comparable e42) {
        return e0(s8.f83305e, 4, e12, e22, e32, e42);
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;TE;TE;)Lcom/google/common/collect/i7<TE;>; */
    public static i7 F0(Comparable e12, Comparable e22, Comparable e32, Comparable e42, Comparable e52) {
        return e0(s8.f83305e, 5, e12, e22, e32, e42, e52);
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;TE;TE;TE;[TE;)Lcom/google/common/collect/i7<TE;>; */
    public static i7 G0(Comparable e12, Comparable e22, Comparable e32, Comparable e42, Comparable e52, Comparable e62, Comparable... remaining) {
        int length = remaining.length + 6;
        Comparable[] comparableArr = new Comparable[length];
        comparableArr[0] = e12;
        comparableArr[1] = e22;
        comparableArr[2] = e32;
        comparableArr[3] = e42;
        comparableArr[4] = e52;
        comparableArr[5] = e62;
        System.arraycopy(remaining, 0, comparableArr, 6, remaining.length);
        return e0(s8.f83305e, length, comparableArr);
    }

    @Deprecated
    @y5.e("Pass a parameter of type Comparable")
    public static <E> i7<E> H0(E e12) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    @y5.e("Pass parameters of type Comparable")
    public static <E> i7<E> I0(E e12, E e22) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    @y5.e("Pass parameters of type Comparable")
    public static <E> i7<E> J0(E e12, E e22, E e32) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    @y5.e("Pass parameters of type Comparable")
    public static <E> i7<E> K0(E e12, E e22, E e32, E e42) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    @y5.e("Pass parameters of type Comparable")
    public static <E> i7<E> L0(E e12, E e22, E e32, E e42, E e52) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    @y5.e("Pass parameters of type Comparable")
    public static <E> i7<E> N0(E e12, E e22, E e32, E e42, E e52, E e62, E... remaining) {
        throw new UnsupportedOperationException();
    }

    public static <E> a<E> O0(Comparator<E> comparator) {
        return new a<>(comparator);
    }

    public static <E extends Comparable<?>> a<E> P0() {
        return new a<>(Collections.reverseOrder());
    }

    @c6
    public static <E> Collector<E, ?, i7<E>> W0(Comparator<? super E> comparator) {
        return y2.W(comparator);
    }

    @c6
    @Deprecated
    @y5.e("Use toImmutableSortedSet")
    public static <E> Collector<E, ?, y6<E>> Y() {
        throw new UnsupportedOperationException();
    }

    static int Y0(Comparator<?> comparator, Object a10, @tb.a Object b10) {
        return comparator.compare(a10, b10);
    }

    @Deprecated
    @y5.e("Use naturalOrder")
    public static <E> a<E> a0() {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    @y5.e("Use naturalOrder (which does not accept an expected size)")
    public static <E> a<E> c0(int expectedSize) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    static <E> i7<E> e0(Comparator<? super E> comparator, int i10, E... eArr) {
        if (i10 == 0) {
            return u0(comparator);
        }
        w8.c(eArr, i10);
        Arrays.sort(eArr, 0, i10, comparator);
        int i11 = 1;
        for (int i12 = 1; i12 < i10; i12++) {
            d.a aVar = (Object) eArr[i12];
            if (comparator.compare(aVar, (Object) eArr[i11 - 1]) != 0) {
                eArr[i11] = aVar;
                i11++;
            }
        }
        Arrays.fill(eArr, i11, i10, (Object) null);
        if (i11 < eArr.length / 2) {
            eArr = (E[]) Arrays.copyOf(eArr, i11);
        }
        return new q9(k6.q(eArr, i11), comparator);
    }

    public static <E> i7<E> f0(Iterable<? extends E> elements) {
        return i0(s8.f83305e, elements);
    }

    public static <E> i7<E> h0(Collection<? extends E> elements) {
        return i0(s8.f83305e, elements);
    }

    public static <E> i7<E> i0(Comparator<? super E> comparator, Iterable<? extends E> elements) {
        comparator.getClass();
        if (ca.b(comparator, elements) && (elements instanceof i7)) {
            i7<E> i7Var = (i7) elements;
            if (!i7Var.j()) {
                return i7Var;
            }
        }
        Object[] objArrP = n7.P(elements);
        return e0(comparator, objArrP.length, objArrP);
    }

    public static <E> i7<E> j0(Comparator<? super E> comparator, Collection<? extends E> elements) {
        return i0(comparator, elements);
    }

    public static <E> i7<E> l0(Comparator<? super E> comparator, Iterator<? extends E> elements) {
        a aVar = new a(comparator);
        aVar.t(elements);
        return aVar.e();
    }

    @com.google.common.annotations.d
    private void m(ObjectInputStream unused) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <E> i7<E> m0(Iterator<? extends E> elements) {
        return l0(s8.f83305e, elements);
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>([TE;)Lcom/google/common/collect/i7<TE;>; */
    public static i7 n0(Comparable[] elements) {
        return e0(s8.f83305e, elements.length, (Comparable[]) elements.clone());
    }

    @Deprecated
    @y5.e("Pass parameters of type Comparable")
    public static <Z> i7<Z> o0(Z[] elements) {
        throw new UnsupportedOperationException();
    }

    public static <E> i7<E> p0(SortedSet<E> sortedSet) {
        Comparator comparatorA = ca.a(sortedSet);
        k6 k6VarZ = k6.z(sortedSet);
        return k6VarZ.isEmpty() ? u0(comparatorA) : new q9(k6VarZ, comparatorA);
    }

    static <E> q9<E> u0(Comparator<? super E> comparator) {
        return s8.f83305e.equals(comparator) ? (q9<E>) q9.f83236m : new q9<>(l9.f82850h, comparator);
    }

    public static <E extends Comparable<?>> a<E> z0() {
        return new a<>(s8.f83305e);
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    /* JADX INFO: renamed from: Q0, reason: merged with bridge method [inline-methods] */
    public i7<E> subSet(E fromElement, E toElement) {
        return subSet(fromElement, true, toElement, false);
    }

    @Override // java.util.NavigableSet
    @com.google.common.annotations.c
    /* JADX INFO: renamed from: R0, reason: merged with bridge method [inline-methods] */
    public i7<E> subSet(E fromElement, boolean fromInclusive, E toElement, boolean toInclusive) {
        fromElement.getClass();
        toElement.getClass();
        com.google.common.base.j0.d(this.f82679i.compare(fromElement, toElement) <= 0);
        return S0(fromElement, fromInclusive, toElement, toInclusive);
    }

    abstract i7<E> S0(E fromElement, boolean fromInclusive, E toElement, boolean toInclusive);

    @Override // java.util.NavigableSet, java.util.SortedSet
    /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] */
    public i7<E> tailSet(E fromElement) {
        return tailSet(fromElement, true);
    }

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public i7<E> tailSet(E fromElement, boolean inclusive) {
        fromElement.getClass();
        return V0(fromElement, inclusive);
    }

    abstract i7<E> V0(E fromElement, boolean inclusive);

    int X0(Object a10, @tb.a Object b10) {
        return this.f82679i.compare(a10, b10);
    }

    @Override // java.util.NavigableSet
    @tb.a
    public E ceiling(E e10) {
        return (E) n7.v(tailSet(e10, true), null);
    }

    @Override // java.util.SortedSet, com.google.common.collect.ba
    public Comparator<? super E> comparator() {
        return this.f82679i;
    }

    public E first() {
        return iterator().next();
    }

    @Override // java.util.NavigableSet
    @tb.a
    public E floor(E e10) {
        return (E) o7.I(headSet(e10, true).descendingIterator(), null);
    }

    @Override // java.util.NavigableSet
    @com.google.common.annotations.c
    @tb.a
    public E higher(E e10) {
        return (E) n7.v(tailSet(e10, false), null);
    }

    abstract int indexOf(@tb.a Object target);

    @Override // com.google.common.collect.y6, com.google.common.collect.g6, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet, com.google.common.collect.ba
    /* JADX INFO: renamed from: l */
    public abstract mb<E> iterator();

    public E last() {
        return descendingIterator().next();
    }

    @Override // java.util.NavigableSet
    @com.google.common.annotations.c
    @tb.a
    public E lower(E e10) {
        return (E) o7.I(headSet(e10, false).descendingIterator(), null);
    }

    @Override // com.google.common.collect.y6, com.google.common.collect.g6
    @com.google.common.annotations.d
    Object n() {
        return new b(this.f82679i, toArray());
    }

    @Override // java.util.NavigableSet
    @com.google.common.annotations.c
    @Deprecated
    @y5.a
    @tb.a
    @y5.e("Always throws UnsupportedOperationException")
    public final E pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    @com.google.common.annotations.c
    @Deprecated
    @y5.a
    @tb.a
    @y5.e("Always throws UnsupportedOperationException")
    public final E pollLast() {
        throw new UnsupportedOperationException();
    }

    @com.google.common.annotations.c
    abstract i7<E> q0();

    @Override // java.util.NavigableSet
    @com.google.common.annotations.c
    /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
    public abstract mb<E> descendingIterator();

    @Override // java.util.NavigableSet
    @com.google.common.annotations.c
    /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
    public i7<E> descendingSet() {
        i7<E> i7Var = this.f82680j;
        if (i7Var != null) {
            return i7Var;
        }
        i7<E> i7VarQ0 = q0();
        this.f82680j = i7VarQ0;
        i7VarQ0.f82680j = this;
        return i7VarQ0;
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
    public i7<E> headSet(E toElement) {
        return headSet(toElement, false);
    }

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
    public i7<E> headSet(E toElement, boolean inclusive) {
        toElement.getClass();
        return y0(toElement, inclusive);
    }

    abstract i7<E> y0(E toElement, boolean inclusive);

    /* JADX INFO: compiled from: ImmutableSortedSet.java */
    public static final class a<E> extends y6.a<E> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final Comparator<? super E> f82681g;

        public a(Comparator<? super E> comparator) {
            comparator.getClass();
            this.f82681g = comparator;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.y6.a, com.google.common.collect.g6.a, com.google.common.collect.g6.b
        @y5.a
        /* JADX INFO: renamed from: a */
        public g6.b g(Object element) {
            super.a(element);
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.y6.a, com.google.common.collect.g6.a, com.google.common.collect.g6.b
        @y5.a
        /* JADX INFO: renamed from: b */
        public g6.b h(Object[] elements) {
            super.b(elements);
            return this;
        }

        @Override // com.google.common.collect.y6.a, com.google.common.collect.g6.a, com.google.common.collect.g6.b
        @y5.a
        /* JADX INFO: renamed from: c */
        public g6.b i(Iterable elements) {
            super.c(elements);
            return this;
        }

        @Override // com.google.common.collect.y6.a, com.google.common.collect.g6.b
        @y5.a
        /* JADX INFO: renamed from: d */
        public g6.b j(Iterator elements) {
            super.d(elements);
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.y6.a, com.google.common.collect.g6.a
        @y5.a
        /* JADX INFO: renamed from: g */
        public g6.a a(Object element) {
            super.a(element);
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.y6.a
        @y5.a
        /* JADX INFO: renamed from: j */
        public y6.a a(Object element) {
            super.a(element);
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.y6.a
        @y5.a
        /* JADX INFO: renamed from: k */
        public y6.a b(Object[] elements) {
            super.b(elements);
            return this;
        }

        @Override // com.google.common.collect.y6.a
        @y5.a
        /* JADX INFO: renamed from: l */
        public y6.a c(Iterable elements) {
            super.c(elements);
            return this;
        }

        @Override // com.google.common.collect.y6.a
        @y5.a
        /* JADX INFO: renamed from: m */
        public y6.a d(Iterator elements) {
            super.d(elements);
            return this;
        }

        @Override // com.google.common.collect.y6.a
        @y5.a
        y6.a p(y6.a builder) {
            super.p(builder);
            return this;
        }

        @y5.a
        public a<E> q(E element) {
            super.a(element);
            return this;
        }

        @y5.a
        public a<E> r(E... elements) {
            super.b(elements);
            return this;
        }

        @y5.a
        public a<E> s(Iterable<? extends E> elements) {
            super.c(elements);
            return this;
        }

        @y5.a
        public a<E> t(Iterator<? extends E> elements) {
            super.d(elements);
            return this;
        }

        @Override // com.google.common.collect.y6.a
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public i7<E> e() {
            i7<E> i7VarE0 = i7.e0(this.f82681g, this.f82609c, this.f82608b);
            this.f82609c = ((q9) i7VarE0).f83237l.size();
            this.f82610d = true;
            return i7VarE0;
        }

        @y5.a
        a<E> v(y6.a<E> builder) {
            super.p(builder);
            return this;
        }

        a(Comparator<? super E> comparator, int expectedKeys) {
            super(expectedKeys);
            comparator.getClass();
            this.f82681g = comparator;
        }
    }
}