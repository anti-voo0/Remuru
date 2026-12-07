package com.google.common.collect;

import java.util.Map;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: compiled from: RowSortedTable.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
public interface v9<R, C, V> extends na<R, C, V> {
    @Override // com.google.common.collect.na
    SortedMap<R, Map<C, V>> o();

    @Override // com.google.common.collect.na
    SortedSet<R> t();
}