package io.reactivex.internal.subscribers;

import androidx.media3.common.z;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.w;

/* JADX INFO: compiled from: SinglePostCompleteSubscriber.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class t<T, R> extends AtomicLong implements io.reactivex.q<T>, w {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f103295e = 7917814472626990048L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final long f103296f = Long.MIN_VALUE;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final long f103297g = Long.MAX_VALUE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final org.reactivestreams.v<? super R> f103298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected w f103299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected R f103300c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected long f103301d;

    public t(org.reactivestreams.v<? super R> vVar) {
        this.f103298a = vVar;
    }

    protected final void a(R r10) {
        long j10 = this.f103301d;
        if (j10 != 0) {
            io.reactivex.internal.util.d.e(this, j10);
        }
        while (true) {
            long j11 = get();
            if ((j11 & Long.MIN_VALUE) != 0) {
                b(r10);
                return;
            }
            if ((j11 & Long.MAX_VALUE) != 0) {
                lazySet(z.f49203b);
                this.f103298a.onNext(r10);
                this.f103298a.onComplete();
                return;
            } else {
                this.f103300c = r10;
                if (compareAndSet(0L, Long.MIN_VALUE)) {
                    return;
                } else {
                    this.f103300c = null;
                }
            }
        }
    }

    protected void b(R r10) {
    }

    public void cancel() {
        this.f103299b.cancel();
    }

    @Override // io.reactivex.q, org.reactivestreams.v
    public void onSubscribe(w wVar) {
        if (io.reactivex.internal.subscriptions.j.k(this.f103299b, wVar)) {
            this.f103299b = wVar;
            this.f103298a.onSubscribe(this);
        }
    }

    @Override // org.reactivestreams.w
    public final void request(long j10) {
        long j11;
        if (io.reactivex.internal.subscriptions.j.j(j10)) {
            do {
                j11 = get();
                if ((j11 & Long.MIN_VALUE) != 0) {
                    if (compareAndSet(Long.MIN_VALUE, z.f49203b)) {
                        this.f103298a.onNext(this.f103300c);
                        this.f103298a.onComplete();
                        return;
                    }
                    return;
                }
            } while (!compareAndSet(j11, io.reactivex.internal.util.d.c(j11, j10)));
            this.f103299b.request(j10);
        }
    }
}