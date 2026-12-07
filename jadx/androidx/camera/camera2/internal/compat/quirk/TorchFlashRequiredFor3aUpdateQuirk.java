package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.annotation.o0;
import androidx.camera.camera2.internal.compat.w;
import androidx.camera.camera2.internal.y;
import androidx.camera.core.impl.q2;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class TorchFlashRequiredFor3aUpdateQuirk implements q2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<String> f3383b = Arrays.asList("PIXEL 6A", "PIXEL 6 PRO", "PIXEL 7", "PIXEL 7A", "PIXEL 7 PRO", "PIXEL 8", "PIXEL 8 PRO");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final w f3384a;

    public TorchFlashRequiredFor3aUpdateQuirk(@o0 w wVar) {
        this.f3384a = wVar;
    }

    private static boolean e(@o0 w wVar) {
        return f() && i(wVar);
    }

    private static boolean f() {
        Iterator<String> it = f3383b.iterator();
        while (it.hasNext()) {
            if (Build.MODEL.toUpperCase(Locale.US).equals(it.next())) {
                return true;
            }
        }
        return false;
    }

    private static boolean g(@o0 w wVar) {
        return Build.VERSION.SDK_INT >= 28 && y.V(wVar, 5) == 5;
    }

    private static boolean i(@o0 w wVar) {
        return ((Integer) wVar.a(CameraCharacteristics.LENS_FACING)).intValue() == 0;
    }

    static boolean j(@o0 w wVar) {
        return e(wVar);
    }

    public boolean h() {
        return !g(this.f3384a);
    }
}