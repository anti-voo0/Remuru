package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.annotation.o0;
import androidx.camera.camera2.internal.compat.w;

/* JADX INFO: loaded from: classes.dex */
public class TemporalNoiseQuirk implements CaptureIntentPreviewQuirk {
    private static boolean e() {
        return "Pixel 8".equalsIgnoreCase(Build.MODEL);
    }

    static boolean f(@o0 w wVar) {
        return e() && ((Integer) wVar.a(CameraCharacteristics.LENS_FACING)).intValue() == 0;
    }
}