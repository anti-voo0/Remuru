package com.google.common.collect;

import com.google.common.collect.a8;
import java.util.Comparator;
import java.util.Map;
import java.util.SortedMap;

/* JADX INFO: compiled from: ForwardingSortedMap.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
public abstract class p5<K, V> extends f5<K, V> implements SortedMap<K, V> {

    /* JADX INFO: compiled from: ForwardingSortedMap.java */
    protected class a extends a8.g0<K, V> {
        public a() {
            super((Map) p5.this);
        }
    }

    protected p5() {
    }

    static int b5(@tb.a Comparator<?> comparator, @tb.a Object o12, @tb.a Object o22) {
        return comparator == null ? ((Comparable) o12).compareTo(o22) : comparator.compare(o12, o22);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.f5
    protected boolean R4(@tb.a Object key) {
        return b5(comparator(), tailMap(key).firstKey(), key) == 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.f5
    /* JADX INFO: renamed from: Z4 */
    public abstract SortedMap<K, V> P4();

    protected SortedMap<K, V> a5(K fromKey, K toKey) {
        com.google.common.base.j0.e(b5(comparator(), fromKey, toKey) <= 0, "fromKey must be <= toKey");
        return tailMap(fromKey).headMap(toKey);
    }

    @Override // java.util.SortedMap
    @tb.a
    public Comparator<? super K> comparator() {
        return P4().comparator();
    }

    @Override // java.util.SortedMap
    @a9
    public K firstKey() {
        return P4().firstKey();
    }

    public SortedMap<K, V> headMap(@a9 K toKey) {
        return P4().headMap(toKey);
    }

    @Override // java.util.SortedMap
    @a9
    public K lastKey() {
        return P4().lastKey();
    }

    public SortedMap<K, V> subMap(@a9 K fromKey, @a9 K toKey) {
        return P4().subMap(fromKey, toKey);
    }

    public SortedMap<K, V> tailMap(@a9 K fromKey) {
        return P4().tailMap(fromKey);
    }
}