package androidx.camera.camera2.internal;

import androidx.camera.camera2.internal.f1;
import androidx.camera.core.impl.u0;

/* JADX INFO: compiled from: Camera2CaptureOptionUnpacker.java */
/* JADX INFO: loaded from: classes.dex */
class g1 implements u0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final g1 f3527a = new g1();

    g1() {
    }

    @Override // androidx.camera.core.impl.u0.b
    @androidx.annotation.s0(markerClass = {androidx.camera.camera2.interop.n.class})
    public void a(@androidx.annotation.o0 androidx.camera.core.impl.s3<?> s3Var, @androidx.annotation.o0 u0.a aVar) {
        androidx.camera.core.impl.u0 u0VarV = s3Var.V(null);
        androidx.camera.core.impl.w0 w0VarQ0 = androidx.camera.core.impl.m2.q0();
        int iK = androidx.camera.core.impl.u0.b().k();
        if (u0VarV != null) {
            iK = u0VarV.k();
            aVar.a(u0VarV.c());
            w0VarQ0 = u0VarV.g();
        }
        aVar.w(w0VarQ0);
        androidx.camera.camera2.impl.a aVar2 = new androidx.camera.camera2.impl.a(s3Var);
        aVar.z(aVar2.u0(iK));
        aVar.c(g3.f(aVar2.x0(new f1.b())));
        aVar.e(aVar2.s0());
    }
}