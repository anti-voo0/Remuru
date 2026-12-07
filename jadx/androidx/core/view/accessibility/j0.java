package androidx.core.view.accessibility;

import android.graphics.Rect;
import android.graphics.Region;
import android.os.Build;
import android.os.LocaleList;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import androidx.annotation.x0;

/* JADX INFO: compiled from: AccessibilityWindowInfoCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public class j0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f43841b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f43842c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f43843d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f43844e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f43845f = 4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f43846g = 5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f43847h = 6;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f43848a;

    /* JADX INFO: compiled from: AccessibilityWindowInfoCompat.java */
    @x0(21)
    private static class a {
        private a() {
        }

        static void a(AccessibilityWindowInfo accessibilityWindowInfo, Rect rect) {
            accessibilityWindowInfo.getBoundsInScreen(rect);
        }

        static AccessibilityWindowInfo b(AccessibilityWindowInfo accessibilityWindowInfo, int i10) {
            return accessibilityWindowInfo.getChild(i10);
        }

        static int c(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getChildCount();
        }

        static int d(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getId();
        }

        static int e(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getLayer();
        }

        static AccessibilityWindowInfo f(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getParent();
        }

        static AccessibilityNodeInfo g(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getRoot();
        }

        static int h(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getType();
        }

        static boolean i(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.isAccessibilityFocused();
        }

        static boolean j(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.isActive();
        }

        static boolean k(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.isFocused();
        }

        static AccessibilityWindowInfo l() {
            return AccessibilityWindowInfo.obtain();
        }

        static AccessibilityWindowInfo m(AccessibilityWindowInfo accessibilityWindowInfo) {
            return AccessibilityWindowInfo.obtain(accessibilityWindowInfo);
        }
    }

    /* JADX INFO: compiled from: AccessibilityWindowInfoCompat.java */
    @x0(24)
    private static class b {
        private b() {
        }

        static AccessibilityNodeInfo a(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getAnchor();
        }

        static CharSequence b(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getTitle();
        }
    }

    /* JADX INFO: compiled from: AccessibilityWindowInfoCompat.java */
    @x0(26)
    private static class c {
        private c() {
        }

        static boolean a(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.isInPictureInPictureMode();
        }
    }

    /* JADX INFO: compiled from: AccessibilityWindowInfoCompat.java */
    @x0(30)
    private static class d {
        private d() {
        }

        static AccessibilityWindowInfo a() {
            return new AccessibilityWindowInfo();
        }
    }

    /* JADX INFO: compiled from: AccessibilityWindowInfoCompat.java */
    @x0(33)
    private static class e {
        private e() {
        }

        static int a(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getDisplayId();
        }

        static void b(AccessibilityWindowInfo accessibilityWindowInfo, Region region) {
            accessibilityWindowInfo.getRegionInScreen(region);
        }

        public static b0 c(Object obj, int i10) {
            return b0.u2(((AccessibilityWindowInfo) obj).getRoot(i10));
        }
    }

    /* JADX INFO: compiled from: AccessibilityWindowInfoCompat.java */
    @x0(34)
    private static class f {
        private f() {
        }

        static LocaleList a(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getLocales();
        }

        public static long b(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getTransitionTimeMillis();
        }
    }

    public j0() {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f43848a = d.a();
        } else {
            this.f43848a = null;
        }
    }

    public static j0 t() {
        return y(AccessibilityWindowInfo.obtain());
    }

    public static j0 u(j0 j0Var) {
        if (j0Var == null) {
            return null;
        }
        return y(AccessibilityWindowInfo.obtain((AccessibilityWindowInfo) j0Var.f43848a));
    }

    private static String w(int i10) {
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? "<UNKNOWN>" : "TYPE_ACCESSIBILITY_OVERLAY" : "TYPE_SYSTEM" : "TYPE_INPUT_METHOD" : "TYPE_APPLICATION";
    }

    static j0 y(Object obj) {
        if (obj != null) {
            return new j0(obj);
        }
        return null;
    }

    public b0 a() {
        return b0.u2(((AccessibilityWindowInfo) this.f43848a).getAnchor());
    }

    public void b(Rect rect) {
        ((AccessibilityWindowInfo) this.f43848a).getBoundsInScreen(rect);
    }

    public j0 c(int i10) {
        return y(((AccessibilityWindowInfo) this.f43848a).getChild(i10));
    }

    public int d() {
        return ((AccessibilityWindowInfo) this.f43848a).getChildCount();
    }

    public int e() {
        if (Build.VERSION.SDK_INT >= 33) {
            return e.a((AccessibilityWindowInfo) this.f43848a);
        }
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        Object obj2 = this.f43848a;
        return obj2 == null ? j0Var.f43848a == null : obj2.equals(j0Var.f43848a);
    }

    public int f() {
        return ((AccessibilityWindowInfo) this.f43848a).getId();
    }

    public int g() {
        return ((AccessibilityWindowInfo) this.f43848a).getLayer();
    }

    public androidx.core.os.p h() {
        return Build.VERSION.SDK_INT >= 34 ? androidx.core.os.p.o(f.a((AccessibilityWindowInfo) this.f43848a)) : androidx.core.os.p.g();
    }

    public int hashCode() {
        Object obj = this.f43848a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public j0 i() {
        return y(((AccessibilityWindowInfo) this.f43848a).getParent());
    }

    public void j(Region region) {
        if (Build.VERSION.SDK_INT >= 33) {
            e.b((AccessibilityWindowInfo) this.f43848a, region);
            return;
        }
        Rect rect = new Rect();
        ((AccessibilityWindowInfo) this.f43848a).getBoundsInScreen(rect);
        region.set(rect);
    }

    public b0 k() {
        return b0.u2(((AccessibilityWindowInfo) this.f43848a).getRoot());
    }

    public b0 l(int i10) {
        return Build.VERSION.SDK_INT >= 33 ? e.c(this.f43848a, i10) : k();
    }

    public CharSequence m() {
        return ((AccessibilityWindowInfo) this.f43848a).getTitle();
    }

    public long n() {
        if (Build.VERSION.SDK_INT >= 34) {
            return f.b((AccessibilityWindowInfo) this.f43848a);
        }
        return 0L;
    }

    public int o() {
        return ((AccessibilityWindowInfo) this.f43848a).getType();
    }

    public boolean p() {
        return ((AccessibilityWindowInfo) this.f43848a).isAccessibilityFocused();
    }

    public boolean q() {
        return ((AccessibilityWindowInfo) this.f43848a).isActive();
    }

    public boolean r() {
        return ((AccessibilityWindowInfo) this.f43848a).isFocused();
    }

    public boolean s() {
        return ((AccessibilityWindowInfo) this.f43848a).isInPictureInPictureMode();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AccessibilityWindowInfo[id=");
        Rect rect = new Rect();
        b(rect);
        sb2.append(f());
        sb2.append(", type=");
        sb2.append(w(o()));
        sb2.append(", layer=");
        sb2.append(g());
        sb2.append(", bounds=");
        sb2.append(rect);
        sb2.append(", focused=");
        sb2.append(r());
        sb2.append(", active=");
        sb2.append(q());
        sb2.append(", hasParent=");
        sb2.append(i() != null);
        sb2.append(", hasChildren=");
        sb2.append(d() > 0);
        sb2.append(", transitionTime=");
        sb2.append(n());
        sb2.append(", locales=");
        sb2.append(h());
        sb2.append(']');
        return sb2.toString();
    }

    @Deprecated
    public void v() {
    }

    public AccessibilityWindowInfo x() {
        return (AccessibilityWindowInfo) this.f43848a;
    }

    private j0(Object obj) {
        this.f43848a = obj;
    }
}