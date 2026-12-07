package androidx.camera.core.processing;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.m1;
import androidx.annotation.n1;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.g3;
import androidx.camera.core.j2;
import androidx.camera.core.processing.util.f;
import androidx.camera.core.r3;
import androidx.concurrent.futures.d;
import com.google.common.util.concurrent.t1;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Triple;

/* JADX INFO: compiled from: DefaultSurfaceProcessor.java */
/* JADX INFO: loaded from: classes.dex */
public class s implements r0, SurfaceTexture.OnFrameAvailableListener {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f5366l = "DefaultSurfaceProcessor";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z f5367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @m1
    final HandlerThread f5368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f5369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @m1
    final Handler f5370d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f5371e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float[] f5372f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float[] f5373g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Map<g3, Surface> f5374h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f5375i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f5376j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final List<b> f5377k;

    /* JADX INFO: compiled from: DefaultSurfaceProcessor.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static i.a<androidx.camera.core.m0, r0> f5378a = new r();

        private a() {
        }

        @androidx.annotation.o0
        public static r0 a(@androidx.annotation.o0 androidx.camera.core.m0 m0Var) {
            return f5378a.apply(m0Var);
        }

        @m1
        public static void b(@androidx.annotation.o0 i.a<androidx.camera.core.m0, r0> aVar) {
            f5378a = aVar;
        }
    }

    /* JADX INFO: compiled from: DefaultSurfaceProcessor.java */
    @r5.c
    static abstract class b {
        b() {
        }

        @androidx.annotation.o0
        static androidx.camera.core.processing.a d(@androidx.annotation.g0(from = 0, to = 100) int i10, @androidx.annotation.g0(from = 0, to = 359) int i11, @androidx.annotation.o0 d.a<Void> aVar) {
            return new androidx.camera.core.processing.a(i10, i11, aVar);
        }

        @androidx.annotation.o0
        abstract d.a<Void> a();

        @androidx.annotation.g0(from = 0, to = 100)
        abstract int b();

        @androidx.annotation.g0(from = 0, to = 359)
        abstract int c();
    }

    s(@androidx.annotation.o0 androidx.camera.core.m0 m0Var) {
        this(m0Var, Collections.EMPTY_MAP);
    }

    public static /* synthetic */ void e(s sVar, r3 r3Var, SurfaceTexture surfaceTexture, Surface surface, r3.g gVar) {
        sVar.getClass();
        r3Var.k();
        surfaceTexture.setOnFrameAvailableListener(null);
        surfaceTexture.release();
        surface.release();
        sVar.f5375i--;
        sVar.q();
    }

    public static /* synthetic */ void f(s sVar) {
        sVar.f5376j = true;
        sVar.q();
    }

    public static /* synthetic */ void g(s sVar, androidx.camera.core.m0 m0Var, Map map, d.a aVar) {
        sVar.getClass();
        try {
            sVar.f5367a.i(m0Var, map);
            aVar.c(null);
        } catch (RuntimeException e10) {
            aVar.f(e10);
        }
    }

