package androidx.camera.core.imagecapture;

import android.util.Size;
import androidx.annotation.m1;
import androidx.camera.core.imagecapture.v;
import androidx.camera.core.imagecapture.z0;
import androidx.camera.core.impl.q1;
import androidx.camera.core.impl.u0;
import androidx.camera.core.impl.z2;
import androidx.camera.core.internal.utils.ImageUtil;
import androidx.camera.core.m2;
import androidx.camera.core.z0;
import com.google.common.util.concurrent.t1;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ImagePipeline.java */
/* JADX INFO: loaded from: classes.dex */
public class z {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final byte f4399f = 100;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final byte f4400g = 95;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static int f4401h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final androidx.camera.core.internal.compat.workaround.b f4402i = new androidx.camera.core.internal.compat.workaround.b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final q1 f4403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    private final androidx.camera.core.impl.u0 f4404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.o0
    private final v f4405c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.o0
    private final p0 f4406d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.o0
    private final v.c f4407e;

    @androidx.annotation.l0
    @m1
    public z(@androidx.annotation.o0 q1 q1Var, @androidx.annotation.o0 Size size) {
        this(q1Var, size, null, false, null, 35);
    }

    private l b(int i10, @androidx.annotation.o0 androidx.camera.core.impl.t0 t0Var, @androidx.annotation.o0 f1 f1Var, @androidx.annotation.o0 v0 v0Var) {
        ArrayList arrayList = new ArrayList();
        String strValueOf = String.valueOf(t0Var.hashCode());
        List<androidx.camera.core.impl.v0> listA = t0Var.a();
        Objects.requireNonNull(listA);
        for (androidx.camera.core.impl.v0 v0Var2 : listA) {
            u0.a aVar = new u0.a();
            aVar.z(this.f4404b.k());
            aVar.e(this.f4404b.g());
            aVar.a(f1Var.q());
            aVar.f(this.f4407e.k());
            aVar.x(p());
            if (ImageUtil.n(this.f4407e.d())) {
                if (f4402i.a()) {
                    aVar.d(androidx.camera.core.impl.u0.f4666j, Integer.valueOf(f1Var.o()));
                }
                aVar.d(androidx.camera.core.impl.u0.f4667k, Integer.valueOf(h(f1Var)));
            }
            aVar.e(v0Var2.a().g());
            aVar.g(strValueOf, 0);
            aVar.v(i10);
            aVar.c(this.f4407e.a());
            arrayList.add(aVar.h());
        }
        return new l(arrayList, v0Var);
    }

    @androidx.annotation.o0
    private androidx.camera.core.impl.t0 c() {
        androidx.camera.core.impl.t0 t0VarS0 = this.f4403a.s0(androidx.camera.core.h0.c());
        Objects.requireNonNull(t0VarS0);
        return t0VarS0;
    }

    @androidx.annotation.o0
    private q0 d(int i10, @androidx.annotation.o0 androidx.camera.core.impl.t0 t0Var, @androidx.annotation.o0 f1 f1Var, @androidx.annotation.o0 v0 v0Var, @androidx.annotation.o0 t1<Void> t1Var) {
        return new q0(t0Var, f1Var.m(), f1Var.i(), f1Var.o(), f1Var.k(), f1Var.p(), v0Var, t1Var, i10);
    }

    private int k() {
        Integer num = (Integer) this.f4403a.f(q1.Q, null);
        if (num != null) {
            return num.intValue();
        }
        Integer num2 = (Integer) this.f4403a.f(androidx.camera.core.impl.t1.f4661j, null);
        return (num2 == null || num2.intValue() != 4101) ? 256 : 4101;
    }

    private boolean p() {
        return this.f4407e.h() != null;
    }

    @androidx.annotation.l0
    public void a() {
        androidx.camera.core.impl.utils.x.c();
        this.f4405c.release();
        this.f4406d.getClass();
    }

    @androidx.annotation.o0
    @androidx.annotation.l0
    androidx.core.util.p<l, q0> e(@androidx.annotation.o0 f1 f1Var, @androidx.annotation.o0 v0 v0Var, @androidx.annotation.o0 t1<Void> t1Var) {
        androidx.camera.core.impl.utils.x.c();
        androidx.camera.core.impl.t0 t0VarC = c();
        int i10 = f4401h;
        f4401h = i10 + 1;
        return new androidx.core.util.p<>(b(i10, t0VarC, f1Var, v0Var), d(i10, t0VarC, f1Var, v0Var, t1Var));
    }

    @androidx.annotation.o0
    public z2.b f(@androidx.annotation.o0 Size size) {
        z2.b bVarR = z2.b.r(this.f4403a, size);
        bVarR.i(this.f4407e.k(), androidx.camera.core.m0.f5149n);
        if (this.f4407e.h() != null) {
            bVarR.z(this.f4407e.h());
        }
        return bVarR;
    }

    @m1
    public boolean g() {
        return this.f4405c.k().j() instanceof m2;
    }

    int h(@androidx.annotation.o0 f1 f1Var) {
        return ((f1Var.l() != null) && androidx.camera.core.impl.utils.y.i(f1Var.i(), this.f4407e.j())) ? f1Var.h() == 0 ? 100 : 95 : f1Var.k();
    }

    @androidx.annotation.l0
    public int i() {
        androidx.camera.core.impl.utils.x.c();
        return this.f4405c.i();
    }

    @androidx.annotation.o0
    @m1
    v j() {
        return this.f4405c;
    }

    @androidx.annotation.q0
    @m1
    public Size l() {
        return this.f4407e.g();
    }

    @androidx.annotation.o0
    @m1
    p0 m() {
        return this.f4406d;
    }

    @androidx.annotation.l0
    void n(@androidx.annotation.o0 z0.b bVar) {
        androidx.camera.core.impl.utils.x.c();
        this.f4407e.b().accept(bVar);
    }

    @androidx.annotation.l0
    public void o(@androidx.annotation.o0 z0.a aVar) {
        androidx.camera.core.impl.utils.x.c();
        this.f4405c.r(aVar);
    }

    @androidx.annotation.l0
    void q(@androidx.annotation.o0 q0 q0Var) {
        androidx.camera.core.impl.utils.x.c();
        this.f4407e.i().accept(q0Var);
    }

    @androidx.annotation.l0
    public z(@androidx.annotation.o0 q1 q1Var, @androidx.annotation.o0 Size size, @androidx.annotation.q0 androidx.camera.core.r rVar, boolean z10) {
        this(q1Var, size, rVar, z10, null, 35);
    }

    @androidx.annotation.l0
    public z(@androidx.annotation.o0 q1 q1Var, @androidx.annotation.o0 Size size, @androidx.annotation.q0 androidx.camera.core.r rVar, boolean z10, @androidx.annotation.q0 Size size2, int i10) {
        androidx.camera.core.impl.utils.x.c();
        this.f4403a = q1Var;
        this.f4404b = u0.a.j(q1Var).h();
        v vVar = new v();
        this.f4405c = vVar;
        Executor executorE = q1Var.E(androidx.camera.core.impl.utils.executor.c.d());
        Objects.requireNonNull(executorE);
        p0 p0Var = new p0(executorE, rVar != null ? new androidx.camera.core.processing.x(rVar) : null);
        this.f4406d = p0Var;
        v.c cVarN = v.c.n(size, q1Var.getInputFormat(), k(), z10, q1Var.y0(), size2, i10);
        this.f4407e = cVarN;
        p0Var.q(vVar.a(cVarN));
    }
}