package androidx.camera.core.processing.concurrent;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import androidx.annotation.m1;
import androidx.annotation.n1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.camera.core.ProcessingException;
import androidx.camera.core.g3;
import androidx.camera.core.i2;
import androidx.camera.core.j2;
import androidx.camera.core.m0;
import androidx.camera.core.processing.c0;
import androidx.camera.core.processing.r0;
import androidx.camera.core.processing.util.f;
import androidx.camera.core.r3;
import androidx.concurrent.futures.d;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: DualSurfaceProcessor.java */
/* JADX INFO: loaded from: classes.dex */
public class n implements r0, SurfaceTexture.OnFrameAvailableListener {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f5251k = "DualSurfaceProcessor";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f5252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @m1
    final HandlerThread f5253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f5254c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @m1
    final Handler f5255d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f5256e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f5257f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicBoolean f5258g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Map<g3, Surface> f5259h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @q0
    private SurfaceTexture f5260i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @q0
    private SurfaceTexture f5261j;

    /* JADX INFO: compiled from: DualSurfaceProcessor.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static Function3<m0, i2, i2, r0> f5262a = new m();

        private a() {
        }

        @o0
        public static r0 a(@o0 m0 m0Var, @o0 i2 i2Var, @o0 i2 i2Var2) {
            return f5262a.r(m0Var, i2Var, i2Var2);
        }

        @m1
        public static void b(@o0 Function3<m0, i2, i2, r0> function3) {
            f5262a = function3;
        }
    }

    n(@o0 m0 m0Var, @o0 i2 i2Var, @o0 i2 i2Var2) {
        this(m0Var, Collections.EMPTY_MAP, i2Var, i2Var2);
    }

    public static /* synthetic */ void d(n nVar, Runnable runnable, Runnable runnable2) {
        if (nVar.f5257f) {
            runnable.run();
        } else {
            runnable2.run();
        }
    }

    public static /* synthetic */ void e() {
    }

    public static /* synthetic */ void f(n nVar, SurfaceTexture surfaceTexture, Surface surface, r3.g gVar) {
        nVar.getClass();
        surfaceTexture.setOnFrameAvailableListener(null);
        surfaceTexture.release();
        surface.release();
        nVar.f5256e--;
        nVar.m();
    }

    public static /* synthetic */ void g(n nVar) {
        nVar.f5257f = true;
        nVar.m();
    }

    public static /* synthetic */ void h(n nVar, g3 g3Var, g3.b bVar) {
        nVar.getClass();
        g3Var.close();
        Surface surfaceRemove = nVar.f5259h.remove(g3Var);
        if (surfaceRemove != null) {
            nVar.f5252a.s(surfaceRemove);
        }
    }

    public static /* synthetic */ void i(final n nVar, final g3 g3Var) {
        Surface surfaceV3 = g3Var.V3(nVar.f5254c, new androidx.core.util.e() { // from class: androidx.camera.core.processing.concurrent.j
            @Override // androidx.core.util.e
            public final void accept(Object obj) {
                n.h(this.f5243a, g3Var, (g3.b) obj);
            }
        });
        nVar.f5252a.k(surfaceV3);
        nVar.f5259h.put(g3Var, surfaceV3);
    }

    public static /* synthetic */ void j(final n nVar, r3 r3Var) {
        nVar.f5256e++;
        final SurfaceTexture surfaceTexture = new SurfaceTexture(nVar.f5252a.u(r3Var.s()));
        surfaceTexture.setDefaultBufferSize(r3Var.p().getWidth(), r3Var.p().getHeight());
        final Surface surface = new Surface(surfaceTexture);
        r3Var.u(surface, nVar.f5254c, new androidx.core.util.e() { // from class: androidx.camera.core.processing.concurrent.l
            @Override // androidx.core.util.e
            public final void accept(Object obj) {
                n.f(this.f5248a, surfaceTexture, surface, (r3.g) obj);
            }
        });
        if (r3Var.s()) {
            nVar.f5260i = surfaceTexture;
        } else {
            nVar.f5261j = surfaceTexture;
            surfaceTexture.setOnFrameAvailableListener(nVar, nVar.f5255d);
        }
    }

    public static /* synthetic */ void k(n nVar, m0 m0Var, Map map, d.a aVar) {
        nVar.getClass();
        try {
            nVar.f5252a.i(m0Var, map);
            aVar.c(null);
        } catch (RuntimeException e10) {
            aVar.f(e10);
        }
    }

    public static /* synthetic */ Object l(final n nVar, final m0 m0Var, final Map map, final d.a aVar) {
        nVar.getClass();
        nVar.n(new Runnable() { // from class: androidx.camera.core.processing.concurrent.h
            @Override // java.lang.Runnable
            public final void run() {
                n.k(this.f5237a, m0Var, map, aVar);
            }
        });
        return "Init GlRenderer";
    }

