package com.bumptech.glide.request;

import androidx.annotation.b0;
import androidx.annotation.q0;
import com.bumptech.glide.request.e;

/* JADX INFO: compiled from: ThumbnailRequestCoordinator.java */
/* JADX INFO: loaded from: classes3.dex */
public class k implements e, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    private final e f76026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f76027b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile d f76028c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile d f76029d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @b0("requestLock")
    private e.a f76030e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @b0("requestLock")
    private e.a f76031f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @b0("requestLock")
    private boolean f76032g;

    public k(Object obj, @q0 e eVar) {
        e.a aVar = e.a.CLEARED;
        this.f76030e = aVar;
        this.f76031f = aVar;
        this.f76027b = obj;
        this.f76026a = eVar;
    }

    @b0("requestLock")
    private boolean k() {
        e eVar = this.f76026a;
        return eVar == null || eVar.j(this);
    }

    @b0("requestLock")
    private boolean l() {
        e eVar = this.f76026a;
        return eVar == null || eVar.d(this);
    }

    @b0("requestLock")
    private boolean m() {
        e eVar = this.f76026a;
        return eVar == null || eVar.e(this);
    }

    @Override // com.bumptech.glide.request.e, com.bumptech.glide.request.d
    public boolean a() {
        boolean z10;
        synchronized (this.f76027b) {
            try {
                z10 = this.f76029d.a() || this.f76028c.a();
            } finally {
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.d
    public boolean b() {
        boolean z10;
        synchronized (this.f76027b) {
            z10 = this.f76030e == e.a.SUCCESS;
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.e
    public void c(d dVar) {
        synchronized (this.f76027b) {
            try {
                if (dVar.equals(this.f76029d)) {
                    this.f76031f = e.a.SUCCESS;
                    return;
                }
                this.f76030e = e.a.SUCCESS;
                e eVar = this.f76026a;
                if (eVar != null) {
                    eVar.c(this);
                }
                if (!this.f76031f.a()) {
                    this.f76029d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.d
    public void clear() {
        synchronized (this.f76027b) {
            this.f76032g = false;
            e.a aVar = e.a.CLEARED;
            this.f76030e = aVar;
            this.f76031f = aVar;
            this.f76029d.clear();
            this.f76028c.clear();
        }
    }

    @Override // com.bumptech.glide.request.e
    public boolean d(d dVar) {
        boolean z10;
        synchronized (this.f76027b) {
            try {
                z10 = l() && dVar.equals(this.f76028c) && !a();
            } finally {
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.e
    public boolean e(d dVar) {
        boolean z10;
        synchronized (this.f76027b) {
            try {
                z10 = m() && (dVar.equals(this.f76028c) || this.f76030e != e.a.SUCCESS);
            } finally {
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.d
    public boolean f() {
        boolean z10;
        synchronized (this.f76027b) {
            z10 = this.f76030e == e.a.CLEARED;
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.d
    public boolean g(d dVar) {
        if (dVar instanceof k) {
            k kVar = (k) dVar;
            if (this.f76028c != null ? this.f76028c.g(kVar.f76028c) : kVar.f76028c == null) {
                if (this.f76029d == null) {
                    if (kVar.f76029d == null) {
                        return true;
                    }
                } else if (this.f76029d.g(kVar.f76029d)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.request.e
    public e getRoot() {
        e root;
        synchronized (this.f76027b) {
            try {
                e eVar = this.f76026a;
                root = eVar != null ? eVar.getRoot() : this;
            } catch (Throwable th) {
                throw th;
            }
        }
        return root;
    }

    @Override // com.bumptech.glide.request.e
    public void h(d dVar) {
        synchronized (this.f76027b) {
            try {
                if (!dVar.equals(this.f76028c)) {
                    this.f76031f = e.a.FAILED;
                    return;
                }
                this.f76030e = e.a.FAILED;
                e eVar = this.f76026a;
                if (eVar != null) {
                    eVar.h(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.d
    public void i() {
        synchronized (this.f76027b) {
            try {
                this.f76032g = true;
                try {
                    if (this.f76030e != e.a.SUCCESS) {
                        e.a aVar = this.f76031f;
                        e.a aVar2 = e.a.RUNNING;
                        if (aVar != aVar2) {
                            this.f76031f = aVar2;
                            this.f76029d.i();
                        }
                    }
                    if (this.f76032g) {
                        e.a aVar3 = this.f76030e;
                        e.a aVar4 = e.a.RUNNING;
                        if (aVar3 != aVar4) {
                            this.f76030e = aVar4;
                            this.f76028c.i();
                        }
                    }
                    this.f76032g = false;
                } catch (Throwable th) {
                    this.f76032g = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.bumptech.glide.request.d
    public boolean isRunning() {
        boolean z10;
        synchronized (this.f76027b) {
            z10 = this.f76030e == e.a.RUNNING;
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.e
    public boolean j(d dVar) {
        boolean z10;
        synchronized (this.f76027b) {
            try {
                z10 = k() && dVar.equals(this.f76028c) && this.f76030e != e.a.PAUSED;
            } finally {
            }
        }
        return z10;
    }

    public void n(d dVar, d dVar2) {
        this.f76028c = dVar;
        this.f76029d = dVar2;
    }

    @Override // com.bumptech.glide.request.d
    public void pause() {
        synchronized (this.f76027b) {
            try {
                if (!this.f76031f.a()) {
                    this.f76031f = e.a.PAUSED;
                    this.f76029d.pause();
                }
                if (!this.f76030e.a()) {
                    this.f76030e = e.a.PAUSED;
                    this.f76028c.pause();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}