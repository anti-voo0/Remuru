package androidx.core.view;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.CancellationSignal;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsAnimationControlListener;
import android.view.WindowInsetsAnimationController;
import android.view.WindowInsetsController;
import android.view.animation.Interpolator;
import androidx.core.view.r4;

/* JADX INFO: compiled from: WindowInsetsControllerCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public final class r4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public static final int f44240b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f44241c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Deprecated
    public static final int f44242d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f44243e = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f44244a;

    /* JADX INFO: compiled from: WindowInsetsControllerCompat.java */
    @androidx.annotation.x0(20)
    private static class a extends g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected final Window f44245b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final m1 f44246c;

        a(Window window, m1 m1Var) {
            this.f44245b = window;
            this.f44246c = m1Var;
        }

        private void l(int i10) {
            if (i10 == 1) {
                m(4);
            } else if (i10 == 2) {
                m(2);
            } else {
                if (i10 != 8) {
                    return;
                }
                this.f44246c.a();
            }
        }

        private void o(int i10) {
            if (i10 == 1) {
                p(4);
                q(1024);
            } else if (i10 == 2) {
                p(2);
            } else {
                if (i10 != 8) {
                    return;
                }
                this.f44246c.b();
            }
        }

        @Override // androidx.core.view.r4.g
        void a(h hVar) {
        }

        @Override // androidx.core.view.r4.g
        void b(int i10, long j10, Interpolator interpolator, CancellationSignal cancellationSignal, h3 h3Var) {
        }

        @Override // androidx.core.view.r4.g
        int c() {
            Object tag = this.f44245b.getDecorView().getTag(356039078);
            if (tag != null) {
                return ((Integer) tag).intValue();
            }
            return 1;
        }

        @Override // androidx.core.view.r4.g
        void d(int i10) {
            for (int i11 = 1; i11 <= 512; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    l(i11);
                }
            }
        }

        @Override // androidx.core.view.r4.g
        void g(h hVar) {
        }

        @Override // androidx.core.view.r4.g
        void j(int i10) {
            this.f44245b.getDecorView().setTag(356039078, Integer.valueOf(i10));
            if (i10 == 0) {
                p(6144);
                return;
            }
            if (i10 == 1) {
                p(4096);
                m(2048);
            } else {
                if (i10 != 2) {
                    return;
                }
                p(2048);
                m(4096);
            }
        }

        @Override // androidx.core.view.r4.g
        void k(int i10) {
            for (int i11 = 1; i11 <= 512; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    o(i11);
                }
            }
        }

        protected void m(int i10) {
            View decorView = this.f44245b.getDecorView();
            decorView.setSystemUiVisibility(i10 | decorView.getSystemUiVisibility());
        }

        protected void n(int i10) {
            this.f44245b.addFlags(i10);
        }

        protected void p(int i10) {
            View decorView = this.f44245b.getDecorView();
            decorView.setSystemUiVisibility((~i10) & decorView.getSystemUiVisibility());
        }

        protected void q(int i10) {
            this.f44245b.clearFlags(i10);
        }
    }

    /* JADX INFO: compiled from: WindowInsetsControllerCompat.java */
    @androidx.annotation.x0(23)
    private static class b extends a {
        b(Window window, m1 m1Var) {
            super(window, m1Var);
        }

        @Override // androidx.core.view.r4.g
        public boolean f() {
            return (this.f44245b.getDecorView().getSystemUiVisibility() & 8192) != 0;
        }

        @Override // androidx.core.view.r4.g
        public void i(boolean z10) {
            if (!z10) {
                p(8192);
                return;
            }
            q(67108864);
            n(Integer.MIN_VALUE);
            m(8192);
        }
    }

    /* JADX INFO: compiled from: WindowInsetsControllerCompat.java */
    @androidx.annotation.x0(26)
    private static class c extends b {
        c(Window window, m1 m1Var) {
            super(window, m1Var);
        }

        @Override // androidx.core.view.r4.g
        public boolean e() {
            return (this.f44245b.getDecorView().getSystemUiVisibility() & 16) != 0;
        }

        @Override // androidx.core.view.r4.g
        public void h(boolean z10) {
            if (!z10) {
                p(16);
                return;
            }
            q(134217728);
            n(Integer.MIN_VALUE);
            m(16);
        }
    }

    /* JADX INFO: compiled from: WindowInsetsControllerCompat.java */
    @androidx.annotation.x0(31)
    private static class e extends d {
        e(Window window, r4 r4Var, m1 m1Var) {
            super(window, r4Var, m1Var);
        }

        @Override // androidx.core.view.r4.d, androidx.core.view.r4.g
        @SuppressLint({"WrongConstant"})
        int c() {
            return this.f44248c.getSystemBarsBehavior();
        }

        @Override // androidx.core.view.r4.d, androidx.core.view.r4.g
        void j(int i10) {
            this.f44248c.setSystemBarsBehavior(i10);
        }

        e(WindowInsetsController windowInsetsController, r4 r4Var, m1 m1Var) {
            super(windowInsetsController, r4Var, m1Var);
        }
    }

    /* JADX INFO: compiled from: WindowInsetsControllerCompat.java */
    @androidx.annotation.x0(35)
    private static class f extends e {
        f(Window window, r4 r4Var, m1 m1Var) {
            super(window, r4Var, m1Var);
        }

        @Override // androidx.core.view.r4.d, androidx.core.view.r4.g
        public boolean e() {
            return (this.f44248c.getSystemBarsAppearance() & 16) != 0;
        }

        @Override // androidx.core.view.r4.d, androidx.core.view.r4.g
        public boolean f() {
            return (this.f44248c.getSystemBarsAppearance() & 8) != 0;
        }

        f(WindowInsetsController windowInsetsController, r4 r4Var, m1 m1Var) {
            super(windowInsetsController, r4Var, m1Var);
        }
    }

    /* JADX INFO: compiled from: WindowInsetsControllerCompat.java */
    private static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final int f44255a = 356039078;

        g() {
        }

        void a(h hVar) {
        }

        void b(int i10, long j10, Interpolator interpolator, CancellationSignal cancellationSignal, h3 h3Var) {
        }

        int c() {
            return 1;
        }

        void d(int i10) {
        }

        public boolean e() {
            return false;
        }

        public boolean f() {
            return false;
        }

        void g(h hVar) {
        }

        public void h(boolean z10) {
        }

        public void i(boolean z10) {
        }

        void j(int i10) {
        }

        void k(int i10) {
        }
    }

    /* JADX INFO: compiled from: WindowInsetsControllerCompat.java */
    public interface h {
        void a(r4 r4Var, int i10);
    }

    @androidx.annotation.x0(30)
    @Deprecated
    private r4(WindowInsetsController windowInsetsController) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.f44244a = new f(windowInsetsController, this, new m1(windowInsetsController));
        } else {
            this.f44244a = new d(windowInsetsController, this, new m1(windowInsetsController));
        }
    }

    @androidx.annotation.x0(30)
    @Deprecated
    public static r4 l(WindowInsetsController windowInsetsController) {
        return new r4(windowInsetsController);
    }

    public void a(h hVar) {
        this.f44244a.a(hVar);
    }

    public void b(int i10, long j10, Interpolator interpolator, CancellationSignal cancellationSignal, h3 h3Var) {
        this.f44244a.b(i10, j10, interpolator, cancellationSignal, h3Var);
    }

    @SuppressLint({"WrongConstant"})
    public int c() {
        return this.f44244a.c();
    }

    public void d(int i10) {
        this.f44244a.d(i10);
    }

    public boolean e() {
        return this.f44244a.e();
    }

    public boolean f() {
        return this.f44244a.f();
    }

    public void g(h hVar) {
        this.f44244a.g(hVar);
    }

    public void h(boolean z10) {
        this.f44244a.h(z10);
    }

    public void i(boolean z10) {
        this.f44244a.i(z10);
    }

    public void j(int i10) {
        this.f44244a.j(i10);
    }

    public void k(int i10) {
        this.f44244a.k(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: WindowInsetsControllerCompat.java */
    @androidx.annotation.x0(30)
    static class d extends g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final r4 f44247b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final WindowInsetsController f44248c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final m1 f44249d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final androidx.collection.o3<h, WindowInsetsController.OnControllableInsetsChangedListener> f44250e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        protected Window f44251f;

        /* JADX INFO: compiled from: WindowInsetsControllerCompat.java */
        class a implements WindowInsetsAnimationControlListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private n3 f44252a = null;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ h3 f44253b;

            a(h3 h3Var) {
                this.f44253b = h3Var;
            }

            public void onCancelled(WindowInsetsAnimationController windowInsetsAnimationController) {
                this.f44253b.a(windowInsetsAnimationController == null ? null : this.f44252a);
            }

            public void onFinished(WindowInsetsAnimationController windowInsetsAnimationController) {
                this.f44253b.c(this.f44252a);
            }

            public void onReady(WindowInsetsAnimationController windowInsetsAnimationController, int i10) {
                n3 n3Var = new n3(windowInsetsAnimationController);
                this.f44252a = n3Var;
                this.f44253b.b(n3Var, i10);
            }
        }

        d(WindowInsetsController windowInsetsController, r4 r4Var, m1 m1Var) {
            this.f44250e = new androidx.collection.o3<>();
            this.f44248c = windowInsetsController;
            this.f44247b = r4Var;
            this.f44249d = m1Var;
        }

        public static /* synthetic */ void l(d dVar, h hVar, WindowInsetsController windowInsetsController, int i10) {
            if (dVar.f44248c == windowInsetsController) {
                hVar.a(dVar.f44247b, i10);
            }
        }

        @Override // androidx.core.view.r4.g
        void a(final h hVar) {
            if (this.f44250e.containsKey(hVar)) {
                return;
            }
            WindowInsetsController.OnControllableInsetsChangedListener onControllableInsetsChangedListener = new WindowInsetsController.OnControllableInsetsChangedListener() { // from class: androidx.core.view.x4
                @Override // android.view.WindowInsetsController.OnControllableInsetsChangedListener
                public final void onControllableInsetsChanged(WindowInsetsController windowInsetsController, int i10) {
                    r4.d.l(this.f44316a, hVar, windowInsetsController, i10);
                }
            };
            this.f44250e.put(hVar, onControllableInsetsChangedListener);
            this.f44248c.addOnControllableInsetsChangedListener(onControllableInsetsChangedListener);
        }

        @Override // androidx.core.view.r4.g
        void b(int i10, long j10, Interpolator interpolator, CancellationSignal cancellationSignal, h3 h3Var) {
            this.f44248c.controlWindowInsetsAnimation(i10, j10, interpolator, cancellationSignal, new a(h3Var));
        }

        @Override // androidx.core.view.r4.g
        @SuppressLint({"WrongConstant"})
        int c() {
            Window window = this.f44251f;
            if (window == null) {
                return this.f44248c.getSystemBarsBehavior();
            }
            Object tag = window.getDecorView().getTag(356039078);
            if (tag != null) {
                return ((Integer) tag).intValue();
            }
            return 1;
        }

        @Override // androidx.core.view.r4.g
        void d(int i10) {
            if ((i10 & 8) != 0) {
                this.f44249d.a();
            }
            this.f44248c.hide(i10 & (-9));
        }

        @Override // androidx.core.view.r4.g
        public boolean e() {
            this.f44248c.setSystemBarsAppearance(0, 0);
            return (this.f44248c.getSystemBarsAppearance() & 16) != 0;
        }

        @Override // androidx.core.view.r4.g
        public boolean f() {
            this.f44248c.setSystemBarsAppearance(0, 0);
            return (this.f44248c.getSystemBarsAppearance() & 8) != 0;
        }

        @Override // androidx.core.view.r4.g
        void g(h hVar) {
            WindowInsetsController.OnControllableInsetsChangedListener onControllableInsetsChangedListenerA = v4.a(this.f44250e.remove(hVar));
            if (onControllableInsetsChangedListenerA != null) {
                this.f44248c.removeOnControllableInsetsChangedListener(onControllableInsetsChangedListenerA);
            }
        }

        @Override // androidx.core.view.r4.g
        public void h(boolean z10) {
            if (z10) {
                if (this.f44251f != null) {
                    m(16);
                }
                this.f44248c.setSystemBarsAppearance(16, 16);
            } else {
                if (this.f44251f != null) {
                    n(16);
                }
                this.f44248c.setSystemBarsAppearance(0, 16);
            }
        }

        @Override // androidx.core.view.r4.g
        public void i(boolean z10) {
            if (z10) {
                if (this.f44251f != null) {
                    m(8192);
                }
                this.f44248c.setSystemBarsAppearance(8, 8);
            } else {
                if (this.f44251f != null) {
                    n(8192);
                }
                this.f44248c.setSystemBarsAppearance(0, 8);
            }
        }

        @Override // androidx.core.view.r4.g
        void j(int i10) {
            Window window = this.f44251f;
            if (window == null) {
                this.f44248c.setSystemBarsBehavior(i10);
                return;
            }
            window.getDecorView().setTag(356039078, Integer.valueOf(i10));
            if (i10 == 0) {
                n(6144);
                return;
            }
            if (i10 == 1) {
                n(4096);
                m(2048);
            } else {
                if (i10 != 2) {
                    return;
                }
                n(2048);
                m(4096);
            }
        }

        @Override // androidx.core.view.r4.g
        void k(int i10) {
            if ((i10 & 8) != 0) {
                this.f44249d.b();
            }
            this.f44248c.show(i10 & (-9));
        }

        protected void m(int i10) {
            View decorView = this.f44251f.getDecorView();
            decorView.setSystemUiVisibility(i10 | decorView.getSystemUiVisibility());
        }

        protected void n(int i10) {
            View decorView = this.f44251f.getDecorView();
            decorView.setSystemUiVisibility((~i10) & decorView.getSystemUiVisibility());
        }

        d(Window window, r4 r4Var, m1 m1Var) {
            this(window.getInsetsController(), r4Var, m1Var);
            this.f44251f = window;
        }
    }

    public r4(Window window, View view) {
        m1 m1Var = new m1(view);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 35) {
            this.f44244a = new f(window, this, m1Var);
        } else if (i10 >= 30) {
            this.f44244a = new d(window, this, m1Var);
        } else {
            this.f44244a = new c(window, m1Var);
        }
    }
}