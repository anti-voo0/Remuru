package androidx.camera.camera2.internal;

import androidx.camera.camera2.impl.a;
import androidx.camera.core.impl.u0;

/* JADX INFO: compiled from: ImageCaptureOptionUnpacker.java */
/* JADX INFO: loaded from: classes.dex */
final class x4 extends g1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final x4 f4021c = new x4(new androidx.camera.camera2.internal.compat.workaround.j());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    private final androidx.camera.camera2.internal.compat.workaround.j f4022b;

    private x4(@androidx.annotation.o0 androidx.camera.camera2.internal.compat.workaround.j jVar) {
        this.f4022b = jVar;
    }

    @Override // androidx.camera.camera2.internal.g1, androidx.camera.core.impl.u0.b
    public void a(@androidx.annotation.o0 androidx.camera.core.impl.s3<?> s3Var, @androidx.annotation.o0 u0.a aVar) {
        super.a(s3Var, aVar);
        if (!(s3Var instanceof androidx.camera.core.impl.q1)) {
            throw new IllegalArgumentException("config is not ImageCaptureConfig");
        }
        androidx.camera.core.impl.q1 q1Var = (androidx.camera.core.impl.q1) s3Var;
        a.C0013a c0013a = new a.C0013a();
        if (q1Var.g(androidx.camera.core.impl.q1.N)) {
            this.f4022b.a(q1Var.t0(), c0013a);
        }
        aVar.e(c0013a.build());
    }
}