    @n1
    private void m() {
        if (this.f5257f && this.f5256e == 0) {
            Iterator<g3> it = this.f5259h.keySet().iterator();
            while (it.hasNext()) {
                it.next().close();
            }
            this.f5259h.clear();
            this.f5252a.l();
            this.f5253b.quit();
        }
    }

    private void n(@o0 Runnable runnable) {
        o(runnable, new androidx.camera.camera2.internal.p());
    }

    private void o(@o0 final Runnable runnable, @o0 final Runnable runnable2) {
        try {
            this.f5254c.execute(new Runnable() { // from class: androidx.camera.core.processing.concurrent.k
                @Override // java.lang.Runnable
                public final void run() {
                    n.d(this.f5245a, runnable2, runnable);
                }
            });
        } catch (RejectedExecutionException e10) {
            j2.r("DualSurfaceProcessor", "Unable to executor runnable", e10);
            runnable2.run();
        }
    }

    private void p(@o0 final m0 m0Var, @o0 final Map<f.e, c0> map) {
        try {
            androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.core.processing.concurrent.g
                @Override // androidx.concurrent.futures.d.c
                public final Object a(d.a aVar) {
                    n.l(this.f5234a, m0Var, map, aVar);
                    return "Init GlRenderer";
                }
            }).get();
        } catch (InterruptedException | ExecutionException e10) {
            e = e10;
            if (e instanceof ExecutionException) {
                e = e.getCause();
            }
            if (!(e instanceof RuntimeException)) {
                throw new IllegalStateException("Failed to create DefaultSurfaceProcessor", e);
            }
            throw ((RuntimeException) e);
        }
    }

    private static /* synthetic */ void q() {
    }

    @Override // androidx.camera.core.h3
    public void b(@o0 final r3 r3Var) throws ProcessingException {
        if (this.f5258g.get()) {
            r3Var.x();
            return;
        }
        Runnable runnable = new Runnable() { // from class: androidx.camera.core.processing.concurrent.f
            @Override // java.lang.Runnable
            public final void run() {
                n.j(this.f5232a, r3Var);
            }
        };
        Objects.requireNonNull(r3Var);
        o(runnable, new androidx.camera.core.processing.e(r3Var));
    }

    @Override // androidx.camera.core.h3
    public void c(@o0 final g3 g3Var) throws ProcessingException {
        if (this.f5258g.get()) {
            g3Var.close();
            return;
        }
        Runnable runnable = new Runnable() { // from class: androidx.camera.core.processing.concurrent.i
            @Override // java.lang.Runnable
            public final void run() {
                n.i(this.f5241a, g3Var);
            }
        };
        Objects.requireNonNull(g3Var);
        o(runnable, new androidx.camera.core.processing.p(g3Var));
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2;
        if (this.f5258g.get() || (surfaceTexture2 = this.f5260i) == null || this.f5261j == null) {
            return;
        }
        surfaceTexture2.updateTexImage();
        this.f5261j.updateTexImage();
        for (Map.Entry<g3, Surface> entry : this.f5259h.entrySet()) {
            Surface value = entry.getValue();
            g3 key = entry.getKey();
            if (key.getFormat() == 34) {
                try {
                    this.f5252a.w(surfaceTexture.getTimestamp(), value, key, this.f5260i, this.f5261j);
                } catch (RuntimeException e10) {
                    j2.d("DualSurfaceProcessor", "Failed to render with OpenGL.", e10);
                }
            }
        }
    }

    @Override // androidx.camera.core.processing.r0
    public void release() {
        if (this.f5258g.getAndSet(true)) {
            return;
        }
        n(new Runnable() { // from class: androidx.camera.core.processing.concurrent.e
            @Override // java.lang.Runnable
            public final void run() {
                n.g(this.f5231a);
            }
        });
    }

    n(@o0 m0 m0Var, @o0 Map<f.e, c0> map, @o0 i2 i2Var, @o0 i2 i2Var2) {
        this.f5256e = 0;
        this.f5257f = false;
        this.f5258g = new AtomicBoolean(false);
        this.f5259h = new LinkedHashMap();
        HandlerThread handlerThread = new HandlerThread("GL Thread");
        this.f5253b = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.f5255d = handler;
        this.f5254c = androidx.camera.core.impl.utils.executor.c.h(handler);
        this.f5252a = new c(i2Var, i2Var2);
        try {
            p(m0Var, map);
        } catch (RuntimeException e10) {
            release();
            throw e10;
        }
    }
}