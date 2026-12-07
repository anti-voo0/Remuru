package androidx.camera.core.imagecapture;

import android.graphics.Bitmap;
import androidx.annotation.m1;
import androidx.annotation.n1;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.c2;
import androidx.camera.core.imagecapture.b0;
import androidx.camera.core.imagecapture.i;
import androidx.camera.core.imagecapture.p0;
import androidx.camera.core.imagecapture.x;
import androidx.camera.core.impl.t2;
import androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk;
import androidx.camera.core.internal.compat.quirk.LowMemoryQuirk;
import androidx.camera.core.internal.utils.ImageUtil;
import androidx.camera.core.j2;
import androidx.camera.core.u1;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ProcessingNode.java */
/* JADX INFO: loaded from: classes.dex */
public class p0 implements androidx.camera.core.processing.y<a, Void> {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f4323o = "ProcessingNode";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    final Executor f4324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.q0
    final androidx.camera.core.processing.x f4325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f4326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private androidx.camera.core.processing.a0<b, androidx.camera.core.processing.b0<c2>> f4327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private androidx.camera.core.processing.a0<x.a, androidx.camera.core.processing.b0<byte[]>> f4328e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private androidx.camera.core.processing.a0<i.b, androidx.camera.core.processing.b0<byte[]>> f4329f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private androidx.camera.core.processing.a0<b0.a, u1.m> f4330g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private androidx.camera.core.processing.a0<androidx.camera.core.processing.b0<byte[]>, androidx.camera.core.processing.b0<Bitmap>> f4331h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private androidx.camera.core.processing.a0<androidx.camera.core.processing.b0<c2>, c2> f4332i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private androidx.camera.core.processing.a0<androidx.camera.core.processing.b0<byte[]>, androidx.camera.core.processing.b0<c2>> f4333j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private androidx.camera.core.processing.a0<androidx.camera.core.processing.b0<c2>, Bitmap> f4334k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private androidx.camera.core.processing.a0<androidx.camera.core.processing.b0<Bitmap>, androidx.camera.core.processing.b0<Bitmap>> f4335l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final t2 f4336m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f4337n;

    /* JADX INFO: compiled from: ProcessingNode.java */
    @r5.c
    static abstract class a {
        a() {
        }

        static a e(int i10, int i11) {
            return new e(new androidx.camera.core.processing.t(), new androidx.camera.core.processing.t(), i10, i11);
        }

        abstract androidx.camera.core.processing.t<b> a();

        abstract int b();

        abstract int c();

        abstract androidx.camera.core.processing.t<b> d();
    }

    /* JADX INFO: compiled from: ProcessingNode.java */
    @r5.c
    static abstract class b {
        b() {
        }

        static b c(@androidx.annotation.o0 q0 q0Var, @androidx.annotation.o0 c2 c2Var) {
            return new f(q0Var, c2Var);
        }

        @androidx.annotation.o0
        abstract c2 a();

        @androidx.annotation.o0
        abstract q0 b();
    }

    @m1
    p0(@androidx.annotation.o0 Executor executor) {
        this(executor, null, androidx.camera.core.internal.compat.quirk.b.c());
    }

