package com.google.common.collect;

import com.google.common.collect.o7;
import com.google.common.collect.w7;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.SortedSet;

/* JADX INFO: compiled from: FluentIterable.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true)
public abstract class r4<E> implements Iterable<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.common.base.e0<Iterable<E>> f83246a;

    /* JADX INFO: compiled from: FluentIterable.java */
    class a extends r4<E> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Iterable f83247b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Iterable iterable, final Iterable val$iterable) {
            super(iterable);
            this.f83247b = val$iterable;
        }

        @Override // java.lang.Iterable
        public Iterator<E> iterator() {
            return this.f83247b.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: FluentIterable.java */
    class b<T> extends r4<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Iterable f83248b;

        b(final Iterable val$inputs) {
            this.f83248b = val$inputs;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return new o7.l(new o7.g(this.f83248b.iterator(), new s4()));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: FluentIterable.java */
    class c<T> extends r4<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Iterable[] f83249b;

        /* JADX INFO: compiled from: FluentIterable.java */
        class a extends com.google.common.collect.b<Iterator<? extends T>> {
            a(int size) {
                super(size, 0);
            }

            @Override // com.google.common.collect.b
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Iterator<? extends T> a(int i10) {
                return c.this.f83249b[i10].iterator();
            }
        }

        c(final Iterable[] val$inputs) {
            this.f83249b = val$inputs;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return new o7.l(new a(this.f83249b.length));
        }
    }

    /* JADX INFO: compiled from: FluentIterable.java */
    private static class d<E> implements com.google.common.base.t<Iterable<E>, r4<E>> {
        private d() {
        }

        @Override // com.google.common.base.t
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public r4<E> apply(Iterable<E> fromObject) {
            return r4.E(fromObject);
        }
    }

    protected r4() {
        this.f83246a = com.google.common.base.e0.a();
    }

    @y5.l(replacement = "checkNotNull(iterable)", staticImports = {"com.google.common.base.Preconditions.checkNotNull"})
    @Deprecated
    public static <E> r4<E> B(r4<E> iterable) {
        iterable.getClass();
        return iterable;
    }

    public static <E> r4<E> E(final Iterable<E> iterable) {
        return iterable instanceof r4 ? (r4) iterable : new a(iterable, iterable);
    }

    public static <E> r4<E> F(E[] elements) {
        return E(Arrays.asList(elements));
    }

    private Iterable<E> G() {
        return this.f83246a.i(this);
    }

    public static <E> r4<E> Q() {
        return E(Collections.EMPTY_LIST);
    }

    public static <E> r4<E> S(@a9 E element, E... elements) {
        return E(new w7.e(element, elements));
    }

    public static <T> r4<T> i(final Iterable<? extends Iterable<? extends T>> inputs) {
        inputs.getClass();
        return new b(inputs);
    }

    public static <T> r4<T> j(Iterable<? extends T> a10, Iterable<? extends T> b10) {
        return o(a10, b10);
    }

    public static <T> r4<T> l(Iterable<? extends T> a10, Iterable<? extends T> b10, Iterable<? extends T> c10) {
        return o(a10, b10, c10);
    }

    public static <T> r4<T> m(Iterable<? extends T> a10, Iterable<? extends T> b10, Iterable<? extends T> c10, Iterable<? extends T> d10) {
        return o(a10, b10, c10, d10);
    }

    @SafeVarargs
    public static <T> r4<T> n(Iterable<? extends T>... inputs) {
        return o((Iterable[]) Arrays.copyOf(inputs, inputs.length));
    }

    private static <T> r4<T> o(final Iterable<? extends T>... inputs) {
        for (Iterable<? extends T> iterable : inputs) {
            iterable.getClass();
        }
        return new c(inputs);
    }

    public final <K> l6<K, E> I(com.google.common.base.t<? super E, K> keyFunction) {
        return m8.s(G(), keyFunction);
    }

    public final String J(com.google.common.base.a0 joiner) {
        joiner.getClass();
        return joiner.m(iterator());
    }

    public final com.google.common.base.e0<E> M() {
        E next;
        Iterable<E> iterableG = G();
        if (iterableG instanceof List) {
            List list = (List) iterableG;
            return list.isEmpty() ? com.google.common.base.e0.a() : com.google.common.base.e0.f(list.get(list.size() - 1));
        }
        Iterator<E> it = iterableG.iterator();
        if (!it.hasNext()) {
            return com.google.common.base.e0.a();
        }
        if (iterableG instanceof SortedSet) {
            return com.google.common.base.e0.f(((SortedSet) iterableG).last());
        }
        do {
            next = it.next();
        } while (it.hasNext());
        return com.google.common.base.e0.f(next);
    }

    public final r4<E> O(int maxSize) {
        return E(n7.D(G(), maxSize));
    }

    public final r4<E> T(int numberToSkip) {
        return E(n7.N(G(), numberToSkip));
    }

    @com.google.common.annotations.c
    public final E[] U(Class<E> cls) {
        return (E[]) n7.Q(G(), cls);
    }

    public final k6<E> X() {
        return k6.x(G());
    }

    public final <V> m6<E, V> Y(com.google.common.base.t<? super E, V> valueFunction) {
        return a8.w0(G(), valueFunction);
    }

    public final s6<E> a0() {
        return s6.w(G());
    }

    public final boolean b(com.google.common.base.k0<? super E> predicate) {
        return n7.b(G(), predicate);
    }

    public final boolean c(com.google.common.base.k0<? super E> predicate) {
        return n7.c(G(), predicate);
    }

    public final y6<E> c0() {
        return y6.z(G());
    }

    public final boolean contains(@tb.a Object target) {
        return n7.k(G(), target);
    }

    public final r4<E> e(Iterable<? extends E> other) {
        return j(G(), other);
    }

    public final k6<E> e0(Comparator<? super E> comparator) {
        return z8.v(comparator).C(G());
    }

    public final r4<E> f(E... elements) {
        return j(G(), Arrays.asList(elements));
    }

    public final i7<E> f0(Comparator<? super E> comparator) {
        return i7.i0(comparator, G());
    }

    @a9
    public final E get(int i10) {
        return (E) n7.t(G(), i10);
    }

    public final <T> r4<T> h0(com.google.common.base.t<? super E, T> function) {
        return E(n7.T(G(), function));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> r4<T> i0(com.google.common.base.t<? super E, ? extends Iterable<? extends T>> function) {
        return i(h0(function));
    }

    public final boolean isEmpty() {
        return !G().iterator().hasNext();
    }

    public final <K> m6<K, E> j0(com.google.common.base.t<? super E, K> keyFunction) {
        return a8.G0(G(), keyFunction);
    }

    @y5.a
    public final <C extends Collection<? super E>> C q(C collection) {
        collection.getClass();
        Iterable<E> iterableG = G();
        if (iterableG instanceof Collection) {
            collection.addAll((Collection) iterableG);
            return collection;
        }
        Iterator<E> it = iterableG.iterator();
        while (it.hasNext()) {
            collection.add(it.next());
        }
        return collection;
    }

    public final r4<E> s() {
        return E(n7.l(G()));
    }

    public final int size() {
        return n7.M(G());
    }

    public final r4<E> t(com.google.common.base.k0<? super E> predicate) {
        return E(n7.o(G(), predicate));
    }

    public String toString() {
        return n7.S(G());
    }

    @com.google.common.annotations.c
    public final <T> r4<T> w(Class<T> type) {
        return E(n7.p(G(), type));
    }

    public final com.google.common.base.e0<E> x() {
        Iterator<E> it = G().iterator();
        return it.hasNext() ? com.google.common.base.e0.f(it.next()) : com.google.common.base.e0.a();
    }

    public final com.google.common.base.e0<E> z(com.google.common.base.k0<? super E> predicate) {
        return n7.U(G(), predicate);
    }

    r4(Iterable<E> iterable) {
        this.f83246a = com.google.common.base.e0.f(iterable);
    }
}