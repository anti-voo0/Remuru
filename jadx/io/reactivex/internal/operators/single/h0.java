package io.reactivex.internal.operators.single;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: SingleInternalHelper.java */
/* JADX INFO: loaded from: classes7.dex */
public final class h0 {

    /* JADX INFO: compiled from: SingleInternalHelper.java */
    enum a implements Callable<NoSuchElementException> {
        INSTANCE;

        public NoSuchElementException a() throws Exception {
            return new NoSuchElementException();
        }

        @Override // java.util.concurrent.Callable
        public NoSuchElementException call() throws Exception {
            return new NoSuchElementException();
        }
    }

    /* JADX INFO: compiled from: SingleInternalHelper.java */
    enum b implements qb.o<io.reactivex.q0, org.reactivestreams.u> {
        INSTANCE;

        public org.reactivestreams.u a(io.reactivex.q0 q0Var) {
            return new u0(q0Var);
        }

        @Override // qb.o
        public org.reactivestreams.u apply(io.reactivex.q0 q0Var) throws Exception {
            return new u0(q0Var);
        }
    }

    /* JADX INFO: compiled from: SingleInternalHelper.java */
    static final class c<T> implements Iterable<io.reactivex.l<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterable<? extends io.reactivex.q0<? extends T>> f102852a;

        c(Iterable<? extends io.reactivex.q0<? extends T>> iterable) {
            this.f102852a = iterable;
        }

        @Override // java.lang.Iterable
        public Iterator<io.reactivex.l<T>> iterator() {
            return new d(this.f102852a.iterator());
        }
    }

    /* JADX INFO: compiled from: SingleInternalHelper.java */
    static final class d<T> implements Iterator<io.reactivex.l<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator<? extends io.reactivex.q0<? extends T>> f102853a;

        d(Iterator<? extends io.reactivex.q0<? extends T>> it) {
            this.f102853a = it;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public io.reactivex.l<T> next() {
            return new u0(this.f102853a.next());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f102853a.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: compiled from: SingleInternalHelper.java */
    enum e implements qb.o<io.reactivex.q0, io.reactivex.b0> {
        INSTANCE;

        public io.reactivex.b0 a(io.reactivex.q0 q0Var) {
            return new v0(q0Var);
        }

        @Override // qb.o
        public io.reactivex.b0 apply(io.reactivex.q0 q0Var) throws Exception {
            return new v0(q0Var);
        }
    }

    private h0() {
        throw new IllegalStateException("No instances!");
    }

    public static <T> Callable<NoSuchElementException> a() {
        return a.INSTANCE;
    }

    public static <T> Iterable<? extends io.reactivex.l<T>> b(Iterable<? extends io.reactivex.q0<? extends T>> iterable) {
        return new c(iterable);
    }

    public static <T> qb.o<io.reactivex.q0<? extends T>, org.reactivestreams.u<? extends T>> c() {
        return b.INSTANCE;
    }

    public static <T> qb.o<io.reactivex.q0<? extends T>, io.reactivex.b0<? extends T>> d() {
        return e.INSTANCE;
    }
}