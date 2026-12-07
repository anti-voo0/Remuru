package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: ImmutableMapEntrySet.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true)
abstract class n6<K, V> extends y6<Map.Entry<K, V>> {

    /* JADX INFO: compiled from: ImmutableMapEntrySet.java */
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    private static class a<K, V> implements Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f83052b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final m6<K, V> f83053a;

        a(m6<K, V> map) {
            this.f83053a = map;
        }

        Object a() {
            return this.f83053a.entrySet();
        }
    }

    /* JADX INFO: compiled from: ImmutableMapEntrySet.java */
    static final class b<K, V> extends n6<K, V> {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final transient m6<K, V> f83054i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final transient k6<Map.Entry<K, V>> f83055j;

        b(m6<K, V> map, Map.Entry<K, V>[] entries) {
            this(map, k6.o(entries));
        }

        @Override // com.google.common.collect.y6
        k6<Map.Entry<K, V>> G() {
            return this.f83055j;
        }

        @Override // com.google.common.collect.n6
        m6<K, V> a0() {
            return this.f83054i;
        }

        @Override // com.google.common.collect.g6
        @com.google.common.annotations.c("not used in GWT")
        int c(Object[] dst, int offset) {
            return this.f83055j.c(dst, offset);
        }

        @Override // com.google.common.collect.y6, com.google.common.collect.g6, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet, com.google.common.collect.ba
        public Iterator iterator() {
            return this.f83055j.iterator();
        }

        @Override // com.google.common.collect.y6, com.google.common.collect.g6
        /* JADX INFO: renamed from: l */
        public mb<Map.Entry<K, V>> iterator() {
            return this.f83055j.iterator();
        }

        @Override // com.google.common.collect.n6, com.google.common.collect.y6, com.google.common.collect.g6
        @com.google.common.annotations.c
        @com.google.common.annotations.d
        Object n() {
            return super.n();
        }

        b(m6<K, V> map, k6<Map.Entry<K, V>> entries) {
            this.f83054i = map;
            this.f83055j = entries;
        }
    }

    n6() {
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    private void m(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use EntrySetSerializedForm");
    }

    @Override // com.google.common.collect.y6
    @com.google.common.annotations.c
    boolean I() {
        return a0().n();
    }

    abstract m6<K, V> a0();

    @Override // com.google.common.collect.g6, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@tb.a Object object) {
        if (!(object instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) object;
        V v10 = a0().get(entry.getKey());
        return v10 != null && v10.equals(entry.getValue());
    }

    @Override // com.google.common.collect.y6, java.util.Collection, java.util.Set
    public int hashCode() {
        return a0().hashCode();
    }

    @Override // com.google.common.collect.g6
    boolean j() {
        return a0().o();
    }

    @Override // com.google.common.collect.y6, com.google.common.collect.g6
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    Object n() {
        return new a(a0());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return a0().size();
    }
}