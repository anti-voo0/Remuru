package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.ImageWriter;
import androidx.camera.core.h1;
import androidx.camera.core.impl.w1;
import androidx.concurrent.futures.d;
import androidx.core.os.OperationCanceledException;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ImageAnalysisAbstractAnalyzer.java */
/* JADX INFO: loaded from: classes.dex */
abstract class k1 implements w1.a {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f5098t = "ImageAnalysisAnalyzer";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.b0("mAnalyzerLock")
    private h1.a f5099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.g0(from = 0, to = 359)
    private volatile int f5100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.g0(from = 0, to = 359)
    private volatile int f5101c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile boolean f5103e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f5104f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.b0("mAnalyzerLock")
    private Executor f5105g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.annotation.b0("mAnalyzerLock")
    private c3 f5106h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.annotation.b0("mAnalyzerLock")
    private ImageWriter f5107i;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.annotation.b0("mAnalyzerLock")
    @androidx.annotation.m1
    ByteBuffer f5112n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.annotation.b0("mAnalyzerLock")
    @androidx.annotation.m1
    ByteBuffer f5113o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.annotation.b0("mAnalyzerLock")
    @androidx.annotation.m1
    ByteBuffer f5114p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.annotation.b0("mAnalyzerLock")
    @androidx.annotation.m1
    ByteBuffer f5115q;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile int f5102d = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @androidx.annotation.b0("mAnalyzerLock")
    private Rect f5108j = new Rect();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @androidx.annotation.b0("mAnalyzerLock")
    private Rect f5109k = new Rect();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @androidx.annotation.b0("mAnalyzerLock")
    private Matrix f5110l = new Matrix();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @androidx.annotation.b0("mAnalyzerLock")
    private Matrix f5111m = new Matrix();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Object f5116r = new Object();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected boolean f5117s = true;

    k1() {
    }

    public static void b(k1 k1Var, c2 c2Var, Matrix matrix, c2 c2Var2, Rect rect, h1.a aVar, d.a aVar2) {
        if (!k1Var.f5117s) {
            aVar2.f(new OperationCanceledException("ImageAnalysis is detached"));
            return;
        }
        d3 d3Var = new d3(c2Var2, null, new i(c2Var.l2().a(), c2Var.l2().d(), k1Var.f5103e ? 0 : k1Var.f5100b, matrix));
        if (!rect.isEmpty()) {
            d3Var.r3(rect);
        }
        aVar.d(d3Var);
        aVar2.c(null);
    }

    public static /* synthetic */ Object c(final k1 k1Var, Executor executor, final c2 c2Var, final Matrix matrix, final c2 c2Var2, final Rect rect, final h1.a aVar, final d.a aVar2) {
        k1Var.getClass();
        executor.execute(new Runnable() { // from class: androidx.camera.core.i1
            @Override // java.lang.Runnable
            public final void run() {
                k1.b(this.f4228a, c2Var, matrix, c2Var2, rect, aVar, aVar2);
            }
        });
        return "analyzeImage";
    }

    @androidx.annotation.b0("mAnalyzerLock")
    private void h(@androidx.annotation.o0 c2 c2Var) {
        if (this.f5102d != 1) {
            if (this.f5102d == 2 && this.f5112n == null) {
                this.f5112n = ByteBuffer.allocateDirect(c2Var.getHeight() * c2Var.getWidth() * 4);
                return;
            }
            return;
        }
        if (this.f5113o == null) {
            this.f5113o = ByteBuffer.allocateDirect(c2Var.getHeight() * c2Var.getWidth());
        }
        this.f5113o.position(0);
        if (this.f5114p == null) {
            this.f5114p = ByteBuffer.allocateDirect((c2Var.getHeight() * c2Var.getWidth()) / 4);
        }
        this.f5114p.position(0);
        if (this.f5115q == null) {
            this.f5115q = ByteBuffer.allocateDirect((c2Var.getHeight() * c2Var.getWidth()) / 4);
        }
        this.f5115q.position(0);
    }

    @androidx.annotation.o0
    private static c3 i(int i10, int i11, int i12, int i13, int i14) {
        boolean z10 = i12 == 90 || i12 == 270;
        int i15 = z10 ? i11 : i10;
        if (!z10) {
            i10 = i11;
        }
        return new c3(g2.a(i15, i10, i13, i14));
    }

    @androidx.annotation.o0
    @androidx.annotation.m1
    static Matrix k(int i10, int i11, int i12, int i13, @androidx.annotation.g0(from = 0, to = 359) int i14) {
        Matrix matrix = new Matrix();
        if (i14 > 0) {
            matrix.setRectToRect(new RectF(0.0f, 0.0f, i10, i11), androidx.camera.core.impl.utils.y.f4925a, Matrix.ScaleToFit.FILL);
            matrix.postRotate(i14);
            matrix.postConcat(androidx.camera.core.impl.utils.y.d(new RectF(0.0f, 0.0f, i12, i13)));
        }
        return matrix;
    }

    @androidx.annotation.o0
    static Rect l(@androidx.annotation.o0 Rect rect, @androidx.annotation.o0 Matrix matrix) {
        RectF rectF = new RectF(rect);
        matrix.mapRect(rectF);
        Rect rect2 = new Rect();
        rectF.round(rect2);
        return rect2;
    }

    @androidx.annotation.b0("mAnalyzerLock")
    private void n(int i10, int i11, int i12, int i13) {
        Matrix matrixK = k(i10, i11, i12, i13, this.f5100b);
        this.f5109k = l(this.f5108j, matrixK);
        this.f5111m.setConcat(this.f5110l, matrixK);
    }

