package com.google.common.collect;

import com.google.common.collect.m6;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collector;

/* JADX INFO: compiled from: ImmutableBiMap.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true, serializable = true)
public abstract class e6<K, V> extends m6<K, V> implements w<K, V> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final long f82554g = 912559;

    /* JADX INFO: compiled from: ImmutableBiMap.java */
    public static final class a<K, V> extends m6.b<K, V> {
        public a() {
        }

        @Override // com.google.common.collect.m6.b
        public m6 a() {
            return d();
        }

        @Override // com.google.common.collect.m6.b
        @Deprecated
        @y5.e
        public /* bridge */ /* synthetic */ m6 c() {
            o();
            throw null;
        }

        @Override // com.google.common.collect.m6.b
        @y5.a
        m6.b e(m6.b builder) {
            super.e(builder);
            return this;
        }

        @Override // com.google.common.collect.m6.b
        @y5.a
        public m6.b h(Comparator valueComparator) {
            super.h(valueComparator);
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.m6.b
        @y5.a
        public m6.b i(Object key, Object value) {
            super.i(key, value);
            return this;
        }

        @Override // com.google.common.collect.m6.b
        @y5.a
        public m6.b j(Map.Entry entry) {
            super.j(entry);
            return this;
        }

        @Override // com.google.common.collect.m6.b
        @y5.a
        public m6.b k(Iterable entries) {
            super.k(entries);
            return this;
        }

        @Override // com.google.common.collect.m6.b
        @y5.a
        public m6.b l(Map map) {
            super.l(map);
            return this;
        }

        public e6<K, V> n() {
            return d();
        }

        @Deprecated
        @y5.e
        public e6<K, V> o() {
            throw new UnsupportedOperationException("Not supported for bimaps");
        }

        @Override // com.google.common.collect.m6.b
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public e6<K, V> d() {
            int i10 = this.f82924c;
            if (i10 == 0) {
                return k9.f82803m;
            }
            if (this.f82922a != null) {
                if (this.f82925d) {
                    this.f82923b = Arrays.copyOf(this.f82923b, i10 * 2);
                }
                m6.b.m(this.f82923b, this.f82924c, this.f82922a);
            }
            this.f82925d = true;
            return new k9(this.f82923b, this.f82924c);
        }

        @y5.a
        a<K, V> q(m6.b<K, V> builder) {
            super.e(builder);
            return this;
        }

        @y5.a
        public a<K, V> r(Comparator<? super V> valueComparator) {
            super.h(valueComparator);
            return this;
        }

        @y5.a
        public a<K, V> s(K key, V value) {
            super.i(key, value);
            return this;
        }

        @y5.a
        public a<K, V> t(Map.Entry<? extends K, ? extends V> entry) {
            super.j(entry);
            return this;
        }

        @y5.a
        public a<K, V> u(Iterable<? extends Map.Entry<? extends K, ? extends V>> entries) {
            super.k(entries);
            return this;
        }

        @y5.a
        public a<K, V> v(Map<? extends K, ? extends V> map) {
            super.l(map);
            return this;
        }

        a(int size) {
            super(size);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ImmutableBiMap.java */
    @com.google.common.annotations.d
    static class b<K, V> extends m6.e<K, V> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f82555e = 0;

        b(e6<K, V> bimap) {
            super(bimap);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.m6.e
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public a<K, V> b(int size) {
            return new a<>(size);
        }
    }

    e6() {
    }

    @com.google.common.annotations.d
    private void D(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Deprecated
    @c6
    @y5.e("Use toImmutableBiMap")
    public static <T, K, V> Collector<T, ?, m6<K, V>> E(Function<? super T, ? extends K> keyFunction, Function<? super T, ? extends V> valueFunction) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    @c6
    @y5.e("Use toImmutableBiMap")
    public static <T, K, V> Collector<T, ?, m6<K, V>> F(Function<? super T, ? extends K> keyFunction, Function<? super T, ? extends V> valueFunction, BinaryOperator<V> mergeFunction) {
        throw new UnsupportedOperationException();
    }

    public static <K, V> a<K, V> I() {
        return new a<>();
    }

    public static <K, V> a<K, V> J(int expectedSize) {
        a3.b(expectedSize, "expectedSize");
        return new a<>(expectedSize);
    }

    public static <K, V> e6<K, V> K(Iterable<? extends Map.Entry<? extends K, ? extends V>> entries) {
        a aVar = new a(entries instanceof Collection ? ((Collection) entries).size() : 4);
        aVar.u(entries);
        return aVar.d();
    }

    public static <K, V> e6<K, V> L(Map<? extends K, ? extends V> map) {
        if (map instanceof e6) {
            e6<K, V> e6Var = (e6) map;
            if (!e6Var.o()) {
                return e6Var;
            }
        }
        return K(map.entrySet());
    }

    public static <K, V> e6<K, V> O() {
        return k9.f82803m;
    }

    public static <K, V> e6<K, V> P(K k12, V v12) {
        a3.a(k12, v12);
        return new k9(new Object[]{k12, v12}, 1);
    }

    public static <K, V> e6<K, V> R(K k12, V v12, K k22, V v22) {
        a3.a(k12, v12);
        a3.a(k22, v22);
        return new k9(new Object[]{k12, v12, k22, v22}, 2);
    }

    public static <K, V> e6<K, V> S(K k12, V v12, K k22, V v22, K k32, V v32) {
        a3.a(k12, v12);
        a3.a(k22, v22);
        a3.a(k32, v32);
        return new k9(new Object[]{k12, v12, k22, v22, k32, v32}, 3);
    }

    public static <K, V> e6<K, V> U(K k12, V v12, K k22, V v22, K k32, V v32, K k42, V v42) {
        a3.a(k12, v12);
        a3.a(k22, v22);
        a3.a(k32, v32);
        a3.a(k42, v42);
        return new k9(new Object[]{k12, v12, k22, v22, k32, v32, k42, v42}, 4);
    }

    public static <K, V> e6<K, V> V(K k12, V v12, K k22, V v22, K k32, V v32, K k42, V v42, K k52, V v52) {
        a3.a(k12, v12);
        a3.a(k22, v22);
        a3.a(k32, v32);
        a3.a(k42, v42);
        a3.a(k52, v52);
        return new k9(new Object[]{k12, v12, k22, v22, k32, v32, k42, v42, k52, v52}, 5);
    }

    public static <K, V> e6<K, V> W(K k12, V v12, K k22, V v22, K k32, V v32, K k42, V v42, K k52, V v52, K k62, V v62) {
        a3.a(k12, v12);
        a3.a(k22, v22);
        a3.a(k32, v32);
        a3.a(k42, v42);
        a3.a(k52, v52);
        a3.a(k62, v62);
        return new k9(new Object[]{k12, v12, k22, v22, k32, v32, k42, v42, k52, v52, k62, v62}, 6);
    }

    public static <K, V> e6<K, V> X(K k12, V v12, K k22, V v22, K k32, V v32, K k42, V v42, K k52, V v52, K k62, V v62, K k72, V v72) {
        a3.a(k12, v12);
        a3.a(k22, v22);
        a3.a(k32, v32);
        a3.a(k42, v42);
        a3.a(k52, v52);
        a3.a(k62, v62);
        a3.a(k72, v72);
        return new k9(new Object[]{k12, v12, k22, v22, k32, v32, k42, v42, k52, v52, k62, v62, k72, v72}, 7);
    }

    public static <K, V> e6<K, V> Y(K k12, V v12, K k22, V v22, K k32, V v32, K k42, V v42, K k52, V v52, K k62, V v62, K k72, V v72, K k82, V v82) {
        a3.a(k12, v12);
        a3.a(k22, v22);
        a3.a(k32, v32);
        a3.a(k42, v42);
        a3.a(k52, v52);
        a3.a(k62, v62);
        a3.a(k72, v72);
        a3.a(k82, v82);
        return new k9(new Object[]{k12, v12, k22, v22, k32, v32, k42, v42, k52, v52, k62, v62, k72, v72, k82, v82}, 8);
    }

    public static <K, V> e6<K, V> Z(K k12, V v12, K k22, V v22, K k32, V v32, K k42, V v42, K k52, V v52, K k62, V v62, K k72, V v72, K k82, V v82, K k92, V v92) {
        a3.a(k12, v12);
        a3.a(k22, v22);
        a3.a(k32, v32);
        a3.a(k42, v42);
        a3.a(k52, v52);
        a3.a(k62, v62);
        a3.a(k72, v72);
        a3.a(k82, v82);
        a3.a(k92, v92);
        return new k9(new Object[]{k12, v12, k22, v22, k32, v32, k42, v42, k52, v52, k62, v62, k72, v72, k82, v82, k92, v92}, 9);
    }

    public static <K, V> e6<K, V> a0(K k12, V v12, K k22, V v22, K k32, V v32, K k42, V v42, K k52, V v52, K k62, V v62, K k72, V v72, K k82, V v82, K k92, V v92, K k10, V v10) {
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
        return new k9(new Object[]{k12, v12, k22, v22, k32, v32, k42, v42, k52, v52, k62, v62, k72, v72, k82, v82, k92, v92, k10, v10}, 10);
    }

    @SafeVarargs
    public static <K, V> e6<K, V> b0(Map.Entry<? extends K, ? extends V>... entries) {
        return K(Arrays.asList(entries));
    }

    @c6
    public static <T, K, V> Collector<T, ?, e6<K, V>> d0(Function<? super T, ? extends K> keyFunction, Function<? super T, ? extends V> valueFunction) {
        return y2.G(keyFunction, valueFunction);
    }

    @Override // com.google.common.collect.m6
    @com.google.common.annotations.d
    Object H() {
        return new b((m6) this);
    }

    final y6<V> M() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.w
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public abstract e6<V, K> w2();

    @Override // com.google.common.collect.w
    @Deprecated
    @y5.a
    @tb.a
    @y5.e("Always throws UnsupportedOperationException")
    public final V N1(K key, V value) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.m6, java.util.Map, java.util.SortedMap
    /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
    public y6<V> values() {
        return w2().keySet();
    }

    @Override // com.google.common.collect.m6
    /* bridge */ /* synthetic */ g6 k() {
        M();
        throw null;
    }
}