package com.google.common.collect;

import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: compiled from: SortedIterable.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
interface ba<T> extends Iterable<T> {
    Comparator<? super T> comparator();

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet, com.google.common.collect.ba
    Iterator<T> iterator();
}