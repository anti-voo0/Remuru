package com.google.common.collect;

import com.google.common.collect.e6;
import com.google.common.collect.m9;
import java.util.Map;

/* JADX INFO: compiled from: RegularImmutableBiMap.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true, serializable = true)
final class k9<K, V> extends e6<K, V> {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final k9<Object, Object> f82803m = new k9<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @tb.a
    private final transient Object f82804h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @com.google.common.annotations.e
    final transient Object[] f82805i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final transient int f82806j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final transient int f82807k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final transient k9<V, K> f82808l;

    /* JADX WARN: Multi-variable type inference failed */
    private k9() {
        this.f82804h = null;
        this.f82805i = new Object[0];
        this.f82806j = 0;
        this.f82807k = 0;
        this.f82808l = this;
    }

    @Override // com.google.common.collect.e6, com.google.common.collect.m6
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    Object H() {
        return new e6.b((m6) this);
    }

    @Override // com.google.common.collect.e6
    /* JADX INFO: renamed from: N */
    public e6<V, K> w2() {
        return this.f82808l;
    }

    @Override // com.google.common.collect.m6, java.util.Map
    @tb.a
    public V get(@tb.a Object obj) {
        V v10 = (V) m9.M(this.f82804h, this.f82805i, this.f82807k, this.f82806j, obj);
        if (v10 == null) {
            return null;
        }
        return v10;
    }

    @Override // com.google.common.collect.m6
    y6<Map.Entry<K, V>> i() {
        return new m9.a(this, this.f82805i, this.f82806j, this.f82807k);
    }

    @Override // com.google.common.collect.m6
    y6<K> j() {
        return new m9.b(this, new m9.c(this.f82805i, this.f82806j, this.f82807k));
    }

    @Override // com.google.common.collect.m6
    boolean o() {
        return false;
    }

    @Override // java.util.Map
    public int size() {
        return this.f82807k;
    }

    @Override // com.google.common.collect.e6, com.google.common.collect.w
    public w w2() {
        return this.f82808l;
    }

    k9(Object[] alternatingKeysAndValues, int size) {
        this.f82805i = alternatingKeysAndValues;
        this.f82807k = size;
        this.f82806j = 0;
        int iW = size >= 2 ? y6.w(size) : 0;
        this.f82804h = m9.L(alternatingKeysAndValues, size, iW, 0);
        this.f82808l = new k9<>(m9.L(alternatingKeysAndValues, size, iW, 1), alternatingKeysAndValues, size, this);
    }

    private k9(@tb.a Object valueHashTable, Object[] alternatingKeysAndValues, int size, k9<V, K> inverse) {
        this.f82804h = valueHashTable;
        this.f82805i = alternatingKeysAndValues;
        this.f82806j = 1;
        this.f82807k = size;
        this.f82808l = inverse;
    }
}