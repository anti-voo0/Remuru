package androidx.camera.core.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.q2;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class LowMemoryQuirk implements q2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<String> f5030a = new HashSet(Arrays.asList("SM-A520W", "MOTOG3"));

    static boolean e() {
        return f5030a.contains(Build.MODEL.toUpperCase(Locale.US));
    }
}