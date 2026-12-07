package androidx.camera.core.impl;

import androidx.camera.core.impl.i0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import o.a;

/* JADX INFO: compiled from: CameraStateRegistry.java */
/* JADX INFO: loaded from: classes.dex */
public final class r0 implements a.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f4630g = "CameraStateRegistry";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f4631h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f4632i = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final StringBuilder f4633a = new StringBuilder();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f4634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.b0("mLock")
    private final o.a f4636d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.b0("mLock")
    private final Map<androidx.camera.core.p, a> f4637e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.b0("mLock")
    private int f4638f;

    /* JADX INFO: compiled from: CameraStateRegistry.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private i0.a f4639a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Executor f4640b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final b f4641c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final c f4642d;

        a(@androidx.annotation.q0 i0.a aVar, @androidx.annotation.o0 Executor executor, @androidx.annotation.o0 b bVar, @androidx.annotation.o0 c cVar) {
            this.f4639a = aVar;
            this.f4640b = executor;
            this.f4641c = bVar;
            this.f4642d = cVar;
        }

        i0.a a() {
            return this.f4639a;
        }

        void b() {
            try {
                Executor executor = this.f4640b;
                final b bVar = this.f4641c;
                Objects.requireNonNull(bVar);
                executor.execute(new Runnable() { // from class: androidx.camera.core.impl.q0
                    @Override // java.lang.Runnable
                    public final void run() {
                        bVar.a();
                    }
                });
            } catch (RejectedExecutionException e10) {
                androidx.camera.core.j2.d("CameraStateRegistry", "Unable to notify camera to configure.", e10);
            }
        }

        void c() {
            try {
                Executor executor = this.f4640b;
                final c cVar = this.f4642d;
                Objects.requireNonNull(cVar);
                executor.execute(new Runnable() { // from class: androidx.camera.core.impl.p0
                    @Override // java.lang.Runnable
                    public final void run() {
                        cVar.a();
                    }
                });
            } catch (RejectedExecutionException e10) {
                androidx.camera.core.j2.d("CameraStateRegistry", "Unable to notify camera to open.", e10);
            }
        }

        i0.a d(@androidx.annotation.q0 i0.a aVar) {
            i0.a aVar2 = this.f4639a;
            this.f4639a = aVar;
            return aVar2;
        }
    }

    /* JADX INFO: compiled from: CameraStateRegistry.java */
    public interface b {
        void a();
    }

    /* JADX INFO: compiled from: CameraStateRegistry.java */
    public interface c {
        void a();
    }

    public r0(@androidx.annotation.o0 o.a aVar, int i10) {
        Object obj = new Object();
        this.f4634b = obj;
        this.f4637e = new HashMap();
        this.f4635c = i10;
        synchronized (obj) {
            this.f4636d = aVar;
            this.f4638f = this.f4635c;
        }
    }

    @androidx.annotation.q0
    @androidx.annotation.b0("mLock")
    private a b(@androidx.annotation.o0 String str) {
        for (androidx.camera.core.p pVar : this.f4637e.keySet()) {
            if (str.equals(((h0) pVar.b()).h())) {
                return this.f4637e.get(pVar);
            }
        }
        return null;
    }

    private static boolean d(@androidx.annotation.q0 i0.a aVar) {
        return aVar != null && aVar.b();
    }

    @androidx.annotation.n1
    @androidx.annotation.b0("mLock")
    private void g() {
        if (androidx.camera.core.j2.h("CameraStateRegistry")) {
            this.f4633a.setLength(0);
            this.f4633a.append("Recalculating open cameras:\n");
            this.f4633a.append(String.format(Locale.US, "%-45s%-22s\n", "Camera", "State"));
            this.f4633a.append("-------------------------------------------------------------------\n");
        }
        int i10 = 0;
        for (Map.Entry<androidx.camera.core.p, a> entry : this.f4637e.entrySet()) {
            if (androidx.camera.core.j2.h("CameraStateRegistry")) {
                this.f4633a.append(String.format(Locale.US, "%-45s%-22s\n", entry.getKey().toString(), entry.getValue().a() != null ? entry.getValue().a().toString() : "UNKNOWN"));
            }
            if (d(entry.getValue().a())) {
                i10++;
            }
        }
        if (androidx.camera.core.j2.h("CameraStateRegistry")) {
            this.f4633a.append("-------------------------------------------------------------------\n");
            this.f4633a.append(String.format(Locale.US, "Open count: %d (Max allowed: %d)", Integer.valueOf(i10), Integer.valueOf(this.f4635c)));
            androidx.camera.core.j2.a("CameraStateRegistry", this.f4633a.toString());
        }
        this.f4638f = Math.max(this.f4635c - i10, 0);
    }

    private static void i(androidx.camera.core.p pVar, i0.a aVar) {
        if (androidx.tracing.b.i()) {
            androidx.tracing.b.k("CX:State[" + pVar + "]", aVar.ordinal());
        }
    }

    @androidx.annotation.q0
    @androidx.annotation.b0("mLock")
    private i0.a l(@androidx.annotation.o0 androidx.camera.core.p pVar) {
        a aVarRemove = this.f4637e.remove(pVar);
        if (aVarRemove == null) {
            return null;
        }
        g();
        return aVarRemove.a();
    }

    @androidx.annotation.q0
    @androidx.annotation.b0("mLock")
    private i0.a m(@androidx.annotation.o0 androidx.camera.core.p pVar, @androidx.annotation.o0 i0.a aVar) {
        a aVar2 = this.f4637e.get(pVar);
        androidx.core.util.t.m(aVar2, "Cannot update state of camera which has not yet been registered. Register with CameraStateRegistry.registerCamera()");
        i0.a aVarD = aVar2.d(aVar);
        i0.a aVar3 = i0.a.OPENING;
        if (aVar == aVar3) {
            androidx.core.util.t.o(d(aVar) || aVarD == aVar3, "Cannot mark camera as opening until camera was successful at calling CameraStateRegistry.tryOpenCamera()");
        }
        if (aVarD != aVar) {
            i(pVar, aVar);
            g();
        }
        return aVarD;
    }

    @Override // o.a.b
    public void a(int i10, int i11) {
        synchronized (this.f4634b) {
            boolean z10 = true;
            this.f4635c = i11 == 2 ? 2 : 1;
            boolean z11 = i10 != 2 && i11 == 2;
            if (i10 != 2 || i11 == 2) {
                z10 = false;
            }
            if (z11 || z10) {
                g();
            }
        }
    }

    public boolean c() {
        synchronized (this.f4634b) {
            try {
                Iterator<Map.Entry<androidx.camera.core.p, a>> it = this.f4637e.entrySet().iterator();
                while (it.hasNext()) {
                    if (it.next().getValue().a() == i0.a.CLOSING) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e(@androidx.annotation.o0 androidx.camera.core.p pVar, @androidx.annotation.o0 i0.a aVar) {
        f(pVar, aVar, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void f(@androidx.annotation.o0 androidx.camera.core.p pVar, @androidx.annotation.o0 i0.a aVar, boolean z10) {
        a aVarB;
        synchronized (this.f4634b) {
            try {
                int i10 = this.f4638f;
                if ((aVar == i0.a.RELEASED ? l(pVar) : m(pVar, aVar)) == aVar) {
                    return;
                }
                HashMap map = null;
                if (this.f4636d.e() == 2 && aVar == i0.a.CONFIGURED) {
                    String strD = this.f4636d.d(((h0) pVar.b()).h());
                    if (strD != null) {
                        aVarB = b(strD);
                    }
                } else {
                    aVarB = null;
                }
                if (i10 < 1 && this.f4638f > 0) {
                    map = new HashMap();
                    for (Map.Entry<androidx.camera.core.p, a> entry : this.f4637e.entrySet()) {
                        if (entry.getValue().a() == i0.a.PENDING_OPEN) {
                            map.put(entry.getKey(), entry.getValue());
                        }
                    }
                } else if (aVar == i0.a.PENDING_OPEN && this.f4638f > 0) {
                    map = new HashMap();
                    map.put(pVar, this.f4637e.get(pVar));
                }
                if (map != null && !z10) {
                    map.remove(pVar);
                }
                if (map != null) {
                    Iterator it = map.values().iterator();
                    while (it.hasNext()) {
                        ((a) it.next()).c();
                    }
                }
                if (aVarB != null) {
                    aVarB.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void h(@androidx.annotation.o0 androidx.camera.core.p pVar, @androidx.annotation.o0 Executor executor, @androidx.annotation.o0 b bVar, @androidx.annotation.o0 c cVar) {
        synchronized (this.f4634b) {
            androidx.core.util.t.o(!this.f4637e.containsKey(pVar), "Camera is already registered: " + pVar);
            this.f4637e.put(pVar, new a(null, executor, bVar, cVar));
        }
    }

    public boolean j(@androidx.annotation.o0 androidx.camera.core.p pVar) {
        boolean z10;
        synchronized (this.f4634b) {
            try {
                a aVar = this.f4637e.get(pVar);
                androidx.core.util.t.m(aVar, "Camera must first be registered with registerCamera()");
                z10 = false;
                if (androidx.camera.core.j2.h("CameraStateRegistry")) {
                    this.f4633a.setLength(0);
                    this.f4633a.append(String.format(Locale.US, "tryOpenCamera(%s) [Available Cameras: %d, Already Open: %b (Previous state: %s)]", pVar, Integer.valueOf(this.f4638f), Boolean.valueOf(d(aVar.a())), aVar.a()));
                }
                if (this.f4638f > 0 || d(aVar.a())) {
                    i0.a aVar2 = i0.a.OPENING;
                    aVar.d(aVar2);
                    i(pVar, aVar2);
                    z10 = true;
                }
                if (androidx.camera.core.j2.h("CameraStateRegistry")) {
                    this.f4633a.append(String.format(Locale.US, " --> %s", z10 ? "SUCCESS" : "FAIL"));
                    androidx.camera.core.j2.a("CameraStateRegistry", this.f4633a.toString());
                }
                if (z10) {
                    g();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    public boolean k(@androidx.annotation.o0 String str, @androidx.annotation.q0 String str2) {
        synchronized (this.f4634b) {
            try {
                boolean z10 = true;
                if (this.f4636d.e() != 2) {
                    return true;
                }
                a aVarB = b(str);
                i0.a aVarA = aVarB != null ? aVarB.a() : null;
                a aVarB2 = str2 != null ? b(str2) : null;
                i0.a aVarA2 = aVarB2 != null ? aVarB2.a() : null;
                i0.a aVar = i0.a.OPEN;
                boolean z11 = aVar.equals(aVarA) || i0.a.CONFIGURED.equals(aVarA);
                boolean z12 = aVar.equals(aVarA2) || i0.a.CONFIGURED.equals(aVarA2);
                if (!z11 || !z12) {
                    z10 = false;
                }
                return z10;
            } finally {
            }
        }
    }
}