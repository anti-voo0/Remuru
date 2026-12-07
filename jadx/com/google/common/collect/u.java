package com.google.common.collect;

import com.google.common.collect.a8;
import com.google.common.collect.ab;
import com.google.common.collect.na;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: ArrayTable.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true)
public final class u<R, C, V> extends q<R, C, V> implements Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final long f83328j = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k6<R> f83329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final k6<C> f83330d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final m6<R, Integer> f83331e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final m6<C, Integer> f83332f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final V[][] f83333g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @z5.b
    @tb.a
    private transient u<R, C, V>.f f83334h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @z5.b
    @tb.a
    private transient u<R, C, V>.h f83335i;

    /* JADX INFO: compiled from: ArrayTable.java */
    class a extends com.google.common.collect.b<na.a<R, C, V>> {
        a(int size) {
            super(size, 0);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public na.a<R, C, V> a(final int index) {
            return u.e(u.this, index);
        }
    }

    /* JADX INFO: compiled from: ArrayTable.java */
    class b extends ab.b<R, C, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f83337a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f83338b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f83339c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ u f83340d;

        b(final u this$0, final int val$index) {
            this.f83339c = val$index;
            this.f83340d = this$0;
            this.f83337a = val$index / this$0.f83330d.size();
            this.f83338b = val$index % this$0.f83330d.size();
        }

        @Override // com.google.common.collect.na.a
        public C a() {
            return (C) this.f83340d.f83330d.get(this.f83338b);
        }

        @Override // com.google.common.collect.na.a
        public R b() {
            return (R) this.f83340d.f83329c.get(this.f83337a);
        }

        @Override // com.google.common.collect.na.a
        @tb.a
        public V getValue() {
            return (V) this.f83340d.k(this.f83337a, this.f83338b);
        }
    }

    /* JADX INFO: compiled from: ArrayTable.java */
    class c extends com.google.common.collect.b<V> {
        c(int size) {
            super(size, 0);
        }

        @Override // com.google.common.collect.b
        @tb.a
        protected V a(int i10) {
            return (V) u.this.u(i10);
        }
    }

    /* JADX INFO: compiled from: ArrayTable.java */
    private static abstract class d<K, V> extends a8.a0<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final m6<K, Integer> f83342a;

        /* JADX INFO: compiled from: ArrayTable.java */
        class a extends com.google.common.collect.g<K, V> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f83343a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ d f83344b;

            a(final d this$0, final int val$index) {
                this.f83343a = val$index;
                this.f83344b = this$0;
            }

            @Override // com.google.common.collect.g, java.util.Map.Entry
            public K getKey() {
                return (K) this.f83344b.c(this.f83343a);
            }

            @Override // com.google.common.collect.g, java.util.Map.Entry
            @a9
            public V getValue() {
                return (V) this.f83344b.e(this.f83343a);
            }

            @Override // com.google.common.collect.g, java.util.Map.Entry
            @a9
            public V setValue(@a9 V v10) {
                return (V) this.f83344b.g(this.f83343a, v10);
            }
        }

        /* JADX INFO: compiled from: ArrayTable.java */
        class b extends com.google.common.collect.b<Map.Entry<K, V>> {
            b(int size) {
                super(size, 0);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.b
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, V> a(final int index) {
                return d.this.b(index);
            }
        }

        /* synthetic */ d(m6 m6Var, a aVar) {
            this(m6Var);
        }

        @Override // com.google.common.collect.a8.a0
        Iterator<Map.Entry<K, V>> a() {
            return new b(size());
        }

        Map.Entry<K, V> b(final int index) {
            com.google.common.base.j0.C(index, size());
            return new a(this, index);
        }

        K c(int i10) {
            return (K) this.f83342a.keySet().b().get(i10);
        }

        @Override // com.google.common.collect.a8.a0, java.util.AbstractMap, java.util.Map
        public void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@tb.a Object key) {
            return this.f83342a.containsKey(key);
        }

        abstract String d();

        @a9
        abstract V e(int index);

        @a9
        abstract V g(int index, @a9 V newValue);

        @Override // java.util.AbstractMap, java.util.Map
        @tb.a
        public V get(@tb.a Object key) {
            Integer num = (Integer) this.f83342a.get(key);
            if (num == null) {
                return null;
            }
            return e(num.intValue());
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            return this.f83342a.isEmpty();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<K> keySet() {
            return this.f83342a.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tb.a
        public V put(K key, @a9 V value) {
            Integer num = (Integer) this.f83342a.get(key);
            if (num != null) {
                return g(num.intValue(), value);
            }
            throw new IllegalArgumentException(d() + " " + key + " not in " + this.f83342a.keySet());
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tb.a
        public V remove(@tb.a Object key) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.a8.a0, java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f83342a.size();
        }

        private d(m6<K, Integer> keyIndex) {
            this.f83342a = keyIndex;
        }
    }

    /* JADX INFO: compiled from: ArrayTable.java */
    private class e extends d<R, V> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f83346b;

        e(int columnIndex) {
            super(u.this.f83331e, null);
            this.f83346b = columnIndex;
        }

        @Override // com.google.common.collect.u.d
        String d() {
            return "Row";
        }

        @Override // com.google.common.collect.u.d
        @tb.a
        V e(int i10) {
            return (V) u.this.k(i10, this.f83346b);
        }

        @Override // com.google.common.collect.u.d
        @tb.a
        V g(int i10, @tb.a V v10) {
            return (V) u.this.x(i10, this.f83346b, v10);
        }
    }

    /* JADX INFO: compiled from: ArrayTable.java */
    private class f extends d<C, Map<R, V>> {
        /* synthetic */ f(u uVar, a aVar) {
            this();
        }

        @Override // com.google.common.collect.u.d
        String d() {
            return "Column";
        }

        @Override // com.google.common.collect.u.d
        /* bridge */ /* synthetic */ Object g(int index, Object newValue) {
            j(index, (Map) newValue);
            throw null;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.u.d
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Map<R, V> e(int index) {
            return new e(index);
        }

        @tb.a
        public Map<R, V> i(C key, Map<R, V> value) {
            throw new UnsupportedOperationException();
        }

        Map<R, V> j(int index, Map<R, V> newValue) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.u.d, java.util.AbstractMap, java.util.Map
        @tb.a
        public /* bridge */ /* synthetic */ Object put(Object key, Object value) {
            i(key, (Map) value);
            throw null;
        }

        private f() {
            super(u.this.f83332f, null);
        }
    }

    /* JADX INFO: compiled from: ArrayTable.java */
    private class g extends d<C, V> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f83349b;

        g(int rowIndex) {
            super(u.this.f83332f, null);
            this.f83349b = rowIndex;
        }

        @Override // com.google.common.collect.u.d
        String d() {
            return "Column";
        }

        @Override // com.google.common.collect.u.d
        @tb.a
        V e(int i10) {
            return (V) u.this.k(this.f83349b, i10);
        }

        @Override // com.google.common.collect.u.d
        @tb.a
        V g(int i10, @tb.a V v10) {
            return (V) u.this.x(this.f83349b, i10, v10);
        }
    }

    /* JADX INFO: compiled from: ArrayTable.java */
    private class h extends d<R, Map<C, V>> {
        /* synthetic */ h(u uVar, a aVar) {
            this();
        }

        @Override // com.google.common.collect.u.d
        String d() {
            return "Row";
        }

        @Override // com.google.common.collect.u.d
        /* bridge */ /* synthetic */ Object g(int index, Object newValue) {
            j(index, (Map) newValue);
            throw null;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.u.d
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Map<C, V> e(int index) {
            return new g(index);
        }

        @tb.a
        public Map<C, V> i(R key, Map<C, V> value) {
            throw new UnsupportedOperationException();
        }

        Map<C, V> j(int index, Map<C, V> newValue) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.u.d, java.util.AbstractMap, java.util.Map
        @tb.a
        public /* bridge */ /* synthetic */ Object put(Object key, Object value) {
            i(key, (Map) value);
            throw null;
        }

        private h() {
            super(u.this.f83331e, null);
        }
    }

    private u(u<R, C, V> uVar) {
        k6<R> k6Var = uVar.f83329c;
        this.f83329c = k6Var;
        k6<C> k6Var2 = uVar.f83330d;
        this.f83330d = k6Var2;
        this.f83331e = uVar.f83331e;
        this.f83332f = uVar.f83332f;
        V[][] vArr = (V[][]) ((Object[][]) Array.newInstance((Class<?>) Object.class, k6Var.size(), k6Var2.size()));
        this.f83333g = vArr;
        for (int i10 = 0; i10 < this.f83329c.size(); i10++) {
            V[] vArr2 = uVar.f83333g[i10];
            System.arraycopy(vArr2, 0, vArr[i10], 0, vArr2.length);
        }
    }

    static na.a e(u uVar, int i10) {
        uVar.getClass();
        return new b(uVar, i10);
    }

    public static <R, C, V> u<R, C, V> n(na<R, C, ? extends V> table) {
        return table instanceof u ? new u<>((u) table) : new u<>(table);
    }

    public static <R, C, V> u<R, C, V> p(Iterable<? extends R> rowKeys, Iterable<? extends C> columnKeys) {
        return new u<>(rowKeys, columnKeys);
    }

    private na.a<R, C, V> s(final int index) {
        return new b(this, index);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @tb.a
    public V u(int index) {
        return k(index / this.f83330d.size(), index % this.f83330d.size());
    }

    @Override // com.google.common.collect.q, com.google.common.collect.na
    public void A3(na<? extends R, ? extends C, ? extends V> table) {
        super.A3(table);
    }

    @Override // com.google.common.collect.na
    public Map<C, V> I4(R rowKey) {
        rowKey.getClass();
        Integer num = (Integer) this.f83331e.get(rowKey);
        return num == null ? Collections.EMPTY_MAP : new g(num.intValue());
    }

    @Override // com.google.common.collect.q, com.google.common.collect.na
    public Set<na.a<R, C, V>> U3() {
        return super.U3();
    }

    @Override // com.google.common.collect.q
    Iterator<na.a<R, C, V>> a() {
        return new a(size());
    }

    @Override // com.google.common.collect.q, com.google.common.collect.na
    @Deprecated
    @y5.e("Always throws UnsupportedOperationException")
    public void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.q, com.google.common.collect.na
    public boolean contains(@tb.a Object rowKey, @tb.a Object columnKey) {
        return this.f83331e.containsKey(rowKey) && this.f83332f.containsKey(columnKey);
    }

    @Override // com.google.common.collect.q, com.google.common.collect.na
    public boolean containsValue(@tb.a Object value) {
        for (V[] vArr : this.f83333g) {
            for (V v10 : vArr) {
                if (com.google.common.base.d0.a(value, v10)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.common.collect.q
    Iterator<V> d() {
        return new c(size());
    }

    @Override // com.google.common.collect.q, com.google.common.collect.na
    public boolean equals(@tb.a Object obj) {
        return ab.c(this, obj);
    }

    @Override // com.google.common.collect.q, com.google.common.collect.na
    @tb.a
    public V get(@tb.a Object rowKey, @tb.a Object columnKey) {
        Integer num = (Integer) this.f83331e.get(rowKey);
        Integer num2 = (Integer) this.f83332f.get(columnKey);
        if (num == null || num2 == null) {
            return null;
        }
        return k(num.intValue(), num2.intValue());
    }

    @Override // com.google.common.collect.q, com.google.common.collect.na
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.q, com.google.common.collect.na
    public boolean isEmpty() {
        return this.f83329c.isEmpty() || this.f83330d.isEmpty();
    }

    @tb.a
    public V k(int rowIndex, int columnIndex) {
        com.google.common.base.j0.C(rowIndex, this.f83329c.size());
        com.google.common.base.j0.C(columnIndex, this.f83330d.size());
        return this.f83333g[rowIndex][columnIndex];
    }

    public k6<C> l() {
        return this.f83330d;
    }

    public y6<C> m() {
        return this.f83332f.keySet();
    }

    @Override // com.google.common.collect.na
    public Map<C, Map<R, V>> m1() {
        u<R, C, V>.f fVar = this.f83334h;
        if (fVar != null) {
            return fVar;
        }
        u<R, C, V>.f fVar2 = new f(this, null);
        this.f83334h = fVar2;
        return fVar2;
    }

    @Override // com.google.common.collect.na
    public Map<R, Map<C, V>> o() {
        u<R, C, V>.h hVar = this.f83335i;
        if (hVar != null) {
            return hVar;
        }
        u<R, C, V>.h hVar2 = new h(this, null);
        this.f83335i = hVar2;
        return hVar2;
    }

    @tb.a
    @y5.a
    public V q(@tb.a Object rowKey, @tb.a Object columnKey) {
        Integer num = (Integer) this.f83331e.get(rowKey);
        Integer num2 = (Integer) this.f83332f.get(columnKey);
        if (num == null || num2 == null) {
            return null;
        }
        return x(num.intValue(), num2.intValue(), null);
    }

    public void r() {
        for (V[] vArr : this.f83333g) {
            Arrays.fill(vArr, (Object) null);
        }
    }

    @Override // com.google.common.collect.q, com.google.common.collect.na
    @Deprecated
    @y5.a
    @tb.a
    @y5.e("Always throws UnsupportedOperationException")
    public V remove(@tb.a Object rowKey, @tb.a Object columnKey) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.na
    public int size() {
        return this.f83330d.size() * this.f83329c.size();
    }

    @Override // com.google.common.collect.q, com.google.common.collect.na
    public Set t() {
        return this.f83331e.keySet();
    }

    @Override // com.google.common.collect.q
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.google.common.collect.na
    public Map<R, V> u1(C columnKey) {
        columnKey.getClass();
        Integer num = (Integer) this.f83332f.get(columnKey);
        return num == null ? Collections.EMPTY_MAP : new e(num.intValue());
    }

    @Override // com.google.common.collect.q, com.google.common.collect.na
    public Set u4() {
        return this.f83332f.keySet();
    }

    public k6<R> v() {
        return this.f83329c;
    }

    @Override // com.google.common.collect.q, com.google.common.collect.na
    public boolean v0(@tb.a Object columnKey) {
        return this.f83332f.containsKey(columnKey);
    }

    @Override // com.google.common.collect.q, com.google.common.collect.na
    public Collection<V> values() {
        return super.values();
    }

    public y6<R> w() {
        return this.f83331e.keySet();
    }

    @Override // com.google.common.collect.q, com.google.common.collect.na
    public boolean w4(@tb.a Object rowKey) {
        return this.f83331e.containsKey(rowKey);
    }

    @tb.a
    @y5.a
    public V x(int rowIndex, int columnIndex, @tb.a V value) {
        com.google.common.base.j0.C(rowIndex, this.f83329c.size());
        com.google.common.base.j0.C(columnIndex, this.f83330d.size());
        V[] vArr = this.f83333g[rowIndex];
        V v10 = vArr[columnIndex];
        vArr[columnIndex] = value;
        return v10;
    }

    @com.google.common.annotations.c
    public V[][] y(Class<V> cls) {
        V[][] vArr = (V[][]) ((Object[][]) Array.newInstance((Class<?>) cls, this.f83329c.size(), this.f83330d.size()));
        for (int i10 = 0; i10 < this.f83329c.size(); i10++) {
            V[] vArr2 = this.f83333g[i10];
            System.arraycopy(vArr2, 0, vArr[i10], 0, vArr2.length);
        }
        return vArr;
    }

    @Override // com.google.common.collect.q, com.google.common.collect.na
    @tb.a
    @y5.a
    public V y1(R rowKey, C columnKey, @tb.a V value) {
        rowKey.getClass();
        columnKey.getClass();
        Integer num = (Integer) this.f83331e.get(rowKey);
        com.google.common.base.j0.y(num != null, "Row %s not in %s", rowKey, this.f83329c);
        Integer num2 = (Integer) this.f83332f.get(columnKey);
        com.google.common.base.j0.y(num2 != null, "Column %s not in %s", columnKey, this.f83330d);
        return x(num.intValue(), num2.intValue(), value);
    }

    private u(Iterable<? extends R> iterable, Iterable<? extends C> iterable2) {
        k6<R> k6VarX = k6.x(iterable);
        this.f83329c = k6VarX;
        k6<C> k6VarX2 = k6.x(iterable2);
        this.f83330d = k6VarX2;
        com.google.common.base.j0.d(k6VarX.isEmpty() == k6VarX2.isEmpty());
        this.f83331e = a8.Q(k6VarX);
        this.f83332f = a8.Q(k6VarX2);
        this.f83333g = (V[][]) ((Object[][]) Array.newInstance((Class<?>) Object.class, k6VarX.size(), k6VarX2.size()));
        r();
    }

    private u(na<R, C, ? extends V> table) {
        this(table.t(), table.u4());
        super.A3(table);
    }
}