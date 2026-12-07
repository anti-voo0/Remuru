package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.annotation.o0;
import androidx.camera.camera2.internal.compat.w;
import androidx.camera.core.impl.q2;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class ImageCaptureFailWithAutoFlashQuirk implements q2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List<String> f3367a = Arrays.asList("sm-j700f", "sm-j710f");

    static boolean e(@o0 w wVar) {
        return f3367a.contains(Build.MODEL.toLowerCase(Locale.US)) && ((Integer) wVar.a(CameraCharacteristics.LENS_FACING)).intValue() == 0;
    }
}