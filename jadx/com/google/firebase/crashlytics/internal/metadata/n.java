package com.google.firebase.crashlytics.internal.metadata;

import androidx.annotation.m1;
import androidx.annotation.q0;
import androidx.compose.animation.core.a2;
import com.google.firebase.crashlytics.internal.common.p;
import com.google.firebase.crashlytics.internal.metadata.n;
import com.google.firebase.crashlytics.internal.model.g0;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: UserMetadata.java */
/* JADX INFO: loaded from: classes5.dex */
public class n {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f88734h = "user-data";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f88735i = "keys";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f88736j = "internal-keys";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f88737k = "rollouts-state";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @m1
    public static final int f88738l = 64;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @m1
    public static final int f88739m = 1024;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @m1
    public static final int f88740n = 8192;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @m1
    public static final int f88741o = 128;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f88742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f88743b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f88744c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f88745d = new a(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f88746e = new a(true);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final j f88747f = new j(128);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicMarkableReference<String> f88748g = new AtomicMarkableReference<>(null, false);

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: UserMetadata.java */
    class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicMarkableReference<d> f88749a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AtomicReference<Callable<Void>> f88750b = new AtomicReference<>(null);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f88751c;

        public a(boolean z10) {
            this.f88751c = z10;
            this.f88749a = new AtomicMarkableReference<>(new d(64, z10 ? 8192 : 1024), false);
        }

        public static /* synthetic */ Void a(a aVar) {
            aVar.f88750b.set(null);
            aVar.d();
            return null;
        }

        private void c() {
            Callable callable = new Callable() { // from class: com.google.firebase.crashlytics.internal.metadata.m
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    n.a.a(this.f88733a);
                    return null;
                }
            };
            if (a2.a(this.f88750b, null, callable)) {
                n.this.f88743b.h(callable);
            }
        }

        private void d() {
            Map<String, String> mapA;
            synchronized (this) {
                try {
                    if (this.f88749a.isMarked()) {
                        mapA = this.f88749a.getReference().a();
                        AtomicMarkableReference<d> atomicMarkableReference = this.f88749a;
                        atomicMarkableReference.set(atomicMarkableReference.getReference(), false);
                    } else {
                        mapA = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (mapA != null) {
                n.this.f88742a.r(n.this.f88744c, mapA, this.f88751c);
            }
        }

        public Map<String, String> b() {
            return this.f88749a.getReference().a();
        }

        public boolean e(String str, String str2) {
            synchronized (this) {
                try {
                    if (!this.f88749a.getReference().d(str, str2)) {
                        return false;
                    }
                    AtomicMarkableReference<d> atomicMarkableReference = this.f88749a;
                    atomicMarkableReference.set(atomicMarkableReference.getReference(), true);
                    c();
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void f(Map<String, String> map) {
            synchronized (this) {
                this.f88749a.getReference().e(map);
                AtomicMarkableReference<d> atomicMarkableReference = this.f88749a;
                atomicMarkableReference.set(atomicMarkableReference.getReference(), true);
            }
            c();
        }
    }

    public n(String str, com.google.firebase.crashlytics.internal.persistence.g gVar, p pVar) {
        this.f88744c = str;
        this.f88742a = new f(gVar);
        this.f88743b = pVar;
    }

    public static /* synthetic */ Object a(n nVar, List list) {
        nVar.f88742a.s(nVar.f88744c, list);
        return null;
    }

    public static /* synthetic */ Object b(n nVar) {
        nVar.l();
        return null;
    }

    public static n j(String str, com.google.firebase.crashlytics.internal.persistence.g gVar, p pVar) {
        f fVar = new f(gVar);
        n nVar = new n(str, gVar, pVar);
        nVar.f88745d.f88749a.getReference().e(fVar.j(str, false));
        nVar.f88746e.f88749a.getReference().e(fVar.j(str, true));
        nVar.f88748g.set(fVar.l(str), false);
        nVar.f88747f.c(fVar.k(str));
        return nVar;
    }

    @q0
    public static String k(String str, com.google.firebase.crashlytics.internal.persistence.g gVar) {
        return new f(gVar).l(str);
    }

    private void l() {
        boolean z10;
        String strI;
        synchronized (this.f88748g) {
            try {
                z10 = false;
                if (this.f88748g.isMarked()) {
                    strI = i();
                    this.f88748g.set(strI, false);
                    z10 = true;
                } else {
                    strI = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            this.f88742a.t(this.f88744c, strI);
        }
    }

    public Map<String, String> f() {
        return this.f88745d.b();
    }

    public Map<String, String> g() {
        return this.f88746e.b();
    }

    public List<g0.f.d.e> h() {
        return this.f88747f.a();
    }

    @q0
    public String i() {
        return this.f88748g.getReference();
    }

    public boolean m(String str, String str2) {
        return this.f88745d.e(str, str2);
    }

    public void n(Map<String, String> map) {
        this.f88745d.f(map);
    }

    public boolean o(String str, String str2) {
        return this.f88746e.e(str, str2);
    }

    public void p(String str) {
        synchronized (this.f88744c) {
            try {
                this.f88744c = str;
                Map<String, String> mapB = this.f88745d.b();
                List<i> listB = this.f88747f.b();
                if (i() != null) {
                    this.f88742a.t(str, i());
                }
                if (!mapB.isEmpty()) {
                    this.f88742a.q(str, mapB);
                }
                if (!listB.isEmpty()) {
                    this.f88742a.s(str, listB);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void q(String str) {
        String strC = d.c(str, 1024);
        synchronized (this.f88748g) {
            try {
                if (com.google.firebase.crashlytics.internal.common.k.A(strC, this.f88748g.getReference())) {
                    return;
                }
                this.f88748g.set(strC, true);
                this.f88743b.h(new Callable() { // from class: com.google.firebase.crashlytics.internal.metadata.l
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        n.b(this.f88732a);
                        return null;
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @y5.a
    public boolean r(List<i> list) {
        synchronized (this.f88747f) {
            try {
                if (!this.f88747f.c(list)) {
                    return false;
                }
                final List<i> listB = this.f88747f.b();
                this.f88743b.h(new Callable() { // from class: com.google.firebase.crashlytics.internal.metadata.k
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        n.a(this.f88730a, listB);
                        return null;
                    }
                });
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}