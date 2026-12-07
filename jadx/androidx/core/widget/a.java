package androidx.core.widget;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.core.view.y1;

/* JADX INFO: compiled from: AutoScrollHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements View.OnTouchListener {
    private static final int A = 315;
    private static final int B = 1575;
    private static final float C = Float.MAX_VALUE;
    private static final float D = 0.2f;
    private static final float E = 1.0f;
    private static final int F = ViewConfiguration.getTapTimeout();
    private static final int G = 500;
    private static final int H = 500;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final float f44402r = 0.0f;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final float f44403s = Float.MAX_VALUE;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final float f44404t = 0.0f;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f44405u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f44406v = 1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f44407w = 2;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int f44408x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f44409y = 1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f44410z = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final View f44413c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Runnable f44414d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f44417g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f44418h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f44422l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    boolean f44423m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    boolean f44424n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    boolean f44425o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f44426p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f44427q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final C0376a f44411a = new C0376a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Interpolator f44412b = new AccelerateInterpolator();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float[] f44415e = {0.0f, 0.0f};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float[] f44416f = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float[] f44419i = {0.0f, 0.0f};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float[] f44420j = {0.0f, 0.0f};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float[] f44421k = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* JADX INFO: renamed from: androidx.core.widget.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoScrollHelper.java */
    private static class C0376a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f44428a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f44429b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f44430c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f44431d;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private float f44437j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f44438k;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f44432e = Long.MIN_VALUE;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f44436i = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f44433f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f44434g = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f44435h = 0;

        C0376a() {
        }

        private float e(long j10) {
            if (j10 < this.f44432e) {
                return 0.0f;
            }
            long j11 = this.f44436i;
            if (j11 < 0 || j10 < j11) {
                return a.e((j10 - r0) / this.f44428a, 0.0f, 1.0f) * 0.5f;
            }
            float f10 = this.f44437j;
            return (f10 * a.e((j10 - j11) / this.f44438k, 0.0f, 1.0f)) + (1.0f - f10);
        }

        private float g(float f10) {
            return (f10 * 4.0f) + ((-4.0f) * f10 * f10);
        }

        public void a() {
            if (this.f44433f == 0) {
                throw new RuntimeException("Cannot compute scroll delta before calling start()");
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float fG = g(e(jCurrentAnimationTimeMillis));
            long j10 = jCurrentAnimationTimeMillis - this.f44433f;
            this.f44433f = jCurrentAnimationTimeMillis;
            float f10 = j10 * fG;
            this.f44434g = (int) (this.f44430c * f10);
            this.f44435h = (int) (f10 * this.f44431d);
        }

        public int b() {
            return this.f44434g;
        }

        public int c() {
            return this.f44435h;
        }

        public int d() {
            float f10 = this.f44430c;
            return (int) (f10 / Math.abs(f10));
        }

        public int f() {
            float f10 = this.f44431d;
            return (int) (f10 / Math.abs(f10));
        }

        public boolean h() {
            return this.f44436i > 0 && AnimationUtils.currentAnimationTimeMillis() > this.f44436i + ((long) this.f44438k);
        }

        public void i() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f44438k = a.f((int) (jCurrentAnimationTimeMillis - this.f44432e), 0, this.f44429b);
            this.f44437j = e(jCurrentAnimationTimeMillis);
            this.f44436i = jCurrentAnimationTimeMillis;
        }

        public void j(int i10) {
            this.f44429b = i10;
        }

        public void k(int i10) {
            this.f44428a = i10;
        }

        public void l(float f10, float f11) {
            this.f44430c = f10;
            this.f44431d = f11;
        }

        public void m() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f44432e = jCurrentAnimationTimeMillis;
            this.f44436i = -1L;
            this.f44433f = jCurrentAnimationTimeMillis;
            this.f44437j = 0.5f;
            this.f44434g = 0;
            this.f44435h = 0;
        }
    }

    /* JADX INFO: compiled from: AutoScrollHelper.java */
    private class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = a.this;
            if (aVar.f44425o) {
                if (aVar.f44423m) {
                    aVar.f44423m = false;
                    aVar.f44411a.m();
                }
                C0376a c0376a = a.this.f44411a;
                if (c0376a.h() || !a.this.x()) {
                    a.this.f44425o = false;
                    return;
                }
                a aVar2 = a.this;
                if (aVar2.f44424n) {
                    aVar2.f44424n = false;
                    aVar2.c();
                }
                c0376a.a();
                a.this.l(c0376a.b(), c0376a.c());
                y1.w1(a.this.f44413c, this);
            }
        }
    }

    public a(View view) {
        this.f44413c = view;
        float f10 = Resources.getSystem().getDisplayMetrics().density;
        float f11 = (int) ((1575.0f * f10) + 0.5f);
        r(f11, f11);
        float f12 = (int) ((f10 * 315.0f) + 0.5f);
        s(f12, f12);
        n(1);
        q(Float.MAX_VALUE, Float.MAX_VALUE);
        v(0.2f, 0.2f);
        w(1.0f, 1.0f);
        m(F);
        u(500);
        t(500);
    }

    private float d(int i10, float f10, float f11, float f12) {
        float fH = h(this.f44415e[i10], f11, this.f44416f[i10], f10);
        if (fH == 0.0f) {
            return 0.0f;
        }
        float f13 = this.f44419i[i10];
        float f14 = this.f44420j[i10];
        float f15 = this.f44421k[i10];
        float f16 = f13 * f12;
        return fH > 0.0f ? e(fH * f16, f14, f15) : -e((-fH) * f16, f14, f15);
    }

    static float e(float f10, float f11, float f12) {
        return f10 > f12 ? f12 : f10 < f11 ? f11 : f10;
    }

    static int f(int i10, int i11, int i12) {
        return i10 > i12 ? i12 : i10 < i11 ? i11 : i10;
    }

    private float g(float f10, float f11) {
        if (f11 == 0.0f) {
            return 0.0f;
        }
        int i10 = this.f44417g;
        if (i10 == 0 || i10 == 1) {
            if (f10 < f11) {
                if (f10 >= 0.0f) {
                    return 1.0f - (f10 / f11);
                }
                if (this.f44425o && i10 == 1) {
                    return 1.0f;
                }
            }
        } else if (i10 == 2 && f10 < 0.0f) {
            return f10 / (-f11);
        }
        return 0.0f;
    }

    private float h(float f10, float f11, float f12, float f13) {
        float interpolation;
        float fE = e(f10 * f11, 0.0f, f12);
        float fG = g(f11 - f13, fE) - g(f13, fE);
        if (fG < 0.0f) {
            interpolation = -this.f44412b.getInterpolation(-fG);
        } else {
            if (fG <= 0.0f) {
                return 0.0f;
            }
            interpolation = this.f44412b.getInterpolation(fG);
        }
        return e(interpolation, -1.0f, 1.0f);
    }

    private void k() {
        if (this.f44423m) {
            this.f44425o = false;
        } else {
            this.f44411a.i();
        }
    }

    private void y() {
        int i10;
        if (this.f44414d == null) {
            this.f44414d = new b();
        }
        this.f44425o = true;
        this.f44423m = true;
        if (this.f44422l || (i10 = this.f44418h) <= 0) {
            this.f44414d.run();
        } else {
            y1.x1(this.f44413c, this.f44414d, i10);
        }
        this.f44422l = true;
    }

    public abstract boolean a(int i10);

    public abstract boolean b(int i10);

    void c() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        this.f44413c.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    public boolean i() {
        return this.f44426p;
    }

    public boolean j() {
        return this.f44427q;
    }

    public abstract void l(int i10, int i11);

    public a m(int i10) {
        this.f44418h = i10;
        return this;
    }

    public a n(int i10) {
        this.f44417g = i10;
        return this;
    }

    public a o(boolean z10) {
        if (this.f44426p && !z10) {
            k();
        }
        this.f44426p = z10;
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005c  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.f44426p) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.f44424n = true;
                this.f44422l = false;
            } else if (actionMasked == 1) {
                k();
                if (!this.f44427q && this.f44425o) {
                    return true;
                }
            } else {
                if (actionMasked != 2) {
                    if (actionMasked == 3) {
                    }
                }
                if (!this.f44427q) {
                }
            }
            this.f44411a.l(d(0, motionEvent.getX(), view.getWidth(), this.f44413c.getWidth()), d(1, motionEvent.getY(), view.getHeight(), this.f44413c.getHeight()));
            if (!this.f44425o && x()) {
                y();
            }
            if (!this.f44427q) {
            }
        }
        return false;
    }

    public a p(boolean z10) {
        this.f44427q = z10;
        return this;
    }

    public a q(float f10, float f11) {
        float[] fArr = this.f44416f;
        fArr[0] = f10;
        fArr[1] = f11;
        return this;
    }

    public a r(float f10, float f11) {
        float[] fArr = this.f44421k;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    public a s(float f10, float f11) {
        float[] fArr = this.f44420j;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    public a t(int i10) {
        this.f44411a.j(i10);
        return this;
    }

    public a u(int i10) {
        this.f44411a.k(i10);
        return this;
    }

    public a v(float f10, float f11) {
        float[] fArr = this.f44415e;
        fArr[0] = f10;
        fArr[1] = f11;
        return this;
    }

    public a w(float f10, float f11) {
        float[] fArr = this.f44419i;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    boolean x() {
        C0376a c0376a = this.f44411a;
        int iF = c0376a.f();
        c0376a.d();
        return iF != 0 && b(iF);
    }
}