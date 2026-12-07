package androidx.camera.lifecycle;

import androidx.annotation.b0;
import androidx.annotation.q0;
import androidx.camera.core.impl.x2;
import androidx.camera.core.internal.CameraUseCaseAdapter;
import androidx.camera.core.r;
import androidx.camera.core.t3;
import androidx.camera.core.v3;
import androidx.core.util.t;
import androidx.lifecycle.d0;
import androidx.lifecycle.d1;
import androidx.lifecycle.n0;
import androidx.lifecycle.o0;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: LifecycleCameraRepository.java */
/* JADX INFO: loaded from: classes.dex */
final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f5814a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @b0("mLock")
    private final Map<a, c> f5815b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @b0("mLock")
    private final Map<b, Set<a>> f5816c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @b0("mLock")
    private final ArrayDeque<o0> f5817d = new ArrayDeque<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @q0
    @b0("mLock")
    o.a f5818e;

    /* JADX INFO: compiled from: LifecycleCameraRepository.java */
    @r5.c
    static abstract class a {
        a() {
        }

        static a a(@androidx.annotation.o0 o0 o0Var, @androidx.annotation.o0 CameraUseCaseAdapter.a aVar) {
            return new androidx.camera.lifecycle.a(o0Var, aVar);
        }

        @androidx.annotation.o0
        public abstract CameraUseCaseAdapter.a b();

        @androidx.annotation.o0
        public abstract o0 c();
    }

    /* JADX INFO: compiled from: LifecycleCameraRepository.java */
    private static class b implements n0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e f5819a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final o0 f5820b;

        b(o0 o0Var, e eVar) {
            this.f5820b = o0Var;
            this.f5819a = eVar;
        }

        o0 a() {
            return this.f5820b;
        }

        @d1(d0.a.ON_DESTROY)
        public void onDestroy(o0 o0Var) {
            this.f5819a.n(o0Var);
        }

        @d1(d0.a.ON_START)
        public void onStart(o0 o0Var) {
            this.f5819a.i(o0Var);
        }

        @d1(d0.a.ON_STOP)
        public void onStop(o0 o0Var) {
            this.f5819a.j(o0Var);
        }
    }

    e() {
    }

    private b e(o0 o0Var) {
        synchronized (this.f5814a) {
            try {
                for (b bVar : this.f5816c.keySet()) {
                    if (o0Var.equals(bVar.a())) {
                        return bVar;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean g(o0 o0Var) {
        synchronized (this.f5814a) {
            try {
                b bVarE = e(o0Var);
                if (bVarE == null) {
                    return false;
                }
                Iterator<a> it = this.f5816c.get(bVarE).iterator();
                while (it.hasNext()) {
                    c cVar = this.f5815b.get(it.next());
                    cVar.getClass();
                    if (!cVar.v().isEmpty()) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void h(c cVar) {
        synchronized (this.f5814a) {
            try {
                o0 o0VarT = cVar.t();
                androidx.camera.lifecycle.a aVar = new androidx.camera.lifecycle.a(o0VarT, CameraUseCaseAdapter.E((x2) cVar.b(), (x2) cVar.u()));
                b bVarE = e(o0VarT);
                Set<a> hashSet = bVarE != null ? this.f5816c.get(bVarE) : new HashSet<>();
                hashSet.add(aVar);
                this.f5815b.put(aVar, cVar);
                if (bVarE == null) {
                    b bVar = new b(o0VarT, this);
                    this.f5816c.put(bVar, hashSet);
                    o0VarT.getLifecycle().c(bVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void k(o0 o0Var) {
        synchronized (this.f5814a) {
            try {
                b bVarE = e(o0Var);
                if (bVarE == null) {
                    return;
                }
                Iterator<a> it = this.f5816c.get(bVarE).iterator();
                while (it.hasNext()) {
                    c cVar = this.f5815b.get(it.next());
                    cVar.getClass();
                    cVar.z();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void o(o0 o0Var) {
        synchronized (this.f5814a) {
            try {
                Iterator<a> it = this.f5816c.get(e(o0Var)).iterator();
                while (it.hasNext()) {
                    c cVar = this.f5815b.get(it.next());
                    cVar.getClass();
                    if (!cVar.v().isEmpty()) {
                        cVar.C();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void a(@androidx.annotation.o0 c cVar, @q0 v3 v3Var, @androidx.annotation.o0 List<r> list, @androidx.annotation.o0 Collection<t3> collection, @q0 o.a aVar) {
        synchronized (this.f5814a) {
            try {
                t.a(!collection.isEmpty());
                this.f5818e = aVar;
                o0 o0VarT = cVar.t();
                b bVarE = e(o0VarT);
                if (bVarE == null) {
                    return;
                }
                Set<a> set = this.f5816c.get(bVarE);
                o.a aVar2 = this.f5818e;
                if (aVar2 == null || aVar2.e() != 2) {
                    Iterator<a> it = set.iterator();
                    while (it.hasNext()) {
                        c cVar2 = this.f5815b.get(it.next());
                        cVar2.getClass();
                        if (!cVar2.equals(cVar) && !cVar2.v().isEmpty()) {
                            throw new IllegalArgumentException("Multiple LifecycleCameras with use cases are registered to the same LifecycleOwner.");
                        }
                    }
                }
                try {
                    cVar.q().g0(v3Var);
                    cVar.q().e0(list);
                    cVar.e(collection);
                    if (o0VarT.getLifecycle().d().c(d0.b.STARTED)) {
                        i(o0VarT);
                    }
                } catch (CameraUseCaseAdapter.CameraException e10) {
                    throw new IllegalArgumentException(e10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void b() {
        synchronized (this.f5814a) {
            try {
                Iterator it = new HashSet(this.f5816c.keySet()).iterator();
                while (it.hasNext()) {
                    n(((b) it.next()).a());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    c c(@androidx.annotation.o0 o0 o0Var, @androidx.annotation.o0 CameraUseCaseAdapter cameraUseCaseAdapter) {
        synchronized (this.f5814a) {
            try {
                t.b(this.f5815b.get(new androidx.camera.lifecycle.a(o0Var, cameraUseCaseAdapter.G())) == null, "LifecycleCamera already exists for the given LifecycleOwner and set of cameras");
                c cVar = new c(o0Var, cameraUseCaseAdapter);
                if (((ArrayList) cameraUseCaseAdapter.N()).isEmpty()) {
                    cVar.z();
                }
                if (o0Var.getLifecycle().d() == d0.b.DESTROYED) {
                    return cVar;
                }
                h(cVar);
                return cVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @q0
    c d(o0 o0Var, @androidx.annotation.o0 CameraUseCaseAdapter.a aVar) {
        c cVar;
        synchronized (this.f5814a) {
            cVar = this.f5815b.get(new androidx.camera.lifecycle.a(o0Var, aVar));
        }
        return cVar;
    }

    Collection<c> f() {
        Collection<c> collectionUnmodifiableCollection;
        synchronized (this.f5814a) {
            collectionUnmodifiableCollection = Collections.unmodifiableCollection(this.f5815b.values());
        }
        return collectionUnmodifiableCollection;
    }

    void i(o0 o0Var) {
        synchronized (this.f5814a) {
            try {
                if (g(o0Var)) {
                    if (this.f5817d.isEmpty()) {
                        this.f5817d.push(o0Var);
                    } else {
                        o.a aVar = this.f5818e;
                        if (aVar == null || aVar.e() != 2) {
                            o0 o0VarPeek = this.f5817d.peek();
                            if (!o0Var.equals(o0VarPeek)) {
                                k(o0VarPeek);
                                this.f5817d.remove(o0Var);
                                this.f5817d.push(o0Var);
                            }
                        }
                    }
                    o(o0Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void j(o0 o0Var) {
        synchronized (this.f5814a) {
            try {
                this.f5817d.remove(o0Var);
                k(o0Var);
                if (!this.f5817d.isEmpty()) {
                    o(this.f5817d.peek());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void l(@androidx.annotation.o0 Collection<t3> collection) {
        synchronized (this.f5814a) {
            try {
                Iterator<a> it = this.f5815b.keySet().iterator();
                while (it.hasNext()) {
                    c cVar = this.f5815b.get(it.next());
                    boolean zIsEmpty = cVar.v().isEmpty();
                    cVar.A(collection);
                    if (!zIsEmpty && cVar.v().isEmpty()) {
                        j(cVar.t());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void m() {
        synchronized (this.f5814a) {
            try {
                Iterator<a> it = this.f5815b.keySet().iterator();
                while (it.hasNext()) {
                    c cVar = this.f5815b.get(it.next());
                    cVar.B();
                    j(cVar.t());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void n(o0 o0Var) {
        synchronized (this.f5814a) {
            try {
                b bVarE = e(o0Var);
                if (bVarE == null) {
                    return;
                }
                j(o0Var);
                Iterator<a> it = this.f5816c.get(bVarE).iterator();
                while (it.hasNext()) {
                    this.f5815b.remove(it.next());
                }
                this.f5816c.remove(bVarE);
                bVarE.a().getLifecycle().g(bVarE);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}