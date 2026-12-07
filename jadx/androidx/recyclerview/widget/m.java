package androidx.recyclerview.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.core.view.y1;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: FastScroller.java */
/* JADX INFO: loaded from: classes3.dex */
@m1
class m extends RecyclerView.o implements RecyclerView.r {
    private static final int D = 0;
    private static final int E = 1;
    private static final int F = 2;
    private static final int G = 0;
    private static final int H = 1;
    private static final int I = 2;
    private static final int J = 0;
    private static final int K = 1;
    private static final int L = 2;
    private static final int M = 3;
    private static final int N = 500;
    private static final int O = 1500;
    private static final int P = 1200;
    private static final int Q = 500;
    private static final int R = 255;
    private static final int[] S = {R.attr.state_pressed};
    private static final int[] T = new int[0];
    int A;
    private final Runnable B;
    private final RecyclerView.s C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f61802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f61803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final StateListDrawable f61804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Drawable f61805d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f61806e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f61807f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final StateListDrawable f61808g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Drawable f61809h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f61810i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f61811j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @m1
    int f61812k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @m1
    int f61813l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @m1
    float f61814m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @m1
    int f61815n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @m1
    int f61816o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @m1
    float f61817p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private RecyclerView f61820s;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    final ValueAnimator f61827z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f61818q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f61819r = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f61821t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f61822u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f61823v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f61824w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int[] f61825x = new int[2];

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final int[] f61826y = new int[2];

