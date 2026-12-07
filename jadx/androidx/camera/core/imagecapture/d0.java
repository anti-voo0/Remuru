package androidx.camera.core.imagecapture;

import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.c2;
import androidx.camera.core.d3;
import androidx.camera.core.h2;

/* JADX INFO: compiled from: JpegImage2Result.java */
/* JADX INFO: loaded from: classes.dex */
public class d0 implements androidx.camera.core.processing.a0<androidx.camera.core.processing.b0<c2>, c2> {
    @Override // androidx.camera.core.processing.a0
    @androidx.annotation.o0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public c2 apply(@androidx.annotation.o0 androidx.camera.core.processing.b0<c2> b0Var) throws ImageCaptureException {
        c2 c2VarC = b0Var.c();
        d3 d3Var = new d3(c2VarC, b0Var.h(), h2.f(c2VarC.l2().a(), c2VarC.l2().d(), b0Var.f(), b0Var.g()));
        d3Var.r3(b0Var.b());
        return d3Var;
    }
}