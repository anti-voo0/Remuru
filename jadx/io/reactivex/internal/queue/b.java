package io.reactivex.internal.queue;

import io.reactivex.internal.util.t;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;
import pb.g;
import rb.n;

/* JADX INFO: compiled from: SpscArrayQueue.java */
/* JADX INFO: loaded from: classes7.dex */
public final class b<E> extends AtomicReferenceArray<E> implements n<E> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f103043f = -1296597691183856449L;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Integer f103044g = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f103045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final AtomicLong f103046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    long f103047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final AtomicLong f103048d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f103049e;

    public b(int i10) {
        super(t.b(i10));
        this.f103045a = length() - 1;
        this.f103046b = new AtomicLong();
        this.f103048d = new AtomicLong();
        this.f103049e = Math.min(i10 / 4, f103044g.intValue());
    }

    int a(long j10) {
        return ((int) j10) & this.f103045a;
    }

    int b(long j10, int i10) {
        return ((int) j10) & i10;
    }

    @Override // rb.o
    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    E d(int i10) {
        return get(i10);
    }

    @Override // rb.o
    public boolean f(E e10, E e11) {
        return offer(e10) && offer(e11);
    }

    void g(long j10) {
        this.f103048d.lazySet(j10);
    }

    void h(int i10, E e10) {
        lazySet(i10, e10);
    }

    @Override // rb.o
    public boolean isEmpty() {
        return this.f103046b.get() == this.f103048d.get();
    }

    void k(long j10) {
        this.f103046b.lazySet(j10);
    }

    @Override // rb.o
    public boolean offer(E e10) {
        if (e10 == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        int i10 = this.f103045a;
        long j10 = this.f103046b.get();
        int i11 = ((int) j10) & i10;
        if (j10 >= this.f103047c) {
            long j11 = ((long) this.f103049e) + j10;
            if (get(i10 & ((int) j11)) == null) {
                this.f103047c = j11;
            } else if (get(i11) != null) {
                return false;
            }
        }
        lazySet(i11, e10);
        k(j10 + 1);
        return true;
    }

    @Override // rb.n, rb.o
    @g
    public E poll() {
        long j10 = this.f103048d.get();
        int i10 = ((int) j10) & this.f103045a;
        E e10 = get(i10);
        if (e10 == null) {
            return null;
        }
        g(j10 + 1);
        lazySet(i10, null);
        return e10;
    }
}