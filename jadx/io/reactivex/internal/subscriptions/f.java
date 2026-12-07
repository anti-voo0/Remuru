package io.reactivex.internal.subscriptions;

import org.reactivestreams.v;

/* JADX INFO: compiled from: DeferredScalarSubscription.java */
/* JADX INFO: loaded from: classes7.dex */
public class f<T> extends c<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f103319d = -2151279923272604993L;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final int f103320e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final int f103321f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final int f103322g = 2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final int f103323h = 3;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final int f103324i = 4;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final int f103325j = 8;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final int f103326k = 16;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final int f103327l = 32;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final v<? super T> f103328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected T f103329c;

    public f(v<? super T> vVar) {
        this.f103328b = vVar;
    }

    public void cancel() {
        set(4);
        this.f103329c = null;
    }

    @Override // rb.o
    public final void clear() {
        lazySet(32);
        this.f103329c = null;
    }

    public final void d(T t10) {
        int i10 = get();
        while (i10 != 8) {
            if ((i10 & (-3)) != 0) {
                return;
            }
            if (i10 == 2) {
                lazySet(3);
                v<? super T> vVar = this.f103328b;
                vVar.onNext(t10);
                if (get() != 4) {
                    vVar.onComplete();
                    return;
                }
                return;
            }
            this.f103329c = t10;
            if (compareAndSet(0, 1)) {
                return;
            }
            i10 = get();
            if (i10 == 4) {
                this.f103329c = null;
                return;
            }
        }
        this.f103329c = t10;
        lazySet(16);
        v<? super T> vVar2 = this.f103328b;
        vVar2.onNext(t10);
        if (get() != 4) {
            vVar2.onComplete();
        }
    }

    @Override // rb.k
    public final int e(int i10) {
        if ((i10 & 2) == 0) {
            return 0;
        }
        lazySet(8);
        return 2;
    }

    public final boolean g() {
        return get() == 4;
    }

    public final boolean h() {
        return getAndSet(4) != 4;
    }

    @Override // rb.o
    public final boolean isEmpty() {
        return get() != 16;
    }

    @Override // rb.o
    @pb.g
    public final T poll() {
        if (get() != 16) {
            return null;
        }
        lazySet(32);
        T t10 = this.f103329c;
        this.f103329c = null;
        return t10;
    }

    @Override // org.reactivestreams.w
    public final void request(long j10) {
        T t10;
        if (j.j(j10)) {
            do {
                int i10 = get();
                if ((i10 & (-2)) != 0) {
                    return;
                }
                if (i10 == 1) {
                    if (!compareAndSet(1, 3) || (t10 = this.f103329c) == null) {
                        return;
                    }
                    this.f103329c = null;
                    v<? super T> vVar = this.f103328b;
                    vVar.onNext(t10);
                    if (get() != 4) {
                        vVar.onComplete();
                        return;
                    }
                    return;
                }
            } while (!compareAndSet(0, 2));
        }
    }
}