package com.google.common.collect;

import java.util.Comparator;
import java.util.SortedSet;

/* JADX INFO: compiled from: ForwardingSortedSetMultimap.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
public abstract class s5<K, V> extends o5<K, V> implements ia<K, V> {
    protected s5() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.o5
    /* JADX INFO: renamed from: R4, reason: merged with bridge method [inline-methods] */
    public abstract ia<K, V> P4();

    @Override // com.google.common.collect.ia
    @tb.a
    public Comparator<? super V> W0() {
        return P4().W0();
    }

    @Override // com.google.common.collect.o5, com.google.common.collect.h5, com.google.common.collect.j8, com.google.common.collect.v7
    public SortedSet<V> b(@tb.a Object key) {
        return P4().b(key);
    }

    @Override // com.google.common.collect.o5, com.google.common.collect.h5, com.google.common.collect.j8, com.google.common.collect.v7
    public SortedSet<V> c(@a9 K key, Iterable<? extends V> values) {
        return P4().c((Object) key, (Iterable) values);
    }

    @Override // com.google.common.collect.o5, com.google.common.collect.h5, com.google.common.collect.j8, com.google.common.collect.v7
    /* JADX INFO: renamed from: get */
    public SortedSet<V> v(@a9 K key) {
        return P4().v((Object) key);
    }
}