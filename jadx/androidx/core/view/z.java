package androidx.core.view;

import android.graphics.Insets;
import android.graphics.Path;
import android.graphics.Rect;
import android.os.Build;
import android.view.DisplayCutout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: DisplayCutoutCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DisplayCutout f44362a;

    /* JADX INFO: compiled from: DisplayCutoutCompat.java */
    @androidx.annotation.x0(28)
    static class a {
        private a() {
        }

        static DisplayCutout a(Rect rect, List<Rect> list) {
            return new DisplayCutout(rect, list);
        }

        static List<Rect> b(DisplayCutout displayCutout) {
            return displayCutout.getBoundingRects();
        }

        static int c(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetBottom();
        }

        static int d(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetLeft();
        }

        static int e(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetRight();
        }

        static int f(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetTop();
        }
    }

    /* JADX INFO: compiled from: DisplayCutoutCompat.java */
    @androidx.annotation.x0(29)
    static class b {
        private b() {
        }

        static DisplayCutout a(Insets insets, Rect rect, Rect rect2, Rect rect3, Rect rect4) {
            return new DisplayCutout(insets, rect, rect2, rect3, rect4);
        }
    }

    /* JADX INFO: compiled from: DisplayCutoutCompat.java */
    @androidx.annotation.x0(30)
    static class c {
        private c() {
        }

        static DisplayCutout a(Insets insets, Rect rect, Rect rect2, Rect rect3, Rect rect4, Insets insets2) {
            return new DisplayCutout(insets, rect, rect2, rect3, rect4, insets2);
        }

        static Insets b(DisplayCutout displayCutout) {
            return displayCutout.getWaterfallInsets();
        }
    }

    /* JADX INFO: compiled from: DisplayCutoutCompat.java */
    @androidx.annotation.x0(31)
    static class d {
        private d() {
        }

        static Path a(DisplayCutout displayCutout) {
            return displayCutout.getCutoutPath();
        }
    }

    /* JADX INFO: compiled from: DisplayCutoutCompat.java */
    @androidx.annotation.x0(33)
    static class e {
        private e() {
        }

        static DisplayCutout a(Insets insets, Rect rect, Rect rect2, Rect rect3, Rect rect4, Insets insets2, Path path) {
            DisplayCutout.Builder waterfallInsets = new DisplayCutout.Builder().setSafeInsets(insets).setWaterfallInsets(insets2);
            if (rect != null) {
                waterfallInsets.setBoundingRectLeft(rect);
            }
            if (rect2 != null) {
                waterfallInsets.setBoundingRectTop(rect2);
            }
            if (rect3 != null) {
                waterfallInsets.setBoundingRectRight(rect3);
            }
            if (rect4 != null) {
                waterfallInsets.setBoundingRectBottom(rect4);
            }
            if (path != null) {
                waterfallInsets.setCutoutPath(path);
            }
            return waterfallInsets.build();
        }
    }

    public z(Rect rect, List<Rect> list) {
        this(Build.VERSION.SDK_INT >= 28 ? a.a(rect, list) : null);
    }

    private static DisplayCutout a(androidx.core.graphics.m mVar, Rect rect, Rect rect2, Rect rect3, Rect rect4, androidx.core.graphics.m mVar2, Path path) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            return e.a(mVar.h(), rect, rect2, rect3, rect4, mVar2.h(), path);
        }
        if (i10 >= 30) {
            return c.a(mVar.h(), rect, rect2, rect3, rect4, mVar2.h());
        }
        if (i10 >= 29) {
            return b.a(mVar.h(), rect, rect2, rect3, rect4);
        }
        if (i10 < 28) {
            return null;
        }
        Rect rect5 = new Rect(mVar.f43020a, mVar.f43021b, mVar.f43022c, mVar.f43023d);
        ArrayList arrayList = new ArrayList();
        if (rect != null) {
            arrayList.add(rect);
        }
        if (rect2 != null) {
            arrayList.add(rect2);
        }
        if (rect3 != null) {
            arrayList.add(rect3);
        }
        if (rect4 != null) {
            arrayList.add(rect4);
        }
        return a.a(rect5, arrayList);
    }

    static z j(DisplayCutout displayCutout) {
        if (displayCutout == null) {
            return null;
        }
        return new z(displayCutout);
    }

    public List<Rect> b() {
        return Build.VERSION.SDK_INT >= 28 ? a.b(this.f44362a) : Collections.EMPTY_LIST;
    }

    public Path c() {
        if (Build.VERSION.SDK_INT >= 31) {
            return d.a(this.f44362a);
        }
        return null;
    }

    public int d() {
        if (Build.VERSION.SDK_INT >= 28) {
            return a.c(this.f44362a);
        }
        return 0;
    }

    public int e() {
        if (Build.VERSION.SDK_INT >= 28) {
            return a.d(this.f44362a);
        }
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || z.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f44362a, ((z) obj).f44362a);
    }

    public int f() {
        if (Build.VERSION.SDK_INT >= 28) {
            return a.e(this.f44362a);
        }
        return 0;
    }

    public int g() {
        if (Build.VERSION.SDK_INT >= 28) {
            return a.f(this.f44362a);
        }
        return 0;
    }

    public androidx.core.graphics.m h() {
        return Build.VERSION.SDK_INT >= 30 ? androidx.core.graphics.m.g(c.b(this.f44362a)) : androidx.core.graphics.m.f43019e;
    }

    public int hashCode() {
        DisplayCutout displayCutout = this.f44362a;
        if (displayCutout == null) {
            return 0;
        }
        return displayCutout.hashCode();
    }

    @androidx.annotation.x0(28)
    DisplayCutout i() {
        return this.f44362a;
    }

    public String toString() {
        return "DisplayCutoutCompat{" + this.f44362a + "}";
    }

    public z(androidx.core.graphics.m mVar, Rect rect, Rect rect2, Rect rect3, Rect rect4, androidx.core.graphics.m mVar2) {
        this(a(mVar, rect, rect2, rect3, rect4, mVar2, null));
    }

    public z(androidx.core.graphics.m mVar, Rect rect, Rect rect2, Rect rect3, Rect rect4, androidx.core.graphics.m mVar2, Path path) {
        this(a(mVar, rect, rect2, rect3, rect4, mVar2, path));
    }

    private z(DisplayCutout displayCutout) {
        this.f44362a = displayCutout;
    }
}