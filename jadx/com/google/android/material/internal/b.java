package com.google.android.material.internal;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;
import com.google.android.material.internal.StaticLayoutBuilderCompat;
import com.google.android.material.resources.a;

/* JADX INFO: compiled from: CollapsingTextHelper.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public final class b {
    private static final boolean A0 = false;

    @q0
    private static final Paint B0 = null;
    public static final int C0 = 1090453759;
    private static final int D0 = 1;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private static final float f79546z0 = 0.5f;
    private Typeface A;
    private Typeface B;
    private Typeface C;
    private Typeface D;
    private com.google.android.material.resources.a E;
    private com.google.android.material.resources.a F;

    @q0
    private CharSequence H;

    @q0
    private CharSequence I;
    private boolean J;
    private float L;
    private float M;
    private float N;
    private float O;
    private float P;
    private int Q;
    private int R;
    private int[] S;
    private boolean T;

    @o0
    private final TextPaint U;

    @o0
    private final TextPaint V;
    private TimeInterpolator W;
    private TimeInterpolator X;
    private float Y;
    private float Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f79547a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private float f79548a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f79549b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private ColorStateList f79550b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f79551c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private float f79552c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f79553d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private float f79554d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f79555e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private float f79556e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f79557f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private ColorStateList f79558f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @o0
    private final Rect f79559g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private float f79560g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @o0
    private final Rect f79561h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private float f79562h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @q0
    private Rect f79563i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private float f79564i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @o0
    private final RectF f79565j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private StaticLayout f79566j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private float f79568k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private float f79570l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private float f79572m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private CharSequence f79574n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ColorStateList f79575o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ColorStateList f79577p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f79579q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f79581r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f79583s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f79585t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    @q0
    private y f79586t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f79587u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f79589v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f79591w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private boolean f79592w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Typeface f79593x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Typeface f79594y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Typeface f79595z;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private static final String f79545y0 = "…";

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private static final String f79544x0 = "CollapsingTextHelper";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f79567k = 16;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f79569l = 16;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f79571m = 15.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f79573n = 15.0f;
    private TextUtils.TruncateAt G = TextUtils.TruncateAt.END;
    private boolean K = true;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private int f79576o0 = 1;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f79578p0 = 1;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private float f79580q0 = 0.0f;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private float f79582r0 = 1.0f;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private int f79584s0 = StaticLayoutBuilderCompat.f79514o;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private int f79588u0 = -1;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private int f79590v0 = -1;

    /* JADX INFO: compiled from: CollapsingTextHelper.java */
    class a implements a.InterfaceC0841a {
        a() {
        }

        @Override // com.google.android.material.resources.a.InterfaceC0841a
        public void a(Typeface typeface) {
            b.this.q0(typeface);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CollapsingTextHelper.java */
    class C0838b implements a.InterfaceC0841a {
        C0838b() {
        }

        @Override // com.google.android.material.resources.a.InterfaceC0841a
        public void a(Typeface typeface) {
            b.this.D0(typeface);
        }
    }

    public b(View view) {
        this.f79547a = view;
        TextPaint textPaint = new TextPaint(129);
        this.U = textPaint;
        this.V = new TextPaint(textPaint);
        this.f79561h = new Rect();
        this.f79559g = new Rect();
        this.f79565j = new RectF();
        this.f79555e = e();
        b0(view.getContext().getResources().getConfiguration());
    }

    private boolean E0(Typeface typeface) {
        com.google.android.material.resources.a aVar = this.E;
        if (aVar != null) {
            aVar.c();
        }
        if (this.C == typeface) {
            return false;
        }
        this.C = typeface;
        Typeface typefaceB = com.google.android.material.resources.h.b(this.f79547a.getContext().getResources().getConfiguration(), typeface);
        this.B = typefaceB;
        if (typefaceB == null) {
            typefaceB = this.C;
        }
        this.A = typefaceB;
        return true;
    }

    private void J0(float f10) {
        i(f10, false);
        this.f79547a.postInvalidateOnAnimation();
    }

    private Layout.Alignment O() {
        int absoluteGravity = Gravity.getAbsoluteGravity(this.f79567k, this.J ? 1 : 0) & 7;
        return absoluteGravity != 1 ? absoluteGravity != 5 ? this.J ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL : this.J ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_CENTER;
    }

    private void R(@o0 TextPaint textPaint) {
        textPaint.setTextSize(this.f79573n);
        textPaint.setTypeface(this.f79593x);
        textPaint.setLetterSpacing(this.f79560g0);
    }

    private void S(@o0 TextPaint textPaint) {
        textPaint.setTextSize(this.f79571m);
        textPaint.setTypeface(this.A);
        textPaint.setLetterSpacing(this.f79562h0);
    }

    private void U(float f10) {
        if (this.f79551c) {
            this.f79565j.set(f10 < this.f79555e ? this.f79559g : this.f79561h);
            return;
        }
        this.f79565j.left = a0(this.f79559g.left, this.f79561h.left, f10, this.W);
        this.f79565j.top = a0(this.f79581r, this.f79583s, f10, this.W);
        this.f79565j.right = a0(this.f79559g.right, this.f79561h.right, f10, this.W);
        this.f79565j.bottom = a0(this.f79559g.bottom, this.f79561h.bottom, f10, this.W);
    }

    private boolean U0() {
        if (this.f79576o0 > 1 || this.f79578p0 > 1) {
            return !this.J || this.f79551c;
        }
        return false;
    }

    private static boolean V(float f10, float f11) {
        return Math.abs(f10 - f11) < 1.0E-5f;
    }

    private boolean V0() {
        return this.f79578p0 == 1;
    }

    private boolean W() {
        return this.f79547a.getLayoutDirection() == 1;
    }

    private boolean Z(@o0 CharSequence charSequence, boolean z10) {
        return (z10 ? androidx.core.text.e0.f43503d : androidx.core.text.e0.f43502c).a(charSequence, 0, charSequence.length());
    }

    @androidx.annotation.l
    private static int a(@androidx.annotation.l int i10, @androidx.annotation.l int i11, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10) {
        float f11 = 1.0f - f10;
        return Color.argb(Math.round((Color.alpha(i11) * f10) + (Color.alpha(i10) * f11)), Math.round((Color.red(i11) * f10) + (Color.red(i10) * f11)), Math.round((Color.green(i11) * f10) + (Color.green(i10) * f11)), Math.round((Color.blue(i11) * f10) + (Color.blue(i10) * f11)));
    }

    private static float a0(float f10, float f11, float f12, @q0 TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f12 = timeInterpolator.getInterpolation(f12);
        }
        return com.google.android.material.animation.c.a(f10, f11, f12);
    }

    private void b(boolean z10) {
        float fC0;
        i(1.0f, z10);
        if (this.I != null && this.f79566j0 != null) {
            this.f79574n0 = V0() ? TextUtils.ellipsize(this.I, this.U, this.f79566j0.getWidth(), this.G) : this.I;
        }
        CharSequence charSequence = this.f79574n0;
        if (charSequence != null) {
            this.f79568k0 = c0(this.U, charSequence);
        } else {
            this.f79568k0 = 0.0f;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(this.f79569l, this.J ? 1 : 0);
        Rect rect = this.f79563i;
        if (rect == null) {
            rect = this.f79561h;
        }
        int i10 = absoluteGravity & org.objectweb.asm.w.Y1;
        if (i10 == 48) {
            this.f79583s = rect.top;
        } else if (i10 != 80) {
            this.f79583s = rect.centerY() - ((this.U.descent() - this.U.ascent()) / 2.0f);
        } else {
            this.f79583s = this.U.ascent() + rect.bottom;
        }
        int i11 = absoluteGravity & 8388615;
        if (i11 == 1) {
            this.f79587u = rect.centerX() - (this.f79568k0 / 2.0f);
        } else if (i11 != 5) {
            this.f79587u = rect.left;
        } else {
            this.f79587u = rect.right - this.f79568k0;
        }
        if (this.f79568k0 <= this.f79561h.width()) {
            float f10 = this.f79587u;
            float fMax = Math.max(0.0f, this.f79561h.left - f10) + f10;
            this.f79587u = fMax;
            this.f79587u = Math.min(0.0f, this.f79561h.right - (this.f79568k0 + fMax)) + fMax;
        }
        if (m() <= this.f79561h.height()) {
            float f11 = this.f79583s;
            float fMax2 = Math.max(0.0f, this.f79561h.top - f11) + f11;
            this.f79583s = fMax2;
            this.f79583s = Math.min(0.0f, this.f79561h.bottom - (r() + fMax2)) + fMax2;
        }
        i(0.0f, z10);
        float height = this.f79566j0 != null ? r11.getHeight() : 0.0f;
        StaticLayout staticLayout = this.f79566j0;
        if (staticLayout == null || this.f79576o0 <= 1) {
            CharSequence charSequence2 = this.I;
            fC0 = charSequence2 != null ? c0(this.U, charSequence2) : 0.0f;
        } else {
            fC0 = staticLayout.getWidth();
        }
        StaticLayout staticLayout2 = this.f79566j0;
        this.f79579q = staticLayout2 != null ? staticLayout2.getLineCount() : 0;
        int absoluteGravity2 = Gravity.getAbsoluteGravity(this.f79567k, this.J ? 1 : 0);
        int i12 = absoluteGravity2 & org.objectweb.asm.w.Y1;
        if (i12 == 48) {
            this.f79581r = this.f79559g.top;
        } else if (i12 != 80) {
            this.f79581r = this.f79559g.centerY() - (height / 2.0f);
        } else {
            this.f79581r = (this.f79559g.bottom - height) + (this.f79592w0 ? this.U.descent() : 0.0f);
        }
        int i13 = absoluteGravity2 & 8388615;
        if (i13 == 1) {
            this.f79585t = this.f79559g.centerX() - (fC0 / 2.0f);
        } else if (i13 != 5) {
            this.f79585t = this.f79559g.left;
        } else {
            this.f79585t = this.f79559g.right - fC0;
        }
        J0(this.f79549b);
    }

    private void c() {
        g(this.f79549b);
    }

    private float c0(TextPaint textPaint, CharSequence charSequence) {
        return textPaint.measureText(charSequence, 0, charSequence.length());
    }

    private float d(@androidx.annotation.x(from = 0.0d, to = 1.0d) float f10) {
        float f11 = this.f79555e;
        return f10 <= f11 ? com.google.android.material.animation.c.b(1.0f, 0.0f, this.f79553d, f11, f10) : com.google.android.material.animation.c.b(0.0f, 1.0f, f11, 1.0f, f10);
    }

    private float e() {
        float f10 = this.f79553d;
        return androidx.appcompat.graphics.drawable.d.a(1.0f, f10, 0.5f, f10);
    }

    private boolean f(@o0 CharSequence charSequence) {
        boolean zW = W();
        return this.K ? Z(charSequence, zW) : zW;
    }

    private static boolean f0(@o0 Rect rect, int i10, int i11, int i12, int i13) {
        return rect.left == i10 && rect.top == i11 && rect.right == i12 && rect.bottom == i13;
    }

    private void g(float f10) {
        float f11;
        U(f10);
        if (!this.f79551c) {
            this.f79589v = a0(this.f79585t, this.f79587u, f10, this.W);
            this.f79591w = a0(this.f79581r, this.f79583s, f10, this.W);
            J0(f10);
            float f12 = this.f79560g0;
            float f13 = this.f79562h0;
            if (f12 != f13) {
                this.U.setLetterSpacing(a0(f13, f12, f10, com.google.android.material.animation.c.f77798b));
            } else {
                this.U.setLetterSpacing(f12);
            }
            f11 = f10;
        } else if (f10 < this.f79555e) {
            this.f79589v = this.f79585t;
            this.f79591w = this.f79581r;
            J0(0.0f);
            f11 = 0.0f;
        } else {
            this.f79589v = this.f79587u;
            this.f79591w = this.f79583s - Math.max(0, this.f79557f);
            J0(1.0f);
            f11 = 1.0f;
        }
        TimeInterpolator timeInterpolator = com.google.android.material.animation.c.f77798b;
        m0(1.0f - a0(0.0f, 1.0f, 1.0f - f10, timeInterpolator));
        z0(a0(1.0f, 0.0f, f10, timeInterpolator));
        ColorStateList colorStateList = this.f79577p;
        ColorStateList colorStateList2 = this.f79575o;
        if (colorStateList != colorStateList2) {
            this.U.setColor(a(x(colorStateList2), x(this.f79577p), f11));
        } else {
            this.U.setColor(x(colorStateList));
        }
        this.N = com.google.android.material.animation.c.a(this.f79552c0, this.Y, f10);
        this.O = com.google.android.material.animation.c.a(this.f79554d0, this.Z, f10);
        this.P = com.google.android.material.animation.c.a(this.f79556e0, this.f79548a0, f10);
        int iA = a(x(this.f79558f0), x(this.f79550b0), f10);
        this.Q = iA;
        this.U.setShadowLayer(this.N, this.O, this.P, iA);
        if (this.f79551c) {
            this.U.setAlpha((int) (d(f10) * this.U.getAlpha()));
            if (Build.VERSION.SDK_INT >= 31) {
                TextPaint textPaint = this.U;
                textPaint.setShadowLayer(this.N, this.O, this.P, com.google.android.material.color.u.a(this.Q, textPaint.getAlpha()));
            }
        }
        this.f79547a.postInvalidateOnAnimation();
    }

    private void h(float f10) {
        i(f10, false);
    }

    private void i(float f10, boolean z10) {
        Typeface typeface;
        float f11;
        float f12;
        if (this.H == null) {
            return;
        }
        float fWidth = this.f79561h.width();
        float fWidth2 = this.f79559g.width();
        if (V(f10, 1.0f)) {
            f11 = V0() ? this.f79573n : this.f79571m;
            f12 = V0() ? this.f79560g0 : this.f79562h0;
            this.L = V0() ? 1.0f : a0(this.f79571m, this.f79573n, f10, this.X) / this.f79571m;
            if (!V0()) {
                fWidth = fWidth2;
            }
            typeface = this.f79593x;
            fWidth2 = fWidth;
        } else {
            float f13 = this.f79571m;
            float f14 = this.f79562h0;
            typeface = this.A;
            if (V(f10, 0.0f)) {
                this.L = 1.0f;
            } else {
                this.L = a0(this.f79571m, this.f79573n, f10, this.X) / this.f79571m;
            }
            float f15 = this.f79573n / this.f79571m;
            float f16 = fWidth2 * f15;
            if (!z10 && !this.f79551c && f16 > fWidth && V0()) {
                fWidth2 = Math.min(fWidth / f15, fWidth2);
            }
            f11 = f13;
            f12 = f14;
        }
        int i10 = f10 < 0.5f ? this.f79576o0 : this.f79578p0;
        if (fWidth2 > 0.0f) {
            boolean z11 = this.M != f11;
            boolean z12 = this.f79564i0 != f12;
            boolean z13 = this.D != typeface;
            StaticLayout staticLayout = this.f79566j0;
            boolean z14 = z11 || z12 || (staticLayout != null && (fWidth2 > ((float) staticLayout.getWidth()) ? 1 : (fWidth2 == ((float) staticLayout.getWidth()) ? 0 : -1)) != 0) || z13 || (this.R != i10) || this.T;
            this.M = f11;
            this.f79564i0 = f12;
            this.D = typeface;
            this.T = false;
            this.R = i10;
            this.U.setLinearText(this.L != 1.0f);
            z = z14;
        }
        if (this.I == null || z) {
            this.U.setTextSize(this.M);
            this.U.setTypeface(this.D);
            this.U.setLetterSpacing(this.f79564i0);
            this.J = f(this.H);
            StaticLayout staticLayoutJ = j(U0() ? i10 : 1, this.U, this.H, fWidth2 * (V0() ? 1.0f : this.L), this.J);
            this.f79566j0 = staticLayoutJ;
            this.I = staticLayoutJ.getText();
        }
    }

    private StaticLayout j(int i10, TextPaint textPaint, CharSequence charSequence, float f10, boolean z10) {
        StaticLayout staticLayoutA;
        try {
            Layout.Alignment alignmentO = i10 == 1 ? Layout.Alignment.ALIGN_NORMAL : O();
            StaticLayoutBuilderCompat staticLayoutBuilderCompatC = StaticLayoutBuilderCompat.c(charSequence, textPaint, (int) f10);
            staticLayoutBuilderCompatC.e(this.G);
            staticLayoutBuilderCompatC.i(z10);
            staticLayoutBuilderCompatC.d(alignmentO);
            staticLayoutBuilderCompatC.h(false);
            staticLayoutBuilderCompatC.k(i10);
            staticLayoutBuilderCompatC.j(this.f79580q0, this.f79582r0);
            staticLayoutBuilderCompatC.g(this.f79584s0);
            staticLayoutBuilderCompatC.m(this.f79586t0);
            staticLayoutA = staticLayoutBuilderCompatC.a();
        } catch (StaticLayoutBuilderCompat.StaticLayoutBuilderCompatException e10) {
            e10.getCause().getMessage();
            staticLayoutA = null;
        }
        staticLayoutA.getClass();
        return staticLayoutA;
    }

    private void l(@o0 Canvas canvas, float f10, float f11) {
        int alpha = this.U.getAlpha();
        canvas.translate(f10, f11);
        if (!this.f79551c) {
            this.U.setAlpha((int) (this.f79572m0 * alpha));
            if (Build.VERSION.SDK_INT >= 31) {
                TextPaint textPaint = this.U;
                textPaint.setShadowLayer(this.N, this.O, this.P, com.google.android.material.color.u.a(this.Q, textPaint.getAlpha()));
            }
            this.f79566j0.draw(canvas);
        }
        if (!this.f79551c) {
            this.U.setAlpha((int) (this.f79570l0 * alpha));
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            TextPaint textPaint2 = this.U;
            textPaint2.setShadowLayer(this.N, this.O, this.P, com.google.android.material.color.u.a(this.Q, textPaint2.getAlpha()));
        }
        int lineBaseline = this.f79566j0.getLineBaseline(0);
        CharSequence charSequence = this.f79574n0;
        float f12 = lineBaseline;
        canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f12, this.U);
        if (i10 >= 31) {
            this.U.setShadowLayer(this.N, this.O, this.P, this.Q);
        }
        if (this.f79551c) {
            return;
        }
        String strTrim = this.f79574n0.toString().trim();
        if (strTrim.endsWith("…")) {
            strTrim = androidx.core.content.g.a(strTrim, 1, 0);
        }
        String str = strTrim;
        this.U.setAlpha(alpha);
        canvas.drawText(str, 0, Math.min(this.f79566j0.getLineEnd(0), str.length()), 0.0f, f12, (Paint) this.U);
    }

    private void m0(float f10) {
        this.f79570l0 = f10;
        this.f79547a.postInvalidateOnAnimation();
    }

    private boolean r0(Typeface typeface) {
        com.google.android.material.resources.a aVar = this.F;
        if (aVar != null) {
            aVar.c();
        }
        if (this.f79595z == typeface) {
            return false;
        }
        this.f79595z = typeface;
        Typeface typefaceB = com.google.android.material.resources.h.b(this.f79547a.getContext().getResources().getConfiguration(), typeface);
        this.f79594y = typefaceB;
        if (typefaceB == null) {
            typefaceB = this.f79595z;
        }
        this.f79593x = typefaceB;
        return true;
    }

    private float s(int i10, int i11) {
        return (i11 == 17 || (i11 & 7) == 1) ? (i10 / 2.0f) - (this.f79568k0 / 2.0f) : ((i11 & 8388613) == 8388613 || (i11 & 5) == 5) ? this.J ? this.f79561h.left : this.f79561h.right - this.f79568k0 : this.J ? this.f79561h.right - this.f79568k0 : this.f79561h.left;
    }

    private float t(@o0 RectF rectF, int i10, int i11) {
        if (i11 == 17 || (i11 & 7) == 1) {
            return (this.f79568k0 / 2.0f) + (i10 / 2.0f);
        }
        return ((i11 & 8388613) == 8388613 || (i11 & 5) == 5) ? this.J ? rectF.left + this.f79568k0 : this.f79561h.right : this.J ? this.f79561h.right : rectF.left + this.f79568k0;
    }

    @androidx.annotation.l
    private int x(@q0 ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.S;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    @androidx.annotation.l
    private int y() {
        return x(this.f79575o);
    }

    private void z0(float f10) {
        this.f79572m0 = f10;
        this.f79547a.postInvalidateOnAnimation();
    }

    public int A() {
        return this.f79576o0;
    }

    public void A0(ColorStateList colorStateList) {
        if (this.f79575o != colorStateList) {
            this.f79575o = colorStateList;
            e0(false);
        }
    }

    public ColorStateList B() {
        return this.f79575o;
    }

    public void B0(int i10) {
        if (this.f79567k != i10) {
            this.f79567k = i10;
            e0(false);
        }
    }

    public float C() {
        S(this.V);
        return this.V.descent() + (-this.V.ascent());
    }

    public void C0(float f10) {
        if (this.f79571m != f10) {
            this.f79571m = f10;
            e0(false);
        }
    }

    public int D() {
        return this.f79567k;
    }

    public void D0(Typeface typeface) {
        if (E0(typeface)) {
            e0(false);
        }
    }

    public float E() {
        int i10 = this.f79590v0;
        return i10 != -1 ? i10 : F();
    }

    public float F() {
        S(this.V);
        return -this.V.ascent();
    }

    public void F0(float f10) {
        float fD = o1.a.d(f10, 0.0f, 1.0f);
        if (fD != this.f79549b) {
            this.f79549b = fD;
            c();
        }
    }

    public float G() {
        return this.f79571m;
    }

    public void G0(boolean z10) {
        this.f79551c = z10;
    }

    public Typeface H() {
        Typeface typeface = this.A;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public void H0(float f10) {
        this.f79553d = f10;
        this.f79555e = e();
    }

    public float I() {
        return this.f79549b;
    }

    @x0(23)
    public void I0(int i10) {
        this.f79584s0 = i10;
    }

    public float J() {
        return this.f79555e;
    }

    @x0(23)
    public int K() {
        return this.f79584s0;
    }

    @x0(23)
    public void K0(float f10) {
        this.f79580q0 = f10;
    }

    public int L() {
        StaticLayout staticLayout = this.f79566j0;
        if (staticLayout != null) {
            return staticLayout.getLineCount();
        }
        return 0;
    }

    @x0(23)
    public void L0(@androidx.annotation.x(from = 0.0d) float f10) {
        this.f79582r0 = f10;
    }

    @x0(23)
    public float M() {
        return this.f79566j0.getSpacingAdd();
    }

    public void M0(TimeInterpolator timeInterpolator) {
        this.W = timeInterpolator;
        e0(false);
    }

    @x0(23)
    public float N() {
        return this.f79566j0.getSpacingMultiplier();
    }

    public void N0(boolean z10) {
        this.K = z10;
    }

    public final boolean O0(int[] iArr) {
        this.S = iArr;
        if (!Y()) {
            return false;
        }
        e0(false);
        return true;
    }

    @q0
    public TimeInterpolator P() {
        return this.W;
    }

    @x0(23)
    public void P0(@q0 y yVar) {
        if (this.f79586t0 != yVar) {
            this.f79586t0 = yVar;
            e0(true);
        }
    }

    @q0
    public CharSequence Q() {
        return this.H;
    }

    public void Q0(@q0 CharSequence charSequence) {
        if (charSequence == null || !TextUtils.equals(this.H, charSequence)) {
            this.H = charSequence;
            this.I = null;
            e0(false);
        }
    }

    public void R0(TimeInterpolator timeInterpolator) {
        this.X = timeInterpolator;
        e0(false);
    }

    public void S0(@o0 TextUtils.TruncateAt truncateAt) {
        this.G = truncateAt;
        e0(false);
    }

    @o0
    public TextUtils.TruncateAt T() {
        return this.G;
    }

    public void T0(Typeface typeface) {
        boolean zR0 = r0(typeface);
        boolean zE0 = E0(typeface);
        if (zR0 || zE0) {
            e0(false);
        }
    }

    public void W0(int i10) {
        R(this.V);
        float f10 = i10;
        this.f79588u0 = j(this.f79578p0, this.V, this.H, (this.f79573n / this.f79571m) * f10, this.J).getHeight();
        S(this.V);
        this.f79590v0 = j(this.f79576o0, this.V, this.H, f10, this.J).getHeight();
    }

    public boolean X() {
        return this.K;
    }

    public final boolean Y() {
        ColorStateList colorStateList = this.f79577p;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f79575o;
        return colorStateList2 != null && colorStateList2.isStateful();
    }

    public void b0(@o0 Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            Typeface typeface = this.f79595z;
            if (typeface != null) {
                this.f79594y = com.google.android.material.resources.h.b(configuration, typeface);
            }
            Typeface typeface2 = this.C;
            if (typeface2 != null) {
                this.B = com.google.android.material.resources.h.b(configuration, typeface2);
            }
            Typeface typeface3 = this.f79594y;
            if (typeface3 == null) {
                typeface3 = this.f79595z;
            }
            this.f79593x = typeface3;
            Typeface typeface4 = this.B;
            if (typeface4 == null) {
                typeface4 = this.C;
            }
            this.A = typeface4;
            e0(true);
        }
    }

    public void d0() {
        e0(false);
    }

    public void e0(boolean z10) {
        if ((this.f79547a.getHeight() <= 0 || this.f79547a.getWidth() <= 0) && !z10) {
            return;
        }
        b(z10);
        c();
    }

    public void g0(@q0 ColorStateList colorStateList) {
        if (this.f79577p == colorStateList && this.f79575o == colorStateList) {
            return;
        }
        this.f79577p = colorStateList;
        this.f79575o = colorStateList;
        e0(false);
    }

    public void h0(int i10, int i11, int i12, int i13) {
        if (f0(this.f79561h, i10, i11, i12, i13)) {
            return;
        }
        this.f79561h.set(i10, i11, i12, i13);
        this.T = true;
    }

    public void i0(@o0 Rect rect) {
        h0(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void j0(int i10, int i11, int i12, int i13) {
        if (this.f79563i == null) {
            this.f79563i = new Rect(i10, i11, i12, i13);
            this.T = true;
        }
        if (f0(this.f79563i, i10, i11, i12, i13)) {
            return;
        }
        this.f79563i.set(i10, i11, i12, i13);
        this.T = true;
    }

    public void k(@o0 Canvas canvas) {
        int iSave = canvas.save();
        if (this.I == null || this.f79565j.width() <= 0.0f || this.f79565j.height() <= 0.0f) {
            return;
        }
        this.U.setTextSize(this.M);
        float f10 = this.f79589v;
        float f11 = this.f79591w;
        float f12 = this.L;
        if (f12 != 1.0f && !this.f79551c) {
            canvas.scale(f12, f12, f10, f11);
        }
        if (U0() && V0() && (!this.f79551c || this.f79549b > this.f79555e)) {
            l(canvas, this.f79589v - this.f79566j0.getLineStart(0), f11);
        } else {
            canvas.translate(f10, f11);
            this.f79566j0.draw(canvas);
        }
        canvas.restoreToCount(iSave);
    }

    public void k0(int i10) {
        if (i10 != this.f79578p0) {
            this.f79578p0 = i10;
            e0(false);
        }
    }

    public void l0(int i10) {
        com.google.android.material.resources.d dVar = new com.google.android.material.resources.d(this.f79547a.getContext(), i10);
        if (dVar.k() != null) {
            this.f79577p = dVar.k();
        }
        if (dVar.l() != 0.0f) {
            this.f79573n = dVar.l();
        }
        ColorStateList colorStateList = dVar.f80257c;
        if (colorStateList != null) {
            this.f79550b0 = colorStateList;
        }
        this.Z = dVar.f80263i;
        this.f79548a0 = dVar.f80264j;
        this.Y = dVar.f80265k;
        this.f79560g0 = dVar.f80267m;
        com.google.android.material.resources.a aVar = this.F;
        if (aVar != null) {
            aVar.c();
        }
        this.F = new com.google.android.material.resources.a(new a(), dVar.e());
        dVar.h(this.f79547a.getContext(), this.F);
        e0(false);
    }

    public float m() {
        R(this.V);
        return this.V.descent() + (-this.V.ascent());
    }

    public float n() {
        R(this.V);
        return -this.V.ascent();
    }

    public void n0(ColorStateList colorStateList) {
        if (this.f79577p != colorStateList) {
            this.f79577p = colorStateList;
            e0(false);
        }
    }

    public void o(@o0 RectF rectF, int i10, int i11) {
        this.J = f(this.H);
        rectF.left = Math.max(s(i10, i11), this.f79561h.left);
        rectF.top = this.f79561h.top;
        rectF.right = Math.min(t(rectF, i10, i11), this.f79561h.right);
        rectF.bottom = r() + this.f79561h.top;
        if (this.f79566j0 == null || V0()) {
            return;
        }
        float lineWidth = (this.f79573n / this.f79571m) * this.f79566j0.getLineWidth(r4.getLineCount() - 1);
        if (this.J) {
            rectF.left = rectF.right - lineWidth;
        } else {
            rectF.right = rectF.left + lineWidth;
        }
    }

    public void o0(int i10) {
        if (this.f79569l != i10) {
            this.f79569l = i10;
            e0(false);
        }
    }

    public ColorStateList p() {
        return this.f79577p;
    }

    public void p0(float f10) {
        if (this.f79573n != f10) {
            this.f79573n = f10;
            e0(false);
        }
    }

    public int q() {
        return this.f79569l;
    }

    public void q0(Typeface typeface) {
        if (r0(typeface)) {
            e0(false);
        }
    }

    public float r() {
        int i10 = this.f79588u0;
        return i10 != -1 ? i10 : n();
    }

    public void s0(int i10) {
        this.f79557f = i10;
    }

    public void t0(int i10, int i11, int i12, int i13) {
        u0(i10, i11, i12, i13, true);
    }

    public float u() {
        return this.f79573n;
    }

    public void u0(int i10, int i11, int i12, int i13, boolean z10) {
        if (f0(this.f79559g, i10, i11, i12, i13) && z10 == this.f79592w0) {
            return;
        }
        this.f79559g.set(i10, i11, i12, i13);
        this.T = true;
        this.f79592w0 = z10;
    }

    public Typeface v() {
        Typeface typeface = this.f79593x;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public void v0(@o0 Rect rect) {
        u0(rect.left, rect.top, rect.right, rect.bottom, true);
    }

    @androidx.annotation.l
    public int w() {
        return x(this.f79577p);
    }

    public void w0(float f10) {
        if (this.f79562h0 != f10) {
            this.f79562h0 = f10;
            e0(false);
        }
    }

    public void x0(int i10) {
        if (i10 != this.f79576o0) {
            this.f79576o0 = i10;
            e0(false);
        }
    }

    public void y0(int i10) {
        com.google.android.material.resources.d dVar = new com.google.android.material.resources.d(this.f79547a.getContext(), i10);
        if (dVar.k() != null) {
            this.f79575o = dVar.k();
        }
        if (dVar.l() != 0.0f) {
            this.f79571m = dVar.l();
        }
        ColorStateList colorStateList = dVar.f80257c;
        if (colorStateList != null) {
            this.f79558f0 = colorStateList;
        }
        this.f79554d0 = dVar.f80263i;
        this.f79556e0 = dVar.f80264j;
        this.f79552c0 = dVar.f80265k;
        this.f79562h0 = dVar.f80267m;
        com.google.android.material.resources.a aVar = this.E;
        if (aVar != null) {
            aVar.c();
        }
        this.E = new com.google.android.material.resources.a(new C0838b(), dVar.e());
        dVar.h(this.f79547a.getContext(), this.E);
        e0(false);
    }

    public int z() {
        return this.f79579q;
    }
}