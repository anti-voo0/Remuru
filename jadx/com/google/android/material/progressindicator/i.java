package com.google.android.material.progressindicator;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import androidx.annotation.g0;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.dynamicanimation.animation.h;
import androidx.vectordrawable.graphics.drawable.b;
import com.google.android.material.progressindicator.c;
import com.google.android.material.progressindicator.k;
import k5.a;

/* JADX INFO: compiled from: DeterminateDrawable.java */
/* JADX INFO: loaded from: classes4.dex */
public final class i<S extends c> extends j {
    static final int E = 10000;
    static final float F = 0.1f;
    static final float G = 0.9f;
    private static final float H = 50.0f;
    static final float I = 0.01f;
    private static final int L = 1000;
    private static final int M = 500;
    private static final androidx.dynamicanimation.animation.j<i<?>> Q = new a("indicatorLevel");

    @o0
    private ValueAnimator A;
    private TimeInterpolator B;

    @o0
    private TimeInterpolator C;

    @o0
    private TimeInterpolator D;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private k<S> f80157u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final androidx.dynamicanimation.animation.n f80158v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final k.a f80159w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f80160x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f80161y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @o0
    private final ValueAnimator f80162z;

    /* JADX INFO: compiled from: DeterminateDrawable.java */
    class a extends androidx.dynamicanimation.animation.j<i<?>> {
        a(String str) {
            super(str);
        }

        @Override // androidx.dynamicanimation.animation.j
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public float b(i<?> iVar) {
            return i.D(iVar) * 10000.0f;
        }

        @Override // androidx.dynamicanimation.animation.j
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void c(i<?> iVar, float f10) {
            iVar.V(f10 / 10000.0f);
            iVar.Q((int) f10);
        }
    }

