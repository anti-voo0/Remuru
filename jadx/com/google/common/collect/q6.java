package com.google.common.collect;

import com.google.common.collect.g6;
import com.google.common.collect.o7;
import com.google.common.collect.p8;
import com.google.common.collect.q8;
import com.google.common.collect.w9;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: ImmutableMultimap.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true)
public abstract class q6<K, V> extends v<K, V> implements Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @com.google.common.annotations.d
    private static final long f83175h = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final transient m6<K, ? extends g6<V>> f83176f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final transient int f83177g;

    /* JADX INFO: compiled from: ImmutableMultimap.java */
    class a extends mb<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Iterator<? extends Map.Entry<K, ? extends g6<V>>> f83178a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.a
        K f83179b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Iterator<V> f83180c = o7.k.f83112d;

        a() {
            this.f83178a = q6.this.f83176f.entrySet().iterator();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (!this.f83180c.hasNext()) {
                Map.Entry<K, ? extends g6<V>> next = this.f83178a.next();
                this.f83179b = next.getKey();
                this.f83180c = next.getValue().iterator();
            }
            K k10 = this.f83179b;
            Objects.requireNonNull(k10);
            return new h6(k10, this.f83180c.next());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f83180c.hasNext() || this.f83178a.hasNext();
        }
    }

    /* JADX INFO: compiled from: ImmutableMultimap.java */
    class b extends mb<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Iterator<? extends g6<V>> f83182a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Iterator<V> f83183b = o7.k.f83112d;

        b() {
            this.f83182a = q6.this.f83176f.values().iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f83183b.hasNext() || this.f83182a.hasNext();
        }

        @Override // java.util.Iterator
        public V next() {
            if (!this.f83183b.hasNext()) {
                this.f83183b = this.f83182a.next().iterator();
            }
            return this.f83183b.next();
        }
    }

    /* JADX INFO: compiled from: ImmutableMultimap.java */
    private static class d<K, V> extends g6<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f83189e = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @f7.m
        final q6<K, V> f83190d;

        d(q6<K, V> multimap) {
            this.f83190d = multimap;
        }

        @Override // com.google.common.collect.g6, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tb.a Object object) {
            if (!(object instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) object;
            return this.f83190d.F4(entry.getKey(), entry.getValue());
        }

        @Override // com.google.common.collect.g6
        boolean j() {
            return this.f83190d.x();
        }

        @Override // com.google.common.collect.g6, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet, com.google.common.collect.ba
        /* JADX INFO: renamed from: l */
        public mb<Map.Entry<K, V>> iterator() {
            return this.f83190d.j();
        }

        @Override // com.google.common.collect.g6
        @com.google.common.annotations.c
        @com.google.common.annotations.d
        Object n() {
            return super.n();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.f83190d.size();
        }
    }

    /* JADX INFO: compiled from: ImmutableMultimap.java */
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final w9.b<? super q6<?, ?>> f83191a = w9.a(q6.class, "map");

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final w9.b<? super q6<?, ?>> f83192b = w9.a(q6.class, "size");

        e() {
        }
    }

    /* JADX INFO: compiled from: ImmutableMultimap.java */
    class f extends s6<K> {
        f() {
        }

        @com.google.common.annotations.c
        @com.google.common.annotations.d
        private void m(ObjectInputStream stream) throws InvalidObjectException {
            throw new InvalidObjectException("Use KeysSerializedForm");
        }

        @Override // com.google.common.collect.s6, com.google.common.collect.p8
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public y6<K> d() {
            return q6.this.keySet();
        }

        @Override // com.google.common.collect.s6
        p8.a<K> G(int index) {
            Map.Entry<K, ? extends g6<V>> entry = q6.this.f83176f.entrySet().b().get(index);
            return new q8.k(entry.getKey(), entry.getValue().size());
        }

        @Override // com.google.common.collect.s6, com.google.common.collect.g6, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tb.a Object object) {
            return q6.this.containsKey(object);
        }

        @Override // com.google.common.collect.g6
        boolean j() {
            return true;
        }

        @Override // com.google.common.collect.s6, com.google.common.collect.g6
        @com.google.common.annotations.c
        @com.google.common.annotations.d
        Object n() {
            return new g(q6.this);
        }

        @Override // com.google.common.collect.p8
        public int o4(@tb.a Object element) {
            g6<V> g6Var = q6.this.f83176f.get(element);
            if (g6Var == null) {
                return 0;
            }
            return g6Var.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.p8
        public int size() {
            return q6.this.size();
        }
    }

    /* JADX INFO: compiled from: ImmutableMultimap.java */
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    private static final class g implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final q6<?, ?> f83194a;

        g(q6<?, ?> multimap) {
            this.f83194a = multimap;
        }

        Object a() {
            return this.f83194a.z();
        }
    }

    /* JADX INFO: compiled from: ImmutableMultimap.java */
    private static final class h<K, V> extends g6<V> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @com.google.common.annotations.d
        private static final long f83195e = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @f7.m
        private final transient q6<K, V> f83196d;

        h(q6<K, V> multimap) {
            this.f83196d = multimap;
        }

        @Override // com.google.common.collect.g6
        @com.google.common.annotations.c
        int c(Object[] dst, int offset) {
            mb<? extends g6<V>> it = this.f83196d.f83176f.values().iterator();
            while (it.hasNext()) {
                offset = it.next().c(dst, offset);
            }
            return offset;
        }

        @Override // com.google.common.collect.g6, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tb.a Object object) {
            return this.f83196d.containsValue(object);
        }

        @Override // com.google.common.collect.g6, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet, com.google.common.collect.ba
        public Iterator iterator() {
            return this.f83196d.k();
        }

        @Override // com.google.common.collect.g6
        boolean j() {
            return true;
        }

        @Override // com.google.common.collect.g6
        /* JADX INFO: renamed from: l */
        public mb<V> iterator() {
            return this.f83196d.k();
        }

        @Override // com.google.common.collect.g6
        @com.google.common.annotations.c
        @com.google.common.annotations.d
        Object n() {
            return super.n();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.f83196d.size();
        }
    }

    q6(m6<K, ? extends g6<V>> map, int size) {
        this.f83176f = map;
        this.f83177g = size;
    }

    public static <K, V> q6<K, V> B() {
        return b4.f82396k;
    }

    public static <K, V> q6<K, V> C(K k12, V v12) {
        return l6.W(k12, v12);
    }

    public static <K, V> q6<K, V> D(K k12, V v12, K k22, V v22) {
        return l6.X(k12, v12, k22, v22);
    }

    public static <K, V> q6<K, V> E(K k12, V v12, K k22, V v22, K k32, V v32) {
        return l6.Y(k12, v12, k22, v22, k32, v32);
    }

    public static <K, V> q6<K, V> F(K k12, V v12, K k22, V v22, K k32, V v32, K k42, V v42) {
        return l6.Z(k12, v12, k22, v22, k32, v32, k42, v42);
    }

    public static <K, V> q6<K, V> G(K k12, V v12, K k22, V v22, K k32, V v32, K k42, V v42, K k52, V v52) {
        return l6.a0(k12, v12, k22, v22, k32, v32, k42, v42, k52, v52);
    }

    public static <K, V> c<K, V> m() {
        return new c<>();
    }

    public static <K, V> c<K, V> n(int expectedKeys) {
        a3.b(expectedKeys, "expectedKeys");
        return new c<>(expectedKeys);
    }

    public static <K, V> q6<K, V> o(j8<? extends K, ? extends V> multimap) {
        if (multimap instanceof q6) {
            q6<K, V> q6Var = (q6) multimap;
            if (!q6Var.x()) {
                return q6Var;
            }
        }
        return l6.N(multimap);
    }

    public static <K, V> q6<K, V> p(Iterable<? extends Map.Entry<? extends K, ? extends V>> entries) {
        return l6.O(entries);
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public s6<K> z() {
        return (s6) super.z();
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    public /* bridge */ /* synthetic */ boolean F4(@tb.a Object key, @tb.a Object value) {
        return super.F4(key, value);
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    @Deprecated
    @y5.a
    @y5.e("Always throws UnsupportedOperationException")
    public final boolean G3(K key, Iterable<? extends V> values) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    @y5.a
    @y5.e("Always throws UnsupportedOperationException")
    public g6<V> H(@tb.a Object key) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    @y5.a
    @y5.e("Always throws UnsupportedOperationException")
    public g6<V> I(K key, Iterable<? extends V> values) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.h
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public mb<V> k() {
        return new b();
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public g6<V> values() {
        return (g6) super.values();
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    @Deprecated
    @y5.a
    @y5.e("Always throws UnsupportedOperationException")
    public final boolean S0(j8<? extends K, ? extends V> multimap) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.h
    Map<K, Collection<V>> a() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.j8, com.google.common.collect.v7
    @Deprecated
    @y5.a
    @y5.e("Always throws UnsupportedOperationException")
    public /* bridge */ /* synthetic */ Collection b(@tb.a Object key) {
        H(key);
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.h, com.google.common.collect.j8, com.google.common.collect.v7
    @Deprecated
    @y5.a
    @y5.e("Always throws UnsupportedOperationException")
    public /* bridge */ /* synthetic */ Collection c(Object key, Iterable values) {
        I(key, values);
        throw null;
    }

    @Override // com.google.common.collect.j8
    @Deprecated
    @y5.e("Always throws UnsupportedOperationException")
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.j8
    public boolean containsKey(@tb.a Object key) {
        return this.f83176f.containsKey(key);
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    public boolean containsValue(@tb.a Object value) {
        return value != null && super.containsValue(value);
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8, com.google.common.collect.v7
    public boolean equals(@tb.a Object object) {
        return m8.g(this, object);
    }

    @Override // com.google.common.collect.h
    Set<K> f() {
        throw new AssertionError("unreachable");
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8, com.google.common.collect.v7
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public m6<K, Collection<V>> e() {
        return this.f83176f;
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    @Deprecated
    @y5.a
    @y5.e("Always throws UnsupportedOperationException")
    public final boolean put(K key, V value) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.h
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public g6<Map.Entry<K, V>> d() {
        return new d(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.h
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public s6<K> g() {
        return new f();
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    @Deprecated
    @y5.a
    @y5.e("Always throws UnsupportedOperationException")
    public final boolean remove(@tb.a Object key, @tb.a Object value) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.h
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public g6<V> h() {
        return new h(this);
    }

    @Override // com.google.common.collect.j8
    public int size() {
        return this.f83177g;
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public g6<Map.Entry<K, V>> entries() {
        return (g6) super.entries();
    }

    @Override // com.google.common.collect.h
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.h
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public mb<Map.Entry<K, V>> j() {
        return new a();
    }

    @Override // com.google.common.collect.j8, com.google.common.collect.v7
    public abstract g6<V> v(K key);

    public abstract q6<V, K> w();

    boolean x() {
        return this.f83176f.o();
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public y6<K> keySet() {
        return this.f83176f.keySet();
    }

    /* JADX INFO: compiled from: ImmutableMultimap.java */
    @y5.f
    public static class c<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @tb.a
        Map<K, g6.b<V>> f83185a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.a
        Comparator<? super K> f83186b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @tb.a
        Comparator<? super V> f83187c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f83188d = 4;

        public c() {
        }

        public q6<K, V> a() {
            Map<K, g6.b<V>> map = this.f83185a;
            if (map == null) {
                return b4.f82396k;
            }
            Collection collectionEntrySet = map.entrySet();
            Comparator<? super K> comparator = this.f83186b;
            if (comparator != null) {
                collectionEntrySet = z8.v(comparator).g0().C(collectionEntrySet);
            }
            return l6.Q(collectionEntrySet, this.f83187c);
        }

        @y5.a
        c<K, V> b(c<K, V> other) {
            Map<K, g6.b<V>> map = other.f83185a;
            if (map != null) {
                for (Map.Entry<K, g6.b<V>> entry : map.entrySet()) {
                    m(entry.getKey(), entry.getValue().l());
                }
            }
            return this;
        }

        Map<K, g6.b<V>> c() {
            Map<K, g6.b<V>> map = this.f83185a;
            if (map != null) {
                return map;
            }
            c3 c3VarS = c3.s();
            this.f83185a = c3VarS;
            return c3VarS;
        }

        int d(int defaultExpectedValues, Iterable<?> values) {
            return values instanceof Collection ? Math.max(defaultExpectedValues, ((Collection) values).size()) : defaultExpectedValues;
        }

        @y5.a
        public c<K, V> e(int expectedValuesPerKey) {
            a3.b(expectedValuesPerKey, "expectedValuesPerKey");
            this.f83188d = Math.max(expectedValuesPerKey, 1);
            return this;
        }

        g6.b<V> f(int expectedSize) {
            return k6.t(expectedSize);
        }

        @y5.a
        public c<K, V> g(Comparator<? super K> keyComparator) {
            keyComparator.getClass();
            this.f83186b = keyComparator;
            return this;
        }

        @y5.a
        public c<K, V> h(Comparator<? super V> valueComparator) {
            valueComparator.getClass();
            this.f83187c = valueComparator;
            return this;
        }

        @y5.a
        public c<K, V> i(K key, V value) {
            a3.a(key, value);
            g6.b<V> bVarF = c().get(key);
            if (bVarF == null) {
                bVarF = f(this.f83188d);
                c().put(key, bVarF);
            }
            bVarF.g(value);
            return this;
        }

        @y5.a
        public c<K, V> j(Map.Entry<? extends K, ? extends V> entry) {
            return i(entry.getKey(), entry.getValue());
        }

        @y5.a
        public c<K, V> k(j8<? extends K, ? extends V> multimap) {
            for (Map.Entry<? extends K, Collection<? extends V>> entry : multimap.e().entrySet()) {
                m(entry.getKey(), entry.getValue());
            }
            return this;
        }

        @y5.a
        public c<K, V> l(Iterable<? extends Map.Entry<? extends K, ? extends V>> entries) {
            Iterator<? extends Map.Entry<? extends K, ? extends V>> it = entries.iterator();
            while (it.hasNext()) {
                j(it.next());
            }
            return this;
        }

        @y5.a
        public c<K, V> m(K key, Iterable<? extends V> values) {
            if (key == null) {
                throw new NullPointerException("null key in entry: null=" + n7.S(values));
            }
            Iterator<? extends V> it = values.iterator();
            if (it.hasNext()) {
                g6.b<V> bVarF = c().get(key);
                if (bVarF == null) {
                    bVarF = f(d(this.f83188d, values));
                    c().put(key, bVarF);
                }
                while (it.hasNext()) {
                    V next = it.next();
                    a3.a(key, next);
                    bVarF.g(next);
                }
            }
            return this;
        }

        @y5.a
        public c<K, V> n(K key, V... values) {
            return m(key, Arrays.asList(values));
        }

        c(int expectedKeys) {
            if (expectedKeys > 0) {
                this.f83185a = a8.e0(expectedKeys);
            }
        }
    }
}