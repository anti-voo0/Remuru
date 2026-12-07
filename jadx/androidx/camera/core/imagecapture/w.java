package androidx.camera.core.imagecapture;

import android.graphics.Bitmap;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.c2;
import androidx.camera.core.c3;
import androidx.camera.core.g2;
import androidx.camera.core.internal.utils.ImageUtil;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Image2Bitmap.java */
/* JADX INFO: loaded from: classes.dex */
public class w implements androidx.camera.core.processing.a0<androidx.camera.core.processing.b0<c2>, Bitmap> {
    @Override // androidx.camera.core.processing.a0
    @androidx.annotation.o0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Bitmap apply(@androidx.annotation.o0 androidx.camera.core.processing.b0<c2> b0Var) throws Throwable {
        Bitmap bitmapR;
        c3 c3Var = null;
        try {
            try {
                if (b0Var.e() == 35) {
                    c2 c2VarC = b0Var.c();
                    boolean z10 = b0Var.f() % org.objectweb.asm.w.f117711o3 != 0;
                    c3 c3Var2 = new c3(g2.a(z10 ? c2VarC.getHeight() : c2VarC.getWidth(), z10 ? c2VarC.getWidth() : c2VarC.getHeight(), 1, 2));
                    try {
                        c2 c2VarG = ImageProcessingUtil.g(c2VarC, c3Var2, ByteBuffer.allocateDirect(c2VarC.getWidth() * c2VarC.getHeight() * 4), b0Var.f(), false);
                        c2VarC.close();
                        if (c2VarG == null) {
                            throw new ImageCaptureException(0, "Can't covert YUV to RGB", null);
                        }
                        bitmapR = ImageUtil.c(c2VarG);
                        c2VarG.close();
                        c3Var = c3Var2;
                    } catch (UnsupportedOperationException e10) {
                        e = e10;
                        throw new ImageCaptureException(0, "Can't convert " + (b0Var.e() == 35 ? "YUV" : "JPEG") + " to bitmap", e);
                    } catch (Throwable th) {
                        th = th;
                        c3Var = c3Var2;
                        if (c3Var != null) {
                            c3Var.close();
                        }
                        throw th;
                    }
                } else {
                    if (b0Var.e() != 256) {
                        throw new IllegalArgumentException("Invalid postview image format : " + b0Var.e());
                    }
                    c2 c2VarC2 = b0Var.c();
                    Bitmap bitmapC = ImageUtil.c(c2VarC2);
                    c2VarC2.close();
                    bitmapR = ImageUtil.r(bitmapC, b0Var.f());
                }
                if (c3Var != null) {
                    c3Var.close();
                }
                return bitmapR;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (UnsupportedOperationException e11) {
            e = e11;
        }
    }
}