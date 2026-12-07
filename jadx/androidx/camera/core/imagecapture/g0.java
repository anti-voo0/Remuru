package androidx.camera.core.imagecapture;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.c2;
import androidx.camera.core.imagecapture.p0;
import androidx.camera.core.impl.v;
import androidx.camera.core.internal.utils.ImageUtil;
import java.io.IOException;

/* JADX INFO: compiled from: ProcessingInput2Packet.java */
/* JADX INFO: loaded from: classes.dex */
final class g0 implements androidx.camera.core.processing.a0<p0.b, androidx.camera.core.processing.b0<c2>> {
    g0() {
    }

    private static androidx.camera.core.processing.b0<c2> b(@androidx.annotation.o0 q0 q0Var, @androidx.annotation.q0 androidx.camera.core.impl.utils.j jVar, @androidx.annotation.o0 c2 c2Var) {
        return androidx.camera.core.processing.b0.k(c2Var, jVar, q0Var.b(), q0Var.f(), q0Var.g(), d(c2Var));
    }

    private static androidx.camera.core.processing.b0<c2> c(@androidx.annotation.o0 q0 q0Var, @androidx.annotation.o0 androidx.camera.core.impl.utils.j jVar, @androidx.annotation.o0 c2 c2Var) {
        Size size = new Size(c2Var.getWidth(), c2Var.getHeight());
        int iF = q0Var.f() - jVar.w();
        Size sizeE = e(iF, size);
        Matrix matrixF = androidx.camera.core.impl.utils.y.f(new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight()), new RectF(0.0f, 0.0f, sizeE.getWidth(), sizeE.getHeight()), iF, false);
        return androidx.camera.core.processing.b0.l(c2Var, jVar, sizeE, f(q0Var.b(), matrixF), jVar.w(), g(q0Var.g(), matrixF), d(c2Var));
    }

    private static androidx.camera.core.impl.v d(@androidx.annotation.o0 c2 c2Var) {
        return c2Var.l2() instanceof androidx.camera.core.internal.d ? ((androidx.camera.core.internal.d) c2Var.l2()).f() : new v.a();
    }

    private static Size e(int i10, Size size) {
        return androidx.camera.core.impl.utils.y.j(androidx.camera.core.impl.utils.y.D(i10)) ? new Size(size.getHeight(), size.getWidth()) : size;
    }

    @androidx.annotation.o0
    private static Rect f(@androidx.annotation.o0 Rect rect, @androidx.annotation.o0 Matrix matrix) {
        RectF rectF = new RectF(rect);
        matrix.mapRect(rectF);
        rectF.sort();
        Rect rect2 = new Rect();
        rectF.round(rect2);
        return rect2;
    }

    @androidx.annotation.o0
    private static Matrix g(@androidx.annotation.o0 Matrix matrix, @androidx.annotation.o0 Matrix matrix2) {
        Matrix matrix3 = new Matrix(matrix);
        matrix3.postConcat(matrix2);
        return matrix3;
    }

    @Override // androidx.camera.core.processing.a0
    @androidx.annotation.o0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public androidx.camera.core.processing.b0<c2> apply(@androidx.annotation.o0 p0.b bVar) throws ImageCaptureException {
        androidx.camera.core.impl.utils.j jVarK;
        c2 c2VarA = bVar.a();
        q0 q0VarB = bVar.b();
        if (ImageUtil.n(c2VarA.getFormat())) {
            try {
                jVarK = androidx.camera.core.impl.utils.j.k(c2VarA);
                c2VarA.w1()[0].getBuffer().rewind();
            } catch (IOException e10) {
                throw new ImageCaptureException(1, "Failed to extract EXIF data.", e10);
            }
        } else {
            jVarK = null;
        }
        if (!z.f4402i.b(c2VarA)) {
            return b(q0VarB, jVarK, c2VarA);
        }
        androidx.core.util.t.m(jVarK, "JPEG image must have exif.");
        return c(q0VarB, jVarK, c2VarA);
    }
}