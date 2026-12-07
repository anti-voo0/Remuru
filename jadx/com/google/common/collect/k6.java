package com.google.common.collect;

import com.google.common.collect.g6;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.stream.Collector;

/* JADX INFO: compiled from: ImmutableList.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true, serializable = true)
public abstract class k6<E> extends g6<E> implements List<E>, RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final nb<Object> f82771d = new b(l9.f82850h, 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f82772e = -889275714;

    /* JADX INFO: compiled from: ImmutableList.java */
    public static final class a<E> extends g6.a<E> {
        public a() {
            super(4);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.g6.a, com.google.common.collect.g6.b
        @y5.a
        /* JADX INFO: renamed from: a */
        public g6.b g(Object element) {
            super.g(element);
            return this;
        }

        @Override // com.google.common.collect.g6.a, com.google.common.collect.g6.b
        @y5.a
        /* JADX INFO: renamed from: b */
        public g6.b h(Object[] elements) {
            h(elements, elements.length);
            return this;
        }

        @Override // com.google.common.collect.g6.a, com.google.common.collect.g6.b
        @y5.a
        /* JADX INFO: renamed from: c */
        public g6.b i(Iterable elements) {
            super.i(elements);
            return this;
        }

        @Override // com.google.common.collect.g6.b
        @y5.a
        /* JADX INFO: renamed from: d */
        public g6.b j(Iterator elements) {
            super.j(elements);
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.g6.a
        @y5.a
        /* JADX INFO: renamed from: g */
        public g6.a a(Object element) {
            super.g(element);
            return this;
        }

        @y5.a
        public a<E> j(E element) {
            super.g(element);
            return this;
        }

        @y5.a
        public a<E> k(E... elements) {
            h(elements, elements.length);
            return this;
        }

        @y5.a
        public a<E> l(Iterable<? extends E> elements) {
            super.i(elements);
            return this;
        }

        @y5.a
        public a<E> m(Iterator<? extends E> elements) {
            super.j(elements);
            return this;
        }

        @Override // com.google.common.collect.g6.b
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public k6<E> l() {
            this.f82610d = true;
            return k6.q(this.f82608b, this.f82609c);
        }

        k6<E> o(Comparator<? super E> comparator) {
            this.f82610d = true;
            Arrays.sort(this.f82608b, 0, this.f82609c, comparator);
            return k6.q(this.f82608b, this.f82609c);
        }

        @y5.a
        a<E> p(a<E> other) {
            h(other.f82608b, other.f82609c);
            return this;
        }

        a(int capacity) {
            super(capacity);
        }
    }

    /* JADX INFO: compiled from: ImmutableList.java */
    static class b<E> extends com.google.common.collect.b<E> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final k6<E> f82773c;

        b(k6<E> list, int index) {
            super(list.size(), index);
            this.f82773c = list;
        }

        @Override // com.google.common.collect.b
        protected E a(int index) {
            return this.f82773c.get(index);
        }
    }

    /* JADX INFO: compiled from: ImmutableList.java */
    private static class c<E> extends k6<E> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final transient k6<E> f82774f;

        c(k6<E> backingList) {
            this.f82774f = backingList;
        }

        private int n0(int index) {
            return (size() - 1) - index;
        }

        private int o0(int index) {
            return size() - index;
        }

        @Override // com.google.common.collect.k6, com.google.common.collect.g6, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tb.a Object object) {
            return this.f82774f.contains(object);
        }

        @Override // com.google.common.collect.k6
        public k6<E> f0() {
            return this.f82774f;
        }

        @Override // java.util.List
        public E get(int index) {
            com.google.common.base.j0.C(index, size());
            return this.f82774f.get(n0(index));
        }

        @Override // com.google.common.collect.k6, java.util.List
        public int indexOf(@tb.a Object object) {
            int iLastIndexOf = this.f82774f.lastIndexOf(object);
            if (iLastIndexOf >= 0) {
                return n0(iLastIndexOf);
            }
            return -1;
        }

        @Override // com.google.common.collect.k6, com.google.common.collect.g6, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet, com.google.common.collect.ba
        public Iterator iterator() {
            return listIterator();
        }

        @Override // com.google.common.collect.g6
        boolean j() {
            return this.f82774f.j();
        }

        @Override // com.google.common.collect.k6, java.util.List
        /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
        public k6<E> subList(int fromIndex, int toIndex) {
            com.google.common.base.j0.f0(fromIndex, toIndex, size());
            return this.f82774f.subList(size() - toIndex, size() - fromIndex).f0();
        }

        @Override // com.google.common.collect.k6, java.util.List
        public int lastIndexOf(@tb.a Object object) {
            int iIndexOf = this.f82774f.indexOf(object);
            if (iIndexOf >= 0) {
                return n0(iIndexOf);
            }
            return -1;
        }

        @Override // com.google.common.collect.k6, java.util.List
        public ListIterator listIterator() {
            return listIterator(0);
        }

        @Override // com.google.common.collect.k6, com.google.common.collect.g6
        @com.google.common.annotations.c
        @com.google.common.annotations.d
        Object n() {
            return super.n();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f82774f.size();
        }

        @Override // com.google.common.collect.k6, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int index) {
            return super.listIterator(index);
        }
    }

    /* JADX INFO: compiled from: ImmutableList.java */
    @com.google.common.annotations.d
    static class d implements Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f82775b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object[] f82776a;

        d(Object[] elements) {
            this.f82776a = elements;
        }

        Object a() {
            return k6.E(this.f82776a);
        }
    }

    /* JADX INFO: compiled from: ImmutableList.java */
    class e extends k6<E> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final transient int f82777f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final transient int f82778g;

        e(int offset, int length) {
            this.f82777f = offset;
            this.f82778g = length;
        }

        @Override // com.google.common.collect.g6
        @tb.a
        Object[] e() {
            return k6.this.e();
        }

        @Override // com.google.common.collect.g6
        int f() {
            return k6.this.i() + this.f82777f + this.f82778g;
        }

        @Override // java.util.List
        public E get(int index) {
            com.google.common.base.j0.C(index, this.f82778g);
            return k6.this.get(index + this.f82777f);
        }

        @Override // com.google.common.collect.g6
        int i() {
            return k6.this.i() + this.f82777f;
        }

        @Override // com.google.common.collect.k6, com.google.common.collect.g6, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet, com.google.common.collect.ba
        public Iterator iterator() {
            return listIterator();
        }

        @Override // com.google.common.collect.g6
        boolean j() {
            return true;
        }

        @Override // com.google.common.collect.k6, java.util.List
        /* JADX INFO: renamed from: j0 */
        public k6<E> subList(int fromIndex, int toIndex) {
            com.google.common.base.j0.f0(fromIndex, toIndex, this.f82778g);
            k6 k6Var = k6.this;
            int i10 = this.f82777f;
            return k6Var.subList(fromIndex + i10, toIndex + i10);
        }

        @Override // com.google.common.collect.k6, java.util.List
        public ListIterator listIterator() {
            return listIterator(0);
        }

        @Override // com.google.common.collect.k6, com.google.common.collect.g6
        @com.google.common.annotations.c
        @com.google.common.annotations.d
        Object n() {
            return super.n();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f82778g;
        }

        @Override // com.google.common.collect.k6, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int index) {
            return super.listIterator(index);
        }
    }

    k6() {
    }

    public static <E> k6<E> B(Iterator<? extends E> it) {
        if (!it.hasNext()) {
            return (k6<E>) l9.f82850h;
        }
        E next = it.next();
        if (!it.hasNext()) {
            return J(next);
        }
        a aVar = new a();
        aVar.j(next);
        aVar.m(it);
        return aVar.e();
    }

    public static <E> k6<E> E(E[] eArr) {
        if (eArr.length == 0) {
            return (k6<E>) l9.f82850h;
        }
        Object[] objArr = (Object[]) eArr.clone();
        w8.c(objArr, objArr.length);
        return q(objArr, objArr.length);
    }

    public static <E> k6<E> I() {
        return (k6<E>) l9.f82850h;
    }

    public static <E> k6<E> J(E e12) {
        Object[] objArr = {e12};
        w8.c(objArr, 1);
        return q(objArr, 1);
    }

    public static <E> k6<E> M(E e12, E e22) {
        Object[] objArr = {e12, e22};
        w8.c(objArr, 2);
        return q(objArr, 2);
    }

    public static <E> k6<E> O(E e12, E e22, E e32) {
        Object[] objArr = {e12, e22, e32};
        w8.c(objArr, 3);
        return q(objArr, 3);
    }

    public static <E> k6<E> Q(E e12, E e22, E e32, E e42) {
        Object[] objArr = {e12, e22, e32, e42};
        w8.c(objArr, 4);
        return q(objArr, 4);
    }

    public static <E> k6<E> S(E e12, E e22, E e32, E e42, E e52) {
        Object[] objArr = {e12, e22, e32, e42, e52};
        w8.c(objArr, 5);
        return q(objArr, 5);
    }

    public static <E> k6<E> T(E e12, E e22, E e32, E e42, E e52, E e62) {
        Object[] objArr = {e12, e22, e32, e42, e52, e62};
        w8.c(objArr, 6);
        return q(objArr, 6);
    }

    public static <E> k6<E> U(E e12, E e22, E e32, E e42, E e52, E e62, E e72) {
        Object[] objArr = {e12, e22, e32, e42, e52, e62, e72};
        w8.c(objArr, 7);
        return q(objArr, 7);
    }

    public static <E> k6<E> X(E e12, E e22, E e32, E e42, E e52, E e62, E e72, E e82) {
        Object[] objArr = {e12, e22, e32, e42, e52, e62, e72, e82};
        w8.c(objArr, 8);
        return q(objArr, 8);
    }

    public static <E> k6<E> Y(E e12, E e22, E e32, E e42, E e52, E e62, E e72, E e82, E e92) {
        Object[] objArr = {e12, e22, e32, e42, e52, e62, e72, e82, e92};
        w8.c(objArr, 9);
        return q(objArr, 9);
    }

    public static <E> k6<E> a0(E e12, E e22, E e32, E e42, E e52, E e62, E e72, E e82, E e92, E e10) {
        Object[] objArr = {e12, e22, e32, e42, e52, e62, e72, e82, e92, e10};
        w8.c(objArr, 10);
        return q(objArr, 10);
    }

    public static <E> k6<E> c0(E e12, E e22, E e32, E e42, E e52, E e62, E e72, E e82, E e92, E e10, E e11) {
        Object[] objArr = {e12, e22, e32, e42, e52, e62, e72, e82, e92, e10, e11};
        w8.c(objArr, 11);
        return q(objArr, 11);
    }

    @SafeVarargs
    public static <E> k6<E> e0(E e12, E e22, E e32, E e42, E e52, E e62, E e72, E e82, E e92, E e10, E e11, E e122, E... others) {
        com.google.common.base.j0.e(others.length <= 2147483635, "the total number of elements must fit in an int");
        int length = others.length + 12;
        Object[] objArr = new Object[length];
        objArr[0] = e12;
        objArr[1] = e22;
        objArr[2] = e32;
        objArr[3] = e42;
        objArr[4] = e52;
        objArr[5] = e62;
        objArr[6] = e72;
        objArr[7] = e82;
        objArr[8] = e92;
        objArr[9] = e10;
        objArr[10] = e11;
        objArr[11] = e122;
        System.arraycopy(others, 0, objArr, 12, others.length);
        w8.c(objArr, length);
        return q(objArr, length);
    }

    public static <E extends Comparable<? super E>> k6<E> h0(Iterable<? extends E> elements) {
        Comparable[] comparableArr = (Comparable[]) n7.R(elements, new Comparable[0]);
        w8.c(comparableArr, comparableArr.length);
        Arrays.sort(comparableArr);
        return q(comparableArr, comparableArr.length);
    }

    public static <E> k6<E> i0(Comparator<? super E> comparator, Iterable<? extends E> elements) {
        comparator.getClass();
        Object[] objArrP = n7.P(elements);
        w8.c(objArrP, objArrP.length);
        Arrays.sort(objArrP, comparator);
        return q(objArrP, objArrP.length);
    }

    @com.google.common.annotations.d
    private void m(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @c6
    public static <E> Collector<E, ?, k6<E>> m0() {
        return y2.L();
    }

    static <E> k6<E> o(Object[] elements) {
        return q(elements, elements.length);
    }

    static <E> k6<E> q(Object[] objArr, int i10) {
        return i10 == 0 ? (k6<E>) l9.f82850h : new l9(objArr, i10);
    }

    public static <E> a<E> s() {
        return new a<>();
    }

    public static <E> a<E> t(int expectedSize) {
        a3.b(expectedSize, "expectedSize");
        return new a<>(expectedSize);
    }

    private static <E> k6<E> w(Object... elements) {
        w8.c(elements, elements.length);
        return q(elements, elements.length);
    }

    public static <E> k6<E> x(Iterable<? extends E> elements) {
        elements.getClass();
        return elements instanceof Collection ? z((Collection) elements) : B(elements.iterator());
    }

    public static <E> k6<E> z(Collection<? extends E> elements) {
        if (!(elements instanceof g6)) {
            return w(elements.toArray());
        }
        k6<E> k6VarB = ((g6) elements).b();
        if (!k6VarB.j()) {
            return k6VarB;
        }
        Object[] array = k6VarB.toArray();
        return q(array, array.length);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public nb<E> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public nb<E> listIterator(int i10) {
        com.google.common.base.j0.d0(i10, size());
        return isEmpty() ? (nb<E>) f82771d : new b(this, i10);
    }

    @Override // java.util.List
    @Deprecated
    @y5.e("Always throws UnsupportedOperationException")
    public final void add(int index, E element) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    @y5.a
    @y5.e("Always throws UnsupportedOperationException")
    public final boolean addAll(int index, Collection<? extends E> newElements) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.g6
    @y5.l(replacement = "this")
    @Deprecated
    public final k6<E> b() {
        return this;
    }

    @Override // com.google.common.collect.g6
    int c(Object[] dst, int offset) {
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            dst[offset + i10] = get(i10);
        }
        return offset + size;
    }

    @Override // com.google.common.collect.g6, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@tb.a Object object) {
        return indexOf(object) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(@tb.a Object obj) {
        return w7.j(this, obj);
    }

    public k6<E> f0() {
        return size() <= 1 ? this : new c(this);
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        int size = size();
        int i10 = 1;
        for (int i11 = 0; i11 < size; i11++) {
            i10 = ~(~(get(i11).hashCode() + (i10 * 31)));
        }
        return i10;
    }

    @Override // java.util.List
    public int indexOf(@tb.a Object object) {
        if (object == null) {
            return -1;
        }
        return w7.l(this, object);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: j0 */
    public k6<E> subList(int i10, int i11) {
        com.google.common.base.j0.f0(i10, i11, size());
        int i12 = i11 - i10;
        return i12 == size() ? this : i12 == 0 ? (k6<E>) l9.f82850h : l0(i10, i11);
    }

    @Override // com.google.common.collect.g6, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet, com.google.common.collect.ba
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public mb<E> iterator() {
        return listIterator();
    }

    k6<E> l0(int fromIndex, int toIndex) {
        return new e(fromIndex, toIndex - fromIndex);
    }

    @Override // java.util.List
    public int lastIndexOf(@tb.a Object object) {
        if (object == null) {
            return -1;
        }
        return w7.n(this, object);
    }

    @Override // com.google.common.collect.g6
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    Object n() {
        return new d(toArray());
    }

    @Override // java.util.List
    @Deprecated
    @y5.a
    @y5.e("Always throws UnsupportedOperationException")
    public final E remove(int index) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    @y5.a
    @y5.e("Always throws UnsupportedOperationException")
    public final E set(int index, E element) {
        throw new UnsupportedOperationException();
    }
}