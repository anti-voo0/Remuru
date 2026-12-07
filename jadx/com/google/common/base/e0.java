package com.google.common.base;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: Optional.java */
/* JADX INFO: loaded from: classes4.dex */
@y5.f("Use Optional.of(value) or Optional.absent()")
@com.google.common.annotations.b(serializable = true)
@k
public abstract class e0<T> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f81880a = 0;

    /* JADX INFO: compiled from: Optional.java */
    class a implements Iterable<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Iterable f81881a;

        /* JADX INFO: renamed from: com.google.common.base.e0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Optional.java */
        class C0851a extends b<T> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final Iterator<? extends e0<? extends T>> f81882c;

            C0851a() {
                Iterator<? extends e0<? extends T>> it = a.this.f81881a.iterator();
                it.getClass();
                this.f81882c = it;
            }

            @Override // com.google.common.base.b
            @tb.a
            protected T a() {
                while (this.f81882c.hasNext()) {
                    e0<? extends T> next = this.f81882c.next();
                    if (next.e()) {
                        return next.d();
                    }
                }
                b();
                return null;
            }
        }

        a(final Iterable val$optionals) {
            this.f81881a = val$optionals;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return new C0851a();
        }
    }

    e0() {
    }

    public static <T> e0<T> a() {
        return com.google.common.base.a.n();
    }

    public static <T> e0<T> c(@tb.a T nullableReference) {
        return nullableReference == null ? com.google.common.base.a.n() : new m0(nullableReference);
    }

    public static <T> e0<T> f(T reference) {
        reference.getClass();
        return new m0(reference);
    }

    public static <T> Iterable<T> k(final Iterable<? extends e0<? extends T>> optionals) {
        optionals.getClass();
        return new a(optionals);
    }

    public abstract Set<T> b();

    public abstract T d();

    public abstract boolean e();

    public abstract boolean equals(@tb.a Object object);

    public abstract e0<T> g(e0<? extends T> secondChoice);

    public abstract T h(s0<? extends T> supplier);

    public abstract int hashCode();

    public abstract T i(T defaultValue);

    @tb.a
    public abstract T j();

    public abstract <V> e0<V> l(t<? super T, V> function);

    public abstract String toString();
}