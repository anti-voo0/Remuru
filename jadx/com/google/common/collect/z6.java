package com.google.common.collect;

import com.google.common.collect.g6;
import com.google.common.collect.i7;
import com.google.common.collect.m6;
import com.google.common.collect.q6;
import com.google.common.collect.w9;
import com.google.common.collect.y6;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Stream;

/* JADX INFO: compiled from: ImmutableSetMultimap.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true, serializable = true)
public class z6<K, V> extends q6<K, V> implements x9<K, V> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    private static final long f83653l = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final transient y6<V> f83654i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @f7.j
    @z5.b
    @tb.a
    private transient z6<V, K> f83655j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @f7.j
    @z5.b
    @tb.a
    private transient y6<Map.Entry<K, V>> f83656k;

    /* JADX INFO: compiled from: ImmutableSetMultimap.java */
    public static final class a<K, V> extends q6.c<K, V> {
        public a() {
        }

        @Override // com.google.common.collect.q6.c
        @y5.a
        q6.c b(q6.c other) {
            super.b(other);
            return this;
        }

        @Override // com.google.common.collect.q6.c
        int d(int defaultExpectedValues, Iterable<?> values) {
            return values instanceof Set ? Math.max(defaultExpectedValues, ((Set) values).size()) : defaultExpectedValues;
        }

        @Override // com.google.common.collect.q6.c
        @y5.a
        public q6.c e(int expectedValuesPerKey) {
            super.e(expectedValuesPerKey);
            return this;
        }

        @Override // com.google.common.collect.q6.c
        g6.b<V> f(int expectedSize) {
            Comparator<? super V> comparator = this.f83187c;
            return comparator == null ? y6.t(expectedSize) : new i7.a(comparator, expectedSize);
        }

        @Override // com.google.common.collect.q6.c
        @y5.a
        public q6.c g(Comparator keyComparator) {
            super.g(keyComparator);
            return this;
        }

        @Override // com.google.common.collect.q6.c
        @y5.a
        public q6.c h(Comparator valueComparator) {
            super.h(valueComparator);
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.q6.c
        @y5.a
        public q6.c i(Object key, Object value) {
            super.i(key, value);
            return this;
        }

        @Override // com.google.common.collect.q6.c
        @y5.a
        public q6.c j(Map.Entry entry) {
            super.j(entry);
            return this;
        }

        @Override // com.google.common.collect.q6.c
        @y5.a
        public /* bridge */ /* synthetic */ q6.c k(j8 multimap) {
            v(multimap);
            return this;
        }

        @Override // com.google.common.collect.q6.c
        @y5.a
        public q6.c l(Iterable entries) {
            super.l(entries);
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.q6.c
        @y5.a
        public q6.c m(Object key, Iterable values) {
            super.m(key, values);
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.q6.c
        @y5.a
        public /* bridge */ /* synthetic */ q6.c n(Object key, Object[] values) {
            y(key, values);
            return this;
        }

        @Override // com.google.common.collect.q6.c
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public z6<K, V> a() {
            Map<K, g6.b<V>> map = this.f83185a;
            if (map == null) {
                return c4.f82469m;
            }
            Collection collectionEntrySet = map.entrySet();
            Comparator<? super K> comparator = this.f83186b;
            if (comparator != null) {
                collectionEntrySet = z8.v(comparator).g0().C(collectionEntrySet);
            }
            return z6.T(collectionEntrySet, this.f83187c);
        }

        @y5.a
        a<K, V> p(q6.c<K, V> other) {
            super.b(other);
            return this;
        }

        @y5.a
        public a<K, V> q(int expectedValuesPerKey) {
            super.e(expectedValuesPerKey);
            return this;
        }

        @y5.a
        public a<K, V> r(Comparator<? super K> keyComparator) {
            super.g(keyComparator);
            return this;
        }

        @y5.a
        public a<K, V> s(Comparator<? super V> valueComparator) {
            super.h(valueComparator);
            return this;
        }

        @y5.a
        public a<K, V> t(K key, V value) {
            super.i(key, value);
            return this;
        }

        @y5.a
        public a<K, V> u(Map.Entry<? extends K, ? extends V> entry) {
            super.j(entry);
            return this;
        }

        @y5.a
        public a<K, V> v(j8<? extends K, ? extends V> multimap) {
            for (Map.Entry<? extends K, Collection<? extends V>> entry : multimap.e().entrySet()) {
                super.m(entry.getKey(), entry.getValue());
            }
            return this;
        }

        @y5.a
        public a<K, V> w(Iterable<? extends Map.Entry<? extends K, ? extends V>> entries) {
            super.l(entries);
            return this;
        }

        @y5.a
        public a<K, V> x(K key, Iterable<? extends V> values) {
            super.m(key, values);
            return this;
        }

        @y5.a
        public a<K, V> y(K key, V... values) {
            super.m(key, Arrays.asList(values));
            return this;
        }

        a(int expectedKeys) {
            super(expectedKeys);
        }
    }

    /* JADX INFO: compiled from: ImmutableSetMultimap.java */
    private static final class b<K, V> extends y6<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @f7.m
        private final transient z6<K, V> f83657i;

        b(z6<K, V> multimap) {
            this.f83657i = multimap;
        }

        @Override // com.google.common.collect.g6, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tb.a Object object) {
            if (!(object instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) object;
            return this.f83657i.F4(entry.getKey(), entry.getValue());
        }

        @Override // com.google.common.collect.y6, com.google.common.collect.g6, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet, com.google.common.collect.ba
        public Iterator iterator() {
            return this.f83657i.j();
        }

        @Override // com.google.common.collect.g6
        boolean j() {
            return false;
        }

        @Override // com.google.common.collect.y6, com.google.common.collect.g6
        /* JADX INFO: renamed from: l */
        public mb<Map.Entry<K, V>> iterator() {
            return this.f83657i.j();
        }

        @Override // com.google.common.collect.y6, com.google.common.collect.g6
        @com.google.common.annotations.c
        @com.google.common.annotations.d
        Object n() {
            return super.n();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f83657i.size();
        }
    }

    /* JADX INFO: compiled from: ImmutableSetMultimap.java */
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final w9.b<? super z6<?, ?>> f83658a = w9.a(z6.class, "emptySet");

        private c() {
        }
    }

    z6(m6<K, y6<V>> map, int size, @tb.a Comparator<? super V> valueComparator) {
        super(map, size);
        this.f83654i = Q(valueComparator);
    }

    public static <K, V> a<K, V> L() {
        return new a<>();
    }

    public static <K, V> a<K, V> M(int expectedKeys) {
        a3.b(expectedKeys, "expectedKeys");
        return new a<>(expectedKeys);
    }

    public static <K, V> z6<K, V> N(j8<? extends K, ? extends V> multimap) {
        return O(multimap, null);
    }

    private static <K, V> z6<K, V> O(j8<? extends K, ? extends V> multimap, @tb.a Comparator<? super V> valueComparator) {
        multimap.getClass();
        if (multimap.isEmpty() && valueComparator == null) {
            return c4.f82469m;
        }
        if (multimap instanceof z6) {
            z6<K, V> z6Var = (z6) multimap;
            if (!z6Var.x()) {
                return z6Var;
            }
        }
        return U(multimap.e().entrySet(), valueComparator);
    }

    public static <K, V> z6<K, V> P(Iterable<? extends Map.Entry<? extends K, ? extends V>> entries) {
        a aVar = new a();
        aVar.w(entries);
        return aVar.a();
    }

    private static <V> y6<V> Q(@tb.a Comparator<? super V> valueComparator) {
        return valueComparator == null ? y6.J() : i7.u0(valueComparator);
    }

    @c6
    public static <T, K, V> Collector<T, ?, z6<K, V>> S(Function<? super T, ? extends K> keyFunction, Function<? super T, ? extends Stream<? extends V>> valuesFunction) {
        return y2.E(keyFunction, valuesFunction);
    }

    static <K, V> z6<K, V> T(Collection<? extends Map.Entry<K, g6.b<V>>> mapEntries, @tb.a Comparator<? super V> valueComparator) {
        if (mapEntries.isEmpty()) {
            return c4.f82469m;
        }
        m6.b bVar = new m6.b(mapEntries.size());
        int size = 0;
        for (Map.Entry<K, g6.b<V>> entry : mapEntries) {
            K key = entry.getKey();
            y6 y6VarI0 = i0(valueComparator, ((y6.a) entry.getValue()).l());
            if (!y6VarI0.isEmpty()) {
                bVar.i(key, y6VarI0);
                size = y6VarI0.size() + size;
            }
        }
        return new z6<>(bVar.d(), size, valueComparator);
    }

    static <K, V> z6<K, V> U(Collection<? extends Map.Entry<? extends K, ? extends Collection<? extends V>>> mapEntries, @tb.a Comparator<? super V> valueComparator) {
        if (mapEntries.isEmpty()) {
            return c4.f82469m;
        }
        m6.b bVar = new m6.b(mapEntries.size());
        int size = 0;
        for (Map.Entry<? extends K, ? extends Collection<? extends V>> entry : mapEntries) {
            K key = entry.getKey();
            y6 y6VarI0 = i0(valueComparator, entry.getValue());
            if (!y6VarI0.isEmpty()) {
                bVar.i(key, y6VarI0);
                size = y6VarI0.size() + size;
            }
        }
        return new z6<>(bVar.d(), size, valueComparator);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private z6<V, K> X() {
        a aVar = new a();
        mb it = entries().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            aVar.t(entry.getValue(), entry.getKey());
        }
        z6<V, K> z6VarA = aVar.a();
        z6VarA.f83655j = this;
        return z6VarA;
    }

    public static <K, V> z6<K, V> Y() {
        return c4.f82469m;
    }

    public static <K, V> z6<K, V> Z(K k12, V v12) {
        a aVar = new a();
        aVar.t(k12, v12);
        return aVar.a();
    }

    public static <K, V> z6<K, V> a0(K k12, V v12, K k22, V v22) {
        a aVar = new a();
        aVar.t(k12, v12);
        aVar.t(k22, v22);
        return aVar.a();
    }

    public static <K, V> z6<K, V> b0(K k12, V v12, K k22, V v22, K k32, V v32) {
        a aVar = new a();
        aVar.t(k12, v12);
        aVar.t(k22, v22);
        aVar.t(k32, v32);
        return aVar.a();
    }

    public static <K, V> z6<K, V> c0(K k12, V v12, K k22, V v22, K k32, V v32, K k42, V v42) {
        a aVar = new a();
        aVar.t(k12, v12);
        aVar.t(k22, v22);
        aVar.t(k32, v32);
        aVar.t(k42, v42);
        return aVar.a();
    }

    public static <K, V> z6<K, V> d0(K k12, V v12, K k22, V v22, K k32, V v32, K k42, V v42, K k52, V v52) {
        a aVar = new a();
        aVar.t(k12, v12);
        aVar.t(k22, v22);
        aVar.t(k32, v32);
        aVar.t(k42, v42);
        aVar.t(k52, v52);
        return aVar.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    private void e0(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        Comparator comparator = (Comparator) stream.readObject();
        int i10 = stream.readInt();
        if (i10 < 0) {
            throw new InvalidObjectException(android.support.v4.media.a.a("Invalid key count ", i10));
        }
        m6.b bVar = new m6.b();
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            Object object = stream.readObject();
            Objects.requireNonNull(object);
            int i13 = stream.readInt();
            if (i13 <= 0) {
                throw new InvalidObjectException(android.support.v4.media.a.a("Invalid value count ", i13));
            }
            y6.a aVarJ0 = j0(comparator);
            for (int i14 = 0; i14 < i13; i14++) {
                Object object2 = stream.readObject();
                Objects.requireNonNull(object2);
                aVarJ0.a(object2);
            }
            y6 y6VarE = aVarJ0.l();
            if (y6VarE.size() != i13) {
                throw new InvalidObjectException(androidx.compose.runtime.d0.a("Duplicate key-value pairs exist for key ", object));
            }
            bVar.i(object, y6VarE);
            i11 += i13;
        }
        try {
            q6.e.f83191a.b(this, bVar.d());
            q6.e.f83192b.a(this, i11);
            c.f83658a.b(this, Q(comparator));
        } catch (IllegalArgumentException e10) {
            throw ((InvalidObjectException) new InvalidObjectException(e10.getMessage()).initCause(e10));
        }
    }

    @c6
    public static <T, K, V> Collector<T, ?, z6<K, V>> h0(Function<? super T, ? extends K> keyFunction, Function<? super T, ? extends V> valueFunction) {
        return y2.T(keyFunction, valueFunction);
    }

    private static <V> y6<V> i0(@tb.a Comparator<? super V> valueComparator, Collection<? extends V> values) {
        return valueComparator == null ? y6.B(values) : i7.j0(valueComparator, values);
    }

    private static <V> y6.a<V> j0(@tb.a Comparator<? super V> valueComparator) {
        return valueComparator == null ? new y6.a<>() : new i7.a(valueComparator);
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    private void k0(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        stream.writeObject(W0());
        w9.j(this, stream);
    }

    @Override // com.google.common.collect.q6
    @Deprecated
    @y5.a
    @y5.e("Always throws UnsupportedOperationException")
    public g6 H(@tb.a Object key) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.q6
    @Deprecated
    @y5.a
    @y5.e("Always throws UnsupportedOperationException")
    public g6 I(Object key, Iterable values) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.q6
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public y6<Map.Entry<K, V>> entries() {
        y6<Map.Entry<K, V>> y6Var = this.f83656k;
        if (y6Var != null) {
            return y6Var;
        }
        b bVar = new b(this);
        this.f83656k = bVar;
        return bVar;
    }

    @Override // com.google.common.collect.q6
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public y6<V> v(K key) {
        return (y6) com.google.common.base.b0.a((y6) this.f83176f.get(key), this.f83654i);
    }

    @Override // com.google.common.collect.q6
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public z6<V, K> w() {
        z6<V, K> z6Var = this.f83655j;
        if (z6Var != null) {
            return z6Var;
        }
        z6<V, K> z6VarX = X();
        this.f83655j = z6VarX;
        return z6VarX;
    }

    @tb.a
    Comparator<? super V> W0() {
        y6<V> y6Var = this.f83654i;
        if (y6Var instanceof i7) {
            return ((i7) y6Var).comparator();
        }
        return null;
    }

    @Override // com.google.common.collect.q6, com.google.common.collect.j8, com.google.common.collect.v7
    @Deprecated
    @y5.a
    @y5.e("Always throws UnsupportedOperationException")
    public Collection b(@tb.a Object key) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.q6, com.google.common.collect.h, com.google.common.collect.j8, com.google.common.collect.v7
    @Deprecated
    @y5.a
    @y5.e("Always throws UnsupportedOperationException")
    public Collection c(Object key, Iterable values) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    @y5.a
    @y5.e("Always throws UnsupportedOperationException")
    public final y6<V> f0(@tb.a Object key) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    @y5.a
    @y5.e("Always throws UnsupportedOperationException")
    public final y6<V> g0(K key, Iterable<? extends V> values) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.q6, com.google.common.collect.j8, com.google.common.collect.v7
    @Deprecated
    @y5.a
    @y5.e("Always throws UnsupportedOperationException")
    public Set b(@tb.a Object key) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.q6, com.google.common.collect.h, com.google.common.collect.j8, com.google.common.collect.v7
    @Deprecated
    @y5.a
    @y5.e("Always throws UnsupportedOperationException")
    public Set c(Object key, Iterable values) {
        throw new UnsupportedOperationException();
    }
}