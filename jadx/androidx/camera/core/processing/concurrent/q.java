package androidx.camera.core.processing.concurrent;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.annotation.l0;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.camera.core.ProcessingException;
import androidx.camera.core.g3;
import androidx.camera.core.impl.f3;
import androidx.camera.core.impl.i0;
import androidx.camera.core.impl.utils.x;
import androidx.camera.core.j2;
import androidx.camera.core.processing.n0;
import androidx.camera.core.processing.r0;
import androidx.camera.core.processing.y;
import androidx.camera.core.processing.z0;
import androidx.core.util.t;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: DualSurfaceProcessorNode.java */
/* JADX INFO: loaded from: classes.dex */
public class q implements y<b, c> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f5270f = "DualSurfaceProcessorNode";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    final r0 f5271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    final i0 f5272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    final i0 f5273c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @q0
    private c f5274d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @q0
    private b f5275e;

    /* JADX INFO: compiled from: DualSurfaceProcessorNode.java */
    class a implements androidx.camera.core.impl.utils.futures.c<g3> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n0 f5276a;

        a(n0 n0Var) {
            this.f5276a = n0Var;
        }

        @Override // androidx.camera.core.impl.utils.futures.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(@q0 g3 g3Var) {
            g3Var.getClass();
            try {
                q.this.f5271a.c(g3Var);
            } catch (ProcessingException e10) {
                j2.d("DualSurfaceProcessorNode", "Failed to send SurfaceOutput to SurfaceProcessor.", e10);
            }
        }

        @Override // androidx.camera.core.impl.utils.futures.c
        public void onFailure(@o0 Throwable th) {
            if (this.f5276a.u() == 2 && (th instanceof CancellationException)) {
                j2.a("DualSurfaceProcessorNode", "Downstream VideoCapture failed to provide Surface.");
                return;
            }
            j2.r("DualSurfaceProcessorNode", "Downstream node failed to provide Surface. Target: " + z0.b(this.f5276a.u()), th);
        }
    }

    /* JADX INFO: compiled from: DualSurfaceProcessorNode.java */
    @r5.c
    public static abstract class b {
        @o0
        public static b d(@o0 n0 n0Var, @o0 n0 n0Var2, @o0 List<d> list) {
            return new androidx.camera.core.processing.concurrent.b(n0Var, n0Var2, list);
        }

        @o0
        public abstract List<d> a();

        @o0
        public abstract n0 b();

        @o0
        public abstract n0 c();
    }

    /* JADX INFO: compiled from: DualSurfaceProcessorNode.java */
    public static class c extends HashMap<d, n0> {
    }

    public q(@o0 i0 i0Var, @o0 i0 i0Var2, @o0 r0 r0Var) {
        this.f5272b = i0Var;
        this.f5273c = i0Var2;
        this.f5271a = r0Var;
    }

    public static /* synthetic */ void b(q qVar) {
        c cVar = qVar.f5274d;
        if (cVar != null) {
            Iterator<n0> it = cVar.values().iterator();
            while (it.hasNext()) {
                it.next().i();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(@o0 i0 i0Var, @o0 i0 i0Var2, @o0 n0 n0Var, @o0 n0 n0Var2, Map.Entry<d, n0> entry) {
        n0 value = entry.getValue();
        Size sizeE = n0Var.t().e();
        Rect rectA = entry.getKey().a().a();
        if (!n0Var.v()) {
            i0Var = null;
        }
        g3.a aVarF = g3.a.f(sizeE, rectA, i0Var, entry.getKey().a().c(), entry.getKey().a().g());
        Size sizeE2 = n0Var2.t().e();
        Rect rectA2 = entry.getKey().b().a();
        if (!n0Var2.v()) {
            i0Var2 = null;
        }
        androidx.camera.core.impl.utils.futures.n.j(value.j(entry.getKey().a().b(), aVarF, g3.a.f(sizeE2, rectA2, i0Var2, entry.getKey().b().c(), entry.getKey().b().g())), new a(value), androidx.camera.core.impl.utils.executor.c.f());
    }

    private void e(@o0 i0 i0Var, @o0 i0 i0Var2, @o0 n0 n0Var, @o0 n0 n0Var2, @o0 Map<d, n0> map) {
        for (final Map.Entry<d, n0> entry : map.entrySet()) {
            final i0 i0Var3 = i0Var;
            final i0 i0Var4 = i0Var2;
            final n0 n0Var3 = n0Var;
            final n0 n0Var4 = n0Var2;
            d(i0Var3, i0Var4, n0Var3, n0Var4, entry);
            entry.getValue().e(new Runnable() { // from class: androidx.camera.core.processing.concurrent.p
                @Override // java.lang.Runnable
                public final void run() {
                    this.f5264a.d(i0Var3, i0Var4, n0Var3, n0Var4, entry);
                }
            });
            i0Var = i0Var3;
            i0Var2 = i0Var4;
            n0Var = n0Var3;
            n0Var2 = n0Var4;
        }
    }

    private void f(@o0 i0 i0Var, @o0 n0 n0Var, @o0 Map<d, n0> map, boolean z10) {
        try {
            this.f5271a.b(n0Var.l(i0Var, z10));
        } catch (ProcessingException e10) {
            j2.d("DualSurfaceProcessorNode", "Failed to send SurfaceRequest to SurfaceProcessor.", e10);
        }
    }

    @o0
    private n0 h(@o0 n0 n0Var, @o0 androidx.camera.core.processing.util.h hVar) {
        Rect rectA = hVar.a();
        int iC = hVar.c();
        boolean zG = hVar.g();
        Matrix matrix = new Matrix();
        t.a(androidx.camera.core.impl.utils.y.l(androidx.camera.core.impl.utils.y.g(rectA, iC), false, hVar.d(), false));
        Rect rectX = androidx.camera.core.impl.utils.y.x(hVar.d(), 0, 0);
        f3.a aVarG = n0Var.t().g();
        aVarG.e(hVar.d());
        return new n0(hVar.e(), hVar.b(), aVarG.a(), matrix, false, rectX, n0Var.r() - iC, -1, n0Var.z() != zG);
    }

    @Override // androidx.camera.core.processing.y
    @o0
    @l0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public c a(@o0 b bVar) {
        x.c();
        this.f5275e = bVar;
        this.f5274d = new c();
        n0 n0VarB = this.f5275e.b();
        n0 n0VarC = this.f5275e.c();
        for (d dVar : this.f5275e.a()) {
            this.f5274d.put(dVar, h(n0VarB, dVar.a()));
        }
        f(this.f5272b, n0VarB, this.f5274d, true);
        f(this.f5273c, n0VarC, this.f5274d, false);
        e(this.f5272b, this.f5273c, n0VarB, n0VarC, this.f5274d);
        return this.f5274d;
    }

    @Override // androidx.camera.core.processing.y
    public void release() {
        this.f5271a.release();
        x.g(new Runnable() { // from class: androidx.camera.core.processing.concurrent.o
            @Override // java.lang.Runnable
            public final void run() {
                q.b(this.f5263a);
            }
        });
    }
}