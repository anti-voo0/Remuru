package com.google.common.collect;

import com.google.common.collect.p8;
import com.google.common.collect.s6;
import java.io.Serializable;

/* JADX INFO: compiled from: RegularImmutableMultiset.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true, serializable = true)
class n9<E> extends s6<E> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final n9<Object> f83077j = new n9<>(new x8());

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final transient x8<E> f83078g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final transient int f83079h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @z5.b
    @tb.a
    private transient y6<E> f83080i;

    /* JADX INFO: compiled from: RegularImmutableMultiset.java */
    private final class b extends k7<E> {
        private b() {
        }

        @Override // com.google.common.collect.g6, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tb.a Object object) {
            return n9.this.contains(object);
        }

        @Override // com.google.common.collect.k7
        E get(int index) {
            return n9.this.f83078g.j(index);
        }

        @Override // com.google.common.collect.g6
        boolean j() {
            return true;
        }

        @Override // com.google.common.collect.k7, com.google.common.collect.y6, com.google.common.collect.g6
        @com.google.common.annotations.c
        @com.google.common.annotations.d
        Object n() {
            return super.n();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return n9.this.f83078g.D();
        }
    }

    /* JADX INFO: compiled from: RegularImmutableMultiset.java */
    @com.google.common.annotations.c
    private static class c implements Serializable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f83082c = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object[] f83083a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int[] f83084b;

        c(p8<? extends Object> multiset) {
            int size = multiset.entrySet().size();
            this.f83083a = new Object[size];
            this.f83084b = new int[size];
            int i10 = 0;
            for (p8.a<? extends Object> aVar : multiset.entrySet()) {
                this.f83083a[i10] = aVar.a();
                this.f83084b[i10] = aVar.getCount();
                i10++;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        Object a() {
            s6.b bVar = new s6.b(this.f83083a.length);
            int i10 = 0;
            while (true) {
                Object[] objArr = this.f83083a;
                if (i10 >= objArr.length) {
                    return bVar.l();
                }
                bVar.k(objArr[i10], this.f83084b[i10]);
                i10++;
            }
        }
    }

    n9(x8<E> contents) {
        this.f83078g = contents;
        long jL = 0;
        for (int i10 = 0; i10 < contents.D(); i10++) {
            jL += (long) contents.l(i10);
        }
        this.f83079h = com.google.common.primitives.l.A(jL);
    }

    @Override // com.google.common.collect.s6, com.google.common.collect.p8
    /* JADX INFO: renamed from: E */
    public y6<E> d() {
        y6<E> y6Var = this.f83080i;
        if (y6Var != null) {
            return y6Var;
        }
        b bVar = new b();
        this.f83080i = bVar;
        return bVar;
    }

    @Override // com.google.common.collect.s6
    p8.a<E> G(int index) {
        return this.f83078g.h(index);
    }

    @Override // com.google.common.collect.g6
    boolean j() {
        return false;
    }

    @Override // com.google.common.collect.s6, com.google.common.collect.g6
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    Object n() {
        return new c(this);
    }

    @Override // com.google.common.collect.p8
    public int o4(@tb.a Object element) {
        return this.f83078g.g(element);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.p8
    public int size() {
        return this.f83079h;
    }
}