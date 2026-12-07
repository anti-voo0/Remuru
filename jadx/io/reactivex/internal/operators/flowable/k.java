package io.reactivex.internal.operators.flowable;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: FlowableAutoConnect.java */
/* JADX INFO: loaded from: classes7.dex */
public final class k<T> extends io.reactivex.l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.flowables.a<? extends T> f99575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f99576b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.g<? super io.reactivex.disposables.c> f99577c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final AtomicInteger f99578d = new AtomicInteger();

    public k(io.reactivex.flowables.a<? extends T> aVar, int i10, qb.g<? super io.reactivex.disposables.c> gVar) {
        this.f99575a = aVar;
        this.f99576b = i10;
        this.f99577c = gVar;
    }

    @Override // io.reactivex.l
    public void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        this.f99575a.subscribe((org.reactivestreams.v<? super Object>) vVar);
        if (this.f99578d.incrementAndGet() == this.f99576b) {
            this.f99575a.h(this.f99577c);
        }
    }
}