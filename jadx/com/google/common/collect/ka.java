package com.google.common.collect;

import com.google.common.collect.a8;
import java.util.Comparator;
import java.util.Map;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: compiled from: StandardRowSortedTable.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
class ka<R, C, V> extends la<R, C, V> implements v9<R, C, V> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f82809i = 0;

    /* JADX INFO: compiled from: StandardRowSortedTable.java */
    private class b extends la<R, C, V>.h implements SortedMap<R, Map<C, V>> {
        private b() {
            super();
        }

        @Override // java.util.SortedMap
        @tb.a
        public Comparator<? super R> comparator() {
            return ((SortedMap) ka.this.f82854c).comparator();
        }

        @Override // java.util.SortedMap
        public R firstKey() {
            return (R) ((SortedMap) ka.this.f82854c).firstKey();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.a8.r0
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public SortedSet<R> h() {
            return new a8.g0((Map) this);
        }

        @Override // com.google.common.collect.a8.r0, java.util.AbstractMap, java.util.Map, java.util.SortedMap
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public SortedSet<R> keySet() {
            return (SortedSet) super.keySet();
        }

        @Override // java.util.SortedMap
        public SortedMap<R, Map<C, V>> headMap(R toKey) {
            toKey.getClass();
            return new ka((Map) ((SortedMap) ka.this.f82854c).headMap(toKey), (com.google.common.base.s0) ka.this.f82855d).o();
        }

        @Override // java.util.SortedMap
        public R lastKey() {
            return (R) ((SortedMap) ka.this.f82854c).lastKey();
        }

        @Override // java.util.SortedMap
        public SortedMap<R, Map<C, V>> subMap(R fromKey, R toKey) {
            fromKey.getClass();
            toKey.getClass();
            return new ka((Map) ((SortedMap) ka.this.f82854c).subMap(fromKey, toKey), (com.google.common.base.s0) ka.this.f82855d).o();
        }

        @Override // java.util.SortedMap
        public SortedMap<R, Map<C, V>> tailMap(R fromKey) {
            fromKey.getClass();
            return new ka((Map) ((SortedMap) ka.this.f82854c).tailMap(fromKey), (com.google.common.base.s0) ka.this.f82855d).o();
        }
    }

    ka(SortedMap<R, Map<C, V>> backingMap, com.google.common.base.s0<? extends Map<C, V>> factory) {
        super(backingMap, factory);
    }

    static SortedMap n(ka kaVar) {
        return (SortedMap) kaVar.f82854c;
    }

    private SortedMap<R, Map<C, V>> q() {
        return (SortedMap) this.f82854c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.la
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public SortedMap<R, Map<C, V>> j() {
        return new b();
    }

    @Override // com.google.common.collect.la, com.google.common.collect.na
    public SortedMap<R, Map<C, V>> o() {
        return (SortedMap) super.o();
    }

    @Override // com.google.common.collect.la, com.google.common.collect.q, com.google.common.collect.na
    public SortedSet<R> t() {
        return (SortedSet) o().keySet();
    }
}