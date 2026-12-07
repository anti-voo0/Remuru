package androidx.camera.lifecycle;

import android.annotation.SuppressLint;
import androidx.annotation.b0;
import androidx.annotation.c1;
import androidx.annotation.m1;
import androidx.annotation.q0;
import androidx.camera.core.CameraControl;
import androidx.camera.core.impl.x;
import androidx.camera.core.internal.CameraUseCaseAdapter;
import androidx.camera.core.p;
import androidx.camera.core.t3;
import androidx.camera.core.v;
import androidx.lifecycle.d0;
import androidx.lifecycle.d1;
import androidx.lifecycle.n0;
import androidx.lifecycle.o0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: LifecycleCamera.java */
/* JADX INFO: loaded from: classes.dex */
@c1({c1.a.LIBRARY_GROUP})
@SuppressLint({"UsesNonDefaultVisibleForTesting"})
@m1(otherwise = 3)
public final class c implements n0, p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @b0("mLock")
    private final o0 f5809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CameraUseCaseAdapter f5810c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f5808a = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @b0("mLock")
    private volatile boolean f5811d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @b0("mLock")
    private boolean f5812e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @b0("mLock")
    private boolean f5813f = false;

    c(o0 o0Var, CameraUseCaseAdapter cameraUseCaseAdapter) {
        this.f5809b = o0Var;
        this.f5810c = cameraUseCaseAdapter;
        if (o0Var.getLifecycle().d().c(d0.b.STARTED)) {
            cameraUseCaseAdapter.t();
        } else {
            cameraUseCaseAdapter.D();
        }
        o0Var.getLifecycle().c(this);
    }

    void A(Collection<t3> collection) {
        synchronized (this.f5808a) {
            ArrayList arrayList = new ArrayList(collection);
            arrayList.retainAll(this.f5810c.N());
            this.f5810c.c0(arrayList);
        }
    }

    void B() {
        synchronized (this.f5808a) {
            CameraUseCaseAdapter cameraUseCaseAdapter = this.f5810c;
            cameraUseCaseAdapter.c0(cameraUseCaseAdapter.N());
        }
    }

    public void C() {
        synchronized (this.f5808a) {
            try {
                if (this.f5812e) {
                    this.f5812e = false;
                    if (this.f5809b.getLifecycle().d().c(d0.b.STARTED)) {
                        onStart(this.f5809b);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.p
    @androidx.annotation.o0
    public CameraControl a() {
        return this.f5810c.a();
    }

    @Override // androidx.camera.core.p
    @androidx.annotation.o0
    public v b() {
        return this.f5810c.b();
    }

    @Override // androidx.camera.core.p
    @androidx.annotation.o0
    public x d() {
        return this.f5810c.d();
    }

    void e(Collection<t3> collection) throws CameraUseCaseAdapter.CameraException {
        synchronized (this.f5808a) {
            this.f5810c.q(collection);
        }
    }

    @Override // androidx.camera.core.p
    public boolean g(boolean z10, @androidx.annotation.o0 t3... t3VarArr) {
        return this.f5810c.g(z10, t3VarArr);
    }

    @d1(d0.a.ON_DESTROY)
    public void onDestroy(@androidx.annotation.o0 o0 o0Var) {
        synchronized (this.f5808a) {
            CameraUseCaseAdapter cameraUseCaseAdapter = this.f5810c;
            cameraUseCaseAdapter.c0(cameraUseCaseAdapter.N());
        }
    }

    @d1(d0.a.ON_PAUSE)
    public void onPause(@androidx.annotation.o0 o0 o0Var) {
        this.f5810c.n(false);
    }

    @d1(d0.a.ON_RESUME)
    public void onResume(@androidx.annotation.o0 o0 o0Var) {
        this.f5810c.n(true);
    }

    @d1(d0.a.ON_START)
    public void onStart(@androidx.annotation.o0 o0 o0Var) {
        synchronized (this.f5808a) {
            try {
                if (!this.f5812e && !this.f5813f) {
                    this.f5810c.t();
                    this.f5811d = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @d1(d0.a.ON_STOP)
    public void onStop(@androidx.annotation.o0 o0 o0Var) {
        synchronized (this.f5808a) {
            try {
                if (!this.f5812e && !this.f5813f) {
                    this.f5810c.D();
                    this.f5811d = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @androidx.annotation.o0
    public CameraUseCaseAdapter q() {
        return this.f5810c;
    }

    @androidx.annotation.o0
    public o0 t() {
        o0 o0Var;
        synchronized (this.f5808a) {
            o0Var = this.f5809b;
        }
        return o0Var;
    }

    @q0
    v u() {
        return this.f5810c.K();
    }

    @androidx.annotation.o0
    public List<t3> v() {
        List<t3> listUnmodifiableList;
        synchronized (this.f5808a) {
            listUnmodifiableList = Collections.unmodifiableList(this.f5810c.N());
        }
        return listUnmodifiableList;
    }

    public boolean w() {
        boolean z10;
        synchronized (this.f5808a) {
            z10 = this.f5811d;
        }
        return z10;
    }

    public boolean x(@androidx.annotation.o0 t3 t3Var) {
        boolean zContains;
        synchronized (this.f5808a) {
            zContains = ((ArrayList) this.f5810c.N()).contains(t3Var);
        }
        return zContains;
    }

    void y() {
        synchronized (this.f5808a) {
            this.f5813f = true;
            this.f5811d = false;
            this.f5809b.getLifecycle().g(this);
        }
    }

    public void z() {
        synchronized (this.f5808a) {
            try {
                if (this.f5812e) {
                    return;
                }
                onStop(this.f5809b);
                this.f5812e = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}