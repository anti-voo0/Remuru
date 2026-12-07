package androidx.camera.core.imagecapture;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Rect;
import androidx.camera.core.ImageCaptureException;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: JpegBytes2CroppedBitmap.java */
/* JADX INFO: loaded from: classes.dex */
final class a0 implements androidx.camera.core.processing.a0<androidx.camera.core.processing.b0<byte[]>, androidx.camera.core.processing.b0<Bitmap>> {
    a0() {
    }

    @androidx.annotation.o0
    private Bitmap b(@androidx.annotation.o0 byte[] bArr, @androidx.annotation.o0 Rect rect) throws ImageCaptureException {
        try {
            return BitmapRegionDecoder.newInstance(bArr, 0, bArr.length, false).decodeRegion(rect, new BitmapFactory.Options());
        } catch (IOException e10) {
            throw new ImageCaptureException(1, "Failed to decode JPEG.", e10);
        }
    }

    @Override // androidx.camera.core.processing.a0
    @androidx.annotation.o0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public androidx.camera.core.processing.b0<Bitmap> apply(@androidx.annotation.o0 androidx.camera.core.processing.b0<byte[]> b0Var) throws ImageCaptureException {
        Rect rectB = b0Var.b();
        Bitmap bitmapB = b(b0Var.c(), rectB);
        androidx.camera.core.impl.utils.j jVarD = b0Var.d();
        Objects.requireNonNull(jVarD);
        return androidx.camera.core.processing.b0.j(bitmapB, jVarD, new Rect(0, 0, bitmapB.getWidth(), bitmapB.getHeight()), b0Var.f(), androidx.camera.core.impl.utils.y.B(b0Var.g(), rectB), b0Var.a());
    }
}