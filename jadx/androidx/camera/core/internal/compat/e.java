package androidx.camera.core.internal.compat;

import android.os.Build;

/* JADX INFO: compiled from: MediaActionSoundCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class e {
    private e() {
    }

    public static boolean a() {
        return Build.VERSION.SDK_INT >= 33 ? f.a() : g.a();
    }
}