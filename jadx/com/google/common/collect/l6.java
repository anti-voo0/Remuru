package com.google.common.collect;

import com.google.common.collect.g6;
import com.google.common.collect.k6;
import com.google.common.collect.m6;
import com.google.common.collect.q6;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Stream;

/* JADX INFO: compiled from: ImmutableListMultimap.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true, serializable = true)
public class l6<K, V> extends q6<K, V> implements v7<K, V> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    private static final long f82847j = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @f7.j
    @z5.b
    @tb.a
    private transient l6<V, K> f82848i;

    /* JADX INFO: compiled from: ImmutableListMultimap.java */
    public static final class a<K, V> extends q6.c<K, V> {
        public a() {
        }

        @Override // com.google.common.collect.q6.c
        public q6 a() {
            return (l6) super.a();
        }

        @Override // com.google.common.collect.q6.c
        @y5.a
        q6.c b(q6.c other) {
            super.b(other);
            return this;
        }

        @Override // com.google.common.collect.q6.c
        @y5.a
        public q6.c e(int expectedValuesPerKey) {
            super.e(expectedValuesPerKey);
            return this;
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
        public q6.c k(j8 multimap) {
            super.k(multimap);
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
        public q6.c n(Object key, Object[] values) {
            super.n(key, values);
            return this;
        }

        public l6<K, V> o() {
            return (l6) super.a();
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
            super.k(multimap);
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
            super.n(key, values);
            return this;
        }

        a(int expectedKeys) {
            super(expectedKeys);
        }
    }

    l6(m6<K, k6<V>> map, int size) {
        super(map, size);
    }

    public static <K, V> a<K, V> L() {
        return new a<>();
    }

    public static <K, V> a<K, V> M(int expectedKeys) {
        a3.b(expectedKeys, "expectedKeys");
        return new a<>(expectedKeys);
    }

    public static <K, V> l6<K, V> N(j8<? extends K, ? extends V> multimap) {
        if (multimap.isEmpty()) {
            return b4.f82396k;
        }
        if (multimap instanceof l6) {
            l6<K, V> l6Var = (l6) multimap;
            if (!l6Var.x()) {
                return l6Var;
            }
        }
        return R(multimap.e().entrySet(), null);
    }

    public static <K, V> l6<K, V> O(Iterable<? extends Map.Entry<? extends K, ? extends V>> entries) {
        a aVar = new a();
        aVar.w(entries);
        return aVar.o();
    }

    @c6
    public static <T, K, V> Collector<T, ?, l6<K, V>> P(Function<? super T, ? extends K> keyFunction, Function<? super T, ? extends Stream<? extends V>> valuesFunction) {
        return y2.D(keyFunction, valuesFunction);
    }

    static <K, V> l6<K, V> Q(Collection<? extends Map.Entry<K, g6.b<V>>> mapEntries, @tb.a Comparator<? super V> valueComparator) {
        if (mapEntries.isEmpty()) {
            return b4.f82396k;
        }
        m6.b bVar = new m6.b(mapEntries.size());
        int size = 0;
        for (Map.Entry<K, g6.b<V>> entry : mapEntries) {
            K key = entry.getKey();
            k6.a aVar = (k6.a) entry.getValue();
            k6 k6VarE = valueComparator == null ? aVar.l() : aVar.o(valueComparator);
            bVar.i(key, k6VarE);
            size += k6VarE.size();
        }
        return new l6<>(bVar.d(), size);
    }

    static <K, V> l6<K, V> R(Collection<? extends Map.Entry<? extends K, ? extends Collection<? extends V>>> mapEntries, @tb.a Comparator<? super V> valueComparator) {
        if (mapEntries.isEmpty()) {
            return b4.f82396k;
        }
        m6.b bVar = new m6.b(mapEntries.size());
        int size = 0;
        for (Map.Entry<? extends K, ? extends Collection<? extends V>> entry : mapEntries) {
            K key = entry.getKey();
            Collection<? extends V> value = entry.getValue();
            k6 k6VarZ = valueComparator == null ? k6.z(value) : k6.i0(valueComparator, value);
            if (!k6VarZ.isEmpty()) {
                bVar.i(key, k6VarZ);
                size = k6VarZ.size() + size;
            }
        }
        return new l6<>(bVar.d(), size);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private l6<V, K> U() {
        a aVar = new a();
        mb it = entries().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            aVar.t(entry.getValue(), entry.getKey());
        }
        l6<V, K> l6VarO = aVar.o();
        l6VarO.f82848i = this;
        return l6VarO;
    }

    public static <K, V> l6<K, V> V() {
        return b4.f82396k;
    }

    public static <K, V> l6<K, V> W(K k12, V v12) {
        a aVar = new a();
        aVar.t(k12, v12);
        return aVar.o();
    }

    public static <K, V> l6<K, V> X(K k12, V v12, K k22, V v22) {
        a aVar = new a();
        aVar.t(k12, v12);
        aVar.t(k22, v22);
        return aVar.o();
    }

    public static <K, V> l6<K, V> Y(K k12, V v12, K k22, V v22, K k32, V v32) {
        a aVar = new a();
        aVar.t(k12, v12);
        aVar.t(k22, v22);
        aVar.t(k32, v32);
        return aVar.o();
    }

    public static <K, V> l6<K, V> Z(K k12, V v12, K k22, V v22, K k32, V v32, K k42, V v42) {
        a aVar = new a();
        aVar.t(k12, v12);
        aVar.t(k22, v22);
        aVar.t(k32, v32);
        aVar.t(k42, v42);
        return aVar.o();
    }

    public static <K, V> l6<K, V> a0(K k12, V v12, K k22, V v22, K k32, V v32, K k42, V v42, K k52, V v52) {
        a aVar = new a();
        aVar.t(k12, v12);
        aVar.t(k22, v22);
        aVar.t(k32, v32);
        aVar.t(k42, v42);
        aVar.t(k52, v52);
        return aVar.o();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    private void b0(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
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
            k6.a aVarS = k6.s();
            for (int i14 = 0; i14 < i13; i14++) {
                Object object2 = stream.readObject();
                Objects.requireNonNull(object2);
                aVarS.j(object2);
            }
            bVar.i(object, aVarS.l());
            i11 += i13;
        }
        try {
            q6.e.f83191a.b(this, bVar.d());
            q6.e.f83192b.a(this, i11);
        } catch (IllegalArgumentException e10) {
            throw ((InvalidObjectException) new InvalidObjectException(e10.getMessage()).initCause(e10));
        }
    }

    @c6
    public static <T, K, V> Collector<T, ?, l6<K, V>> e0(Function<? super T, ? extends K> keyFunction, Function<? super T, ? extends V> valueFunction) {
        return y2.M(keyFunction, valueFunction);
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    private void f0(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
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
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public k6<V> v(K key) {
        k6<V> k6Var = (k6) this.f83176f.get(key);
        return k6Var == null ? k6.I() : k6Var;
    }

    @Override // com.google.common.collect.q6
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public l6<V, K> w() {
        l6<V, K> l6Var = this.f82848i;
        if (l6Var != null) {
            return l6Var;
        }
        l6<V, K> l6VarU = U();
        this.f82848i = l6VarU;
        return l6VarU;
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
    public final k6<V> c0(@tb.a Object key) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    @y5.a
    @y5.e("Always throws UnsupportedOperationException")
    public final k6<V> d0(K key, Iterable<? extends V> values) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.q6, com.google.common.collect.j8, com.google.common.collect.v7
    @Deprecated
    @y5.a
    @y5.e("Always throws UnsupportedOperationException")
    public List b(@tb.a Object key) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.q6, com.google.common.collect.h, com.google.common.collect.j8, com.google.common.collect.v7
    @Deprecated
    @y5.a
    @y5.e("Always throws UnsupportedOperationException")
    public List c(Object key, Iterable values) {
        throw new UnsupportedOperationException();
    }
}