package androidx.constraintlayout.motion.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.Display;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.TextView;
import androidx.annotation.d0;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.compose.material3.ob;
import androidx.compose.runtime.l2;
import androidx.constraintlayout.core.widgets.d;
import androidx.constraintlayout.core.widgets.e;
import androidx.constraintlayout.motion.widget.s;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Constraints;
import androidx.constraintlayout.widget.h;
import androidx.core.view.a1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class MotionLayout extends ConstraintLayout implements a1 {
    public static final int O3 = 0;
    public static final int P3 = 1;
    public static final int Q3 = 2;
    public static final int R3 = 3;
    public static final int S3 = 4;
    public static final int T3 = 5;
    public static final int U3 = 6;
    public static final int V3 = 7;
    static final String W3 = "MotionLayout";
    private static final boolean X3 = false;
    public static boolean Y3 = false;
    public static final int Z3 = 0;

    /* JADX INFO: renamed from: a4, reason: collision with root package name */
    public static final int f40243a4 = 1;

    /* JADX INFO: renamed from: b4, reason: collision with root package name */
    public static final int f40244b4 = 2;

    /* JADX INFO: renamed from: c4, reason: collision with root package name */
    static final int f40245c4 = 50;

    /* JADX INFO: renamed from: d4, reason: collision with root package name */
    public static final int f40246d4 = 0;

    /* JADX INFO: renamed from: e4, reason: collision with root package name */
    public static final int f40247e4 = 1;

    /* JADX INFO: renamed from: f4, reason: collision with root package name */
    public static final int f40248f4 = 2;

    /* JADX INFO: renamed from: g4, reason: collision with root package name */
    public static final int f40249g4 = 3;

    /* JADX INFO: renamed from: h4, reason: collision with root package name */
    private static final float f40250h4 = 1.0E-5f;
    float A2;
    int A3;
    float B2;
    HashMap<View, androidx.constraintlayout.motion.utils.e> B3;
    private long C2;
    private int C3;
    float D2;
    private int D3;
    private boolean E2;
    private int E3;
    boolean F2;
    Rect F3;
    boolean G2;
    private boolean G3;
    s H;
    private k H2;
    l H3;
    Interpolator I;
    private float I2;
    g I3;
    private float J2;
    private boolean J3;
    int K2;
    private RectF K3;
    Interpolator L;
    f L2;
    private View L3;
    float M;
    private boolean M2;
    private Matrix M3;
    private androidx.constraintlayout.motion.utils.b N2;
    ArrayList<Integer> N3;
    private e O2;
    private androidx.constraintlayout.motion.widget.d P2;
    private int Q;
    private int Q1;
    boolean Q2;
    int R2;
    int S2;
    int T2;
    int U2;
    boolean V2;
    float W2;
    float X2;
    long Y2;
    float Z2;

    /* JADX INFO: renamed from: a3, reason: collision with root package name */
    private boolean f40251a3;

    /* JADX INFO: renamed from: b3, reason: collision with root package name */
    private ArrayList<MotionHelper> f40252b3;

    /* JADX INFO: renamed from: c3, reason: collision with root package name */
    private ArrayList<MotionHelper> f40253c3;

    /* JADX INFO: renamed from: d3, reason: collision with root package name */
    private ArrayList<MotionHelper> f40254d3;

    /* JADX INFO: renamed from: e3, reason: collision with root package name */
    private CopyOnWriteArrayList<k> f40255e3;

    /* JADX INFO: renamed from: f3, reason: collision with root package name */
    private int f40256f3;

    /* JADX INFO: renamed from: g3, reason: collision with root package name */
    private long f40257g3;

    /* JADX INFO: renamed from: h3, reason: collision with root package name */
    private float f40258h3;

    /* JADX INFO: renamed from: i3, reason: collision with root package name */
    private int f40259i3;

    /* JADX INFO: renamed from: j3, reason: collision with root package name */
    private float f40260j3;

    /* JADX INFO: renamed from: k3, reason: collision with root package name */
    boolean f40261k3;

    /* JADX INFO: renamed from: l3, reason: collision with root package name */
    protected boolean f40262l3;

    /* JADX INFO: renamed from: m3, reason: collision with root package name */
    int f40263m3;

    /* JADX INFO: renamed from: n3, reason: collision with root package name */
    int f40264n3;

    /* JADX INFO: renamed from: o3, reason: collision with root package name */
    int f40265o3;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    int f40266p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private int f40267p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private int f40268p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    int f40269p3;

    /* JADX INFO: renamed from: q3, reason: collision with root package name */
    int f40270q3;

    /* JADX INFO: renamed from: r3, reason: collision with root package name */
    int f40271r3;

    /* JADX INFO: renamed from: s3, reason: collision with root package name */
    float f40272s3;

    /* JADX INFO: renamed from: t3, reason: collision with root package name */
    private androidx.constraintlayout.core.motion.utils.g f40273t3;

    /* JADX INFO: renamed from: u3, reason: collision with root package name */
    private boolean f40274u3;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    private j f40275v3;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    private boolean f40276w2;

    /* JADX INFO: renamed from: w3, reason: collision with root package name */
    private Runnable f40277w3;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    HashMap<View, o> f40278x2;

    /* JADX INFO: renamed from: x3, reason: collision with root package name */
    private int[] f40279x3;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private long f40280y2;

    /* JADX INFO: renamed from: y3, reason: collision with root package name */
    int f40281y3;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    private float f40282z2;

    /* JADX INFO: renamed from: z3, reason: collision with root package name */
    private boolean f40283z3;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MotionLayout.this.f40275v3.a();
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MotionLayout.this.f40283z3 = false;
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f40286a;

        c(View view) {
            this.f40286a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f40286a.setNestedScrollingEnabled(true);
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MotionLayout.this.f40275v3.a();
        }
    }

    class e extends q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f40289a = 0.0f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f40290b = 0.0f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f40291c;

        e() {
        }

        @Override // androidx.constraintlayout.motion.widget.q
        public float a() {
            return MotionLayout.this.M;
        }

        public void b(float f10, float f11, float f12) {
            this.f40289a = f10;
            this.f40290b = f11;
            this.f40291c = f12;
        }

        @Override // androidx.constraintlayout.motion.widget.q, android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            float f11 = this.f40289a;
            if (f11 > 0.0f) {
                float f12 = this.f40291c;
                if (f11 / f12 < f10) {
                    f10 = f11 / f12;
                }
                MotionLayout.this.M = f11 - (f12 * f10);
                return ((f11 * f10) - (((f12 * f10) * f10) / 2.0f)) + this.f40290b;
            }
            float f13 = this.f40291c;
            if ((-f11) / f13 < f10) {
                f10 = (-f11) / f13;
            }
            MotionLayout.this.M = (f13 * f10) + f11;
            return (((f13 * f10) * f10) / 2.0f) + (f11 * f10) + this.f40290b;
        }
    }

    private class f {

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private static final int f40293v = 16;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float[] f40294a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int[] f40295b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float[] f40296c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Path f40297d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Paint f40298e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Paint f40299f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Paint f40300g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Paint f40301h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Paint f40302i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private float[] f40303j;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        DashPathEffect f40309p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f40310q;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f40313t;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final int f40304k = -21965;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final int f40305l = -2067046;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final int f40306m = -13391360;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final int f40307n = 1996488704;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final int f40308o = 10;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        Rect f40311r = new Rect();

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        boolean f40312s = false;

        f() {
            this.f40313t = 1;
            Paint paint = new Paint();
            this.f40298e = paint;
            paint.setAntiAlias(true);
            this.f40298e.setColor(-21965);
            this.f40298e.setStrokeWidth(2.0f);
            Paint paint2 = this.f40298e;
            Paint.Style style = Paint.Style.STROKE;
            paint2.setStyle(style);
            Paint paint3 = new Paint();
            this.f40299f = paint3;
            paint3.setAntiAlias(true);
            this.f40299f.setColor(-2067046);
            this.f40299f.setStrokeWidth(2.0f);
            this.f40299f.setStyle(style);
            Paint paint4 = new Paint();
            this.f40300g = paint4;
            paint4.setAntiAlias(true);
            this.f40300g.setColor(-13391360);
            this.f40300g.setStrokeWidth(2.0f);
            this.f40300g.setStyle(style);
            Paint paint5 = new Paint();
            this.f40301h = paint5;
            paint5.setAntiAlias(true);
            this.f40301h.setColor(-13391360);
            this.f40301h.setTextSize(MotionLayout.this.getContext().getResources().getDisplayMetrics().density * 12.0f);
            this.f40303j = new float[8];
            Paint paint6 = new Paint();
            this.f40302i = paint6;
            paint6.setAntiAlias(true);
            DashPathEffect dashPathEffect = new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f);
            this.f40309p = dashPathEffect;
            this.f40300g.setPathEffect(dashPathEffect);
            this.f40296c = new float[100];
            this.f40295b = new int[50];
            if (this.f40312s) {
                this.f40298e.setStrokeWidth(8.0f);
                this.f40302i.setStrokeWidth(8.0f);
                this.f40299f.setStrokeWidth(8.0f);
                this.f40313t = 4;
            }
        }

        private void c(Canvas canvas) {
            canvas.drawLines(this.f40294a, this.f40298e);
        }

        private void d(Canvas canvas) {
            boolean z10 = false;
            boolean z11 = false;
            for (int i10 = 0; i10 < this.f40310q; i10++) {
                int i11 = this.f40295b[i10];
                if (i11 == 1) {
                    z10 = true;
                }
                if (i11 == 0) {
                    z11 = true;
                }
            }
            if (z10) {
                g(canvas);
            }
            if (z11) {
                e(canvas);
            }
        }

        private void e(Canvas canvas) {
            float[] fArr = this.f40294a;
            float f10 = fArr[0];
            float f11 = fArr[1];
            float f12 = fArr[fArr.length - 2];
            float f13 = fArr[fArr.length - 1];
            canvas.drawLine(Math.min(f10, f12), Math.max(f11, f13), Math.max(f10, f12), Math.max(f11, f13), this.f40300g);
            canvas.drawLine(Math.min(f10, f12), Math.min(f11, f13), Math.min(f10, f12), Math.max(f11, f13), this.f40300g);
        }

        private void f(Canvas canvas, float f10, float f11) {
            float[] fArr = this.f40294a;
            float f12 = fArr[0];
            float f13 = fArr[1];
            float f14 = fArr[fArr.length - 2];
            float f15 = fArr[fArr.length - 1];
            float fMin = Math.min(f12, f14);
            float fMax = Math.max(f13, f15);
            float fMin2 = f10 - Math.min(f12, f14);
            float fMax2 = Math.max(f13, f15) - f11;
            String str = "" + (((int) (((double) ((fMin2 * 100.0f) / Math.abs(f14 - f12))) + 0.5d)) / 100.0f);
            m(str, this.f40301h);
            canvas.drawText(str, ((fMin2 / 2.0f) - (this.f40311r.width() / 2)) + fMin, f11 - 20.0f, this.f40301h);
            canvas.drawLine(f10, f11, Math.min(f12, f14), f11, this.f40300g);
            String str2 = "" + (((int) (((double) ((fMax2 * 100.0f) / Math.abs(f15 - f13))) + 0.5d)) / 100.0f);
            m(str2, this.f40301h);
            canvas.drawText(str2, f10 + 5.0f, fMax - ((fMax2 / 2.0f) - (this.f40311r.height() / 2)), this.f40301h);
            canvas.drawLine(f10, f11, f10, Math.max(f13, f15), this.f40300g);
        }

        private void g(Canvas canvas) {
            float[] fArr = this.f40294a;
            canvas.drawLine(fArr[0], fArr[1], fArr[fArr.length - 2], fArr[fArr.length - 1], this.f40300g);
        }

        private void h(Canvas canvas, float f10, float f11) {
            float[] fArr = this.f40294a;
            float f12 = fArr[0];
            float f13 = fArr[1];
            float f14 = fArr[fArr.length - 2];
            float f15 = fArr[fArr.length - 1];
            float fHypot = (float) Math.hypot(f12 - f14, f13 - f15);
            float f16 = f14 - f12;
            float f17 = f15 - f13;
            float f18 = (((f11 - f13) * f17) + ((f10 - f12) * f16)) / (fHypot * fHypot);
            float f19 = f12 + (f16 * f18);
            float f20 = (f18 * f17) + f13;
            Path path = new Path();
            path.moveTo(f10, f11);
            path.lineTo(f19, f20);
            float fHypot2 = (float) Math.hypot(f19 - f10, f20 - f11);
            String str = "" + (((int) ((fHypot2 * 100.0f) / fHypot)) / 100.0f);
            m(str, this.f40301h);
            canvas.drawTextOnPath(str, path, (fHypot2 / 2.0f) - (this.f40311r.width() / 2), -20.0f, this.f40301h);
            canvas.drawLine(f10, f11, f19, f20, this.f40300g);
        }

        private void i(Canvas canvas, float f10, float f11, int i10, int i11) {
            String str = "" + (((int) (((double) (((f10 - (i10 / 2)) * 100.0f) / (MotionLayout.this.getWidth() - i10))) + 0.5d)) / 100.0f);
            m(str, this.f40301h);
            canvas.drawText(str, ((f10 / 2.0f) - (this.f40311r.width() / 2)) + 0.0f, f11 - 20.0f, this.f40301h);
            canvas.drawLine(f10, f11, Math.min(0.0f, 1.0f), f11, this.f40300g);
            String str2 = "" + (((int) (((double) (((f11 - (i11 / 2)) * 100.0f) / (MotionLayout.this.getHeight() - i11))) + 0.5d)) / 100.0f);
            m(str2, this.f40301h);
            canvas.drawText(str2, 5.0f + f10, 0.0f - ((f11 / 2.0f) - (this.f40311r.height() / 2)), this.f40301h);
            canvas.drawLine(f10, f11, f10, Math.max(0.0f, 1.0f), this.f40300g);
        }

        private void j(Canvas canvas, o oVar) {
            this.f40297d.reset();
            for (int i10 = 0; i10 <= 50; i10++) {
                oVar.g(i10 / 50, this.f40303j, 0);
                Path path = this.f40297d;
                float[] fArr = this.f40303j;
                path.moveTo(fArr[0], fArr[1]);
                Path path2 = this.f40297d;
                float[] fArr2 = this.f40303j;
                path2.lineTo(fArr2[2], fArr2[3]);
                Path path3 = this.f40297d;
                float[] fArr3 = this.f40303j;
                path3.lineTo(fArr3[4], fArr3[5]);
                Path path4 = this.f40297d;
                float[] fArr4 = this.f40303j;
                path4.lineTo(fArr4[6], fArr4[7]);
                this.f40297d.close();
            }
            this.f40298e.setColor(1140850688);
            canvas.translate(2.0f, 2.0f);
            canvas.drawPath(this.f40297d, this.f40298e);
            canvas.translate(-2.0f, -2.0f);
            this.f40298e.setColor(-65536);
            canvas.drawPath(this.f40297d, this.f40298e);
        }

        private void k(Canvas canvas, int i10, int i11, o oVar) {
            int width;
            int height;
            View view = oVar.f40542b;
            if (view != null) {
                width = view.getWidth();
                height = oVar.f40542b.getHeight();
            } else {
                width = 0;
                height = 0;
            }
            for (int i12 = 1; i12 < i11 - 1; i12++) {
                if (i10 != 4 || this.f40295b[i12 - 1] != 0) {
                    float[] fArr = this.f40296c;
                    int i13 = i12 * 2;
                    float f10 = fArr[i13];
                    float f11 = fArr[i13 + 1];
                    this.f40297d.reset();
                    this.f40297d.moveTo(f10, f11 + 10.0f);
                    this.f40297d.lineTo(f10 + 10.0f, f11);
                    this.f40297d.lineTo(f10, f11 - 10.0f);
                    this.f40297d.lineTo(f10 - 10.0f, f11);
                    this.f40297d.close();
                    int i14 = i12 - 1;
                    oVar.w(i14);
                    if (i10 == 4) {
                        int i15 = this.f40295b[i14];
                        if (i15 == 1) {
                            h(canvas, f10 - 0.0f, f11 - 0.0f);
                        } else if (i15 == 0) {
                            f(canvas, f10 - 0.0f, f11 - 0.0f);
                        } else if (i15 == 2) {
                            i(canvas, f10 - 0.0f, f11 - 0.0f, width, height);
                        }
                        canvas.drawPath(this.f40297d, this.f40302i);
                    }
                    if (i10 == 2) {
                        h(canvas, f10 - 0.0f, f11 - 0.0f);
                    }
                    if (i10 == 3) {
                        f(canvas, f10 - 0.0f, f11 - 0.0f);
                    }
                    if (i10 == 6) {
                        i(canvas, f10 - 0.0f, f11 - 0.0f, width, height);
                    }
                    canvas.drawPath(this.f40297d, this.f40302i);
                }
            }
            float[] fArr2 = this.f40294a;
            if (fArr2.length > 1) {
                canvas.drawCircle(fArr2[0], fArr2[1], 8.0f, this.f40299f);
                float[] fArr3 = this.f40294a;
                canvas.drawCircle(fArr3[fArr3.length - 2], fArr3[fArr3.length - 1], 8.0f, this.f40299f);
            }
        }

        private void l(Canvas canvas, float f10, float f11, float f12, float f13) {
            canvas.drawRect(f10, f11, f12, f13, this.f40300g);
            canvas.drawLine(f10, f11, f12, f13, this.f40300g);
        }

        public void a(Canvas canvas, HashMap<View, o> map, int i10, int i11) {
            if (map == null || map.size() == 0) {
                return;
            }
            canvas.save();
            if (!MotionLayout.this.isInEditMode() && (i11 & 1) == 2) {
                String str = MotionLayout.this.getContext().getResources().getResourceName(MotionLayout.this.f40267p1) + ":" + MotionLayout.this.e1();
                canvas.drawText(str, 10.0f, MotionLayout.this.getHeight() - 30, this.f40301h);
                canvas.drawText(str, 11.0f, MotionLayout.this.getHeight() - 29, this.f40298e);
            }
            for (o oVar : map.values()) {
                int iQ = oVar.q();
                if (i11 > 0 && iQ == 0) {
                    iQ = 1;
                }
                if (iQ != 0) {
                    this.f40310q = oVar.e(this.f40296c, this.f40295b);
                    if (iQ >= 1) {
                        int i12 = i10 / 16;
                        float[] fArr = this.f40294a;
                        if (fArr == null || fArr.length != i12 * 2) {
                            this.f40294a = new float[i12 * 2];
                            this.f40297d = new Path();
                        }
                        float f10 = this.f40313t;
                        canvas.translate(f10, f10);
                        this.f40298e.setColor(1996488704);
                        this.f40302i.setColor(1996488704);
                        this.f40299f.setColor(1996488704);
                        this.f40300g.setColor(1996488704);
                        oVar.f(this.f40294a, i12);
                        b(canvas, iQ, this.f40310q, oVar);
                        this.f40298e.setColor(-21965);
                        this.f40299f.setColor(-2067046);
                        this.f40302i.setColor(-2067046);
                        this.f40300g.setColor(-13391360);
                        float f11 = -this.f40313t;
                        canvas.translate(f11, f11);
                        b(canvas, iQ, this.f40310q, oVar);
                        if (iQ == 5) {
                            j(canvas, oVar);
                        }
                    }
                }
            }
            canvas.restore();
        }

        public void b(Canvas canvas, int i10, int i11, o oVar) {
            if (i10 == 4) {
                d(canvas);
            }
            if (i10 == 2) {
                g(canvas);
            }
            if (i10 == 3) {
                e(canvas);
            }
            c(canvas);
            k(canvas, i10, i11, oVar);
        }

        void m(String str, Paint paint) {
            paint.getTextBounds(str, 0, str.length(), this.f40311r);
        }
    }

    class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        androidx.constraintlayout.core.widgets.f f40315a = new androidx.constraintlayout.core.widgets.f();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        androidx.constraintlayout.core.widgets.f f40316b = new androidx.constraintlayout.core.widgets.f();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        androidx.constraintlayout.widget.e f40317c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        androidx.constraintlayout.widget.e f40318d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f40319e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f40320f;

        g() {
        }

        private void b(int i10, int i11) {
            int iZ = MotionLayout.this.z();
            MotionLayout motionLayout = MotionLayout.this;
            if (motionLayout.f40266p0 == motionLayout.g1()) {
                MotionLayout motionLayout2 = MotionLayout.this;
                androidx.constraintlayout.core.widgets.f fVar = this.f40316b;
                androidx.constraintlayout.widget.e eVar = this.f40318d;
                motionLayout2.N(fVar, iZ, (eVar == null || eVar.f41169e == 0) ? i10 : i11, (eVar == null || eVar.f41169e == 0) ? i11 : i10);
                androidx.constraintlayout.widget.e eVar2 = this.f40317c;
                if (eVar2 != null) {
                    MotionLayout motionLayout3 = MotionLayout.this;
                    androidx.constraintlayout.core.widgets.f fVar2 = this.f40315a;
                    int i12 = eVar2.f41169e;
                    int i13 = i12 == 0 ? i10 : i11;
                    if (i12 == 0) {
                        i10 = i11;
                    }
                    motionLayout3.N(fVar2, iZ, i13, i10);
                    return;
                }
                return;
            }
            androidx.constraintlayout.widget.e eVar3 = this.f40317c;
            if (eVar3 != null) {
                MotionLayout motionLayout4 = MotionLayout.this;
                androidx.constraintlayout.core.widgets.f fVar3 = this.f40315a;
                int i14 = eVar3.f41169e;
                motionLayout4.N(fVar3, iZ, i14 == 0 ? i10 : i11, i14 == 0 ? i11 : i10);
            }
            MotionLayout motionLayout5 = MotionLayout.this;
            androidx.constraintlayout.core.widgets.f fVar4 = this.f40316b;
            androidx.constraintlayout.widget.e eVar4 = this.f40318d;
            int i15 = (eVar4 == null || eVar4.f41169e == 0) ? i10 : i11;
            if (eVar4 == null || eVar4.f41169e == 0) {
                i10 = i11;
            }
            motionLayout5.N(fVar4, iZ, i15, i10);
        }

        @SuppressLint({"LogConditional"})
        private void d(String str, androidx.constraintlayout.core.widgets.f fVar) {
            androidx.camera.core.processing.util.e.a(str, " ").append(androidx.constraintlayout.motion.widget.c.k((View) fVar.w()));
            fVar.toString();
            int size = fVar.m2().size();
            for (int i10 = 0; i10 < size; i10++) {
                androidx.constraintlayout.core.widgets.e eVar = (androidx.constraintlayout.core.widgets.e) fVar.m2().get(i10);
                ob.a((eVar.R.f39965f != null ? "T" : "_").concat(eVar.T.f39965f != null ? "B" : "_")).append(eVar.Q.f39965f != null ? "L" : "_");
                androidx.constraintlayout.core.widgets.d dVar = eVar.S.f39965f;
                View view = (View) eVar.w();
                androidx.constraintlayout.motion.widget.c.k(view);
                if (view instanceof TextView) {
                    Objects.toString(((TextView) view).getText());
                }
                eVar.toString();
            }
        }

        @SuppressLint({"LogConditional"})
        private void e(String str, ConstraintLayout.LayoutParams layoutParams) {
            StringBuilder sbA = ob.a(" ".concat(layoutParams.f40961t != -1 ? "SS" : "__"));
            sbA.append(layoutParams.f40959s != -1 ? "|SE" : "|__");
            StringBuilder sbA2 = ob.a(sbA.toString());
            sbA2.append(layoutParams.f40963u != -1 ? "|ES" : "|__");
            StringBuilder sbA3 = ob.a(sbA2.toString());
            sbA3.append(layoutParams.f40965v != -1 ? "|EE" : "|__");
            StringBuilder sbA4 = ob.a(sbA3.toString());
            sbA4.append(layoutParams.f40931e != -1 ? "|LL" : "|__");
            StringBuilder sbA5 = ob.a(sbA4.toString());
            sbA5.append(layoutParams.f40933f != -1 ? "|LR" : "|__");
            StringBuilder sbA6 = ob.a(sbA5.toString());
            sbA6.append(layoutParams.f40935g != -1 ? "|RL" : "|__");
            StringBuilder sbA7 = ob.a(sbA6.toString());
            sbA7.append(layoutParams.f40937h != -1 ? "|RR" : "|__");
            StringBuilder sbA8 = ob.a(sbA7.toString());
            sbA8.append(layoutParams.f40939i != -1 ? "|TT" : "|__");
            StringBuilder sbA9 = ob.a(sbA8.toString());
            sbA9.append(layoutParams.f40941j != -1 ? "|TB" : "|__");
            StringBuilder sbA10 = ob.a(sbA9.toString());
            sbA10.append(layoutParams.f40943k != -1 ? "|BT" : "|__");
            ob.a(sbA10.toString()).append(layoutParams.f40945l != -1 ? "|BB" : "|__");
        }

        @SuppressLint({"LogConditional"})
        private void f(String str, androidx.constraintlayout.core.widgets.e eVar) {
            String strConcat;
            String strConcat2;
            String strConcat3;
            StringBuilder sb2 = new StringBuilder(" ");
            androidx.constraintlayout.core.widgets.d dVar = eVar.R.f39965f;
            String strConcat4 = "__";
            if (dVar != null) {
                strConcat = "T".concat(dVar.f39964e == d.a.TOP ? "T" : "B");
            } else {
                strConcat = "__";
            }
            sb2.append(strConcat);
            StringBuilder sbA = ob.a(sb2.toString());
            androidx.constraintlayout.core.widgets.d dVar2 = eVar.T.f39965f;
            if (dVar2 != null) {
                strConcat2 = "B".concat(dVar2.f39964e != d.a.TOP ? "B" : "T");
            } else {
                strConcat2 = "__";
            }
            sbA.append(strConcat2);
            StringBuilder sbA2 = ob.a(sbA.toString());
            androidx.constraintlayout.core.widgets.d dVar3 = eVar.Q.f39965f;
            if (dVar3 != null) {
                strConcat3 = "L".concat(dVar3.f39964e == d.a.LEFT ? "L" : "R");
            } else {
                strConcat3 = "__";
            }
            sbA2.append(strConcat3);
            StringBuilder sbA3 = ob.a(sbA2.toString());
            androidx.constraintlayout.core.widgets.d dVar4 = eVar.S.f39965f;
            if (dVar4 != null) {
                strConcat4 = "R".concat(dVar4.f39964e != d.a.LEFT ? "R" : "L");
            }
            sbA3.append(strConcat4);
            eVar.toString();
        }

        /* JADX WARN: Multi-variable type inference failed */
        private void m(androidx.constraintlayout.core.widgets.f fVar, androidx.constraintlayout.widget.e eVar) {
            SparseArray<androidx.constraintlayout.core.widgets.e> sparseArray = new SparseArray<>();
            Constraints.LayoutParams layoutParams = new Constraints.LayoutParams(-2, -2);
            sparseArray.clear();
            int i10 = 0;
            sparseArray.put(0, fVar);
            sparseArray.put(MotionLayout.this.getId(), fVar);
            if (eVar != null && eVar.f41169e != 0) {
                MotionLayout motionLayout = MotionLayout.this;
                motionLayout.N(this.f40316b, motionLayout.z(), View.MeasureSpec.makeMeasureSpec(MotionLayout.this.getHeight(), 1073741824), View.MeasureSpec.makeMeasureSpec(MotionLayout.this.getWidth(), 1073741824));
            }
            ArrayList arrayListM2 = fVar.m2();
            int size = arrayListM2.size();
            int i11 = 0;
            while (i11 < size) {
                Object obj = arrayListM2.get(i11);
                i11++;
                androidx.constraintlayout.core.widgets.e eVar2 = (androidx.constraintlayout.core.widgets.e) obj;
                eVar2.g1(true);
                sparseArray.put(((View) eVar2.w()).getId(), eVar2);
            }
            ArrayList arrayListM22 = fVar.m2();
            int size2 = arrayListM22.size();
            int i12 = 0;
            while (i12 < size2) {
                int i13 = i12 + 1;
                androidx.constraintlayout.core.widgets.e eVar3 = (androidx.constraintlayout.core.widgets.e) arrayListM22.get(i12);
                View view = (View) eVar3.w();
                eVar.u(view.getId(), layoutParams);
                eVar3.d2(eVar.v0(view.getId()));
                eVar3.z1(eVar.n0(view.getId()));
                if (view instanceof ConstraintHelper) {
                    eVar.s((ConstraintHelper) view, eVar3, layoutParams, sparseArray);
                    if (view instanceof Barrier) {
                        ((Barrier) view).Q();
                    }
                }
                layoutParams.resolveLayoutDirection(MotionLayout.this.getLayoutDirection());
                MotionLayout.this.j(false, view, eVar3, layoutParams, sparseArray);
                if (eVar.u0(view.getId()) == 1) {
                    eVar3.c2(view.getVisibility());
                } else {
                    eVar3.c2(eVar.t0(view.getId()));
                }
                i12 = i13;
            }
            ArrayList arrayListM23 = fVar.m2();
            int size3 = arrayListM23.size();
            while (i10 < size3) {
                Object obj2 = arrayListM23.get(i10);
                i10++;
                androidx.constraintlayout.core.widgets.e eVar4 = (androidx.constraintlayout.core.widgets.e) obj2;
                if (eVar4 instanceof androidx.constraintlayout.core.widgets.n) {
                    ConstraintHelper constraintHelper = (ConstraintHelper) eVar4.w();
                    androidx.constraintlayout.core.widgets.i iVar = (androidx.constraintlayout.core.widgets.i) eVar4;
                    constraintHelper.O(fVar, iVar, sparseArray);
                    ((androidx.constraintlayout.core.widgets.n) iVar).o2();
                }
            }
        }

        public void a() {
            int childCount = MotionLayout.this.getChildCount();
            MotionLayout.this.f40278x2.clear();
            SparseArray sparseArray = new SparseArray();
            int[] iArr = new int[childCount];
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = MotionLayout.this.getChildAt(i10);
                o oVar = new o(childAt);
                int id2 = childAt.getId();
                iArr[i10] = id2;
                sparseArray.put(id2, oVar);
                MotionLayout.this.f40278x2.put(childAt, oVar);
            }
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt2 = MotionLayout.this.getChildAt(i11);
                o oVar2 = MotionLayout.this.f40278x2.get(childAt2);
                if (oVar2 != null) {
                    if (this.f40317c != null) {
                        androidx.constraintlayout.core.widgets.e eVarG = g(this.f40315a, childAt2);
                        if (eVarG != null) {
                            oVar2.W(MotionLayout.this.V1(eVarG), this.f40317c, MotionLayout.this.getWidth(), MotionLayout.this.getHeight());
                        } else if (MotionLayout.this.K2 != 0) {
                            androidx.constraintlayout.motion.widget.c.g();
                            androidx.constraintlayout.motion.widget.c.k(childAt2);
                            childAt2.getClass();
                        }
                    } else if (MotionLayout.this.f40283z3) {
                        androidx.constraintlayout.motion.utils.e eVar = MotionLayout.this.B3.get(childAt2);
                        MotionLayout motionLayout = MotionLayout.this;
                        oVar2.X(eVar, childAt2, motionLayout.A3, motionLayout.C3, MotionLayout.this.D3);
                    }
                    if (this.f40318d != null) {
                        androidx.constraintlayout.core.widgets.e eVarG2 = g(this.f40316b, childAt2);
                        if (eVarG2 != null) {
                            oVar2.T(MotionLayout.this.V1(eVarG2), this.f40318d, MotionLayout.this.getWidth(), MotionLayout.this.getHeight());
                        } else if (MotionLayout.this.K2 != 0) {
                            androidx.constraintlayout.motion.widget.c.g();
                            androidx.constraintlayout.motion.widget.c.k(childAt2);
                            childAt2.getClass();
                        }
                    }
                }
            }
            for (int i12 = 0; i12 < childCount; i12++) {
                o oVar3 = (o) sparseArray.get(iArr[i12]);
                int iK = oVar3.k();
                if (iK != -1) {
                    oVar3.b0((o) sparseArray.get(iK));
                }
            }
        }

        void c(androidx.constraintlayout.core.widgets.f fVar, androidx.constraintlayout.core.widgets.f fVar2) {
            ArrayList arrayListM2 = fVar.m2();
            HashMap map = new HashMap();
            map.put(fVar, fVar2);
            fVar2.m2().clear();
            fVar2.n(fVar, map);
            int size = arrayListM2.size();
            int i10 = 0;
            int i11 = 0;
            while (i11 < size) {
                Object obj = arrayListM2.get(i11);
                i11++;
                androidx.constraintlayout.core.widgets.e eVar = (androidx.constraintlayout.core.widgets.e) obj;
                androidx.constraintlayout.core.widgets.e aVar = eVar instanceof androidx.constraintlayout.core.widgets.a ? new androidx.constraintlayout.core.widgets.a() : eVar instanceof androidx.constraintlayout.core.widgets.h ? new androidx.constraintlayout.core.widgets.h() : eVar instanceof androidx.constraintlayout.core.widgets.g ? new androidx.constraintlayout.core.widgets.g() : eVar instanceof androidx.constraintlayout.core.widgets.l ? new androidx.constraintlayout.core.widgets.l() : eVar instanceof androidx.constraintlayout.core.widgets.i ? new androidx.constraintlayout.core.widgets.j() : new androidx.constraintlayout.core.widgets.e();
                fVar2.a(aVar);
                map.put(eVar, aVar);
            }
            int size2 = arrayListM2.size();
            while (i10 < size2) {
                Object obj2 = arrayListM2.get(i10);
                i10++;
                androidx.constraintlayout.core.widgets.e eVar2 = (androidx.constraintlayout.core.widgets.e) obj2;
                ((androidx.constraintlayout.core.widgets.e) map.get(eVar2)).n(eVar2, map);
            }
        }

        androidx.constraintlayout.core.widgets.e g(androidx.constraintlayout.core.widgets.f fVar, View view) {
            if (fVar.w() == view) {
                return fVar;
            }
            ArrayList arrayListM2 = fVar.m2();
            int size = arrayListM2.size();
            for (int i10 = 0; i10 < size; i10++) {
                androidx.constraintlayout.core.widgets.e eVar = (androidx.constraintlayout.core.widgets.e) arrayListM2.get(i10);
                if (eVar.w() == view) {
                    return eVar;
                }
            }
            return null;
        }

        void h(androidx.constraintlayout.core.widgets.f fVar, androidx.constraintlayout.widget.e eVar, androidx.constraintlayout.widget.e eVar2) {
            this.f40317c = eVar;
            this.f40318d = eVar2;
            this.f40315a = new androidx.constraintlayout.core.widgets.f();
            this.f40316b = new androidx.constraintlayout.core.widgets.f();
            this.f40315a.V2(((ConstraintLayout) MotionLayout.this).f40897c.H2());
            this.f40316b.V2(((ConstraintLayout) MotionLayout.this).f40897c.H2());
            this.f40315a.q2();
            this.f40316b.q2();
            c(((ConstraintLayout) MotionLayout.this).f40897c, this.f40315a);
            c(((ConstraintLayout) MotionLayout.this).f40897c, this.f40316b);
            if (MotionLayout.this.B2 > 0.5d) {
                if (eVar != null) {
                    m(this.f40315a, eVar);
                }
                m(this.f40316b, eVar2);
            } else {
                m(this.f40316b, eVar2);
                if (eVar != null) {
                    m(this.f40315a, eVar);
                }
            }
            this.f40315a.Z2(MotionLayout.this.H());
            this.f40315a.b3();
            this.f40316b.Z2(MotionLayout.this.H());
            this.f40316b.b3();
            ViewGroup.LayoutParams layoutParams = MotionLayout.this.getLayoutParams();
            if (layoutParams != null) {
                if (layoutParams.width == -2) {
                    androidx.constraintlayout.core.widgets.f fVar2 = this.f40315a;
                    e.b bVar = e.b.WRAP_CONTENT;
                    fVar2.E1(bVar);
                    this.f40316b.E1(bVar);
                }
                if (layoutParams.height == -2) {
                    androidx.constraintlayout.core.widgets.f fVar3 = this.f40315a;
                    e.b bVar2 = e.b.WRAP_CONTENT;
                    fVar3.Z1(bVar2);
                    this.f40316b.Z1(bVar2);
                }
            }
        }

        public boolean i(int i10, int i11) {
            return (i10 == this.f40319e && i11 == this.f40320f) ? false : true;
        }

        public void j(int i10, int i11) {
            int mode = View.MeasureSpec.getMode(i10);
            int mode2 = View.MeasureSpec.getMode(i11);
            MotionLayout motionLayout = MotionLayout.this;
            motionLayout.f40270q3 = mode;
            motionLayout.f40271r3 = mode2;
            b(i10, i11);
            if (!(MotionLayout.this.getParent() instanceof MotionLayout) || mode != 1073741824 || mode2 != 1073741824) {
                b(i10, i11);
                MotionLayout.this.f40263m3 = this.f40315a.m0();
                MotionLayout.this.f40264n3 = this.f40315a.D();
                MotionLayout.this.f40265o3 = this.f40316b.m0();
                MotionLayout.this.f40269p3 = this.f40316b.D();
                MotionLayout motionLayout2 = MotionLayout.this;
                motionLayout2.f40262l3 = (motionLayout2.f40263m3 == motionLayout2.f40265o3 && motionLayout2.f40264n3 == motionLayout2.f40269p3) ? false : true;
            }
            MotionLayout motionLayout3 = MotionLayout.this;
            int i12 = motionLayout3.f40263m3;
            int i13 = motionLayout3.f40264n3;
            int i14 = motionLayout3.f40270q3;
            if (i14 == Integer.MIN_VALUE || i14 == 0) {
                i12 = (int) ((motionLayout3.f40272s3 * (motionLayout3.f40265o3 - i12)) + i12);
            }
            int i15 = i12;
            int i16 = motionLayout3.f40271r3;
            if (i16 == Integer.MIN_VALUE || i16 == 0) {
                i13 = (int) ((motionLayout3.f40272s3 * (motionLayout3.f40269p3 - i13)) + i13);
            }
            MotionLayout.this.M(i10, i11, i15, i13, this.f40315a.Q2() || this.f40316b.Q2(), this.f40315a.O2() || this.f40316b.O2());
        }

        public void k() {
            j(MotionLayout.this.Q1, MotionLayout.this.f40268p2);
            MotionLayout.this.U1();
        }

        public void l(int i10, int i11) {
            this.f40319e = i10;
            this.f40320f = i11;
        }
    }

    protected interface h {
        void a();

        float b(int i10);

        void c(MotionEvent motionEvent);

        void clear();

        float d();

        void e(int i10, float f10);

        void f(int i10);

        float g();

        float h(int i10);
    }

    private static class i implements h {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static i f40322b = new i();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        VelocityTracker f40323a;

        private i() {
        }

        public static i i() {
            f40322b.f40323a = VelocityTracker.obtain();
            return f40322b;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.h
        public void a() {
            VelocityTracker velocityTracker = this.f40323a;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f40323a = null;
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.h
        public float b(int i10) {
            if (this.f40323a != null) {
                return b(i10);
            }
            return 0.0f;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.h
        public void c(MotionEvent motionEvent) {
            VelocityTracker velocityTracker = this.f40323a;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.h
        public void clear() {
            VelocityTracker velocityTracker = this.f40323a;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.h
        public float d() {
            VelocityTracker velocityTracker = this.f40323a;
            if (velocityTracker != null) {
                return velocityTracker.getYVelocity();
            }
            return 0.0f;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.h
        public void e(int i10, float f10) {
            VelocityTracker velocityTracker = this.f40323a;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(i10, f10);
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.h
        public void f(int i10) {
            VelocityTracker velocityTracker = this.f40323a;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(i10);
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.h
        public float g() {
            VelocityTracker velocityTracker = this.f40323a;
            if (velocityTracker != null) {
                return velocityTracker.getXVelocity();
            }
            return 0.0f;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.h
        public float h(int i10) {
            VelocityTracker velocityTracker = this.f40323a;
            if (velocityTracker != null) {
                return velocityTracker.getXVelocity(i10);
            }
            return 0.0f;
        }
    }

    class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f40324a = Float.NaN;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f40325b = Float.NaN;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f40326c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f40327d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final String f40328e = "motion.progress";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final String f40329f = "motion.velocity";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final String f40330g = "motion.StartState";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final String f40331h = "motion.EndState";

        j() {
        }

        void a() {
            int i10 = this.f40326c;
            if (i10 != -1 || this.f40327d != -1) {
                if (i10 == -1) {
                    MotionLayout.this.c2(this.f40327d);
                } else {
                    int i11 = this.f40327d;
                    if (i11 == -1) {
                        MotionLayout.this.Y(i10, -1, -1);
                    } else {
                        MotionLayout.this.P1(i10, i11);
                    }
                }
                MotionLayout.this.N1(l.SETUP);
            }
            if (Float.isNaN(this.f40325b)) {
                if (Float.isNaN(this.f40324a)) {
                    return;
                }
                MotionLayout.this.J1(this.f40324a);
            } else {
                MotionLayout.this.K1(this.f40324a, this.f40325b);
                this.f40324a = Float.NaN;
                this.f40325b = Float.NaN;
                this.f40326c = -1;
                this.f40327d = -1;
            }
        }

        public Bundle b() {
            Bundle bundle = new Bundle();
            bundle.putFloat("motion.progress", this.f40324a);
            bundle.putFloat("motion.velocity", this.f40325b);
            bundle.putInt("motion.StartState", this.f40326c);
            bundle.putInt("motion.EndState", this.f40327d);
            return bundle;
        }

        public void c() {
            this.f40327d = MotionLayout.this.f40267p1;
            this.f40326c = MotionLayout.this.Q;
            this.f40325b = MotionLayout.this.l1();
            this.f40324a = MotionLayout.this.e1();
        }

        public void d(int i10) {
            this.f40327d = i10;
        }

        public void e(float f10) {
            this.f40324a = f10;
        }

        public void f(int i10) {
            this.f40326c = i10;
        }

        public void g(Bundle bundle) {
            this.f40324a = bundle.getFloat("motion.progress");
            this.f40325b = bundle.getFloat("motion.velocity");
            this.f40326c = bundle.getInt("motion.StartState");
            this.f40327d = bundle.getInt("motion.EndState");
        }

        public void h(float f10) {
            this.f40325b = f10;
        }
    }

    public interface k {
        void h(MotionLayout motionLayout, int i10, int i11, float f10);

        void k(MotionLayout motionLayout, int i10);

        void l(MotionLayout motionLayout, int i10, int i11);

        void m(MotionLayout motionLayout, int i10, boolean z10, float f10);
    }

    enum l {
        UNDEFINED,
        SETUP,
        MOVING,
        FINISHED
    }

    public MotionLayout(@o0 Context context) {
        super(context);
        this.L = null;
        this.M = 0.0f;
        this.Q = -1;
        this.f40266p0 = -1;
        this.f40267p1 = -1;
        this.Q1 = 0;
        this.f40268p2 = 0;
        this.f40276w2 = true;
        this.f40278x2 = new HashMap<>();
        this.f40280y2 = 0L;
        this.f40282z2 = 1.0f;
        this.A2 = 0.0f;
        this.B2 = 0.0f;
        this.D2 = 0.0f;
        this.F2 = false;
        this.G2 = false;
        this.K2 = 0;
        this.M2 = false;
        this.N2 = new androidx.constraintlayout.motion.utils.b();
        this.O2 = new e();
        this.Q2 = true;
        this.V2 = false;
        this.f40251a3 = false;
        this.f40252b3 = null;
        this.f40253c3 = null;
        this.f40254d3 = null;
        this.f40255e3 = null;
        this.f40256f3 = 0;
        this.f40257g3 = -1L;
        this.f40258h3 = 0.0f;
        this.f40259i3 = 0;
        this.f40260j3 = 0.0f;
        this.f40261k3 = false;
        this.f40262l3 = false;
        this.f40273t3 = new androidx.constraintlayout.core.motion.utils.g();
        this.f40274u3 = false;
        this.f40277w3 = null;
        this.f40279x3 = null;
        this.f40281y3 = 0;
        this.f40283z3 = false;
        this.A3 = 0;
        this.B3 = new HashMap<>();
        this.F3 = new Rect();
        this.G3 = false;
        this.H3 = l.UNDEFINED;
        this.I3 = new g();
        this.J3 = false;
        this.K3 = new RectF();
        this.L3 = null;
        this.M3 = null;
        this.N3 = new ArrayList<>();
        o1(null);
    }

    private boolean C0(View view, MotionEvent motionEvent, float f10, float f11) {
        Matrix matrix = view.getMatrix();
        if (matrix.isIdentity()) {
            motionEvent.offsetLocation(f10, f11);
            boolean zOnTouchEvent = view.onTouchEvent(motionEvent);
            motionEvent.offsetLocation(-f10, -f11);
            return zOnTouchEvent;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(f10, f11);
        if (this.M3 == null) {
            this.M3 = new Matrix();
        }
        matrix.invert(this.M3);
        motionEventObtain.transform(this.M3);
        boolean zOnTouchEvent2 = view.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
        return zOnTouchEvent2;
    }

    private void D0() {
        s sVar = this.H;
        if (sVar == null) {
            return;
        }
        int iO = sVar.O();
        s sVar2 = this.H;
        E0(iO, sVar2.o(sVar2.O()));
        SparseIntArray sparseIntArray = new SparseIntArray();
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        ArrayList<s.b> arrayListS = this.H.s();
        int size = arrayListS.size();
        int i10 = 0;
        while (i10 < size) {
            s.b bVar = arrayListS.get(i10);
            i10++;
            s.b bVar2 = bVar;
            s.b bVar3 = this.H.f40602c;
            bVar2.getClass();
            int I = bVar2.I();
            int iB = bVar2.B();
            androidx.constraintlayout.motion.widget.c.i(getContext(), I);
            androidx.constraintlayout.motion.widget.c.i(getContext(), iB);
            sparseIntArray.get(I);
            sparseIntArray2.get(iB);
            sparseIntArray.put(I, iB);
            sparseIntArray2.put(iB, I);
            this.H.o(I);
            this.H.o(iB);
        }
    }

    private void E0(int i10, androidx.constraintlayout.widget.e eVar) {
        androidx.constraintlayout.motion.widget.c.i(getContext(), i10);
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (eVar.k0(childAt.getId()) == null) {
                androidx.constraintlayout.motion.widget.c.k(childAt);
            }
        }
        int[] iArrO0 = eVar.o0();
        for (int i12 = 0; i12 < iArrO0.length; i12++) {
            int i13 = iArrO0[i12];
            androidx.constraintlayout.motion.widget.c.i(getContext(), i13);
            findViewById(iArrO0[i12]);
            eVar.n0(i13);
            eVar.v0(i13);
        }
    }

    private void F0(s.b bVar) {
        bVar.getClass();
    }

    private void H0() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            o oVar = this.f40278x2.get(childAt);
            if (oVar != null) {
                oVar.V(childAt);
            }
        }
    }

    @SuppressLint({"LogConditional"})
    private void I0() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            androidx.constraintlayout.motion.widget.c.g();
            androidx.constraintlayout.motion.widget.c.k(this);
            androidx.constraintlayout.motion.widget.c.i(getContext(), this.f40266p0);
            androidx.constraintlayout.motion.widget.c.k(childAt);
            childAt.getLeft();
            childAt.getTop();
        }
    }

    private void O0() {
        boolean z10;
        float fSignum = Math.signum(this.D2 - this.B2);
        long jD1 = d1();
        Interpolator interpolator = this.I;
        float interpolation = this.B2 + (!(interpolator instanceof androidx.constraintlayout.motion.utils.b) ? (((jD1 - this.C2) * fSignum) * 1.0E-9f) / this.f40282z2 : 0.0f);
        if (this.E2) {
            interpolation = this.D2;
        }
        if ((fSignum <= 0.0f || interpolation < this.D2) && (fSignum > 0.0f || interpolation > this.D2)) {
            z10 = false;
        } else {
            interpolation = this.D2;
            z10 = true;
        }
        if (interpolator != null && !z10) {
            interpolation = this.M2 ? interpolator.getInterpolation((jD1 - this.f40280y2) * 1.0E-9f) : interpolator.getInterpolation(interpolation);
        }
        if ((fSignum > 0.0f && interpolation >= this.D2) || (fSignum <= 0.0f && interpolation <= this.D2)) {
            interpolation = this.D2;
        }
        this.f40272s3 = interpolation;
        int childCount = getChildCount();
        long jD12 = d1();
        Interpolator interpolator2 = this.L;
        if (interpolator2 != null) {
            interpolation = interpolator2.getInterpolation(interpolation);
        }
        float f10 = interpolation;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            o oVar = this.f40278x2.get(childAt);
            if (oVar != null) {
                oVar.L(childAt, f10, jD12, this.f40273t3);
            }
        }
        if (this.f40262l3) {
            requestLayout();
        }
    }

    private void P0() {
        CopyOnWriteArrayList<k> copyOnWriteArrayList;
        if ((this.H2 == null && ((copyOnWriteArrayList = this.f40255e3) == null || copyOnWriteArrayList.isEmpty())) || this.f40260j3 == this.A2) {
            return;
        }
        if (this.f40259i3 != -1) {
            R0();
            this.f40261k3 = true;
        }
        this.f40259i3 = -1;
        float f10 = this.A2;
        this.f40260j3 = f10;
        k kVar = this.H2;
        if (kVar != null) {
            kVar.h(this, this.Q, this.f40267p1, f10);
        }
        CopyOnWriteArrayList<k> copyOnWriteArrayList2 = this.f40255e3;
        if (copyOnWriteArrayList2 != null) {
            Iterator<k> it = copyOnWriteArrayList2.iterator();
            while (it.hasNext()) {
                it.next().h(this, this.Q, this.f40267p1, this.A2);
            }
        }
        this.f40261k3 = true;
    }

    private void R0() {
        CopyOnWriteArrayList<k> copyOnWriteArrayList = this.f40255e3;
        if (copyOnWriteArrayList != null) {
            Iterator<k> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                it.next().getClass();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U1() {
        int childCount = getChildCount();
        this.I3.a();
        this.F2 = true;
        SparseArray sparseArray = new SparseArray();
        int i10 = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            sparseArray.put(childAt.getId(), this.f40278x2.get(childAt));
        }
        int width = getWidth();
        int height = getHeight();
        int iM = this.H.m();
        if (iM != -1) {
            for (int i12 = 0; i12 < childCount; i12++) {
                o oVar = this.f40278x2.get(getChildAt(i12));
                if (oVar != null) {
                    oVar.U(iM);
                }
            }
        }
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        int[] iArr = new int[this.f40278x2.size()];
        int i13 = 0;
        for (int i14 = 0; i14 < childCount; i14++) {
            o oVar2 = this.f40278x2.get(getChildAt(i14));
            if (oVar2.k() != -1) {
                sparseBooleanArray.put(oVar2.k(), true);
                iArr[i13] = oVar2.k();
                i13++;
            }
        }
        if (this.f40254d3 != null) {
            for (int i15 = 0; i15 < i13; i15++) {
                o oVar3 = this.f40278x2.get(findViewById(iArr[i15]));
                if (oVar3 != null) {
                    this.H.z(oVar3);
                }
            }
            ArrayList<MotionHelper> arrayList = this.f40254d3;
            int size = arrayList.size();
            int i16 = 0;
            while (i16 < size) {
                MotionHelper motionHelper = arrayList.get(i16);
                i16++;
                motionHelper.b(this, this.f40278x2);
            }
            for (int i17 = 0; i17 < i13; i17++) {
                o oVar4 = this.f40278x2.get(findViewById(iArr[i17]));
                if (oVar4 != null) {
                    oVar4.a0(width, height, this.f40282z2, d1());
                }
            }
        } else {
            for (int i18 = 0; i18 < i13; i18++) {
                o oVar5 = this.f40278x2.get(findViewById(iArr[i18]));
                if (oVar5 != null) {
                    this.H.z(oVar5);
                    oVar5.a0(width, height, this.f40282z2, d1());
                }
            }
        }
        for (int i19 = 0; i19 < childCount; i19++) {
            View childAt2 = getChildAt(i19);
            o oVar6 = this.f40278x2.get(childAt2);
            if (!sparseBooleanArray.get(childAt2.getId()) && oVar6 != null) {
                this.H.z(oVar6);
                oVar6.a0(width, height, this.f40282z2, d1());
            }
        }
        float fN = this.H.N();
        if (fN != 0.0f) {
            boolean z10 = ((double) fN) < 0.0d;
            float fAbs = Math.abs(fN);
            float fMax = -3.4028235E38f;
            float fMin = Float.MAX_VALUE;
            float fMax2 = -3.4028235E38f;
            float fMin2 = Float.MAX_VALUE;
            for (int i20 = 0; i20 < childCount; i20++) {
                o oVar7 = this.f40278x2.get(getChildAt(i20));
                if (!Float.isNaN(oVar7.f40553m)) {
                    for (int i21 = 0; i21 < childCount; i21++) {
                        o oVar8 = this.f40278x2.get(getChildAt(i21));
                        if (!Float.isNaN(oVar8.f40553m)) {
                            fMin = Math.min(fMin, oVar8.f40553m);
                            fMax = Math.max(fMax, oVar8.f40553m);
                        }
                    }
                    while (i10 < childCount) {
                        o oVar9 = this.f40278x2.get(getChildAt(i10));
                        if (!Float.isNaN(oVar9.f40553m)) {
                            oVar9.f40555o = 1.0f / (1.0f - fAbs);
                            if (z10) {
                                oVar9.f40554n = fAbs - (((fMax - oVar9.f40553m) / (fMax - fMin)) * fAbs);
                            } else {
                                oVar9.f40554n = fAbs - (((oVar9.f40553m - fMin) * fAbs) / (fMax - fMin));
                            }
                        }
                        i10++;
                    }
                    return;
                }
                float fT = oVar7.t();
                float fU = oVar7.u();
                float f10 = z10 ? fU - fT : fU + fT;
                fMin2 = Math.min(fMin2, f10);
                fMax2 = Math.max(fMax2, f10);
            }
            while (i10 < childCount) {
                o oVar10 = this.f40278x2.get(getChildAt(i10));
                float fT2 = oVar10.t();
                float fU2 = oVar10.u();
                float f11 = z10 ? fU2 - fT2 : fU2 + fT2;
                oVar10.f40555o = 1.0f / (1.0f - fAbs);
                oVar10.f40554n = fAbs - (((f11 - fMin2) * fAbs) / (fMax2 - fMin2));
                i10++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect V1(androidx.constraintlayout.core.widgets.e eVar) {
        this.F3.top = eVar.p0();
        this.F3.left = eVar.o0();
        Rect rect = this.F3;
        int iM0 = eVar.m0();
        Rect rect2 = this.F3;
        rect.right = iM0 + rect2.left;
        int iD = eVar.D();
        Rect rect3 = this.F3;
        rect2.bottom = iD + rect3.top;
        return rect3;
    }

    private static boolean k2(float f10, float f11, float f12) {
        if (f10 > 0.0f) {
            float f13 = f10 / f12;
            return ((f10 * f13) - (((f12 * f13) * f13) / 2.0f)) + f11 > 1.0f;
        }
        float f14 = (-f10) / f12;
        return ((((f12 * f14) * f14) / 2.0f) + (f10 * f14)) + f11 < 0.0f;
    }

    private boolean n1(float f10, float f11, View view, MotionEvent motionEvent) {
        boolean z10;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                if (n1((r3.getLeft() + f10) - view.getScrollX(), (r3.getTop() + f11) - view.getScrollY(), viewGroup.getChildAt(childCount), motionEvent)) {
                    z10 = true;
                    break;
                }
            }
            z10 = false;
        } else {
            z10 = false;
        }
        if (!z10) {
            this.K3.set(f10, f11, (view.getRight() + f10) - view.getLeft(), (view.getBottom() + f11) - view.getTop());
            if ((motionEvent.getAction() != 0 || this.K3.contains(motionEvent.getX(), motionEvent.getY())) && C0(view, motionEvent, -f10, -f11)) {
                return true;
            }
        }
        return z10;
    }

    private void o1(AttributeSet attributeSet) {
        s sVar;
        Y3 = isInEditMode();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h.c.Gd);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            boolean z10 = true;
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == h.c.Jd) {
                    this.H = new s(getContext(), this, typedArrayObtainStyledAttributes.getResourceId(index, -1));
                } else if (index == h.c.Id) {
                    this.f40266p0 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                } else if (index == h.c.Ld) {
                    this.D2 = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
                    this.F2 = true;
                } else if (index == h.c.Hd) {
                    z10 = typedArrayObtainStyledAttributes.getBoolean(index, z10);
                } else if (index == h.c.Md) {
                    if (this.K2 == 0) {
                        this.K2 = typedArrayObtainStyledAttributes.getBoolean(index, false) ? 2 : 0;
                    }
                } else if (index == h.c.Kd) {
                    this.K2 = typedArrayObtainStyledAttributes.getInt(index, 0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            if (!z10) {
                this.H = null;
            }
        }
        if (this.K2 != 0) {
            D0();
        }
        if (this.f40266p0 != -1 || (sVar = this.H) == null) {
            return;
        }
        this.f40266p0 = sVar.O();
        this.Q = this.H.O();
        this.f40267p1 = this.H.u();
    }

    private void x1() {
        CopyOnWriteArrayList<k> copyOnWriteArrayList;
        if (this.H2 == null && ((copyOnWriteArrayList = this.f40255e3) == null || copyOnWriteArrayList.isEmpty())) {
            return;
        }
        int i10 = 0;
        this.f40261k3 = false;
        ArrayList<Integer> arrayList = this.N3;
        int size = arrayList.size();
        while (i10 < size) {
            Integer num = arrayList.get(i10);
            i10++;
            Integer num2 = num;
            k kVar = this.H2;
            if (kVar != null) {
                kVar.k(this, num2.intValue());
            }
            CopyOnWriteArrayList<k> copyOnWriteArrayList2 = this.f40255e3;
            if (copyOnWriteArrayList2 != null) {
                Iterator<k> it = copyOnWriteArrayList2.iterator();
                while (it.hasNext()) {
                    it.next().k(this, num2.intValue());
                }
            }
        }
        this.N3.clear();
    }

    void A0(float f10) {
        if (this.H == null) {
            return;
        }
        float f11 = this.B2;
        float f12 = this.A2;
        if (f11 != f12 && this.E2) {
            this.B2 = f12;
        }
        float f13 = this.B2;
        if (f13 == f10) {
            return;
        }
        this.M2 = false;
        this.D2 = f10;
        this.f40282z2 = r0.t() / 1000.0f;
        J1(this.D2);
        this.I = null;
        this.L = this.H.x();
        this.E2 = false;
        this.f40280y2 = d1();
        this.F2 = true;
        this.A2 = f13;
        this.B2 = f13;
        invalidate();
    }

    public boolean A1(k kVar) {
        CopyOnWriteArrayList<k> copyOnWriteArrayList = this.f40255e3;
        if (copyOnWriteArrayList == null) {
            return false;
        }
        return copyOnWriteArrayList.remove(kVar);
    }

    public boolean B0(int i10, o oVar) {
        s sVar = this.H;
        if (sVar != null) {
            return sVar.h(i10, oVar);
        }
        return false;
    }

    public void B1(int i10, int i11) {
        this.f40283z3 = true;
        this.C3 = getWidth();
        this.D3 = getHeight();
        int rotation = getDisplay().getRotation();
        this.A3 = (rotation + 1) % 4 <= (this.E3 + 1) % 4 ? 2 : 1;
        this.E3 = rotation;
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            androidx.constraintlayout.motion.utils.e eVar = this.B3.get(childAt);
            if (eVar == null) {
                eVar = new androidx.constraintlayout.motion.utils.e();
                this.B3.put(childAt, eVar);
            }
            eVar.a(childAt);
        }
        this.Q = -1;
        this.f40267p1 = i10;
        this.H.o0(-1, i10);
        this.I3.h(this.f40897c, null, this.H.o(this.f40267p1));
        this.A2 = 0.0f;
        this.B2 = 0.0f;
        invalidate();
        Z1(new b());
        if (i11 > 0) {
            this.f40282z2 = i11 / 1000.0f;
        }
    }

    public void C1(int i10) {
        if (X0() == -1) {
            c2(i10);
            return;
        }
        int[] iArr = this.f40279x3;
        if (iArr == null) {
            this.f40279x3 = new int[4];
        } else if (iArr.length <= this.f40281y3) {
            this.f40279x3 = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f40279x3;
        int i11 = this.f40281y3;
        this.f40281y3 = i11 + 1;
        iArr2[i11] = i10;
    }

    public void D1(int i10) {
        this.K2 = i10;
        invalidate();
    }

    public void E1(boolean z10) {
        this.G3 = z10;
    }

    public void F1(boolean z10) {
        this.f40276w2 = z10;
    }

    public androidx.constraintlayout.widget.e G0(int i10) {
        s sVar = this.H;
        if (sVar == null) {
            return null;
        }
        androidx.constraintlayout.widget.e eVarO = sVar.o(i10);
        androidx.constraintlayout.widget.e eVar = new androidx.constraintlayout.widget.e();
        eVar.I(eVarO);
        return eVar;
    }

    public void G1(float f10) {
        if (this.H != null) {
            N1(l.MOVING);
            Interpolator interpolatorX = this.H.x();
            if (interpolatorX != null) {
                J1(interpolatorX.getInterpolation(f10));
                return;
            }
        }
        J1(f10);
    }

    public void H1(float f10) {
        ArrayList<MotionHelper> arrayList = this.f40253c3;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f40253c3.get(i10).i(f10);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void I(int i10) {
        s.b bVar;
        if (i10 == 0) {
            this.H = null;
            return;
        }
        try {
            s sVar = new s(getContext(), this, i10);
            this.H = sVar;
            if (this.f40266p0 == -1) {
                this.f40266p0 = sVar.O();
                this.Q = this.H.O();
                this.f40267p1 = this.H.u();
            }
            if (!isAttachedToWindow()) {
                this.H = null;
                return;
            }
            try {
                Display display = getDisplay();
                int i11 = 0;
                this.E3 = display == null ? 0 : display.getRotation();
                s sVar2 = this.H;
                if (sVar2 != null) {
                    androidx.constraintlayout.widget.e eVarO = sVar2.o(this.f40266p0);
                    this.H.i0(this);
                    ArrayList<MotionHelper> arrayList = this.f40254d3;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        while (i11 < size) {
                            MotionHelper motionHelper = arrayList.get(i11);
                            i11++;
                            motionHelper.getClass();
                        }
                    }
                    if (eVarO != null) {
                        eVarO.r(this);
                    }
                    this.Q = this.f40266p0;
                }
                w1();
                j jVar = this.f40275v3;
                if (jVar != null) {
                    if (this.G3) {
                        post(new a());
                        return;
                    } else {
                        jVar.a();
                        return;
                    }
                }
                s sVar3 = this.H;
                if (sVar3 == null || (bVar = sVar3.f40602c) == null || bVar.z() != 4) {
                    return;
                }
                Y1();
                N1(l.SETUP);
                N1(l.MOVING);
            } catch (Exception e10) {
                throw new IllegalArgumentException("unable to parse MotionScene file", e10);
            }
        } catch (Exception e11) {
            throw new IllegalArgumentException("unable to parse MotionScene file", e11);
        }
    }

    public void I1(float f10) {
        ArrayList<MotionHelper> arrayList = this.f40252b3;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f40252b3.get(i10).i(f10);
            }
        }
    }

    void J0(boolean z10) {
        s sVar = this.H;
        if (sVar == null) {
            return;
        }
        sVar.k(z10);
    }

    public void J1(float f10) {
        if (f10 >= 0.0f) {
            int i10 = (f10 > 1.0f ? 1 : (f10 == 1.0f ? 0 : -1));
        }
        if (!isAttachedToWindow()) {
            if (this.f40275v3 == null) {
                this.f40275v3 = new j();
            }
            this.f40275v3.e(f10);
            return;
        }
        if (f10 <= 0.0f) {
            if (this.B2 == 1.0f && this.f40266p0 == this.f40267p1) {
                N1(l.MOVING);
            }
            this.f40266p0 = this.Q;
            if (this.B2 == 0.0f) {
                N1(l.FINISHED);
            }
        } else if (f10 >= 1.0f) {
            if (this.B2 == 0.0f && this.f40266p0 == this.Q) {
                N1(l.MOVING);
            }
            this.f40266p0 = this.f40267p1;
            if (this.B2 == 1.0f) {
                N1(l.FINISHED);
            }
        } else {
            this.f40266p0 = -1;
            N1(l.MOVING);
        }
        if (this.H == null) {
            return;
        }
        this.E2 = true;
        this.D2 = f10;
        this.A2 = f10;
        this.C2 = -1L;
        this.f40280y2 = -1L;
        this.I = null;
        this.F2 = true;
        invalidate();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    protected void K(int i10) {
        this.f40905k = null;
    }

    public void K0(int i10, boolean z10) {
        s.b bVarI1 = i1(i10);
        if (z10) {
            bVarI1.P(true);
            return;
        }
        s sVar = this.H;
        if (bVarI1 == sVar.f40602c) {
            ArrayList arrayList = (ArrayList) sVar.R(this.f40266p0);
            int size = arrayList.size();
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    break;
                }
                Object obj = arrayList.get(i11);
                i11++;
                s.b bVar = (s.b) obj;
                if (bVar.K()) {
                    this.H.f40602c = bVar;
                    break;
                }
            }
        }
        bVarI1.P(false);
    }

    public void K1(float f10, float f11) {
        if (!isAttachedToWindow()) {
            if (this.f40275v3 == null) {
                this.f40275v3 = new j();
            }
            this.f40275v3.e(f10);
            this.f40275v3.h(f11);
            return;
        }
        J1(f10);
        N1(l.MOVING);
        this.M = f11;
        if (f11 != 0.0f) {
            A0(f11 > 0.0f ? 1.0f : 0.0f);
        } else {
            if (f10 == 0.0f || f10 == 1.0f) {
                return;
            }
            A0(f10 > 0.5f ? 1.0f : 0.0f);
        }
    }

    public void L0(int i10, boolean z10) {
        s sVar = this.H;
        if (sVar != null) {
            sVar.l(i10, z10);
        }
    }

    public void L1(s sVar) {
        this.H = sVar;
        sVar.n0(H());
        z1();
    }

    void M0(boolean z10) {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            o oVar = this.f40278x2.get(getChildAt(i10));
            if (oVar != null) {
                oVar.i(z10);
            }
        }
    }

    void M1(int i10) {
        if (isAttachedToWindow()) {
            this.f40266p0 = i10;
            return;
        }
        if (this.f40275v3 == null) {
            this.f40275v3 = new j();
        }
        this.f40275v3.f(i10);
        this.f40275v3.d(i10);
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e2 A[PHI: r3
      0x00e2: PHI (r3v50 float) = (r3v49 float), (r3v51 float), (r3v51 float) binds: [B:47:0x00ae, B:58:0x00d6, B:60:0x00da] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0171  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void N0(boolean z10) {
        boolean z11;
        char c10;
        int childCount;
        Interpolator interpolator;
        int i10;
        int i11;
        boolean z12;
        if (this.C2 == -1) {
            this.C2 = d1();
        }
        float f10 = this.B2;
        if (f10 > 0.0f && f10 < 1.0f) {
            this.f40266p0 = -1;
        }
        boolean z13 = false;
        if (this.f40251a3 || (this.F2 && (z10 || this.D2 != f10))) {
            float fSignum = Math.signum(this.D2 - f10);
            long jD1 = d1();
            Interpolator interpolator2 = this.I;
            float f11 = !(interpolator2 instanceof q) ? (((jD1 - this.C2) * fSignum) * 1.0E-9f) / this.f40282z2 : 0.0f;
            float f12 = this.B2 + f11;
            if (this.E2) {
                f12 = this.D2;
            }
            if ((fSignum <= 0.0f || f12 < this.D2) && (fSignum > 0.0f || f12 > this.D2)) {
                z11 = false;
            } else {
                f12 = this.D2;
                this.F2 = false;
                z11 = true;
            }
            this.B2 = f12;
            this.A2 = f12;
            this.C2 = jD1;
            if (interpolator2 == null || z11) {
                this.M = f11;
            } else if (this.M2) {
                float interpolation = interpolator2.getInterpolation((jD1 - this.f40280y2) * 1.0E-9f);
                Interpolator interpolator3 = this.I;
                androidx.constraintlayout.motion.utils.b bVar = this.N2;
                c10 = interpolator3 == bVar ? bVar.e() ? (char) 2 : (char) 1 : (char) 0;
                this.B2 = interpolation;
                this.C2 = jD1;
                Interpolator interpolator4 = this.I;
                if (interpolator4 instanceof q) {
                    float fA = ((q) interpolator4).a();
                    this.M = fA;
                    if (Math.abs(fA) * this.f40282z2 <= f40250h4 && c10 == 2) {
                        this.F2 = false;
                    }
                    if (fA > 0.0f && interpolation >= 1.0f) {
                        this.B2 = 1.0f;
                        this.F2 = false;
                        interpolation = 1.0f;
                    }
                    if (fA >= 0.0f || interpolation > 0.0f) {
                        f12 = interpolation;
                    } else {
                        this.B2 = 0.0f;
                        this.F2 = false;
                        f12 = 0.0f;
                    }
                    if (Math.abs(this.M) > f40250h4) {
                        N1(l.MOVING);
                    }
                    if (c10 != 1) {
                        if ((fSignum > 0.0f && f12 >= this.D2) || (fSignum <= 0.0f && f12 <= this.D2)) {
                            f12 = this.D2;
                            this.F2 = false;
                        }
                        if (f12 >= 1.0f || f12 <= 0.0f) {
                            this.F2 = false;
                            N1(l.FINISHED);
                        }
                    }
                    childCount = getChildCount();
                    this.f40251a3 = false;
                    long jD12 = d1();
                    this.f40272s3 = f12;
                    Interpolator interpolator5 = this.L;
                    float interpolation2 = interpolator5 != null ? f12 : interpolator5.getInterpolation(f12);
                    interpolator = this.L;
                    if (interpolator != null) {
                        float interpolation3 = interpolator.getInterpolation((fSignum / this.f40282z2) + f12);
                        this.M = interpolation3;
                        this.M = interpolation3 - this.L.getInterpolation(f12);
                    }
                    for (i10 = 0; i10 < childCount; i10++) {
                        View childAt = getChildAt(i10);
                        o oVar = this.f40278x2.get(childAt);
                        if (oVar != null) {
                            this.f40251a3 |= oVar.L(childAt, interpolation2, jD12, this.f40273t3);
                        }
                    }
                    boolean z14 = (fSignum <= 0.0f && f12 >= this.D2) || (fSignum <= 0.0f && f12 <= this.D2);
                    if (!this.f40251a3 && !this.F2 && z14) {
                        N1(l.FINISHED);
                    }
                    if (this.f40262l3) {
                        requestLayout();
                    }
                    this.f40251a3 = (!z14) | this.f40251a3;
                    if (f12 <= 0.0f && (i11 = this.Q) != -1 && this.f40266p0 != i11) {
                        this.f40266p0 = i11;
                        this.H.o(i11).p(this);
                        N1(l.FINISHED);
                        z13 = true;
                    }
                    if (f12 >= 1.0d) {
                        int i12 = this.f40266p0;
                        int i13 = this.f40267p1;
                        if (i12 != i13) {
                            this.f40266p0 = i13;
                            this.H.o(i13).p(this);
                            N1(l.FINISHED);
                            z13 = true;
                        }
                    }
                    if (this.f40251a3 || this.F2) {
                        invalidate();
                    } else if ((fSignum > 0.0f && f12 == 1.0f) || (fSignum < 0.0f && f12 == 0.0f)) {
                        N1(l.FINISHED);
                    }
                    if (!this.f40251a3 && !this.F2 && ((fSignum > 0.0f && f12 == 1.0f) || (fSignum < 0.0f && f12 == 0.0f))) {
                        w1();
                    }
                }
            } else {
                float interpolation4 = interpolator2.getInterpolation(f12);
                Interpolator interpolator6 = this.I;
                if (interpolator6 instanceof q) {
                    this.M = ((q) interpolator6).a();
                } else {
                    this.M = ((interpolator6.getInterpolation(f12 + f11) - interpolation4) * fSignum) / f11;
                }
                f12 = interpolation4;
            }
            c10 = 0;
            if (Math.abs(this.M) > f40250h4) {
            }
            if (c10 != 1) {
            }
            childCount = getChildCount();
            this.f40251a3 = false;
            long jD122 = d1();
            this.f40272s3 = f12;
            Interpolator interpolator52 = this.L;
            if (interpolator52 != null) {
            }
            interpolator = this.L;
            if (interpolator != null) {
            }
            while (i10 < childCount) {
            }
            if (fSignum <= 0.0f) {
                if (!this.f40251a3) {
                    N1(l.FINISHED);
                }
                if (this.f40262l3) {
                }
                this.f40251a3 = (!z14) | this.f40251a3;
                if (f12 <= 0.0f) {
                    this.f40266p0 = i11;
                    this.H.o(i11).p(this);
                    N1(l.FINISHED);
                    z13 = true;
                }
                if (f12 >= 1.0d) {
                }
                if (this.f40251a3) {
                    invalidate();
                    if (!this.f40251a3) {
                        w1();
                    }
                }
            } else {
                if (!this.f40251a3) {
                }
                if (this.f40262l3) {
                }
                this.f40251a3 = (!z14) | this.f40251a3;
                if (f12 <= 0.0f) {
                }
                if (f12 >= 1.0d) {
                }
                if (this.f40251a3) {
                }
            }
        }
        float f13 = this.B2;
        if (f13 < 1.0f) {
            if (f13 <= 0.0f) {
                int i14 = this.f40266p0;
                int i15 = this.Q;
                z12 = i14 == i15 ? z13 : true;
                this.f40266p0 = i15;
            }
            this.J3 |= z13;
            if (z13 && !this.f40274u3) {
                requestLayout();
            }
            this.A2 = this.B2;
        }
        int i16 = this.f40266p0;
        int i17 = this.f40267p1;
        z12 = i16 == i17 ? z13 : true;
        this.f40266p0 = i17;
        z13 = z12;
        this.J3 |= z13;
        if (z13) {
            requestLayout();
        }
        this.A2 = this.B2;
    }

    void N1(l lVar) {
        l lVar2 = l.FINISHED;
        if (lVar == lVar2 && this.f40266p0 == -1) {
            return;
        }
        l lVar3 = this.H3;
        this.H3 = lVar;
        l lVar4 = l.MOVING;
        if (lVar3 == lVar4 && lVar == lVar4) {
            P0();
        }
        int iOrdinal = lVar3.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal == 2 && lVar == lVar2) {
                Q0();
                return;
            }
            return;
        }
        if (lVar == lVar4) {
            P0();
        }
        if (lVar == lVar2) {
            Q0();
        }
    }

    public void O1(int i10) {
        if (this.H != null) {
            s.b bVarI1 = i1(i10);
            this.Q = bVarI1.I();
            this.f40267p1 = bVarI1.B();
            if (!isAttachedToWindow()) {
                if (this.f40275v3 == null) {
                    this.f40275v3 = new j();
                }
                this.f40275v3.f(this.Q);
                this.f40275v3.d(this.f40267p1);
                return;
            }
            int i11 = this.f40266p0;
            float f10 = i11 == this.Q ? 0.0f : i11 == this.f40267p1 ? 1.0f : Float.NaN;
            this.H.p0(bVarI1);
            this.I3.h(this.f40897c, this.H.o(this.Q), this.H.o(this.f40267p1));
            z1();
            if (this.B2 != f10) {
                if (f10 == 0.0f) {
                    M0(true);
                    this.H.o(this.Q).r(this);
                } else if (f10 == 1.0f) {
                    M0(false);
                    this.H.o(this.f40267p1).r(this);
                }
            }
            this.B2 = Float.isNaN(f10) ? 0.0f : f10;
            if (!Float.isNaN(f10)) {
                J1(f10);
            } else {
                androidx.constraintlayout.motion.widget.c.g();
                a2();
            }
        }
    }

    public void P1(int i10, int i11) {
        if (!isAttachedToWindow()) {
            if (this.f40275v3 == null) {
                this.f40275v3 = new j();
            }
            this.f40275v3.f(i10);
            this.f40275v3.d(i11);
            return;
        }
        s sVar = this.H;
        if (sVar != null) {
            this.Q = i10;
            this.f40267p1 = i11;
            sVar.o0(i10, i11);
            this.I3.h(this.f40897c, this.H.o(i10), this.H.o(i11));
            z1();
            this.B2 = 0.0f;
            a2();
        }
    }

    protected void Q0() {
        CopyOnWriteArrayList<k> copyOnWriteArrayList;
        if ((this.H2 != null || ((copyOnWriteArrayList = this.f40255e3) != null && !copyOnWriteArrayList.isEmpty())) && this.f40259i3 == -1) {
            this.f40259i3 = this.f40266p0;
            int iIntValue = !this.N3.isEmpty() ? ((Integer) l2.a(this.N3, 1)).intValue() : -1;
            int i10 = this.f40266p0;
            if (iIntValue != i10 && i10 != -1) {
                this.N3.add(Integer.valueOf(i10));
            }
        }
        x1();
        Runnable runnable = this.f40277w3;
        if (runnable != null) {
            runnable.run();
            this.f40277w3 = null;
        }
        int[] iArr = this.f40279x3;
        if (iArr == null || this.f40281y3 <= 0) {
            return;
        }
        c2(iArr[0]);
        int[] iArr2 = this.f40279x3;
        System.arraycopy(iArr2, 1, iArr2, 0, iArr2.length - 1);
        this.f40281y3--;
    }

    protected void Q1(s.b bVar) {
        this.H.p0(bVar);
        N1(l.SETUP);
        if (this.f40266p0 == this.H.u()) {
            this.B2 = 1.0f;
            this.A2 = 1.0f;
            this.D2 = 1.0f;
        } else {
            this.B2 = 0.0f;
            this.A2 = 0.0f;
            this.D2 = 0.0f;
        }
        this.C2 = bVar.L(1) ? -1L : d1();
        int iO = this.H.O();
        int iU = this.H.u();
        if (iO == this.Q && iU == this.f40267p1) {
            return;
        }
        this.Q = iO;
        this.f40267p1 = iU;
        this.H.o0(iO, iU);
        this.I3.h(this.f40897c, this.H.o(this.Q), this.H.o(this.f40267p1));
        this.I3.l(this.Q, this.f40267p1);
        this.I3.k();
        z1();
    }

    public void R1(int i10) {
        s sVar = this.H;
        if (sVar == null) {
            return;
        }
        sVar.l0(i10);
    }

    public void S0(int i10, boolean z10, float f10) {
        CopyOnWriteArrayList<k> copyOnWriteArrayList = this.f40255e3;
        if (copyOnWriteArrayList != null) {
            Iterator<k> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                it.next().getClass();
            }
        }
    }

    public void S1(k kVar) {
        this.H2 = kVar;
    }

    void T0(int i10, float f10, float f11, float f12, float[] fArr) {
        HashMap<View, o> map = this.f40278x2;
        View viewE = E(i10);
        o oVar = map.get(viewE);
        if (oVar != null) {
            oVar.p(f10, f11, f12, fArr);
            float y10 = viewE.getY();
            this.I2 = f10;
            this.J2 = y10;
            return;
        }
        if (viewE == null) {
            new StringBuilder("").append(i10);
        } else {
            viewE.getContext().getResources().getResourceName(i10);
        }
    }

    public void T1(Bundle bundle) {
        if (this.f40275v3 == null) {
            this.f40275v3 = new j();
        }
        this.f40275v3.g(bundle);
        if (isAttachedToWindow()) {
            this.f40275v3.a();
        }
    }

    public androidx.constraintlayout.widget.e U0(int i10) {
        s sVar = this.H;
        if (sVar == null) {
            return null;
        }
        return sVar.o(i10);
    }

    @d0
    public int[] V0() {
        s sVar = this.H;
        if (sVar == null) {
            return null;
        }
        return sVar.r();
    }

    String W0(int i10) {
        s sVar = this.H;
        if (sVar == null) {
            return null;
        }
        return sVar.Y(i10);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void W1(int i10, float f10, float f11) {
        float f12;
        if (this.H == null || this.B2 == f10) {
            return;
        }
        this.M2 = true;
        this.f40280y2 = d1();
        this.f40282z2 = this.H.t() / 1000.0f;
        this.D2 = f10;
        this.F2 = true;
        if (i10 == 0 || i10 == 1 || i10 == 2) {
            if (i10 == 1 || i10 == 7) {
                f12 = 0.0f;
            } else {
                if (i10 == 2 || i10 == 6) {
                    f10 = 1.0f;
                }
                f12 = f10;
            }
            if (this.H.n() == 0) {
                this.N2.b(this.B2, f12, f11, this.f40282z2, this.H.C(), this.H.D());
            } else {
                this.N2.f(this.B2, f12, f11, this.H.K(), this.H.L(), this.H.J(), this.H.M(), this.H.I());
            }
            int i11 = this.f40266p0;
            this.D2 = f12;
            this.f40266p0 = i11;
            this.I = this.N2;
        } else if (i10 == 4) {
            this.O2.b(f11, this.B2, this.H.C());
            this.I = this.O2;
        } else if (i10 != 5) {
            if (i10 == 6 || i10 == 7) {
            }
        } else if (k2(f11, this.B2, this.H.C())) {
            this.O2.b(f11, this.B2, this.H.C());
            this.I = this.O2;
        } else {
            this.N2.b(this.B2, f10, f11, this.f40282z2, this.H.C(), this.H.D());
            this.M = 0.0f;
            int i12 = this.f40266p0;
            this.D2 = f10;
            this.f40266p0 = i12;
            this.I = this.N2;
        }
        this.E2 = false;
        this.f40280y2 = d1();
        invalidate();
    }

    public int X0() {
        return this.f40266p0;
    }

    public void X1(float f10, float f11) {
        if (this.H == null || this.B2 == f10) {
            return;
        }
        this.M2 = true;
        this.f40280y2 = d1();
        this.f40282z2 = this.H.t() / 1000.0f;
        this.D2 = f10;
        this.F2 = true;
        this.N2.f(this.B2, f10, f11, this.H.K(), this.H.L(), this.H.J(), this.H.M(), this.H.I());
        int i10 = this.f40266p0;
        this.D2 = f10;
        this.f40266p0 = i10;
        this.I = this.N2;
        this.E2 = false;
        this.f40280y2 = d1();
        invalidate();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void Y(int i10, int i11, int i12) {
        N1(l.SETUP);
        this.f40266p0 = i10;
        this.Q = -1;
        this.f40267p1 = -1;
        androidx.constraintlayout.widget.b bVar = this.f40905k;
        if (bVar != null) {
            bVar.e(i10, i11, i12);
            return;
        }
        s sVar = this.H;
        if (sVar != null) {
            sVar.o(i10).r(this);
        }
    }

    public ArrayList<s.b> Y0() {
        s sVar = this.H;
        if (sVar == null) {
            return null;
        }
        return sVar.s();
    }

    public void Y1() {
        A0(1.0f);
        this.f40277w3 = null;
    }

    public androidx.constraintlayout.motion.widget.d Z0() {
        if (this.P2 == null) {
            this.P2 = new androidx.constraintlayout.motion.widget.d(this);
        }
        return this.P2;
    }

    public void Z1(Runnable runnable) {
        A0(1.0f);
        this.f40277w3 = runnable;
    }

    public int a1() {
        return this.f40267p1;
    }

    public void a2() {
        A0(0.0f);
    }

    public int[] b1(String... strArr) {
        s sVar = this.H;
        if (sVar == null) {
            return null;
        }
        return sVar.B(strArr);
    }

    public void b2(Runnable runnable) {
        A0(0.0f);
        this.f40277w3 = runnable;
    }

    o c1(int i10) {
        return this.f40278x2.get(findViewById(i10));
    }

    public void c2(int i10) {
        if (isAttachedToWindow()) {
            e2(i10, -1, -1);
            return;
        }
        if (this.f40275v3 == null) {
            this.f40275v3 = new j();
        }
        this.f40275v3.d(i10);
    }

    protected long d1() {
        return System.nanoTime();
    }

    public void d2(int i10, int i11) {
        if (isAttachedToWindow()) {
            f2(i10, -1, -1, i11);
            return;
        }
        if (this.f40275v3 == null) {
            this.f40275v3 = new j();
        }
        this.f40275v3.d(i10);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        z zVar;
        ArrayList<MotionHelper> arrayList = this.f40254d3;
        int i10 = 0;
        if (arrayList != null) {
            int size = arrayList.size();
            int i11 = 0;
            while (i11 < size) {
                MotionHelper motionHelper = arrayList.get(i11);
                i11++;
                motionHelper.getClass();
            }
        }
        N0(false);
        s sVar = this.H;
        if (sVar != null && (zVar = sVar.f40617r) != null) {
            zVar.d();
        }
        super.dispatchDraw(canvas);
        if (this.H == null) {
            return;
        }
        if ((this.K2 & 1) == 1 && !isInEditMode()) {
            this.f40256f3++;
            long jD1 = d1();
            long j10 = this.f40257g3;
            if (j10 != -1) {
                if (jD1 - j10 > 200000000) {
                    this.f40258h3 = ((int) ((this.f40256f3 / (r5 * 1.0E-9f)) * 100.0f)) / 100.0f;
                    this.f40256f3 = 0;
                    this.f40257g3 = jD1;
                }
            } else {
                this.f40257g3 = jD1;
            }
            Paint paint = new Paint();
            paint.setTextSize(42.0f);
            StringBuilder sbA = ob.a(this.f40258h3 + " fps " + androidx.constraintlayout.motion.widget.c.m(this, this.Q, -1) + " -> ");
            sbA.append(androidx.constraintlayout.motion.widget.c.m(this, this.f40267p1, -1));
            sbA.append(" (progress: ");
            sbA.append(((int) (e1() * 1000.0f)) / 10.0f);
            sbA.append(" ) state=");
            int i12 = this.f40266p0;
            sbA.append(i12 == -1 ? "undefined" : androidx.constraintlayout.motion.widget.c.m(this, i12, -1));
            String string = sbA.toString();
            paint.setColor(-16777216);
            canvas.drawText(string, 11.0f, getHeight() - 29, paint);
            paint.setColor(-7864184);
            canvas.drawText(string, 10.0f, getHeight() - 30, paint);
        }
        if (this.K2 > 1) {
            if (this.L2 == null) {
                this.L2 = new f();
            }
            this.L2.a(canvas, this.f40278x2, this.H.t(), this.K2);
        }
        ArrayList<MotionHelper> arrayList2 = this.f40254d3;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            while (i10 < size2) {
                MotionHelper motionHelper2 = arrayList2.get(i10);
                i10++;
                motionHelper2.getClass();
            }
        }
    }

    public float e1() {
        return this.B2;
    }

    public void e2(int i10, int i11, int i12) {
        f2(i10, i11, i12, -1);
    }

    public s f1() {
        return this.H;
    }

    public void f2(int i10, int i11, int i12, int i13) {
        androidx.constraintlayout.widget.j jVar;
        int iA;
        s sVar = this.H;
        if (sVar != null && (jVar = sVar.f40601b) != null && (iA = jVar.a(this.f40266p0, i10, i11, i12)) != -1) {
            i10 = iA;
        }
        int i14 = this.f40266p0;
        if (i14 == i10) {
            return;
        }
        if (this.Q == i10) {
            A0(0.0f);
            if (i13 > 0) {
                this.f40282z2 = i13 / 1000.0f;
                return;
            }
            return;
        }
        if (this.f40267p1 == i10) {
            A0(1.0f);
            if (i13 > 0) {
                this.f40282z2 = i13 / 1000.0f;
                return;
            }
            return;
        }
        this.f40267p1 = i10;
        if (i14 != -1) {
            P1(i14, i10);
            A0(1.0f);
            this.B2 = 0.0f;
            Y1();
            if (i13 > 0) {
                this.f40282z2 = i13 / 1000.0f;
                return;
            }
            return;
        }
        this.M2 = false;
        this.D2 = 1.0f;
        this.A2 = 0.0f;
        this.B2 = 0.0f;
        this.C2 = d1();
        this.f40280y2 = d1();
        this.E2 = false;
        this.I = null;
        if (i13 == -1) {
            this.f40282z2 = this.H.t() / 1000.0f;
        }
        this.Q = -1;
        this.H.o0(-1, this.f40267p1);
        SparseArray sparseArray = new SparseArray();
        if (i13 == 0) {
            this.f40282z2 = this.H.t() / 1000.0f;
        } else if (i13 > 0) {
            this.f40282z2 = i13 / 1000.0f;
        }
        int childCount = getChildCount();
        this.f40278x2.clear();
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            this.f40278x2.put(childAt, new o(childAt));
            sparseArray.put(childAt.getId(), this.f40278x2.get(childAt));
        }
        this.F2 = true;
        this.I3.h(this.f40897c, null, this.H.o(i10));
        z1();
        this.I3.a();
        H0();
        int width = getWidth();
        int height = getHeight();
        if (this.f40254d3 != null) {
            for (int i16 = 0; i16 < childCount; i16++) {
                o oVar = this.f40278x2.get(getChildAt(i16));
                if (oVar != null) {
                    this.H.z(oVar);
                }
            }
            ArrayList<MotionHelper> arrayList = this.f40254d3;
            int size = arrayList.size();
            int i17 = 0;
            while (i17 < size) {
                MotionHelper motionHelper = arrayList.get(i17);
                i17++;
                motionHelper.b(this, this.f40278x2);
            }
            for (int i18 = 0; i18 < childCount; i18++) {
                o oVar2 = this.f40278x2.get(getChildAt(i18));
                if (oVar2 != null) {
                    oVar2.a0(width, height, this.f40282z2, d1());
                }
            }
        } else {
            for (int i19 = 0; i19 < childCount; i19++) {
                o oVar3 = this.f40278x2.get(getChildAt(i19));
                if (oVar3 != null) {
                    this.H.z(oVar3);
                    oVar3.a0(width, height, this.f40282z2, d1());
                }
            }
        }
        float fN = this.H.N();
        if (fN != 0.0f) {
            float fMin = Float.MAX_VALUE;
            float fMax = -3.4028235E38f;
            for (int i20 = 0; i20 < childCount; i20++) {
                o oVar4 = this.f40278x2.get(getChildAt(i20));
                float fU = oVar4.u() + oVar4.t();
                fMin = Math.min(fMin, fU);
                fMax = Math.max(fMax, fU);
            }
            for (int i21 = 0; i21 < childCount; i21++) {
                o oVar5 = this.f40278x2.get(getChildAt(i21));
                float fT = oVar5.t();
                float fU2 = oVar5.u();
                oVar5.f40555o = 1.0f / (1.0f - fN);
                oVar5.f40554n = fN - ((((fT + fU2) - fMin) * fN) / (fMax - fMin));
            }
        }
        this.A2 = 0.0f;
        this.B2 = 0.0f;
        this.F2 = true;
        invalidate();
    }

    public int g1() {
        return this.Q;
    }

    public void g2() {
        this.I3.h(this.f40897c, this.H.o(this.Q), this.H.o(this.f40267p1));
        z1();
    }

    public float h1() {
        return this.D2;
    }

    public void h2(int i10, androidx.constraintlayout.widget.e eVar) {
        s sVar = this.H;
        if (sVar != null) {
            sVar.k0(i10, eVar);
        }
        g2();
        if (this.f40266p0 == i10) {
            eVar.r(this);
        }
    }

    public s.b i1(int i10) {
        return this.H.P(i10);
    }

    public void i2(int i10, androidx.constraintlayout.widget.e eVar, int i11) {
        if (this.H != null && this.f40266p0 == i10) {
            h2(h.b.f41545j1, U0(i10));
            Y(h.b.f41545j1, -1, -1);
            h2(i10, eVar);
            s.b bVar = new s.b(-1, this.H, h.b.f41545j1, i10);
            bVar.O(i11);
            Q1(bVar);
            Y1();
        }
    }

    public Bundle j1() {
        if (this.f40275v3 == null) {
            this.f40275v3 = new j();
        }
        this.f40275v3.c();
        return this.f40275v3.b();
    }

    public void j2(int i10, View... viewArr) {
        s sVar = this.H;
        if (sVar != null) {
            sVar.u0(i10, viewArr);
        }
    }

    public long k1() {
        if (this.H != null) {
            this.f40282z2 = r0.t() / 1000.0f;
        }
        return (long) (this.f40282z2 * 1000.0f);
    }

    public float l1() {
        return this.M;
    }

    public void m1(View view, float f10, float f11, float[] fArr, int i10) {
        float interpolation;
        float[] fArr2;
        float fA = this.M;
        float f12 = this.B2;
        if (this.I != null) {
            float fSignum = Math.signum(this.D2 - f12);
            float interpolation2 = this.I.getInterpolation(this.B2 + f40250h4);
            interpolation = this.I.getInterpolation(this.B2);
            fA = (((interpolation2 - interpolation) / f40250h4) * fSignum) / this.f40282z2;
        } else {
            interpolation = f12;
        }
        Interpolator interpolator = this.I;
        if (interpolator instanceof q) {
            fA = ((q) interpolator).a();
        }
        o oVar = this.f40278x2.get(view);
        if ((i10 & 1) == 0) {
            fArr2 = fArr;
            oVar.C(interpolation, view.getWidth(), view.getHeight(), f10, f11, fArr2);
        } else {
            fArr2 = fArr;
            oVar.p(interpolation, f10, f11, fArr2);
        }
        if (i10 < 2) {
            fArr2[0] = fArr2[0] * fA;
            fArr2[1] = fArr2[1] * fA;
        }
    }

    @Override // androidx.core.view.z0
    public void o(@o0 View view, @o0 View view2, int i10, int i11) {
        this.Y2 = d1();
        this.Z2 = 0.0f;
        this.W2 = 0.0f;
        this.X2 = 0.0f;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        s.b bVar;
        int i10;
        super.onAttachedToWindow();
        Display display = getDisplay();
        if (display != null) {
            this.E3 = display.getRotation();
        }
        s sVar = this.H;
        if (sVar != null && (i10 = this.f40266p0) != -1) {
            androidx.constraintlayout.widget.e eVarO = sVar.o(i10);
            this.H.i0(this);
            ArrayList<MotionHelper> arrayList = this.f40254d3;
            if (arrayList != null) {
                int size = arrayList.size();
                int i11 = 0;
                while (i11 < size) {
                    MotionHelper motionHelper = arrayList.get(i11);
                    i11++;
                    motionHelper.getClass();
                }
            }
            if (eVarO != null) {
                eVarO.r(this);
            }
            this.Q = this.f40266p0;
        }
        w1();
        j jVar = this.f40275v3;
        if (jVar != null) {
            if (this.G3) {
                post(new d());
                return;
            } else {
                jVar.a();
                return;
            }
        }
        s sVar2 = this.H;
        if (sVar2 == null || (bVar = sVar2.f40602c) == null || bVar.z() != 4) {
            return;
        }
        Y1();
        N1(l.SETUP);
        N1(l.MOVING);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        u uVarJ;
        int iS;
        RectF rectFR;
        s sVar = this.H;
        if (sVar == null || !this.f40276w2) {
            return false;
        }
        z zVar = sVar.f40617r;
        if (zVar != null) {
            zVar.l(motionEvent);
        }
        s.b bVar = this.H.f40602c;
        if (bVar == null || !bVar.K() || (uVarJ = bVar.J()) == null) {
            return false;
        }
        if ((motionEvent.getAction() == 0 && (rectFR = uVarJ.r(this, new RectF())) != null && !rectFR.contains(motionEvent.getX(), motionEvent.getY())) || (iS = uVarJ.s()) == -1) {
            return false;
        }
        View view = this.L3;
        if (view == null || view.getId() != iS) {
            this.L3 = findViewById(iS);
        }
        if (this.L3 == null) {
            return false;
        }
        this.K3.set(r0.getLeft(), this.L3.getTop(), this.L3.getRight(), this.L3.getBottom());
        if (!this.K3.contains(motionEvent.getX(), motionEvent.getY()) || n1(this.L3.getLeft(), this.L3.getTop(), this.L3, motionEvent)) {
            return false;
        }
        return onTouchEvent(motionEvent);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) throws Throwable {
        MotionLayout motionLayout;
        this.f40274u3 = true;
        try {
            if (this.H == null) {
                super.onLayout(z10, i10, i11, i12, i13);
                this.f40274u3 = false;
                return;
            }
            motionLayout = this;
            int i14 = i12 - i10;
            int i15 = i13 - i11;
            try {
                if (motionLayout.T2 != i14 || motionLayout.U2 != i15) {
                    z1();
                    N0(true);
                }
                motionLayout.T2 = i14;
                motionLayout.U2 = i15;
                motionLayout.R2 = i14;
                motionLayout.S2 = i15;
                motionLayout.f40274u3 = false;
                return;
            } catch (Throwable th) {
                th = th;
            }
        } catch (Throwable th2) {
            th = th2;
            motionLayout = this;
        }
        Throwable th3 = th;
        motionLayout.f40274u3 = false;
        throw th3;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        if (this.H == null) {
            super.onMeasure(i10, i11);
            return;
        }
        boolean z10 = false;
        boolean z11 = (this.Q1 == i10 && this.f40268p2 == i11) ? false : true;
        if (this.J3) {
            this.J3 = false;
            w1();
            x1();
            z11 = true;
        }
        if (this.f40902h) {
            z11 = true;
        }
        this.Q1 = i10;
        this.f40268p2 = i11;
        int iO = this.H.O();
        int iU = this.H.u();
        if ((z11 || this.I3.i(iO, iU)) && this.Q != -1) {
            super.onMeasure(i10, i11);
            this.I3.h(this.f40897c, this.H.o(iO), this.H.o(iU));
            this.I3.k();
            this.I3.l(iO, iU);
        } else {
            if (z11) {
                super.onMeasure(i10, i11);
            }
            z10 = true;
        }
        if (this.f40262l3 || z10) {
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            int iM0 = this.f40897c.m0() + getPaddingRight() + getPaddingLeft();
            int iD = this.f40897c.D() + paddingBottom;
            int i12 = this.f40270q3;
            if (i12 == Integer.MIN_VALUE || i12 == 0) {
                iM0 = (int) ((this.f40272s3 * (this.f40265o3 - r8)) + this.f40263m3);
                requestLayout();
            }
            int i13 = this.f40271r3;
            if (i13 == Integer.MIN_VALUE || i13 == 0) {
                iD = (int) ((this.f40272s3 * (this.f40269p3 - r9)) + this.f40264n3);
                requestLayout();
            }
            setMeasuredDimension(iM0, iD);
        }
        O0();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.b1
    public boolean onNestedFling(@o0 View view, float f10, float f11, boolean z10) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.b1
    public boolean onNestedPreFling(@o0 View view, float f10, float f11) {
        return false;
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i10) {
        s sVar = this.H;
        if (sVar != null) {
            sVar.n0(H());
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        s sVar = this.H;
        if (sVar == null || !this.f40276w2 || !sVar.s0()) {
            return super.onTouchEvent(motionEvent);
        }
        s.b bVar = this.H.f40602c;
        if (bVar != null && !bVar.K()) {
            return super.onTouchEvent(motionEvent);
        }
        this.H.g0(motionEvent, X0(), this);
        if (this.H.f40602c.L(4)) {
            return this.H.f40602c.J().t();
        }
        return true;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof MotionHelper) {
            MotionHelper motionHelper = (MotionHelper) view;
            if (this.f40255e3 == null) {
                this.f40255e3 = new CopyOnWriteArrayList<>();
            }
            this.f40255e3.add(motionHelper);
            if (motionHelper.d()) {
                if (this.f40252b3 == null) {
                    this.f40252b3 = new ArrayList<>();
                }
                this.f40252b3.add(motionHelper);
            }
            if (motionHelper.f()) {
                if (this.f40253c3 == null) {
                    this.f40253c3 = new ArrayList<>();
                }
                this.f40253c3.add(motionHelper);
            }
            if (motionHelper.g()) {
                if (this.f40254d3 == null) {
                    this.f40254d3 = new ArrayList<>();
                }
                this.f40254d3.add(motionHelper);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ArrayList<MotionHelper> arrayList = this.f40252b3;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        ArrayList<MotionHelper> arrayList2 = this.f40253c3;
        if (arrayList2 != null) {
            arrayList2.remove(view);
        }
    }

    @Override // androidx.core.view.z0
    public void p(@o0 View view, int i10) {
        s sVar = this.H;
        if (sVar != null) {
            float f10 = this.Z2;
            if (f10 == 0.0f) {
                return;
            }
            sVar.f0(this.W2 / f10, this.X2 / f10);
        }
    }

    public boolean p1() {
        return this.G3;
    }

    public boolean q1() {
        return this.f40283z3;
    }

    public boolean r1() {
        return this.f40276w2;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public void requestLayout() {
        s sVar;
        s.b bVar;
        if (!this.f40262l3 && this.f40266p0 == -1 && (sVar = this.H) != null && (bVar = sVar.f40602c) != null) {
            int iE = bVar.E();
            if (iE == 0) {
                return;
            }
            if (iE == 2) {
                int childCount = getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    this.f40278x2.get(getChildAt(i10)).P();
                }
                return;
            }
        }
        super.requestLayout();
    }

    @Override // androidx.core.view.z0
    public void s(@o0 View view, int i10, int i11, int i12, int i13, int i14) {
    }

    public boolean s1(int i10) {
        s sVar = this.H;
        if (sVar != null) {
            return sVar.V(i10);
        }
        return false;
    }

    public void t1(int i10) {
        if (!isAttachedToWindow()) {
            this.f40266p0 = i10;
        }
        if (this.Q == i10) {
            J1(0.0f);
        } else if (this.f40267p1 == i10) {
            J1(1.0f);
        } else {
            P1(i10, i10);
        }
    }

    @Override // android.view.View
    public String toString() {
        Context context = getContext();
        return androidx.constraintlayout.motion.widget.c.i(context, this.Q) + "->" + androidx.constraintlayout.motion.widget.c.i(context, this.f40267p1) + " (pos:" + this.B2 + " Dpos/Dt:" + this.M;
    }

    @Override // androidx.core.view.z0
    public void u(@o0 View view, int i10, int i11, @o0 int[] iArr, int i12) {
        s.b bVar;
        u uVarJ;
        int iS;
        s sVar = this.H;
        if (sVar == null || (bVar = sVar.f40602c) == null || !bVar.K()) {
            return;
        }
        int i13 = -1;
        if (!bVar.K() || (uVarJ = bVar.J()) == null || (iS = uVarJ.s()) == -1 || view.getId() == iS) {
            if (sVar.E()) {
                u uVarJ2 = bVar.J();
                if (uVarJ2 != null && (uVarJ2.f() & 4) != 0) {
                    i13 = i11;
                }
                float f10 = this.A2;
                if ((f10 == 1.0f || f10 == 0.0f) && view.canScrollVertically(i13)) {
                    return;
                }
            }
            if (bVar.J() != null && (bVar.J().f() & 1) != 0) {
                float fG = sVar.G(i10, i11);
                float f11 = this.B2;
                if ((f11 <= 0.0f && fG < 0.0f) || (f11 >= 1.0f && fG > 0.0f)) {
                    view.setNestedScrollingEnabled(false);
                    view.post(new c(view));
                    return;
                }
            }
            float f12 = this.A2;
            long jD1 = d1();
            float f13 = i10;
            this.W2 = f13;
            float f14 = i11;
            this.X2 = f14;
            this.Z2 = (float) ((jD1 - this.Y2) * 1.0E-9d);
            this.Y2 = jD1;
            sVar.e0(f13, f14);
            if (f12 != this.A2) {
                iArr[0] = i10;
                iArr[1] = i11;
            }
            N0(false);
            if (iArr[0] == 0 && iArr[1] == 0) {
                return;
            }
            this.V2 = true;
        }
    }

    int u1(String str) {
        s sVar = this.H;
        if (sVar == null) {
            return 0;
        }
        return sVar.X(str);
    }

    protected h v1() {
        return i.i();
    }

    @Override // androidx.core.view.a1
    public void w(@o0 View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        if (this.V2 || i10 != 0 || i11 != 0) {
            iArr[0] = iArr[0] + i12;
            iArr[1] = iArr[1] + i13;
        }
        this.V2 = false;
    }

    void w1() {
        s sVar = this.H;
        if (sVar == null) {
            return;
        }
        if (sVar.i(this, this.f40266p0)) {
            requestLayout();
            return;
        }
        int i10 = this.f40266p0;
        if (i10 != -1) {
            this.H.f(this, i10);
        }
        if (this.H.s0()) {
            this.H.q0();
        }
    }

    @Override // androidx.core.view.z0
    public boolean x(@o0 View view, @o0 View view2, int i10, int i11) {
        s.b bVar;
        s sVar = this.H;
        return (sVar == null || (bVar = sVar.f40602c) == null || bVar.J() == null || (this.H.f40602c.J().f() & 2) != 0) ? false : true;
    }

    @Deprecated
    public void y1() {
        z1();
    }

    public void z0(k kVar) {
        if (this.f40255e3 == null) {
            this.f40255e3 = new CopyOnWriteArrayList<>();
        }
        this.f40255e3.add(kVar);
    }

    public void z1() {
        this.I3.k();
        invalidate();
    }

    public MotionLayout(@o0 Context context, @q0 AttributeSet attributeSet) {
        super(context, attributeSet);
        this.L = null;
        this.M = 0.0f;
        this.Q = -1;
        this.f40266p0 = -1;
        this.f40267p1 = -1;
        this.Q1 = 0;
        this.f40268p2 = 0;
        this.f40276w2 = true;
        this.f40278x2 = new HashMap<>();
        this.f40280y2 = 0L;
        this.f40282z2 = 1.0f;
        this.A2 = 0.0f;
        this.B2 = 0.0f;
        this.D2 = 0.0f;
        this.F2 = false;
        this.G2 = false;
        this.K2 = 0;
        this.M2 = false;
        this.N2 = new androidx.constraintlayout.motion.utils.b();
        this.O2 = new e();
        this.Q2 = true;
        this.V2 = false;
        this.f40251a3 = false;
        this.f40252b3 = null;
        this.f40253c3 = null;
        this.f40254d3 = null;
        this.f40255e3 = null;
        this.f40256f3 = 0;
        this.f40257g3 = -1L;
        this.f40258h3 = 0.0f;
        this.f40259i3 = 0;
        this.f40260j3 = 0.0f;
        this.f40261k3 = false;
        this.f40262l3 = false;
        this.f40273t3 = new androidx.constraintlayout.core.motion.utils.g();
        this.f40274u3 = false;
        this.f40277w3 = null;
        this.f40279x3 = null;
        this.f40281y3 = 0;
        this.f40283z3 = false;
        this.A3 = 0;
        this.B3 = new HashMap<>();
        this.F3 = new Rect();
        this.G3 = false;
        this.H3 = l.UNDEFINED;
        this.I3 = new g();
        this.J3 = false;
        this.K3 = new RectF();
        this.L3 = null;
        this.M3 = null;
        this.N3 = new ArrayList<>();
        o1(attributeSet);
    }

    public MotionLayout(@o0 Context context, @q0 AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.L = null;
        this.M = 0.0f;
        this.Q = -1;
        this.f40266p0 = -1;
        this.f40267p1 = -1;
        this.Q1 = 0;
        this.f40268p2 = 0;
        this.f40276w2 = true;
        this.f40278x2 = new HashMap<>();
        this.f40280y2 = 0L;
        this.f40282z2 = 1.0f;
        this.A2 = 0.0f;
        this.B2 = 0.0f;
        this.D2 = 0.0f;
        this.F2 = false;
        this.G2 = false;
        this.K2 = 0;
        this.M2 = false;
        this.N2 = new androidx.constraintlayout.motion.utils.b();
        this.O2 = new e();
        this.Q2 = true;
        this.V2 = false;
        this.f40251a3 = false;
        this.f40252b3 = null;
        this.f40253c3 = null;
        this.f40254d3 = null;
        this.f40255e3 = null;
        this.f40256f3 = 0;
        this.f40257g3 = -1L;
        this.f40258h3 = 0.0f;
        this.f40259i3 = 0;
        this.f40260j3 = 0.0f;
        this.f40261k3 = false;
        this.f40262l3 = false;
        this.f40273t3 = new androidx.constraintlayout.core.motion.utils.g();
        this.f40274u3 = false;
        this.f40277w3 = null;
        this.f40279x3 = null;
        this.f40281y3 = 0;
        this.f40283z3 = false;
        this.A3 = 0;
        this.B3 = new HashMap<>();
        this.F3 = new Rect();
        this.G3 = false;
        this.H3 = l.UNDEFINED;
        this.I3 = new g();
        this.J3 = false;
        this.K3 = new RectF();
        this.L3 = null;
        this.M3 = null;
        this.N3 = new ArrayList<>();
        o1(attributeSet);
    }
}