    public static Object h(final s sVar, int i10, int i11, final d.a aVar) {
        sVar.getClass();
        final androidx.camera.core.processing.a aVar2 = new androidx.camera.core.processing.a(i10, i11, aVar);
        sVar.s(new Runnable() { // from class: androidx.camera.core.processing.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f5278a.f5377k.add(aVar2);
            }
        }, new Runnable() { // from class: androidx.camera.core.processing.i
            @Override // java.lang.Runnable
            public final void run() {
                aVar.f(new Exception("Failed to snapshot: OpenGLRenderer not ready."));
            }
        });
        return "DefaultSurfaceProcessor#snapshot";
    }

    public static /* synthetic */ void i(s sVar, r3 r3Var, r3.h hVar) {
        sVar.getClass();
        f.e eVar = f.e.DEFAULT;
        if (r3Var.n().d() && hVar.e()) {
            eVar = f.e.YUV;
        }
        sVar.f5367a.p(eVar);
    }

    public static /* synthetic */ void j(final s sVar, final g3 g3Var) {
        Surface surfaceV3 = g3Var.V3(sVar.f5369c, new androidx.core.util.e() { // from class: androidx.camera.core.processing.j
            @Override // androidx.core.util.e
            public final void accept(Object obj) {
                s.k(this.f5301a, g3Var, (g3.b) obj);
            }
        });
        sVar.f5367a.k(surfaceV3);
        sVar.f5374h.put(g3Var, surfaceV3);
    }

    public static /* synthetic */ void k(s sVar, g3 g3Var, g3.b bVar) {
        sVar.getClass();
        g3Var.close();
        Surface surfaceRemove = sVar.f5374h.remove(g3Var);
        if (surfaceRemove != null) {
            sVar.f5367a.s(surfaceRemove);
        }
    }

    public static /* synthetic */ Object l(final s sVar, final androidx.camera.core.m0 m0Var, final Map map, final d.a aVar) {
        sVar.getClass();
        sVar.r(new Runnable() { // from class: androidx.camera.core.processing.n
            @Override // java.lang.Runnable
            public final void run() {
                s.g(this.f5316a, m0Var, map, aVar);
            }
        });
        return "Init GlRenderer";
    }

    public static /* synthetic */ void m() {
    }

    public static /* synthetic */ void o(final s sVar, final r3 r3Var) {
        sVar.f5375i++;
        final SurfaceTexture surfaceTexture = new SurfaceTexture(sVar.f5367a.g());
        surfaceTexture.setDefaultBufferSize(r3Var.p().getWidth(), r3Var.p().getHeight());
        final Surface surface = new Surface(surfaceTexture);
        r3Var.v(sVar.f5369c, new r3.i() { // from class: androidx.camera.core.processing.k
            @Override // androidx.camera.core.r3.i
            public final void a(r3.h hVar) {
                s.i(this.f5304a, r3Var, hVar);
            }
        });
        r3Var.u(surface, sVar.f5369c, new androidx.core.util.e() { // from class: androidx.camera.core.processing.l
            @Override // androidx.core.util.e
            public final void accept(Object obj) {
                s.e(this.f5307a, r3Var, surfaceTexture, surface, (r3.g) obj);
            }
        });
        surfaceTexture.setOnFrameAvailableListener(sVar, sVar.f5370d);
    }

    public static /* synthetic */ void p(s sVar, Runnable runnable, Runnable runnable2) {
        if (sVar.f5376j) {
            runnable.run();
        } else {
            runnable2.run();
        }
    }

    @n1
    private void q() {
        if (this.f5376j && this.f5375i == 0) {
            Iterator<g3> it = this.f5374h.keySet().iterator();
            while (it.hasNext()) {
                it.next().close();
            }
            Iterator<b> it2 = this.f5377k.iterator();
            while (it2.hasNext()) {
                it2.next().a().f(new Exception("Failed to snapshot: DefaultSurfaceProcessor is released."));
            }
            this.f5374h.clear();
            this.f5367a.l();
            this.f5368b.quit();
        }
    }

    private void r(@androidx.annotation.o0 Runnable runnable) {
        s(runnable, new androidx.camera.camera2.internal.p());
    }

    private void s(@androidx.annotation.o0 final Runnable runnable, @androidx.annotation.o0 final Runnable runnable2) {
        try {
            this.f5369c.execute(new Runnable() { // from class: androidx.camera.core.processing.f
                @Override // java.lang.Runnable
                public final void run() {
                    s.p(this.f5287a, runnable2, runnable);
                }
            });
        } catch (RejectedExecutionException e10) {
            j2.r("DefaultSurfaceProcessor", "Unable to executor runnable", e10);
            runnable2.run();
        }
    }

    private void t(@androidx.annotation.o0 Throwable th) {
        Iterator<b> it = this.f5377k.iterator();
        while (it.hasNext()) {
            it.next().a().f(th);
        }
        this.f5377k.clear();
    }

    @androidx.annotation.o0
    private Bitmap u(@androidx.annotation.o0 Size size, @androidx.annotation.o0 float[] fArr, int i10) {
        float[] fArr2 = (float[]) fArr.clone();
        androidx.camera.core.impl.utils.r.d(fArr2, i10, 0.5f, 0.5f);
        androidx.camera.core.impl.utils.r.e(fArr2, 0.5f);
        return this.f5367a.q(androidx.camera.core.impl.utils.y.v(size, i10), fArr2);
    }

    private void v(@androidx.annotation.o0 final androidx.camera.core.m0 m0Var, @androidx.annotation.o0 final Map<f.e, c0> map) {
        try {
            androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.core.processing.m
                @Override // androidx.concurrent.futures.d.c
                public final Object a(d.a aVar) {
                    s.l(this.f5312a, m0Var, map, aVar);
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

    private static /* synthetic */ void w() {
    }

    @n1
    private void x(@androidx.annotation.q0 Triple<Surface, Size, float[]> triple) {
        if (this.f5377k.isEmpty()) {
            return;
        }
        if (triple == null) {
            t(new Exception("Failed to snapshot: no JPEG Surface."));
            return;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                Iterator<b> it = this.f5377k.iterator();
                int iC = -1;
                int iB = -1;
                Bitmap bitmapU = null;
                byte[] byteArray = null;
                while (it.hasNext()) {
                    b next = it.next();
                    if (iC != next.c() || bitmapU == null) {
                        iC = next.c();
                        if (bitmapU != null) {
                            bitmapU.recycle();
                        }
                        bitmapU = u(triple.g(), triple.h(), iC);
                        iB = -1;
                    }
                    if (iB != next.b()) {
                        byteArrayOutputStream.reset();
                        iB = next.b();
                        bitmapU.compress(Bitmap.CompressFormat.JPEG, iB, byteArrayOutputStream);
                        byteArray = byteArrayOutputStream.toByteArray();
                    }
                    Surface surfaceF = triple.f();
                    Objects.requireNonNull(byteArray);
                    ImageProcessingUtil.q(surfaceF, byteArray);
                    next.a().c(null);
                    it.remove();
                }
                byteArrayOutputStream.close();
            } finally {
            }
        } catch (IOException e10) {
            t(e10);
        }
    }

    @Override // androidx.camera.core.processing.r0
    @androidx.annotation.o0
    public t1<Void> a(@androidx.annotation.g0(from = 0, to = 100) final int i10, @androidx.annotation.g0(from = 0, to = 359) final int i11) {
        return androidx.camera.core.impl.utils.futures.n.s(androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.core.processing.h
            @Override // androidx.concurrent.futures.d.c
            public final Object a(d.a aVar) {
                s.h(this.f5293a, i10, i11, aVar);
                return "DefaultSurfaceProcessor#snapshot";
            }
        }));
    }

    @Override // androidx.camera.core.h3
    public void b(@androidx.annotation.o0 final r3 r3Var) {
        if (this.f5371e.get()) {
            r3Var.x();
            return;
        }
        Runnable runnable = new Runnable() { // from class: androidx.camera.core.processing.q
            @Override // java.lang.Runnable
            public final void run() {
                s.o(this.f5345a, r3Var);
            }
        };
        Objects.requireNonNull(r3Var);
        s(runnable, new e(r3Var));
    }

    @Override // androidx.camera.core.h3
    public void c(@androidx.annotation.o0 final g3 g3Var) {
        if (this.f5371e.get()) {
            g3Var.close();
            return;
        }
        Runnable runnable = new Runnable() { // from class: androidx.camera.core.processing.o
            @Override // java.lang.Runnable
            public final void run() {
                s.j(this.f5339a, g3Var);
            }
        };
        Objects.requireNonNull(g3Var);
        s(runnable, new p(g3Var));
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(@androidx.annotation.o0 SurfaceTexture surfaceTexture) {
        if (this.f5371e.get()) {
            return;
        }
        surfaceTexture.updateTexImage();
        surfaceTexture.getTransformMatrix(this.f5372f);
        Triple<Surface, Size, float[]> triple = null;
        for (Map.Entry<g3, Surface> entry : this.f5374h.entrySet()) {
            Surface value = entry.getValue();
            g3 key = entry.getKey();
            key.G1(this.f5373g, this.f5372f);
            if (key.getFormat() == 34) {
                try {
                    this.f5367a.o(surfaceTexture.getTimestamp(), this.f5373g, value);
                } catch (RuntimeException e10) {
                    j2.d("DefaultSurfaceProcessor", "Failed to render with OpenGL.", e10);
                }
            } else {
                androidx.core.util.t.o(key.getFormat() == 256, "Unsupported format: " + key.getFormat());
                androidx.core.util.t.o(triple == null, "Only one JPEG output is supported.");
                triple = new Triple<>(value, key.m(), (float[]) this.f5373g.clone());
            }
        }
        try {
            x(triple);
        } catch (RuntimeException e11) {
            t(e11);
        }
    }

    @Override // androidx.camera.core.processing.r0
    public void release() {
        if (this.f5371e.getAndSet(true)) {
            return;
        }
        r(new Runnable() { // from class: androidx.camera.core.processing.g
            @Override // java.lang.Runnable
            public final void run() {
                s.f(this.f5291a);
            }
        });
    }

    s(@androidx.annotation.o0 androidx.camera.core.m0 m0Var, @androidx.annotation.o0 Map<f.e, c0> map) {
        this.f5371e = new AtomicBoolean(false);
        this.f5372f = new float[16];
        this.f5373g = new float[16];
        this.f5374h = new LinkedHashMap();
        this.f5375i = 0;
        this.f5376j = false;
        this.f5377k = new ArrayList();
        HandlerThread handlerThread = new HandlerThread("GL Thread");
        this.f5368b = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.f5370d = handler;
        this.f5369c = androidx.camera.core.impl.utils.executor.c.h(handler);
        this.f5367a = new z();
        try {
            v(m0Var, map);
        } catch (RuntimeException e10) {
            release();
            throw e10;
        }
    }
}