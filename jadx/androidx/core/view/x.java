package androidx.core.view;

import android.annotation.SuppressLint;
import android.app.UiModeManager;
import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.text.TextUtils;
import android.view.Display;

/* JADX INFO: compiled from: DisplayCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f44311a = 3840;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f44312b = 2160;

    /* JADX INFO: compiled from: DisplayCompat.java */
    @androidx.annotation.x0(23)
    static class a {
        private a() {
        }

        static b a(Context context, Display display) {
            Display.Mode mode = display.getMode();
            Point pointA = x.a(context, display);
            return (pointA == null || d(mode, pointA)) ? new b(mode, true) : new b(mode, pointA);
        }

        @SuppressLint({"ArrayReturn"})
        public static b[] b(Context context, Display display) {
            Display.Mode[] supportedModes = display.getSupportedModes();
            b[] bVarArr = new b[supportedModes.length];
            Display.Mode mode = display.getMode();
            Point pointA = x.a(context, display);
            if (pointA == null || d(mode, pointA)) {
                for (int i10 = 0; i10 < supportedModes.length; i10++) {
                    bVarArr[i10] = new b(supportedModes[i10], e(supportedModes[i10], mode));
                }
            } else {
                for (int i11 = 0; i11 < supportedModes.length; i11++) {
                    bVarArr[i11] = e(supportedModes[i11], mode) ? new b(supportedModes[i11], pointA) : new b(supportedModes[i11], false);
                }
            }
            return bVarArr;
        }

        static boolean c(Display display) {
            Display.Mode mode = display.getMode();
            for (Display.Mode mode2 : display.getSupportedModes()) {
                if (mode.getPhysicalHeight() < mode2.getPhysicalHeight() || mode.getPhysicalWidth() < mode2.getPhysicalWidth()) {
                    return false;
                }
            }
            return true;
        }

        static boolean d(Display.Mode mode, Point point) {
            if (mode.getPhysicalWidth() == point.x && mode.getPhysicalHeight() == point.y) {
                return true;
            }
            return mode.getPhysicalWidth() == point.y && mode.getPhysicalHeight() == point.x;
        }

        static boolean e(Display.Mode mode, Display.Mode mode2) {
            return mode.getPhysicalWidth() == mode2.getPhysicalWidth() && mode.getPhysicalHeight() == mode2.getPhysicalHeight();
        }
    }

    private x() {
    }

    static Point a(Context context, Display display) {
        Point pointJ = Build.VERSION.SDK_INT < 28 ? j("sys.display-size", display) : j("vendor.display-size", display);
        if (pointJ != null) {
            return pointJ;
        }
        if (g(context) && a.c(display)) {
            return new Point(f44311a, f44312b);
        }
        return null;
    }

    private static Point b(Context context, Display display) {
        Point pointA = a(context, display);
        if (pointA != null) {
            return pointA;
        }
        Point point = new Point();
        display.getRealSize(point);
        return point;
    }

    public static b c(Context context, Display display) {
        return a.a(context, display);
    }

    @SuppressLint({"ArrayReturn"})
    public static b[] d(Context context, Display display) {
        return a.b(context, display);
    }

    private static String e(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls, str);
        } catch (Exception unused) {
            return null;
        }
    }

    static boolean f(Display display) {
        return a.c(display);
    }

    private static boolean g(Context context) {
        return h(context) && "Sony".equals(Build.MANUFACTURER) && Build.MODEL.startsWith("BRAVIA") && context.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd");
    }

    private static boolean h(Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getSystemService("uimode");
        return uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
    }

    private static Point i(String str) throws NumberFormatException {
        String[] strArrSplit = str.trim().split("x", -1);
        if (strArrSplit.length == 2) {
            int i10 = Integer.parseInt(strArrSplit[0]);
            int i11 = Integer.parseInt(strArrSplit[1]);
            if (i10 > 0 && i11 > 0) {
                return new Point(i10, i11);
            }
        }
        throw new NumberFormatException();
    }

    private static Point j(String str, Display display) {
        if (display.getDisplayId() != 0) {
            return null;
        }
        String strE = e(str);
        if (!TextUtils.isEmpty(strE) && strE != null) {
            try {
                return i(strE);
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: compiled from: DisplayCompat.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Display.Mode f44313a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Point f44314b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f44315c;

        /* JADX INFO: compiled from: DisplayCompat.java */
        @androidx.annotation.x0(23)
        static class a {
            private a() {
            }

            static int a(Display.Mode mode) {
                return mode.getPhysicalHeight();
            }

            static int b(Display.Mode mode) {
                return mode.getPhysicalWidth();
            }
        }

        b(Point point) {
            androidx.core.util.t.m(point, "physicalSize == null");
            this.f44314b = point;
            this.f44313a = null;
            this.f44315c = true;
        }

        public int a() {
            return this.f44314b.y;
        }

        public int b() {
            return this.f44314b.x;
        }

        @Deprecated
        public boolean c() {
            return this.f44315c;
        }

        @androidx.annotation.x0(23)
        public Display.Mode d() {
            return this.f44313a;
        }

        @androidx.annotation.x0(23)
        b(Display.Mode mode, boolean z10) {
            androidx.core.util.t.m(mode, "mode == null, can't wrap a null reference");
            this.f44314b = new Point(mode.getPhysicalWidth(), mode.getPhysicalHeight());
            this.f44313a = mode;
            this.f44315c = z10;
        }

        @androidx.annotation.x0(23)
        b(Display.Mode mode, Point point) {
            androidx.core.util.t.m(mode, "mode == null, can't wrap a null reference");
            androidx.core.util.t.m(point, "physicalSize == null");
            this.f44314b = point;
            this.f44313a = mode;
            this.f44315c = true;
        }
    }
}