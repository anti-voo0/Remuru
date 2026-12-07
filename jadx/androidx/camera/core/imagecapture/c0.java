package androidx.camera.core.imagecapture;

import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.c2;
import androidx.camera.core.c3;
import androidx.camera.core.g2;
import java.util.Objects;

/* JADX INFO: compiled from: JpegBytes2Image.java */
/* JADX INFO: loaded from: classes.dex */
public class c0 implements androidx.camera.core.processing.a0<androidx.camera.core.processing.b0<byte[]>, androidx.camera.core.processing.b0<c2>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f4270a = 2;

    @Override // androidx.camera.core.processing.a0
    @androidx.annotation.o0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public androidx.camera.core.processing.b0<c2> apply(@androidx.annotation.o0 androidx.camera.core.processing.b0<byte[]> b0Var) throws ImageCaptureException {
        c3 c3Var = new c3(g2.a(b0Var.h().getWidth(), b0Var.h().getHeight(), 256, 2));
        c2 c2VarE = ImageProcessingUtil.e(c3Var, b0Var.c());
        c3Var.l();
        Objects.requireNonNull(c2VarE);
        androidx.camera.core.impl.utils.j jVarD = b0Var.d();
        Objects.requireNonNull(jVarD);
        return androidx.camera.core.processing.b0.k(c2VarE, jVarD, b0Var.b(), b0Var.f(), b0Var.g(), b0Var.a());
    }
}