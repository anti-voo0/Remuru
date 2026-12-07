package com.google.common.collect;

import com.google.common.collect.g6;
import com.google.common.collect.p8;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.function.ToIntFunction;
import java.util.stream.Collector;

/* JADX INFO: compiled from: ImmutableMultiset.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true, serializable = true)
public abstract class s6<E> extends t6<E> implements p8<E> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f83292f = 912559;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @z5.b
    @tb.a
    private transient k6<E> f83293d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @z5.b
    @tb.a
    private transient y6<p8.a<E>> f83294e;

    /* JADX INFO: compiled from: ImmutableMultiset.java */
    class a extends mb<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f83295a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.a
        E f83296b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Iterator f83297c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ s6 f83298d;

        a(final s6 this$0, final Iterator val$entryIterator) {
            this.f83297c = val$entryIterator;
            this.f83298d = this$0;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f83295a > 0 || this.f83297c.hasNext();
        }

        @Override // java.util.Iterator
        public E next() {
            if (this.f83295a <= 0) {
                p8.a aVar = (p8.a) this.f83297c.next();
                this.f83296b = (E) aVar.a();
                this.f83295a = aVar.getCount();
            }
            this.f83295a--;
            E e10 = this.f83296b;
            Objects.requireNonNull(e10);
            return e10;
        }
    }

    /* JADX INFO: compiled from: ImmutableMultiset.java */
    public static class b<E> extends g6.b<E> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.a
        x8<E> f83299b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f83300c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f83301d;

        public b() {
            this(4);
        }

        @tb.a
        static <T> x8<T> n(Iterable<T> iterable) {
            if (iterable instanceof n9) {
                return ((n9) iterable).f83078g;
            }
            if (iterable instanceof f) {
                return ((f) iterable).f82564c;
            }
            return null;
        }

        @Override // com.google.common.collect.g6.b
        @y5.a
        public b<E> g(E element) {
            return k(element, 1);
        }

        @Override // com.google.common.collect.g6.b
        @y5.a
        public b<E> h(E... elements) {
            super.h(elements);
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.g6.b
        @y5.a
        public b<E> i(Iterable<? extends E> elements) {
            Objects.requireNonNull(this.f83299b);
            if (!(elements instanceof p8)) {
                super.i(elements);
                return this;
            }
            p8 p8Var = (p8) elements;
            x8 x8VarN = n(p8Var);
            if (x8VarN != null) {
                x8<E> x8Var = this.f83299b;
                x8Var.e(Math.max(x8Var.D(), x8VarN.D()));
                for (int iF = x8VarN.f(); iF >= 0; iF = x8VarN.t(iF)) {
                    k(x8VarN.j(iF), x8VarN.l(iF));
                }
            } else {
                Set<p8.a<E>> setEntrySet = p8Var.entrySet();
                x8<E> x8Var2 = this.f83299b;
                x8Var2.e(Math.max(x8Var2.D(), setEntrySet.size()));
                for (p8.a<E> aVar : p8Var.entrySet()) {
                    k(aVar.a(), aVar.getCount());
                }
            }
            return this;
        }

        @Override // com.google.common.collect.g6.b
        @y5.a
        public b<E> j(Iterator<? extends E> elements) {
            super.j(elements);
            return this;
        }

        @y5.a
        public b<E> k(E element, int occurrences) {
            Objects.requireNonNull(this.f83299b);
            if (occurrences == 0) {
                return this;
            }
            if (this.f83300c) {
                this.f83299b = new x8<>(this.f83299b);
                this.f83301d = false;
            }
            this.f83300c = false;
            element.getClass();
            x8<E> x8Var = this.f83299b;
            x8Var.v(element, occurrences + x8Var.g(element));
            return this;
        }

        @Override // com.google.common.collect.g6.b
        public s6<E> l() {
            Objects.requireNonNull(this.f83299b);
            if (this.f83299b.D() == 0) {
                return s6.J();
            }
            if (this.f83301d) {
                this.f83299b = new x8<>(this.f83299b);
                this.f83301d = false;
            }
            this.f83300c = true;
            return new n9(this.f83299b);
        }

        @y5.a
        public b<E> m(E element, int count) {
            Objects.requireNonNull(this.f83299b);
            if (count == 0 && !this.f83301d) {
                this.f83299b = new y8(this.f83299b);
                this.f83301d = true;
            } else if (this.f83300c) {
                this.f83299b = new x8<>(this.f83299b);
                this.f83301d = false;
            }
            this.f83300c = false;
            element.getClass();
            if (count == 0) {
                this.f83299b.w(element);
                return this;
            }
            this.f83299b.v(element, count);
            return this;
        }

        b(int estimatedDistinct) {
            this.f83300c = false;
            this.f83301d = false;
            this.f83299b = new x8<>(estimatedDistinct);
        }

        b(boolean forSubtype) {
            this.f83300c = false;
            this.f83301d = false;
            this.f83299b = null;
        }
    }

    /* JADX INFO: compiled from: ImmutableMultiset.java */
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    static class d<E> implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final s6<E> f83304a;

        d(s6<E> multiset) {
            this.f83304a = multiset;
        }

        Object a() {
            return this.f83304a.entrySet();
        }
    }

    s6() {
    }

    private y6<p8.a<E>> B() {
        return isEmpty() ? o9.f83125o : new c(this, null);
    }

    private static /* synthetic */ int I(Object obj) {
        return 1;
    }

    public static <E> s6<E> J() {
        return n9.f83077j;
    }

    public static <E> s6<E> M(E e12) {
        return s(e12);
    }

    public static <E> s6<E> O(E e12, E e22) {
        return s(e12, e22);
    }

    public static <E> s6<E> Q(E e12, E e22, E e32) {
        return s(e12, e22, e32);
    }

    public static <E> s6<E> S(E e12, E e22, E e32, E e42) {
        return s(e12, e22, e32, e42);
    }

    public static <E> s6<E> T(E e12, E e22, E e32, E e42, E e52) {
        return s(e12, e22, e32, e42, e52);
    }

    public static <E> s6<E> U(E e12, E e22, E e32, E e42, E e52, E e62, E... others) {
        b bVar = new b(4);
        bVar.k(e12, 1);
        bVar.k(e22, 1);
        return bVar.g(e32).g(e42).g(e52).g(e62).h(others).l();
    }

    @c6
    public static <E> Collector<E, ?, s6<E>> X() {
        return y2.P(Function.identity(), new r6());
    }

    @c6
    public static <T, E> Collector<T, ?, s6<E>> Y(Function<? super T, ? extends E> elementFunction, ToIntFunction<? super T> countFunction) {
        return y2.P(elementFunction, countFunction);
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    private void m(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static /* synthetic */ int o(Object obj) {
        return 1;
    }

    public static <E> b<E> q() {
        return new b<>(4);
    }

    private static <E> s6<E> s(E... elements) {
        b bVar = new b(4);
        bVar.h(elements);
        return bVar.l();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <E> s6<E> t(Collection<? extends p8.a<? extends E>> entries) {
        b bVar = new b(entries.size());
        for (p8.a<? extends E> aVar : entries) {
            bVar.k(aVar.a(), aVar.getCount());
        }
        return bVar.l();
    }

    public static <E> s6<E> w(Iterable<? extends E> elements) {
        if (elements instanceof s6) {
            s6<E> s6Var = (s6) elements;
            if (!s6Var.j()) {
                return s6Var;
            }
        }
        b bVar = new b(q8.l(elements));
        bVar.i(elements);
        return bVar.l();
    }

    public static <E> s6<E> x(Iterator<? extends E> elements) {
        b bVar = new b(4);
        bVar.j(elements);
        return bVar.l();
    }

    public static <E> s6<E> z(E[] elements) {
        return s(elements);
    }

    @Override // com.google.common.collect.p8
    /* JADX INFO: renamed from: E */
    public abstract y6<E> d();

    @Override // com.google.common.collect.p8
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public y6<p8.a<E>> entrySet() {
        y6<p8.a<E>> y6Var = this.f83294e;
        if (y6Var != null) {
            return y6Var;
        }
        y6<p8.a<E>> y6VarB = B();
        this.f83294e = y6VarB;
        return y6VarB;
    }

    @Override // com.google.common.collect.p8
    @Deprecated
    @y5.a
    @y5.e("Always throws UnsupportedOperationException")
    public final int F1(E element, int occurrences) {
        throw new UnsupportedOperationException();
    }

    abstract p8.a<E> G(int index);

    @Override // com.google.common.collect.p8
    @Deprecated
    @y5.a
    @y5.e("Always throws UnsupportedOperationException")
    public final int P2(E element, int count) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.p8
    @Deprecated
    @y5.a
    @y5.e("Always throws UnsupportedOperationException")
    public final int P3(@tb.a Object element, int occurrences) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.p8
    @Deprecated
    @y5.a
    @y5.e("Always throws UnsupportedOperationException")
    public final boolean U1(E element, int oldCount, int newCount) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.g6
    public k6<E> b() {
        k6<E> k6Var = this.f83293d;
        if (k6Var != null) {
            return k6Var;
        }
        k6<E> k6VarB = super.b();
        this.f83293d = k6VarB;
        return k6VarB;
    }

    @Override // com.google.common.collect.g6
    @com.google.common.annotations.c
    int c(Object[] dst, int offset) {
        mb<p8.a<E>> it = entrySet().iterator();
        while (it.hasNext()) {
            p8.a<E> next = it.next();
            Arrays.fill(dst, offset, next.getCount() + offset, next.a());
            offset += next.getCount();
        }
        return offset;
    }

    @Override // com.google.common.collect.g6, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@tb.a Object object) {
        return o4(object) > 0;
    }

    @Override // java.util.Collection, com.google.common.collect.p8
    public boolean equals(@tb.a Object object) {
        return q8.i(this, object);
    }

    @Override // java.util.Collection, com.google.common.collect.p8
    public int hashCode() {
        return y9.k(entrySet());
    }

    @Override // com.google.common.collect.g6, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet, com.google.common.collect.ba
    /* JADX INFO: renamed from: l */
    public mb<E> iterator() {
        return new a(this, entrySet().iterator());
    }

    @Override // com.google.common.collect.g6
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    abstract Object n();

    @Override // java.util.AbstractCollection, com.google.common.collect.p8
    public String toString() {
        return entrySet().toString();
    }

    /* JADX INFO: compiled from: ImmutableMultiset.java */
    private final class c extends k7<p8.a<E>> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @com.google.common.annotations.d
        private static final long f83302j = 0;

        private c() {
        }

        @com.google.common.annotations.c
        @com.google.common.annotations.d
        private void m(ObjectInputStream stream) throws InvalidObjectException {
            throw new InvalidObjectException("Use EntrySetSerializedForm");
        }

        p8.a<E> a0(int index) {
            return s6.this.G(index);
        }

        @Override // com.google.common.collect.g6, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tb.a Object o10) {
            if (o10 instanceof p8.a) {
                p8.a aVar = (p8.a) o10;
                if (aVar.getCount() > 0 && s6.this.o4(aVar.a()) == aVar.getCount()) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.collect.k7
        Object get(int index) {
            return s6.this.G(index);
        }

        @Override // com.google.common.collect.y6, java.util.Collection, java.util.Set
        public int hashCode() {
            return s6.this.hashCode();
        }

        @Override // com.google.common.collect.g6
        boolean j() {
            return s6.this.j();
        }

        @Override // com.google.common.collect.k7, com.google.common.collect.y6, com.google.common.collect.g6
        @com.google.common.annotations.c
        @com.google.common.annotations.d
        Object n() {
            return new d(s6.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return s6.this.d().size();
        }

        /* synthetic */ c(s6 s6Var, a aVar) {
            this();
        }
    }
}