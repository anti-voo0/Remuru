package com.google.common.collect;

import com.google.common.collect.j7;
import com.google.common.collect.na;
import java.util.Map;

/* JADX INFO: compiled from: SingletonImmutableTable.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
class aa<R, C, V> extends j7<R, C, V> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final R f82362d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final C f82363e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final V f82364f;

    aa(R rowKey, C columnKey, V value) {
        rowKey.getClass();
        this.f82362d = rowKey;
        columnKey.getClass();
        this.f82363e = columnKey;
        value.getClass();
        this.f82364f = value;
    }

    @Override // com.google.common.collect.j7
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    Object A() {
        return j7.b.a(this, new int[]{0}, new int[]{0});
    }

    @Override // com.google.common.collect.j7, com.google.common.collect.na
    /* JADX INFO: renamed from: i */
    public m6<R, V> u1(C c10) {
        c10.getClass();
        return v0(c10) ? m6.s(this.f82362d, this.f82364f) : (m6<R, V>) m9.f82982o;
    }

    @Override // com.google.common.collect.j7, com.google.common.collect.na
    /* JADX INFO: renamed from: k */
    public m6<C, Map<R, V>> m1() {
        return m6.s(this.f82363e, m6.s(this.f82362d, this.f82364f));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.j7, com.google.common.collect.q
    /* JADX INFO: renamed from: n */
    public y6<na.a<R, C, V>> b() {
        return y6.M(j7.g(this.f82362d, this.f82363e, this.f82364f));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.j7, com.google.common.collect.q
    /* JADX INFO: renamed from: p */
    public g6<V> c() {
        return y6.M(this.f82364f);
    }

    @Override // com.google.common.collect.na
    public int size() {
        return 1;
    }

    @Override // com.google.common.collect.j7, com.google.common.collect.na
    /* JADX INFO: renamed from: w */
    public m6<R, Map<C, V>> o() {
        return m6.s(this.f82362d, m6.s(this.f82363e, this.f82364f));
    }

    aa(na.a<R, C, V> cell) {
        this(cell.b(), cell.a(), cell.getValue());
    }
}