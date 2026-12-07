package com.google.android.material.transition.platform;

import android.R;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.transition.ArcMotion;
import android.transition.PathMotion;
import android.transition.Transition;
import android.transition.TransitionValues;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.annotation.c1;
import androidx.annotation.d0;
import androidx.annotation.h1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;
import com.google.android.material.shape.r;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import k5.a;
import l5.a;

/* JADX INFO: compiled from: MaterialContainerTransform.java */
/* JADX INFO: loaded from: classes4.dex */
@x0(21)
public final class l extends Transition {
    public static final int A = 1;
    public static final int B = 2;
    public static final int C = 0;
    public static final int D = 1;
    public static final int E = 2;
    public static final int F = 3;
    public static final int G = 0;
    public static final int H = 1;
    public static final int I = 2;
    private static final float Q1 = -1.0f;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f81635z = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f81636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f81637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f81638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f81639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @d0
    private int f81640e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @d0
    private int f81641f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @d0
    private int f81642g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.l
    private int f81643h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.l
    private int f81644i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @androidx.annotation.l
    private int f81645j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @androidx.annotation.l
    private int f81646k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f81647l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f81648m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f81649n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @q0
    private View f81650o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @q0
    private View f81651p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @q0
    private com.google.android.material.shape.r f81652q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @q0
    private com.google.android.material.shape.r f81653r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @q0
    private e f81654s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @q0
    private e f81655t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @q0
    private e f81656u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @q0
    private e f81657v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f81658w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f81659x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f81660y;
    private static final String Q = "materialContainerTransition:shapeAppearance";
    private static final String L = "l";
    private static final String M = "materialContainerTransition:bounds";
    private static final String[] X = {"materialContainerTransition:bounds", "materialContainerTransition:shapeAppearance"};
    private static final f Y = new f(new e(0.0f, 0.25f), new e(0.0f, 1.0f), new e(0.0f, 1.0f), new e(0.0f, 0.75f), null);
    private static final f Z = new f(new e(0.6f, 0.9f), new e(0.0f, 1.0f), new e(0.0f, 0.9f), new e(0.3f, 0.9f), null);

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static final f f81633p0 = new f(new e(0.1f, 0.4f), new e(0.1f, 1.0f), new e(0.1f, 1.0f), new e(0.1f, 0.9f), null);

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private static final f f81634p1 = new f(new e(0.6f, 0.9f), new e(0.0f, 0.9f), new e(0.0f, 0.9f), new e(0.2f, 0.9f), null);

    /* JADX INFO: compiled from: MaterialContainerTransform.java */
    class a implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ h f81661a;