    /* JADX INFO: compiled from: FastScroller.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            m.this.q(500);
        }
    }

    /* JADX INFO: compiled from: FastScroller.java */
    class b extends RecyclerView.s {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
            m.this.D(recyclerView.computeHorizontalScrollOffset(), recyclerView.computeVerticalScrollOffset());
        }
    }

    /* JADX INFO: compiled from: FastScroller.java */
    private class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f61830a = false;

        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f61830a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f61830a) {
                this.f61830a = false;
                return;
            }
            if (((Float) m.this.f61827z.getAnimatedValue()).floatValue() == 0.0f) {
                m mVar = m.this;
                mVar.A = 0;
                mVar.A(0);
            } else {
                m mVar2 = m.this;
                mVar2.A = 2;
                mVar2.x();
            }
        }
    }

    /* JADX INFO: compiled from: FastScroller.java */
    private class d implements ValueAnimator.AnimatorUpdateListener {
        d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            m.this.f61804c.setAlpha(iFloatValue);
            m.this.f61805d.setAlpha(iFloatValue);
            m.this.x();
        }
    }

    m(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i10, int i11, int i12) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f61827z = valueAnimatorOfFloat;
        this.A = 0;
        this.B = new a();
        this.C = new b();
        this.f61804c = stateListDrawable;
        this.f61805d = drawable;
        this.f61808g = stateListDrawable2;
        this.f61809h = drawable2;
        this.f61806e = Math.max(i10, stateListDrawable.getIntrinsicWidth());
        this.f61807f = Math.max(i10, drawable.getIntrinsicWidth());
        this.f61810i = Math.max(i10, stateListDrawable2.getIntrinsicWidth());
        this.f61811j = Math.max(i10, drawable2.getIntrinsicWidth());
        this.f61802a = i11;
        this.f61803b = i12;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        valueAnimatorOfFloat.addListener(new c());
        valueAnimatorOfFloat.addUpdateListener(new d());
        f(recyclerView);
    }

    private void B() {
        this.f61820s.q(this);
        this.f61820s.t(this);
        this.f61820s.u(this.C);
    }

    private void E(float f10) {
        int[] iArrN = n();
        float fMax = Math.max(iArrN[0], Math.min(iArrN[1], f10));
        if (Math.abs(this.f61813l - fMax) < 2.0f) {
            return;
        }
        int iZ = z(this.f61814m, fMax, iArrN, this.f61820s.computeVerticalScrollRange(), this.f61820s.computeVerticalScrollOffset(), this.f61819r);
        if (iZ != 0) {
            this.f61820s.scrollBy(0, iZ);
        }
        this.f61814m = fMax;
    }

    private void g() {
        this.f61820s.removeCallbacks(this.B);
    }

    private void h() {
        this.f61820s.P1(this);
        this.f61820s.S1(this);
        this.f61820s.T1(this.C);
        g();
    }

    private void i(Canvas canvas) {
        int i10 = this.f61819r;
        int i11 = this.f61810i;
        int i12 = this.f61816o;
        int i13 = this.f61815n;
        this.f61808g.setBounds(0, 0, i13, i11);
        this.f61809h.setBounds(0, 0, this.f61818q, this.f61811j);
        canvas.translate(0.0f, i10 - i11);
        this.f61809h.draw(canvas);
        canvas.translate(i12 - (i13 / 2), 0.0f);
        this.f61808g.draw(canvas);
        canvas.translate(-r2, -r0);
    }

    private void j(Canvas canvas) {
        int i10 = this.f61818q;
        int i11 = this.f61806e;
        int i12 = i10 - i11;
        int i13 = this.f61813l;
        int i14 = this.f61812k;
        int i15 = i13 - (i14 / 2);
        this.f61804c.setBounds(0, 0, i11, i14);
        this.f61805d.setBounds(0, 0, this.f61807f, this.f61819r);
        if (!t()) {
            canvas.translate(i12, 0.0f);
            this.f61805d.draw(canvas);
            canvas.translate(0.0f, i15);
            this.f61804c.draw(canvas);
            canvas.translate(-i12, -i15);
            return;
        }
        this.f61805d.draw(canvas);
        canvas.translate(this.f61806e, i15);
        canvas.scale(-1.0f, 1.0f);
        this.f61804c.draw(canvas);
        canvas.scale(-1.0f, 1.0f);
        canvas.translate(-this.f61806e, -i15);
    }

    private int[] k() {
        int[] iArr = this.f61826y;
        int i10 = this.f61803b;
        iArr[0] = i10;
        iArr[1] = this.f61818q - i10;
        return iArr;
    }

    private int[] n() {
        int[] iArr = this.f61825x;
        int i10 = this.f61803b;
        iArr[0] = i10;
        iArr[1] = this.f61819r - i10;
        return iArr;
    }

    private void r(float f10) {
        int[] iArrK = k();
        float fMax = Math.max(iArrK[0], Math.min(iArrK[1], f10));
        if (Math.abs(this.f61816o - fMax) < 2.0f) {
            return;
        }
        int iZ = z(this.f61817p, fMax, iArrK, this.f61820s.computeHorizontalScrollRange(), this.f61820s.computeHorizontalScrollOffset(), this.f61818q);
        if (iZ != 0) {
            this.f61820s.scrollBy(iZ, 0);
        }
        this.f61817p = fMax;
    }

    private boolean t() {
        return y1.e0(this.f61820s) == 1;
    }

    private void y(int i10) {
        g();
        this.f61820s.postDelayed(this.B, i10);
    }

    private int z(float f10, float f11, int[] iArr, int i10, int i11, int i12) {
        int i13 = iArr[1] - iArr[0];
        if (i13 == 0) {
            return 0;
        }
        int i14 = i10 - i12;
        int i15 = (int) (((f11 - f10) / i13) * i14);
        int i16 = i11 + i15;
        if (i16 >= i14 || i16 < 0) {
            return 0;
        }
        return i15;
    }

    void A(int i10) {
        if (i10 == 2 && this.f61823v != 2) {
            this.f61804c.setState(S);
            g();
        }
        if (i10 == 0) {
            x();
        } else {
            C();
        }
        if (this.f61823v == 2 && i10 != 2) {
            this.f61804c.setState(T);
            y(1200);
        } else if (i10 == 1) {
            y(1500);
        }
        this.f61823v = i10;
    }

    public void C() {
        int i10 = this.A;
        if (i10 != 0) {
            if (i10 != 3) {
                return;
            } else {
                this.f61827z.cancel();
            }
        }
        this.A = 1;
        ValueAnimator valueAnimator = this.f61827z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        this.f61827z.setDuration(500L);
        this.f61827z.setStartDelay(0L);
        this.f61827z.start();
    }

    void D(int i10, int i11) {
        int iComputeVerticalScrollRange = this.f61820s.computeVerticalScrollRange();
        int i12 = this.f61819r;
        this.f61821t = iComputeVerticalScrollRange - i12 > 0 && i12 >= this.f61802a;
        int iComputeHorizontalScrollRange = this.f61820s.computeHorizontalScrollRange();
        int i13 = this.f61818q;
        boolean z10 = iComputeHorizontalScrollRange - i13 > 0 && i13 >= this.f61802a;
        this.f61822u = z10;
        boolean z11 = this.f61821t;
        if (!z11 && !z10) {
            if (this.f61823v != 0) {
                A(0);
                return;
            }
            return;
        }
        if (z11) {
            float f10 = i12;
            this.f61813l = (int) ((((f10 / 2.0f) + i11) * f10) / iComputeVerticalScrollRange);
            this.f61812k = Math.min(i12, (i12 * i12) / iComputeVerticalScrollRange);
        }
        if (this.f61822u) {
            float f11 = i13;
            this.f61816o = (int) ((((f11 / 2.0f) + i10) * f11) / iComputeHorizontalScrollRange);
            this.f61815n = Math.min(i13, (i13 * i13) / iComputeHorizontalScrollRange);
        }
        int i14 = this.f61823v;
        if (i14 == 0 || i14 == 1) {
            A(1);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.r
    public void a(@o0 RecyclerView recyclerView, @o0 MotionEvent motionEvent) {
        if (this.f61823v == 0) {
            return;
        }
        if (motionEvent.getAction() == 0) {
            boolean zV = v(motionEvent.getX(), motionEvent.getY());
            boolean zU = u(motionEvent.getX(), motionEvent.getY());
            if (zV || zU) {
                if (zU) {
                    this.f61824w = 1;
                    this.f61817p = (int) motionEvent.getX();
                } else if (zV) {
                    this.f61824w = 2;
                    this.f61814m = (int) motionEvent.getY();
                }
                A(2);
                return;
            }
            return;
        }
        if (motionEvent.getAction() == 1 && this.f61823v == 2) {
            this.f61814m = 0.0f;
            this.f61817p = 0.0f;
            A(1);
            this.f61824w = 0;
            return;
        }
        if (motionEvent.getAction() == 2 && this.f61823v == 2) {
            C();
            if (this.f61824w == 1) {
                r(motionEvent.getX());
            }
            if (this.f61824w == 2) {
                E(motionEvent.getY());
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.r
    public boolean c(@o0 RecyclerView recyclerView, @o0 MotionEvent motionEvent) {
        int i10 = this.f61823v;
        if (i10 != 1) {
            return i10 == 2;
        }
        boolean zV = v(motionEvent.getX(), motionEvent.getY());
        boolean zU = u(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() != 0) {
            return false;
        }
        if (!zV && !zU) {
            return false;
        }
        if (zU) {
            this.f61824w = 1;
            this.f61817p = (int) motionEvent.getX();
        } else if (zV) {
            this.f61824w = 2;
            this.f61814m = (int) motionEvent.getY();
        }
        A(2);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.r
    public void e(boolean z10) {
    }

    public void f(@q0 RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f61820s;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            h();
        }
        this.f61820s = recyclerView;
        if (recyclerView != null) {
            B();
        }
    }

    @m1
    Drawable l() {
        return this.f61808g;
    }

    @m1
    Drawable m() {
        return this.f61809h;
    }

    @m1
    Drawable o() {
        return this.f61804c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
        if (this.f61818q != this.f61820s.getWidth() || this.f61819r != this.f61820s.getHeight()) {
            this.f61818q = this.f61820s.getWidth();
            this.f61819r = this.f61820s.getHeight();
            A(0);
        } else if (this.A != 0) {
            if (this.f61821t) {
                j(canvas);
            }
            if (this.f61822u) {
                i(canvas);
            }
        }
    }

    @m1
    Drawable p() {
        return this.f61805d;
    }

    @m1
    void q(int i10) {
        int i11 = this.A;
        if (i11 == 1) {
            this.f61827z.cancel();
        } else if (i11 != 2) {
            return;
        }
        this.A = 3;
        ValueAnimator valueAnimator = this.f61827z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
        this.f61827z.setDuration(i10);
        this.f61827z.start();
    }

    public boolean s() {
        return this.f61823v == 2;
    }

    @m1
    boolean u(float f10, float f11) {
        if (f11 < this.f61819r - this.f61810i) {
            return false;
        }
        int i10 = this.f61816o;
        int i11 = this.f61815n;
        return f10 >= ((float) (i10 - (i11 / 2))) && f10 <= ((float) ((i11 / 2) + i10));
    }

    @m1
    boolean v(float f10, float f11) {
        if (t()) {
            if (f10 > this.f61806e) {
                return false;
            }
        } else if (f10 < this.f61818q - this.f61806e) {
            return false;
        }
        int i10 = this.f61813l;
        int i11 = this.f61812k;
        return f11 >= ((float) (i10 - (i11 / 2))) && f11 <= ((float) ((i11 / 2) + i10));
    }

    @m1
    boolean w() {
        return this.f61823v == 1;
    }

    void x() {
        this.f61820s.invalidate();
    }
}