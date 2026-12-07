package androidx.core.hardware.display;

import android.annotation.SuppressLint;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.view.Display;
import androidx.annotation.c1;
import androidx.annotation.m1;
import java.util.Objects;

/* JADX INFO: compiled from: DisplayManagerCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @c1({c1.a.LIBRARY})
    @m1
    static final int f43040c = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f43043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @c1({c1.a.LIBRARY})
    @m1
    static final String f43039b = "android.hardware.display.category.ALL_INCLUDING_DISABLED";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f43041d = "android.hardware.display.category.PRESENTATION";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @b
    public static final String f43042e = "android.hardware.display.category.BUILT_IN_DISPLAYS";

    private a(Context context) {
        this.f43043a = context;
    }

    private static Display[] a(DisplayManager displayManager) {
        Display[] displays = Build.VERSION.SDK_INT >= 32 ? displayManager.getDisplays("android.hardware.display.category.ALL_INCLUDING_DISABLED") : displayManager.getDisplays();
        Display[] displayArr = new Display[g(1, displays)];
        int i10 = 0;
        for (Display display : displays) {
            if (1 == f(display)) {
                displayArr[i10] = display;
                i10++;
            }
        }
        return displayArr;
    }

    public static a e(Context context) {
        return new a(context);
    }

    @c1({c1.a.LIBRARY})
    @SuppressLint({"BanUncheckedReflection"})
    @m1
    static int f(Display display) {
        try {
            Object objInvoke = Display.class.getMethod("getType", null).invoke(display, null);
            Objects.requireNonNull(objInvoke);
            return ((Integer) objInvoke).intValue();
        } catch (NoSuchMethodException unused) {
            return 0;
        } catch (Exception e10) {
            throw new RuntimeException(e10);
        }
    }

    private static int g(int i10, Display[] displayArr) {
        int i11 = 0;
        for (Display display : displayArr) {
            if (i10 == f(display)) {
                i11++;
            }
        }
        return i11;
    }

    public Display b(int i10) {
        return ((DisplayManager) this.f43043a.getSystemService("display")).getDisplay(i10);
    }

    public Display[] c() {
        return ((DisplayManager) this.f43043a.getSystemService("display")).getDisplays();
    }

    public Display[] d(String str) {
        return "android.hardware.display.category.BUILT_IN_DISPLAYS".equals(str) ? a((DisplayManager) this.f43043a.getSystemService("display")) : ((DisplayManager) this.f43043a.getSystemService("display")).getDisplays(str);
    }
}