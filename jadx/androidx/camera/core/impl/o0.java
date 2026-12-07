package androidx.camera.core.impl;

import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import androidx.concurrent.futures.d;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: CameraRepository.java */
/* JADX INFO: loaded from: classes.dex */
public final class o0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f4603f = "CameraRepository";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f4604a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.b0("mCamerasLock")
    private final Map<String, i0> f4605b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.b0("mCamerasLock")
    private final Set<i0> f4606c = new HashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.b0("mCamerasLock")
    private com.google.common.util.concurrent.t1<Void> f4607d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.b0("mCamerasLock")
    private d.a<Void> f4608e;

    public static void a(o0 o0Var, i0 i0Var) {
        synchronized (o0Var.f4604a) {
            try {
                o0Var.f4606c.remove(i0Var);
                if (o0Var.f4606c.isEmpty()) {
                    o0Var.f4608e.getClass();
                    o0Var.f4608e.c(null);
                    o0Var.f4608e = null;
                    o0Var.f4607d = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ Object b(o0 o0Var, d.a aVar) {
        synchronized (o0Var.f4604a) {
            o0Var.f4608e = aVar;
        }
        return "CameraRepository-deinit";
    }

    @androidx.annotation.o0
    public com.google.common.util.concurrent.t1<Void> c() {
        synchronized (this.f4604a) {
            try {
                if (this.f4605b.isEmpty()) {
                    com.google.common.util.concurrent.t1<Void> t1VarP = this.f4607d;
                    if (t1VarP == null) {
                        t1VarP = androidx.camera.core.impl.utils.futures.n.p(null);
                    }
                    return t1VarP;
                }
                com.google.common.util.concurrent.t1<Void> t1VarA = this.f4607d;
                if (t1VarA == null) {
                    t1VarA = androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.core.impl.m0
                        @Override // androidx.concurrent.futures.d.c
                        public final Object a(d.a aVar) {
                            o0.b(this.f4587a, aVar);
                            return "CameraRepository-deinit";
                        }
                    });
                    this.f4607d = t1VarA;
                }
                this.f4606c.addAll(this.f4605b.values());
                for (final i0 i0Var : this.f4605b.values()) {
                    i0Var.release().addListener(new Runnable() { // from class: androidx.camera.core.impl.n0
                        @Override // java.lang.Runnable
                        public final void run() {
                            o0.a(this.f4590a, i0Var);
                        }
                    }, androidx.camera.core.impl.utils.executor.c.b());
                }
                this.f4605b.clear();
                return t1VarA;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @androidx.annotation.o0
    public i0 d(@androidx.annotation.o0 String str) {
        i0 i0Var;
        synchronized (this.f4604a) {
            try {
                i0Var = this.f4605b.get(str);
                if (i0Var == null) {
                    throw new IllegalArgumentException("Invalid camera: " + str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i0Var;
    }

    @androidx.annotation.o0
    Set<String> e() {
        LinkedHashSet linkedHashSet;
        synchronized (this.f4604a) {
            linkedHashSet = new LinkedHashSet(this.f4605b.keySet());
        }
        return linkedHashSet;
    }

    @androidx.annotation.o0
    public LinkedHashSet<i0> f() {
        LinkedHashSet<i0> linkedHashSet;
        synchronized (this.f4604a) {
            linkedHashSet = new LinkedHashSet<>(this.f4605b.values());
        }
        return linkedHashSet;
    }

    public void g(@androidx.annotation.o0 c0 c0Var) throws InitializationException {
        synchronized (this.f4604a) {
            try {
                for (String str : c0Var.c()) {
                    androidx.camera.core.j2.a("CameraRepository", "Added camera: " + str);
                    this.f4605b.put(str, c0Var.b(str));
                }
            } catch (CameraUnavailableException e10) {
                throw new InitializationException(e10);
            }
        }
    }
}