    @androidx.annotation.b0("mAnalyzerLock")
    private void o(@androidx.annotation.o0 c2 c2Var, @androidx.annotation.g0(from = 0, to = 359) int i10) {
        c3 c3Var = this.f5106h;
        if (c3Var == null) {
            return;
        }
        c3Var.l();
        this.f5106h = i(c2Var.getWidth(), c2Var.getHeight(), i10, this.f5106h.a(), this.f5106h.b());
        if (this.f5102d == 1) {
            ImageWriter imageWriter = this.f5107i;
            if (imageWriter != null) {
                imageWriter.close();
            }
            this.f5107i = ImageWriter.newInstance(this.f5106h.getSurface(), this.f5106h.b());
        }
    }

    @Override // androidx.camera.core.impl.w1.a
    public void a(@androidx.annotation.o0 androidx.camera.core.impl.w1 w1Var) {
        try {
            c2 c2VarD = d(w1Var);
            if (c2VarD != null) {
                m(c2VarD);
            }
        } catch (IllegalStateException e10) {
            j2.d("ImageAnalysisAnalyzer", "Failed to acquire image.", e10);
        }
    }

    @androidx.annotation.q0
    abstract c2 d(@androidx.annotation.o0 androidx.camera.core.impl.w1 w1Var);

    com.google.common.util.concurrent.t1<Void> e(@androidx.annotation.o0 final c2 c2Var) throws Throwable {
        Object obj;
        final Executor executor;
        final h1.a aVar;
        boolean z10;
        c3 c3Var;
        ImageWriter imageWriter;
        ByteBuffer byteBuffer;
        ByteBuffer byteBuffer2;
        ByteBuffer byteBuffer3;
        ByteBuffer byteBuffer4;
        c2 c2Var2;
        c2 c2VarO;
        int i10 = this.f5103e ? this.f5100b : 0;
        Object obj2 = this.f5116r;
        synchronized (obj2) {
            try {
                try {
                    executor = this.f5105g;
                    aVar = this.f5099a;
                    z10 = this.f5103e && i10 != this.f5101c;
                    if (z10) {
                        o(c2Var, i10);
                    }
                    if (this.f5103e) {
                        h(c2Var);
                    }
                    try {
                        c3Var = this.f5106h;
                        try {
                            imageWriter = this.f5107i;
                            byteBuffer = this.f5112n;
                        } catch (Throwable th) {
                            th = th;
                            obj = obj2;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        obj = obj2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    obj = obj2;
                }
            } catch (Throwable th4) {
                th = th4;
            }
            try {
                byteBuffer2 = this.f5113o;
                byteBuffer3 = this.f5114p;
                byteBuffer4 = this.f5115q;
            } catch (Throwable th5) {
                th = th5;
                obj = obj2;
                throw th;
            }
        }
        if (aVar == null || executor == null || !this.f5117s) {
            return androidx.camera.core.impl.utils.futures.n.n(new OperationCanceledException("No analyzer or executor currently set."));
        }
        if (c3Var == null) {
            c2Var2 = null;
        } else {
            if (this.f5102d == 2) {
                c2VarO = ImageProcessingUtil.g(c2Var, c3Var, byteBuffer, i10, this.f5104f);
            } else {
                if (this.f5102d == 1) {
                    if (this.f5104f) {
                        ImageProcessingUtil.c(c2Var);
                    }
                    if (imageWriter != null && byteBuffer2 != null && byteBuffer3 != null && byteBuffer4 != null) {
                        c2VarO = ImageProcessingUtil.o(c2Var, c3Var, imageWriter, byteBuffer2, byteBuffer3, byteBuffer4, i10);
                    }
                }
                c2Var2 = null;
            }
            c2Var2 = c2VarO;
        }
        boolean z11 = c2Var2 == null;
        final c2 c2Var3 = z11 ? c2Var : c2Var2;
        final Rect rect = new Rect();
        final Matrix matrix = new Matrix();
        synchronized (this.f5116r) {
            if (z10 && !z11) {
                try {
                    n(c2Var.getWidth(), c2Var.getHeight(), c2Var3.getWidth(), c2Var3.getHeight());
                } finally {
                }
            }
            this.f5101c = i10;
            rect.set(this.f5109k);
            matrix.set(this.f5111m);
        }
        return androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.core.j1
            @Override // androidx.concurrent.futures.d.c
            public final Object a(d.a aVar2) {
                k1.c(this.f5085a, executor, c2Var, matrix, c2Var3, rect, aVar, aVar2);
                return "analyzeImage";
            }
        });
    }

    void f() {
        this.f5117s = true;
    }

    abstract void g();

    void j() {
        this.f5117s = false;
        g();
    }

    abstract void m(@androidx.annotation.o0 c2 c2Var);

    void p(@androidx.annotation.q0 Executor executor, @androidx.annotation.q0 h1.a aVar) {
        if (aVar == null) {
            g();
        }
        synchronized (this.f5116r) {
            this.f5099a = aVar;
            this.f5105g = executor;
        }
    }

    void q(boolean z10) {
        this.f5104f = z10;
    }

    void r(int i10) {
        this.f5102d = i10;
    }

    void s(boolean z10) {
        this.f5103e = z10;
    }

    void t(@androidx.annotation.o0 c3 c3Var) {
        synchronized (this.f5116r) {
            this.f5106h = c3Var;
        }
    }

    void u(int i10) {
        this.f5100b = i10;
    }

    void v(@androidx.annotation.o0 Matrix matrix) {
        synchronized (this.f5116r) {
            this.f5110l = matrix;
            this.f5111m = new Matrix(this.f5110l);
        }
    }

    void w(@androidx.annotation.o0 Rect rect) {
        synchronized (this.f5116r) {
            this.f5108j = rect;
            this.f5109k = new Rect(this.f5108j);
        }
    }
}