        a(h hVar) {
            this.f81661a = hVar;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f81661a.o(valueAnimator.getAnimatedFraction());
        }
    }

    /* JADX INFO: compiled from: MaterialContainerTransform.java */
    class b extends u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f81663a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ h f81664b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f81665c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ View f81666d;

        b(View view, h hVar, View view2, View view3) {
            this.f81663a = view;
            this.f81664b = hVar;
            this.f81665c = view2;
            this.f81666d = view3;
        }

        @Override // com.google.android.material.transition.platform.u, android.transition.Transition.TransitionListener
        public void onTransitionEnd(@o0 Transition transition) {
            l.this.removeListener(this);
            if (l.this.f81637b) {
                return;
            }
            this.f81665c.setAlpha(1.0f);
            this.f81666d.setAlpha(1.0f);
            this.f81663a.getOverlay().remove(this.f81664b);
        }

        @Override // com.google.android.material.transition.platform.u, android.transition.Transition.TransitionListener
        public void onTransitionStart(@o0 Transition transition) {
            this.f81663a.getOverlay().add(this.f81664b);
            this.f81665c.setAlpha(0.0f);
            this.f81666d.setAlpha(0.0f);
        }
    }

    /* JADX INFO: compiled from: MaterialContainerTransform.java */
    @c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    /* JADX INFO: compiled from: MaterialContainerTransform.java */
    @c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface d {
    }

    /* JADX INFO: compiled from: MaterialContainerTransform.java */
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @androidx.annotation.x(from = 0.0d, to = 1.0d)
        private final float f81668a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.annotation.x(from = 0.0d, to = 1.0d)
        private final float f81669b;

        public e(@androidx.annotation.x(from = 0.0d, to = 1.0d) float f10, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f11) {
            this.f81668a = f10;
            this.f81669b = f11;
        }

        @androidx.annotation.x(from = 0.0d, to = 1.0d)
        public float c() {
            return this.f81669b;
        }

        @androidx.annotation.x(from = 0.0d, to = 1.0d)
        public float d() {
            return this.f81668a;
        }
    }

    /* JADX INFO: compiled from: MaterialContainerTransform.java */
    private static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @o0
        private final e f81670a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @o0
        private final e f81671b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @o0
        private final e f81672c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @o0
        private final e f81673d;

        /* synthetic */ f(e eVar, e eVar2, e eVar3, e eVar4, a aVar) {
            this(eVar, eVar2, eVar3, eVar4);
        }

        private f(@o0 e eVar, @o0 e eVar2, @o0 e eVar3, @o0 e eVar4) {
            this.f81670a = eVar;
            this.f81671b = eVar2;
            this.f81672c = eVar3;
            this.f81673d = eVar4;
        }
    }

    /* JADX INFO: compiled from: MaterialContainerTransform.java */
    @c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface g {
    }

    /* JADX INFO: compiled from: MaterialContainerTransform.java */
    private static final class h extends Drawable {
        private static final int M = 754974720;
        private static final int N = -7829368;
        private static final float O = 0.3f;
        private static final float P = 1.5f;
        private final f A;
        private final com.google.android.material.transition.platform.a B;
        private final com.google.android.material.transition.platform.f C;
        private final boolean D;
        private final Paint E;
        private final Path F;
        private com.google.android.material.transition.platform.c G;
        private com.google.android.material.transition.platform.h H;
        private RectF I;
        private float J;
        private float K;
        private float L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f81674a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final RectF f81675b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final com.google.android.material.shape.r f81676c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f81677d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final View f81678e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final RectF f81679f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final com.google.android.material.shape.r f81680g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final float f81681h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final Paint f81682i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final Paint f81683j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final Paint f81684k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final Paint f81685l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final Paint f81686m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final j f81687n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private final PathMeasure f81688o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final float f81689p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final float[] f81690q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final boolean f81691r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final float f81692s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private final float f81693t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final boolean f81694u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final com.google.android.material.shape.k f81695v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final RectF f81696w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final RectF f81697x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final RectF f81698y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private final RectF f81699z;

        /* JADX INFO: compiled from: MaterialContainerTransform.java */
        class a implements a.InterfaceC1207a {
            a() {
            }

            @Override // l5.a.InterfaceC1207a
            public void a(Canvas canvas) {
                h.this.f81674a.draw(canvas);
            }
        }

        /* JADX INFO: compiled from: MaterialContainerTransform.java */
        class b implements a.InterfaceC1207a {
            b() {
            }

            @Override // l5.a.InterfaceC1207a
            public void a(Canvas canvas) {
                h.this.f81678e.draw(canvas);
            }
        }

        /* synthetic */ h(PathMotion pathMotion, View view, RectF rectF, com.google.android.material.shape.r rVar, float f10, View view2, RectF rectF2, com.google.android.material.shape.r rVar2, float f11, int i10, int i11, int i12, int i13, boolean z10, boolean z11, com.google.android.material.transition.platform.a aVar, com.google.android.material.transition.platform.f fVar, f fVar2, boolean z12, a aVar2) {
            this(pathMotion, view, rectF, rVar, f10, view2, rectF2, rVar2, f11, i10, i11, i12, i13, z10, z11, aVar, fVar, fVar2, z12);
        }

        private static float d(RectF rectF, float f10) {
            return ((rectF.centerX() / (f10 / 2.0f)) - 1.0f) * O;
        }

        private static float e(RectF rectF, float f10) {
            return (rectF.centerY() / f10) * P;
        }

        private void f(Canvas canvas, RectF rectF, Path path, @androidx.annotation.l int i10) {
            PointF pointFM = m(rectF);
            if (this.L == 0.0f) {
                path.reset();
                path.moveTo(pointFM.x, pointFM.y);
            } else {
                path.lineTo(pointFM.x, pointFM.y);
                this.E.setColor(i10);
                canvas.drawPath(path, this.E);
            }
        }

        private void g(Canvas canvas, RectF rectF, @androidx.annotation.l int i10) {
            this.E.setColor(i10);
            canvas.drawRect(rectF, this.E);
        }

        private void h(Canvas canvas) {
            canvas.save();
            canvas.clipPath(this.f81687n.d(), Region.Op.DIFFERENCE);
            if (Build.VERSION.SDK_INT > 28) {
                j(canvas);
            } else {
                i(canvas);
            }
            canvas.restore();
        }

        private void i(Canvas canvas) {
            com.google.android.material.shape.k kVar = this.f81695v;
            RectF rectF = this.I;
            kVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            this.f81695v.C0(this.J);
            this.f81695v.R0((int) this.K);
            this.f81695v.n(this.f81687n.c());
            this.f81695v.draw(canvas);
        }

        private void j(Canvas canvas) {
            com.google.android.material.shape.r rVarC = this.f81687n.c();
            if (!rVarC.E(this.I)) {
                canvas.drawPath(this.f81687n.d(), this.f81685l);
            } else {
                float fA = rVarC.A().a(this.I);
                canvas.drawRoundRect(this.I, fA, fA, this.f81685l);
            }
        }

        private void k(Canvas canvas) {
            n(canvas, this.f81684k);
            Rect bounds = getBounds();
            RectF rectF = this.f81698y;
            w.x(canvas, bounds, rectF.left, rectF.top, this.H.f81623b, this.G.f81601b, new b());
        }

        private void l(Canvas canvas) {
            n(canvas, this.f81683j);
            Rect bounds = getBounds();
            RectF rectF = this.f81696w;
            w.x(canvas, bounds, rectF.left, rectF.top, this.H.f81622a, this.G.f81600a, new a());
        }

        private static PointF m(RectF rectF) {
            return new PointF(rectF.centerX(), rectF.top);
        }

        private void n(Canvas canvas, Paint paint) {
            if (paint.getColor() == 0 || paint.getAlpha() <= 0) {
                return;
            }
            canvas.drawRect(getBounds(), paint);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void o(float f10) {
            if (this.L != f10) {
                p(f10);
            }
        }

        private void p(float f10) {
            float f11;
            float f12;
            this.L = f10;
            this.f81686m.setAlpha((int) (this.f81691r ? w.l(0.0f, 255.0f, f10) : w.l(255.0f, 0.0f, f10)));
            this.f81688o.getPosTan(this.f81689p * f10, this.f81690q, null);
            float[] fArr = this.f81690q;
            float fA = fArr[0];
            float fA2 = fArr[1];
            if (f10 > 1.0f || f10 < 0.0f) {
                if (f10 > 1.0f) {
                    f12 = (f10 - 1.0f) / 0.00999999f;
                    f11 = 0.99f;
                } else {
                    f11 = 0.01f;
                    f12 = (f10 / 0.01f) * (-1.0f);
                }
                this.f81688o.getPosTan(this.f81689p * f11, fArr, null);
                float[] fArr2 = this.f81690q;
                float f13 = fArr2[0];
                float f14 = fArr2[1];
                fA = androidx.appcompat.graphics.drawable.d.a(fA, f13, f12, fA);
                fA2 = androidx.appcompat.graphics.drawable.d.a(fA2, f14, f12, fA2);
            }
            float f15 = fA;
            float f16 = fA2;
            com.google.android.material.transition.platform.h hVarA = this.C.a(f10, this.A.f81671b.f81668a, this.A.f81671b.f81669b, this.f81675b.width(), this.f81675b.height(), this.f81679f.width(), this.f81679f.height());
            this.H = hVarA;
            RectF rectF = this.f81696w;
            float f17 = hVarA.f81624c / 2.0f;
            rectF.set(f15 - f17, f16, f17 + f15, hVarA.f81625d + f16);
            RectF rectF2 = this.f81698y;
            com.google.android.material.transition.platform.h hVar = this.H;
            float f18 = hVar.f81626e / 2.0f;
            rectF2.set(f15 - f18, f16, f18 + f15, hVar.f81627f + f16);
            this.f81697x.set(this.f81696w);
            this.f81699z.set(this.f81698y);
            float f19 = this.A.f81672c.f81668a;
            float f20 = this.A.f81672c.f81669b;
            boolean zB = this.C.b(this.H);
            RectF rectF3 = zB ? this.f81697x : this.f81699z;
            float fM = w.m(0.0f, 1.0f, f19, f20, f10);
            if (!zB) {
                fM = 1.0f - fM;
            }
            this.C.c(rectF3, fM, this.H);
            this.I = new RectF(Math.min(this.f81697x.left, this.f81699z.left), Math.min(this.f81697x.top, this.f81699z.top), Math.max(this.f81697x.right, this.f81699z.right), Math.max(this.f81697x.bottom, this.f81699z.bottom));
            this.f81687n.b(f10, this.f81676c, this.f81680g, this.f81696w, this.f81697x, this.f81699z, this.A.f81673d);
            this.J = w.l(this.f81677d, this.f81681h, f10);
            float fD = d(this.I, this.f81692s);
            float fE = e(this.I, this.f81693t);
            float f21 = this.J;
            float f22 = (int) (fE * f21);
            this.K = f22;
            this.f81685l.setShadowLayer(f21, (int) (fD * f21), f22, M);
            this.G = this.B.a(f10, this.A.f81670a.f81668a, this.A.f81670a.f81669b, 0.35f);
            if (this.f81683j.getColor() != 0) {
                this.f81683j.setAlpha(this.G.f81600a);
            }
            if (this.f81684k.getColor() != 0) {
                this.f81684k.setAlpha(this.G.f81601b);
            }
            invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(@o0 Canvas canvas) {
            if (this.f81686m.getAlpha() > 0) {
                canvas.drawRect(getBounds(), this.f81686m);
            }
            int iSave = this.D ? canvas.save() : -1;
            if (this.f81694u && this.J > 0.0f) {
                h(canvas);
            }
            this.f81687n.a(canvas);
            n(canvas, this.f81682i);
            if (this.G.f81602c) {
                l(canvas);
                k(canvas);
            } else {
                k(canvas);
                l(canvas);
            }
            if (this.D) {
                canvas.restoreToCount(iSave);
                f(canvas, this.f81696w, this.F, -65281);
                g(canvas, this.f81697x, -256);
                g(canvas, this.f81696w, -16711936);
                g(canvas, this.f81699z, -16711681);
                g(canvas, this.f81698y, -16776961);
            }
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i10) {
            throw new UnsupportedOperationException("Setting alpha on is not supported");
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(@q0 ColorFilter colorFilter) {
            throw new UnsupportedOperationException("Setting a color filter is not supported");
        }

        private h(PathMotion pathMotion, View view, RectF rectF, com.google.android.material.shape.r rVar, float f10, View view2, RectF rectF2, com.google.android.material.shape.r rVar2, float f11, @androidx.annotation.l int i10, @androidx.annotation.l int i11, @androidx.annotation.l int i12, int i13, boolean z10, boolean z11, com.google.android.material.transition.platform.a aVar, com.google.android.material.transition.platform.f fVar, f fVar2, boolean z12) {
            Paint paint = new Paint();
            this.f81682i = paint;
            Paint paint2 = new Paint();
            this.f81683j = paint2;
            Paint paint3 = new Paint();
            this.f81684k = paint3;
            this.f81685l = new Paint();
            Paint paint4 = new Paint();
            this.f81686m = paint4;
            this.f81687n = new j();
            this.f81690q = new float[]{rectF.centerX(), rectF.top};
            com.google.android.material.shape.k kVar = new com.google.android.material.shape.k();
            this.f81695v = kVar;
            Paint paint5 = new Paint();
            this.E = paint5;
            this.F = new Path();
            this.f81674a = view;
            this.f81675b = rectF;
            this.f81676c = rVar;
            this.f81677d = f10;
            this.f81678e = view2;
            this.f81679f = rectF2;
            this.f81680g = rVar2;
            this.f81681h = f11;
            this.f81691r = z10;
            this.f81694u = z11;
            this.B = aVar;
            this.C = fVar;
            this.A = fVar2;
            this.D = z12;
            WindowManager windowManager = (WindowManager) view.getContext().getSystemService("window");
            windowManager.getDefaultDisplay().getMetrics(new DisplayMetrics());
            this.f81692s = r9.widthPixels;
            this.f81693t = r9.heightPixels;
            paint.setColor(i10);
            paint2.setColor(i11);
            paint3.setColor(i12);
            kVar.D0(ColorStateList.valueOf(0));
            kVar.N0(2);
            kVar.K0(false);
            kVar.L0(N);
            RectF rectF3 = new RectF(rectF);
            this.f81696w = rectF3;
            this.f81697x = new RectF(rectF3);
            RectF rectF4 = new RectF(rectF3);
            this.f81698y = rectF4;
            this.f81699z = new RectF(rectF4);
            PointF pointFM = m(rectF);
            PointF pointFM2 = m(rectF2);
            PathMeasure pathMeasure = new PathMeasure(pathMotion.getPath(pointFM.x, pointFM.y, pointFM2.x, pointFM2.y), false);
            this.f81688o = pathMeasure;
            this.f81689p = pathMeasure.getLength();
            paint4.setStyle(Paint.Style.FILL);
            paint4.setShader(w.d(i13));
            paint5.setStyle(Paint.Style.STROKE);
            paint5.setStrokeWidth(10.0f);
            p(0.0f);
        }
    }

    public l() {
        this.f81636a = false;
        this.f81637b = false;
        this.f81638c = false;
        this.f81639d = false;
        this.f81640e = R.id.content;
        this.f81641f = -1;
        this.f81642g = -1;
        this.f81643h = 0;
        this.f81644i = 0;
        this.f81645j = 0;
        this.f81646k = 1375731712;
        this.f81647l = 0;
        this.f81648m = 0;
        this.f81649n = 0;
        this.f81658w = Build.VERSION.SDK_INT >= 28;
        this.f81659x = -1.0f;
        this.f81660y = -1.0f;
    }

    private f B(boolean z10, f fVar, f fVar2) {
        if (!z10) {
            fVar = fVar2;
        }
        e eVar = (e) w.e(this.f81654s, fVar.f81670a);
        e eVar2 = this.f81655t;
        e eVar3 = eVar2 != null ? eVar2 : fVar.f81671b;
        e eVar4 = this.f81656u;
        e eVar5 = eVar4 != null ? eVar4 : fVar.f81672c;
        e eVar6 = this.f81657v;
        return new f(eVar, eVar3, eVar5, eVar6 != null ? eVar6 : fVar.f81673d, null);
    }

    @h1
    private static int D(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{a.c.of});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    private boolean H(@o0 RectF rectF, @o0 RectF rectF2) {
        int i10 = this.f81647l;
        if (i10 == 0) {
            return w.b(rectF2) > w.b(rectF);
        }
        if (i10 == 1) {
            return true;
        }
        if (i10 == 2) {
            return false;
        }
        throw new IllegalArgumentException("Invalid transition direction: " + this.f81647l);
    }

    private void K(Context context, boolean z10) {
        w.s(this, context, a.c.f104416aa, com.google.android.material.animation.c.f77798b);
        w.r(this, context, z10 ? a.c.K9 : a.c.Q9);
        if (this.f81638c) {
            return;
        }
        w.t(this, context, a.c.f104522ha);
    }

    private f b(boolean z10) {
        PathMotion pathMotion = getPathMotion();
        return ((pathMotion instanceof ArcMotion) || (pathMotion instanceof k)) ? B(z10, f81633p0, f81634p1) : B(z10, Y, Z);
    }

    private static RectF c(View view, @q0 View view2, float f10, float f11) {
        if (view2 == null) {
            return new RectF(0.0f, 0.0f, view.getWidth(), view.getHeight());
        }
        RectF rectFH = w.h(view2);
        rectFH.offset(f10, f11);
        return rectFH;
    }

    private static com.google.android.material.shape.r d(@o0 View view, @o0 RectF rectF, @q0 com.google.android.material.shape.r rVar) {
        return w.c(t(view, rVar), rectF);
    }

    private static void e(@o0 TransitionValues transitionValues, @q0 View view, @d0 int i10, @q0 com.google.android.material.shape.r rVar) {
        if (i10 != -1) {
            transitionValues.view = w.g(transitionValues.view, i10);
        } else if (view != null) {
            transitionValues.view = view;
        } else if (transitionValues.view.getTag(a.h.f105711m1) instanceof View) {
            View view2 = (View) transitionValues.view.getTag(a.h.f105711m1);
            transitionValues.view.setTag(a.h.f105711m1, null);
            transitionValues.view = view2;
        }
        View view3 = transitionValues.view;
        if (!view3.isLaidOut() && view3.getWidth() == 0 && view3.getHeight() == 0) {
            return;
        }
        RectF rectFI = view3.getParent() == null ? w.i(view3) : w.h(view3);
        transitionValues.values.put("materialContainerTransition:bounds", rectFI);
        transitionValues.values.put("materialContainerTransition:shapeAppearance", d(view3, rectFI, rVar));
    }

    private static float h(float f10, View view) {
        return f10 != -1.0f ? f10 : view.getElevation();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static com.google.android.material.shape.r t(@o0 View view, @q0 com.google.android.material.shape.r rVar) {
        if (rVar != null) {
            return rVar;
        }
        if (view.getTag(a.h.f105711m1) instanceof com.google.android.material.shape.r) {
            return (com.google.android.material.shape.r) view.getTag(a.h.f105711m1);
        }
        Context context = view.getContext();
        int iD = D(context);
        return iD != -1 ? com.google.android.material.shape.r.h(context, iD, 0).m() : view instanceof com.google.android.material.shape.v ? ((com.google.android.material.shape.v) view).f() : new r.b().m();
    }

    @d0
    public int A() {
        return this.f81641f;
    }

    public int C() {
        return this.f81647l;
    }

    public boolean E() {
        return this.f81636a;
    }

    public boolean G() {
        return this.f81658w;
    }

    public boolean J() {
        return this.f81637b;
    }

    public void L(@androidx.annotation.l int i10) {
        this.f81643h = i10;
        this.f81644i = i10;
        this.f81645j = i10;
    }

    public void M(@androidx.annotation.l int i10) {
        this.f81643h = i10;
    }

    public void N(boolean z10) {
        this.f81636a = z10;
    }

    public void O(@d0 int i10) {
        this.f81640e = i10;
    }

    public void P(boolean z10) {
        this.f81658w = z10;
    }

    public void Q(@androidx.annotation.l int i10) {
        this.f81645j = i10;
    }

    public void R(float f10) {
        this.f81660y = f10;
    }

    public void S(@q0 com.google.android.material.shape.r rVar) {
        this.f81653r = rVar;
    }

    public void T(@q0 View view) {
        this.f81651p = view;
    }

    public void U(@d0 int i10) {
        this.f81642g = i10;
    }

    public void V(int i10) {
        this.f81648m = i10;
    }

    public void W(@q0 e eVar) {
        this.f81654s = eVar;
    }

    public void X(int i10) {
        this.f81649n = i10;
    }

    public void Y(boolean z10) {
        this.f81637b = z10;
    }

    public void Z(@q0 e eVar) {
        this.f81656u = eVar;
    }

    public void a0(@q0 e eVar) {
        this.f81655t = eVar;
    }

    public void b0(@androidx.annotation.l int i10) {
        this.f81646k = i10;
    }

    public void c0(@q0 e eVar) {
        this.f81657v = eVar;
    }

    @Override // android.transition.Transition
    public void captureEndValues(@o0 TransitionValues transitionValues) {
        e(transitionValues, this.f81651p, this.f81642g, this.f81653r);
    }

    @Override // android.transition.Transition
    public void captureStartValues(@o0 TransitionValues transitionValues) {
        e(transitionValues, this.f81650o, this.f81641f, this.f81652q);
    }

    @Override // android.transition.Transition
    @q0
    public Animator createAnimator(@o0 ViewGroup viewGroup, @q0 TransitionValues transitionValues, @q0 TransitionValues transitionValues2) {
        View viewF;
        View view = null;
        if (transitionValues != null && transitionValues2 != null) {
            RectF rectF = (RectF) transitionValues.values.get("materialContainerTransition:bounds");
            com.google.android.material.shape.r rVar = (com.google.android.material.shape.r) transitionValues.values.get("materialContainerTransition:shapeAppearance");
            if (rectF != null && rVar != null) {
                RectF rectF2 = (RectF) transitionValues2.values.get("materialContainerTransition:bounds");
                com.google.android.material.shape.r rVar2 = (com.google.android.material.shape.r) transitionValues2.values.get("materialContainerTransition:shapeAppearance");
                if (rectF2 != null && rVar2 != null) {
                    View view2 = transitionValues.view;
                    View view3 = transitionValues2.view;
                    View view4 = view3.getParent() != null ? view3 : view2;
                    if (this.f81640e == view4.getId()) {
                        viewF = (View) view4.getParent();
                        view = view4;
                    } else {
                        viewF = w.f(view4, this.f81640e);
                    }
                    RectF rectFH = w.h(viewF);
                    float f10 = -rectFH.left;
                    float f11 = -rectFH.top;
                    RectF rectFC = c(viewF, view, f10, f11);
                    rectF.offset(f10, f11);
                    rectF2.offset(f10, f11);
                    boolean zH = H(rectF, rectF2);
                    if (!this.f81639d) {
                        K(view4.getContext(), zH);
                    }
                    h hVar = new h(getPathMotion(), view2, rectF, rVar, h(this.f81659x, view2), view3, rectF2, rVar2, h(this.f81660y, view3), this.f81643h, this.f81644i, this.f81645j, this.f81646k, zH, this.f81658w, com.google.android.material.transition.platform.b.a(this.f81648m, zH), com.google.android.material.transition.platform.g.a(this.f81649n, zH, rectF, rectF2), b(zH), this.f81636a, null);
                    hVar.setBounds(Math.round(rectFC.left), Math.round(rectFC.top), Math.round(rectFC.right), Math.round(rectFC.bottom));
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat.addUpdateListener(new a(hVar));
                    addListener(new b(viewF, hVar, view2, view3));
                    return valueAnimatorOfFloat;
                }
            }
        }
        return null;
    }

    public void d0(@androidx.annotation.l int i10) {
        this.f81644i = i10;
    }

    public void e0(float f10) {
        this.f81659x = f10;
    }

    @androidx.annotation.l
    public int f() {
        return this.f81643h;
    }

    public void f0(@q0 com.google.android.material.shape.r rVar) {
        this.f81652q = rVar;
    }

    @d0
    public int g() {
        return this.f81640e;
    }

    public void g0(@q0 View view) {
        this.f81650o = view;
    }

    @Override // android.transition.Transition
    @q0
    public String[] getTransitionProperties() {
        return X;
    }

    public void h0(@d0 int i10) {
        this.f81641f = i10;
    }

    @androidx.annotation.l
    public int i() {
        return this.f81645j;
    }

    public void i0(int i10) {
        this.f81647l = i10;
    }

    public float j() {
        return this.f81660y;
    }

    @q0
    public com.google.android.material.shape.r k() {
        return this.f81653r;
    }

    @q0
    public View l() {
        return this.f81651p;
    }

    @d0
    public int m() {
        return this.f81642g;
    }

    public int n() {
        return this.f81648m;
    }

    @q0
    public e o() {
        return this.f81654s;
    }

    public int p() {
        return this.f81649n;
    }

    @q0
    public e q() {
        return this.f81656u;
    }

    @q0
    public e r() {
        return this.f81655t;
    }

    @androidx.annotation.l
    public int s() {
        return this.f81646k;
    }

    @Override // android.transition.Transition
    public void setPathMotion(@q0 PathMotion pathMotion) {
        super.setPathMotion(pathMotion);
        this.f81638c = true;
    }

    @q0
    public e u() {
        return this.f81657v;
    }

    @androidx.annotation.l
    public int v() {
        return this.f81644i;
    }

    public float w() {
        return this.f81659x;
    }

    @q0
    public com.google.android.material.shape.r x() {
        return this.f81652q;
    }

    @q0
    public View y() {
        return this.f81650o;
    }

    public l(@o0 Context context, boolean z10) {
        this.f81636a = false;
        this.f81637b = false;
        this.f81638c = false;
        this.f81639d = false;
        this.f81640e = R.id.content;
        this.f81641f = -1;
        this.f81642g = -1;
        this.f81643h = 0;
        this.f81644i = 0;
        this.f81645j = 0;
        this.f81646k = 1375731712;
        this.f81647l = 0;
        this.f81648m = 0;
        this.f81649n = 0;
        this.f81658w = Build.VERSION.SDK_INT >= 28;
        this.f81659x = -1.0f;
        this.f81660y = -1.0f;
        K(context, z10);
        this.f81639d = true;
    }
}