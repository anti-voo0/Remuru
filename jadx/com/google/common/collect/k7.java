package com.google.common.collect;

/* JADX INFO: compiled from: IndexedImmutableSet.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true)
abstract class k7<E> extends y6<E> {

    /* JADX INFO: compiled from: IndexedImmutableSet.java */
    class a extends k6<E> {
        a() {
        }

        @Override // java.util.List
        public E get(int i10) {
            return (E) k7.this.get(i10);
        }

        @Override // com.google.common.collect.g6
        boolean j() {
            return k7.this.j();
        }

        @Override // com.google.common.collect.k6, com.google.common.collect.g6
        @com.google.common.annotations.c
        @com.google.common.annotations.d
        Object n() {
            return super.n();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return k7.this.size();
        }
    }

    k7() {
    }

    @Override // com.google.common.collect.y6
    k6<E> G() {
        return new a();
    }

    @Override // com.google.common.collect.g6
    @com.google.common.annotations.c
    int c(Object[] dst, int offset) {
        return b().c(dst, offset);
    }

    abstract E get(int index);

    @Override // com.google.common.collect.y6, com.google.common.collect.g6, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet, com.google.common.collect.ba
    /* JADX INFO: renamed from: l */
    public mb<E> iterator() {
        return b().iterator();
    }

    @Override // com.google.common.collect.y6, com.google.common.collect.g6
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    Object n() {
        return super.n();
    }
}