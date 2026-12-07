package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.q2;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class ZslDisablerQuirk implements q2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List<String> f3386a = Arrays.asList("SM-F936", "SM-S901U", "SM-S908U", "SM-S908U1");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<String> f3387b = Arrays.asList("MI 8");

    private static boolean e(List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (Build.MODEL.toUpperCase(Locale.US).startsWith(it.next())) {
                return true;
            }
        }
        return false;
    }

    private static boolean f() {
        return "samsung".equalsIgnoreCase(Build.BRAND) && e(f3386a);
    }

    private static boolean g() {
        return "xiaomi".equalsIgnoreCase(Build.BRAND) && e(f3387b);
    }

    static boolean h() {
        return f() || g();
    }
}