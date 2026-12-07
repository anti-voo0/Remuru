package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.annotation.o0;
import androidx.camera.camera2.internal.compat.w;
import androidx.camera.core.impl.q2;

/* JADX INFO: loaded from: classes.dex */
public class LegacyCameraSurfaceCleanupQuirk implements q2 {
    static boolean e(@o0 w wVar) {
        Integer num = (Integer) wVar.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        return num != null && num.intValue() == 2;
    }

    static boolean f(@o0 w wVar) {
        return Build.VERSION.SDK_INT < 29 && e(wVar);
    }
}