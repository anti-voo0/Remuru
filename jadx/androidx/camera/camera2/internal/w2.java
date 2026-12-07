package androidx.camera.camera2.internal;

import android.content.Context;
import androidx.camera.core.impl.t3;
import androidx.camera.core.impl.u0;
import androidx.camera.core.impl.z2;

/* JADX INFO: compiled from: Camera2UseCaseConfigFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class w2 implements androidx.camera.core.impl.t3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final v3 f3943b;

    public w2(@androidx.annotation.o0 Context context) {
        this.f3943b = v3.c(context);
    }

    @Override // androidx.camera.core.impl.t3
    @androidx.annotation.o0
    public androidx.camera.core.impl.w0 a(@androidx.annotation.o0 t3.b bVar, int i10) {
        androidx.camera.core.impl.h2 h2VarS0 = androidx.camera.core.impl.h2.s0();
        z2.b bVar2 = new z2.b();
        bVar2.C(z5.b(bVar, i10));
        h2VarS0.U(androidx.camera.core.impl.s3.f4657x, bVar2.p());
        h2VarS0.U(androidx.camera.core.impl.s3.f4659z, v2.f3922a);
        u0.a aVar = new u0.a();
        aVar.z(z5.a(bVar, i10));
        h2VarS0.U(androidx.camera.core.impl.s3.f4658y, aVar.h());
        h2VarS0.U(androidx.camera.core.impl.s3.A, bVar == t3.b.IMAGE_CAPTURE ? x4.f4021c : g1.f3527a);
        if (bVar == t3.b.PREVIEW) {
            h2VarS0.U(androidx.camera.core.impl.u1.f4695t, this.f3943b.f());
        }
        h2VarS0.U(androidx.camera.core.impl.u1.f4690o, Integer.valueOf(this.f3943b.d(true).getRotation()));
        if (bVar == t3.b.VIDEO_CAPTURE || bVar == t3.b.STREAM_SHARING) {
            h2VarS0.U(androidx.camera.core.impl.s3.D, Boolean.TRUE);
        }
        return androidx.camera.core.impl.m2.r0(h2VarS0);
    }
}