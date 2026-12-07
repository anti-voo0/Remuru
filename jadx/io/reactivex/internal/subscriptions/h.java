package io.reactivex.internal.subscriptions;

import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.v;
import rb.l;

/* JADX INFO: compiled from: ScalarSubscription.java */
/* JADX INFO: loaded from: classes7.dex */
public final class h<T> extends AtomicInteger implements l<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f103330c = -3830916580126663321L;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f103331d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final int f103332e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final int f103333f = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final T f103334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final v<? super T> f103335b;

    public h(v<? super T> vVar, T t10) {
        this.f103335b = vVar;
        this.f103334a = t10;
    }

    public boolean a() {
        return get() == 2;
    }

    @Override // org.reactivestreams.w
    public void cancel() {
        lazySet(2);
    }

    @Override // rb.o
    public void clear() {
        lazySet(1);
    }

    @Override // rb.k
    public int e(int i10) {
        return i10 & 1;
    }

    @Override // rb.o
    public boolean f(T t10, T t11) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // rb.o
    public boolean isEmpty() {
        return get() != 0;
    }

    @Override // rb.o
    public boolean offer(T t10) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // rb.o
    @pb.g
    public T poll() {
        if (get() != 0) {
            return null;
        }
        lazySet(1);
        return this.f103334a;
    }

    @Override // org.reactivestreams.w
    public void request(long j10) {
        if (j.j(j10) && compareAndSet(0, 1)) {
            v<? super T> vVar = this.f103335b;
            vVar.onNext(this.f103334a);
            if (get() != 2) {
                vVar.onComplete();
            }
        }
    }
}