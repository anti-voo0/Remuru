package com.google.android.material.timepicker;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.u0;
import androidx.annotation.x;
import com.google.android.material.internal.g0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
class ClockHandView extends View {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f81307v = 200;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f81308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TimeInterpolator f81309b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    private final ValueAnimator f81310c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f81311d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f81312e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f81313f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f81314g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f81315h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f81316i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List<c> f81317j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f81318k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final float f81319l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Paint f81320m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final RectF f81321n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @u0
    private final int f81322o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f81323p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f81324q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private b f81325r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private double f81326s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f81327t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f81328u;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            animator.end();
        }
    }

    public interface b {
        void d(@x(from = 0.0d, to = 360.0d) float f10, boolean z10);
    }

    public interface c {
        void g(@x(from = 0.0d, to = 360.0d) float f10, boolean z10);
    }

    public ClockHandView(Context context) {
        this(context, null);
    }

    public static /* synthetic */ void a(ClockHandView clockHandView, ValueAnimator valueAnimator) {
        clockHandView.getClass();
        clockHandView.s(((Float) valueAnimator.getAnimatedValue()).floatValue(), true);
    }

    private void c(float f10, float f11) {
        this.f81328u = p5.a.b((float) (getWidth() / 2), (float) (getHeight() / 2), f10, f11) > ((float) i(2)) + g0.i(getContext(), 12) ? 1 : 2;
    }

    private void d(Canvas canvas) {
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float f10 = width;
        float fI = i(this.f81328u);
        float fCos = (((float) Math.cos(this.f81326s)) * fI) + f10;
        float f11 = height;
        float fSin = (fI * ((float) Math.sin(this.f81326s))) + f11;
        this.f81320m.setStrokeWidth(0.0f);
        canvas.drawCircle(fCos, fSin, this.f81318k, this.f81320m);
        double dSin = Math.sin(this.f81326s);
        double dCos = Math.cos(this.f81326s);
        this.f81320m.setStrokeWidth(this.f81322o);
        canvas.drawLine(f10, f11, width + ((int) (dCos * d)), height + ((int) (d * dSin)), this.f81320m);
        canvas.drawCircle(f10, f11, this.f81319l, this.f81320m);
    }

    private int g(float f10, float f11) {
        int degrees = (int) Math.toDegrees(Math.atan2(f11 - (getHeight() / 2), f10 - (getWidth() / 2)));
        int i10 = degrees + 90;
        return i10 < 0 ? degrees + 450 : i10;
    }

    @androidx.annotation.r
    private int i(int i10) {
        return i10 == 2 ? Math.round(this.f81327t * 0.66f) : this.f81327t;
    }

    private Pair<Float, Float> k(float f10) {
        float fH = h();
        if (Math.abs(fH - f10) > 180.0f) {
            if (fH > 180.0f && f10 < 180.0f) {
                f10 += 360.0f;
            }
            if (fH < 180.0f && f10 > 180.0f) {
                fH += 360.0f;
            }
        }
        return new Pair<>(Float.valueOf(fH), Float.valueOf(f10));
    }

    private boolean l(float f10, float f11, boolean z10, boolean z11, boolean z12) {
        float fG = g(f10, f11);
        boolean z13 = false;
        boolean z14 = h() != fG;
        if (z11 && z14) {
            return true;
        }
        if (!z14 && !z10) {
            return false;
        }
        if (z12 && this.f81311d) {
            z13 = true;
        }
        r(fG, z13);
        return true;
    }

    private void m() {
        this.f81310c.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.timepicker.b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ClockHandView.a(this.f81348a, valueAnimator);
            }
        });
        this.f81310c.addListener(new a());
    }

    private void s(@x(from = 0.0d, to = 360.0d) float f10, boolean z10) {
        float f11 = f10 % 360.0f;
        this.f81323p = f11;
        this.f81326s = Math.toRadians(f11 - 90.0f);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float fI = i(this.f81328u);
        float fCos = (((float) Math.cos(this.f81326s)) * fI) + width;
        float fSin = (fI * ((float) Math.sin(this.f81326s))) + height;
        RectF rectF = this.f81321n;
        int i10 = this.f81318k;
        rectF.set(fCos - i10, fSin - i10, fCos + i10, fSin + i10);
        Iterator<c> it = this.f81317j.iterator();
        while (it.hasNext()) {
            it.next().g(f11, z10);
        }
        invalidate();
    }

    public void b(c cVar) {
        this.f81317j.add(cVar);
    }

    int e() {
        return this.f81328u;
    }

    public RectF f() {
        return this.f81321n;
    }

    @x(from = 0.0d, to = 360.0d)
    public float h() {
        return this.f81323p;
    }

    public int j() {
        return this.f81318k;
    }

    public void n(boolean z10) {
        this.f81311d = z10;
    }

    public void o(@androidx.annotation.r int i10) {
        this.f81327t = i10;
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d(canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (this.f81310c.isRunning()) {
            return;
        }
        q(h());
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        boolean z11;
        boolean z12;
        b bVar;
        int actionMasked = motionEvent.getActionMasked();
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        if (actionMasked == 0) {
            this.f81312e = x10;
            this.f81313f = y10;
            this.f81314g = true;
            this.f81324q = false;
            z10 = true;
            z11 = false;
            z12 = false;
        } else if (actionMasked == 1 || actionMasked == 2) {
            int i10 = (int) (x10 - this.f81312e);
            int i11 = (int) (y10 - this.f81313f);
            this.f81314g = (i11 * i11) + (i10 * i10) > this.f81315h;
            z11 = this.f81324q;
            boolean z13 = actionMasked == 1;
            if (this.f81316i) {
                c(x10, y10);
            }
            z12 = z13;
            z10 = false;
        } else {
            z11 = false;
            z10 = false;
            z12 = false;
        }
        boolean zL = this.f81324q | l(x10, y10, z11, z10, z12);
        this.f81324q = zL;
        if (zL && z12 && (bVar = this.f81325r) != null) {
            bVar.d(g(x10, y10), this.f81314g);
        }
        return true;
    }

    void p(int i10) {
        this.f81328u = i10;
        invalidate();
    }

    public void q(@x(from = 0.0d, to = 360.0d) float f10) {
        r(f10, false);
    }

    public void r(@x(from = 0.0d, to = 360.0d) float f10, boolean z10) {
        this.f81310c.cancel();
        if (!z10) {
            s(f10, false);
            return;
        }
        Pair<Float, Float> pairK = k(f10);
        this.f81310c.setFloatValues(((Float) pairK.first).floatValue(), ((Float) pairK.second).floatValue());
        this.f81310c.setDuration(this.f81308a);
        this.f81310c.setInterpolator(this.f81309b);
        this.f81310c.start();
    }

    void t(boolean z10) {
        if (this.f81316i && !z10) {
            this.f81328u = 1;
        }
        this.f81316i = z10;
        invalidate();
    }

    public void u(b bVar) {
        this.f81325r = bVar;
    }

    public ClockHandView(Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, a.c.R8);
    }

    public ClockHandView(Context context, @q0 AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f81310c = new ValueAnimator();
        this.f81317j = new ArrayList();
        Paint paint = new Paint();
        this.f81320m = paint;
        this.f81321n = new RectF();
        this.f81328u = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.o.L2, i10, a.n.Uk);
        this.f81308a = com.google.android.material.resources.b.i(context.getTheme(), a.c.K9, 200);
        this.f81309b = com.google.android.material.motion.k.g(context, a.c.f104416aa, com.google.android.material.animation.c.f77798b);
        this.f81327t = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.o.N2, 0);
        this.f81318k = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.o.O2, 0);
        this.f81322o = getResources().getDimensionPixelSize(a.f.Kd);
        this.f81319l = r7.getDimensionPixelSize(a.f.Id);
        int color = typedArrayObtainStyledAttributes.getColor(a.o.M2, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        q(0.0f);
        this.f81315h = ViewConfiguration.get(context).getScaledTouchSlop();
        setImportantForAccessibility(2);
        typedArrayObtainStyledAttributes.recycle();
        m();
    }
}