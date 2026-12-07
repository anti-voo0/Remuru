package androidx.camera.core.internal.compat.quirk;

import android.os.Build;
import androidx.annotation.o0;
import androidx.camera.core.impl.q2;
import androidx.camera.core.impl.u0;
import androidx.camera.core.impl.w0;

/* JADX INFO: loaded from: classes.dex */
public final class ImageCaptureRotationOptionQuirk implements q2 {
    private static boolean e() {
        String str = Build.FINGERPRINT;
        if (str.startsWith("generic") || str.startsWith("unknown")) {
            return true;
        }
        String str2 = Build.MODEL;
        if (str2.contains("google_sdk") || str2.contains("Emulator") || str2.contains("Cuttlefish") || str2.contains("Android SDK built for x86") || Build.MANUFACTURER.contains("Genymotion")) {
            return true;
        }
        return (Build.BRAND.startsWith("generic") && Build.DEVICE.startsWith("generic")) || Build.PRODUCT.equals("google_sdk") || Build.HARDWARE.contains("ranchu");
    }

    private static boolean f() {
        e();
        return false;
    }

    private static boolean g() {
        return "HONOR".equalsIgnoreCase(Build.BRAND) && "STK-LX1".equalsIgnoreCase(Build.MODEL);
    }

    private static boolean h() {
        return "HUAWEI".equalsIgnoreCase(Build.BRAND) && "SNE-LX1".equalsIgnoreCase(Build.MODEL);
    }

    static boolean j() {
        if (h() || g()) {
            return true;
        }
        e();
        return false;
    }

    public boolean i(@o0 w0.a<?> aVar) {
        return aVar != u0.f4666j;
    }
}