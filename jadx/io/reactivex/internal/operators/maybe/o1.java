package io.reactivex.internal.operators.maybe;

/* JADX INFO: compiled from: MaybeToPublisher.java */
/* JADX INFO: loaded from: classes7.dex */
public enum o1 implements qb.o<io.reactivex.y<Object>, org.reactivestreams.u<Object>> {
    INSTANCE;

    public static <T> qb.o<io.reactivex.y<T>, org.reactivestreams.u<T>> b() {
        return INSTANCE;
    }

    public org.reactivestreams.u<Object> a(io.reactivex.y<Object> yVar) throws Exception {
        return new m1(yVar);
    }

    @Override // qb.o
    public org.reactivestreams.u<Object> apply(io.reactivex.y<Object> yVar) throws Exception {
        return new m1(yVar);
    }
}