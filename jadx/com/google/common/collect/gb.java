package com.google.common.collect;

import com.google.common.collect.a8;
import com.google.common.collect.la;
import java.io.Serializable;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;

/* JADX INFO: compiled from: TreeBasedTable.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(serializable = true)
public class gb<R, C, V> extends ka<R, C, V> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final long f82612k = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Comparator<? super C> f82613j;

    /* JADX INFO: compiled from: TreeBasedTable.java */
    class a extends com.google.common.collect.c<C> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @tb.a
        C f82614c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Iterator f82615d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Comparator f82616e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ gb f82617f;

        a(final gb this$0, final Iterator val$merged, final Comparator val$comparator) {
            this.f82615d = val$merged;
            this.f82616e = val$comparator;
            this.f82617f = this$0;
        }

        @Override // com.google.common.collect.c
        @tb.a
        protected C a() {
            while (this.f82615d.hasNext()) {
                C c10 = (C) this.f82615d.next();
                C c11 = this.f82614c;
                if (c11 == null || this.f82616e.compare(c10, c11) != 0) {
                    this.f82614c = c10;
                    return c10;
                }
            }
            this.f82614c = null;
            b();
            return null;
        }
    }

    /* JADX INFO: compiled from: TreeBasedTable.java */
    private static class b<C, V> implements com.google.common.base.s0<Map<C, V>>, Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f82618b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Comparator<? super C> f82619a;

        b(Comparator<? super C> comparator) {
            this.f82619a = comparator;
        }

        @Override // com.google.common.base.s0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Map<C, V> get() {
            return new TreeMap(this.f82619a);
        }
    }

    /* JADX INFO: compiled from: TreeBasedTable.java */
    private class c extends la<R, C, V>.g implements SortedMap<C, V> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @tb.a
        final C f82620d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @tb.a
        final C f82621e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @tb.a
        transient SortedMap<C, V> f82622f;

        c(final gb this$0, R rowKey) {
            this(rowKey, null, null);
        }

        @Override // com.google.common.collect.la.g
        void c() {
            k();
            SortedMap<C, V> sortedMap = this.f82622f;
            if (sortedMap == null || !sortedMap.isEmpty()) {
                return;
            }
            gb.this.f82854c.remove(this.f82881a);
            this.f82622f = null;
            this.f82882b = null;
        }

        @Override // java.util.SortedMap
        public Comparator<? super C> comparator() {
            return gb.this.s();
        }

        @Override // com.google.common.collect.la.g, java.util.AbstractMap, java.util.Map
        public boolean containsKey(@tb.a Object key) {
            return j(key) && super.containsKey(key);
        }

        @Override // java.util.SortedMap
        public C firstKey() {
            d();
            Map<C, V> map = this.f82882b;
            if (map != null) {
                return (C) ((SortedMap) map).firstKey();
            }
            throw new NoSuchElementException();
        }

        int g(Object a10, Object b10) {
            return comparator().compare(a10, b10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.la.g
        @tb.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public SortedMap<C, V> b() {
            k();
            SortedMap<C, V> sortedMapTailMap = this.f82622f;
            if (sortedMapTailMap == null) {
                return null;
            }
            C c10 = this.f82620d;
            if (c10 != null) {
                sortedMapTailMap = sortedMapTailMap.tailMap(c10);
            }
            C c11 = this.f82621e;
            return c11 != null ? sortedMapTailMap.headMap(c11) : sortedMapTailMap;
        }

        @Override // java.util.SortedMap
        public SortedMap<C, V> headMap(C toKey) {
            toKey.getClass();
            com.google.common.base.j0.d(j(toKey));
            return new c(this.f82881a, this.f82620d, toKey);
        }

        @Override // java.util.AbstractMap, java.util.Map, java.util.SortedMap
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public SortedSet<C> keySet() {
            return new a8.g0((Map) this);
        }

        boolean j(@tb.a Object o10) {
            if (o10 == null) {
                return false;
            }
            C c10 = this.f82620d;
            if (c10 != null && g(c10, o10) > 0) {
                return false;
            }
            C c11 = this.f82621e;
            return c11 == null || g(c11, o10) > 0;
        }

        void k() {
            SortedMap<C, V> sortedMap = this.f82622f;
            if (sortedMap == null || (sortedMap.isEmpty() && gb.this.f82854c.containsKey(this.f82881a))) {
                this.f82622f = (SortedMap) gb.this.f82854c.get(this.f82881a);
            }
        }

        @Override // java.util.SortedMap
        public C lastKey() {
            d();
            Map<C, V> map = this.f82882b;
            if (map != null) {
                return (C) ((SortedMap) map).lastKey();
            }
            throw new NoSuchElementException();
        }

        @Override // com.google.common.collect.la.g, java.util.AbstractMap, java.util.Map
        @tb.a
        public V put(C c10, V v10) {
            c10.getClass();
            com.google.common.base.j0.d(j(c10));
            return (V) super.put(c10, v10);
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
        @Override // java.util.SortedMap
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public SortedMap<C, V> subMap(C fromKey, C toKey) {
            boolean z10;
            fromKey.getClass();
            if (j(fromKey)) {
                toKey.getClass();
                z10 = j(toKey);
            }
            com.google.common.base.j0.d(z10);
            return new c(this.f82881a, fromKey, toKey);
        }

        @Override // java.util.SortedMap
        public SortedMap<C, V> tailMap(C fromKey) {
            fromKey.getClass();
            com.google.common.base.j0.d(j(fromKey));
            return new c(this.f82881a, fromKey, this.f82621e);
        }

        c(R rowKey, @tb.a C lowerBound, @tb.a C upperBound) {
            super(rowKey);
            this.f82620d = lowerBound;
            this.f82621e = upperBound;
            com.google.common.base.j0.d(lowerBound == null || upperBound == null || g(lowerBound, upperBound) <= 0);
        }
    }

    gb(Comparator<? super R> rowComparator, Comparator<? super C> columnComparator) {
        super((Map) new TreeMap(rowComparator), (com.google.common.base.s0) new b(columnComparator));
        this.f82613j = columnComparator;
    }

    public static <R extends Comparable, C extends Comparable, V> gb<R, C, V> u() {
        s8 s8Var = s8.f83305e;
        return new gb<>(s8Var, s8Var);
    }

    public static <R, C, V> gb<R, C, V> v(gb<R, C, ? extends V> table) {
        gb<R, C, V> gbVar = new gb<>(table.y(), table.s());
        super.A3(table);
        return gbVar;
    }

    public static <R, C, V> gb<R, C, V> w(Comparator<? super R> rowComparator, Comparator<? super C> columnComparator) {
        rowComparator.getClass();
        columnComparator.getClass();
        return new gb<>(rowComparator, columnComparator);
    }

    @Override // com.google.common.collect.q, com.google.common.collect.na
    public /* bridge */ /* synthetic */ void A3(na table) {
        super.A3(table);
    }

    @Override // com.google.common.collect.la, com.google.common.collect.q, com.google.common.collect.na
    public /* bridge */ /* synthetic */ Set U3() {
        return super.U3();
    }

    @Override // com.google.common.collect.la, com.google.common.collect.q, com.google.common.collect.na
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    @Override // com.google.common.collect.la, com.google.common.collect.q, com.google.common.collect.na
    public /* bridge */ /* synthetic */ boolean contains(@tb.a Object rowKey, @tb.a Object columnKey) {
        return super.contains(rowKey, columnKey);
    }

    @Override // com.google.common.collect.la, com.google.common.collect.q, com.google.common.collect.na
    public /* bridge */ /* synthetic */ boolean containsValue(@tb.a Object value) {
        return super.containsValue(value);
    }

    @Override // com.google.common.collect.q, com.google.common.collect.na
    public boolean equals(@tb.a Object obj) {
        return ab.c(this, obj);
    }

    @Override // com.google.common.collect.la, com.google.common.collect.q, com.google.common.collect.na
    @tb.a
    public /* bridge */ /* synthetic */ Object get(@tb.a Object rowKey, @tb.a Object columnKey) {
        return super.get(rowKey, columnKey);
    }

    @Override // com.google.common.collect.q, com.google.common.collect.na
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.la
    Iterator<C> i() {
        Comparator<? super C> comparatorS = s();
        return new a(this, o7.N(n7.T(this.f82854c.values(), new fb()), comparatorS), comparatorS);
    }

    @Override // com.google.common.collect.la, com.google.common.collect.q, com.google.common.collect.na
    public boolean isEmpty() {
        return this.f82854c.isEmpty();
    }

    @Override // com.google.common.collect.la, com.google.common.collect.na
    public /* bridge */ /* synthetic */ Map m1() {
        return super.m1();
    }

    @Override // com.google.common.collect.la, com.google.common.collect.q, com.google.common.collect.na
    @tb.a
    @y5.a
    public /* bridge */ /* synthetic */ Object remove(@tb.a Object rowKey, @tb.a Object columnKey) {
        return super.remove(rowKey, columnKey);
    }

    @Deprecated
    public Comparator<? super C> s() {
        return this.f82613j;
    }

    @Override // com.google.common.collect.la, com.google.common.collect.na
    public /* bridge */ /* synthetic */ int size() {
        return super.size();
    }

    @Override // com.google.common.collect.q
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.google.common.collect.la, com.google.common.collect.na
    public Map u1(Object columnKey) {
        return new la.c(columnKey);
    }

    @Override // com.google.common.collect.la, com.google.common.collect.q, com.google.common.collect.na
    public /* bridge */ /* synthetic */ Set u4() {
        return super.u4();
    }

    @Override // com.google.common.collect.la, com.google.common.collect.q, com.google.common.collect.na
    public /* bridge */ /* synthetic */ boolean v0(@tb.a Object columnKey) {
        return super.v0(columnKey);
    }

    @Override // com.google.common.collect.la, com.google.common.collect.q, com.google.common.collect.na
    public /* bridge */ /* synthetic */ Collection values() {
        return super.values();
    }

    @Override // com.google.common.collect.la, com.google.common.collect.q, com.google.common.collect.na
    public /* bridge */ /* synthetic */ boolean w4(@tb.a Object rowKey) {
        return super.w4(rowKey);
    }

    @Override // com.google.common.collect.la, com.google.common.collect.na
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public SortedMap<C, V> I4(R rowKey) {
        return new c(rowKey, null, null);
    }

    @Deprecated
    public Comparator<? super R> y() {
        Comparator<? super R> comparator = t().comparator();
        Objects.requireNonNull(comparator);
        return comparator;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.la, com.google.common.collect.q, com.google.common.collect.na
    @tb.a
    @y5.a
    public /* bridge */ /* synthetic */ Object y1(Object rowKey, Object columnKey, Object value) {
        return super.y1(rowKey, columnKey, value);
    }

    @Override // com.google.common.collect.ka, com.google.common.collect.la, com.google.common.collect.na
    public SortedMap<R, Map<C, V>> o() {
        return super.o();
    }

    @Override // com.google.common.collect.ka, com.google.common.collect.la, com.google.common.collect.q, com.google.common.collect.na
    public SortedSet<R> t() {
        return super.t();
    }
}