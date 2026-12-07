package androidx.camera.core.imagecapture;

import android.graphics.Bitmap;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.c2;
import androidx.camera.core.internal.utils.ImageUtil;
import java.util.Objects;

/* JADX INFO: compiled from: BitmapEffect.java */
/* JADX INFO: loaded from: classes.dex */
public class j implements androidx.camera.core.processing.a0<androidx.camera.core.processing.b0<Bitmap>, androidx.camera.core.processing.b0<Bitmap>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.camera.core.processing.x f4305a;

    j(androidx.camera.core.processing.x xVar) {
        this.f4305a = xVar;
    }

    @Override // androidx.camera.core.processing.a0
    @androidx.annotation.o0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public androidx.camera.core.processing.b0<Bitmap> apply(@androidx.annotation.o0 androidx.camera.core.processing.b0<Bitmap> b0Var) throws ImageCaptureException {
        c2 c2VarA = this.f4305a.c(new androidx.camera.core.processing.u(new u0(b0Var), 1)).a();
        Objects.requireNonNull(c2VarA);
        Bitmap bitmapE = ImageUtil.e(c2VarA.w1(), c2VarA.getWidth(), c2VarA.getHeight());
        androidx.camera.core.impl.utils.j jVarD = b0Var.d();
        Objects.requireNonNull(jVarD);
        return androidx.camera.core.processing.b0.j(bitmapE, jVarD, b0Var.b(), b0Var.f(), b0Var.g(), b0Var.a());
    }
}