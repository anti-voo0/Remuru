package androidx.camera.core.processing;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.camera.core.ProcessingException;
import androidx.camera.core.g3;
import androidx.camera.core.impl.f3;
import androidx.camera.core.j2;
import androidx.camera.core.r3;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: SurfaceProcessorNode.java */
/* JADX INFO: loaded from: classes.dex */
public class v0 implements y<b, c> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f5438e = "SurfaceProcessorNode";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    final r0 f5439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    final androidx.camera.core.impl.i0 f5440b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.q0
    private c f5441c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.q0
    private b f5442d;

    /* JADX INFO: compiled from: SurfaceProcessorNode.java */
    class a implements androidx.camera.core.impl.utils.futures.c<g3> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n0 f5443a;

        a(n0 n0Var) {
            this.f5443a = n0Var;
        }

        @Override // androidx.camera.core.impl.utils.futures.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(@androidx.annotation.q0 g3 g3Var) {
            g3Var.getClass();
            try {
                v0.this.f5439a.c(g3Var);
            } catch (ProcessingException e10) {
                j2.d("SurfaceProcessorNode", "Failed to send SurfaceOutput to SurfaceProcessor.", e10);
            }
        }

        @Override // androidx.camera.core.impl.utils.futures.c
        public void onFailure(@androidx.annotation.o0 Throwable th) {
            if (this.f5443a.u() == 2 && (th instanceof CancellationException)) {
                j2.a("SurfaceProcessorNode", "Downstream VideoCapture failed to provide Surface.");
                return;
            }
            j2.r("SurfaceProcessorNode", "Downstream node failed to provide Surface. Target: " + z0.b(this.f5443a.u()), th);
        }
    }

    /* JADX INFO: compiled from: SurfaceProcessorNode.java */
    @r5.c
    public static abstract class b {
        @androidx.annotation.o0
        public static b c(@androidx.annotation.o0 n0 n0Var, @androidx.annotation.o0 List<androidx.camera.core.processing.util.h> list) {
            return new androidx.camera.core.processing.c(n0Var, list);
        }

        @androidx.annotation.o0
        public abstract List<androidx.camera.core.processing.util.h> a();

        @androidx.annotation.o0
        public abstract n0 b();
    }

    /* JADX INFO: compiled from: SurfaceProcessorNode.java */
    public static class c extends HashMap<androidx.camera.core.processing.util.h, n0> {
    }

    public v0(@androidx.annotation.o0 androidx.camera.core.impl.i0 i0Var, @androidx.annotation.o0 r0 r0Var) {
        this.f5440b = i0Var;
        this.f5439a = r0Var;
    }

    public static /* synthetic */ void c(Map map, r3.h hVar) {
        for (Map.Entry entry : map.entrySet()) {
            int iB = hVar.b() - ((androidx.camera.core.processing.util.h) entry.getKey()).c();
            if (((androidx.camera.core.processing.util.h) entry.getKey()).g()) {
                iB = -iB;
            }
            ((n0) entry.getValue()).E(androidx.camera.core.impl.utils.y.D(iB), -1);
        }
    }

    public static /* synthetic */ void d(v0 v0Var) {
        c cVar = v0Var.f5441c;
        if (cVar != null) {
            Iterator<n0> it = cVar.values().iterator();
            while (it.hasNext()) {
                it.next().i();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(@androidx.annotation.o0 n0 n0Var, Map.Entry<androidx.camera.core.processing.util.h, n0> entry) {
        n0 value = entry.getValue();
        androidx.camera.core.impl.utils.futures.n.j(value.j(entry.getKey().b(), g3.a.f(n0Var.t().e(), entry.getKey().a(), n0Var.v() ? this.f5440b : null, entry.getKey().c(), entry.getKey().g()), null), new a(value), androidx.camera.core.impl.utils.executor.c.f());
    }

    private void g(@androidx.annotation.o0 final n0 n0Var, @androidx.annotation.o0 Map<androidx.camera.core.processing.util.h, n0> map) {
        for (final Map.Entry<androidx.camera.core.processing.util.h, n0> entry : map.entrySet()) {
            e(n0Var, entry);
            entry.getValue().e(new Runnable() { // from class: androidx.camera.core.processing.s0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f5379a.e(n0Var, entry);
                }
            });
        }
    }

    private void h(@androidx.annotation.o0 n0 n0Var) {
        try {
            this.f5439a.b(n0Var.k(this.f5440b));
        } catch (ProcessingException e10) {
            j2.d("SurfaceProcessorNode", "Failed to send SurfaceRequest to SurfaceProcessor.", e10);
        }
    }

    @androidx.annotation.o0
    private n0 k(@androidx.annotation.o0 n0 n0Var, @androidx.annotation.o0 androidx.camera.core.processing.util.h hVar) {
        Rect rectX;
        Rect rectA = hVar.a();
        int iC = hVar.c();
        boolean zG = hVar.g();
        Matrix matrix = new Matrix(n0Var.s());
        Matrix matrixF = androidx.camera.core.impl.utils.y.f(new RectF(rectA), androidx.camera.core.impl.utils.y.y(hVar.d()), iC, zG);
        matrix.postConcat(matrixF);
        androidx.core.util.t.a(androidx.camera.core.impl.utils.y.l(androidx.camera.core.impl.utils.y.g(rectA, iC), false, hVar.d(), false));
        if (hVar.k()) {
            androidx.core.util.t.b(hVar.a().contains(n0Var.n()), String.format("Output crop rect %s must contain input crop rect %s", hVar.a(), n0Var.n()));
            rectX = new Rect();
            RectF rectF = new RectF(n0Var.n());
            matrixF.mapRect(rectF);
            rectF.round(rectX);
        } else {
            rectX = androidx.camera.core.impl.utils.y.x(hVar.d(), 0, 0);
        }
        Rect rect = rectX;
        f3.a aVarG = n0Var.t().g();
        aVarG.e(hVar.d());
        return new n0(hVar.e(), hVar.b(), aVarG.a(), matrix, false, rect, n0Var.r() - iC, -1, n0Var.z() != zG);
    }

    @androidx.annotation.o0
    public r0 f() {
        return this.f5439a;
    }

    void i(@androidx.annotation.o0 n0 n0Var, @androidx.annotation.o0 final Map<androidx.camera.core.processing.util.h, n0> map) {
        n0Var.f(new androidx.core.util.e() { // from class: androidx.camera.core.processing.t0
            @Override // androidx.core.util.e
            public final void accept(Object obj) {
                v0.c(map, (r3.h) obj);
            }
        });
    }

    @Override // androidx.camera.core.processing.y
    @androidx.annotation.o0
    @androidx.annotation.l0
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public c a(@androidx.annotation.o0 b bVar) {
        androidx.camera.core.impl.utils.x.c();
        this.f5442d = bVar;
        this.f5441c = new c();
        n0 n0VarB = bVar.b();
        for (androidx.camera.core.processing.util.h hVar : bVar.a()) {
            this.f5441c.put(hVar, k(n0VarB, hVar));
        }
        h(n0VarB);
        g(n0VarB, this.f5441c);
        i(n0VarB, this.f5441c);
        return this.f5441c;
    }

    @Override // androidx.camera.core.processing.y
    public void release() {
        this.f5439a.release();
        androidx.camera.core.impl.utils.x.g(new Runnable() { // from class: androidx.camera.core.processing.u0
            @Override // java.lang.Runnable
            public final void run() {
                v0.d(this.f5386a);
            }
        });
    }
}