package com.google.common.collect;

import com.google.common.collect.g6;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import java.util.stream.Collector;

/* JADX INFO: compiled from: ImmutableSet.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true, serializable = true)
public abstract class y6<E> extends g6<E> implements Set<E> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final int f83584e = 1073741824;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final double f83585f = 0.7d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f83586g = 751619276;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final long f83587h = 912559;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @f7.j
    @z5.b
    @tb.a
    private transient k6<E> f83588d;

    /* JADX INFO: compiled from: ImmutableSet.java */
    public static class a<E> extends g6.a<E> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @com.google.common.annotations.e
        @tb.a
        Object[] f83589e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f83590f;

        public a() {
            super(4);
        }

        private void n(E element) {
            Objects.requireNonNull(this.f83589e);
            int length = this.f83589e.length - 1;
            int iHashCode = element.hashCode();
            int iC = b6.c(iHashCode);
            while (true) {
                int i10 = iC & length;
                Object[] objArr = this.f83589e;
                Object obj = objArr[i10];
                if (obj == null) {
                    objArr[i10] = element;
                    this.f83590f += iHashCode;
                    super.g(element);
                    return;
                } else if (obj.equals(element)) {
                    return;
                } else {
                    iC = i10 + 1;
                }
            }
        }

        @Override // com.google.common.collect.g6.a
        @y5.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public a<E> a(E element) {
            element.getClass();
            if (this.f83589e != null && y6.w(this.f82609c) <= this.f83589e.length) {
                n(element);
                return this;
            }
            this.f83589e = null;
            super.g(element);
            return this;
        }

        @Override // com.google.common.collect.g6.a, com.google.common.collect.g6.b
        @y5.a
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public a<E> h(E... elements) {
            if (this.f83589e == null) {
                h(elements, elements.length);
                return this;
            }
            for (E e10 : elements) {
                a(e10);
            }
            return this;
        }

        @Override // com.google.common.collect.g6.a, com.google.common.collect.g6.b
        @y5.a
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public a<E> i(Iterable<? extends E> elements) {
            elements.getClass();
            if (this.f83589e == null) {
                super.i(elements);
                return this;
            }
            Iterator<? extends E> it = elements.iterator();
            while (it.hasNext()) {
                a(it.next());
            }
            return this;
        }

        @Override // com.google.common.collect.g6.b
        @y5.a
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public a<E> j(Iterator<? extends E> elements) {
            elements.getClass();
            while (elements.hasNext()) {
                a(elements.next());
            }
            return this;
        }

        @Override // com.google.common.collect.g6.b
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public y6<E> l() {
            y6<E> y6VarX;
            int i10 = this.f82609c;
            if (i10 == 0) {
                return y6.J();
            }
            if (i10 == 1) {
                Object obj = this.f82608b[0];
                Objects.requireNonNull(obj);
                return y6.M(obj);
            }
            if (this.f83589e == null || y6.w(i10) != this.f83589e.length) {
                y6VarX = y6.x(this.f82609c, this.f82608b);
                this.f82609c = y6VarX.size();
            } else {
                Object[] objArrCopyOf = y6.X(this.f82609c, this.f82608b.length) ? Arrays.copyOf(this.f82608b, this.f82609c) : this.f82608b;
                y6VarX = new o9<>(objArrCopyOf, this.f83590f, this.f83589e, r5.length - 1, this.f82609c);
            }
            this.f82610d = true;
            this.f83589e = null;
            return y6VarX;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @y5.a
        a<E> p(a<E> other) {
            if (this.f83589e == null) {
                h(other.f82608b, other.f82609c);
                return this;
            }
            for (int i10 = 0; i10 < other.f82609c; i10++) {
                Object obj = other.f82608b[i10];
                Objects.requireNonNull(obj);
                a(obj);
            }
            return this;
        }

        a(int capacity, boolean makeHashTable) {
            super(capacity);
            if (makeHashTable) {
                this.f83589e = new Object[y6.w(capacity)];
            }
        }
    }

    /* JADX INFO: compiled from: ImmutableSet.java */
    @com.google.common.annotations.d
    private static class b implements Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f83591b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object[] f83592a;

        b(Object[] elements) {
            this.f83592a = elements;
        }

        Object a() {
            return y6.F(this.f83592a);
        }
    }

    y6() {
    }

    public static <E> y6<E> B(Collection<? extends E> elements) {
        if ((elements instanceof y6) && !(elements instanceof SortedSet)) {
            y6<E> y6Var = (y6) elements;
            if (!y6Var.j()) {
                return y6Var;
            }
        }
        Object[] array = elements.toArray();
        return x(array.length, array);
    }

    public static <E> y6<E> E(Iterator<? extends E> elements) {
        if (!elements.hasNext()) {
            return o9.f83125o;
        }
        E next = elements.next();
        if (!elements.hasNext()) {
            return new z9(next);
        }
        a aVar = new a();
        aVar.a(next);
        aVar.d(elements);
        return aVar.e();
    }

    public static <E> y6<E> F(E[] elements) {
        int length = elements.length;
        return length != 0 ? length != 1 ? x(elements.length, (Object[]) elements.clone()) : new z9(elements[0]) : o9.f83125o;
    }

    public static <E> y6<E> J() {
        return o9.f83125o;
    }

    public static <E> y6<E> M(E e12) {
        return new z9(e12);
    }

    public static <E> y6<E> O(E e12, E e22) {
        return x(2, e12, e22);
    }

    public static <E> y6<E> Q(E e12, E e22, E e32) {
        return x(3, e12, e22, e32);
    }

    public static <E> y6<E> S(E e12, E e22, E e32, E e42) {
        return x(4, e12, e22, e32, e42);
    }

    public static <E> y6<E> T(E e12, E e22, E e32, E e42, E e52) {
        return x(5, e12, e22, e32, e42, e52);
    }

    @SafeVarargs
    public static <E> y6<E> U(E e12, E e22, E e32, E e42, E e52, E e62, E... others) {
        com.google.common.base.j0.e(others.length <= 2147483641, "the total number of elements must fit in an int");
        int length = others.length + 6;
        Object[] objArr = new Object[length];
        objArr[0] = e12;
        objArr[1] = e22;
        objArr[2] = e32;
        objArr[3] = e42;
        objArr[4] = e52;
        objArr[5] = e62;
        System.arraycopy(others, 0, objArr, 6, others.length);
        return x(length, objArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean X(int actualUnique, int expectedUnique) {
        return actualUnique < (expectedUnique >> 1) + (expectedUnique >> 2);
    }

    @c6
    public static <E> Collector<E, ?, y6<E>> Y() {
        return y2.S();
    }

    @com.google.common.annotations.d
    private void m(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <E> a<E> s() {
        return new a<>();
    }

    public static <E> a<E> t(int expectedSize) {
        a3.b(expectedSize, "expectedSize");
        return new a<>(expectedSize, true);
    }

    @com.google.common.annotations.e
    static int w(int setSize) {
        int iMax = Math.max(setSize, 2);
        if (iMax >= f83586g) {
            com.google.common.base.j0.e(iMax < 1073741824, "collection too large");
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (((double) iHighestOneBit) * f83585f < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> y6<E> x(int n10, Object... elements) {
        if (n10 == 0) {
            return o9.f83125o;
        }
        if (n10 == 1) {
            Object obj = elements[0];
            Objects.requireNonNull(obj);
            return new z9(obj);
        }
        int iW = w(n10);
        Object[] objArr = new Object[iW];
        int i10 = iW - 1;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < n10; i13++) {
            Object obj2 = elements[i13];
            w8.a(obj2, i13);
            int iHashCode = obj2.hashCode();
            int iC = b6.c(iHashCode);
            while (true) {
                int i14 = iC & i10;
                Object obj3 = objArr[i14];
                if (obj3 == null) {
                    elements[i12] = obj2;
                    objArr[i14] = obj2;
                    i11 += iHashCode;
                    i12++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                iC++;
            }
        }
        Arrays.fill(elements, i12, n10, (Object) null);
        if (i12 == 1) {
            Object obj4 = elements[0];
            Objects.requireNonNull(obj4);
            return new z9(obj4);
        }
        if (w(i12) < iW / 2) {
            return x(i12, elements);
        }
        if (X(i12, elements.length)) {
            elements = Arrays.copyOf(elements, i12);
        }
        return new o9(elements, i11, objArr, i10, i12);
    }

    public static <E> y6<E> z(Iterable<? extends E> elements) {
        return elements instanceof Collection ? B((Collection) elements) : E(elements.iterator());
    }

    k6<E> G() {
        return k6.o(toArray());
    }

    boolean I() {
        return this instanceof a4;
    }

    @Override // com.google.common.collect.g6
    public k6<E> b() {
        k6<E> k6Var = this.f83588d;
        if (k6Var != null) {
            return k6Var;
        }
        k6<E> k6VarG = G();
        this.f83588d = k6VarG;
        return k6VarG;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(@tb.a Object object) {
        if (object == this) {
            return true;
        }
        if ((object instanceof y6) && I() && ((y6) object).I() && hashCode() != object.hashCode()) {
            return false;
        }
        return y9.g(this, object);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return y9.k(this);
    }

    @Override // com.google.common.collect.g6, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet, com.google.common.collect.ba
    /* JADX INFO: renamed from: l */
    public abstract mb<E> iterator();

    @Override // com.google.common.collect.g6
    @com.google.common.annotations.d
    Object n() {
        return new b(toArray());
    }
}