package com.google.common.collect;

import com.google.common.collect.j7;
import com.google.common.collect.m6;
import com.google.common.collect.na;
import java.lang.reflect.Array;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: DenseImmutableTable.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@y5.j(containerOf = {"R", "C", "V"})
@com.google.common.annotations.b
final class u3<R, C, V> extends s9<R, C, V> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final m6<R, Integer> f83352d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final m6<C, Integer> f83353e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final m6<R, m6<C, V>> f83354f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final m6<C, m6<R, V>> f83355g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int[] f83356h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int[] f83357i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final V[][] f83358j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int[] f83359k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int[] f83360l;

    /* JADX INFO: compiled from: DenseImmutableTable.java */
    private final class b extends d<R, V> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final int f83361h;

        b(int columnIndex) {
            super(u3.this.f83357i[columnIndex]);
            this.f83361h = columnIndex;
        }

        @Override // com.google.common.collect.u3.d, com.google.common.collect.m6.c, com.google.common.collect.m6
        @com.google.common.annotations.c
        @com.google.common.annotations.d
        Object H() {
            return new m6.e(this);
        }

        @Override // com.google.common.collect.u3.d
        @tb.a
        V K(int i10) {
            return (V) u3.this.f83358j[i10][this.f83361h];
        }

        @Override // com.google.common.collect.u3.d
        m6<R, Integer> M() {
            return u3.this.f83352d;
        }

        @Override // com.google.common.collect.m6
        boolean o() {
            return true;
        }
    }

    /* JADX INFO: compiled from: DenseImmutableTable.java */
    private final class c extends d<C, m6<R, V>> {
        @Override // com.google.common.collect.u3.d, com.google.common.collect.m6.c, com.google.common.collect.m6
        @com.google.common.annotations.c
        @com.google.common.annotations.d
        Object H() {
            return new m6.e(this);
        }

        @Override // com.google.common.collect.u3.d
        m6<C, Integer> M() {
            return u3.this.f83353e;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.u3.d
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public m6<R, V> K(int keyIndex) {
            return new b(keyIndex);
        }

        @Override // com.google.common.collect.m6
        boolean o() {
            return false;
        }

        private c() {
            super(u3.this.f83357i.length);
        }
    }

    /* JADX INFO: compiled from: DenseImmutableTable.java */
    private static abstract class d<K, V> extends m6.c<K, V> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f83364g;

        /* JADX INFO: compiled from: DenseImmutableTable.java */
        class a extends com.google.common.collect.c<Map.Entry<K, V>> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f83365c = -1;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final int f83366d;

            a() {
                this.f83366d = d.this.M().size();
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.c
            @tb.a
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, V> a() {
                int i10 = this.f83365c;
                while (true) {
                    this.f83365c = i10 + 1;
                    int i11 = this.f83365c;
                    if (i11 >= this.f83366d) {
                        b();
                        return null;
                    }
                    Object objK = d.this.K(i11);
                    if (objK != null) {
                        return new h6(d.this.J(this.f83365c), objK);
                    }
                    i10 = this.f83365c;
                }
            }
        }

        d(int size) {
            this.f83364g = size;
        }

        private boolean L() {
            return this.f83364g == M().size();
        }

        @Override // com.google.common.collect.m6.c, com.google.common.collect.m6
        @com.google.common.annotations.c
        @com.google.common.annotations.d
        Object H() {
            return new m6.e(this);
        }

        @Override // com.google.common.collect.m6.c
        mb<Map.Entry<K, V>> I() {
            return new a();
        }

        K J(int i10) {
            return (K) M().keySet().b().get(i10);
        }

        @tb.a
        abstract V K(int keyIndex);

        abstract m6<K, Integer> M();

        @Override // com.google.common.collect.m6, java.util.Map
        @tb.a
        public V get(@tb.a Object key) {
            Integer num = (Integer) M().get(key);
            if (num == null) {
                return null;
            }
            return K(num.intValue());
        }

        @Override // com.google.common.collect.m6.c, com.google.common.collect.m6
        y6<K> j() {
            return L() ? M().keySet() : new o6(this);
        }

        @Override // java.util.Map
        public int size() {
            return this.f83364g;
        }
    }

    /* JADX INFO: compiled from: DenseImmutableTable.java */
    private final class e extends d<C, V> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final int f83368h;

        e(int rowIndex) {
            super(u3.this.f83356h[rowIndex]);
            this.f83368h = rowIndex;
        }

        @Override // com.google.common.collect.u3.d, com.google.common.collect.m6.c, com.google.common.collect.m6
        @com.google.common.annotations.c
        @com.google.common.annotations.d
        Object H() {
            return new m6.e(this);
        }

        @Override // com.google.common.collect.u3.d
        @tb.a
        V K(int i10) {
            return (V) u3.this.f83358j[this.f83368h][i10];
        }

        @Override // com.google.common.collect.u3.d
        m6<C, Integer> M() {
            return u3.this.f83353e;
        }

        @Override // com.google.common.collect.m6
        boolean o() {
            return true;
        }
    }

    /* JADX INFO: compiled from: DenseImmutableTable.java */
    private final class f extends d<R, m6<C, V>> {
        @Override // com.google.common.collect.u3.d, com.google.common.collect.m6.c, com.google.common.collect.m6
        @com.google.common.annotations.c
        @com.google.common.annotations.d
        Object H() {
            return new m6.e(this);
        }

        @Override // com.google.common.collect.u3.d
        m6<R, Integer> M() {
            return u3.this.f83352d;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.u3.d
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public m6<C, V> K(int keyIndex) {
            return new e(keyIndex);
        }

        @Override // com.google.common.collect.m6
        boolean o() {
            return false;
        }

        private f() {
            super(u3.this.f83356h.length);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    u3(k6<na.a<R, C, V>> k6Var, y6<R> y6Var, y6<C> y6Var2) {
        this.f83358j = (V[][]) ((Object[][]) Array.newInstance((Class<?>) Object.class, y6Var.size(), y6Var2.size()));
        m6<R, Integer> m6VarQ = a8.Q(y6Var);
        this.f83352d = m6VarQ;
        m6<C, Integer> m6VarQ2 = a8.Q(y6Var2);
        this.f83353e = m6VarQ2;
        this.f83356h = new int[m6VarQ.size()];
        this.f83357i = new int[m6VarQ2.size()];
        int[] iArr = new int[k6Var.size()];
        int[] iArr2 = new int[k6Var.size()];
        for (int i10 = 0; i10 < k6Var.size(); i10++) {
            na.a<R, C, V> aVar = k6Var.get(i10);
            Object objB = aVar.b();
            Object objA = aVar.a();
            Integer num = (Integer) this.f83352d.get(objB);
            Objects.requireNonNull(num);
            int iIntValue = num.intValue();
            Integer num2 = (Integer) this.f83353e.get(objA);
            Objects.requireNonNull(num2);
            int iIntValue2 = num2.intValue();
            C(objB, objA, this.f83358j[iIntValue][iIntValue2], aVar.getValue());
            ((V[][]) this.f83358j)[iIntValue][iIntValue2] = aVar.getValue();
            int[] iArr3 = this.f83356h;
            iArr3[iIntValue] = iArr3[iIntValue] + 1;
            int[] iArr4 = this.f83357i;
            iArr4[iIntValue2] = iArr4[iIntValue2] + 1;
            iArr[i10] = iIntValue;
            iArr2[i10] = iIntValue2;
        }
        this.f83359k = iArr;
        this.f83360l = iArr2;
        this.f83354f = new f();
        this.f83355g = new c();
    }

    @Override // com.google.common.collect.s9, com.google.common.collect.j7
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    Object A() {
        return j7.b.a(this, this.f83359k, this.f83360l);
    }

    @Override // com.google.common.collect.s9
    na.a<R, C, V> H(int index) {
        int i10 = this.f83359k[index];
        int i11 = this.f83360l[index];
        Object obj = t().b().get(i10);
        Object obj2 = u4().b().get(i11);
        V v10 = this.f83358j[i10][i11];
        Objects.requireNonNull(v10);
        return j7.g(obj, obj2, v10);
    }

    @Override // com.google.common.collect.s9
    V I(int index) {
        V v10 = this.f83358j[this.f83359k[index]][this.f83360l[index]];
        Objects.requireNonNull(v10);
        return v10;
    }

    @Override // com.google.common.collect.j7, com.google.common.collect.q, com.google.common.collect.na
    @tb.a
    public V get(@tb.a Object rowKey, @tb.a Object columnKey) {
        Integer num = (Integer) this.f83352d.get(rowKey);
        Integer num2 = (Integer) this.f83353e.get(columnKey);
        if (num == null || num2 == null) {
            return null;
        }
        return this.f83358j[num.intValue()][num2.intValue()];
    }

    @Override // com.google.common.collect.j7
    /* JADX INFO: renamed from: k */
    public m6<C, Map<R, V>> m1() {
        return m6.h(this.f83355g);
    }

    @Override // com.google.common.collect.j7, com.google.common.collect.na
    public Map m1() {
        return m6.h(this.f83355g);
    }

    @Override // com.google.common.collect.j7, com.google.common.collect.na
    public Map o() {
        return m6.h(this.f83354f);
    }

    @Override // com.google.common.collect.na
    public int size() {
        return this.f83359k.length;
    }

    @Override // com.google.common.collect.j7
    /* JADX INFO: renamed from: w */
    public m6<R, Map<C, V>> o() {
        return m6.h(this.f83354f);
    }
}