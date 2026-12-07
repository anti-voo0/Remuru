package com.google.android.material.transition;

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
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.annotation.c1;
import androidx.annotation.d0;
import androidx.annotation.h1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x;
import androidx.transition.ArcMotion;
import androidx.transition.PathMotion;
import androidx.transition.Transition;
import androidx.transition.g0;
import com.google.android.material.shape.r;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import k5.a;
import l5.a;

/* JADX INFO: compiled from: MaterialContainerTransform.java */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends Transition {

    /* JADX INFO: renamed from: e3, reason: collision with root package name */
    public static final int f81532e3 = 0;

    /* JADX INFO: renamed from: f3, reason: collision with root package name */
    public static final int f81533f3 = 1;

    /* JADX INFO: renamed from: g3, reason: collision with root package name */
    public static final int f81534g3 = 2;

    /* JADX INFO: renamed from: h3, reason: collision with root package name */
    public static final int f81535h3 = 0;

    /* JADX INFO: renamed from: i3, reason: collision with root package name */
    public static final int f81536i3 = 1;

    /* JADX INFO: renamed from: j3, reason: collision with root package name */
    public static final int f81537j3 = 2;

    /* JADX INFO: renamed from: k3, reason: collision with root package name */
    public static final int f81538k3 = 3;

    /* JADX INFO: renamed from: l3, reason: collision with root package name */
    public static final int f81539l3 = 0;

    /* JADX INFO: renamed from: m3, reason: collision with root package name */
    public static final int f81540m3 = 1;

    /* JADX INFO: renamed from: n3, reason: collision with root package name */
    public static final int f81541n3 = 2;

    /* JADX INFO: renamed from: w3, reason: collision with root package name */
    private static final float f81550w3 = -1.0f;
    private boolean F2;
    private boolean G2;
    private boolean H2;
    private boolean I2;

    @d0
    private int J2;

    @d0
    private int K2;

    @d0
    private int L2;

    @androidx.annotation.l
    private int M2;

    @androidx.annotation.l
    private int N2;

    @androidx.annotation.l
    private int O2;

    @androidx.annotation.l
    private int P2;
    private int Q2;
    private int R2;
    private int S2;

    @q0
    private View T2;

    @q0
    private View U2;

    @q0
    private com.google.android.material.shape.r V2;

    @q0
    private com.google.android.material.shape.r W2;

    @q0
    private e X2;

    @q0
    private e Y2;

    @q0
    private e Z2;

    /* JADX INFO: renamed from: a3, reason: collision with root package name */
    @q0
    private e f81551a3;

    /* JADX INFO: renamed from: b3, reason: collision with root package name */
    private boolean f81552b3;

    /* JADX INFO: renamed from: c3, reason: collision with root package name */
    private float f81553c3;

    /* JADX INFO: renamed from: d3, reason: collision with root package name */
    private float f81554d3;

    /* JADX INFO: renamed from: q3, reason: collision with root package name */
    private static final String f81544q3 = "materialContainerTransition:shapeAppearance";

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    private static final String f81543p3 = "materialContainerTransition:bounds";

    /* JADX INFO: renamed from: o3, reason: collision with root package name */
    private static final String f81542o3 = "l";

    /* JADX INFO: renamed from: r3, reason: collision with root package name */
    private static final String[] f81545r3 = {"materialContainerTransition:bounds", "materialContainerTransition:shapeAppearance"};

    /* JADX INFO: renamed from: s3, reason: collision with root package name */
    private static final f f81546s3 = new f(new e(0.0f, 0.25f), new e(0.0f, 1.0f), new e(0.0f, 1.0f), new e(0.0f, 0.75f), null);

    /* JADX INFO: renamed from: t3, reason: collision with root package name */
    private static final f f81547t3 = new f(new e(0.6f, 0.9f), new e(0.0f, 1.0f), new e(0.0f, 0.9f), new e(0.3f, 0.9f), null);

    /* JADX INFO: renamed from: u3, reason: collision with root package name */
    private static final f f81548u3 = new f(new e(0.1f, 0.4f), new e(0.1f, 1.0f), new e(0.1f, 1.0f), new e(0.1f, 0.9f), null);

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    private static final f f81549v3 = new f(new e(0.6f, 0.9f), new e(0.0f, 0.9f), new e(0.0f, 0.9f), new e(0.2f, 0.9f), null);

    /* JADX INFO: compiled from: MaterialContainerTransform.java */
    class a implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ h f81555a;

        a(h hVar) {
            this.f81555a = hVar;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f81555a.o(valueAnimator.getAnimatedFraction());
        }
    }

    /* JADX INFO: compiled from: MaterialContainerTransform.java */
    class b extends t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f81557a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ h f81558b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f81559c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ View f81560d;

        b(View view, h hVar, View view2, View view3) {
            this.f81557a = view;
            this.f81558b = hVar;
            this.f81559c = view2;
            this.f81560d = view3;
        }

        @Override // com.google.android.material.transition.t, androidx.transition.Transition.j
        public void k(@o0 Transition transition) {
            this.f81557a.getOverlay().add(this.f81558b);
            this.f81559c.setAlpha(0.0f);
            this.f81560d.setAlpha(0.0f);
        }

        @Override // com.google.android.material.transition.t, androidx.transition.Transition.j
        public void p(@o0 Transition transition) {
            l.this.u0(this);
            if (l.this.G2) {
                return;
            }
            this.f81559c.setAlpha(1.0f);
            this.f81560d.setAlpha(1.0f);
            this.f81557a.getOverlay().remove(this.f81558b);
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
        @x(from = 0.0d, to = 1.0d)
        private final float f81562a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @x(from = 0.0d, to = 1.0d)
        private final float f81563b;

        public e(@x(from = 0.0d, to = 1.0d) float f10, @x(from = 0.0d, to = 1.0d) float f11) {
            this.f81562a = f10;
            this.f81563b = f11;
        }

        @x(from = 0.0d, to = 1.0d)
        public float c() {
            return this.f81563b;
        }

        @x(from = 0.0d, to = 1.0d)
        public float d() {
            return this.f81562a;
        }
    }

    /* JADX INFO: compiled from: MaterialContainerTransform.java */
    private static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @o0
        private final e f81564a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @o0
        private final e f81565b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @o0
        private final e f81566c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @o0
        private final e f81567d;

        /* synthetic */ f(e eVar, e eVar2, e eVar3, e eVar4, a aVar) {
            this(eVar, eVar2, eVar3, eVar4);
        }

        private f(@o0 e eVar, @o0 e eVar2, @o0 e eVar3, @o0 e eVar4) {
            this.f81564a = eVar;
            this.f81565b = eVar2;
            this.f81566c = eVar3;
            this.f81567d = eVar4;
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
        private final com.google.android.material.transition.a B;
        private final com.google.android.material.transition.f C;
        private final boolean D;
        private final Paint E;
        private final Path F;
        private com.google.android.material.transition.c G;
        private com.google.android.material.transition.h H;
        private RectF I;
        private float J;
        private float K;
        private float L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f81568a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final RectF f81569b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final com.google.android.material.shape.r f81570c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f81571d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final View f81572e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final RectF f81573f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final com.google.android.material.shape.r f81574g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final float f81575h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final Paint f81576i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final Paint f81577j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final Paint f81578k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final Paint f81579l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final Paint f81580m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final j f81581n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private final PathMeasure f81582o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final float f81583p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final float[] f81584q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final boolean f81585r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final float f81586s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private final float f81587t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final boolean f81588u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final com.google.android.material.shape.k f81589v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final RectF f81590w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final RectF f81591x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final RectF f81592y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private final RectF f81593z;

        /* JADX INFO: compiled from: MaterialContainerTransform.java */
        class a implements a.InterfaceC1207a {
            a() {
            }

            @Override // l5.a.InterfaceC1207a
            public void a(Canvas canvas) {
                h.this.f81568a.draw(canvas);
            }
        }

        /* JADX INFO: compiled from: MaterialContainerTransform.java */
        class b implements a.InterfaceC1207a {
            b() {
            }

            @Override // l5.a.InterfaceC1207a
            public void a(Canvas canvas) {
                h.this.f81572e.draw(canvas);
            }
        }

        /* synthetic */ h(PathMotion pathMotion, View view, RectF rectF, com.google.android.material.shape.r rVar, float f10, View view2, RectF rectF2, com.google.android.material.shape.r rVar2, float f11, int i10, int i11, int i12, int i13, boolean z10, boolean z11, com.google.android.material.transition.a aVar, com.google.android.material.transition.f fVar, f fVar2, boolean z12, a aVar2) {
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
            canvas.clipPath(this.f81581n.d(), Region.Op.DIFFERENCE);
            if (Build.VERSION.SDK_INT > 28) {
                j(canvas);
            } else {
                i(canvas);
            }
            canvas.restore();
        }

        private void i(Canvas canvas) {
            com.google.android.material.shape.k kVar = this.f81589v;
            RectF rectF = this.I;
            kVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            this.f81589v.C0(this.J);
            this.f81589v.R0((int) this.K);
            this.f81589v.n(this.f81581n.c());
            this.f81589v.draw(canvas);
        }

        private void j(Canvas canvas) {
            com.google.android.material.shape.r rVarC = this.f81581n.c();
            if (!rVarC.E(this.I)) {
                canvas.drawPath(this.f81581n.d(), this.f81579l);
            } else {
                float fA = rVarC.A().a(this.I);
                canvas.drawRoundRect(this.I, fA, fA, this.f81579l);
            }
        }

        private void k(Canvas canvas) {
            n(canvas, this.f81578k);
            Rect bounds = getBounds();
            RectF rectF = this.f81592y;
            v.x(canvas, bounds, rectF.left, rectF.top, this.H.f81522b, this.G.f81500b, new b());
        }

        private void l(Canvas canvas) {
            n(canvas, this.f81577j);
            Rect bounds = getBounds();
            RectF rectF = this.f81590w;
            v.x(canvas, bounds, rectF.left, rectF.top, this.H.f81521a, this.G.f81499a, new a());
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
            this.f81580m.setAlpha((int) (this.f81585r ? v.l(0.0f, 255.0f, f10) : v.l(255.0f, 0.0f, f10)));
            this.f81582o.getPosTan(this.f81583p * f10, this.f81584q, null);
            float[] fArr = this.f81584q;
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
                this.f81582o.getPosTan(this.f81583p * f11, fArr, null);
                float[] fArr2 = this.f81584q;
                float f13 = fArr2[0];
                float f14 = fArr2[1];
                fA = androidx.appcompat.graphics.drawable.d.a(fA, f13, f12, fA);
                fA2 = androidx.appcompat.graphics.drawable.d.a(fA2, f14, f12, fA2);
            }
            float f15 = fA;
            float f16 = fA2;
            com.google.android.material.transition.h hVarA = this.C.a(f10, this.A.f81565b.f81562a, this.A.f81565b.f81563b, this.f81569b.width(), this.f81569b.height(), this.f81573f.width(), this.f81573f.height());
            this.H = hVarA;
            RectF rectF = this.f81590w;
            float f17 = hVarA.f81523c / 2.0f;
            rectF.set(f15 - f17, f16, f17 + f15, hVarA.f81524d + f16);
            RectF rectF2 = this.f81592y;
            com.google.android.material.transition.h hVar = this.H;
            float f18 = hVar.f81525e / 2.0f;
            rectF2.set(f15 - f18, f16, f18 + f15, hVar.f81526f + f16);
            this.f81591x.set(this.f81590w);
            this.f81593z.set(this.f81592y);
            float f19 = this.A.f81566c.f81562a;
            float f20 = this.A.f81566c.f81563b;
            boolean zB = this.C.b(this.H);
            RectF rectF3 = zB ? this.f81591x : this.f81593z;
            float fM = v.m(0.0f, 1.0f, f19, f20, f10);
            if (!zB) {
                fM = 1.0f - fM;
            }
            this.C.c(rectF3, fM, this.H);
            this.I = new RectF(Math.min(this.f81591x.left, this.f81593z.left), Math.min(this.f81591x.top, this.f81593z.top), Math.max(this.f81591x.right, this.f81593z.right), Math.max(this.f81591x.bottom, this.f81593z.bottom));
            this.f81581n.b(f10, this.f81570c, this.f81574g, this.f81590w, this.f81591x, this.f81593z, this.A.f81567d);
            this.J = v.l(this.f81571d, this.f81575h, f10);
            float fD = d(this.I, this.f81586s);
            float fE = e(this.I, this.f81587t);
            float f21 = this.J;
            float f22 = (int) (fE * f21);
            this.K = f22;
            this.f81579l.setShadowLayer(f21, (int) (fD * f21), f22, M);
            this.G = this.B.a(f10, this.A.f81564a.f81562a, this.A.f81564a.f81563b, 0.35f);
            if (this.f81577j.getColor() != 0) {
                this.f81577j.setAlpha(this.G.f81499a);
            }
            if (this.f81578k.getColor() != 0) {
                this.f81578k.setAlpha(this.G.f81500b);
            }
            invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(@o0 Canvas canvas) {
            if (this.f81580m.getAlpha() > 0) {
                canvas.drawRect(getBounds(), this.f81580m);
            }
            int iSave = this.D ? canvas.save() : -1;
            if (this.f81588u && this.J > 0.0f) {
                h(canvas);
            }
            this.f81581n.a(canvas);
            n(canvas, this.f81576i);
            if (this.G.f81501c) {
                l(canvas);
                k(canvas);
            } else {
                k(canvas);
                l(canvas);
            }
            if (this.D) {
                canvas.restoreToCount(iSave);
                f(canvas, this.f81590w, this.F, -65281);
                g(canvas, this.f81591x, -256);
                g(canvas, this.f81590w, -16711936);
                g(canvas, this.f81593z, -16711681);
                g(canvas, this.f81592y, -16776961);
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

        private h(PathMotion pathMotion, View view, RectF rectF, com.google.android.material.shape.r rVar, float f10, View view2, RectF rectF2, com.google.android.material.shape.r rVar2, float f11, @androidx.annotation.l int i10, @androidx.annotation.l int i11, @androidx.annotation.l int i12, int i13, boolean z10, boolean z11, com.google.android.material.transition.a aVar, com.google.android.material.transition.f fVar, f fVar2, boolean z12) {
            Paint paint = new Paint();
            this.f81576i = paint;
            Paint paint2 = new Paint();
            this.f81577j = paint2;
            Paint paint3 = new Paint();
            this.f81578k = paint3;
            this.f81579l = new Paint();
            Paint paint4 = new Paint();
            this.f81580m = paint4;
            this.f81581n = new j();
            this.f81584q = new float[]{rectF.centerX(), rectF.top};
            com.google.android.material.shape.k kVar = new com.google.android.material.shape.k();
            this.f81589v = kVar;
            Paint paint5 = new Paint();
            this.E = paint5;
            this.F = new Path();
            this.f81568a = view;
            this.f81569b = rectF;
            this.f81570c = rVar;
            this.f81571d = f10;
            this.f81572e = view2;
            this.f81573f = rectF2;
            this.f81574g = rVar2;
            this.f81575h = f11;
            this.f81585r = z10;
            this.f81588u = z11;
            this.B = aVar;
            this.C = fVar;
            this.A = fVar2;
            this.D = z12;
            WindowManager windowManager = (WindowManager) view.getContext().getSystemService("window");
            windowManager.getDefaultDisplay().getMetrics(new DisplayMetrics());
            this.f81586s = r9.widthPixels;
            this.f81587t = r9.heightPixels;
            paint.setColor(i10);
            paint2.setColor(i11);
            paint3.setColor(i12);
            kVar.D0(ColorStateList.valueOf(0));
            kVar.N0(2);
            kVar.K0(false);
            kVar.L0(N);
            RectF rectF3 = new RectF(rectF);
            this.f81590w = rectF3;
            this.f81591x = new RectF(rectF3);
            RectF rectF4 = new RectF(rectF3);
            this.f81592y = rectF4;
            this.f81593z = new RectF(rectF4);
            PointF pointFM = m(rectF);
            PointF pointFM2 = m(rectF2);
            PathMeasure pathMeasure = new PathMeasure(pathMotion.a(pointFM.x, pointFM.y, pointFM2.x, pointFM2.y), false);
            this.f81582o = pathMeasure;
            this.f81583p = pathMeasure.getLength();
            paint4.setStyle(Paint.Style.FILL);
            paint4.setShader(v.d(i13));
            paint5.setStyle(Paint.Style.STROKE);
            paint5.setStrokeWidth(10.0f);
            p(0.0f);
        }
    }

    public l() {
        this.F2 = false;
        this.G2 = false;
        this.H2 = false;
        this.I2 = false;
        this.J2 = R.id.content;
        this.K2 = -1;
        this.L2 = -1;
        this.M2 = 0;
        this.N2 = 0;
        this.O2 = 0;
        this.P2 = 1375731712;
        this.Q2 = 0;
        this.R2 = 0;
        this.S2 = 0;
        this.f81552b3 = Build.VERSION.SDK_INT >= 28;
        this.f81553c3 = -1.0f;
        this.f81554d3 = -1.0f;
    }

    private f P0(boolean z10) {
        PathMotion pathMotionR = R();
        return ((pathMotionR instanceof ArcMotion) || (pathMotionR instanceof k)) ? q1(z10, f81548u3, f81549v3) : q1(z10, f81546s3, f81547t3);
    }

    private static RectF Q0(View view, @q0 View view2, float f10, float f11) {
        if (view2 == null) {
            return new RectF(0.0f, 0.0f, view.getWidth(), view.getHeight());
        }
        RectF rectFH = v.h(view2);
        rectFH.offset(f10, f11);
        return rectFH;
    }

    private static com.google.android.material.shape.r R0(@o0 View view, @o0 RectF rectF, @q0 com.google.android.material.shape.r rVar) {
        return v.c(j1(view, rVar), rectF);
    }

    private static void S0(@o0 g0 g0Var, @q0 View view, @d0 int i10, @q0 com.google.android.material.shape.r rVar) {
        if (i10 != -1) {
            g0Var.f63595b = v.g(g0Var.f63595b, i10);
        } else if (view != null) {
            g0Var.f63595b = view;
        } else if (g0Var.f63595b.getTag(a.h.f105711m1) instanceof View) {
            View view2 = (View) g0Var.f63595b.getTag(a.h.f105711m1);
            g0Var.f63595b.setTag(a.h.f105711m1, null);
            g0Var.f63595b = view2;
        }
        View view3 = g0Var.f63595b;
        if (!view3.isLaidOut() && view3.getWidth() == 0 && view3.getHeight() == 0) {
            return;
        }
        RectF rectFI = view3.getParent() == null ? v.i(view3) : v.h(view3);
        g0Var.f63594a.put("materialContainerTransition:bounds", rectFI);
        g0Var.f63594a.put("materialContainerTransition:shapeAppearance", R0(view3, rectFI, rVar));
    }

    private static float V0(float f10, View view) {
        return f10 != -1.0f ? f10 : view.getElevation();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static com.google.android.material.shape.r j1(@o0 View view, @q0 com.google.android.material.shape.r rVar) {
        if (rVar != null) {
            return rVar;
        }
        if (view.getTag(a.h.f105711m1) instanceof com.google.android.material.shape.r) {
            return (com.google.android.material.shape.r) view.getTag(a.h.f105711m1);
        }
        Context context = view.getContext();
        int iS1 = s1(context);
        return iS1 != -1 ? com.google.android.material.shape.r.h(context, iS1, 0).m() : view instanceof com.google.android.material.shape.v ? ((com.google.android.material.shape.v) view).f() : new r.b().m();
    }

    private f q1(boolean z10, f fVar, f fVar2) {
        if (!z10) {
            fVar = fVar2;
        }
        e eVar = (e) v.e(this.X2, fVar.f81564a);
        e eVar2 = this.Y2;
        e eVar3 = eVar2 != null ? eVar2 : fVar.f81565b;
        e eVar4 = this.Z2;
        e eVar5 = eVar4 != null ? eVar4 : fVar.f81566c;
        e eVar6 = this.f81551a3;
        return new f(eVar, eVar3, eVar5, eVar6 != null ? eVar6 : fVar.f81567d, null);
    }

    @h1
    private static int s1(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{a.c.of});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    private boolean v1(@o0 RectF rectF, @o0 RectF rectF2) {
        int i10 = this.Q2;
        if (i10 == 0) {
            return v.b(rectF2) > v.b(rectF);
        }
        if (i10 == 1) {
            return true;
        }
        if (i10 == 2) {
            return false;
        }
        throw new IllegalArgumentException("Invalid transition direction: " + this.Q2);
    }

    private void x1(Context context, boolean z10) {
        v.s(this, context, a.c.f104416aa, com.google.android.material.animation.c.f77798b);
        v.r(this, context, z10 ? a.c.K9 : a.c.Q9);
        if (this.H2) {
            return;
        }
        v.t(this, context, a.c.f104522ha);
    }

    public void A1(@androidx.annotation.l int i10) {
        this.M2 = i10;
    }

    public void B1(boolean z10) {
        this.F2 = z10;
    }

    public void C1(@d0 int i10) {
        this.J2 = i10;
    }

    public void D1(boolean z10) {
        this.f81552b3 = z10;
    }

    public void E1(@androidx.annotation.l int i10) {
        this.O2 = i10;
    }

    public void F1(float f10) {
        this.f81554d3 = f10;
    }

    public void G1(@q0 com.google.android.material.shape.r rVar) {
        this.W2 = rVar;
    }

    public void H1(@q0 View view) {
        this.U2 = view;
    }

    public void I1(@d0 int i10) {
        this.L2 = i10;
    }

    @Override // androidx.transition.Transition
    public void J0(@q0 PathMotion pathMotion) {
        super.J0(pathMotion);
        this.H2 = true;
    }

    public void K1(int i10) {
        this.R2 = i10;
    }

    public void L1(@q0 e eVar) {
        this.X2 = eVar;
    }

    public void M1(int i10) {
        this.S2 = i10;
    }

    public void N1(boolean z10) {
        this.G2 = z10;
    }

    public void O1(@q0 e eVar) {
        this.Z2 = eVar;
    }

    public void P1(@q0 e eVar) {
        this.Y2 = eVar;
    }

    public void Q1(@androidx.annotation.l int i10) {
        this.P2 = i10;
    }

    public void R1(@q0 e eVar) {
        this.f81551a3 = eVar;
    }

    public void S1(@androidx.annotation.l int i10) {
        this.N2 = i10;
    }

    @androidx.annotation.l
    public int T0() {
        return this.M2;
    }

    public void T1(float f10) {
        this.f81553c3 = f10;
    }

    @d0
    public int U0() {
        return this.J2;
    }

    public void U1(@q0 com.google.android.material.shape.r rVar) {
        this.V2 = rVar;
    }

    public void V1(@q0 View view) {
        this.T2 = view;
    }

    public void W1(@d0 int i10) {
        this.K2 = i10;
    }

    @androidx.annotation.l
    public int X0() {
        return this.O2;
    }

    public float Y0() {
        return this.f81554d3;
    }

    public void Y1(int i10) {
        this.Q2 = i10;
    }

    @q0
    public com.google.android.material.shape.r Z0() {
        return this.W2;
    }

    @q0
    public View a1() {
        return this.U2;
    }

    @Override // androidx.transition.Transition
    @q0
    public String[] b0() {
        return f81545r3;
    }

    @d0
    public int b1() {
        return this.L2;
    }

    public int c1() {
        return this.R2;
    }

    @q0
    public e d1() {
        return this.X2;
    }

    public int e1() {
        return this.S2;
    }

    @q0
    public e f1() {
        return this.Z2;
    }

    @q0
    public e h1() {
        return this.Y2;
    }

    @androidx.annotation.l
    public int i1() {
        return this.P2;
    }

    @q0
    public e k1() {
        return this.f81551a3;
    }

    @Override // androidx.transition.Transition
    public void l(@o0 g0 g0Var) {
        S0(g0Var, this.U2, this.L2, this.W2);
    }

    @androidx.annotation.l
    public int l1() {
        return this.N2;
    }

    public float m1() {
        return this.f81553c3;
    }

    @q0
    public com.google.android.material.shape.r n1() {
        return this.V2;
    }

    @Override // androidx.transition.Transition
    public void o(@o0 g0 g0Var) {
        S0(g0Var, this.T2, this.K2, this.V2);
    }

    @q0
    public View o1() {
        return this.T2;
    }

    @d0
    public int p1() {
        return this.K2;
    }

    public int r1() {
        return this.Q2;
    }

    @Override // androidx.transition.Transition
    @q0
    public Animator s(@o0 ViewGroup viewGroup, @q0 g0 g0Var, @q0 g0 g0Var2) {
        View viewF;
        View view = null;
        if (g0Var != null && g0Var2 != null) {
            RectF rectF = (RectF) g0Var.f63594a.get("materialContainerTransition:bounds");
            com.google.android.material.shape.r rVar = (com.google.android.material.shape.r) g0Var.f63594a.get("materialContainerTransition:shapeAppearance");
            if (rectF != null && rVar != null) {
                RectF rectF2 = (RectF) g0Var2.f63594a.get("materialContainerTransition:bounds");
                com.google.android.material.shape.r rVar2 = (com.google.android.material.shape.r) g0Var2.f63594a.get("materialContainerTransition:shapeAppearance");
                if (rectF2 != null && rVar2 != null) {
                    View view2 = g0Var.f63595b;
                    View view3 = g0Var2.f63595b;
                    View view4 = view3.getParent() != null ? view3 : view2;
                    if (this.J2 == view4.getId()) {
                        viewF = (View) view4.getParent();
                        view = view4;
                    } else {
                        viewF = v.f(view4, this.J2);
                    }
                    RectF rectFH = v.h(viewF);
                    float f10 = -rectFH.left;
                    float f11 = -rectFH.top;
                    RectF rectFQ0 = Q0(viewF, view, f10, f11);
                    rectF.offset(f10, f11);
                    rectF2.offset(f10, f11);
                    boolean zV1 = v1(rectF, rectF2);
                    if (!this.I2) {
                        x1(view4.getContext(), zV1);
                    }
                    h hVar = new h(R(), view2, rectF, rVar, V0(this.f81553c3, view2), view3, rectF2, rVar2, V0(this.f81554d3, view3), this.M2, this.N2, this.O2, this.P2, zV1, this.f81552b3, com.google.android.material.transition.b.a(this.R2, zV1), com.google.android.material.transition.g.a(this.S2, zV1, rectF, rectF2), P0(zV1), this.F2, null);
                    hVar.setBounds(Math.round(rectFQ0.left), Math.round(rectFQ0.top), Math.round(rectFQ0.right), Math.round(rectFQ0.bottom));
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat.addUpdateListener(new a(hVar));
                    c(new b(viewF, hVar, view2, view3));
                    return valueAnimatorOfFloat;
                }
            }
        }
        return null;
    }

    public boolean t1() {
        return this.F2;
    }

    public boolean u1() {
        return this.f81552b3;
    }

    public boolean w1() {
        return this.G2;
    }

    public void z1(@androidx.annotation.l int i10) {
        this.M2 = i10;
        this.N2 = i10;
        this.O2 = i10;
    }

    public l(@o0 Context context, boolean z10) {
        this.F2 = false;
        this.G2 = false;
        this.H2 = false;
        this.I2 = false;
        this.J2 = R.id.content;
        this.K2 = -1;
        this.L2 = -1;
        this.M2 = 0;
        this.N2 = 0;
        this.O2 = 0;
        this.P2 = 1375731712;
        this.Q2 = 0;
        this.R2 = 0;
        this.S2 = 0;
        this.f81552b3 = Build.VERSION.SDK_INT >= 28;
        this.f81553c3 = -1.0f;
        this.f81554d3 = -1.0f;
        x1(context, z10);
        this.I2 = true;
    }
}