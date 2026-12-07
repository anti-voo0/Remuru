package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.q2;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class InvalidVideoProfilesQuirk implements q2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List<String> f3374a = Arrays.asList("pixel 4", "pixel 4a", "pixel 4a (5g)", "pixel 4 xl", "pixel 5", "pixel 5a", "pixel 6", "pixel 6a", "pixel 6 pro", "pixel 7", "pixel 7 pro");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<String> f3375b = Arrays.asList("cph2417", "cph2451");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final List<String> f3376c = Arrays.asList("cph2437", "cph2525", "pht110");

    private static boolean e() {
        return Build.VERSION.SDK_INT == 33;
    }

    private static boolean f() {
        return g() && e();
    }

    private static boolean g() {
        return f3375b.contains(Build.MODEL.toLowerCase(Locale.ROOT));
    }

    private static boolean h() {
        return i() && e();
    }

    private static boolean i() {
        return f3376c.contains(Build.MODEL.toLowerCase(Locale.ROOT));
    }

    private static boolean j() {
        return q() || o();
    }

    private static boolean k() {
        return l() && j();
    }

    private static boolean l() {
        return f3374a.contains(Build.MODEL.toLowerCase(Locale.ROOT));
    }

    private static boolean m() {
        return "samsung".equalsIgnoreCase(Build.BRAND) && q();
    }

    private static boolean n() {
        String str = Build.BRAND;
        if ("redmi".equalsIgnoreCase(str) || "xiaomi".equalsIgnoreCase(str)) {
            return p() || q();
        }
        return false;
    }

    private static boolean o() {
        return Build.ID.toLowerCase(Locale.ROOT).startsWith("td1a");
    }

    private static boolean p() {
        return Build.ID.toLowerCase(Locale.ROOT).startsWith("tkq1");
    }

    private static boolean q() {
        return Build.ID.toLowerCase(Locale.ROOT).startsWith("tp1a");
    }

    static boolean r() {
        return m() || k() || n() || f() || h();
    }
}