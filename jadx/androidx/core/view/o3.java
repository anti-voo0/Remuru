package androidx.core.view;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import androidx.annotation.c1;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: compiled from: WindowInsetsCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public class o3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f44127b = "WindowInsetsCompat";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o3 f44128c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f44129a;

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    @SuppressLint({"SoonBlockedPrivateApi"})
    @androidx.annotation.x0(21)
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static Field f44130a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static Field f44131b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static Field f44132c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static boolean f44133d;

        static {
            try {
                Field declaredField = View.class.getDeclaredField("mAttachInfo");
                f44130a = declaredField;
                declaredField.setAccessible(true);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                Field declaredField2 = cls.getDeclaredField("mStableInsets");
                f44131b = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = cls.getDeclaredField("mContentInsets");
                f44132c = declaredField3;
                declaredField3.setAccessible(true);
                f44133d = true;
            } catch (ReflectiveOperationException e10) {
                e10.getMessage();
            }
        }

        private a() {
        }

        public static o3 a(View view) {
            if (f44133d && view.isAttachedToWindow()) {
                try {
                    Object obj = f44130a.get(view.getRootView());
                    if (obj != null) {
                        Rect rect = (Rect) f44131b.get(obj);
                        Rect rect2 = (Rect) f44132c.get(obj);
                        if (rect != null && rect2 != null) {
                            b bVar = new b();
                            bVar.f(androidx.core.graphics.m.e(rect));
                            bVar.h(androidx.core.graphics.m.e(rect2));
                            o3 o3VarA = bVar.a();
                            o3VarA.H(o3VarA);
                            o3VarA.d(view.getRootView());
                            return o3VarA;
                        }
                    }
                } catch (IllegalAccessException e10) {
                    e10.getMessage();
                }
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    @androidx.annotation.x0(30)
    private static class e extends d {
        e() {
        }

        @Override // androidx.core.view.o3.g
        void d(int i10, androidx.core.graphics.m mVar) {
            this.f44141c.setInsets(q.a(i10), mVar.h());
        }

        @Override // androidx.core.view.o3.g
        void e(int i10, androidx.core.graphics.m mVar) {
            this.f44141c.setInsetsIgnoringVisibility(q.a(i10), mVar.h());
        }

        @Override // androidx.core.view.o3.g
        void k(int i10, boolean z10) {
            this.f44141c.setVisible(q.a(i10), z10);
        }

        e(o3 o3Var) {
            super(o3Var);
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    @androidx.annotation.x0(34)
    private static class f extends e {
        f() {
        }

        @Override // androidx.core.view.o3.e, androidx.core.view.o3.g
        void d(int i10, androidx.core.graphics.m mVar) {
            this.f44141c.setInsets(r.a(i10), mVar.h());
        }

        @Override // androidx.core.view.o3.e, androidx.core.view.o3.g
        void e(int i10, androidx.core.graphics.m mVar) {
            this.f44141c.setInsetsIgnoringVisibility(r.a(i10), mVar.h());
        }

        @Override // androidx.core.view.o3.e, androidx.core.view.o3.g
        void k(int i10, boolean z10) {
            this.f44141c.setVisible(r.a(i10), z10);
        }

        f(o3 o3Var) {
            super(o3Var);
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final o3 f44142a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        androidx.core.graphics.m[] f44143b;

        g() {
            this(new o3((o3) null));
        }

        protected final void a() {
            androidx.core.graphics.m[] mVarArr = this.f44143b;
            if (mVarArr != null) {
                androidx.core.graphics.m mVarF = mVarArr[0];
                androidx.core.graphics.m mVarF2 = mVarArr[1];
                if (mVarF2 == null) {
                    mVarF2 = this.f44142a.f(2);
                }
                if (mVarF == null) {
                    mVarF = this.f44142a.f(1);
                }
                i(androidx.core.graphics.m.b(mVarF, mVarF2));
                androidx.core.graphics.m mVar = this.f44143b[p.e(16)];
                if (mVar != null) {
                    h(mVar);
                }
                androidx.core.graphics.m mVar2 = this.f44143b[p.e(32)];
                if (mVar2 != null) {
                    f(mVar2);
                }
                androidx.core.graphics.m mVar3 = this.f44143b[p.e(64)];
                if (mVar3 != null) {
                    j(mVar3);
                }
            }
        }

        o3 b() {
            a();
            return this.f44142a;
        }

        void c(z zVar) {
        }

        void d(int i10, androidx.core.graphics.m mVar) {
            if (this.f44143b == null) {
                this.f44143b = new androidx.core.graphics.m[10];
            }
            for (int i11 = 1; i11 <= 512; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    this.f44143b[p.e(i11)] = mVar;
                }
            }
        }

        void e(int i10, androidx.core.graphics.m mVar) {
            if (i10 == 8) {
                throw new IllegalArgumentException("Ignoring visibility inset not available for IME");
            }
        }

        void f(androidx.core.graphics.m mVar) {
        }

        void g(androidx.core.graphics.m mVar) {
        }

        void h(androidx.core.graphics.m mVar) {
        }

        void i(androidx.core.graphics.m mVar) {
        }

        void j(androidx.core.graphics.m mVar) {
        }

        void k(int i10, boolean z10) {
        }

        g(o3 o3Var) {
            this.f44142a = o3Var;
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    @androidx.annotation.x0(28)
    private static class j extends i {
        j(o3 o3Var, WindowInsets windowInsets) {
            super(o3Var, windowInsets);
        }

        @Override // androidx.core.view.o3.n
        o3 a() {
            return o3.L(this.f44150c.consumeDisplayCutout());
        }

        @Override // androidx.core.view.o3.h, androidx.core.view.o3.n
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof j)) {
                return false;
            }
            j jVar = (j) obj;
            return Objects.equals(this.f44150c, jVar.f44150c) && Objects.equals(this.f44154g, jVar.f44154g) && h.C(this.f44155h, jVar.f44155h);
        }

        @Override // androidx.core.view.o3.n
        z f() {
            return z.j(this.f44150c.getDisplayCutout());
        }

        @Override // androidx.core.view.o3.n
        public int hashCode() {
            return this.f44150c.hashCode();
        }

        j(o3 o3Var, j jVar) {
            super(o3Var, jVar);
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    @androidx.annotation.x0(30)
    private static class l extends k {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        static final o3 f44160s = o3.L(WindowInsets.CONSUMED);

        l(o3 o3Var, WindowInsets windowInsets) {
            super(o3Var, windowInsets);
        }

        @Override // androidx.core.view.o3.h, androidx.core.view.o3.n
        final void d(View view) {
        }

        @Override // androidx.core.view.o3.h, androidx.core.view.o3.n
        public androidx.core.graphics.m g(int i10) {
            return androidx.core.graphics.m.g(this.f44150c.getInsets(q.a(i10)));
        }

        @Override // androidx.core.view.o3.h, androidx.core.view.o3.n
        public androidx.core.graphics.m h(int i10) {
            return androidx.core.graphics.m.g(this.f44150c.getInsetsIgnoringVisibility(q.a(i10)));
        }

        @Override // androidx.core.view.o3.h, androidx.core.view.o3.n
        public boolean q(int i10) {
            return this.f44150c.isVisible(q.a(i10));
        }

        l(o3 o3Var, l lVar) {
            super(o3Var, lVar);
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    @androidx.annotation.x0(34)
    private static class m extends l {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        static final o3 f44161t = o3.L(WindowInsets.CONSUMED);

        m(o3 o3Var, WindowInsets windowInsets) {
            super(o3Var, windowInsets);
        }

        @Override // androidx.core.view.o3.l, androidx.core.view.o3.h, androidx.core.view.o3.n
        public androidx.core.graphics.m g(int i10) {
            return androidx.core.graphics.m.g(this.f44150c.getInsets(r.a(i10)));
        }

        @Override // androidx.core.view.o3.l, androidx.core.view.o3.h, androidx.core.view.o3.n
        public androidx.core.graphics.m h(int i10) {
            return androidx.core.graphics.m.g(this.f44150c.getInsetsIgnoringVisibility(r.a(i10)));
        }

        @Override // androidx.core.view.o3.l, androidx.core.view.o3.h, androidx.core.view.o3.n
        public boolean q(int i10) {
            return this.f44150c.isVisible(r.a(i10));
        }

        m(o3 o3Var, m mVar) {
            super(o3Var, mVar);
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    private static class n {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final o3 f44162b = new b().a().a().b().c();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final o3 f44163a;

        n(o3 o3Var) {
            this.f44163a = o3Var;
        }

        o3 a() {
            return this.f44163a;
        }

        o3 b() {
            return this.f44163a;
        }

        o3 c() {
            return this.f44163a;
        }

        void d(View view) {
        }

        void e(o3 o3Var) {
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof n)) {
                return false;
            }
            n nVar = (n) obj;
            return p() == nVar.p() && o() == nVar.o() && Objects.equals(l(), nVar.l()) && Objects.equals(j(), nVar.j()) && Objects.equals(f(), nVar.f());
        }

        z f() {
            return null;
        }

        androidx.core.graphics.m g(int i10) {
            return androidx.core.graphics.m.f43019e;
        }

        androidx.core.graphics.m h(int i10) {
            if ((i10 & 8) == 0) {
                return androidx.core.graphics.m.f43019e;
            }
            throw new IllegalArgumentException("Unable to query the maximum insets for IME");
        }

        public int hashCode() {
            return Objects.hash(Boolean.valueOf(p()), Boolean.valueOf(o()), l(), j(), f());
        }

        androidx.core.graphics.m i() {
            return l();
        }

        androidx.core.graphics.m j() {
            return androidx.core.graphics.m.f43019e;
        }

        androidx.core.graphics.m k() {
            return l();
        }

        androidx.core.graphics.m l() {
            return androidx.core.graphics.m.f43019e;
        }

        androidx.core.graphics.m m() {
            return l();
        }

        o3 n(int i10, int i11, int i12, int i13) {
            return f44162b;
        }

        boolean o() {
            return false;
        }

        boolean p() {
            return false;
        }

        boolean q(int i10) {
            return true;
        }

        public void r(androidx.core.graphics.m[] mVarArr) {
        }

        void s(androidx.core.graphics.m mVar) {
        }

        void t(o3 o3Var) {
        }

        public void u(androidx.core.graphics.m mVar) {
        }

        void v(int i10) {
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    public static final class o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final int f44164a = 1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f44165b = 2;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f44166c = 4;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f44167d = 8;

        /* JADX INFO: compiled from: WindowInsetsCompat.java */
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @Retention(RetentionPolicy.SOURCE)
        public @interface a {
        }

        private o() {
        }

        public static int a() {
            return 15;
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    public static final class p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final int f44168a = 1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final int f44169b = 1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final int f44170c = 2;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final int f44171d = 4;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final int f44172e = 8;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final int f44173f = 16;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        static final int f44174g = 32;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        static final int f44175h = 64;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        static final int f44176i = 128;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        static final int f44177j = 256;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        static final int f44178k = 512;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        static final int f44179l = 512;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        static final int f44180m = 10;

        /* JADX INFO: compiled from: WindowInsetsCompat.java */
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @Retention(RetentionPolicy.SOURCE)
        public @interface a {
        }

        private p() {
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @SuppressLint({"WrongConstant"})
        static int a() {
            return -1;
        }

        public static int b() {
            return 4;
        }

        public static int c() {
            return 128;
        }

        public static int d() {
            return 8;
        }

        static int e(int i10) {
            if (i10 == 1) {
                return 0;
            }
            if (i10 == 2) {
                return 1;
            }
            if (i10 == 4) {
                return 2;
            }
            if (i10 == 8) {
                return 3;
            }
            if (i10 == 16) {
                return 4;
            }
            if (i10 == 32) {
                return 5;
            }
            if (i10 == 64) {
                return 6;
            }
            if (i10 == 128) {
                return 7;
            }
            if (i10 == 256) {
                return 8;
            }
            if (i10 == 512) {
                return 9;
            }
            throw new IllegalArgumentException(android.support.v4.media.a.a("type needs to be >= FIRST and <= LAST, type=", i10));
        }

        public static int f() {
            return 32;
        }

        public static int g() {
            return 2;
        }

        public static int h() {
            return 1;
        }

        public static int i() {
            return 519;
        }

        public static int j() {
            return 16;
        }

        public static int k() {
            return 512;
        }

        public static int l() {
            return 64;
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    @androidx.annotation.x0(30)
    private static final class q {
        private q() {
        }

        static int a(int i10) {
            int iStatusBars;
            int i11 = 0;
            for (int i12 = 1; i12 <= 512; i12 <<= 1) {
                if ((i10 & i12) != 0) {
                    if (i12 == 1) {
                        iStatusBars = WindowInsets.Type.statusBars();
                    } else if (i12 == 2) {
                        iStatusBars = WindowInsets.Type.navigationBars();
                    } else if (i12 == 4) {
                        iStatusBars = WindowInsets.Type.captionBar();
                    } else if (i12 == 8) {
                        iStatusBars = WindowInsets.Type.ime();
                    } else if (i12 == 16) {
                        iStatusBars = WindowInsets.Type.systemGestures();
                    } else if (i12 == 32) {
                        iStatusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i12 == 64) {
                        iStatusBars = WindowInsets.Type.tappableElement();
                    } else if (i12 == 128) {
                        iStatusBars = WindowInsets.Type.displayCutout();
                    }
                    i11 |= iStatusBars;
                }
            }
            return i11;
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    @androidx.annotation.x0(34)
    private static final class r {
        private r() {
        }

        static int a(int i10) {
            int iStatusBars;
            int i11 = 0;
            for (int i12 = 1; i12 <= 512; i12 <<= 1) {
                if ((i10 & i12) != 0) {
                    if (i12 == 1) {
                        iStatusBars = WindowInsets.Type.statusBars();
                    } else if (i12 == 2) {
                        iStatusBars = WindowInsets.Type.navigationBars();
                    } else if (i12 == 4) {
                        iStatusBars = WindowInsets.Type.captionBar();
                    } else if (i12 == 8) {
                        iStatusBars = WindowInsets.Type.ime();
                    } else if (i12 == 16) {
                        iStatusBars = WindowInsets.Type.systemGestures();
                    } else if (i12 == 32) {
                        iStatusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i12 == 64) {
                        iStatusBars = WindowInsets.Type.tappableElement();
                    } else if (i12 == 128) {
                        iStatusBars = WindowInsets.Type.displayCutout();
                    } else if (i12 == 512) {
                        iStatusBars = WindowInsets.Type.systemOverlays();
                    }
                    i11 |= iStatusBars;
                }
            }
            return i11;
        }
    }

    static {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34) {
            f44128c = m.f44161t;
        } else if (i10 >= 30) {
            f44128c = l.f44160s;
        } else {
            f44128c = n.f44162b;
        }
    }

    @androidx.annotation.x0(20)
    private o3(WindowInsets windowInsets) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34) {
            this.f44129a = new m(this, windowInsets);
            return;
        }
        if (i10 >= 30) {
            this.f44129a = new l(this, windowInsets);
            return;
        }
        if (i10 >= 29) {
            this.f44129a = new k(this, windowInsets);
        } else if (i10 >= 28) {
            this.f44129a = new j(this, windowInsets);
        } else {
            this.f44129a = new i(this, windowInsets);
        }
    }

    @androidx.annotation.x0(20)
    public static o3 L(WindowInsets windowInsets) {
        return M(windowInsets, null);
    }

    @androidx.annotation.x0(20)
    public static o3 M(WindowInsets windowInsets, View view) {
        windowInsets.getClass();
        o3 o3Var = new o3(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            o3Var.H(y1.t0(view));
            o3Var.d(view.getRootView());
            o3Var.J(view.getWindowSystemUiVisibility());
        }
        return o3Var;
    }

    static androidx.core.graphics.m z(androidx.core.graphics.m mVar, int i10, int i11, int i12, int i13) {
        int iMax = Math.max(0, mVar.f43020a - i10);
        int iMax2 = Math.max(0, mVar.f43021b - i11);
        int iMax3 = Math.max(0, mVar.f43022c - i12);
        int iMax4 = Math.max(0, mVar.f43023d - i13);
        return (iMax == i10 && iMax2 == i11 && iMax3 == i12 && iMax4 == i13) ? mVar : androidx.core.graphics.m.d(iMax, iMax2, iMax3, iMax4);
    }

    public boolean A() {
        return this.f44129a.o();
    }

    public boolean B() {
        return this.f44129a.p();
    }

    public boolean C(int i10) {
        return this.f44129a.q(i10);
    }

    @Deprecated
    public o3 D(int i10, int i11, int i12, int i13) {
        b bVar = new b(this);
        bVar.h(androidx.core.graphics.m.d(i10, i11, i12, i13));
        return bVar.a();
    }

    @Deprecated
    public o3 E(Rect rect) {
        b bVar = new b(this);
        bVar.h(androidx.core.graphics.m.e(rect));
        return bVar.a();
    }

    void F(androidx.core.graphics.m[] mVarArr) {
        this.f44129a.r(mVarArr);
    }

    void G(androidx.core.graphics.m mVar) {
        this.f44129a.s(mVar);
    }

    void H(o3 o3Var) {
        this.f44129a.t(o3Var);
    }

    void I(androidx.core.graphics.m mVar) {
        this.f44129a.u(mVar);
    }

    void J(int i10) {
        this.f44129a.v(i10);
    }

    @androidx.annotation.x0(20)
    public WindowInsets K() {
        n nVar = this.f44129a;
        if (nVar instanceof h) {
            return ((h) nVar).f44150c;
        }
        return null;
    }

    @Deprecated
    public o3 a() {
        return this.f44129a.a();
    }

    @Deprecated
    public o3 b() {
        return this.f44129a.b();
    }

    @Deprecated
    public o3 c() {
        return this.f44129a.c();
    }

    void d(View view) {
        this.f44129a.d(view);
    }

    public z e() {
        return this.f44129a.f();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof o3) {
            return Objects.equals(this.f44129a, ((o3) obj).f44129a);
        }
        return false;
    }

    public androidx.core.graphics.m f(int i10) {
        return this.f44129a.g(i10);
    }

    public androidx.core.graphics.m g(int i10) {
        return this.f44129a.h(i10);
    }

    @Deprecated
    public androidx.core.graphics.m h() {
        return this.f44129a.i();
    }

    public int hashCode() {
        n nVar = this.f44129a;
        if (nVar == null) {
            return 0;
        }
        return nVar.hashCode();
    }

    @Deprecated
    public int i() {
        return this.f44129a.j().f43023d;
    }

    @Deprecated
    public int j() {
        return this.f44129a.j().f43020a;
    }

    @Deprecated
    public int k() {
        return this.f44129a.j().f43022c;
    }

    @Deprecated
    public int l() {
        return this.f44129a.j().f43021b;
    }

    @Deprecated
    public androidx.core.graphics.m m() {
        return this.f44129a.j();
    }

    @Deprecated
    public androidx.core.graphics.m n() {
        return this.f44129a.k();
    }

    @Deprecated
    public int o() {
        return this.f44129a.l().f43023d;
    }

    @Deprecated
    public int p() {
        return this.f44129a.l().f43020a;
    }

    @Deprecated
    public int q() {
        return this.f44129a.l().f43022c;
    }

    @Deprecated
    public int r() {
        return this.f44129a.l().f43021b;
    }

    @Deprecated
    public androidx.core.graphics.m s() {
        return this.f44129a.l();
    }

    @Deprecated
    public androidx.core.graphics.m t() {
        return this.f44129a.m();
    }

    public boolean u() {
        androidx.core.graphics.m mVarF = f(-1);
        androidx.core.graphics.m mVar = androidx.core.graphics.m.f43019e;
        return (mVarF.equals(mVar) && g(-9).equals(mVar) && e() == null) ? false : true;
    }

    @Deprecated
    public boolean v() {
        return !this.f44129a.j().equals(androidx.core.graphics.m.f43019e);
    }

    @Deprecated
    public boolean w() {
        return !this.f44129a.l().equals(androidx.core.graphics.m.f43019e);
    }

    public o3 x(@androidx.annotation.g0(from = 0) int i10, @androidx.annotation.g0(from = 0) int i11, @androidx.annotation.g0(from = 0) int i12, @androidx.annotation.g0(from = 0) int i13) {
        return this.f44129a.n(i10, i11, i12, i13);
    }

    public o3 y(androidx.core.graphics.m mVar) {
        return x(mVar.f43020a, mVar.f43021b, mVar.f43022c, mVar.f43023d);
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    @androidx.annotation.x0(api = 20)
    private static class c extends g {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static Field f44135e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static boolean f44136f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static Constructor<WindowInsets> f44137g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static boolean f44138h;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private WindowInsets f44139c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private androidx.core.graphics.m f44140d;

        c() {
            this.f44139c = l();
        }

        private static WindowInsets l() {
            if (!f44136f) {
                try {
                    f44135e = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException unused) {
                }
                f44136f = true;
            }
            Field field = f44135e;
            if (field != null) {
                try {
                    WindowInsets windowInsets = (WindowInsets) field.get(null);
                    if (windowInsets != null) {
                        return new WindowInsets(windowInsets);
                    }
                } catch (ReflectiveOperationException unused2) {
                }
            }
            if (!f44138h) {
                try {
                    f44137g = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException unused3) {
                }
                f44138h = true;
            }
            Constructor<WindowInsets> constructor = f44137g;
            if (constructor != null) {
                try {
                    return constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException unused4) {
                }
            }
            return null;
        }

        @Override // androidx.core.view.o3.g
        o3 b() {
            a();
            o3 o3VarL = o3.L(this.f44139c);
            o3VarL.F(this.f44143b);
            o3VarL.I(this.f44140d);
            return o3VarL;
        }

        @Override // androidx.core.view.o3.g
        void g(androidx.core.graphics.m mVar) {
            this.f44140d = mVar;
        }

        @Override // androidx.core.view.o3.g
        void i(androidx.core.graphics.m mVar) {
            WindowInsets windowInsets = this.f44139c;
            if (windowInsets != null) {
                this.f44139c = windowInsets.replaceSystemWindowInsets(mVar.f43020a, mVar.f43021b, mVar.f43022c, mVar.f43023d);
            }
        }

        c(o3 o3Var) {
            super(o3Var);
            this.f44139c = o3Var.K();
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    @androidx.annotation.x0(api = 29)
    private static class d extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final WindowInsets.Builder f44141c;

        d() {
            this.f44141c = androidx.core.splashscreen.k.a();
        }

        @Override // androidx.core.view.o3.g
        o3 b() {
            a();
            o3 o3VarL = o3.L(this.f44141c.build());
            o3VarL.F(this.f44143b);
            return o3VarL;
        }

        @Override // androidx.core.view.o3.g
        void c(z zVar) {
            this.f44141c.setDisplayCutout(zVar != null ? zVar.i() : null);
        }

        @Override // androidx.core.view.o3.g
        void f(androidx.core.graphics.m mVar) {
            this.f44141c.setMandatorySystemGestureInsets(mVar.h());
        }

        @Override // androidx.core.view.o3.g
        void g(androidx.core.graphics.m mVar) {
            this.f44141c.setStableInsets(mVar.h());
        }

        @Override // androidx.core.view.o3.g
        void h(androidx.core.graphics.m mVar) {
            this.f44141c.setSystemGestureInsets(mVar.h());
        }

        @Override // androidx.core.view.o3.g
        void i(androidx.core.graphics.m mVar) {
            this.f44141c.setSystemWindowInsets(mVar.h());
        }

        @Override // androidx.core.view.o3.g
        void j(androidx.core.graphics.m mVar) {
            this.f44141c.setTappableElementInsets(mVar.h());
        }

        d(o3 o3Var) {
            WindowInsets.Builder builderA;
            super(o3Var);
            WindowInsets windowInsetsK = o3Var.K();
            if (windowInsetsK != null) {
                builderA = v3.a(windowInsetsK);
            } else {
                builderA = androidx.core.splashscreen.k.a();
            }
            this.f44141c = builderA;
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    @androidx.annotation.x0(21)
    private static class i extends h {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private androidx.core.graphics.m f44156o;

        i(o3 o3Var, WindowInsets windowInsets) {
            super(o3Var, windowInsets);
            this.f44156o = null;
        }

        @Override // androidx.core.view.o3.n
        o3 b() {
            return o3.L(this.f44150c.consumeStableInsets());
        }

        @Override // androidx.core.view.o3.n
        o3 c() {
            return o3.L(this.f44150c.consumeSystemWindowInsets());
        }

        @Override // androidx.core.view.o3.n
        final androidx.core.graphics.m j() {
            if (this.f44156o == null) {
                this.f44156o = androidx.core.graphics.m.d(this.f44150c.getStableInsetLeft(), this.f44150c.getStableInsetTop(), this.f44150c.getStableInsetRight(), this.f44150c.getStableInsetBottom());
            }
            return this.f44156o;
        }

        @Override // androidx.core.view.o3.n
        boolean o() {
            return this.f44150c.isConsumed();
        }

        @Override // androidx.core.view.o3.n
        public void u(androidx.core.graphics.m mVar) {
            this.f44156o = mVar;
        }

        i(o3 o3Var, i iVar) {
            super(o3Var, iVar);
            this.f44156o = null;
            this.f44156o = iVar.f44156o;
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    @androidx.annotation.x0(20)
    private static class h extends n {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final int f44144i = 6;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static boolean f44145j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static Method f44146k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static Class<?> f44147l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static Field f44148m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static Field f44149n;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final WindowInsets f44150c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private androidx.core.graphics.m[] f44151d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private androidx.core.graphics.m f44152e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private o3 f44153f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        androidx.core.graphics.m f44154g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f44155h;

        h(o3 o3Var, WindowInsets windowInsets) {
            super(o3Var);
            this.f44152e = null;
            this.f44150c = windowInsets;
        }

        @SuppressLint({"PrivateApi"})
        private static void B() {
            try {
                f44146k = View.class.getDeclaredMethod("getViewRootImpl", null);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                f44147l = cls;
                f44148m = cls.getDeclaredField("mVisibleInsets");
                f44149n = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
                f44148m.setAccessible(true);
                f44149n.setAccessible(true);
            } catch (ReflectiveOperationException e10) {
                e10.getMessage();
            }
            f44145j = true;
        }

        static boolean C(int i10, int i11) {
            return (i10 & 6) == (i11 & 6);
        }

        @SuppressLint({"WrongConstant"})
        private androidx.core.graphics.m w(int i10, boolean z10) {
            androidx.core.graphics.m mVarB = androidx.core.graphics.m.f43019e;
            for (int i11 = 1; i11 <= 512; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    mVarB = androidx.core.graphics.m.b(mVarB, x(i11, z10));
                }
            }
            return mVarB;
        }

        private androidx.core.graphics.m y() {
            o3 o3Var = this.f44153f;
            return o3Var != null ? o3Var.m() : androidx.core.graphics.m.f43019e;
        }

        private androidx.core.graphics.m z(View view) {
            if (Build.VERSION.SDK_INT >= 30) {
                throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            }
            if (!f44145j) {
                B();
            }
            Method method = f44146k;
            if (method != null && f44147l != null && f44148m != null) {
                try {
                    Object objInvoke = method.invoke(view, null);
                    if (objInvoke == null) {
                        return null;
                    }
                    Rect rect = (Rect) f44148m.get(f44149n.get(objInvoke));
                    if (rect != null) {
                        return androidx.core.graphics.m.e(rect);
                    }
                    return null;
                } catch (ReflectiveOperationException e10) {
                    e10.getMessage();
                }
            }
            return null;
        }

        protected boolean A(int i10) {
            if (i10 != 1 && i10 != 2) {
                if (i10 == 4) {
                    return false;
                }
                if (i10 != 8 && i10 != 128) {
                    return true;
                }
            }
            return !x(i10, false).equals(androidx.core.graphics.m.f43019e);
        }

        @Override // androidx.core.view.o3.n
        void d(View view) {
            androidx.core.graphics.m mVarZ = z(view);
            if (mVarZ == null) {
                mVarZ = androidx.core.graphics.m.f43019e;
            }
            s(mVarZ);
        }

        @Override // androidx.core.view.o3.n
        void e(o3 o3Var) {
            o3Var.H(this.f44153f);
            o3Var.G(this.f44154g);
            o3Var.J(this.f44155h);
        }

        @Override // androidx.core.view.o3.n
        public boolean equals(Object obj) {
            if (!super.equals(obj)) {
                return false;
            }
            h hVar = (h) obj;
            return Objects.equals(this.f44154g, hVar.f44154g) && C(this.f44155h, hVar.f44155h);
        }

        @Override // androidx.core.view.o3.n
        public androidx.core.graphics.m g(int i10) {
            return w(i10, false);
        }

        @Override // androidx.core.view.o3.n
        public androidx.core.graphics.m h(int i10) {
            return w(i10, true);
        }

        @Override // androidx.core.view.o3.n
        final androidx.core.graphics.m l() {
            if (this.f44152e == null) {
                this.f44152e = androidx.core.graphics.m.d(this.f44150c.getSystemWindowInsetLeft(), this.f44150c.getSystemWindowInsetTop(), this.f44150c.getSystemWindowInsetRight(), this.f44150c.getSystemWindowInsetBottom());
            }
            return this.f44152e;
        }

        @Override // androidx.core.view.o3.n
        o3 n(int i10, int i11, int i12, int i13) {
            b bVar = new b(o3.L(this.f44150c));
            bVar.h(o3.z(l(), i10, i11, i12, i13));
            bVar.f(o3.z(j(), i10, i11, i12, i13));
            return bVar.a();
        }

        @Override // androidx.core.view.o3.n
        boolean p() {
            return this.f44150c.isRound();
        }

        @Override // androidx.core.view.o3.n
        @SuppressLint({"WrongConstant"})
        boolean q(int i10) {
            for (int i11 = 1; i11 <= 512; i11 <<= 1) {
                if ((i10 & i11) != 0 && !A(i11)) {
                    return false;
                }
            }
            return true;
        }

        @Override // androidx.core.view.o3.n
        public void r(androidx.core.graphics.m[] mVarArr) {
            this.f44151d = mVarArr;
        }

        @Override // androidx.core.view.o3.n
        void s(androidx.core.graphics.m mVar) {
            this.f44154g = mVar;
        }

        @Override // androidx.core.view.o3.n
        void t(o3 o3Var) {
            this.f44153f = o3Var;
        }

        @Override // androidx.core.view.o3.n
        void v(int i10) {
            this.f44155h = i10;
        }

        protected androidx.core.graphics.m x(int i10, boolean z10) {
            androidx.core.graphics.m mVarM;
            int i11;
            if (i10 == 1) {
                return z10 ? androidx.core.graphics.m.d(0, Math.max(y().f43021b, l().f43021b), 0, 0) : (this.f44155h & 4) != 0 ? androidx.core.graphics.m.f43019e : androidx.core.graphics.m.d(0, l().f43021b, 0, 0);
            }
            if (i10 == 2) {
                if (z10) {
                    androidx.core.graphics.m mVarY = y();
                    androidx.core.graphics.m mVarJ = j();
                    return androidx.core.graphics.m.d(Math.max(mVarY.f43020a, mVarJ.f43020a), 0, Math.max(mVarY.f43022c, mVarJ.f43022c), Math.max(mVarY.f43023d, mVarJ.f43023d));
                }
                if ((this.f44155h & 2) != 0) {
                    return androidx.core.graphics.m.f43019e;
                }
                androidx.core.graphics.m mVarL = l();
                o3 o3Var = this.f44153f;
                mVarM = o3Var != null ? o3Var.m() : null;
                int iMin = mVarL.f43023d;
                if (mVarM != null) {
                    iMin = Math.min(iMin, mVarM.f43023d);
                }
                return androidx.core.graphics.m.d(mVarL.f43020a, 0, mVarL.f43022c, iMin);
            }
            if (i10 != 8) {
                if (i10 == 16) {
                    return k();
                }
                if (i10 == 32) {
                    return i();
                }
                if (i10 == 64) {
                    return m();
                }
                if (i10 != 128) {
                    return androidx.core.graphics.m.f43019e;
                }
                o3 o3Var2 = this.f44153f;
                z zVarE = o3Var2 != null ? o3Var2.e() : f();
                return zVarE != null ? androidx.core.graphics.m.d(zVarE.e(), zVarE.g(), zVarE.f(), zVarE.d()) : androidx.core.graphics.m.f43019e;
            }
            androidx.core.graphics.m[] mVarArr = this.f44151d;
            mVarM = mVarArr != null ? mVarArr[p.e(8)] : null;
            if (mVarM != null) {
                return mVarM;
            }
            androidx.core.graphics.m mVarL2 = l();
            androidx.core.graphics.m mVarY2 = y();
            int i12 = mVarL2.f43023d;
            if (i12 > mVarY2.f43023d) {
                return androidx.core.graphics.m.d(0, 0, 0, i12);
            }
            androidx.core.graphics.m mVar = this.f44154g;
            return (mVar == null || mVar.equals(androidx.core.graphics.m.f43019e) || (i11 = this.f44154g.f43023d) <= mVarY2.f43023d) ? androidx.core.graphics.m.f43019e : androidx.core.graphics.m.d(0, 0, 0, i11);
        }

        h(o3 o3Var, h hVar) {
            this(o3Var, new WindowInsets(hVar.f44150c));
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    @androidx.annotation.x0(29)
    private static class k extends j {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private androidx.core.graphics.m f44157p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private androidx.core.graphics.m f44158q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private androidx.core.graphics.m f44159r;

        k(o3 o3Var, WindowInsets windowInsets) {
            super(o3Var, windowInsets);
            this.f44157p = null;
            this.f44158q = null;
            this.f44159r = null;
        }

        @Override // androidx.core.view.o3.n
        androidx.core.graphics.m i() {
            if (this.f44158q == null) {
                this.f44158q = androidx.core.graphics.m.g(this.f44150c.getMandatorySystemGestureInsets());
            }
            return this.f44158q;
        }

        @Override // androidx.core.view.o3.n
        androidx.core.graphics.m k() {
            if (this.f44157p == null) {
                this.f44157p = androidx.core.graphics.m.g(this.f44150c.getSystemGestureInsets());
            }
            return this.f44157p;
        }

        @Override // androidx.core.view.o3.n
        androidx.core.graphics.m m() {
            if (this.f44159r == null) {
                this.f44159r = androidx.core.graphics.m.g(this.f44150c.getTappableElementInsets());
            }
            return this.f44159r;
        }

        @Override // androidx.core.view.o3.h, androidx.core.view.o3.n
        o3 n(int i10, int i11, int i12, int i13) {
            return o3.L(this.f44150c.inset(i10, i11, i12, i13));
        }

        @Override // androidx.core.view.o3.i, androidx.core.view.o3.n
        public void u(androidx.core.graphics.m mVar) {
        }

        k(o3 o3Var, k kVar) {
            super(o3Var, kVar);
            this.f44157p = null;
            this.f44158q = null;
            this.f44159r = null;
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final g f44134a;

        public b() {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 34) {
                this.f44134a = new f();
                return;
            }
            if (i10 >= 30) {
                this.f44134a = new e();
            } else if (i10 >= 29) {
                this.f44134a = new d();
            } else {
                this.f44134a = new c();
            }
        }

        public o3 a() {
            return this.f44134a.b();
        }

        public b b(z zVar) {
            this.f44134a.c(zVar);
            return this;
        }

        public b c(int i10, androidx.core.graphics.m mVar) {
            this.f44134a.d(i10, mVar);
            return this;
        }

        public b d(int i10, androidx.core.graphics.m mVar) {
            this.f44134a.e(i10, mVar);
            return this;
        }

        @Deprecated
        public b e(androidx.core.graphics.m mVar) {
            this.f44134a.f(mVar);
            return this;
        }

        @Deprecated
        public b f(androidx.core.graphics.m mVar) {
            this.f44134a.g(mVar);
            return this;
        }

        @Deprecated
        public b g(androidx.core.graphics.m mVar) {
            this.f44134a.h(mVar);
            return this;
        }

        @Deprecated
        public b h(androidx.core.graphics.m mVar) {
            this.f44134a.i(mVar);
            return this;
        }

        @Deprecated
        public b i(androidx.core.graphics.m mVar) {
            this.f44134a.j(mVar);
            return this;
        }

        public b j(int i10, boolean z10) {
            this.f44134a.k(i10, z10);
            return this;
        }

        public b(o3 o3Var) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 34) {
                this.f44134a = new f(o3Var);
                return;
            }
            if (i10 >= 30) {
                this.f44134a = new e(o3Var);
            } else if (i10 >= 29) {
                this.f44134a = new d(o3Var);
            } else {
                this.f44134a = new c(o3Var);
            }
        }
    }

    public o3(o3 o3Var) {
        if (o3Var != null) {
            n nVar = o3Var.f44129a;
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 34 && (nVar instanceof m)) {
                this.f44129a = new m(this, (m) nVar);
            } else if (i10 >= 30 && (nVar instanceof l)) {
                this.f44129a = new l(this, (l) nVar);
            } else if (i10 >= 29 && (nVar instanceof k)) {
                this.f44129a = new k(this, (k) nVar);
            } else if (i10 >= 28 && (nVar instanceof j)) {
                this.f44129a = new j(this, (j) nVar);
            } else if (nVar instanceof i) {
                this.f44129a = new i(this, (i) nVar);
            } else if (nVar instanceof h) {
                this.f44129a = new h(this, (h) nVar);
            } else {
                this.f44129a = new n(this);
            }
            nVar.e(this);
            return;
        }
        this.f44129a = new n(this);
    }
}