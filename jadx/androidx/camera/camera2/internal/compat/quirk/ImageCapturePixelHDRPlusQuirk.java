package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.q2;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ImageCapturePixelHDRPlusQuirk implements q2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List<String> f3371a = Arrays.asList("Pixel 2", "Pixel 2 XL", "Pixel 3", "Pixel 3 XL");

    static boolean e() {
        return f3371a.contains(Build.MODEL) && "Google".equals(Build.MANUFACTURER);
    }
}