package androidx.camera.camera2.internal;

import android.util.Size;
import androidx.camera.camera2.internal.a3;
import androidx.camera.camera2.internal.f1;
import androidx.camera.camera2.internal.y2;
import androidx.camera.core.impl.z2;

/* JADX INFO: compiled from: Camera2SessionOptionUnpacker.java */
/* JADX INFO: loaded from: classes.dex */
final class v2 implements z2.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final v2 f3922a = new v2();

    v2() {
    }

    @Override // androidx.camera.core.impl.z2.e
    @androidx.annotation.s0(markerClass = {androidx.camera.camera2.interop.n.class})
    public void a(@androidx.annotation.o0 Size size, @androidx.annotation.o0 androidx.camera.core.impl.s3<?> s3Var, @androidx.annotation.o0 z2.b bVar) {
        androidx.camera.core.impl.z2 z2VarN = s3Var.n(null);
        androidx.camera.core.impl.w0 w0VarQ0 = androidx.camera.core.impl.m2.q0();
        int iQ = androidx.camera.core.impl.z2.b().q();
        if (z2VarN != null) {
            iQ = z2VarN.q();
            bVar.b(z2VarN.c());
            bVar.d(z2VarN.m());
            bVar.c(z2VarN.k());
            w0VarQ0 = z2VarN.g();
        }
        bVar.x(w0VarQ0);
        if (s3Var instanceof androidx.camera.core.impl.p2) {
            androidx.camera.camera2.internal.compat.workaround.o.b(size, bVar);
        }
        androidx.camera.camera2.impl.a aVar = new androidx.camera.camera2.impl.a(s3Var);
        bVar.C(aVar.u0(iQ));
        bVar.f(aVar.v0(new a3.b()));
        bVar.l(aVar.y0(new y2.b()));
        bVar.e(g3.f(aVar.x0(new f1.b())));
        bVar.D(s3Var.v());
        bVar.A(s3Var.x());
        androidx.camera.core.impl.h2 h2VarS0 = androidx.camera.core.impl.h2.s0();
        h2VarS0.U(androidx.camera.camera2.impl.a.U, aVar.w0(null));
        h2VarS0.U(androidx.camera.camera2.impl.a.P, Long.valueOf(aVar.z0(-1L)));
        bVar.g(h2VarS0);
        bVar.g(aVar.s0());
    }
}