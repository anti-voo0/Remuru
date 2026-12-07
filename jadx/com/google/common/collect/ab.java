package com.google.common.collect;

import com.google.common.collect.a8;
import com.google.common.collect.b3;
import com.google.common.collect.ma;
import com.google.common.collect.na;
import com.google.common.collect.o7;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collector;

/* JADX INFO: compiled from: Tables.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
public final class ab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.common.base.t<? extends Map<?, ?>, ? extends Map<?, ?>> f82365a = new a();

    /* JADX INFO: compiled from: Tables.java */
    class a implements com.google.common.base.t<Map<Object, Object>, Map<Object, Object>> {
        a() {
        }

        @Override // com.google.common.base.t
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map<Object, Object> apply(Map<Object, Object> input) {
            return Collections.unmodifiableMap(input);
        }
    }

    /* JADX INFO: compiled from: Tables.java */
    static abstract class b<R, C, V> implements na.a<R, C, V> {
        b() {
        }

        @Override // com.google.common.collect.na.a
        public boolean equals(@tb.a Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof na.a) {
                na.a aVar = (na.a) obj;
                if (com.google.common.base.d0.a(b(), aVar.b()) && com.google.common.base.d0.a(a(), aVar.a()) && com.google.common.base.d0.a(getValue(), aVar.getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.collect.na.a
        public int hashCode() {
            return Arrays.hashCode(new Object[]{b(), a(), getValue()});
        }

        public String toString() {
            return "(" + b() + "," + a() + ")=" + getValue();
        }
    }

    /* JADX INFO: compiled from: Tables.java */
    static final class c<R, C, V> extends b<R, C, V> implements Serializable {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f82366d = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @a9
        private final R f82367a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @a9
        private final C f82368b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @a9
        private final V f82369c;

        c(@a9 R rowKey, @a9 C columnKey, @a9 V value) {
            this.f82367a = rowKey;
            this.f82368b = columnKey;
            this.f82369c = value;
        }

        @Override // com.google.common.collect.na.a
        @a9
        public C a() {
            return this.f82368b;
        }

        @Override // com.google.common.collect.na.a
        @a9
        public R b() {
            return this.f82367a;
        }

        @Override // com.google.common.collect.na.a
        @a9
        public V getValue() {
            return this.f82369c;
        }
    }

    /* JADX INFO: compiled from: Tables.java */
    private static class d<R, C, V1, V2> extends q<R, C, V2> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final na<R, C, V1> f82370c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final com.google.common.base.t<? super V1, V2> f82371d;

        /* JADX INFO: compiled from: Tables.java */
        class a implements com.google.common.base.t<na.a<R, C, V1>, na.a<R, C, V2>> {
            a() {
            }

            @Override // com.google.common.base.t
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public na.a<R, C, V2> apply(na.a<R, C, V1> cell) {
                return new c(cell.b(), cell.a(), d.this.f82371d.apply(cell.getValue()));
            }
        }

        /* JADX INFO: compiled from: Tables.java */
        class b implements com.google.common.base.t<Map<C, V1>, Map<C, V2>> {
            b() {
            }

            @Override // com.google.common.base.t
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map<C, V2> apply(Map<C, V1> row) {
                return a8.D0(row, d.this.f82371d);
            }
        }

        /* JADX INFO: compiled from: Tables.java */
        class c implements com.google.common.base.t<Map<R, V1>, Map<R, V2>> {
            c() {
            }

            @Override // com.google.common.base.t
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map<R, V2> apply(Map<R, V1> column) {
                return a8.D0(column, d.this.f82371d);
            }
        }

        d(na<R, C, V1> fromTable, com.google.common.base.t<? super V1, V2> function) {
            fromTable.getClass();
            this.f82370c = fromTable;
            function.getClass();
            this.f82371d = function;
        }

        @Override // com.google.common.collect.q, com.google.common.collect.na
        public void A3(na<? extends R, ? extends C, ? extends V2> table) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.na
        public Map<C, V2> I4(@a9 R rowKey) {
            return a8.D0(this.f82370c.I4(rowKey), this.f82371d);
        }

        @Override // com.google.common.collect.q
        Iterator<na.a<R, C, V2>> a() {
            return new o7.g(this.f82370c.U3().iterator(), e());
        }

        @Override // com.google.common.collect.q
        Collection<V2> c() {
            return new b3.f(this.f82370c.values(), this.f82371d);
        }

        @Override // com.google.common.collect.q, com.google.common.collect.na
        public void clear() {
            this.f82370c.clear();
        }

        @Override // com.google.common.collect.q, com.google.common.collect.na
        public boolean contains(@tb.a Object rowKey, @tb.a Object columnKey) {
            return this.f82370c.contains(rowKey, columnKey);
        }

        com.google.common.base.t<na.a<R, C, V1>, na.a<R, C, V2>> e() {
            return new a();
        }

        @Override // com.google.common.collect.q, com.google.common.collect.na
        @tb.a
        public V2 get(@tb.a Object obj, @tb.a Object obj2) {
            if (contains(obj, obj2)) {
                return (V2) this.f82371d.apply(this.f82370c.get(obj, obj2));
            }
            return null;
        }

        @Override // com.google.common.collect.na
        public Map<C, Map<R, V2>> m1() {
            return new a8.i0(this.f82370c.m1(), new a8.m(new c()));
        }

        @Override // com.google.common.collect.na
        public Map<R, Map<C, V2>> o() {
            return new a8.i0(this.f82370c.o(), new a8.m(new b()));
        }

        @Override // com.google.common.collect.q, com.google.common.collect.na
        @tb.a
        public V2 remove(@tb.a Object obj, @tb.a Object obj2) {
            if (contains(obj, obj2)) {
                return (V2) this.f82371d.apply(this.f82370c.remove(obj, obj2));
            }
            return null;
        }

        @Override // com.google.common.collect.na
        public int size() {
            return this.f82370c.size();
        }

        @Override // com.google.common.collect.q, com.google.common.collect.na
        public Set<R> t() {
            return this.f82370c.t();
        }

        @Override // com.google.common.collect.na
        public Map<R, V2> u1(@a9 C columnKey) {
            return a8.D0(this.f82370c.u1(columnKey), this.f82371d);
        }

        @Override // com.google.common.collect.q, com.google.common.collect.na
        public Set<C> u4() {
            return this.f82370c.u4();
        }

        @Override // com.google.common.collect.q, com.google.common.collect.na
        @tb.a
        public V2 y1(@a9 R rowKey, @a9 C columnKey, @a9 V2 value) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: compiled from: Tables.java */
    private static class e<C, R, V> extends q<C, R, V> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final na<R, C, V> f82375c;

        e(na<R, C, V> original) {
            original.getClass();
            this.f82375c = original;
        }

        @Override // com.google.common.collect.q, com.google.common.collect.na
        public void A3(na<? extends C, ? extends R, ? extends V> table) {
            this.f82375c.A3(ab.j(table));
        }

        @Override // com.google.common.collect.na
        public Map<R, V> I4(@a9 C rowKey) {
            return this.f82375c.u1(rowKey);
        }

        @Override // com.google.common.collect.q
        Iterator<na.a<C, R, V>> a() {
            return new o7.g(this.f82375c.U3().iterator(), new bb());
        }

        @Override // com.google.common.collect.q, com.google.common.collect.na
        public void clear() {
            this.f82375c.clear();
        }

        @Override // com.google.common.collect.q, com.google.common.collect.na
        public boolean contains(@tb.a Object rowKey, @tb.a Object columnKey) {
            return this.f82375c.contains(columnKey, rowKey);
        }

        @Override // com.google.common.collect.q, com.google.common.collect.na
        public boolean containsValue(@tb.a Object value) {
            return this.f82375c.containsValue(value);
        }

        @Override // com.google.common.collect.q, com.google.common.collect.na
        @tb.a
        public V get(@tb.a Object rowKey, @tb.a Object columnKey) {
            return this.f82375c.get(columnKey, rowKey);
        }

        @Override // com.google.common.collect.na
        public Map<R, Map<C, V>> m1() {
            return this.f82375c.o();
        }

        @Override // com.google.common.collect.na
        public Map<C, Map<R, V>> o() {
            return this.f82375c.m1();
        }

        @Override // com.google.common.collect.q, com.google.common.collect.na
        @tb.a
        public V remove(@tb.a Object rowKey, @tb.a Object columnKey) {
            return this.f82375c.remove(columnKey, rowKey);
        }

        @Override // com.google.common.collect.na
        public int size() {
            return this.f82375c.size();
        }

        @Override // com.google.common.collect.q, com.google.common.collect.na
        public Set<C> t() {
            return this.f82375c.u4();
        }

        @Override // com.google.common.collect.na
        public Map<C, V> u1(@a9 R columnKey) {
            return this.f82375c.I4(columnKey);
        }

        @Override // com.google.common.collect.q, com.google.common.collect.na
        public Set<R> u4() {
            return this.f82375c.t();
        }

        @Override // com.google.common.collect.q, com.google.common.collect.na
        public boolean v0(@tb.a Object columnKey) {
            return this.f82375c.w4(columnKey);
        }

        @Override // com.google.common.collect.q, com.google.common.collect.na
        public Collection<V> values() {
            return this.f82375c.values();
        }

        @Override // com.google.common.collect.q, com.google.common.collect.na
        public boolean w4(@tb.a Object rowKey) {
            return this.f82375c.v0(rowKey);
        }

        @Override // com.google.common.collect.q, com.google.common.collect.na
        @tb.a
        public V y1(@a9 C rowKey, @a9 R columnKey, @a9 V value) {
            return this.f82375c.y1(columnKey, rowKey, value);
        }
    }

    /* JADX INFO: compiled from: Tables.java */
    private static final class f<R, C, V> extends g<R, C, V> implements v9<R, C, V> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f82376c = 0;

        public f(v9<R, ? extends C, ? extends V> delegate) {
            super(delegate);
        }

        @Override // com.google.common.collect.ab.g, com.google.common.collect.t5, com.google.common.collect.l5
        /* JADX INFO: renamed from: O4 */
        protected Object P4() {
            return (v9) this.f82378a;
        }

        @Override // com.google.common.collect.ab.g, com.google.common.collect.t5
        protected na P4() {
            return (v9) this.f82378a;
        }

        protected v9<R, C, V> Q4() {
            return (v9) this.f82378a;
        }

        @Override // com.google.common.collect.ab.g, com.google.common.collect.t5, com.google.common.collect.na
        public SortedSet<R> t() {
            return Collections.unmodifiableSortedSet(((v9) this.f82378a).t());
        }

        @Override // com.google.common.collect.ab.g, com.google.common.collect.t5, com.google.common.collect.na
        public SortedMap<R, Map<C, V>> o() {
            return Collections.unmodifiableSortedMap(a8.F0(((v9) this.f82378a).o(), ab.b()));
        }
    }

    /* JADX INFO: compiled from: Tables.java */
    private static class g<R, C, V> extends t5<R, C, V> implements Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f82377b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final na<? extends R, ? extends C, ? extends V> f82378a;

        g(na<? extends R, ? extends C, ? extends V> delegate) {
            delegate.getClass();
            this.f82378a = delegate;
        }

        @Override // com.google.common.collect.t5, com.google.common.collect.na
        public void A3(na<? extends R, ? extends C, ? extends V> table) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.t5, com.google.common.collect.na
        public Map<C, V> I4(@a9 R rowKey) {
            return Collections.unmodifiableMap(super.I4(rowKey));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.t5, com.google.common.collect.l5
        public na<R, C, V> P4() {
            return this.f82378a;
        }

        @Override // com.google.common.collect.t5, com.google.common.collect.na
        public Set<na.a<R, C, V>> U3() {
            return Collections.unmodifiableSet(super.U3());
        }

        @Override // com.google.common.collect.t5, com.google.common.collect.na
        public void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.t5, com.google.common.collect.na
        public Map<C, Map<R, V>> m1() {
            return Collections.unmodifiableMap(a8.D0(super.m1(), ab.b()));
        }

        @Override // com.google.common.collect.t5, com.google.common.collect.na
        public Map<R, Map<C, V>> o() {
            return Collections.unmodifiableMap(a8.D0(super.o(), ab.b()));
        }

        @Override // com.google.common.collect.t5, com.google.common.collect.na
        @tb.a
        public V remove(@tb.a Object rowKey, @tb.a Object columnKey) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.t5, com.google.common.collect.na
        public Set<R> t() {
            return Collections.unmodifiableSet(super.t());
        }

        @Override // com.google.common.collect.t5, com.google.common.collect.na
        public Map<R, V> u1(@a9 C columnKey) {
            return Collections.unmodifiableMap(super.u1(columnKey));
        }

        @Override // com.google.common.collect.t5, com.google.common.collect.na
        public Set<C> u4() {
            return Collections.unmodifiableSet(super.u4());
        }

        @Override // com.google.common.collect.t5, com.google.common.collect.na
        public Collection<V> values() {
            return Collections.unmodifiableCollection(super.values());
        }

        @Override // com.google.common.collect.t5, com.google.common.collect.na
        @tb.a
        public V y1(@a9 R rowKey, @a9 C columnKey, @a9 V value) {
            throw new UnsupportedOperationException();
        }
    }

    private ab() {
    }

    static com.google.common.base.t b() {
        return f82365a;
    }

    static boolean c(na<?, ?, ?> table, @tb.a Object obj) {
        if (obj == table) {
            return true;
        }
        if (obj instanceof na) {
            return table.U3().equals(((na) obj).U3());
        }
        return false;
    }

    public static <R, C, V> na.a<R, C, V> d(@a9 R rowKey, @a9 C columnKey, @a9 V value) {
        return new c(rowKey, columnKey, value);
    }

    public static <R, C, V> na<R, C, V> e(Map<R, Map<C, V>> backingMap, com.google.common.base.s0<? extends Map<C, V>> factory) {
        com.google.common.base.j0.d(backingMap.isEmpty());
        factory.getClass();
        return new la(backingMap, factory);
    }

    @com.google.common.annotations.d
    public static <R, C, V> na<R, C, V> f(na<R, C, V> table) {
        return new ma.x((Object) table, (Object) null);
    }

    @c6
    public static <T, R, C, V, I extends na<R, C, V>> Collector<T, ?, I> g(Function<? super T, ? extends R> rowFunction, Function<? super T, ? extends C> columnFunction, Function<? super T, ? extends V> valueFunction, BinaryOperator<V> mergeFunction, Supplier<I> tableSupplier) {
        return za.l(rowFunction, columnFunction, valueFunction, mergeFunction, tableSupplier);
    }

    @c6
    public static <T, R, C, V, I extends na<R, C, V>> Collector<T, ?, I> h(Function<? super T, ? extends R> rowFunction, Function<? super T, ? extends C> columnFunction, Function<? super T, ? extends V> valueFunction, Supplier<I> tableSupplier) {
        return za.m(rowFunction, columnFunction, valueFunction, tableSupplier);
    }

    public static <R, C, V1, V2> na<R, C, V2> i(na<R, C, V1> fromTable, com.google.common.base.t<? super V1, V2> function) {
        return new d(fromTable, function);
    }

    public static <R, C, V> na<C, R, V> j(na<R, C, V> naVar) {
        return naVar instanceof e ? ((e) naVar).f82375c : new e(naVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <R, C, V> na.a<C, R, V> k(na.a<R, C, V> cell) {
        return new c(cell.a(), cell.b(), cell.getValue());
    }

    public static <R, C, V> v9<R, C, V> l(v9<R, ? extends C, ? extends V> table) {
        return new f((na) table);
    }

    public static <R, C, V> na<R, C, V> m(na<? extends R, ? extends C, ? extends V> table) {
        return new g(table);
    }

    private static <K, V> com.google.common.base.t<Map<K, V>, Map<K, V>> n() {
        return (com.google.common.base.t<Map<K, V>, Map<K, V>>) f82365a;
    }
}