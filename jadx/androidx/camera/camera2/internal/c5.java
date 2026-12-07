package androidx.camera.camera2.internal;

import android.graphics.SurfaceTexture;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.t3;
import androidx.camera.core.impl.z2;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: MeteringRepeatingSession.java */
/* JADX INFO: loaded from: classes.dex */
class c5 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f3195h = "MeteringRepeating";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f3196i = 34;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DeferrableSurface f3197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    private androidx.camera.core.impl.z2 f3198b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.o0
    private final Size f3200d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.q0
    private final c f3202f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.o0
    private final androidx.camera.camera2.internal.compat.workaround.w f3201e = new androidx.camera.camera2.internal.compat.workaround.w();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.q0
    private z2.c f3203g = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.o0
    private final b f3199c = new b();

    /* JADX INFO: compiled from: MeteringRepeatingSession.java */
    class a implements androidx.camera.core.impl.utils.futures.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Surface f3204a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ SurfaceTexture f3205b;

        a(Surface surface, SurfaceTexture surfaceTexture) {
            this.f3204a = surface;
            this.f3205b = surfaceTexture;
        }

        @Override // androidx.camera.core.impl.utils.futures.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(@androidx.annotation.q0 Void r12) {
            this.f3204a.release();
            this.f3205b.release();
        }

        @Override // androidx.camera.core.impl.utils.futures.c
        public void onFailure(@androidx.annotation.o0 Throwable th) {
            throw new IllegalStateException("Future should never fail. Did it get completed by GC?", th);
        }
    }

    /* JADX INFO: compiled from: MeteringRepeatingSession.java */
    private static class b implements androidx.camera.core.impl.s3<androidx.camera.core.t3> {

        @androidx.annotation.o0
        private final androidx.camera.core.impl.w0 M;

        b() {
            androidx.camera.core.impl.h2 h2VarS0 = androidx.camera.core.impl.h2.s0();
            h2VarS0.U(androidx.camera.core.impl.s3.f4659z, new v2());
            h2VarS0.U(androidx.camera.core.impl.t1.f4661j, 34);
            p0(h2VarS0);
            this.M = h2VarS0;
        }

        private void p0(androidx.camera.core.impl.h2 h2Var) {
            h2Var.U(androidx.camera.core.internal.m.K, c5.class);
            h2Var.U(androidx.camera.core.internal.m.J, c5.class.getCanonicalName() + "-" + UUID.randomUUID());
        }

        @Override // androidx.camera.core.impl.u2
        @androidx.annotation.o0
        public androidx.camera.core.impl.w0 getConfig() {
            return this.M;
        }

        @Override // androidx.camera.core.impl.s3
        @androidx.annotation.o0
        public t3.b l0() {
            return t3.b.METERING_REPEATING;
        }
    }

    /* JADX INFO: compiled from: MeteringRepeatingSession.java */
    interface c {
        void a();
    }

    c5(@androidx.annotation.o0 androidx.camera.camera2.internal.compat.w wVar, @androidx.annotation.o0 v3 v3Var, @androidx.annotation.q0 c cVar) {
        this.f3202f = cVar;
        Size sizeG = g(wVar, v3Var);
        this.f3200d = sizeG;
        androidx.camera.core.j2.a("MeteringRepeating", "MeteringSession SurfaceTexture size: " + sizeG);
        this.f3198b = d();
    }

    public static /* synthetic */ void a(c5 c5Var, androidx.camera.core.impl.z2 z2Var, z2.g gVar) {
        c5Var.f3198b = c5Var.d();
        c cVar = c5Var.f3202f;
        if (cVar != null) {
            cVar.a();
        }
    }

    @androidx.annotation.o0
    private Size g(@androidx.annotation.o0 androidx.camera.camera2.internal.compat.w wVar, @androidx.annotation.o0 v3 v3Var) {
        Size[] sizeArrC = wVar.c().c(34);
        if (sizeArrC == null) {
            androidx.camera.core.j2.c("MeteringRepeating", "Can not get output size list.");
            return new Size(0, 0);
        }
        Size[] sizeArrA = this.f3201e.a(sizeArrC);
        List listAsList = Arrays.asList(sizeArrA);
        Collections.sort(listAsList, new b5());
        Size sizeF = v3Var.f();
        long jMin = Math.min(((long) sizeF.getWidth()) * ((long) sizeF.getHeight()), 307200L);
        int length = sizeArrA.length;
        Size size = null;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                break;
            }
            Size size2 = sizeArrA[i10];
            long width = ((long) size2.getWidth()) * ((long) size2.getHeight());
            if (width == jMin) {
                return size2;
            }
            if (width <= jMin) {
                i10++;
                size = size2;
            } else if (size != null) {
                return size;
            }
        }
        return (Size) listAsList.get(0);
    }

    void c() {
        androidx.camera.core.j2.a("MeteringRepeating", "MeteringRepeating clear!");
        DeferrableSurface deferrableSurface = this.f3197a;
        if (deferrableSurface != null) {
            deferrableSurface.d();
        }
        this.f3197a = null;
    }

    @androidx.annotation.o0
    androidx.camera.core.impl.z2 d() {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(this.f3200d.getWidth(), this.f3200d.getHeight());
        Surface surface = new Surface(surfaceTexture);
        z2.b bVarR = z2.b.r(this.f3199c, this.f3200d);
        bVarR.C(1);
        androidx.camera.core.impl.x1 x1Var = new androidx.camera.core.impl.x1(surface);
        this.f3197a = x1Var;
        androidx.camera.core.impl.utils.futures.n.j(x1Var.k(), new a(surface, surfaceTexture), androidx.camera.core.impl.utils.executor.c.b());
        bVarR.m(this.f3197a);
        z2.c cVar = this.f3203g;
        if (cVar != null) {
            cVar.b();
        }
        z2.c cVar2 = new z2.c(new z2.d() { // from class: androidx.camera.camera2.internal.a5
            @Override // androidx.camera.core.impl.z2.d
            public final void a(androidx.camera.core.impl.z2 z2Var, z2.g gVar) {
                c5.a(this.f3170a, z2Var, gVar);
            }
        });
        this.f3203g = cVar2;
        bVarR.v(cVar2);
        return bVarR.p();
    }

    @androidx.annotation.o0
    Size e() {
        return this.f3200d;
    }

    @androidx.annotation.o0
    String f() {
        return "MeteringRepeating";
    }

    @androidx.annotation.o0
    androidx.camera.core.impl.z2 h() {
        return this.f3198b;
    }

    @androidx.annotation.o0
    androidx.camera.core.impl.s3<?> i() {
        return this.f3199c;
    }
}