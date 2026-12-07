package com.google.common.collect;

import com.google.common.collect.ab;
import com.google.common.collect.k6;
import com.google.common.collect.na;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collector;

/* JADX INFO: compiled from: ImmutableTable.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
public abstract class j7<R, C, V> extends q<R, C, V> implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f82735c = 912559;

    /* JADX INFO: compiled from: ImmutableTable.java */
    @y5.f
    public static final class a<R, C, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<na.a<R, C, V>> f82736a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.a
        private Comparator<? super R> f82737b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @tb.a
        private Comparator<? super C> f82738c;

        public j7<R, C, V> a() {
            return b();
        }

        public j7<R, C, V> b() {
            int size = this.f82736a.size();
            return size != 0 ? size != 1 ? s9.E(this.f82736a, this.f82737b, this.f82738c) : new aa((na.a) n7.z(this.f82736a)) : (j7<R, C, V>) ja.f82747h;
        }

        @y5.a
        a<R, C, V> c(a<R, C, V> other) {
            this.f82736a.addAll(other.f82736a);
            return this;
        }

        @y5.a
        public a<R, C, V> d(Comparator<? super C> columnComparator) {
            com.google.common.base.j0.F(columnComparator, "columnComparator");
            this.f82738c = columnComparator;
            return this;
        }

        @y5.a
        public a<R, C, V> e(Comparator<? super R> rowComparator) {
            com.google.common.base.j0.F(rowComparator, "rowComparator");
            this.f82737b = rowComparator;
            return this;
        }

        @y5.a
        public a<R, C, V> f(na.a<? extends R, ? extends C, ? extends V> cell) {
            if (!(cell instanceof ab.c)) {
                g(cell.b(), cell.a(), cell.getValue());
                return this;
            }
            ab.c cVar = (ab.c) cell;
            com.google.common.base.j0.F(cVar.b(), "row");
            com.google.common.base.j0.F(cVar.a(), "column");
            com.google.common.base.j0.F(cVar.getValue(), "value");
            this.f82736a.add(cell);
            return this;
        }

        @y5.a
        public a<R, C, V> g(R rowKey, C columnKey, V value) {
            this.f82736a.add(j7.g(rowKey, columnKey, value));
            return this;
        }

        @y5.a
        public a<R, C, V> h(na<? extends R, ? extends C, ? extends V> table) {
            Iterator<na.a<? extends R, ? extends C, ? extends V>> it = table.U3().iterator();
            while (it.hasNext()) {
                f(it.next());
            }
            return this;
        }
    }

    /* JADX INFO: compiled from: ImmutableTable.java */
    static final class b implements Serializable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final long f82739f = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object[] f82740a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object[] f82741b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Object[] f82742c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int[] f82743d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int[] f82744e;

        private b(Object[] rowKeys, Object[] columnKeys, Object[] cellValues, int[] cellRowIndices, int[] cellColumnIndices) {
            this.f82740a = rowKeys;
            this.f82741b = columnKeys;
            this.f82742c = cellValues;
            this.f82743d = cellRowIndices;
            this.f82744e = cellColumnIndices;
        }

        static b a(j7<?, ?, ?> table, int[] cellRowIndices, int[] cellColumnIndices) {
            return new b(table.t().toArray(), table.u4().toArray(), table.values().toArray(), cellRowIndices, cellColumnIndices);
        }

        Object b() {
            Object[] objArr = this.f82742c;
            if (objArr.length == 0) {
                return ja.f82747h;
            }
            int i10 = 0;
            if (objArr.length == 1) {
                return new aa(this.f82740a[0], this.f82741b[0], objArr[0]);
            }
            k6.a aVar = new k6.a(objArr.length);
            while (true) {
                Object[] objArr2 = this.f82742c;
                if (i10 >= objArr2.length) {
                    return s9.G(aVar.e(), y6.F(this.f82740a), y6.F(this.f82741b));
                }
                aVar.j(j7.g(this.f82740a[this.f82743d[i10]], this.f82741b[this.f82744e[i10]], objArr2[i10]));
                i10++;
            }
        }
    }

    j7() {
    }

    public static <R, C, V> a<R, C, V> e() {
        return new a<>();
    }

    static <R, C, V> na.a<R, C, V> g(R rowKey, C columnKey, V value) {
        com.google.common.base.j0.F(rowKey, "rowKey");
        com.google.common.base.j0.F(columnKey, "columnKey");
        com.google.common.base.j0.F(value, "value");
        return new ab.c(rowKey, columnKey, value);
    }

    public static <R, C, V> j7<R, C, V> l(na<? extends R, ? extends C, ? extends V> table) {
        return table instanceof j7 ? (j7) table : m(table.U3());
    }

    static <R, C, V> j7<R, C, V> m(Iterable<? extends na.a<? extends R, ? extends C, ? extends V>> cells) {
        a aVar = new a();
        Iterator<? extends na.a<? extends R, ? extends C, ? extends V>> it = cells.iterator();
        while (it.hasNext()) {
            aVar.f(it.next());
        }
        return aVar.b();
    }

    public static <R, C, V> j7<R, C, V> q() {
        return (j7<R, C, V>) ja.f82747h;
    }

    public static <R, C, V> j7<R, C, V> r(R rowKey, C columnKey, V value) {
        return new aa(rowKey, columnKey, value);
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    private void s(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @c6
    public static <T, R, C, V> Collector<T, ?, j7<R, C, V>> x(Function<? super T, ? extends R> rowFunction, Function<? super T, ? extends C> columnFunction, Function<? super T, ? extends V> valueFunction) {
        return za.j(rowFunction, columnFunction, valueFunction);
    }

    @c6
    public static <T, R, C, V> Collector<T, ?, j7<R, C, V>> y(Function<? super T, ? extends R> rowFunction, Function<? super T, ? extends C> columnFunction, Function<? super T, ? extends V> valueFunction, BinaryOperator<V> mergeFunction) {
        return za.k(rowFunction, columnFunction, valueFunction, mergeFunction);
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    abstract Object A();

    @Override // com.google.common.collect.q, com.google.common.collect.na
    @Deprecated
    @y5.e("Always throws UnsupportedOperationException")
    public final void A3(na<? extends R, ? extends C, ? extends V> table) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.q
    /* bridge */ /* synthetic */ Iterator a() {
        f();
        throw null;
    }

    @Override // com.google.common.collect.q, com.google.common.collect.na
    @Deprecated
    @y5.e("Always throws UnsupportedOperationException")
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.q, com.google.common.collect.na
    public boolean contains(@tb.a Object rowKey, @tb.a Object columnKey) {
        return get(rowKey, columnKey) != null;
    }

    @Override // com.google.common.collect.q, com.google.common.collect.na
    public boolean containsValue(@tb.a Object value) {
        return values().contains(value);
    }

    @Override // com.google.common.collect.q
    final Iterator<V> d() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.q, com.google.common.collect.na
    public boolean equals(@tb.a Object obj) {
        return ab.c(this, obj);
    }

    final mb<na.a<R, C, V>> f() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.q, com.google.common.collect.na
    @tb.a
    public /* bridge */ /* synthetic */ Object get(@tb.a Object rowKey, @tb.a Object columnKey) {
        return super.get(rowKey, columnKey);
    }

    @Override // com.google.common.collect.q, com.google.common.collect.na
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public y6<na.a<R, C, V>> U3() {
        return (y6) super.U3();
    }

    @Override // com.google.common.collect.q, com.google.common.collect.na
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.na
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public m6<R, V> u1(C columnKey) {
        com.google.common.base.j0.F(columnKey, "columnKey");
        return (m6) com.google.common.base.b0.a((m6) m1().get(columnKey), m9.f82982o);
    }

    @Override // com.google.common.collect.q, com.google.common.collect.na
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // com.google.common.collect.q, com.google.common.collect.na
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public y6<C> u4() {
        return m1().keySet();
    }

    @Override // com.google.common.collect.na
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public abstract m6<C, Map<R, V>> m1();

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.q
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public abstract y6<na.a<R, C, V>> b();

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.q
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public abstract g6<V> c();

    @Override // com.google.common.collect.q, com.google.common.collect.na
    @Deprecated
    @y5.a
    @tb.a
    @y5.e("Always throws UnsupportedOperationException")
    public final V remove(@tb.a Object rowKey, @tb.a Object columnKey) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.q
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.google.common.collect.na
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public m6<C, V> I4(R rowKey) {
        com.google.common.base.j0.F(rowKey, "rowKey");
        return (m6) com.google.common.base.b0.a((m6) o().get(rowKey), m9.f82982o);
    }

    @Override // com.google.common.collect.q, com.google.common.collect.na
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public y6<R> t() {
        return o().keySet();
    }

    @Override // com.google.common.collect.q, com.google.common.collect.na
    public /* bridge */ /* synthetic */ boolean v0(@tb.a Object columnKey) {
        return super.v0(columnKey);
    }

    @Override // com.google.common.collect.na
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public abstract m6<R, Map<C, V>> o();

    @Override // com.google.common.collect.q, com.google.common.collect.na
    public /* bridge */ /* synthetic */ boolean w4(@tb.a Object rowKey) {
        return super.w4(rowKey);
    }

    @Override // com.google.common.collect.q, com.google.common.collect.na
    @Deprecated
    @y5.a
    @tb.a
    @y5.e("Always throws UnsupportedOperationException")
    public final V y1(R rowKey, C columnKey, V value) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.q, com.google.common.collect.na
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public g6<V> values() {
        return (g6) super.values();
    }
}