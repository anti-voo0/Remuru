package androidx.camera.core.processing;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.m1;
import androidx.camera.core.g3;
import androidx.camera.core.j2;
import androidx.concurrent.futures.d;
import com.google.common.util.concurrent.t1;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: SurfaceOutputImpl.java */
/* JADX INFO: loaded from: classes.dex */
final class q0 implements g3 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f5347s = "SurfaceOutputImpl";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    private final Surface f5349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f5350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f5351d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.o0
    private final Size f5352e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.o0
    private final g3.a f5353f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.q0
    private final g3.a f5354g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.o0
    private final float[] f5355h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.o0
    private final float[] f5356i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @androidx.annotation.o0
    private final float[] f5357j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @androidx.annotation.o0
    private final float[] f5358k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.annotation.b0("mLock")
    private androidx.core.util.e<g3.b> f5359l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.annotation.b0("mLock")
    private Executor f5360m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @androidx.annotation.o0
    private final t1<Void> f5363p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private d.a<Void> f5364q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @androidx.annotation.o0
    private Matrix f5365r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f5348a = new Object();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @androidx.annotation.b0("mLock")
    private boolean f5361n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @androidx.annotation.b0("mLock")
    private boolean f5362o = false;

    q0(@androidx.annotation.o0 Surface surface, int i10, int i11, @androidx.annotation.o0 Size size, @androidx.annotation.o0 g3.a aVar, @androidx.annotation.q0 g3.a aVar2, @androidx.annotation.o0 Matrix matrix) {
        float[] fArr = new float[16];
        this.f5355h = fArr;
        float[] fArr2 = new float[16];
        this.f5356i = fArr2;
        float[] fArr3 = new float[16];
        this.f5357j = fArr3;
        float[] fArr4 = new float[16];
        this.f5358k = fArr4;
        this.f5349b = surface;
        this.f5350c = i10;
        this.f5351d = i11;
        this.f5352e = size;
        this.f5353f = aVar;
        this.f5354g = aVar2;
        this.f5365r = matrix;
        c(fArr, fArr3, aVar);
        c(fArr2, fArr4, aVar2);
        this.f5363p = androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.core.processing.o0
            @Override // androidx.concurrent.futures.d.c
            public final Object a(d.a aVar3) {
                q0.a(this.f5341a, aVar3);
                return "SurfaceOutputImpl close future complete";
            }
        });
    }

    public static /* synthetic */ Object a(q0 q0Var, d.a aVar) {
        q0Var.f5364q = aVar;
        return "SurfaceOutputImpl close future complete";
    }

    public static /* synthetic */ void b(q0 q0Var, AtomicReference atomicReference) {
        q0Var.getClass();
        ((androidx.core.util.e) atomicReference.get()).accept(g3.b.c(0, q0Var));
    }

    private static void c(@androidx.annotation.o0 float[] fArr, @androidx.annotation.o0 float[] fArr2, @androidx.annotation.q0 g3.a aVar) {
        android.opengl.Matrix.setIdentityM(fArr, 0);
        if (aVar == null) {
            return;
        }
        androidx.camera.core.impl.utils.r.e(fArr, 0.5f);
        androidx.camera.core.impl.utils.r.d(fArr, aVar.e(), 0.5f, 0.5f);
        if (aVar.d()) {
            android.opengl.Matrix.translateM(fArr, 0, 1.0f, 0.0f, 0.0f);
            android.opengl.Matrix.scaleM(fArr, 0, -1.0f, 1.0f, 1.0f);
        }
        Matrix matrixF = androidx.camera.core.impl.utils.y.f(androidx.camera.core.impl.utils.y.z(aVar.c(), 0, 0), androidx.camera.core.impl.utils.y.z(androidx.camera.core.impl.utils.y.v(aVar.c(), aVar.e()), 0, 0), aVar.e(), aVar.d());
        RectF rectF = new RectF(aVar.b());
        matrixF.mapRect(rectF);
        float width = rectF.left / r1.getWidth();
        float height = ((r1.getHeight() - rectF.height()) - rectF.top) / r1.getHeight();
        float fWidth = rectF.width() / r1.getWidth();
        float fHeight = rectF.height() / r1.getHeight();
        android.opengl.Matrix.translateM(fArr, 0, width, height, 0.0f);
        android.opengl.Matrix.scaleM(fArr, 0, fWidth, fHeight, 1.0f);
        d(fArr2, aVar.a());
        android.opengl.Matrix.multiplyMM(fArr, 0, fArr2, 0, fArr, 0);
    }

    private static void d(@androidx.annotation.o0 float[] fArr, @androidx.annotation.q0 androidx.camera.core.impl.i0 i0Var) {
        android.opengl.Matrix.setIdentityM(fArr, 0);
        androidx.camera.core.impl.utils.r.e(fArr, 0.5f);
        if (i0Var != null) {
            androidx.core.util.t.o(i0Var.s(), "Camera has no transform.");
            androidx.camera.core.impl.utils.r.d(fArr, i0Var.b().t(), 0.5f, 0.5f);
            if (i0Var.h()) {
                android.opengl.Matrix.translateM(fArr, 0, 1.0f, 0.0f, 0.0f);
                android.opengl.Matrix.scaleM(fArr, 0, -1.0f, 1.0f, 1.0f);
            }
        }
        android.opengl.Matrix.invertM(fArr, 0, fArr, 0);
    }

    @Override // androidx.camera.core.g3
    @androidx.annotation.o0
    public Matrix C2() {
        return new Matrix(this.f5365r);
    }

    @Override // androidx.camera.core.g3
    @androidx.annotation.d
    public void G1(@androidx.annotation.o0 float[] fArr, @androidx.annotation.o0 float[] fArr2) {
        K2(fArr, fArr2, true);
    }

    @Override // androidx.camera.core.g3
    @androidx.annotation.d
    public void K2(@androidx.annotation.o0 float[] fArr, @androidx.annotation.o0 float[] fArr2, boolean z10) {
        android.opengl.Matrix.multiplyMM(fArr, 0, fArr2, 0, z10 ? this.f5355h : this.f5356i, 0);
    }

    @Override // androidx.camera.core.g3
    @androidx.annotation.o0
    public Surface V3(@androidx.annotation.o0 Executor executor, @androidx.annotation.o0 androidx.core.util.e<g3.b> eVar) {
        boolean z10;
        synchronized (this.f5348a) {
            this.f5360m = executor;
            this.f5359l = eVar;
            z10 = this.f5361n;
        }
        if (z10) {
            o();
        }
        return this.f5349b;
    }

    @Override // androidx.camera.core.g3, java.io.Closeable, java.lang.AutoCloseable
    @androidx.annotation.d
    public void close() {
        synchronized (this.f5348a) {
            try {
                if (!this.f5362o) {
                    this.f5362o = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f5364q.c(null);
    }

    @androidx.annotation.q0
    @m1
    public androidx.camera.core.impl.i0 e() {
        return this.f5353f.a();
    }

    @androidx.annotation.o0
    public t1<Void> f() {
        return this.f5363p;
    }

    @m1
    public Rect g() {
        return this.f5353f.b();
    }

    @Override // androidx.camera.core.g3
    public int getFormat() {
        return this.f5351d;
    }

    @m1
    public Size h() {
        return this.f5353f.c();
    }

    @m1
    public int i() {
        return this.f5353f.e();
    }

    @m1
    public boolean isClosed() {
        boolean z10;
        synchronized (this.f5348a) {
            z10 = this.f5362o;
        }
        return z10;
    }

    @m1
    public boolean k() {
        return this.f5353f.d();
    }

    @Override // androidx.camera.core.g3
    @androidx.annotation.o0
    public Size m() {
        return this.f5352e;
    }

    public void o() {
        Executor executor;
        androidx.core.util.e<g3.b> eVar;
        final AtomicReference atomicReference = new AtomicReference();
        synchronized (this.f5348a) {
            try {
                if (this.f5360m == null || (eVar = this.f5359l) == null) {
                    this.f5361n = true;
                } else if (!this.f5362o) {
                    atomicReference.set(eVar);
                    executor = this.f5360m;
                    this.f5361n = false;
                }
                executor = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (executor != null) {
            try {
                executor.execute(new Runnable() { // from class: androidx.camera.core.processing.p0
                    @Override // java.lang.Runnable
                    public final void run() {
                        q0.b(this.f5343a, atomicReference);
                    }
                });
            } catch (RejectedExecutionException e10) {
                j2.b("SurfaceOutputImpl", "Processor executor closed. Close request not posted.", e10);
            }
        }
    }

    @Override // androidx.camera.core.g3
    public int o2() {
        return this.f5350c;
    }
}