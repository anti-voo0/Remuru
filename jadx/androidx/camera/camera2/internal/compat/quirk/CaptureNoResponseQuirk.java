package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.annotation.o0;
import androidx.camera.camera2.internal.compat.w;
import androidx.camera.core.impl.q2;

/* JADX INFO: loaded from: classes.dex */
public class CaptureNoResponseQuirk implements q2 {
    static boolean e(@o0 w wVar) {
        String str = Build.HARDWARE;
        return ("samsungexynos7420".equalsIgnoreCase(str) || "universal7420".equalsIgnoreCase(str)) && ((Integer) wVar.a(CameraCharacteristics.LENS_FACING)).intValue() == 1;
    }
}