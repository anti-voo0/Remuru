package com.google.common.collect;

import com.google.common.collect.na;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: RegularImmutableTable.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
abstract class s9<R, C, V> extends j7<R, C, V> {

    /* JADX INFO: compiled from: RegularImmutableTable.java */
    private final class b extends k7<na.a<R, C, V>> {
        private b() {
        }

        na.a<R, C, V> a0(int index) {
            return s9.this.H(index);
        }

        @Override // com.google.common.collect.g6, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tb.a Object object) {
            if (object instanceof na.a) {
                na.a aVar = (na.a) object;
                Object obj = s9.this.get(aVar.b(), aVar.a());
                if (obj != null && obj.equals(aVar.getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.collect.k7
        Object get(int index) {
            return s9.this.H(index);
        }

        @Override // com.google.common.collect.g6
        boolean j() {
            return false;
        }

        @Override // com.google.common.collect.k7, com.google.common.collect.y6, com.google.common.collect.g6
        @com.google.common.annotations.c
        @com.google.common.annotations.d
        Object n() {
            return super.n();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return s9.this.size();
        }
    }

    /* JADX INFO: compiled from: RegularImmutableTable.java */
    private final class c extends k6<V> {
        private c() {
        }

        @Override // java.util.List
        public V get(int i10) {
            return (V) s9.this.I(i10);
        }

        @Override // com.google.common.collect.g6
        boolean j() {
            return true;
        }

        @Override // com.google.common.collect.k6, com.google.common.collect.g6
        @com.google.common.annotations.c
        @com.google.common.annotations.d
        Object n() {
            return super.n();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return s9.this.size();
        }
    }

    s9() {
    }

    public static /* synthetic */ int B(Comparator comparator, Comparator comparator2, na.a aVar, na.a aVar2) {
        int iCompare = comparator == null ? 0 : comparator.compare(aVar.b(), aVar2.b());
        if (iCompare != 0) {
            return iCompare;
        }
        if (comparator2 == null) {
            return 0;
        }
        return comparator2.compare(aVar.a(), aVar2.a());
    }

    static <R, C, V> s9<R, C, V> D(Iterable<na.a<R, C, V>> cells) {
        return F(cells, null, null);
    }

    static <R, C, V> s9<R, C, V> E(List<na.a<R, C, V>> cells, @tb.a final Comparator<? super R> rowComparator, @tb.a final Comparator<? super C> columnComparator) {
        cells.getClass();
        if (rowComparator != null || columnComparator != null) {
            Collections.sort(cells, new Comparator() { // from class: com.google.common.collect.r9
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return s9.B(rowComparator, columnComparator, (na.a) obj, (na.a) obj2);
                }
            });
        }
        return F(cells, rowComparator, columnComparator);
    }

    private static <R, C, V> s9<R, C, V> F(Iterable<na.a<R, C, V>> cells, @tb.a Comparator<? super R> rowComparator, @tb.a Comparator<? super C> columnComparator) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        k6 k6VarX = k6.x(cells);
        for (na.a<R, C, V> aVar : cells) {
            linkedHashSet.add(aVar.b());
            linkedHashSet2.add(aVar.a());
        }
        return G(k6VarX, rowComparator == null ? y6.B(linkedHashSet) : y6.B(k6.i0(rowComparator, linkedHashSet)), columnComparator == null ? y6.B(linkedHashSet2) : y6.B(k6.i0(columnComparator, linkedHashSet2)));
    }

    static <R, C, V> s9<R, C, V> G(k6<na.a<R, C, V>> cellList, y6<R> rowSpace, y6<C> columnSpace) {
        return ((long) cellList.size()) > (((long) rowSpace.size()) * ((long) columnSpace.size())) / 2 ? new u3(cellList, rowSpace, columnSpace) : new ja(cellList, rowSpace, columnSpace);
    }

    @Override // com.google.common.collect.j7
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    abstract Object A();

    final void C(R rowKey, C columnKey, @tb.a V existingValue, V newValue) {
        com.google.common.base.j0.A(existingValue == null, "Duplicate key: (row=%s, column=%s), values: [%s, %s].", rowKey, columnKey, newValue, existingValue);
    }

    abstract na.a<R, C, V> H(int iterationIndex);

    abstract V I(int iterationIndex);

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.j7, com.google.common.collect.q
    /* JADX INFO: renamed from: n */
    public final y6<na.a<R, C, V>> b() {
        return isEmpty() ? y6.J() : new b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.j7, com.google.common.collect.q
    /* JADX INFO: renamed from: p */
    public final g6<V> c() {
        return isEmpty() ? k6.I() : new c();
    }
}