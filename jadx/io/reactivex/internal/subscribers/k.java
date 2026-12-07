package io.reactivex.internal.subscribers;

import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.w;

/* JADX INFO: compiled from: InnerQueuedSubscriber.java */
/* JADX INFO: loaded from: classes7.dex */
public final class k<T> extends AtomicReference<w> implements io.reactivex.q<T>, w {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final long f103249h = 22876611072430776L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final l<T> f103250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f103251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f103252c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    volatile rb.o<T> f103253d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    volatile boolean f103254e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    long f103255f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f103256g;

    public k(l<T> lVar, int i10) {
        this.f103250a = lVar;
        this.f103251b = i10;
        this.f103252c = i10 - (i10 >> 2);
    }

    public boolean a() {
        return this.f103254e;
    }

    public rb.o<T> b() {
        return this.f103253d;
    }

    public void c() {
        if (this.f103256g != 1) {
            long j10 = this.f103255f + 1;
            if (j10 != this.f103252c) {
                this.f103255f = j10;
            } else {
                this.f103255f = 0L;
                get().request(j10);
            }
        }
    }

    @Override // org.reactivestreams.w
    public void cancel() {
        io.reactivex.internal.subscriptions.j.a(this);
    }

    public void d() {
        this.f103254e = true;
    }

    @Override // org.reactivestreams.v
    public void onComplete() {
        this.f103250a.a(this);
    }

    @Override // org.reactivestreams.v
    public void onError(Throwable th) {
        this.f103250a.c(this, th);
    }

    @Override // org.reactivestreams.v
    public void onNext(T t10) {
        if (this.f103256g == 0) {
            this.f103250a.d(this, t10);
        } else {
            this.f103250a.b();
        }
    }

    @Override // io.reactivex.q, org.reactivestreams.v
    public void onSubscribe(w wVar) {
        if (io.reactivex.internal.subscriptions.j.h(this, wVar)) {
            if (wVar instanceof rb.l) {
                rb.l lVar = (rb.l) wVar;
                int iE = lVar.e(3);
                if (iE == 1) {
                    this.f103256g = iE;
                    this.f103253d = lVar;
                    this.f103254e = true;
                    this.f103250a.a(this);
                    return;
                }
                if (iE == 2) {
                    this.f103256g = iE;
                    this.f103253d = lVar;
                    io.reactivex.internal.util.v.j(wVar, this.f103251b);
                    return;
                }
            }
            this.f103253d = io.reactivex.internal.util.v.c(this.f103251b);
            io.reactivex.internal.util.v.j(wVar, this.f103251b);
        }
    }

    @Override // org.reactivestreams.w
    public void request(long j10) {
        if (this.f103256g != 1) {
            long j11 = this.f103255f + j10;
            if (j11 < this.f103252c) {
                this.f103255f = j11;
            } else {
                this.f103255f = 0L;
                get().request(j11);
            }
        }
    }
}