    public static /* synthetic */ void c(final p0 p0Var, final b bVar) {
        p0Var.getClass();
        if (bVar.b().j()) {
            bVar.a().close();
        } else {
            p0Var.f4324a.execute(new Runnable() { // from class: androidx.camera.core.imagecapture.o0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f4320a.m(bVar);
                }
            });
        }
    }

    public static /* synthetic */ void e(final p0 p0Var, final b bVar) {
        p0Var.getClass();
        if (!bVar.b().j()) {
            p0Var.f4324a.execute(new Runnable() { // from class: androidx.camera.core.imagecapture.h0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f4302a.o(bVar);
                }
            });
        } else {
            j2.q("ProcessingNode", "The postview image is closed due to request aborted");
            bVar.a().close();
        }
    }

    private androidx.camera.core.processing.b0<byte[]> j(androidx.camera.core.processing.b0<byte[]> b0Var, int i10) throws ImageCaptureException {
        androidx.core.util.t.o(ImageUtil.n(b0Var.e()), null);
        androidx.camera.core.processing.b0<Bitmap> b0VarApply = this.f4331h.apply(b0Var);
        androidx.camera.core.processing.a0<androidx.camera.core.processing.b0<Bitmap>, androidx.camera.core.processing.b0<Bitmap>> a0Var = this.f4335l;
        if (a0Var != null) {
            b0VarApply = a0Var.apply(b0VarApply);
        }
        return this.f4329f.apply(new androidx.camera.core.imagecapture.a(b0VarApply, i10));
    }

    private static void p(@androidx.annotation.o0 final q0 q0Var, @androidx.annotation.o0 final ImageCaptureException imageCaptureException) {
        androidx.camera.core.impl.utils.executor.c.f().execute(new Runnable() { // from class: androidx.camera.core.imagecapture.k0
            @Override // java.lang.Runnable
            public final void run() {
                q0Var.s(imageCaptureException);
            }
        });
    }

    @Override // androidx.camera.core.processing.y
    @androidx.annotation.o0
    public /* bridge */ /* synthetic */ Void a(@androidx.annotation.o0 a aVar) {
        q(aVar);
        return null;
    }

    @m1
    void k(@androidx.annotation.o0 androidx.camera.core.processing.a0<b, androidx.camera.core.processing.b0<c2>> a0Var) {
        this.f4327d = a0Var;
    }

    @n1
    @androidx.annotation.o0
    c2 l(@androidx.annotation.o0 b bVar) throws ImageCaptureException {
        q0 q0VarB = bVar.b();
        androidx.camera.core.processing.b0<c2> b0VarApply = this.f4327d.apply(bVar);
        if ((b0VarApply.e() == 35 || this.f4335l != null || this.f4337n) && this.f4326c.c() == 256) {
            androidx.camera.core.processing.b0<byte[]> b0VarApply2 = this.f4328e.apply(new c(b0VarApply, q0VarB.c()));
            if (this.f4335l != null) {
                b0VarApply2 = j(b0VarApply2, q0VarB.c());
            }
            b0VarApply = this.f4333j.apply(b0VarApply2);
        }
        return this.f4332i.apply(b0VarApply);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @n1
    public void m(@androidx.annotation.o0 b bVar) {
        final q0 q0VarB = bVar.b();
        try {
            if (bVar.b().k()) {
                final c2 c2VarL = l(bVar);
                androidx.camera.core.impl.utils.executor.c.f().execute(new Runnable() { // from class: androidx.camera.core.imagecapture.l0
                    @Override // java.lang.Runnable
                    public final void run() {
                        q0VarB.p(c2VarL);
                    }
                });
            } else {
                final u1.m mVarN = n(bVar);
                androidx.camera.core.impl.utils.executor.c.f().execute(new Runnable() { // from class: androidx.camera.core.imagecapture.m0
                    @Override // java.lang.Runnable
                    public final void run() {
                        q0VarB.o(mVarN);
                    }
                });
            }
        } catch (ImageCaptureException e10) {
            p(q0VarB, e10);
        } catch (OutOfMemoryError e11) {
            p(q0VarB, new ImageCaptureException(0, "Processing failed due to low memory.", e11));
        } catch (RuntimeException e12) {
            p(q0VarB, new ImageCaptureException(0, "Processing failed.", e12));
        }
    }

    @n1
    @androidx.annotation.o0
    u1.m n(@androidx.annotation.o0 b bVar) throws ImageCaptureException {
        int iC = this.f4326c.c();
        androidx.core.util.t.b(ImageUtil.n(iC), String.format("On-disk capture only support JPEG and JPEG/R output formats. Output format: %s", Integer.valueOf(iC)));
        q0 q0VarB = bVar.b();
        androidx.camera.core.processing.b0<byte[]> b0VarApply = this.f4328e.apply(new c(this.f4327d.apply(bVar), q0VarB.c()));
        if (b0VarApply.i() || this.f4335l != null) {
            b0VarApply = j(b0VarApply, q0VarB.c());
        }
        androidx.camera.core.processing.a0<b0.a, u1.m> a0Var = this.f4330g;
        u1.l lVarD = q0VarB.d();
        Objects.requireNonNull(lVarD);
        return a0Var.apply(new d(b0VarApply, lVarD));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @n1
    public void o(@androidx.annotation.o0 b bVar) {
        int iC = this.f4326c.c();
        androidx.core.util.t.b(iC == 35 || iC == 256, String.format("Postview only support YUV and JPEG output formats. Output format: %s", Integer.valueOf(iC)));
        final q0 q0VarB = bVar.b();
        try {
            final Bitmap bitmapApply = this.f4334k.apply(this.f4327d.apply(bVar));
            androidx.camera.core.impl.utils.executor.c.f().execute(new Runnable() { // from class: androidx.camera.core.imagecapture.n0
                @Override // java.lang.Runnable
                public final void run() {
                    q0VarB.r(bitmapApply);
                }
            });
        } catch (Exception e10) {
            bVar.a().close();
            j2.d("ProcessingNode", "process postview input packet failed.", e10);
        }
    }

    @androidx.annotation.o0
    public Void q(@androidx.annotation.o0 a aVar) {
        this.f4326c = aVar;
        aVar.a().a(new androidx.core.util.e() { // from class: androidx.camera.core.imagecapture.i0
            @Override // androidx.core.util.e
            public final void accept(Object obj) {
                p0.c(this.f4304a, (p0.b) obj);
            }
        });
        aVar.d().a(new androidx.core.util.e() { // from class: androidx.camera.core.imagecapture.j0
            @Override // androidx.core.util.e
            public final void accept(Object obj) {
                p0.e(this.f4306a, (p0.b) obj);
            }
        });
        this.f4327d = new g0();
        this.f4328e = new x(this.f4336m);
        this.f4331h = new a0();
        this.f4329f = new i();
        this.f4330g = new b0();
        this.f4332i = new d0();
        this.f4334k = new w();
        if (aVar.b() == 35 || this.f4325b != null || this.f4337n) {
            this.f4333j = new c0();
        }
        androidx.camera.core.processing.x xVar = this.f4325b;
        if (xVar == null) {
            return null;
        }
        this.f4335l = new j(xVar);
        return null;
    }

    @Override // androidx.camera.core.processing.y
    public void release() {
    }

    @m1
    p0(@androidx.annotation.o0 Executor executor, @androidx.annotation.o0 t2 t2Var) {
        this(executor, null, t2Var);
    }

    p0(@androidx.annotation.o0 Executor executor, @androidx.annotation.q0 androidx.camera.core.processing.x xVar) {
        this(executor, xVar, androidx.camera.core.internal.compat.quirk.b.c());
    }

    p0(@androidx.annotation.o0 Executor executor, @androidx.annotation.q0 androidx.camera.core.processing.x xVar, @androidx.annotation.o0 t2 t2Var) {
        if (androidx.camera.core.internal.compat.quirk.b.b(LowMemoryQuirk.class) != null) {
            this.f4324a = androidx.camera.core.impl.utils.executor.c.i(executor);
        } else {
            this.f4324a = executor;
        }
        this.f4325b = xVar;
        this.f4336m = t2Var;
        this.f4337n = t2Var.b(IncorrectJpegMetadataQuirk.class);
    }
}