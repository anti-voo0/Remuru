package com.google.common.collect;

import com.google.common.collect.a8;
import com.google.common.collect.g6;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.SortedMap;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collector;

/* JADX INFO: compiled from: ImmutableMap.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@y5.f("Use ImmutableMap.of or another implementation")
@com.google.common.annotations.b(emulated = true, serializable = true)
public abstract class m6<K, V> implements Map<K, V>, Serializable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final Map.Entry<?, ?>[] f82914e = new Map.Entry[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f82915f = 912559;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @f7.j
    @z5.b
    @tb.a
    private transient y6<Map.Entry<K, V>> f82916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @f7.j
    @z5.b
    @tb.a
    private transient y6<K> f82917b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @f7.j
    @z5.b
    @tb.a
    private transient g6<V> f82918c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @z5.b
    @tb.a
    private transient z6<K, V> f82919d;

    /* JADX INFO: compiled from: ImmutableMap.java */
    class a extends mb<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ mb f82920a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m6 f82921b;

        a(final m6 this$0, final mb val$entryIterator) {
            this.f82920a = val$entryIterator;
            this.f82921b = this$0;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f82920a.hasNext();
        }

        @Override // java.util.Iterator
        public K next() {
            return (K) ((Map.Entry) this.f82920a.next()).getKey();
        }
    }

    /* JADX INFO: compiled from: ImmutableMap.java */
    @y5.f
    public static class b<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @tb.a
        Comparator<? super V> f82922a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object[] f82923b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f82924c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f82925d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        a f82926e;

        /* JADX INFO: compiled from: ImmutableMap.java */
        static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Object f82927a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Object f82928b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final Object f82929c;

            a(Object key, Object value1, Object value2) {
                this.f82927a = key;
                this.f82928b = value1;
                this.f82929c = value2;
            }

            IllegalArgumentException a() {
                return new IllegalArgumentException("Multiple entries with same key: " + this.f82927a + "=" + this.f82928b + " and " + this.f82927a + "=" + this.f82929c);
            }
        }

        public b() {
            this(4);
        }

        private m6<K, V> b(boolean throwIfDuplicateKeys) {
            Object[] objArrG;
            a aVar;
            a aVar2;
            if (throwIfDuplicateKeys && (aVar2 = this.f82926e) != null) {
                throw aVar2.a();
            }
            int length = this.f82924c;
            if (this.f82922a == null) {
                objArrG = this.f82923b;
            } else {
                if (this.f82925d) {
                    this.f82923b = Arrays.copyOf(this.f82923b, length * 2);
                }
                objArrG = this.f82923b;
                if (!throwIfDuplicateKeys) {
                    objArrG = g(objArrG, this.f82924c);
                    if (objArrG.length < this.f82923b.length) {
                        length = objArrG.length >>> 1;
                    }
                }
                m(objArrG, length, this.f82922a);
            }
            this.f82925d = true;
            m9 m9VarJ = m9.J(length, objArrG, this);
            if (!throwIfDuplicateKeys || (aVar = this.f82926e) == null) {
                return m9VarJ;
            }
            throw aVar.a();
        }

        private void f(int minCapacity) {
            int i10 = minCapacity * 2;
            Object[] objArr = this.f82923b;
            if (i10 > objArr.length) {
                this.f82923b = Arrays.copyOf(objArr, g6.b.f(objArr.length, i10));
                this.f82925d = false;
            }
        }

        private Object[] g(Object[] localAlternatingKeysAndValues, int size) {
            HashSet hashSet = new HashSet();
            BitSet bitSet = new BitSet();
            for (int i10 = size - 1; i10 >= 0; i10--) {
                Object obj = localAlternatingKeysAndValues[i10 * 2];
                Objects.requireNonNull(obj);
                if (!hashSet.add(obj)) {
                    bitSet.set(i10);
                }
            }
            if (bitSet.isEmpty()) {
                return localAlternatingKeysAndValues;
            }
            Object[] objArr = new Object[(size - bitSet.cardinality()) * 2];
            int i11 = 0;
            int i12 = 0;
            while (i11 < size * 2) {
                if (bitSet.get(i11 >>> 1)) {
                    i11 += 2;
                } else {
                    int i13 = i12 + 1;
                    int i14 = i11 + 1;
                    Object obj2 = localAlternatingKeysAndValues[i11];
                    Objects.requireNonNull(obj2);
                    objArr[i12] = obj2;
                    i12 += 2;
                    i11 += 2;
                    Object obj3 = localAlternatingKeysAndValues[i14];
                    Objects.requireNonNull(obj3);
                    objArr[i13] = obj3;
                }
            }
            return objArr;
        }

        static <V> void m(Object[] alternatingKeysAndValues, int size, Comparator<? super V> valueComparator) {
            Map.Entry[] entryArr = new Map.Entry[size];
            for (int i10 = 0; i10 < size; i10++) {
                int i11 = i10 * 2;
                Object obj = alternatingKeysAndValues[i11];
                Objects.requireNonNull(obj);
                Object obj2 = alternatingKeysAndValues[i11 + 1];
                Objects.requireNonNull(obj2);
                entryArr[i10] = new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }
            Arrays.sort(entryArr, 0, size, z8.v(valueComparator).k0(a8.r.VALUE));
            for (int i12 = 0; i12 < size; i12++) {
                int i13 = i12 * 2;
                alternatingKeysAndValues[i13] = entryArr[i12].getKey();
                alternatingKeysAndValues[i13 + 1] = entryArr[i12].getValue();
            }
        }

        public m6<K, V> a() {
            return d();
        }

        public m6<K, V> c() {
            return b(false);
        }

        public m6<K, V> d() {
            return b(true);
        }

        @y5.a
        b<K, V> e(b<K, V> other) {
            other.getClass();
            f(this.f82924c + other.f82924c);
            System.arraycopy(other.f82923b, 0, this.f82923b, this.f82924c * 2, other.f82924c * 2);
            this.f82924c += other.f82924c;
            return this;
        }

        @y5.a
        public b<K, V> h(Comparator<? super V> valueComparator) {
            com.google.common.base.j0.h0(this.f82922a == null, "valueComparator was already set");
            com.google.common.base.j0.F(valueComparator, "valueComparator");
            this.f82922a = valueComparator;
            return this;
        }

        @y5.a
        public b<K, V> i(K key, V value) {
            f(this.f82924c + 1);
            a3.a(key, value);
            Object[] objArr = this.f82923b;
            int i10 = this.f82924c;
            objArr[i10 * 2] = key;
            objArr[(i10 * 2) + 1] = value;
            this.f82924c = i10 + 1;
            return this;
        }

        @y5.a
        public b<K, V> j(Map.Entry<? extends K, ? extends V> entry) {
            return i(entry.getKey(), entry.getValue());
        }

        @y5.a
        public b<K, V> k(Iterable<? extends Map.Entry<? extends K, ? extends V>> entries) {
            if (entries instanceof Collection) {
                f(((Collection) entries).size() + this.f82924c);
            }
            Iterator<? extends Map.Entry<? extends K, ? extends V>> it = entries.iterator();
            while (it.hasNext()) {
                j(it.next());
            }
            return this;
        }

        @y5.a
        public b<K, V> l(Map<? extends K, ? extends V> map) {
            return k(map.entrySet());
        }

        b(int initialCapacity) {
            this.f82923b = new Object[initialCapacity * 2];
            this.f82924c = 0;
            this.f82925d = false;
        }
    }

    /* JADX INFO: compiled from: ImmutableMap.java */
    static abstract class c<K, V> extends m6<K, V> {

        /* JADX INFO: compiled from: ImmutableMap.java */
        class a extends n6<K, V> {
            a() {
            }

            @Override // com.google.common.collect.n6
            m6<K, V> a0() {
                return c.this;
            }

            @Override // com.google.common.collect.y6, com.google.common.collect.g6, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet, com.google.common.collect.ba
            /* JADX INFO: renamed from: l */
            public mb<Map.Entry<K, V>> iterator() {
                return c.this.I();
            }

            @Override // com.google.common.collect.n6, com.google.common.collect.y6, com.google.common.collect.g6
            @com.google.common.annotations.c
            @com.google.common.annotations.d
            Object n() {
                return super.n();
            }
        }

        c() {
        }

        @Override // com.google.common.collect.m6
        @com.google.common.annotations.c
        @com.google.common.annotations.d
        Object H() {
            return new e(this);
        }

        abstract mb<Map.Entry<K, V>> I();

        @Override // com.google.common.collect.m6, java.util.Map, java.util.SortedMap
        public /* bridge */ /* synthetic */ Set entrySet() {
            return super.entrySet();
        }

        @Override // com.google.common.collect.m6
        y6<Map.Entry<K, V>> i() {
            return new a();
        }

        @Override // com.google.common.collect.m6
        y6<K> j() {
            return new o6(this);
        }

        @Override // com.google.common.collect.m6
        g6<V> k() {
            return new p6(this);
        }

        @Override // com.google.common.collect.m6, java.util.Map, java.util.SortedMap
        public /* bridge */ /* synthetic */ Set keySet() {
            return super.keySet();
        }

        @Override // com.google.common.collect.m6, java.util.Map, java.util.SortedMap
        public /* bridge */ /* synthetic */ Collection values() {
            return super.values();
        }
    }

    /* JADX INFO: compiled from: ImmutableMap.java */
    @com.google.common.annotations.d
    static class e<K, V> implements Serializable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final boolean f82936c = true;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f82937d = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f82938a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f82939b;

        e(m6<K, V> map) {
            Object[] objArr = new Object[map.size()];
            Object[] objArr2 = new Object[map.size()];
            mb<Map.Entry<K, V>> it = map.entrySet().iterator();
            int i10 = 0;
            while (it.hasNext()) {
                Map.Entry<K, V> next = it.next();
                objArr[i10] = next.getKey();
                objArr2[i10] = next.getValue();
                i10++;
            }
            this.f82938a = objArr;
            this.f82939b = objArr2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        final Object a() {
            Object[] objArr = (Object[]) this.f82938a;
            Object[] objArr2 = (Object[]) this.f82939b;
            b<K, V> bVarB = b(objArr.length);
            for (int i10 = 0; i10 < objArr.length; i10++) {
                bVarB.i(objArr[i10], objArr2[i10]);
            }
            return bVarB.d();
        }

        b<K, V> b(int size) {
            return new b<>(size);
        }

        final Object c() {
            Object obj = this.f82938a;
            if (!(obj instanceof y6)) {
                return a();
            }
            y6 y6Var = (y6) obj;
            g6 g6Var = (g6) this.f82939b;
            b<K, V> bVarB = b(y6Var.size());
            mb it = y6Var.iterator();
            mb it2 = g6Var.iterator();
            while (it.hasNext()) {
                bVarB.i(it.next(), it2.next());
            }
            return bVarB.d();
        }
    }

    m6() {
    }

    public static <K, V> m6<K, V> A(K k12, V v12, K k22, V v22, K k32, V v32, K k42, V v42, K k52, V v52, K k62, V v62, K k72, V v72, K k82, V v82, K k92, V v92) {
        a3.a(k12, v12);
        a3.a(k22, v22);
        a3.a(k32, v32);
        a3.a(k42, v42);
        a3.a(k52, v52);
        a3.a(k62, v62);
        a3.a(k72, v72);
        a3.a(k82, v82);
        a3.a(k92, v92);
        return m9.I(9, new Object[]{k12, v12, k22, v22, k32, v32, k42, v42, k52, v52, k62, v62, k72, v72, k82, v82, k92, v92});
    }

    public static <K, V> m6<K, V> B(K k12, V v12, K k22, V v22, K k32, V v32, K k42, V v42, K k52, V v52, K k62, V v62, K k72, V v72, K k82, V v82, K k92, V v92, K k10, V v10) {
        a3.a(k12, v12);
        a3.a(k22, v22);
        a3.a(k32, v32);
        a3.a(k42, v42);
        a3.a(k52, v52);
        a3.a(k62, v62);
        a3.a(k72, v72);
        a3.a(k82, v82);
        a3.a(k92, v92);
        a3.a(k10, v10);
        return m9.I(10, new Object[]{k12, v12, k22, v22, k32, v32, k42, v42, k52, v52, k62, v62, k72, v72, k82, v82, k92, v92, k10, v10});
    }

    @SafeVarargs
    public static <K, V> m6<K, V> C(Map.Entry<? extends K, ? extends V>... entries) {
        return g(Arrays.asList(entries));
    }

    @com.google.common.annotations.d
    private void D(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @c6
    public static <T, K, V> Collector<T, ?, m6<K, V>> E(Function<? super T, ? extends K> keyFunction, Function<? super T, ? extends V> valueFunction) {
        return y2.N(keyFunction, valueFunction);
    }

    @c6
    public static <T, K, V> Collector<T, ?, m6<K, V>> F(Function<? super T, ? extends K> keyFunction, Function<? super T, ? extends V> valueFunction, BinaryOperator<V> mergeFunction) {
        return y2.O(keyFunction, valueFunction, mergeFunction);
    }

    public static <K, V> b<K, V> b() {
        return new b<>();
    }

    public static <K, V> b<K, V> c(int expectedSize) {
        a3.b(expectedSize, "expectedSize");
        return new b<>(expectedSize);
    }

    static void d(boolean safe, String conflictDescription, Object entry1, Object entry2) {
        if (!safe) {
            throw e(conflictDescription, entry1, entry2);
        }
    }

    static IllegalArgumentException e(String conflictDescription, Object entry1, Object entry2) {
        return new IllegalArgumentException("Multiple entries with same " + conflictDescription + ": " + entry1 + " and " + entry2);
    }

    public static <K, V> m6<K, V> g(Iterable<? extends Map.Entry<? extends K, ? extends V>> entries) {
        b bVar = new b(entries instanceof Collection ? ((Collection) entries).size() : 4);
        bVar.k(entries);
        return bVar.d();
    }

    public static <K, V> m6<K, V> h(Map<? extends K, ? extends V> map) {
        if ((map instanceof m6) && !(map instanceof SortedMap)) {
            m6<K, V> m6Var = (m6) map;
            if (!m6Var.o()) {
                return m6Var;
            }
        }
        return g(map.entrySet());
    }

    static <K, V> Map.Entry<K, V> l(K key, V value) {
        a3.a(key, value);
        return new AbstractMap.SimpleImmutableEntry(key, value);
    }

    public static <K, V> m6<K, V> r() {
        return (m6<K, V>) m9.f82982o;
    }

    public static <K, V> m6<K, V> s(K k12, V v12) {
        a3.a(k12, v12);
        return m9.I(1, new Object[]{k12, v12});
    }

    public static <K, V> m6<K, V> t(K k12, V v12, K k22, V v22) {
        a3.a(k12, v12);
        a3.a(k22, v22);
        return m9.I(2, new Object[]{k12, v12, k22, v22});
    }

    public static <K, V> m6<K, V> u(K k12, V v12, K k22, V v22, K k32, V v32) {
        a3.a(k12, v12);
        a3.a(k22, v22);
        a3.a(k32, v32);
        return m9.I(3, new Object[]{k12, v12, k22, v22, k32, v32});
    }

    public static <K, V> m6<K, V> v(K k12, V v12, K k22, V v22, K k32, V v32, K k42, V v42) {
        a3.a(k12, v12);
        a3.a(k22, v22);
        a3.a(k32, v32);
        a3.a(k42, v42);
        return m9.I(4, new Object[]{k12, v12, k22, v22, k32, v32, k42, v42});
    }

    public static <K, V> m6<K, V> w(K k12, V v12, K k22, V v22, K k32, V v32, K k42, V v42, K k52, V v52) {
        a3.a(k12, v12);
        a3.a(k22, v22);
        a3.a(k32, v32);
        a3.a(k42, v42);
        a3.a(k52, v52);
        return m9.I(5, new Object[]{k12, v12, k22, v22, k32, v32, k42, v42, k52, v52});
    }

    public static <K, V> m6<K, V> x(K k12, V v12, K k22, V v22, K k32, V v32, K k42, V v42, K k52, V v52, K k62, V v62) {
        a3.a(k12, v12);
        a3.a(k22, v22);
        a3.a(k32, v32);
        a3.a(k42, v42);
        a3.a(k52, v52);
        a3.a(k62, v62);
        return m9.I(6, new Object[]{k12, v12, k22, v22, k32, v32, k42, v42, k52, v52, k62, v62});
    }

    public static <K, V> m6<K, V> y(K k12, V v12, K k22, V v22, K k32, V v32, K k42, V v42, K k52, V v52, K k62, V v62, K k72, V v72) {
        a3.a(k12, v12);
        a3.a(k22, v22);
        a3.a(k32, v32);
        a3.a(k42, v42);
        a3.a(k52, v52);
        a3.a(k62, v62);
        a3.a(k72, v72);
        return m9.I(7, new Object[]{k12, v12, k22, v22, k32, v32, k42, v42, k52, v52, k62, v62, k72, v72});
    }

    public static <K, V> m6<K, V> z(K k12, V v12, K k22, V v22, K k32, V v32, K k42, V v42, K k52, V v52, K k62, V v62, K k72, V v72, K k82, V v82) {
        a3.a(k12, v12);
        a3.a(k22, v22);
        a3.a(k32, v32);
        a3.a(k42, v42);
        a3.a(k52, v52);
        a3.a(k62, v62);
        a3.a(k72, v72);
        a3.a(k82, v82);
        return m9.I(8, new Object[]{k12, v12, k22, v22, k32, v32, k42, v42, k52, v52, k62, v62, k72, v72, k82, v82});
    }

    @Override // java.util.Map, java.util.SortedMap
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public g6<V> values() {
        g6<V> g6Var = this.f82918c;
        if (g6Var != null) {
            return g6Var;
        }
        g6<V> g6VarK = k();
        this.f82918c = g6VarK;
        return g6VarK;
    }

    @com.google.common.annotations.d
    Object H() {
        return new e(this);
    }

    public z6<K, V> a() {
        if (isEmpty()) {
            return c4.f82469m;
        }
        z6<K, V> z6Var = this.f82919d;
        if (z6Var != null) {
            return z6Var;
        }
        z6<K, V> z6Var2 = new z6<>(new d(this, null), size(), null);
        this.f82919d = z6Var2;
        return z6Var2;
    }

    @Override // java.util.Map
    @Deprecated
    @y5.e("Always throws UnsupportedOperationException")
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public boolean containsKey(@tb.a Object key) {
        return get(key) != null;
    }

    @Override // java.util.Map
    public boolean containsValue(@tb.a Object value) {
        return values().contains(value);
    }

    @Override // java.util.Map
    public boolean equals(@tb.a Object object) {
        return a8.w(this, object);
    }

    @Override // java.util.Map
    @tb.a
    public abstract V get(@tb.a Object key);

    @Override // java.util.Map
    @tb.a
    public final V getOrDefault(@tb.a Object key, @tb.a V defaultValue) {
        V v10 = get(key);
        return v10 != null ? v10 : defaultValue;
    }

    @Override // java.util.Map
    public int hashCode() {
        return y9.k(entrySet());
    }

    abstract y6<Map.Entry<K, V>> i();

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    abstract y6<K> j();

    abstract g6<V> k();

    @Override // java.util.Map, java.util.SortedMap
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public y6<Map.Entry<K, V>> entrySet() {
        y6<Map.Entry<K, V>> y6Var = this.f82916a;
        if (y6Var != null) {
            return y6Var;
        }
        y6<Map.Entry<K, V>> y6VarI = i();
        this.f82916a = y6VarI;
        return y6VarI;
    }

    boolean n() {
        return false;
    }

    abstract boolean o();

    mb<K> p() {
        return new a(this, entrySet().iterator());
    }

    @Override // java.util.Map
    @Deprecated
    @y5.a
    @tb.a
    @y5.e("Always throws UnsupportedOperationException")
    public final V put(K k10, V v10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    @y5.e("Always throws UnsupportedOperationException")
    public final void putAll(Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map, java.util.SortedMap
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public y6<K> keySet() {
        y6<K> y6Var = this.f82917b;
        if (y6Var != null) {
            return y6Var;
        }
        y6<K> y6VarJ = j();
        this.f82917b = y6VarJ;
        return y6VarJ;
    }

    @Override // java.util.Map
    @Deprecated
    @y5.a
    @tb.a
    public final V remove(@tb.a Object o10) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        return a8.y0(this);
    }

    /* JADX INFO: compiled from: ImmutableMap.java */
    private final class d extends c<K, y6<V>> {

        /* JADX INFO: compiled from: ImmutableMap.java */
        class a extends mb<Map.Entry<K, y6<V>>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Iterator f82932a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ d f82933b;

            /* JADX INFO: renamed from: com.google.common.collect.m6$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ImmutableMap.java */
            class C0875a extends g<K, y6<V>> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Map.Entry f82934a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ a f82935b;

                C0875a(final a this$2, final Map.Entry val$backingEntry) {
                    this.f82934a = val$backingEntry;
                    this.f82935b = this$2;
                }

                @Override // com.google.common.collect.g, java.util.Map.Entry
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public y6<V> getValue() {
                    return y6.M(this.f82934a.getValue());
                }

                @Override // com.google.common.collect.g, java.util.Map.Entry
                public K getKey() {
                    return (K) this.f82934a.getKey();
                }
            }

            a(final d this$1, final Iterator val$backingIterator) {
                this.f82932a = val$backingIterator;
                this.f82933b = this$1;
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, y6<V>> next() {
                return new C0875a(this, (Map.Entry) this.f82932a.next());
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f82932a.hasNext();
            }
        }

        private d() {
        }

        @Override // com.google.common.collect.m6.c, com.google.common.collect.m6
        @com.google.common.annotations.c
        @com.google.common.annotations.d
        Object H() {
            return new e(this);
        }

        @Override // com.google.common.collect.m6.c
        mb<Map.Entry<K, y6<V>>> I() {
            return new a(this, m6.this.entrySet().iterator());
        }

        @Override // com.google.common.collect.m6, java.util.Map
        @tb.a
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public y6<V> get(@tb.a Object key) {
            Object obj = m6.this.get(key);
            if (obj == null) {
                return null;
            }
            return y6.M(obj);
        }

        @Override // com.google.common.collect.m6, java.util.Map
        public boolean containsKey(@tb.a Object key) {
            return m6.this.containsKey(key);
        }

        @Override // com.google.common.collect.m6, java.util.Map
        public int hashCode() {
            return m6.this.hashCode();
        }

        @Override // com.google.common.collect.m6.c, com.google.common.collect.m6
        y6<K> j() {
            return m6.this.keySet();
        }

        @Override // com.google.common.collect.m6
        boolean n() {
            return m6.this.n();
        }

        @Override // com.google.common.collect.m6
        boolean o() {
            return m6.this.o();
        }

        @Override // java.util.Map
        public int size() {
            return m6.this.size();
        }

        /* synthetic */ d(m6 m6Var, a aVar) {
            this();
        }
    }
}