package androidx.camera.core.imagecapture;

import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.c2;
import androidx.camera.core.impl.t2;
import androidx.camera.core.internal.utils.ImageUtil;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: Image2JpegBytes.java */
/* JADX INFO: loaded from: classes.dex */
final class x implements androidx.camera.core.processing.a0<a, androidx.camera.core.processing.b0<byte[]>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.camera.core.internal.compat.workaround.d f4395a;

    /* JADX INFO: compiled from: Image2JpegBytes.java */
    @r5.c
    static abstract class a {
        a() {
        }

        @androidx.annotation.o0
        static a c(@androidx.annotation.o0 androidx.camera.core.processing.b0<c2> b0Var, int i10) {
            return new c(b0Var, i10);
        }

        abstract int a();

        abstract androidx.camera.core.processing.b0<c2> b();
    }

    x(@androidx.annotation.o0 t2 t2Var) {
        this.f4395a = new androidx.camera.core.internal.compat.workaround.d(t2Var);
    }

    private static androidx.camera.core.impl.utils.j b(@androidx.annotation.o0 byte[] bArr) throws ImageCaptureException {
        try {
            return androidx.camera.core.impl.utils.j.l(new ByteArrayInputStream(bArr));
        } catch (IOException e10) {
            throw new ImageCaptureException(0, "Failed to extract Exif from YUV-generated JPEG", e10);
        }
    }

    private androidx.camera.core.processing.b0<byte[]> c(@androidx.annotation.o0 a aVar, int i10) {
        androidx.camera.core.processing.b0<c2> b0VarB = aVar.b();
        byte[] bArrA = this.f4395a.a(b0VarB.c());
        androidx.camera.core.impl.utils.j jVarD = b0VarB.d();
        Objects.requireNonNull(jVarD);
        return androidx.camera.core.processing.b0.m(bArrA, jVarD, i10, b0VarB.h(), b0VarB.b(), b0VarB.f(), b0VarB.g(), b0VarB.a());
    }

    private androidx.camera.core.processing.b0<byte[]> d(@androidx.annotation.o0 a aVar) throws ImageCaptureException {
        androidx.camera.core.processing.b0<c2> b0VarB = aVar.b();
        c2 c2VarC = b0VarB.c();
        Rect rectB = b0VarB.b();
        try {
            byte[] bArrV = ImageUtil.v(c2VarC, rectB, aVar.a(), b0VarB.f());
            return androidx.camera.core.processing.b0.m(bArrV, b(bArrV), 256, new Size(rectB.width(), rectB.height()), new Rect(0, 0, rectB.width(), rectB.height()), b0VarB.f(), androidx.camera.core.impl.utils.y.B(b0VarB.g(), rectB), b0VarB.a());
        } catch (ImageUtil.CodecFailedException e10) {
            throw new ImageCaptureException(1, "Failed to encode the image to JPEG.", e10);
        }
    }

    @Override // androidx.camera.core.processing.a0
    @androidx.annotation.o0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public androidx.camera.core.processing.b0<byte[]> apply(@androidx.annotation.o0 a aVar) throws ImageCaptureException {
        androidx.camera.core.processing.b0<byte[]> b0VarD;
        try {
            int iE = aVar.b().e();
            if (iE != 35) {
                if (iE != 256 && iE != 4101) {
                    throw new IllegalArgumentException("Unexpected format: " + iE);
                }
                b0VarD = c(aVar, iE);
            } else {
                b0VarD = d(aVar);
            }
            aVar.b().c().close();
            return b0VarD;
        } catch (Throwable th) {
            aVar.b().c().close();
            throw th;
        }
    }
}