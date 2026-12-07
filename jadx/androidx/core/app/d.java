package androidx.core.app;

import android.app.ActivityManager;
import androidx.annotation.w0;

/* JADX INFO: compiled from: ActivityManagerCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public final class d {
    private d() {
    }

    @w0(expression = "activityManager.isLowRamDevice()")
    @Deprecated
    public static boolean a(ActivityManager activityManager) {
        return activityManager.isLowRamDevice();
    }
}