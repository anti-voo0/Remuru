package androidx.camera.camera2.internal.compat.workaround;

import android.annotation.SuppressLint;
import android.hardware.camera2.CaptureRequest;
import androidx.annotation.o0;
import androidx.annotation.s0;
import androidx.camera.camera2.impl.a;
import androidx.camera.camera2.internal.compat.quirk.ImageCapturePixelHDRPlusQuirk;

/* JADX INFO: compiled from: ImageCapturePixelHDRPlus.java */
/* JADX INFO: loaded from: classes.dex */
@s0(markerClass = {androidx.camera.camera2.interop.n.class})
public class j {
    @SuppressLint({"NewApi"})
    public void a(int i10, @o0 a.C0013a c0013a) {
        if (((ImageCapturePixelHDRPlusQuirk) androidx.camera.camera2.internal.compat.quirk.c.b(ImageCapturePixelHDRPlusQuirk.class)) == null) {
            return;
        }
        if (i10 == 0) {
            c0013a.l(CaptureRequest.CONTROL_ENABLE_ZSL, Boolean.TRUE);
        } else {
            if (i10 != 1) {
                return;
            }
            c0013a.l(CaptureRequest.CONTROL_ENABLE_ZSL, Boolean.FALSE);
        }
    }
}