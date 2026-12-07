package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.camera.camera2.internal.compat.w;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class ImageCaptureWashedOutImageQuirk implements UseTorchAsFlashQuirk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @m1
    public static final List<String> f3372a = Arrays.asList("SM-G9300", "SM-G930R", "SM-G930A", "SM-G930V", "SM-G930T", "SM-G930U", "SM-G930P", "SM-SC02H", "SM-SCV33", "SM-G9350", "SM-G935R", "SM-G935A", "SM-G935V", "SM-G935T", "SM-G935U", "SM-G935P");

    static boolean e(@o0 w wVar) {
        return f3372a.contains(Build.MODEL.toUpperCase(Locale.US)) && ((Integer) wVar.a(CameraCharacteristics.LENS_FACING)).intValue() == 1;
    }
}