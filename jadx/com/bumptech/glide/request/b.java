package com.bumptech.glide.request;

import androidx.annotation.b0;
import androidx.annotation.q0;
import com.bumptech.glide.request.e;

/* JADX INFO: compiled from: ErrorRequestCoordinator.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements e, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f75981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    private final e f75982b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile d f75983c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile d f75984d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @b0("requestLock")
    private e.a f75985e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @b0("requestLock")
    private e.a f75986f;

    public b(Object obj, @q0 e eVar) {
        e.a aVar = e.a.CLEARED;
        this.f75985e = aVar;
        this.f75986f = aVar;
        this.f75981a = obj;
        this.f75982b = eVar;
    }

    @b0("requestLock")
    private boolean k(d dVar) {
        if (dVar.equals(this.f75983c)) {
            return true;
        }
        return this.f75985e == e.a.FAILED && dVar.equals(this.f75984d);
    }

    @b0("requestLock")
    private boolean l() {
        e eVar = this.f75982b;
        return eVar == null || eVar.j(this);
    }

    @b0("requestLock")
    private boolean m() {
        e eVar = this.f75982b;
        return eVar == null || eVar.d(this);
    }

    @b0("requestLock")
    private boolean n() {
        e eVar = this.f75982b;
        return eVar == null || eVar.e(this);
    }

    @Override // com.bumptech.glide.request.e, com.bumptech.glide.request.d
    public boolean a() {
        boolean z10;
        synchronized (this.f75981a) {
            try {
                z10 = this.f75983c.a() || this.f75984d.a();
            } finally {
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.d
    public boolean b() {
        boolean z10;
        synchronized (this.f75981a) {
            try {
                e.a aVar = this.f75985e;
                e.a aVar2 = e.a.SUCCESS;
                z10 = aVar == aVar2 || this.f75986f == aVar2;
            } finally {
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.e
    public void c(d dVar) {
        synchronized (this.f75981a) {
            try {
                if (dVar.equals(this.f75983c)) {
                    this.f75985e = e.a.SUCCESS;
                } else if (dVar.equals(this.f75984d)) {
                    this.f75986f = e.a.SUCCESS;
                }
                e eVar = this.f75982b;
                if (eVar != null) {
                    eVar.c(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.d
    public void clear() {
        synchronized (this.f75981a) {
            try {
                e.a aVar = e.a.CLEARED;
                this.f75985e = aVar;
                this.f75983c.clear();
                if (this.f75986f != aVar) {
                    this.f75986f = aVar;
                    this.f75984d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.e
    public boolean d(d dVar) {
        boolean z10;
        synchronized (this.f75981a) {
            try {
                z10 = m() && k(dVar);
            } finally {
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.e
    public boolean e(d dVar) {
        boolean z10;
        synchronized (this.f75981a) {
            try {
                z10 = n() && k(dVar);
            } finally {
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.d
    public boolean f() {
        boolean z10;
        synchronized (this.f75981a) {
            try {
                e.a aVar = this.f75985e;
                e.a aVar2 = e.a.CLEARED;
                z10 = aVar == aVar2 && this.f75986f == aVar2;
            } finally {
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.d
    public boolean g(d dVar) {
        if (dVar instanceof b) {
            b bVar = (b) dVar;
            if (this.f75983c.g(bVar.f75983c) && this.f75984d.g(bVar.f75984d)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.request.e
    public e getRoot() {
        e root;
        synchronized (this.f75981a) {
            try {
                e eVar = this.f75982b;
                root = eVar != null ? eVar.getRoot() : this;
            } catch (Throwable th) {
                throw th;
            }
        }
        return root;
    }

    @Override // com.bumptech.glide.request.e
    public void h(d dVar) {
        synchronized (this.f75981a) {
            try {
                if (dVar.equals(this.f75984d)) {
                    this.f75986f = e.a.FAILED;
                    e eVar = this.f75982b;
                    if (eVar != null) {
                        eVar.h(this);
                    }
                    return;
                }
                this.f75985e = e.a.FAILED;
                e.a aVar = this.f75986f;
                e.a aVar2 = e.a.RUNNING;
                if (aVar != aVar2) {
                    this.f75986f = aVar2;
                    this.f75984d.i();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.d
    public void i() {
        synchronized (this.f75981a) {
            try {
                e.a aVar = this.f75985e;
                e.a aVar2 = e.a.RUNNING;
                if (aVar != aVar2) {
                    this.f75985e = aVar2;
                    this.f75983c.i();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.d
    public boolean isRunning() {
        boolean z10;
        synchronized (this.f75981a) {
            try {
                e.a aVar = this.f75985e;
                e.a aVar2 = e.a.RUNNING;
                z10 = aVar == aVar2 || this.f75986f == aVar2;
            } finally {
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.e
    public boolean j(d dVar) {
        boolean z10;
        synchronized (this.f75981a) {
            try {
                z10 = l() && k(dVar);
            } finally {
            }
        }
        return z10;
    }

    public void o(d dVar, d dVar2) {
        this.f75983c = dVar;
        this.f75984d = dVar2;
    }

    @Override // com.bumptech.glide.request.d
    public void pause() {
        synchronized (this.f75981a) {
            try {
                e.a aVar = this.f75985e;
                e.a aVar2 = e.a.RUNNING;
                if (aVar == aVar2) {
                    this.f75985e = e.a.PAUSED;
                    this.f75983c.pause();
                }
                if (this.f75986f == aVar2) {
                    this.f75986f = e.a.PAUSED;
                    this.f75984d.pause();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}