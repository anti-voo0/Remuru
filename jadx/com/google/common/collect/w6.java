package com.google.common.collect;

import com.google.common.collect.da;
import com.google.common.collect.k6;
import com.google.common.collect.t3;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.function.Function;
import java.util.stream.Collector;

/* JADX INFO: compiled from: ImmutableRangeMap.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@z3
public class w6<K extends Comparable<?>, V> implements g9<K, V>, Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final w6<Comparable<?>, Object> f83434c = new w6<>(k6.I(), l9.f82850h);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f83435d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient k6<e9<K>> f83436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient k6<V> f83437b;

    /* JADX INFO: compiled from: ImmutableRangeMap.java */
    class a extends k6<e9<K>> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f83438f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f83439g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ e9 f83440h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ w6 f83441i;

        a(final w6 this$0, final int val$len, final int val$off, final e9 val$range) {
            this.f83438f = val$len;
            this.f83439g = val$off;
            this.f83440h = val$range;
            this.f83441i = this$0;
        }

        @Override // com.google.common.collect.g6
        boolean j() {
            return true;
        }

        @Override // com.google.common.collect.k6, com.google.common.collect.g6
        @com.google.common.annotations.d
        Object n() {
            return super.n();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.List
        /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
        public e9<K> get(int index) {
            com.google.common.base.j0.C(index, this.f83438f);
            return (index == 0 || index == this.f83438f + (-1)) ? ((e9) this.f83441i.f83436a.get(index + this.f83439g)).s(this.f83440h) : (e9) this.f83441i.f83436a.get(index + this.f83439g);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f83438f;
        }
    }

    /* JADX INFO: compiled from: ImmutableRangeMap.java */
    class b extends w6<K, V> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ e9 f83442e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ w6 f83443f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ w6 f83444g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(final w6 this$0, k6 ranges, k6 values, final e9 val$range, final w6 val$outer) {
            super(ranges, values);
            this.f83442e = val$range;
            this.f83443f = val$outer;
            this.f83444g = this$0;
        }

        @Override // com.google.common.collect.w6, com.google.common.collect.g9
        public /* bridge */ /* synthetic */ Map e() {
            return super.e();
        }

        @Override // com.google.common.collect.w6, com.google.common.collect.g9
        public /* bridge */ /* synthetic */ Map g() {
            return super.g();
        }

        @Override // com.google.common.collect.w6, com.google.common.collect.g9
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public w6<K, V> d(e9<K> subRange) {
            return this.f83442e.t(subRange) ? this.f83443f.d(subRange.s(this.f83442e)) : w6.p();
        }

        @Override // com.google.common.collect.w6
        @com.google.common.annotations.d
        Object u() {
            return super.u();
        }
    }

    /* JADX INFO: compiled from: ImmutableRangeMap.java */
    @y5.f
    public static final class c<K extends Comparable<?>, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<Map.Entry<e9<K>, V>> f83445a = new ArrayList();

        public w6<K, V> a() {
            Collections.sort(this.f83445a, e9.C().g0());
            k6.a aVar = new k6.a(this.f83445a.size());
            k6.a aVar2 = new k6.a(this.f83445a.size());
            for (int i10 = 0; i10 < this.f83445a.size(); i10++) {
                e9<K> key = this.f83445a.get(i10).getKey();
                if (i10 > 0) {
                    e9<K> key2 = this.f83445a.get(i10 - 1).getKey();
                    if (key.t(key2) && !key.s(key2).u()) {
                        throw new IllegalArgumentException("Overlapping ranges: range " + key2 + " overlaps with entry " + key);
                    }
                }
                aVar.j(key);
                aVar2.j(this.f83445a.get(i10).getValue());
            }
            return new w6<>(aVar.l(), aVar2.l());
        }

        @y5.a
        c<K, V> b(c<K, V> builder) {
            this.f83445a.addAll(builder.f83445a);
            return this;
        }

        @y5.a
        public c<K, V> c(e9<K> range, V value) {
            range.getClass();
            value.getClass();
            com.google.common.base.j0.u(!range.u(), "Range must not be empty, but was %s", range);
            this.f83445a.add(new h6(range, value));
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @y5.a
        public c<K, V> d(g9<K, ? extends V> rangeMap) {
            for (Map.Entry entry : rangeMap.e().entrySet()) {
                c((e9) entry.getKey(), entry.getValue());
            }
            return this;
        }
    }

    /* JADX INFO: compiled from: ImmutableRangeMap.java */
    private static class d<K extends Comparable<?>, V> implements Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f83446b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final m6<e9<K>, V> f83447a;

        d(m6<e9<K>, V> mapOfRanges) {
            this.f83447a = mapOfRanges;
        }

        Object a() {
            c cVar = new c();
            mb<Map.Entry<e9<K>, V>> it = this.f83447a.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<e9<K>, V> next = it.next();
                cVar.c(next.getKey(), next.getValue());
            }
            return cVar.a();
        }

        Object b() {
            return this.f83447a.isEmpty() ? w6.p() : a();
        }
    }

    w6(k6<e9<K>> ranges, k6<V> values) {
        this.f83436a = ranges;
        this.f83437b = values;
    }

    public static <K extends Comparable<?>, V> c<K, V> n() {
        return new c<>();
    }

    public static <K extends Comparable<?>, V> w6<K, V> o(g9<K, ? extends V> rangeMap) {
        if (rangeMap instanceof w6) {
            return (w6) rangeMap;
        }
        Map mapE = rangeMap.e();
        k6.a aVar = new k6.a(mapE.size());
        k6.a aVar2 = new k6.a(mapE.size());
        for (Map.Entry entry : mapE.entrySet()) {
            aVar.j((e9) entry.getKey());
            aVar2.j(entry.getValue());
        }
        return new w6<>(aVar.l(), aVar2.l());
    }

    public static <K extends Comparable<?>, V> w6<K, V> p() {
        return (w6<K, V>) f83434c;
    }

    public static <K extends Comparable<?>, V> w6<K, V> q(e9<K> range, V value) {
        return new w6<>(k6.J(range), k6.J(value));
    }

    @com.google.common.annotations.d
    private void r(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @c6
    public static <T, K extends Comparable<? super K>, V> Collector<T, ?, w6<K, V>> t(Function<? super T, e9<K>> keyFunction, Function<? super T, ? extends V> valueFunction) {
        return y2.Q(keyFunction, valueFunction);
    }

    @Override // com.google.common.collect.g9
    @Deprecated
    @y5.e("Always throws UnsupportedOperationException")
    public final void a(e9<K> range) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.g9
    public e9<K> c() {
        if (this.f83436a.isEmpty()) {
            throw new NoSuchElementException();
        }
        return e9.k(this.f83436a.get(0).f82558a, this.f83436a.get(r1.size() - 1).f82559b);
    }

    @Override // com.google.common.collect.g9
    @Deprecated
    @y5.e("Always throws UnsupportedOperationException")
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.g9
    public boolean equals(@tb.a Object o10) {
        if (o10 instanceof g9) {
            return e().equals(((g9) o10).e());
        }
        return false;
    }

    @Override // com.google.common.collect.g9
    @tb.a
    public Map.Entry<e9<K>, V> f(K key) {
        int iB = da.b(this.f83436a, new v6(), new t3.e(key), s8.f83305e, da.c.ANY_PRESENT, da.b.NEXT_LOWER);
        if (iB == -1) {
            return null;
        }
        e9<K> e9Var = this.f83436a.get(iB);
        if (e9Var.i(key)) {
            return new h6(e9Var, this.f83437b.get(iB));
        }
        return null;
    }

    @Override // com.google.common.collect.g9
    @Deprecated
    @y5.e("Always throws UnsupportedOperationException")
    public final void h(g9<K, ? extends V> rangeMap) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.g9
    public int hashCode() {
        return e().hashCode();
    }

    @Override // com.google.common.collect.g9
    @Deprecated
    @y5.e("Always throws UnsupportedOperationException")
    public final void i(e9<K> range, V value) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.g9
    @tb.a
    public V j(K key) {
        int iB = da.b(this.f83436a, new v6(), new t3.e(key), s8.f83305e, da.c.ANY_PRESENT, da.b.NEXT_LOWER);
        if (iB != -1 && this.f83436a.get(iB).i(key)) {
            return this.f83437b.get(iB);
        }
        return null;
    }

    @Override // com.google.common.collect.g9
    @Deprecated
    @y5.e("Always throws UnsupportedOperationException")
    public final void k(e9<K> range, V value) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.g9
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public m6<e9<K>, V> g() {
        return this.f83436a.isEmpty() ? (m6<e9<K>, V>) m9.f82982o : new b7(new q9(this.f83436a.f0(), e9.C().l0()), this.f83437b.f0(), null);
    }

    @Override // com.google.common.collect.g9
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public m6<e9<K>, V> e() {
        return this.f83436a.isEmpty() ? (m6<e9<K>, V>) m9.f82982o : new b7(new q9(this.f83436a, e9.C()), this.f83437b, null);
    }

    @Override // com.google.common.collect.g9
    /* JADX INFO: renamed from: s */
    public w6<K, V> d(e9<K> e9Var) {
        e9Var.getClass();
        if (e9Var.u()) {
            return (w6<K, V>) f83434c;
        }
        if (this.f83436a.isEmpty() || e9Var.n(c())) {
            return this;
        }
        k6<e9<K>> k6Var = this.f83436a;
        u6 u6Var = new u6();
        t3 t3Var = e9Var.f82558a;
        da.c cVar = da.c.FIRST_AFTER;
        da.b bVar = da.b.NEXT_HIGHER;
        int iA = da.a(k6Var, u6Var, t3Var, cVar, bVar);
        int iA2 = da.a(this.f83436a, new v6(), e9Var.f82559b, da.c.ANY_PRESENT, bVar);
        return iA >= iA2 ? (w6<K, V>) f83434c : new b(this, new a(this, iA2 - iA, iA, e9Var), this.f83437b.subList(iA, iA2), e9Var, this);
    }

    @Override // com.google.common.collect.g9
    public String toString() {
        return e().toString();
    }

    Object u() {
        return new d(e());
    }
}