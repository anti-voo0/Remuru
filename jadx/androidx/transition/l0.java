package androidx.transition;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;

/* JADX INFO: compiled from: ViewUtils.java */
/* JADX INFO: loaded from: classes3.dex */
class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final o0 f63637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f63638b = "ViewUtils";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Property<View, Float> f63639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final Property<View, Rect> f63640d;

    /* JADX INFO: compiled from: ViewUtils.java */
    class a extends Property<View, Float> {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(View view) {
            return Float.valueOf(l0.b(view));
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Float f10) {
            l0.f(view, f10.floatValue());
        }
    }

    /* JADX INFO: compiled from: ViewUtils.java */
    class b extends Property<View, Rect> {
        b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Rect get(View view) {
            return view.getClipBounds();
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Rect rect) {
            view.setClipBounds(rect);
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 29) {
            f63637a = new w0();
        } else {
            f63637a = new v0();
        }
        f63639c = new a(Float.class, "translationAlpha");
        f63640d = new b(Rect.class, "clipBounds");
    }

    private l0() {
    }

    static void a(View view) {
        f63637a.getClass();
    }

    static float b(View view) {
        return f63637a.c(view);
    }

    static void c(View view) {
        f63637a.getClass();
    }

    static void d(View view, Matrix matrix) {
        f63637a.e(view, matrix);
    }

    static void e(View view, int i10, int i11, int i12, int i13) {
        f63637a.f(view, i10, i11, i12, i13);
    }

    static void f(View view, float f10) {
        f63637a.g(view, f10);
    }

    static void g(View view, int i10) {
        f63637a.h(view, i10);
    }

    static void h(View view, Matrix matrix) {
        f63637a.i(view, matrix);
    }

    static void i(View view, Matrix matrix) {
        f63637a.j(view, matrix);
    }
}