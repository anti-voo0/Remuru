package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import android.util.Pair;
import androidx.annotation.o0;
import androidx.camera.core.impl.q2;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class FlashAvailabilityBufferUnderflowQuirk implements q2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<Pair<String, String>> f3365a = new HashSet();

    static {
        e("sprd", "lemp");
        e("sprd", "DM20C");
    }

    private static void e(@o0 String str, @o0 String str2) {
        Set<Pair<String, String>> set = f3365a;
        Locale locale = Locale.US;
        set.add(new Pair<>(str.toLowerCase(locale), str2.toLowerCase(locale)));
    }

    static boolean f() {
        Set<Pair<String, String>> set = f3365a;
        String str = Build.MANUFACTURER;
        Locale locale = Locale.US;
        return set.contains(new Pair(str.toLowerCase(locale), Build.MODEL.toLowerCase(locale)));
    }
}