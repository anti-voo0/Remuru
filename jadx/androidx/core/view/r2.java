package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import androidx.annotation.c1;
import androidx.core.view.o3;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import k1.a;

/* JADX INFO: compiled from: WindowInsetsAnimationCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public final class r2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final boolean f44199b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f44200c = "WindowInsetsAnimCompat";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f44201a;

    /* JADX INFO: compiled from: WindowInsetsAnimationCompat.java */
    public static abstract class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f44204c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f44205d = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        o3 f44206a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f44207b;

        /* JADX INFO: compiled from: WindowInsetsAnimationCompat.java */
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @Retention(RetentionPolicy.SOURCE)
        public @interface a {
        }

        public b(int i10) {
            this.f44207b = i10;
        }

        public final int a() {
            return this.f44207b;
        }

        public void b(r2 r2Var) {
        }

        public void c(r2 r2Var) {
        }

        public abstract o3 d(o3 o3Var, List<r2> list);

        public a e(r2 r2Var, a aVar) {
            return aVar;
        }
    }

    /* JADX INFO: compiled from: WindowInsetsAnimationCompat.java */
    @androidx.annotation.x0(21)
    private static class c extends e {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final Interpolator f44208f = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final Interpolator f44209g = new androidx.interpolator.view.animation.a();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final Interpolator f44210h = new DecelerateInterpolator(1.5f);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final Interpolator f44211i = new AccelerateInterpolator(1.5f);

        /* JADX INFO: compiled from: WindowInsetsAnimationCompat.java */
        @androidx.annotation.x0(21)
        private static class a implements View.OnApplyWindowInsetsListener {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private static final int f44212c = 160;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private static final int f44213d = 250;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final b f44214a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private o3 f44215b;

            /* JADX INFO: renamed from: androidx.core.view.r2$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: WindowInsetsAnimationCompat.java */
            class C0374a implements ValueAnimator.AnimatorUpdateListener {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ r2 f44216a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ o3 f44217b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ o3 f44218c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ int f44219d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ View f44220e;

                C0374a(r2 r2Var, o3 o3Var, o3 o3Var2, int i10, View view) {
                    this.f44216a = r2Var;
                    this.f44217b = o3Var;
                    this.f44218c = o3Var2;
                    this.f44219d = i10;
                    this.f44220e = view;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f44216a.i(valueAnimator.getAnimatedFraction());
                    c.o(this.f44220e, c.s(this.f44217b, this.f44218c, this.f44216a.d(), this.f44219d), Collections.singletonList(this.f44216a));
                }
            }

            /* JADX INFO: compiled from: WindowInsetsAnimationCompat.java */
            class b extends AnimatorListenerAdapter {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ r2 f44222a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ View f44223b;

                b(r2 r2Var, View view) {
                    this.f44222a = r2Var;
                    this.f44223b = view;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    this.f44222a.i(1.0f);
                    c.m(this.f44223b, this.f44222a);
                }
            }

            /* JADX INFO: renamed from: androidx.core.view.r2$c$a$c, reason: collision with other inner class name */
            /* JADX INFO: compiled from: WindowInsetsAnimationCompat.java */
            class RunnableC0375c implements Runnable {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ View f44225a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ r2 f44226b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ a f44227c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ ValueAnimator f44228d;

                RunnableC0375c(View view, r2 r2Var, a aVar, ValueAnimator valueAnimator) {
                    this.f44225a = view;
                    this.f44226b = r2Var;
                    this.f44227c = aVar;
                    this.f44228d = valueAnimator;
                }

                @Override // java.lang.Runnable
                public void run() {
                    c.p(this.f44225a, this.f44226b, this.f44227c);
                    this.f44228d.start();
                }
            }

            a(View view, b bVar) {
                this.f44214a = bVar;
                o3 o3VarT0 = y1.t0(view);
                this.f44215b = o3VarT0 != null ? new o3.b(o3VarT0).a() : null;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                if (!view.isLaidOut()) {
                    this.f44215b = o3.M(windowInsets, view);
                    return c.q(view, windowInsets);
                }
                o3 o3VarM = o3.M(windowInsets, view);
                if (this.f44215b == null) {
                    this.f44215b = y1.t0(view);
                }
                if (this.f44215b == null) {
                    this.f44215b = o3VarM;
                    return c.q(view, windowInsets);
                }
                b bVarR = c.r(view);
                if (bVarR != null && Objects.equals(bVarR.f44206a, o3VarM)) {
                    return c.q(view, windowInsets);
                }
                int[] iArr = new int[1];
                int[] iArr2 = new int[1];
                c.i(o3VarM, this.f44215b, iArr, iArr2);
                int i10 = iArr[0];
                int i11 = iArr2[0];
                int i12 = i10 | i11;
                if (i12 == 0) {
                    this.f44215b = o3VarM;
                    return c.q(view, windowInsets);
                }
                o3 o3Var = this.f44215b;
                r2 r2Var = new r2(i12, c.k(i10, i11), (i12 & 8) != 0 ? 160L : 250L);
                r2Var.i(0.0f);
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(r2Var.b());
                a aVarJ = c.j(o3VarM, o3Var, i12);
                c.n(view, r2Var, o3VarM, false);
                duration.addUpdateListener(new C0374a(r2Var, o3VarM, o3Var, i12, view));
                duration.addListener(new b(r2Var, view));
                g1.a(view, new RunnableC0375c(view, r2Var, aVarJ, duration));
                this.f44215b = o3VarM;
                return c.q(view, windowInsets);
            }
        }

        c(int i10, Interpolator interpolator, long j10) {
            super(i10, interpolator, j10);
        }

        @SuppressLint({"WrongConstant"})
        static void i(o3 o3Var, o3 o3Var2, int[] iArr, int[] iArr2) {
            for (int i10 = 1; i10 <= 512; i10 <<= 1) {
                androidx.core.graphics.m mVarF = o3Var.f(i10);
                androidx.core.graphics.m mVarF2 = o3Var2.f(i10);
                int i11 = mVarF.f43020a;
                int i12 = mVarF2.f43020a;
                boolean z10 = i11 > i12 || mVarF.f43021b > mVarF2.f43021b || mVarF.f43022c > mVarF2.f43022c || mVarF.f43023d > mVarF2.f43023d;
                if (z10 != (i11 < i12 || mVarF.f43021b < mVarF2.f43021b || mVarF.f43022c < mVarF2.f43022c || mVarF.f43023d < mVarF2.f43023d)) {
                    if (z10) {
                        iArr[0] = iArr[0] | i10;
                    } else {
                        iArr2[0] = iArr2[0] | i10;
                    }
                }
            }
        }

        static a j(o3 o3Var, o3 o3Var2, int i10) {
            androidx.core.graphics.m mVarF = o3Var.f(i10);
            androidx.core.graphics.m mVarF2 = o3Var2.f(i10);
            return new a(androidx.core.graphics.m.d(Math.min(mVarF.f43020a, mVarF2.f43020a), Math.min(mVarF.f43021b, mVarF2.f43021b), Math.min(mVarF.f43022c, mVarF2.f43022c), Math.min(mVarF.f43023d, mVarF2.f43023d)), androidx.core.graphics.m.d(Math.max(mVarF.f43020a, mVarF2.f43020a), Math.max(mVarF.f43021b, mVarF2.f43021b), Math.max(mVarF.f43022c, mVarF2.f43022c), Math.max(mVarF.f43023d, mVarF2.f43023d)));
        }

        static Interpolator k(int i10, int i11) {
            if ((i10 & 8) != 0) {
                return f44208f;
            }
            if ((i11 & 8) != 0) {
                return f44209g;
            }
            if ((i10 & 519) != 0) {
                return f44210h;
            }
            if ((i11 & 519) != 0) {
                return f44211i;
            }
            return null;
        }

        private static View.OnApplyWindowInsetsListener l(View view, b bVar) {
            return new a(view, bVar);
        }

        static void m(View view, r2 r2Var) {
            b bVarR = r(view);
            if (bVarR != null) {
                bVarR.b(r2Var);
                if (bVarR.a() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    m(viewGroup.getChildAt(i10), r2Var);
                }
            }
        }

        static void n(View view, r2 r2Var, o3 o3Var, boolean z10) {
            b bVarR = r(view);
            if (bVarR != null) {
                bVarR.f44206a = o3Var;
                if (!z10) {
                    bVarR.c(r2Var);
                    z10 = bVarR.a() == 0;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    n(viewGroup.getChildAt(i10), r2Var, o3Var, z10);
                }
            }
        }

        static void o(View view, o3 o3Var, List<r2> list) {
            b bVarR = r(view);
            if (bVarR != null) {
                o3Var = bVarR.d(o3Var, list);
                if (bVarR.a() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    o(viewGroup.getChildAt(i10), o3Var, list);
                }
            }
        }

        static void p(View view, r2 r2Var, a aVar) {
            b bVarR = r(view);
            if (bVarR != null) {
                bVarR.e(r2Var, aVar);
                if (bVarR.a() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    p(viewGroup.getChildAt(i10), r2Var, aVar);
                }
            }
        }

        static WindowInsets q(View view, WindowInsets windowInsets) {
            return view.getTag(a.e.f104276k0) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }

        static b r(View view) {
            Object tag = view.getTag(a.e.f104294t0);
            if (tag instanceof a) {
                return ((a) tag).f44214a;
            }
            return null;
        }

        @SuppressLint({"WrongConstant"})
        static o3 s(o3 o3Var, o3 o3Var2, float f10, int i10) {
            o3.b bVar = new o3.b(o3Var);
            for (int i11 = 1; i11 <= 512; i11 <<= 1) {
                if ((i10 & i11) == 0) {
                    bVar.c(i11, o3Var.f(i11));
                } else {
                    androidx.core.graphics.m mVarF = o3Var.f(i11);
                    androidx.core.graphics.m mVarF2 = o3Var2.f(i11);
                    float f11 = 1.0f - f10;
                    bVar.c(i11, o3.z(mVarF, (int) (((double) ((mVarF.f43020a - mVarF2.f43020a) * f11)) + 0.5d), (int) (((double) ((mVarF.f43021b - mVarF2.f43021b) * f11)) + 0.5d), (int) (((double) ((mVarF.f43022c - mVarF2.f43022c) * f11)) + 0.5d), (int) (((double) ((mVarF.f43023d - mVarF2.f43023d) * f11)) + 0.5d)));
                }
            }
            return bVar.a();
        }

        static void t(View view, b bVar) {
            View.OnApplyWindowInsetsListener aVar = bVar != null ? new a(view, bVar) : null;
            view.setTag(a.e.f104294t0, aVar);
            if (view.getTag(a.e.f104274j0) == null && view.getTag(a.e.f104276k0) == null) {
                view.setOnApplyWindowInsetsListener(aVar);
            }
        }
    }

    /* JADX INFO: compiled from: WindowInsetsAnimationCompat.java */
    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f44235a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f44236b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Interpolator f44237c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f44238d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f44239e = 1.0f;

        e(int i10, Interpolator interpolator, long j10) {
            this.f44235a = i10;
            this.f44237c = interpolator;
            this.f44238d = j10;
        }

        public float a() {
            return this.f44239e;
        }

        public long b() {
            return this.f44238d;
        }

        public float c() {
            return this.f44236b;
        }

        public float d() {
            Interpolator interpolator = this.f44237c;
            return interpolator != null ? interpolator.getInterpolation(this.f44236b) : this.f44236b;
        }

        public Interpolator e() {
            return this.f44237c;
        }

        public int f() {
            return this.f44235a;
        }

        public void g(float f10) {
            this.f44239e = f10;
        }

        public void h(float f10) {
            this.f44236b = f10;
        }
    }

    public r2(int i10, Interpolator interpolator, long j10) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f44201a = new d(i10, interpolator, j10);
        } else {
            this.f44201a = new c(i10, interpolator, j10);
        }
    }

    static void h(View view, b bVar) {
        if (Build.VERSION.SDK_INT >= 30) {
            d.l(view, bVar);
        } else {
            c.t(view, bVar);
        }
    }

    @androidx.annotation.x0(30)
    static r2 j(WindowInsetsAnimation windowInsetsAnimation) {
        return new r2(windowInsetsAnimation);
    }

    @androidx.annotation.x(from = 0.0d, to = 1.0d)
    public float a() {
        return this.f44201a.a();
    }

    public long b() {
        return this.f44201a.b();
    }

    @androidx.annotation.x(from = 0.0d, to = 1.0d)
    public float c() {
        return this.f44201a.c();
    }

    public float d() {
        return this.f44201a.d();
    }

    public Interpolator e() {
        return this.f44201a.e();
    }

    public int f() {
        return this.f44201a.f();
    }

    public void g(@androidx.annotation.x(from = 0.0d, to = 1.0d) float f10) {
        this.f44201a.g(f10);
    }

    public void i(@androidx.annotation.x(from = 0.0d, to = 1.0d) float f10) {
        this.f44201a.h(f10);
    }

    /* JADX INFO: compiled from: WindowInsetsAnimationCompat.java */
    @androidx.annotation.x0(30)
    private static class d extends e {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final WindowInsetsAnimation f44230f;

        /* JADX INFO: compiled from: WindowInsetsAnimationCompat.java */
        @androidx.annotation.x0(30)
        private static class a extends WindowInsetsAnimation$Callback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final b f44231a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private List<r2> f44232b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private ArrayList<r2> f44233c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final HashMap<WindowInsetsAnimation, r2> f44234d;

            a(b bVar) {
                super(bVar.a());
                this.f44234d = new HashMap<>();
                this.f44231a = bVar;
            }

            private r2 a(WindowInsetsAnimation windowInsetsAnimation) {
                r2 r2Var = this.f44234d.get(windowInsetsAnimation);
                if (r2Var != null) {
                    return r2Var;
                }
                r2 r2VarJ = r2.j(windowInsetsAnimation);
                this.f44234d.put(windowInsetsAnimation, r2VarJ);
                return r2VarJ;
            }

            public void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
                this.f44231a.b(a(windowInsetsAnimation));
                this.f44234d.remove(windowInsetsAnimation);
            }

            public void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
                this.f44231a.c(a(windowInsetsAnimation));
            }

            public WindowInsets onProgress(WindowInsets windowInsets, List<WindowInsetsAnimation> list) {
                ArrayList<r2> arrayList = this.f44233c;
                if (arrayList == null) {
                    ArrayList<r2> arrayList2 = new ArrayList<>(list.size());
                    this.f44233c = arrayList2;
                    this.f44232b = Collections.unmodifiableList(arrayList2);
                } else {
                    arrayList.clear();
                }
                for (int size = list.size() - 1; size >= 0; size--) {
                    WindowInsetsAnimation windowInsetsAnimationA = g3.a(list.get(size));
                    r2 r2VarA = a(windowInsetsAnimationA);
                    r2VarA.i(windowInsetsAnimationA.getFraction());
                    this.f44233c.add(r2VarA);
                }
                return this.f44231a.d(o3.L(windowInsets), this.f44232b).K();
            }

            public WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
                a aVarE = this.f44231a.e(a(windowInsetsAnimation), a.e(bounds));
                aVarE.getClass();
                return d.i(aVarE);
            }
        }

        d(WindowInsetsAnimation windowInsetsAnimation) {
            super(0, null, 0L);
            this.f44230f = windowInsetsAnimation;
        }

        public static WindowInsetsAnimation.Bounds i(a aVar) {
            w2.a();
            return v2.a(aVar.a().h(), aVar.b().h());
        }

        public static androidx.core.graphics.m j(WindowInsetsAnimation.Bounds bounds) {
            return androidx.core.graphics.m.g(bounds.getUpperBound());
        }

        public static androidx.core.graphics.m k(WindowInsetsAnimation.Bounds bounds) {
            return androidx.core.graphics.m.g(bounds.getLowerBound());
        }

        public static void l(View view, b bVar) {
            view.setWindowInsetsAnimationCallback(bVar != null ? new a(bVar) : null);
        }

        @Override // androidx.core.view.r2.e
        public float a() {
            return this.f44230f.getAlpha();
        }

        @Override // androidx.core.view.r2.e
        public long b() {
            return this.f44230f.getDurationMillis();
        }

        @Override // androidx.core.view.r2.e
        public float c() {
            return this.f44230f.getFraction();
        }

        @Override // androidx.core.view.r2.e
        public float d() {
            return this.f44230f.getInterpolatedFraction();
        }

        @Override // androidx.core.view.r2.e
        public Interpolator e() {
            return this.f44230f.getInterpolator();
        }

        @Override // androidx.core.view.r2.e
        public int f() {
            return this.f44230f.getTypeMask();
        }

        @Override // androidx.core.view.r2.e
        public void g(float f10) {
            this.f44230f.setAlpha(f10);
        }

        @Override // androidx.core.view.r2.e
        public void h(float f10) {
            this.f44230f.setFraction(f10);
        }

        d(int i10, Interpolator interpolator, long j10) {
            this(u2.a(i10, interpolator, j10));
        }
    }

    /* JADX INFO: compiled from: WindowInsetsAnimationCompat.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.core.graphics.m f44202a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final androidx.core.graphics.m f44203b;

        public a(androidx.core.graphics.m mVar, androidx.core.graphics.m mVar2) {
            this.f44202a = mVar;
            this.f44203b = mVar2;
        }

        @androidx.annotation.x0(30)
        public static a e(WindowInsetsAnimation.Bounds bounds) {
            return new a(bounds);
        }

        public androidx.core.graphics.m a() {
            return this.f44202a;
        }

        public androidx.core.graphics.m b() {
            return this.f44203b;
        }

        public a c(androidx.core.graphics.m mVar) {
            return new a(o3.z(this.f44202a, mVar.f43020a, mVar.f43021b, mVar.f43022c, mVar.f43023d), o3.z(this.f44203b, mVar.f43020a, mVar.f43021b, mVar.f43022c, mVar.f43023d));
        }

        @androidx.annotation.x0(30)
        public WindowInsetsAnimation.Bounds d() {
            return d.i(this);
        }

        public String toString() {
            return "Bounds{lower=" + this.f44202a + " upper=" + this.f44203b + "}";
        }

        @androidx.annotation.x0(30)
        private a(WindowInsetsAnimation.Bounds bounds) {
            this.f44202a = d.k(bounds);
            this.f44203b = androidx.core.graphics.m.g(bounds.getUpperBound());
        }
    }

    @androidx.annotation.x0(30)
    private r2(WindowInsetsAnimation windowInsetsAnimation) {
        this(0, null, 0L);
        if (Build.VERSION.SDK_INT >= 30) {
            this.f44201a = new d(windowInsetsAnimation);
        }
    }
}