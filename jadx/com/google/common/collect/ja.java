package com.google.common.collect;

import com.google.common.collect.j7;
import com.google.common.collect.m6;
import com.google.common.collect.na;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: SparseImmutableTable.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@y5.j(containerOf = {"R", "C", "V"})
@com.google.common.annotations.b
final class ja<R, C, V> extends s9<R, C, V> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final j7<Object, Object, Object> f82747h = new ja(k6.I(), y6.J(), o9.f83125o);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final m6<R, m6<C, V>> f82748d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final m6<C, m6<R, V>> f82749e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int[] f82750f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int[] f82751g;

    /* JADX WARN: Multi-variable type inference failed */
    ja(k6<na.a<R, C, V>> cellList, y6<R> rowSpace, y6<C> columnSpace) {
        m6 m6VarQ = a8.Q(rowSpace);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        mb<R> it = rowSpace.iterator();
        while (it.hasNext()) {
            linkedHashMap.put(it.next(), new LinkedHashMap());
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        mb<C> it2 = columnSpace.iterator();
        while (it2.hasNext()) {
            linkedHashMap2.put(it2.next(), new LinkedHashMap());
        }
        int[] iArr = new int[cellList.size()];
        int[] iArr2 = new int[cellList.size()];
        for (int i10 = 0; i10 < cellList.size(); i10++) {
            na.a<R, C, V> aVar = cellList.get(i10);
            R rB = aVar.b();
            C cA = aVar.a();
            V value = aVar.getValue();
            Integer num = (Integer) ((m9) m6VarQ).get(rB);
            Objects.requireNonNull(num);
            iArr[i10] = num.intValue();
            Map map = (Map) linkedHashMap.get(rB);
            Objects.requireNonNull(map);
            Map map2 = map;
            iArr2[i10] = map2.size();
            C(rB, cA, map2.put(cA, value), value);
            Map map3 = (Map) linkedHashMap2.get(cA);
            Objects.requireNonNull(map3);
            map3.put(rB, value);
        }
        this.f82750f = iArr;
        this.f82751g = iArr2;
        m6.b bVar = new m6.b(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            bVar.i(entry.getKey(), m6.h((Map) entry.getValue()));
        }
        this.f82748d = bVar.d();
        m6.b bVar2 = new m6.b(linkedHashMap2.size());
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            bVar2.i(entry2.getKey(), m6.h((Map) entry2.getValue()));
        }
        this.f82749e = bVar2.d();
    }

    @Override // com.google.common.collect.s9, com.google.common.collect.j7
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    Object A() {
        m6 m6VarQ = a8.Q(u4());
        int[] iArr = new int[U3().size()];
        mb<na.a<R, C, V>> it = U3().iterator();
        int i10 = 0;
        while (it.hasNext()) {
            Integer num = (Integer) ((m9) m6VarQ).get(it.next().a());
            Objects.requireNonNull(num);
            iArr[i10] = num.intValue();
            i10++;
        }
        return j7.b.a(this, this.f82750f, iArr);
    }

    @Override // com.google.common.collect.s9
    na.a<R, C, V> H(int index) {
        Map.Entry<R, m6<C, V>> entry = this.f82748d.entrySet().b().get(this.f82750f[index]);
        m6<C, V> value = entry.getValue();
        Map.Entry<C, V> entry2 = value.entrySet().b().get(this.f82751g[index]);
        return j7.g(entry.getKey(), entry2.getKey(), entry2.getValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.s9
    V I(int i10) {
        m6 m6Var = (m6) this.f82748d.values().b().get(this.f82750f[i10]);
        return (V) m6Var.values().b().get(this.f82751g[i10]);
    }

    @Override // com.google.common.collect.j7
    /* JADX INFO: renamed from: k */
    public m6<C, Map<R, V>> m1() {
        return m6.h(this.f82749e);
    }

    @Override // com.google.common.collect.j7, com.google.common.collect.na
    public Map m1() {
        return m6.h(this.f82749e);
    }

    @Override // com.google.common.collect.j7, com.google.common.collect.na
    public Map o() {
        return m6.h(this.f82748d);
    }

    @Override // com.google.common.collect.na
    public int size() {
        return this.f82750f.length;
    }

    @Override // com.google.common.collect.j7
    /* JADX INFO: renamed from: w */
    public m6<R, Map<C, V>> o() {
        return m6.h(this.f82748d);
    }
}