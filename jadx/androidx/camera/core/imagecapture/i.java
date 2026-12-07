package androidx.camera.core.imagecapture;

import android.graphics.Bitmap;
import android.os.Build;
import androidx.camera.core.ImageCaptureException;
import java.io.ByteArrayOutputStream;
import java.util.Objects;

/* JADX INFO: compiled from: Bitmap2JpegBytes.java */
/* JADX INFO: loaded from: classes.dex */
class i implements androidx.camera.core.processing.a0<b, androidx.camera.core.processing.b0<byte[]>> {

    /* JADX INFO: compiled from: Bitmap2JpegBytes.java */
    @androidx.annotation.x0(34)
    private static class a {
        private a() {
        }

        static boolean a(@androidx.annotation.o0 Bitmap bitmap) {
            return bitmap.hasGainmap();
        }
    }

    /* JADX INFO: compiled from: Bitmap2JpegBytes.java */
    @r5.c
    static abstract class b {
        b() {
        }

        @androidx.annotation.o0
        static b c(@androidx.annotation.o0 androidx.camera.core.processing.b0<Bitmap> b0Var, int i10) {
            return new androidx.camera.core.imagecapture.a(b0Var, i10);
        }

        abstract int a();

        abstract androidx.camera.core.processing.b0<Bitmap> b();
    }

    i() {
    }

    private static int b(@androidx.annotation.o0 Bitmap bitmap) {
        return (Build.VERSION.SDK_INT < 34 || !a.a(bitmap)) ? 256 : 4101;
    }

    @Override // androidx.camera.core.processing.a0
    @androidx.annotation.o0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public androidx.camera.core.processing.b0<byte[]> apply(@androidx.annotation.o0 b bVar) throws ImageCaptureException {
        androidx.camera.core.processing.b0<Bitmap> b0VarB = bVar.b();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        b0VarB.c().compress(Bitmap.CompressFormat.JPEG, bVar.a(), byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        androidx.camera.core.impl.utils.j jVarD = b0VarB.d();
        Objects.requireNonNull(jVarD);
        return androidx.camera.core.processing.b0.m(byteArray, jVarD, b(b0VarB.c()), b0VarB.h(), b0VarB.b(), b0VarB.f(), b0VarB.g(), b0VarB.a());
    }
}