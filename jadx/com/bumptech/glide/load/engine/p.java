package com.bumptech.glide.load.engine;

import androidx.annotation.o0;

/* JADX INFO: compiled from: EngineResource.java */
/* JADX INFO: loaded from: classes3.dex */
class p<Z> implements u<Z> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f75408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f75409b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final u<Z> f75410c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f75411d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.bumptech.glide.load.f f75412e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f75413f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f75414g;

    /* JADX INFO: compiled from: EngineResource.java */
    interface a {
        void c(com.bumptech.glide.load.f fVar, p<?> pVar);
    }

    p(u<Z> uVar, boolean z10, boolean z11, com.bumptech.glide.load.f fVar, a aVar) {
        com.bumptech.glide.util.k.e(uVar, "Argument must not be null");
        this.f75410c = uVar;
        this.f75408a = z10;
        this.f75409b = z11;
        this.f75412e = fVar;
        com.bumptech.glide.util.k.e(aVar, "Argument must not be null");
        this.f75411d = aVar;
    }

    @Override // com.bumptech.glide.load.engine.u
    public synchronized void a() {
        if (this.f75413f > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.f75414g) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.f75414g = true;
        if (this.f75409b) {
            this.f75410c.a();
        }
    }

    synchronized void b() {
        if (this.f75414g) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.f75413f++;
    }

    @Override // com.bumptech.glide.load.engine.u
    @o0
    public Class<Z> c() {
        return this.f75410c.c();
    }

    u<Z> d() {
        return this.f75410c;
    }

    boolean e() {
        return this.f75408a;
    }

    void f() {
        boolean z10;
        synchronized (this) {
            int i10 = this.f75413f;
            if (i10 <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z10 = true;
            int i11 = i10 - 1;
            this.f75413f = i11;
            if (i11 != 0) {
                z10 = false;
            }
        }
        if (z10) {
            this.f75411d.c(this.f75412e, this);
        }
    }

    @Override // com.bumptech.glide.load.engine.u
    @o0
    public Z get() {
        return this.f75410c.get();
    }

    @Override // com.bumptech.glide.load.engine.u
    public int m() {
        return this.f75410c.m();
    }

    public synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f75408a + ", listener=" + this.f75411d + ", key=" + this.f75412e + ", acquired=" + this.f75413f + ", isRecycled=" + this.f75414g + ", resource=" + this.f75410c + '}';
    }
}