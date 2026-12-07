package com.google.common.collect;

import com.google.common.collect.a8;
import com.google.common.collect.w7;
import com.google.common.collect.z7;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: Ordering.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
public abstract class z8<T> implements Comparator<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f83732a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int f83733b = -1;

    /* JADX INFO: compiled from: Ordering.java */
    @com.google.common.annotations.d
    @com.google.common.annotations.e
    static class a extends z8<Object> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final AtomicInteger f83734c = new AtomicInteger(0);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final ConcurrentMap<Object, Integer> f83735d;

        a() {
            y7 y7Var = new y7();
            y7Var.j(z7.p.WEAK);
            this.f83735d = y7Var.i();
        }

        private Integer o0(Object obj) {
            Integer numPutIfAbsent;
            Integer numValueOf = this.f83735d.get(obj);
            return (numValueOf != null || (numPutIfAbsent = this.f83735d.putIfAbsent(obj, (numValueOf = Integer.valueOf(this.f83734c.getAndIncrement())))) == null) ? numValueOf : numPutIfAbsent;
        }

        @Override // com.google.common.collect.z8, java.util.Comparator
        public int compare(@tb.a Object left, @tb.a Object right) {
            if (left == right) {
                return 0;
            }
            if (left == null) {
                return -1;
            }
            if (right == null) {
                return 1;
            }
            int iP0 = p0(left);
            int iP02 = p0(right);
            if (iP0 != iP02) {
                return iP0 < iP02 ? -1 : 1;
            }
            int iCompareTo = o0(left).compareTo(o0(right));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            throw new AssertionError();
        }

        int p0(Object object) {
            return System.identityHashCode(object);
        }

        public String toString() {
            return "Ordering.arbitrary()";
        }
    }

    /* JADX INFO: compiled from: Ordering.java */
    @com.google.common.annotations.d
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final z8<Object> f83736a = new a();

        private b() {
        }
    }

    /* JADX INFO: compiled from: Ordering.java */
    static class c extends ClassCastException {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f83737b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f83738a;

        c(Object value) {
            super(androidx.compose.runtime.d0.a("Cannot compare value: ", value));
            this.f83738a = value;
        }
    }

    protected z8() {
    }

    @com.google.common.annotations.b(serializable = true)
    public static z8<Object> a() {
        return r.f83242c;
    }

    @com.google.common.annotations.b(serializable = true)
    public static <C extends Comparable> z8<C> c0() {
        return s8.f83305e;
    }

    @com.google.common.annotations.d
    public static z8<Object> d() {
        return b.f83736a;
    }

    @com.google.common.annotations.b(serializable = true)
    public static <T> z8<T> h(Iterable<? extends Comparator<? super T>> comparators) {
        return new o3(comparators);
    }

    @com.google.common.annotations.b(serializable = true)
    public static z8<Object> n0() {
        return pb.f83163c;
    }

    @com.google.common.annotations.b(serializable = true)
    public static <T> z8<T> p(T leastValue, T... remainingValuesInOrder) {
        return new h4(new w7.e(leastValue, remainingValuesInOrder));
    }

    @com.google.common.annotations.b(serializable = true)
    public static <T> z8<T> r(List<T> valuesInOrder) {
        return new h4(valuesInOrder);
    }

    @com.google.common.annotations.b(serializable = true)
    @Deprecated
    public static <T> z8<T> u(z8<T> ordering) {
        ordering.getClass();
        return ordering;
    }

    @com.google.common.annotations.b(serializable = true)
    public static <T> z8<T> v(Comparator<T> comparator) {
        return comparator instanceof z8 ? (z8) comparator : new h3(comparator);
    }

    public <E extends T> List<E> A(Iterator<E> iterator, int k10) {
        return l0().L(iterator, k10);
    }

    public <E extends T> k6<E> C(Iterable<E> elements) {
        return k6.i0(this, elements);
    }

    public boolean D(Iterable<? extends T> iterable) {
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return true;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (compare(next, next2) > 0) {
                return false;
            }
            next = next2;
        }
        return true;
    }

    public boolean H(Iterable<? extends T> iterable) {
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return true;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (compare(next, next2) >= 0) {
                return false;
            }
            next = next2;
        }
        return true;
    }

    public <E extends T> List<E> K(Iterable<E> iterable, int k10) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            if (collection.size() <= ((long) k10) * 2) {
                Object[] array = collection.toArray();
                Arrays.sort(array, this);
                if (array.length > k10) {
                    array = Arrays.copyOf(array, k10);
                }
                return Collections.unmodifiableList(Arrays.asList(array));
            }
        }
        return L(iterable.iterator(), k10);
    }

    public <E extends T> List<E> L(Iterator<E> iterator, int k10) {
        iterator.getClass();
        a3.b(k10, "k");
        if (k10 == 0 || !iterator.hasNext()) {
            return Collections.EMPTY_LIST;
        }
        if (k10 < 1073741823) {
            cb cbVarE = cb.e(k10, this);
            cbVarE.h(iterator);
            return cbVarE.k();
        }
        ArrayList arrayListS = w7.s(iterator);
        Collections.sort(arrayListS, this);
        if (arrayListS.size() > k10) {
            arrayListS.subList(k10, arrayListS.size()).clear();
        }
        arrayListS.trimToSize();
        return Collections.unmodifiableList(arrayListS);
    }

    @com.google.common.annotations.b(serializable = true)
    public <S extends T> z8<Iterable<S>> N() {
        return new q7(this);
    }

    @a9
    public <E extends T> E P(Iterable<E> iterable) {
        return (E) V(iterable.iterator());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @a9
    public <E extends T> E Q(@a9 E a10, @a9 E b10) {
        return compare(a10, b10) >= 0 ? a10 : b10;
    }

    @a9
    public <E extends T> E R(@a9 E e10, @a9 E e11, @a9 E e12, E... eArr) {
        E e13 = (E) Q(Q(e10, e11), e12);
        for (E e14 : eArr) {
            e13 = (E) Q(e13, e14);
        }
        return e13;
    }

    @a9
    public <E extends T> E V(Iterator<E> it) {
        E next = it.next();
        while (it.hasNext()) {
            next = (E) Q(next, it.next());
        }
        return next;
    }

    @a9
    public <E extends T> E W(Iterable<E> iterable) {
        return (E) b0(iterable.iterator());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @a9
    public <E extends T> E Z(@a9 E a10, @a9 E b10) {
        return compare(a10, b10) <= 0 ? a10 : b10;
    }

    @a9
    public <E extends T> E a0(@a9 E e10, @a9 E e11, @a9 E e12, E... eArr) {
        E e13 = (E) Z(Z(e10, e11), e12);
        for (E e14 : eArr) {
            e13 = (E) Z(e13, e14);
        }
        return e13;
    }

    @a9
    public <E extends T> E b0(Iterator<E> it) {
        E next = it.next();
        while (it.hasNext()) {
            next = (E) Z(next, it.next());
        }
        return next;
    }

    @Override // java.util.Comparator
    public abstract int compare(@a9 T left, @a9 T right);

    @com.google.common.annotations.b(serializable = true)
    public <S extends T> z8<S> d0() {
        return new u8(this);
    }

    @com.google.common.annotations.b(serializable = true)
    public <S extends T> z8<S> e0() {
        return new v8(this);
    }

    @Deprecated
    public int g(List<? extends T> sortedList, @a9 T key) {
        return Collections.binarySearch(sortedList, key, this);
    }

    <T2 extends T> z8<Map.Entry<T2, ?>> g0() {
        return (z8<Map.Entry<T2, ?>>) k0(a8.r.KEY);
    }

    @com.google.common.annotations.b(serializable = true)
    public <U extends T> z8<U> k(Comparator<? super U> secondaryComparator) {
        secondaryComparator.getClass();
        return new o3(this, secondaryComparator);
    }

    @com.google.common.annotations.b(serializable = true)
    public <F> z8<F> k0(com.google.common.base.t<F, ? extends T> function) {
        return new y(function, this);
    }

    @com.google.common.annotations.b(serializable = true)
    public <S extends T> z8<S> l0() {
        return new u9(this);
    }

    public <E extends T> List<E> m0(Iterable<E> elements) {
        Object[] objArrP = n7.P(elements);
        Arrays.sort(objArrP, this);
        return w7.r(Arrays.asList(objArrP));
    }

    public <E extends T> List<E> y(Iterable<E> iterable, int k10) {
        return l0().K(iterable, k10);
    }
}