package io.reactivex.internal.util;

/* JADX INFO: compiled from: QueueDrain.java */
/* JADX INFO: loaded from: classes7.dex */
public interface u<T, U> {
    int a(int i10);

    boolean b();

    boolean c();

    boolean cancelled();

    long d(long j10);

    boolean e(org.reactivestreams.v<? super U> vVar, T t10);

    Throwable n();

    long requested();
}