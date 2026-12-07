package com.google.common.collect;

import com.google.common.collect.y7;
import com.google.common.collect.z7;

/* JADX INFO: compiled from: Interners.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@z3
@com.google.common.annotations.d
public final class m7 {

    /* JADX INFO: compiled from: Interners.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final y7 f82940a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f82941b;

        public <E> l7<E> a() {
            if (!this.f82941b) {
                this.f82940a.l();
            }
            return new d(this.f82940a);
        }

        public b b(int concurrencyLevel) {
            this.f82940a.a(concurrencyLevel);
            return this;
        }

        public b c() {
            this.f82941b = true;
            return this;
        }

        @com.google.common.annotations.c("java.lang.ref.WeakReference")
        public b d() {
            this.f82941b = false;
            return this;
        }

        private b() {
            this.f82940a = new y7();
            this.f82941b = true;
        }
    }

    /* JADX INFO: compiled from: Interners.java */
    private static class c<E> implements com.google.common.base.t<E, E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final l7<E> f82942a;

        public c(l7<E> interner) {
            this.f82942a = interner;
        }

        @Override // com.google.common.base.t
        public E apply(E e10) {
            return (E) this.f82942a.a(e10);
        }

        @Override // com.google.common.base.t
        public boolean equals(@tb.a Object other) {
            if (other instanceof c) {
                return this.f82942a.equals(((c) other).f82942a);
            }
            return false;
        }

        public int hashCode() {
            return this.f82942a.hashCode();
        }
    }

    /* JADX INFO: compiled from: Interners.java */
    @com.google.common.annotations.e
    static final class d<E> implements l7<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @com.google.common.annotations.e
        final z7<E, y7.a, ?, ?> f82943a;

        @Override // com.google.common.collect.l7
        public E a(E e10) {
            E e11;
            do {
                z7.j jVarE = this.f82943a.e(e10);
                if (jVarE != null && (e11 = (E) jVarE.getKey()) != null) {
                    return e11;
                }
            } while (this.f82943a.putIfAbsent(e10, y7.a.VALUE) != null);
            return e10;
        }

        private d(y7 mapMaker) {
            mapMaker.h(com.google.common.base.m.c());
            this.f82943a = z7.d(mapMaker);
        }
    }

    private m7() {
    }

    public static <E> com.google.common.base.t<E, E> a(l7<E> interner) {
        interner.getClass();
        return new c(interner);
    }

    public static b b() {
        return new b();
    }

    public static <E> l7<E> c() {
        b bVarB = b();
        bVarB.c();
        return bVarB.a();
    }

    @com.google.common.annotations.c("java.lang.ref.WeakReference")
    public static <E> l7<E> d() {
        b bVarB = b();
        bVarB.d();
        return bVarB.a();
    }
}