    i(@o0 Context context, @o0 final c cVar, @o0 k<S> kVar) {
        super(context, cVar);
        this.f80161y = false;
        this.f80157u = kVar;
        k.a aVar = new k.a();
        this.f80159w = aVar;
        aVar.f80198h = true;
        androidx.dynamicanimation.animation.n nVar = new androidx.dynamicanimation.animation.n(this, Q);
        this.f80158v = nVar;
        androidx.dynamicanimation.animation.o oVar = new androidx.dynamicanimation.animation.o();
        oVar.g(1.0f);
        oVar.i(50.0f);
        nVar.G(oVar);
        ValueAnimator valueAnimator = new ValueAnimator();
        this.f80162z = valueAnimator;
        valueAnimator.setDuration(1000L);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        valueAnimator.setRepeatCount(-1);
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.progressindicator.h
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                i.B(this.f80155a, cVar, valueAnimator2);
            }
        });
        if (cVar.b(true) && cVar.f80086m != 0) {
            valueAnimator.start();
        }
        s(1.0f);
    }

    public static /* synthetic */ void B(i iVar, c cVar, ValueAnimator valueAnimator) {
        iVar.getClass();
        if (cVar.b(true) && cVar.f80086m != 0 && iVar.isVisible()) {
            iVar.invalidateSelf();
        }
    }

    static float D(i iVar) {
        return iVar.f80159w.f80192b;
    }

    @o0
    public static i<CircularProgressIndicatorSpec> H(@o0 Context context, @o0 CircularProgressIndicatorSpec circularProgressIndicatorSpec) {
        return new i<>(context, circularProgressIndicatorSpec, new d(circularProgressIndicatorSpec));
    }

    @o0
    static i<CircularProgressIndicatorSpec> I(@o0 Context context, @o0 CircularProgressIndicatorSpec circularProgressIndicatorSpec, @o0 d dVar) {
        return new i<>(context, circularProgressIndicatorSpec, dVar);
    }

    @o0
    public static i<LinearProgressIndicatorSpec> J(@o0 Context context, @o0 LinearProgressIndicatorSpec linearProgressIndicatorSpec) {
        return new i<>(context, linearProgressIndicatorSpec, new n(linearProgressIndicatorSpec));
    }

    @o0
    static i<LinearProgressIndicatorSpec> K(@o0 Context context, @o0 LinearProgressIndicatorSpec linearProgressIndicatorSpec, @o0 n nVar) {
        return new i<>(context, linearProgressIndicatorSpec, nVar);
    }

    private float L(int i10) {
        float f10 = i10;
        c cVar = this.f80168b;
        return (f10 < cVar.f80088o * 10000.0f || f10 > cVar.f80089p * 10000.0f) ? 0.0f : 1.0f;
    }

    private float N() {
        return this.f80159w.f80192b;
    }

    private void P() {
        if (this.A != null) {
            return;
        }
        Context context = this.f80167a;
        int i10 = a.c.f104507ga;
        TimeInterpolator timeInterpolator = com.google.android.material.animation.c.f77797a;
        this.C = com.google.android.material.motion.k.g(context, i10, timeInterpolator);
        this.D = com.google.android.material.motion.k.g(this.f80167a, a.c.Y9, timeInterpolator);
        ValueAnimator valueAnimator = new ValueAnimator();
        this.A = valueAnimator;
        valueAnimator.setDuration(500L);
        this.A.setFloatValues(0.0f, 1.0f);
        this.A.setInterpolator(null);
        this.A.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.progressindicator.g
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                i iVar = this.f80154a;
                iVar.f80159w.f80195e = iVar.B.getInterpolation(iVar.A.getAnimatedFraction());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q(int i10) {
        if (this.f80168b.b(true)) {
            P();
            float fL = L(i10);
            if (fL == this.f80160x) {
                if (this.A.isRunning()) {
                    return;
                }
                S(fL);
                return;
            }
            if (this.A.isRunning()) {
                this.A.cancel();
            }
            this.f80160x = fL;
            if (fL == 1.0f) {
                this.B = this.C;
                this.A.start();
            } else {
                this.B = this.D;
                this.A.reverse();
            }
        }
    }

    private void S(float f10) {
        this.f80159w.f80195e = f10;
        invalidateSelf();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V(float f10) {
        this.f80159w.f80192b = f10;
        invalidateSelf();
    }

    private void a0() {
        int iWidth = getBounds().width();
        int iHeight = getBounds().height();
        if (iWidth <= 0 || iHeight <= 0) {
            return;
        }
        if (this.f80157u instanceof n) {
            this.f80158v.t(10000.0f / iWidth);
        } else {
            this.f80158v.t((float) (10000.0d / (((double) Math.min(iHeight, iWidth)) * 3.141592653589793d)));
        }
    }

    @Override // com.google.android.material.progressindicator.j
    boolean A(boolean z10, boolean z11, boolean z12) {
        boolean zA = super.A(z10, z11, z12);
        float fA = this.f80169c.a(this.f80167a.getContentResolver());
        if (fA == 0.0f) {
            this.f80161y = true;
            return zA;
        }
        this.f80161y = false;
        this.f80158v.E().i(50.0f / fA);
        return zA;
    }

    public void G(@o0 h.q qVar) {
        this.f80158v.b(qVar);
    }

    @o0
    k<S> M() {
        return this.f80157u;
    }

    @o0
    public androidx.dynamicanimation.animation.o O() {
        return this.f80158v.E();
    }

    public void R(@o0 h.q qVar) {
        this.f80158v.n(qVar);
    }

    void T(@o0 k<S> kVar) {
        this.f80157u = kVar;
    }

    void U(boolean z10) {
        if (z10 && !this.f80162z.isRunning()) {
            this.f80162z.start();
        } else {
            if (z10 || !this.f80162z.isRunning()) {
                return;
            }
            this.f80162z.cancel();
        }
    }

    void W(float f10) {
        setLevel((int) (f10 * 10000.0f));
    }

    public void X(@o0 androidx.dynamicanimation.animation.o oVar) {
        this.f80158v.G(oVar);
    }

    void Y(float f10) {
        this.f80168b.f80089p = f10;
        invalidateSelf();
    }

    void Z(float f10) {
        this.f80168b.f80088o = f10;
        invalidateSelf();
    }

    @Override // com.google.android.material.progressindicator.j, androidx.vectordrawable.graphics.drawable.b
    public /* bridge */ /* synthetic */ boolean b(@o0 b.a aVar) {
        return super.b(aVar);
    }

    @Override // com.google.android.material.progressindicator.j, androidx.vectordrawable.graphics.drawable.b
    public /* bridge */ /* synthetic */ void c(@o0 b.a aVar) {
        super.c(aVar);
    }

    @Override // com.google.android.material.progressindicator.j, androidx.vectordrawable.graphics.drawable.b
    public /* bridge */ /* synthetic */ void d() {
        super.d();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@o0 Canvas canvas) {
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(this.f80182p)) {
            canvas.save();
            this.f80157u.h(canvas, getBounds(), k(), super.q(), super.p());
            this.f80159w.f80196f = m();
            this.f80180n.setStyle(Paint.Style.FILL);
            this.f80180n.setAntiAlias(true);
            k.a aVar = this.f80159w;
            c cVar = this.f80168b;
            aVar.f80193c = cVar.f80078e[0];
            int iD = cVar.f80082i;
            if (iD > 0) {
                if (!(this.f80157u instanceof n)) {
                    iD = (int) ((o1.a.d(aVar.f80192b, 0.0f, 0.01f) * iD) / 0.01f);
                }
                this.f80157u.d(canvas, this.f80180n, this.f80159w.f80192b, 1.0f, this.f80168b.f80079f, super.getAlpha(), iD);
            } else {
                this.f80157u.d(canvas, this.f80180n, 0.0f, 1.0f, cVar.f80079f, super.getAlpha(), 0);
            }
            this.f80157u.c(canvas, this.f80180n, this.f80159w, super.getAlpha());
            this.f80157u.b(canvas, this.f80180n, this.f80168b.f80078e[0], super.getAlpha());
            canvas.restore();
        }
    }

    @Override // com.google.android.material.progressindicator.j, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f80157u.e();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f80157u.f();
    }

    @Override // com.google.android.material.progressindicator.j, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getOpacity() {
        return -3;
    }

    @Override // com.google.android.material.progressindicator.j, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ boolean isRunning() {
        return super.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        this.f80158v.H();
        V(getLevel() / 10000.0f);
    }

    @Override // com.google.android.material.progressindicator.j
    public boolean n() {
        return z(false, false, false);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i10) {
        float fL = L(i10);
        if (this.f80161y) {
            this.f80158v.H();
            V(i10 / 10000.0f);
            S(fL);
            return true;
        }
        a0();
        this.f80158v.w(this.f80159w.f80192b * 10000.0f);
        this.f80158v.C(i10);
        return true;
    }

    @Override // com.google.android.material.progressindicator.j
    public /* bridge */ /* synthetic */ boolean p() {
        return super.p();
    }

    @Override // com.google.android.material.progressindicator.j
    public /* bridge */ /* synthetic */ boolean q() {
        return super.q();
    }

    @Override // com.google.android.material.progressindicator.j, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAlpha(@g0(from = 0, to = 255) int i10) {
        super.setAlpha(i10);
    }

    @Override // com.google.android.material.progressindicator.j, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(@q0 ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
    }

    @Override // com.google.android.material.progressindicator.j, android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        return z(z10, z11, true);
    }

    @Override // com.google.android.material.progressindicator.j, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void start() {
        super.start();
    }

    @Override // com.google.android.material.progressindicator.j, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void stop() {
        super.stop();
    }

    @Override // com.google.android.material.progressindicator.j
    public /* bridge */ /* synthetic */ boolean z(boolean z10, boolean z11, boolean z12) {
        return super.z(z10, z11, z12);
    }
}