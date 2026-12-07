package com.google.common.collect;

import com.google.common.collect.k6;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: CartesianList.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
final class z<E> extends AbstractList<List<E>> implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient k6<List<E>> f83647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient int[] f83648b;

    /* JADX INFO: compiled from: CartesianList.java */
    class a extends k6<E> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f83649f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ z f83650g;

        a(final z this$0, final int val$index) {
            this.f83649f = val$index;
            this.f83650g = this$0;
        }

        @Override // java.util.List
        public E get(int i10) {
            com.google.common.base.j0.C(i10, size());
            return (E) ((List) this.f83650g.f83647a.get(i10)).get(this.f83650g.i(this.f83649f, i10));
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
            return this.f83650g.f83647a.size();
        }
    }

    z(k6<List<E>> axes) {
        this.f83647a = axes;
        int[] iArr = new int[axes.size() + 1];
        iArr[axes.size()] = 1;
        try {
            for (int size = axes.size() - 1; size >= 0; size--) {
                iArr[size] = com.google.common.math.f.d(iArr[size + 1], axes.get(size).size());
            }
            this.f83648b = iArr;
        } catch (ArithmeticException unused) {
            throw new IllegalArgumentException("Cartesian product too large; must have size at most Integer.MAX_VALUE");
        }
    }

    static <E> List<List<E>> e(List<? extends List<? extends E>> lists) {
        k6.a aVar = new k6.a(lists.size());
        Iterator<? extends List<? extends E>> it = lists.iterator();
        while (it.hasNext()) {
            k6 k6VarZ = k6.z(it.next());
            if (k6VarZ.isEmpty()) {
                return l9.f82850h;
            }
            aVar.j(k6VarZ);
        }
        return new z(aVar.l());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int i(int index, int axis) {
        return (index / this.f83648b[axis + 1]) % this.f83647a.get(axis).size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(@tb.a Object object) {
        if (!(object instanceof List)) {
            return false;
        }
        List list = (List) object;
        if (list.size() != this.f83647a.size()) {
            return false;
        }
        Iterator<E> it = list.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            if (!this.f83647a.get(i10).contains(it.next())) {
                return false;
            }
            i10++;
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public k6<E> get(int index) {
        com.google.common.base.j0.C(index, this.f83648b[0]);
        return new a(this, index);
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(@tb.a Object o10) {
        if (!(o10 instanceof List)) {
            return -1;
        }
        List list = (List) o10;
        if (list.size() != this.f83647a.size()) {
            return -1;
        }
        ListIterator<E> listIterator = list.listIterator();
        int i10 = 0;
        while (listIterator.hasNext()) {
            int iNextIndex = listIterator.nextIndex();
            int iIndexOf = this.f83647a.get(iNextIndex).indexOf(listIterator.next());
            if (iIndexOf == -1) {
                return -1;
            }
            i10 += iIndexOf * this.f83648b[iNextIndex + 1];
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(@tb.a Object o10) {
        if (!(o10 instanceof List)) {
            return -1;
        }
        List list = (List) o10;
        if (list.size() != this.f83647a.size()) {
            return -1;
        }
        ListIterator<E> listIterator = list.listIterator();
        int i10 = 0;
        while (listIterator.hasNext()) {
            int iNextIndex = listIterator.nextIndex();
            int iLastIndexOf = this.f83647a.get(iNextIndex).lastIndexOf(listIterator.next());
            if (iLastIndexOf == -1) {
                return -1;
            }
            i10 += iLastIndexOf * this.f83648b[iNextIndex + 1];
        }
        return i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f83648b[0];
    }
}