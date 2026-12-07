package androidx.core.view.accessibility;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityRecord;
import androidx.annotation.c1;
import androidx.annotation.w0;
import androidx.annotation.x0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: AccessibilityEventCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public final class b {
    public static final int A = 64;
    public static final int B = 128;
    public static final int C = 256;
    public static final int D = 512;
    public static final int E = 1024;
    public static final int F = 2048;
    public static final int G = 4096;
    public static final int H = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    public static final int f43705a = 128;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public static final int f43706b = 256;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public static final int f43707c = 512;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Deprecated
    public static final int f43708d = 1024;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Deprecated
    public static final int f43709e = 2048;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Deprecated
    public static final int f43710f = 4096;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Deprecated
    public static final int f43711g = 8192;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f43712h = 16384;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f43713i = 32768;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f43714j = 65536;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f43715k = 131072;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f43716l = 262144;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f43717m = 524288;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f43718n = 1048576;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f43719o = 2097152;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f43720p = 4194304;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f43721q = 8388608;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f43722r = 16777216;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f43723s = 67108864;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f43724t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f43725u = 1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f43726v = 2;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f43727w = 4;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f43728x = 8;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f43729y = 16;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f43730z = 32;

    /* JADX INFO: compiled from: AccessibilityEventCompat.java */
    @x0(34)
    static class a {
        private a() {
        }

        static boolean a(AccessibilityEvent accessibilityEvent) {
            return accessibilityEvent.isAccessibilityDataSensitive();
        }

        static void b(AccessibilityEvent accessibilityEvent, boolean z10) {
            accessibilityEvent.setAccessibilityDataSensitive(z10);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.accessibility.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AccessibilityEventCompat.java */
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC0366b {
    }

    private b() {
    }

    @w0(expression = "event.appendRecord(record)")
    @Deprecated
    public static void a(AccessibilityEvent accessibilityEvent, h0 h0Var) {
        accessibilityEvent.appendRecord((AccessibilityRecord) h0Var.g());
    }

    @Deprecated
    public static h0 b(AccessibilityEvent accessibilityEvent) {
        return new h0(accessibilityEvent);
    }

    @w0(expression = "event.getAction()")
    @Deprecated
    public static int c(AccessibilityEvent accessibilityEvent) {
        return accessibilityEvent.getAction();
    }

    @w0(expression = "event.getContentChangeTypes()")
    @SuppressLint({"WrongConstant"})
    @Deprecated
    public static int d(AccessibilityEvent accessibilityEvent) {
        return accessibilityEvent.getContentChangeTypes();
    }

    @w0(expression = "event.getMovementGranularity()")
    @Deprecated
    public static int e(AccessibilityEvent accessibilityEvent) {
        return accessibilityEvent.getMovementGranularity();
    }

    @Deprecated
    public static h0 f(AccessibilityEvent accessibilityEvent, int i10) {
        return new h0(accessibilityEvent.getRecord(i10));
    }

    @w0(expression = "event.getRecordCount()")
    @Deprecated
    public static int g(AccessibilityEvent accessibilityEvent) {
        return accessibilityEvent.getRecordCount();
    }

    public static boolean h(AccessibilityEvent accessibilityEvent) {
        if (Build.VERSION.SDK_INT >= 34) {
            return a.a(accessibilityEvent);
        }
        return false;
    }

    public static void i(AccessibilityEvent accessibilityEvent, boolean z10) {
        if (Build.VERSION.SDK_INT >= 34) {
            a.b(accessibilityEvent, z10);
        }
    }

    @w0(expression = "event.setAction(action)")
    @Deprecated
    public static void j(AccessibilityEvent accessibilityEvent, int i10) {
        accessibilityEvent.setAction(i10);
    }

    @w0(expression = "event.setContentChangeTypes(changeTypes)")
    @Deprecated
    public static void k(AccessibilityEvent accessibilityEvent, int i10) {
        accessibilityEvent.setContentChangeTypes(i10);
    }

    @w0(expression = "event.setMovementGranularity(granularity)")
    @Deprecated
    public static void l(AccessibilityEvent accessibilityEvent, int i10) {
        accessibilityEvent.setMovementGranularity(i10);
    }
}