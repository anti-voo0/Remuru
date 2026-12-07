package com.bumptech.glide.load.engine;

import androidx.annotation.o0;
import androidx.core.util.s;
import com.bumptech.glide.util.pool.a;

/* JADX INFO: compiled from: LockedResource.java */
/* JADX INFO: loaded from: classes3.dex */
final class t<Z> implements u<Z>, a.f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final s.a<t<?>> f75453e = com.bumptech.glide.util.pool.a.e(20, new a());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.util.pool.c f75454a = com.bumptech.glide.util.pool.c.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private u<Z> f75455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f75456c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f75457d;

    /* JADX INFO: compiled from: LockedResource.java */
    class a implements a.d<t<?>> {
        a() {
        }

        @Override // com.bumptech.glide.util.pool.a.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<?> create() {
            return new t<>();
        }
    }

    t() {
    }

    private void b(u<Z> uVar) {
        this.f75457d = false;
        this.f75456c = true;
        this.f75455b = uVar;
    }

    @o0
    static <Z> t<Z> d(u<Z> uVar) {
        t<Z> tVar = (t) f75453e.a();
        com.bumptech.glide.util.k.e(tVar, "Argument must not be null");
        tVar.b(uVar);
        return tVar;
    }

    private void e() {
        this.f75455b = null;
        f75453e.b(this);
    }

    @Override // com.bumptech.glide.load.engine.u
    public synchronized void a() {
        this.f75454a.c();
        this.f75457d = true;
        if (!this.f75456c) {
            this.f75455b.a();
            e();
        }
    }

    @Override // com.bumptech.glide.load.engine.u
    @o0
    public Class<Z> c() {
        return this.f75455b.c();
    }

    @Override // com.bumptech.glide.util.pool.a.f
    @o0
    public com.bumptech.glide.util.pool.c f() {
        return this.f75454a;
    }

    synchronized void g() {
        this.f75454a.c();
        if (!this.f75456c) {
            throw new IllegalStateException("Already unlocked");
        }
        this.f75456c = false;
        if (this.f75457d) {
            a();
        }
    }

    @Override // com.bumptech.glide.load.engine.u
    @o0
    public Z get() {
        return this.f75455b.get();
    }

    @Override // com.bumptech.glide.load.engine.u
    public int m() {
        return this.f75455b.m();
    }
}