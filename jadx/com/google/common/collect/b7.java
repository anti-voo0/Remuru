package com.google.common.collect;

import com.google.common.collect.g6;
import com.google.common.collect.m6;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.Set;
import java.util.SortedMap;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collector;

/* JADX INFO: compiled from: ImmutableSortedMap.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true, serializable = true)
public final class b7<K, V> extends m6<K, V> implements NavigableMap<K, V> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Comparator<?> f82401j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final b7<Comparable<?>, Object> f82402k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final long f82403l = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final transient q9<K> f82404g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final transient k6<V> f82405h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @tb.a
    private transient b7<K, V> f82406i;

    /* JADX INFO: compiled from: ImmutableSortedMap.java */
    class a extends n6<K, V> {

        /* JADX INFO: renamed from: com.google.common.collect.b7$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ImmutableSortedMap.java */
        class C0862a extends k6<Map.Entry<K, V>> {
            C0862a() {
            }

            @Override // com.google.common.collect.g6
            boolean j() {
                return true;
            }

            @Override // com.google.common.collect.k6, com.google.common.collect.g6
            @com.google.common.annotations.c
            @com.google.common.annotations.d
            Object n() {
                return super.n();
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // java.util.List
            /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, V> get(int index) {
                return new AbstractMap.SimpleImmutableEntry(b7.this.f82404g.f83237l.get(index), b7.this.f82405h.get(index));
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return b7.this.size();
            }
        }

        a() {
        }

        @Override // com.google.common.collect.y6
        k6<Map.Entry<K, V>> G() {
            return new C0862a();
        }

        @Override // com.google.common.collect.n6
        m6<K, V> a0() {
            return b7.this;
        }

        @Override // com.google.common.collect.y6, com.google.common.collect.g6, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet, com.google.common.collect.ba
        /* JADX INFO: renamed from: l */
        public mb<Map.Entry<K, V>> iterator() {
            return b().iterator();
        }

        @Override // com.google.common.collect.n6, com.google.common.collect.y6, com.google.common.collect.g6
        @com.google.common.annotations.c
        @com.google.common.annotations.d
        Object n() {
            return super.n();
        }
    }

    /* JADX INFO: compiled from: ImmutableSortedMap.java */
    public static class b<K, V> extends m6.b<K, V> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private transient Object[] f82409f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private transient Object[] f82410g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final Comparator<? super K> f82411h;

        public b(Comparator<? super K> comparator) {
            this(comparator, 4);
        }

        private void f(int minCapacity) {
            Object[] objArr = this.f82409f;
            if (minCapacity > objArr.length) {
                int iF = g6.b.f(objArr.length, minCapacity);
                this.f82409f = Arrays.copyOf(this.f82409f, iF);
                this.f82410g = Arrays.copyOf(this.f82410g, iF);
            }
        }

        @Override // com.google.common.collect.m6.b
        @Deprecated
        @y5.e
        public /* bridge */ /* synthetic */ m6 c() {
            o();
            throw null;
        }

        @Override // com.google.common.collect.m6.b
        @Deprecated
        @y5.a
        @y5.e("Always throws UnsupportedOperationException")
        public /* bridge */ /* synthetic */ m6.b h(Comparator valueComparator) {
            r(valueComparator);
            throw null;
        }

        @Override // com.google.common.collect.m6.b
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public b7<K, V> a() {
            return d();
        }

        @Deprecated
        @y5.e
        public final b7<K, V> o() {
            throw new UnsupportedOperationException("ImmutableSortedMap.Builder does not yet implement buildKeepingLast()");
        }

        @Override // com.google.common.collect.m6.b
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public b7<K, V> d() {
            int i10 = this.f82924c;
            if (i10 == 0) {
                return b7.Y(this.f82411h);
            }
            if (i10 == 1) {
                Comparator<? super K> comparator = this.f82411h;
                Object obj = this.f82409f[0];
                Objects.requireNonNull(obj);
                Object obj2 = this.f82410g[0];
                Objects.requireNonNull(obj2);
                return b7.G0(comparator, obj, obj2);
            }
            Object[] objArrCopyOf = Arrays.copyOf(this.f82409f, i10);
            Arrays.sort(objArrCopyOf, this.f82411h);
            int i11 = this.f82924c;
            Object[] objArr = new Object[i11];
            for (int i12 = 0; i12 < this.f82924c; i12++) {
                if (i12 > 0) {
                    int i13 = i12 - 1;
                    if (this.f82411h.compare(objArrCopyOf[i13], objArrCopyOf[i12]) == 0) {
                        throw new IllegalArgumentException("keys required to be distinct but compared as equal: " + objArrCopyOf[i13] + " and " + objArrCopyOf[i12]);
                    }
                }
                Object obj3 = this.f82409f[i12];
                Objects.requireNonNull(obj3);
                int iBinarySearch = Arrays.binarySearch(objArrCopyOf, obj3, this.f82411h);
                Object obj4 = this.f82410g[i12];
                Objects.requireNonNull(obj4);
                objArr[iBinarySearch] = obj4;
            }
            return new b7<>(new q9(k6.q(objArrCopyOf, objArrCopyOf.length), this.f82411h), k6.q(objArr, i11), null);
        }

        @y5.a
        b<K, V> q(b<K, V> other) {
            f(this.f82924c + other.f82924c);
            System.arraycopy(other.f82409f, 0, this.f82409f, this.f82924c, other.f82924c);
            System.arraycopy(other.f82410g, 0, this.f82410g, this.f82924c, other.f82924c);
            this.f82924c += other.f82924c;
            return this;
        }

        @Deprecated
        @y5.a
        @y5.e("Always throws UnsupportedOperationException")
        public final b<K, V> r(Comparator<? super V> valueComparator) {
            throw new UnsupportedOperationException("Not available on ImmutableSortedMap.Builder");
        }

        @Override // com.google.common.collect.m6.b
        @y5.a
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public b<K, V> i(K key, V value) {
            f(this.f82924c + 1);
            a3.a(key, value);
            Object[] objArr = this.f82409f;
            int i10 = this.f82924c;
            objArr[i10] = key;
            this.f82410g[i10] = value;
            this.f82924c = i10 + 1;
            return this;
        }

        @Override // com.google.common.collect.m6.b
        @y5.a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public b<K, V> j(Map.Entry<? extends K, ? extends V> entry) {
            super.j(entry);
            return this;
        }

        @Override // com.google.common.collect.m6.b
        @y5.a
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b<K, V> k(Iterable<? extends Map.Entry<? extends K, ? extends V>> entries) {
            super.k(entries);
            return this;
        }

        @Override // com.google.common.collect.m6.b
        @y5.a
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public b<K, V> l(Map<? extends K, ? extends V> map) {
            super.l(map);
            return this;
        }

        private b(Comparator<? super K> comparator, int initialCapacity) {
            comparator.getClass();
            this.f82411h = comparator;
            this.f82409f = new Object[initialCapacity];
            this.f82410g = new Object[initialCapacity];
        }
    }

    /* JADX INFO: compiled from: ImmutableSortedMap.java */
    @com.google.common.annotations.d
    private static class c<K, V> extends m6.e<K, V> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final long f82412f = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Comparator<? super K> f82413e;

        c(b7<K, V> sortedMap) {
            super(sortedMap);
            this.f82413e = sortedMap.comparator();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.m6.e
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public b<K, V> b(int size) {
            return new b<>(this.f82413e);
        }
    }

    static {
        s8 s8Var = s8.f83305e;
        f82401j = s8Var;
        f82402k = new b7<>(i7.u0(s8Var), k6.I(), null);
    }

    b7(q9<K> keySet, k6<V> valueList) {
        this(keySet, valueList, null);
    }

    @Deprecated
    @y5.e("Pass keys of type Comparable")
    public static <K, V> b7<K, V> A0(K k12, V v12, K k22, V v22, K k32, V v32, K k42, V v42, K k52, V v52) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    @y5.e("Pass keys of type Comparable")
    public static <K, V> b7<K, V> B0(K k12, V v12, K k22, V v22, K k32, V v32, K k42, V v42, K k52, V v52, K k62, V v62) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    @y5.e("Pass keys of type Comparable")
    public static <K, V> b7<K, V> C0(K k12, V v12, K k22, V v22, K k32, V v32, K k42, V v42, K k52, V v52, K k62, V v62, K k72, V v72) {
        throw new UnsupportedOperationException();
    }

    @com.google.common.annotations.d
    private void D(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Deprecated
    @y5.e("Pass keys of type Comparable")
    public static <K, V> b7<K, V> D0(K k12, V v12, K k22, V v22, K k32, V v32, K k42, V v42, K k52, V v52, K k62, V v62, K k72, V v72, K k82, V v82) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    @c6
    @y5.e("Use toImmutableSortedMap")
    public static <T, K, V> Collector<T, ?, m6<K, V>> E(Function<? super T, ? extends K> keyFunction, Function<? super T, ? extends V> valueFunction) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    @y5.e("Pass keys of type Comparable")
    public static <K, V> b7<K, V> E0(K k12, V v12, K k22, V v22, K k32, V v32, K k42, V v42, K k52, V v52, K k62, V v62, K k72, V v72, K k82, V v82, K k92, V v92) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    @c6
    @y5.e("Use toImmutableSortedMap")
    public static <T, K, V> Collector<T, ?, m6<K, V>> F(Function<? super T, ? extends K> keyFunction, Function<? super T, ? extends V> valueFunction, BinaryOperator<V> mergeFunction) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    @y5.e("Pass keys of type Comparable")
    public static <K, V> b7<K, V> F0(K k12, V v12, K k22, V v22, K k32, V v32, K k42, V v42, K k52, V v52, K k62, V v62, K k72, V v72, K k82, V v82, K k92, V v92, K k10, V v10) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <K, V> b7<K, V> G0(Comparator<? super K> comparator, K k12, V v12) {
        k6 k6VarJ = k6.J(k12);
        comparator.getClass();
        return new b7<>(new q9(k6VarJ, comparator), k6.J(v12), null);
    }

    @Deprecated
    @SafeVarargs
    @y5.e("ImmutableSortedMap.ofEntries not currently available; use ImmutableSortedMap.copyOf")
    public static <K, V> b7<K, V> H0(Map.Entry<? extends K, ? extends V>... entries) {
        throw new UnsupportedOperationException();
    }

    public static /* synthetic */ int I(Comparator comparator, Map.Entry entry, Map.Entry entry2) {
        Objects.requireNonNull(entry);
        Objects.requireNonNull(entry2);
        return comparator.compare(entry.getKey(), entry2.getKey());
    }

    public static <K, V> b<K, V> I0(Comparator<K> comparator) {
        return new b<>(comparator);
    }

    public static <K extends Comparable<?>, V> b<K, V> J0() {
        s8.f83305e.getClass();
        return new b<>(t9.f83322c);
    }

    @Deprecated
    @y5.e("Use naturalOrder")
    public static <K, V> b<K, V> M() {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    @y5.e("Use naturalOrder (which does not accept an expected size)")
    public static <K, V> b<K, V> N(int expectedSize) {
        throw new UnsupportedOperationException();
    }

    public static <K, V> b7<K, V> O(Iterable<? extends Map.Entry<? extends K, ? extends V>> entries) {
        return P(entries, (z8) f82401j);
    }

    public static <K, V> b7<K, V> P(Iterable<? extends Map.Entry<? extends K, ? extends V>> entries, Comparator<? super K> comparator) {
        comparator.getClass();
        return Z(comparator, false, entries);
    }

    @c6
    public static <T, K, V> Collector<T, ?, b7<K, V>> Q0(Comparator<? super K> comparator, Function<? super T, ? extends K> keyFunction, Function<? super T, ? extends V> valueFunction) {
        return y2.U(comparator, keyFunction, valueFunction);
    }

    public static <K, V> b7<K, V> R(Map<? extends K, ? extends V> map) {
        return U(map, (z8) f82401j);
    }

    @c6
    public static <T, K, V> Collector<T, ?, b7<K, V>> R0(Comparator<? super K> comparator, Function<? super T, ? extends K> keyFunction, Function<? super T, ? extends V> valueFunction, BinaryOperator<V> mergeFunction) {
        return y2.V(comparator, keyFunction, valueFunction, mergeFunction);
    }

    public static <K, V> b7<K, V> S(Map<? extends K, ? extends V> map, Comparator<? super K> comparator) {
        comparator.getClass();
        return U(map, comparator);
    }

    private static <K, V> b7<K, V> U(Map<? extends K, ? extends V> map, Comparator<? super K> comparator) {
        boolean zEquals = false;
        if (map instanceof SortedMap) {
            Comparator<? super K> comparator2 = ((SortedMap) map).comparator();
            if (comparator2 != null) {
                zEquals = comparator.equals(comparator2);
            } else if (comparator == f82401j) {
                zEquals = true;
            }
        }
        if (zEquals && (map instanceof b7)) {
            b7<K, V> b7Var = (b7) map;
            if (!b7Var.o()) {
                return b7Var;
            }
        }
        return Z(comparator, zEquals, map.entrySet());
    }

    public static <K, V> b7<K, V> V(SortedMap<K, ? extends V> map) {
        Comparator comparator = map.comparator();
        if (comparator == null) {
            comparator = f82401j;
        }
        if (map instanceof b7) {
            b7<K, V> b7Var = (b7) map;
            if (!b7Var.o()) {
                return b7Var;
            }
        }
        return Z(comparator, true, map.entrySet());
    }

    static <K, V> b7<K, V> Y(Comparator<? super K> comparator) {
        return s8.f83305e.equals(comparator) ? (b7<K, V>) f82402k : new b7<>(i7.u0(comparator), l9.f82850h, null);
    }

    private static <K, V> b7<K, V> Z(Comparator<? super K> comparator, boolean sameComparator, Iterable<? extends Map.Entry<? extends K, ? extends V>> entries) {
        Map.Entry[] entryArr = (Map.Entry[]) n7.R(entries, m6.f82914e);
        return a0(comparator, sameComparator, entryArr, entryArr.length);
    }

    private static <K, V> b7<K, V> a0(final Comparator<? super K> comparator, boolean sameComparator, Map.Entry<K, V>[] entryArray, int size) {
        if (size == 0) {
            return Y(comparator);
        }
        if (size == 1) {
            Map.Entry<K, V> entry = entryArray[0];
            Objects.requireNonNull(entry);
            Map.Entry<K, V> entry2 = entry;
            return G0(comparator, entry2.getKey(), entry2.getValue());
        }
        Object[] objArr = new Object[size];
        Object[] objArr2 = new Object[size];
        if (sameComparator) {
            for (int i10 = 0; i10 < size; i10++) {
                Map.Entry<K, V> entry3 = entryArray[i10];
                Objects.requireNonNull(entry3);
                Map.Entry<K, V> entry4 = entry3;
                K key = entry4.getKey();
                V value = entry4.getValue();
                a3.a(key, value);
                objArr[i10] = key;
                objArr2[i10] = value;
            }
        } else {
            Arrays.sort(entryArray, 0, size, new Comparator() { // from class: com.google.common.collect.a7
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return b7.I(comparator, (Map.Entry) obj, (Map.Entry) obj2);
                }
            });
            Map.Entry<K, V> entry5 = entryArray[0];
            Objects.requireNonNull(entry5);
            Map.Entry<K, V> entry6 = entry5;
            Object key2 = entry6.getKey();
            objArr[0] = key2;
            V value2 = entry6.getValue();
            objArr2[0] = value2;
            a3.a(objArr[0], value2);
            int i11 = 1;
            while (i11 < size) {
                Map.Entry<K, V> entry7 = entryArray[i11 - 1];
                Objects.requireNonNull(entry7);
                Map.Entry<K, V> entry8 = entry7;
                Map.Entry<K, V> entry9 = entryArray[i11];
                Objects.requireNonNull(entry9);
                Map.Entry<K, V> entry10 = entry9;
                Object key3 = entry10.getKey();
                V value3 = entry10.getValue();
                a3.a(key3, value3);
                objArr[i11] = key3;
                objArr2[i11] = value3;
                m6.d(comparator.compare(key2, key3) != 0, "key", entry8, entry10);
                i11++;
                key2 = key3;
            }
        }
        return new b7<>(new q9(k6.q(objArr, size), comparator), k6.q(objArr2, size), null);
    }

    private static <K extends Comparable<? super K>, V> b7<K, V> b0(Map.Entry<K, V>... entries) {
        return a0(s8.f83305e, false, entries, entries.length);
    }

    private b7<K, V> d0(int fromIndex, int toIndex) {
        return (fromIndex == 0 && toIndex == this.f82405h.size()) ? this : fromIndex == toIndex ? Y(this.f82404g.f82679i) : new b7<>(this.f82404g.Z0(fromIndex, toIndex), this.f82405h.subList(fromIndex, toIndex), null);
    }

    public static <K extends Comparable<?>, V> b<K, V> i0() {
        return new b<>(s8.f83305e);
    }

    public static <K, V> b7<K, V> k0() {
        return (b7<K, V>) f82402k;
    }

    /* JADX WARN: Incorrect types in method signature: <K::Ljava/lang/Comparable<-TK;>;V:Ljava/lang/Object;>(TK;TV;)Lcom/google/common/collect/b7<TK;TV;>; */
    public static b7 l0(Comparable k12, Object v12) {
        return G0(s8.f83305e, k12, v12);
    }

    /* JADX WARN: Incorrect types in method signature: <K::Ljava/lang/Comparable<-TK;>;V:Ljava/lang/Object;>(TK;TV;TK;TV;)Lcom/google/common/collect/b7<TK;TV;>; */
    public static b7 m0(Comparable k12, Object v12, Comparable k22, Object v22) {
        return b0(m6.l(k12, v12), m6.l(k22, v22));
    }

    /* JADX WARN: Incorrect types in method signature: <K::Ljava/lang/Comparable<-TK;>;V:Ljava/lang/Object;>(TK;TV;TK;TV;TK;TV;)Lcom/google/common/collect/b7<TK;TV;>; */
    public static b7 n0(Comparable k12, Object v12, Comparable k22, Object v22, Comparable k32, Object v32) {
        return b0(m6.l(k12, v12), m6.l(k22, v22), m6.l(k32, v32));
    }

    /* JADX WARN: Incorrect types in method signature: <K::Ljava/lang/Comparable<-TK;>;V:Ljava/lang/Object;>(TK;TV;TK;TV;TK;TV;TK;TV;)Lcom/google/common/collect/b7<TK;TV;>; */
    public static b7 o0(Comparable k12, Object v12, Comparable k22, Object v22, Comparable k32, Object v32, Comparable k42, Object v42) {
        return b0(m6.l(k12, v12), m6.l(k22, v22), m6.l(k32, v32), m6.l(k42, v42));
    }

    /* JADX WARN: Incorrect types in method signature: <K::Ljava/lang/Comparable<-TK;>;V:Ljava/lang/Object;>(TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;)Lcom/google/common/collect/b7<TK;TV;>; */
    public static b7 p0(Comparable k12, Object v12, Comparable k22, Object v22, Comparable k32, Object v32, Comparable k42, Object v42, Comparable k52, Object v52) {
        return b0(m6.l(k12, v12), m6.l(k22, v22), m6.l(k32, v32), m6.l(k42, v42), m6.l(k52, v52));
    }

    /* JADX WARN: Incorrect types in method signature: <K::Ljava/lang/Comparable<-TK;>;V:Ljava/lang/Object;>(TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;)Lcom/google/common/collect/b7<TK;TV;>; */
    public static b7 q0(Comparable k12, Object v12, Comparable k22, Object v22, Comparable k32, Object v32, Comparable k42, Object v42, Comparable k52, Object v52, Comparable k62, Object v62) {
        return b0(m6.l(k12, v12), m6.l(k22, v22), m6.l(k32, v32), m6.l(k42, v42), m6.l(k52, v52), m6.l(k62, v62));
    }

    /* JADX WARN: Incorrect types in method signature: <K::Ljava/lang/Comparable<-TK;>;V:Ljava/lang/Object;>(TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;)Lcom/google/common/collect/b7<TK;TV;>; */
    public static b7 r0(Comparable k12, Object v12, Comparable k22, Object v22, Comparable k32, Object v32, Comparable k42, Object v42, Comparable k52, Object v52, Comparable k62, Object v62, Comparable k72, Object v72) {
        return b0(m6.l(k12, v12), m6.l(k22, v22), m6.l(k32, v32), m6.l(k42, v42), m6.l(k52, v52), m6.l(k62, v62), m6.l(k72, v72));
    }

    /* JADX WARN: Incorrect types in method signature: <K::Ljava/lang/Comparable<-TK;>;V:Ljava/lang/Object;>(TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;)Lcom/google/common/collect/b7<TK;TV;>; */
    public static b7 s0(Comparable k12, Object v12, Comparable k22, Object v22, Comparable k32, Object v32, Comparable k42, Object v42, Comparable k52, Object v52, Comparable k62, Object v62, Comparable k72, Object v72, Comparable k82, Object v82) {
        return b0(m6.l(k12, v12), m6.l(k22, v22), m6.l(k32, v32), m6.l(k42, v42), m6.l(k52, v52), m6.l(k62, v62), m6.l(k72, v72), m6.l(k82, v82));
    }

    /* JADX WARN: Incorrect types in method signature: <K::Ljava/lang/Comparable<-TK;>;V:Ljava/lang/Object;>(TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;)Lcom/google/common/collect/b7<TK;TV;>; */
    public static b7 t0(Comparable k12, Object v12, Comparable k22, Object v22, Comparable k32, Object v32, Comparable k42, Object v42, Comparable k52, Object v52, Comparable k62, Object v62, Comparable k72, Object v72, Comparable k82, Object v82, Comparable k92, Object v92) {
        return b0(m6.l(k12, v12), m6.l(k22, v22), m6.l(k32, v32), m6.l(k42, v42), m6.l(k52, v52), m6.l(k62, v62), m6.l(k72, v72), m6.l(k82, v82), m6.l(k92, v92));
    }

    /* JADX WARN: Incorrect types in method signature: <K::Ljava/lang/Comparable<-TK;>;V:Ljava/lang/Object;>(TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;)Lcom/google/common/collect/b7<TK;TV;>; */
    public static b7 u0(Comparable k12, Object v12, Comparable k22, Object v22, Comparable k32, Object v32, Comparable k42, Object v42, Comparable k52, Object v52, Comparable k62, Object v62, Comparable k72, Object v72, Comparable k82, Object v82, Comparable k92, Object v92, Comparable k10, Object v10) {
        return b0(m6.l(k12, v12), m6.l(k22, v22), m6.l(k32, v32), m6.l(k42, v42), m6.l(k52, v52), m6.l(k62, v62), m6.l(k72, v72), m6.l(k82, v82), m6.l(k92, v92), m6.l(k10, v10));
    }

    @Deprecated
    @y5.e("Pass a key of type Comparable")
    public static <K, V> b7<K, V> v0(K k12, V v12) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    @y5.e("Pass keys of type Comparable")
    public static <K, V> b7<K, V> x0(K k12, V v12, K k22, V v22) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    @y5.e("Pass keys of type Comparable")
    public static <K, V> b7<K, V> y0(K k12, V v12, K k22, V v22, K k32, V v32) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    @y5.e("Pass keys of type Comparable")
    public static <K, V> b7<K, V> z0(K k12, V v12, K k22, V v22, K k32, V v32, K k42, V v42) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.m6
    /* JADX INFO: renamed from: G */
    public g6<V> values() {
        return this.f82405h;
    }

    @Override // com.google.common.collect.m6
    @com.google.common.annotations.d
    Object H() {
        return new c(this);
    }

    public b7<K, V> L0(K fromKey, K toKey) {
        return subMap(fromKey, true, toKey, false);
    }

    @Override // java.util.NavigableMap
    /* JADX INFO: renamed from: N0, reason: merged with bridge method [inline-methods] */
    public b7<K, V> subMap(K fromKey, boolean fromInclusive, K toKey, boolean toInclusive) {
        fromKey.getClass();
        toKey.getClass();
        com.google.common.base.j0.y(this.f82404g.f82679i.compare(fromKey, toKey) <= 0, "expected fromKey <= toKey but %s > %s", fromKey, toKey);
        return headMap(toKey, toInclusive).tailMap(fromKey, fromInclusive);
    }

    public b7<K, V> O0(K fromKey) {
        return tailMap(fromKey, true);
    }

    @Override // java.util.NavigableMap
    /* JADX INFO: renamed from: P0, reason: merged with bridge method [inline-methods] */
    public b7<K, V> tailMap(K fromKey, boolean inclusive) {
        q9<K> q9Var = this.f82404g;
        fromKey.getClass();
        return d0(q9Var.b1(fromKey, inclusive), this.f82405h.size());
    }

    public i7<K> W() {
        return this.f82404g.descendingSet();
    }

    @Override // java.util.NavigableMap
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public b7<K, V> descendingMap() {
        b7<K, V> b7Var = this.f82406i;
        return b7Var == null ? isEmpty() ? Y(z8.v(this.f82404g.f82679i).l0()) : new b7<>((q9) this.f82404g.descendingSet(), this.f82405h.f0(), this) : b7Var;
    }

    @Override // java.util.NavigableMap
    @tb.a
    public Map.Entry<K, V> ceilingEntry(K key) {
        return tailMap(key, true).firstEntry();
    }

    @Override // java.util.NavigableMap
    @tb.a
    public K ceilingKey(K k10) {
        return (K) a8.T(ceilingEntry(k10));
    }

    @Override // java.util.SortedMap
    public Comparator<? super K> comparator() {
        return this.f82404g.f82679i;
    }

    @Override // java.util.NavigableMap
    public NavigableSet descendingKeySet() {
        return this.f82404g.descendingSet();
    }

    public b7<K, V> e0(K toKey) {
        return headMap(toKey, false);
    }

    @Override // com.google.common.collect.m6, java.util.Map, java.util.SortedMap
    public Set entrySet() {
        return super.entrySet();
    }

    @Override // java.util.NavigableMap
    @tb.a
    public Map.Entry<K, V> firstEntry() {
        if (isEmpty()) {
            return null;
        }
        return super.entrySet().b().get(0);
    }

    @Override // java.util.SortedMap
    public K firstKey() {
        return this.f82404g.first();
    }

    @Override // java.util.NavigableMap
    @tb.a
    public Map.Entry<K, V> floorEntry(K key) {
        return headMap(key, true).lastEntry();
    }

    @Override // java.util.NavigableMap
    @tb.a
    public K floorKey(K k10) {
        return (K) a8.T(floorEntry(k10));
    }

    @Override // java.util.NavigableMap
    /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
    public b7<K, V> headMap(K toKey, boolean inclusive) {
        q9<K> q9Var = this.f82404g;
        toKey.getClass();
        return d0(0, q9Var.a1(toKey, inclusive));
    }

    @Override // com.google.common.collect.m6, java.util.Map
    @tb.a
    public V get(@tb.a Object key) {
        int iIndexOf = this.f82404g.indexOf(key);
        if (iIndexOf == -1) {
            return null;
        }
        return this.f82405h.get(iIndexOf);
    }

    public i7<K> h0() {
        return this.f82404g;
    }

    @Override // java.util.NavigableMap
    @tb.a
    public Map.Entry<K, V> higherEntry(K key) {
        return tailMap(key, false).firstEntry();
    }

    @Override // java.util.NavigableMap
    @tb.a
    public K higherKey(K k10) {
        return (K) a8.T(higherEntry(k10));
    }

    @Override // com.google.common.collect.m6
    y6<Map.Entry<K, V>> i() {
        return isEmpty() ? y6.J() : new a();
    }

    @Override // com.google.common.collect.m6
    y6<K> j() {
        throw new AssertionError("should never be called");
    }

    public i7<K> j0() {
        return this.f82404g;
    }

    @Override // com.google.common.collect.m6
    g6<V> k() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.m6, java.util.Map, java.util.SortedMap
    public Set keySet() {
        return this.f82404g;
    }

    @Override // java.util.NavigableMap
    @tb.a
    public Map.Entry<K, V> lastEntry() {
        if (isEmpty()) {
            return null;
        }
        return super.entrySet().b().get(this.f82405h.size() - 1);
    }

    @Override // java.util.SortedMap
    public K lastKey() {
        return this.f82404g.last();
    }

    @Override // java.util.NavigableMap
    @tb.a
    public Map.Entry<K, V> lowerEntry(K key) {
        return headMap(key, false).lastEntry();
    }

    @Override // java.util.NavigableMap
    @tb.a
    public K lowerKey(K k10) {
        return (K) a8.T(lowerEntry(k10));
    }

    @Override // com.google.common.collect.m6
    /* JADX INFO: renamed from: m */
    public y6<Map.Entry<K, V>> entrySet() {
        return super.entrySet();
    }

    @Override // java.util.NavigableMap
    public NavigableSet navigableKeySet() {
        return this.f82404g;
    }

    @Override // com.google.common.collect.m6
    boolean o() {
        return this.f82404g.f83237l.j() || this.f82405h.j();
    }

    @Override // java.util.NavigableMap
    @Deprecated
    @y5.a
    @tb.a
    @y5.e("Always throws UnsupportedOperationException")
    public final Map.Entry<K, V> pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableMap
    @Deprecated
    @y5.a
    @tb.a
    @y5.e("Always throws UnsupportedOperationException")
    public final Map.Entry<K, V> pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.m6
    /* JADX INFO: renamed from: q */
    public y6 keySet() {
        return this.f82404g;
    }

    @Override // java.util.Map
    public int size() {
        return this.f82405h.size();
    }

    @Override // com.google.common.collect.m6, java.util.Map, java.util.SortedMap
    public Collection values() {
        return this.f82405h;
    }

    b7(q9<K> keySet, k6<V> valueList, @tb.a b7<K, V> descendingMap) {
        this.f82404g = keySet;
        this.f82405h = valueList;
        this.f82406i = descendingMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.NavigableMap, java.util.SortedMap
    public SortedMap headMap(Object toKey) {
        return headMap(toKey, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.NavigableMap, java.util.SortedMap
    public SortedMap subMap(Object fromKey, Object toKey) {
        return subMap(fromKey, true, toKey, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.NavigableMap, java.util.SortedMap
    public SortedMap tailMap(Object fromKey) {
        return tailMap(fromKey, true);
    }
}