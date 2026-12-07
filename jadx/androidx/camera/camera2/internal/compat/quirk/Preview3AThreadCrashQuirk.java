package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.q2;

/* JADX INFO: loaded from: classes.dex */
public class Preview3AThreadCrashQuirk implements q2 {
    static boolean e() {
        return "samsungexynos7870".equalsIgnoreCase(Build.HARDWARE);
    }
}