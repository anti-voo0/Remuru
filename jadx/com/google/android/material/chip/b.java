package com.google.android.material.chip;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.annotation.f;
import androidx.annotation.g1;
import androidx.annotation.h1;
import androidx.annotation.l;
import androidx.annotation.n;
import androidx.annotation.o0;
import androidx.annotation.o1;
import androidx.annotation.q;
import androidx.annotation.q0;
import androidx.annotation.r;
import androidx.annotation.u0;
import androidx.annotation.v;
import androidx.core.content.e;
import androidx.core.graphics.drawable.i;
import androidx.core.graphics.h;
import com.google.android.material.animation.j;
import com.google.android.material.focus.FocusRingDrawable;
import com.google.android.material.internal.c0;
import com.google.android.material.internal.g0;
import com.google.android.material.internal.z;
import com.google.android.material.resources.c;
import com.google.android.material.resources.d;
import com.google.android.material.shape.k;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import k5.a;

/* JADX INFO: compiled from: ChipDrawable.java */
/* JADX INFO: loaded from: classes4.dex */
public class b extends k implements i, Drawable.Callback, z.b {
    private static final boolean B3 = false;
    private static final int E3 = 24;

    @q0
    private Drawable A2;
    private boolean A3;

    @q0
    private ColorStateList B2;
    private float C2;
    private boolean D2;
    private boolean E2;

    @q0
    private Drawable F2;

    @q0
    private Drawable G2;

    @q0
    private ColorStateList H2;
    private float I2;

    @q0
    private CharSequence J2;
    private boolean K2;
    private boolean L2;

    @q0
    private Drawable M2;

    @q0
    private ColorStateList N2;

    @q0
    private j O2;

    @q0
    private j P2;
    private float Q1;
    private float Q2;
    private float R2;
    private float S2;
    private float T2;
    private float U2;
    private float V2;
    private float W2;
    private float X2;

    @o0
    private final Context Y2;

    @q0
    private ColorStateList Z;
    private final Paint Z2;

    /* JADX INFO: renamed from: a3, reason: collision with root package name */
    @q0
    private final Paint f78586a3;

    /* JADX INFO: renamed from: b3, reason: collision with root package name */
    private final Paint.FontMetrics f78587b3;

    /* JADX INFO: renamed from: c3, reason: collision with root package name */
    private final RectF f78588c3;

    /* JADX INFO: renamed from: d3, reason: collision with root package name */
    private final PointF f78589d3;

    /* JADX INFO: renamed from: e3, reason: collision with root package name */
    private final Path f78590e3;

    /* JADX INFO: renamed from: f3, reason: collision with root package name */
    @o0
    private final z f78591f3;

    /* JADX INFO: renamed from: g3, reason: collision with root package name */
    @l
    private int f78592g3;

    /* JADX INFO: renamed from: h3, reason: collision with root package name */
    @l
    private int f78593h3;

    /* JADX INFO: renamed from: i3, reason: collision with root package name */
    @l
    private int f78594i3;

    /* JADX INFO: renamed from: j3, reason: collision with root package name */
    @l
    private int f78595j3;

    /* JADX INFO: renamed from: k3, reason: collision with root package name */
    @l
    private int f78596k3;

    /* JADX INFO: renamed from: l3, reason: collision with root package name */
    @l
    private int f78597l3;

    /* JADX INFO: renamed from: m3, reason: collision with root package name */
    private boolean f78598m3;

    /* JADX INFO: renamed from: n3, reason: collision with root package name */
    @l
    private int f78599n3;

    /* JADX INFO: renamed from: o3, reason: collision with root package name */
    private int f78600o3;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @q0
    private ColorStateList f78601p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private float f78602p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    @q0
    private ColorStateList f78603p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    @q0
    private ColorFilter f78604p3;

    /* JADX INFO: renamed from: q3, reason: collision with root package name */
    @q0
    private PorterDuffColorFilter f78605q3;

    /* JADX INFO: renamed from: r3, reason: collision with root package name */
    @q0
    private ColorStateList f78606r3;

    /* JADX INFO: renamed from: s3, reason: collision with root package name */
    @q0
    private PorterDuff.Mode f78607s3;

    /* JADX INFO: renamed from: t3, reason: collision with root package name */
    private int[] f78608t3;

    /* JADX INFO: renamed from: u3, reason: collision with root package name */
    private boolean f78609u3;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    @q0
    private ColorStateList f78610v3;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    private float f78611w2;

    /* JADX INFO: renamed from: w3, reason: collision with root package name */
    @o0
    private WeakReference<a> f78612w3;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    @q0
    private ColorStateList f78613x2;

    /* JADX INFO: renamed from: x3, reason: collision with root package name */
    private TextUtils.TruncateAt f78614x3;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    @q0
    private CharSequence f78615y2;

    /* JADX INFO: renamed from: y3, reason: collision with root package name */
    private boolean f78616y3;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    private boolean f78617z2;

    /* JADX INFO: renamed from: z3, reason: collision with root package name */
    private int f78618z3;
    private static final String D3 = "http://schemas.android.com/apk/res-auto";
    private static final int[] C3 = {R.attr.state_enabled};
    private static final ShapeDrawable F3 = new ShapeDrawable(new OvalShape());

    /* JADX INFO: compiled from: ChipDrawable.java */
    public interface a {
        void d();
    }

    private b(@o0 Context context, AttributeSet attributeSet, @f int i10, @h1 int i11) {
        super(context, attributeSet, i10, i11);
        this.Q1 = -1.0f;
        this.Z2 = new Paint(1);
        this.f78587b3 = new Paint.FontMetrics();
        this.f78588c3 = new RectF();
        this.f78589d3 = new PointF();
        this.f78590e3 = new Path();
        this.f78600o3 = 255;
        this.f78607s3 = PorterDuff.Mode.SRC_IN;
        this.f78612w3 = new WeakReference<>(null);
        m0(context);
        this.Y2 = context;
        z zVar = new z(this);
        this.f78591f3 = zVar;
        this.f78615y2 = "";
        zVar.g().density = context.getResources().getDisplayMetrics().density;
        this.f78586a3 = null;
        int[] iArr = C3;
        setState(iArr);
        D3(iArr);
        this.f78616y3 = true;
        F3.setTint(-1);
    }

    private void A1(@o0 Canvas canvas, @o0 Rect rect) {
        if (l4()) {
            m1(rect, this.f78588c3);
            RectF rectF = this.f78588c3;
            float f10 = rectF.left;
            float f11 = rectF.top;
            canvas.translate(f10, f11);
            this.A2.setBounds(0, 0, (int) this.f78588c3.width(), (int) this.f78588c3.height());
            this.A2.draw(canvas);
            canvas.translate(-f10, -f11);
        }
    }

    private void B1(@o0 Canvas canvas, @o0 Rect rect) {
        if (this.f78611w2 <= 0.0f || this.A3) {
            return;
        }
        this.Z2.setColor(this.f78595j3);
        this.Z2.setStyle(Paint.Style.STROKE);
        if (!this.A3) {
            this.Z2.setColorFilter(q2());
        }
        RectF rectF = this.f78588c3;
        float f10 = rect.left;
        float f11 = this.f78611w2;
        rectF.set((f11 / 2.0f) + f10, (f11 / 2.0f) + rect.top, rect.right - (f11 / 2.0f), rect.bottom - (f11 / 2.0f));
        float f12 = this.Q1 - (this.f78611w2 / 2.0f);
        canvas.drawRoundRect(this.f78588c3, f12, f12, this.Z2);
    }

    private void C1(@o0 Canvas canvas, @o0 Rect rect) {
        if (this.A3) {
            return;
        }
        this.Z2.setColor(this.f78592g3);
        this.Z2.setStyle(Paint.Style.FILL);
        this.f78588c3.set(rect);
        canvas.drawRoundRect(this.f78588c3, K1(), K1(), this.Z2);
    }

    private static boolean C2(@q0 ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    private void D1(@o0 Canvas canvas, @o0 Rect rect) {
        if (m4()) {
            p1(rect, this.f78588c3);
            RectF rectF = this.f78588c3;
            float f10 = rectF.left;
            float f11 = rectF.top;
            canvas.translate(f10, f11);
            this.F2.setBounds(0, 0, (int) this.f78588c3.width(), (int) this.f78588c3.height());
            this.G2.setBounds(this.F2.getBounds());
            this.G2.jumpToCurrentState();
            this.G2.draw(canvas);
            canvas.translate(-f10, -f11);
        }
    }

    private static boolean D2(@q0 Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    private void E1(@o0 Canvas canvas, @o0 Rect rect) {
        this.Z2.setColor(this.f78596k3);
        this.Z2.setStyle(Paint.Style.FILL);
        this.f78588c3.set(rect);
        if (!this.A3) {
            canvas.drawRoundRect(this.f78588c3, K1(), K1(), this.Z2);
        } else {
            m(new RectF(rect), this.f78590e3);
            super.z(canvas, this.Z2, this.f78590e3, E());
        }
    }

    private static boolean E2(@q0 d dVar) {
        return (dVar == null || dVar.k() == null || !dVar.k().isStateful()) ? false : true;
    }

    private void F1(@o0 Canvas canvas, @o0 Rect rect) {
        Canvas canvas2;
        Paint paint = this.f78586a3;
        if (paint != null) {
            paint.setColor(h.D(-16777216, 127));
            canvas.drawRect(rect, this.f78586a3);
            if (l4() || k4()) {
                m1(rect, this.f78588c3);
                canvas.drawRect(this.f78588c3, this.f78586a3);
            }
            if (this.f78615y2 != null) {
                canvas2 = canvas;
                canvas2.drawLine(rect.left, rect.exactCenterY(), rect.right, rect.exactCenterY(), this.f78586a3);
            } else {
                canvas2 = canvas;
            }
            if (m4()) {
                p1(rect, this.f78588c3);
                canvas2.drawRect(this.f78588c3, this.f78586a3);
            }
            this.f78586a3.setColor(h.D(-65536, 127));
            o1(rect, this.f78588c3);
            canvas2.drawRect(this.f78588c3, this.f78586a3);
            this.f78586a3.setColor(h.D(-16711936, 127));
            q1(rect, this.f78588c3);
            canvas2.drawRect(this.f78588c3, this.f78586a3);
        }
    }

    private void F2(@q0 AttributeSet attributeSet, @f int i10, @h1 int i11) {
        TypedArray typedArrayK = c0.k(this.Y2, attributeSet, a.o.B1, i10, i11, new int[0]);
        this.A3 = typedArrayK.hasValue(a.o.f106560p2);
        r3(c.a(this.Y2, typedArrayK, a.o.f106349b2));
        T2(c.a(this.Y2, typedArrayK, a.o.O1));
        j3(typedArrayK.getDimension(a.o.W1, 0.0f));
        if (typedArrayK.hasValue(a.o.P1)) {
            V2(typedArrayK.getDimension(a.o.P1, 0.0f));
        }
        n3(c.a(this.Y2, typedArrayK, a.o.Z1));
        p3(typedArrayK.getDimension(a.o.f106334a2, 0.0f));
        S3(c.a(this.Y2, typedArrayK, a.o.f106545o2));
        X3(typedArrayK.getText(a.o.H1));
        d dVarH = c.h(this.Y2, typedArrayK, a.o.C1);
        dVarH.q(typedArrayK.getDimension(a.o.D1, dVarH.l()));
        int i12 = a.o.f106485k2;
        int i13 = a.o.J1;
        if (!typedArrayK.hasValue(i12)) {
            i12 = i13;
        }
        if (typedArrayK.hasValue(i12)) {
            dVarH.f80259e = typedArrayK.getString(i12);
        }
        Y3(dVarH);
        int i14 = typedArrayK.getInt(a.o.F1, 0);
        if (i14 == 1) {
            J3(TextUtils.TruncateAt.START);
        } else if (i14 == 2) {
            J3(TextUtils.TruncateAt.MIDDLE);
        } else if (i14 == 3) {
            J3(TextUtils.TruncateAt.END);
        }
        i3(typedArrayK.getBoolean(a.o.V1, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            i3(typedArrayK.getBoolean(a.o.S1, false));
        }
        Z2(c.e(this.Y2, typedArrayK, a.o.R1));
        if (typedArrayK.hasValue(a.o.U1)) {
            f3(c.a(this.Y2, typedArrayK, a.o.U1));
        }
        d3(typedArrayK.getDimension(a.o.T1, -1.0f));
        H3(typedArrayK.getBoolean(a.o.f106455i2, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            H3(typedArrayK.getBoolean(a.o.f106379d2, false));
        }
        s3(c.e(this.Y2, typedArrayK, a.o.f106364c2));
        E3(c.a(this.Y2, typedArrayK, a.o.f106440h2));
        z3(typedArrayK.getDimension(a.o.f106410f2, 0.0f));
        J2(typedArrayK.getBoolean(a.o.I1, false));
        S2(typedArrayK.getBoolean(a.o.N1, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            S2(typedArrayK.getBoolean(a.o.L1, false));
        }
        L2(c.e(this.Y2, typedArrayK, a.o.K1));
        if (typedArrayK.hasValue(a.o.M1)) {
            P2(c.a(this.Y2, typedArrayK, a.o.M1));
        }
        V3(j.c(this.Y2, typedArrayK, a.o.f106590r2));
        L3(j.c(this.Y2, typedArrayK, a.o.f106500l2));
        l3(typedArrayK.getDimension(a.o.Y1, 0.0f));
        P3(typedArrayK.getDimension(a.o.f106530n2, 0.0f));
        N3(typedArrayK.getDimension(a.o.f106515m2, 0.0f));
        g4(typedArrayK.getDimension(a.o.f106620t2, 0.0f));
        c4(typedArrayK.getDimension(a.o.f106605s2, 0.0f));
        B3(typedArrayK.getDimension(a.o.f106425g2, 0.0f));
        w3(typedArrayK.getDimension(a.o.f106395e2, 0.0f));
        X2(typedArrayK.getDimension(a.o.Q1, 0.0f));
        R3(typedArrayK.getDimensionPixelSize(a.o.G1, Integer.MAX_VALUE));
        typedArrayK.recycle();
    }

    private void G1(@o0 Canvas canvas, @o0 Rect rect) {
        if (this.f78615y2 != null) {
            Paint.Align alignU1 = u1(rect, this.f78589d3);
            s1(rect, this.f78588c3);
            if (this.f78591f3.e() != null) {
                this.f78591f3.g().drawableState = getState();
                this.f78591f3.o(this.Y2);
            }
            this.f78591f3.g().setTextAlign(alignU1);
            int iSave = 0;
            boolean z10 = Math.round(this.f78591f3.h(m2().toString())) > Math.round(this.f78588c3.width());
            if (z10) {
                iSave = canvas.save();
                canvas.clipRect(this.f78588c3);
            }
            CharSequence charSequenceEllipsize = this.f78615y2;
            if (z10 && this.f78614x3 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.f78591f3.g(), this.f78588c3.width(), this.f78614x3);
            }
            CharSequence charSequence = charSequenceEllipsize;
            int length = charSequence.length();
            PointF pointF = this.f78589d3;
            canvas.drawText(charSequence, 0, length, pointF.x, pointF.y, this.f78591f3.g());
            if (z10) {
                canvas.restoreToCount(iSave);
            }
        }
    }

    private boolean H2(@o0 int[] iArr, @o0 int[] iArr2) {
        boolean z10;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList = this.Z;
        int iT = t(colorStateList != null ? colorStateList.getColorForState(iArr, this.f78592g3) : 0);
        boolean state = true;
        if (this.f78592g3 != iT) {
            this.f78592g3 = iT;
            zOnStateChange = true;
        }
        ColorStateList colorStateList2 = this.f78601p0;
        int iT2 = t(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.f78593h3) : 0);
        if (this.f78593h3 != iT2) {
            this.f78593h3 = iT2;
            zOnStateChange = true;
        }
        int iV = h.v(iT2, iT);
        if ((this.f78594i3 != iV) | (J() == null)) {
            this.f78594i3 = iV;
            D0(ColorStateList.valueOf(iV));
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.f78603p2;
        int colorForState = colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.f78595j3) : 0;
        if (this.f78595j3 != colorForState) {
            this.f78595j3 = colorForState;
            zOnStateChange = true;
        }
        int colorForState2 = (this.f78610v3 == null || !com.google.android.material.ripple.b.f(iArr)) ? 0 : this.f78610v3.getColorForState(iArr, this.f78596k3);
        if (this.f78596k3 != colorForState2) {
            this.f78596k3 = colorForState2;
            if (this.f78609u3) {
                zOnStateChange = true;
            }
        }
        int colorForState3 = (this.f78591f3.e() == null || this.f78591f3.e().k() == null) ? 0 : this.f78591f3.e().k().getColorForState(iArr, this.f78597l3);
        if (this.f78597l3 != colorForState3) {
            this.f78597l3 = colorForState3;
            zOnStateChange = true;
        }
        boolean z11 = s2(getState(), R.attr.state_checked) && this.K2;
        if (this.f78598m3 == z11 || this.M2 == null) {
            z10 = false;
        } else {
            float fN1 = n1();
            this.f78598m3 = z11;
            if (fN1 != n1()) {
                zOnStateChange = true;
                z10 = true;
            } else {
                z10 = false;
                zOnStateChange = true;
            }
        }
        ColorStateList colorStateList4 = this.f78606r3;
        int colorForState4 = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.f78599n3) : 0;
        if (this.f78599n3 != colorForState4) {
            this.f78599n3 = colorForState4;
            this.f78605q3 = com.google.android.material.drawable.d.o(this, this.f78606r3, this.f78607s3);
        } else {
            state = zOnStateChange;
        }
        if (D2(this.A2)) {
            state |= this.A2.setState(iArr);
        }
        if (D2(this.M2)) {
            state |= this.M2.setState(iArr);
        }
        if (D2(this.F2)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.F2.setState(iArr3);
        }
        if (D2(this.G2)) {
            state |= this.G2.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z10) {
            G2();
        }
        return state;
    }

    private float c2() {
        Drawable drawable = this.f78598m3 ? this.M2 : this.A2;
        float fCeil = this.C2;
        if (fCeil <= 0.0f && drawable != null) {
            fCeil = (float) Math.ceil(g0.i(this.Y2, 24));
            if (drawable.getIntrinsicHeight() <= fCeil) {
                return drawable.getIntrinsicHeight();
            }
        }
        return fCeil;
    }

    private float d2() {
        Drawable drawable = this.f78598m3 ? this.M2 : this.A2;
        float f10 = this.C2;
        return (f10 > 0.0f || drawable == null) ? f10 : drawable.getIntrinsicWidth();
    }

    private boolean k4() {
        return this.L2 && this.M2 != null && this.f78598m3;
    }

    private void l1(@q0 Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        drawable.setLayoutDirection(getLayoutDirection());
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.F2) {
            drawable.setTintList(this.H2);
            if (drawable.isStateful()) {
                drawable.setState(Z1());
                return;
            }
            return;
        }
        Drawable drawable2 = this.A2;
        if (drawable == drawable2 && this.D2) {
            drawable2.setTintList(this.B2);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    private boolean l4() {
        return this.f78617z2 && this.A2 != null;
    }

    private void m1(@o0 Rect rect, @o0 RectF rectF) {
        rectF.setEmpty();
        if (l4() || k4()) {
            float f10 = this.Q2 + this.R2;
            float fD2 = d2();
            if (getLayoutDirection() == 0) {
                float f11 = rect.left + f10;
                rectF.left = f11;
                rectF.right = f11 + fD2;
            } else {
                float f12 = rect.right - f10;
                rectF.right = f12;
                rectF.left = f12 - fD2;
            }
            float fC2 = c2();
            float fExactCenterY = rect.exactCenterY() - (fC2 / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + fC2;
        }
    }

    private boolean m4() {
        return this.E2 && this.F2 != null;
    }

    private void n4(@q0 Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    private void o1(@o0 Rect rect, @o0 RectF rectF) {
        rectF.set(rect);
        if (m4()) {
            float f10 = this.X2 + this.W2 + this.I2 + this.V2 + this.U2;
            if (getLayoutDirection() == 0) {
                rectF.right = rect.right - f10;
            } else {
                rectF.left = rect.left + f10;
            }
        }
    }

    private void o4() {
        this.f78610v3 = this.f78609u3 ? com.google.android.material.ripple.b.e(this.f78613x2) : null;
    }

    private void p1(@o0 Rect rect, @o0 RectF rectF) {
        rectF.setEmpty();
        if (m4()) {
            float f10 = this.X2 + this.W2;
            if (getLayoutDirection() == 0) {
                float f11 = rect.right - f10;
                rectF.right = f11;
                rectF.left = f11 - this.I2;
            } else {
                float f12 = rect.left + f10;
                rectF.left = f12;
                rectF.right = f12 + this.I2;
            }
            float fExactCenterY = rect.exactCenterY();
            float f13 = this.I2;
            float f14 = fExactCenterY - (f13 / 2.0f);
            rectF.top = f14;
            rectF.bottom = f14 + f13;
        }
    }

    private void p4() {
        RippleDrawable rippleDrawable = new RippleDrawable(com.google.android.material.ripple.b.e(k2()), this.F2, F3);
        FocusRingDrawable.H(this.Y2, rippleDrawable);
        this.G2 = rippleDrawable;
    }

    private void q1(@o0 Rect rect, @o0 RectF rectF) {
        rectF.setEmpty();
        if (m4()) {
            float f10 = this.X2 + this.W2 + this.I2 + this.V2 + this.U2;
            if (getLayoutDirection() == 0) {
                float f11 = rect.right;
                rectF.right = f11;
                rectF.left = f11 - f10;
            } else {
                int i10 = rect.left;
                rectF.left = i10;
                rectF.right = i10 + f10;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    @q0
    private ColorFilter q2() {
        ColorFilter colorFilter = this.f78604p3;
        return colorFilter != null ? colorFilter : this.f78605q3;
    }

    private void r3(@q0 ColorStateList colorStateList) {
        if (this.Z != colorStateList) {
            this.Z = colorStateList;
            onStateChange(getState());
        }
    }

    private void s1(@o0 Rect rect, @o0 RectF rectF) {
        rectF.setEmpty();
        if (this.f78615y2 != null) {
            float fN1 = this.Q2 + n1() + this.T2;
            float fR1 = this.X2 + r1() + this.U2;
            if (getLayoutDirection() == 0) {
                rectF.left = rect.left + fN1;
                rectF.right = rect.right - fR1;
            } else {
                rectF.left = rect.left + fR1;
                rectF.right = rect.right - fN1;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    private static boolean s2(@q0 int[] iArr, @f int i10) {
        if (iArr == null) {
            return false;
        }
        for (int i11 : iArr) {
            if (i11 == i10) {
                return true;
            }
        }
        return false;
    }

    private float t1() {
        this.f78591f3.g().getFontMetrics(this.f78587b3);
        Paint.FontMetrics fontMetrics = this.f78587b3;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    private boolean v1() {
        return this.L2 && this.M2 != null && this.K2;
    }

    @o0
    public static b w1(@o0 Context context, @q0 AttributeSet attributeSet, @f int i10, @h1 int i11) {
        b bVar = new b(context, attributeSet, i10, i11);
        bVar.F2(attributeSet, i10, i11);
        return bVar;
    }

    @o0
    public static b x1(@o0 Context context, @o1 int i10) {
        AttributeSet attributeSetK = com.google.android.material.drawable.d.k(context, i10, "chip");
        int styleAttribute = attributeSetK.getStyleAttribute();
        if (styleAttribute == 0) {
            styleAttribute = a.n.xj;
        }
        return w1(context, attributeSetK, a.c.f104407a1, styleAttribute);
    }

    private void y1(@o0 Canvas canvas, @o0 Rect rect) {
        if (k4()) {
            m1(rect, this.f78588c3);
            RectF rectF = this.f78588c3;
            float f10 = rectF.left;
            float f11 = rectF.top;
            canvas.translate(f10, f11);
            this.M2.setBounds(0, 0, (int) this.f78588c3.width(), (int) this.f78588c3.height());
            this.M2.draw(canvas);
            canvas.translate(-f10, -f11);
        }
    }

    private void z1(@o0 Canvas canvas, @o0 Rect rect) {
        if (this.A3) {
            return;
        }
        this.Z2.setColor(this.f78593h3);
        this.Z2.setStyle(Paint.Style.FILL);
        this.Z2.setColorFilter(q2());
        this.f78588c3.set(rect);
        canvas.drawRoundRect(this.f78588c3, K1(), K1(), this.Z2);
    }

    public boolean A2() {
        return this.E2;
    }

    public void A3(@q int i10) {
        z3(this.Y2.getResources().getDimension(i10));
    }

    boolean B2() {
        return this.A3;
    }

    public void B3(float f10) {
        if (this.V2 != f10) {
            this.V2 = f10;
            invalidateSelf();
            if (m4()) {
                G2();
            }
        }
    }

    public void C3(@q int i10) {
        B3(this.Y2.getResources().getDimension(i10));
    }

    public boolean D3(@o0 int[] iArr) {
        if (Arrays.equals(this.f78608t3, iArr)) {
            return false;
        }
        this.f78608t3 = iArr;
        if (m4()) {
            return H2(getState(), iArr);
        }
        return false;
    }

    public void E3(@q0 ColorStateList colorStateList) {
        if (this.H2 != colorStateList) {
            this.H2 = colorStateList;
            if (m4()) {
                this.F2.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void F3(@n int i10) {
        E3(e.getColorStateList(this.Y2, i10));
    }

    protected void G2() {
        a aVar = this.f78612w3.get();
        if (aVar != null) {
            aVar.d();
        }
    }

    public void G3(@androidx.annotation.h int i10) {
        H3(this.Y2.getResources().getBoolean(i10));
    }

    @q0
    public Drawable H1() {
        return this.M2;
    }

    public void H3(boolean z10) {
        if (this.E2 != z10) {
            boolean zM4 = m4();
            this.E2 = z10;
            boolean zM42 = m4();
            if (zM4 != zM42) {
                if (zM42) {
                    l1(this.F2);
                } else {
                    n4(this.F2);
                }
                invalidateSelf();
                G2();
            }
        }
    }

    @q0
    public ColorStateList I1() {
        return this.N2;
    }

    boolean I2(boolean z10) {
        if (this.F2 != null) {
            return D3(z10 ? new int[]{R.attr.state_pressed, R.attr.state_enabled} : C3);
        }
        return false;
    }

    public void I3(@q0 a aVar) {
        this.f78612w3 = new WeakReference<>(aVar);
    }

    @q0
    public ColorStateList J1() {
        return this.f78601p0;
    }

    public void J2(boolean z10) {
        if (this.K2 != z10) {
            this.K2 = z10;
            float fN1 = n1();
            if (!z10 && this.f78598m3) {
                this.f78598m3 = false;
            }
            float fN12 = n1();
            invalidateSelf();
            if (fN1 != fN12) {
                G2();
            }
        }
    }

    public void J3(@q0 TextUtils.TruncateAt truncateAt) {
        this.f78614x3 = truncateAt;
    }

    public float K1() {
        return this.A3 ? f0() : this.Q1;
    }

    public void K2(@androidx.annotation.h int i10) {
        J2(this.Y2.getResources().getBoolean(i10));
    }

    public void K3(@q0 String str) {
        d dVarN2 = n2();
        if (dVarN2 != null) {
            dVarN2.o(str);
        }
    }

    public float L1() {
        return this.X2;
    }

    public void L2(@q0 Drawable drawable) {
        if (this.M2 != drawable) {
            float fN1 = n1();
            this.M2 = drawable;
            float fN12 = n1();
            n4(this.M2);
            l1(this.M2);
            invalidateSelf();
            if (fN1 != fN12) {
                G2();
            }
        }
    }

    public void L3(@q0 j jVar) {
        this.P2 = jVar;
    }

    @q0
    public Drawable M1() {
        Drawable drawable = this.A2;
        if (drawable != null) {
            return androidx.core.graphics.drawable.c.q(drawable);
        }
        return null;
    }

    @Deprecated
    public void M2(boolean z10) {
        S2(z10);
    }

    public void M3(@androidx.annotation.b int i10) {
        L3(j.d(this.Y2, i10));
    }

    public float N1() {
        return this.C2;
    }

    @Deprecated
    public void N2(@androidx.annotation.h int i10) {
        S2(this.Y2.getResources().getBoolean(i10));
    }

    public void N3(float f10) {
        if (this.S2 != f10) {
            float fN1 = n1();
            this.S2 = f10;
            float fN12 = n1();
            invalidateSelf();
            if (fN1 != fN12) {
                G2();
            }
        }
    }

    @q0
    public ColorStateList O1() {
        return this.B2;
    }

    public void O2(@v int i10) {
        L2(e.a.b(this.Y2, i10));
    }

    public void O3(@q int i10) {
        N3(this.Y2.getResources().getDimension(i10));
    }

    public float P1() {
        return this.f78602p1;
    }

    public void P2(@q0 ColorStateList colorStateList) {
        if (this.N2 != colorStateList) {
            this.N2 = colorStateList;
            if (v1()) {
                this.M2.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void P3(float f10) {
        if (this.R2 != f10) {
            float fN1 = n1();
            this.R2 = f10;
            float fN12 = n1();
            invalidateSelf();
            if (fN1 != fN12) {
                G2();
            }
        }
    }

    public float Q1() {
        return this.Q2;
    }

    public void Q2(@n int i10) {
        P2(e.getColorStateList(this.Y2, i10));
    }

    public void Q3(@q int i10) {
        P3(this.Y2.getResources().getDimension(i10));
    }

    @q0
    public ColorStateList R1() {
        return this.f78603p2;
    }

    public void R2(@androidx.annotation.h int i10) {
        S2(this.Y2.getResources().getBoolean(i10));
    }

    public void R3(@u0 int i10) {
        this.f78618z3 = i10;
    }

    public float S1() {
        return this.f78611w2;
    }

    public void S2(boolean z10) {
        if (this.L2 != z10) {
            boolean zK4 = k4();
            this.L2 = z10;
            boolean zK42 = k4();
            if (zK4 != zK42) {
                if (zK42) {
                    l1(this.M2);
                } else {
                    n4(this.M2);
                }
                invalidateSelf();
                G2();
            }
        }
    }

    public void S3(@q0 ColorStateList colorStateList) {
        if (this.f78613x2 != colorStateList) {
            this.f78613x2 = colorStateList;
            o4();
            onStateChange(getState());
        }
    }

    public void T1(@o0 RectF rectF) {
        o1(getBounds(), rectF);
    }

    public void T2(@q0 ColorStateList colorStateList) {
        if (this.f78601p0 != colorStateList) {
            this.f78601p0 = colorStateList;
            onStateChange(getState());
        }
    }

    public void T3(@n int i10) {
        S3(e.getColorStateList(this.Y2, i10));
    }

    @q0
    public Drawable U1() {
        Drawable drawable = this.F2;
        if (drawable != null) {
            return androidx.core.graphics.drawable.c.q(drawable);
        }
        return null;
    }

    public void U2(@n int i10) {
        T2(e.getColorStateList(this.Y2, i10));
    }

    void U3(boolean z10) {
        this.f78616y3 = z10;
    }

    @q0
    public CharSequence V1() {
        return this.J2;
    }

    @Deprecated
    public void V2(float f10) {
        if (this.Q1 != f10) {
            this.Q1 = f10;
            n(f().a(f10));
        }
    }

    public void V3(@q0 j jVar) {
        this.O2 = jVar;
    }

    public float W1() {
        return this.W2;
    }

    @Deprecated
    public void W2(@q int i10) {
        V2(this.Y2.getResources().getDimension(i10));
    }

    public void W3(@androidx.annotation.b int i10) {
        V3(j.d(this.Y2, i10));
    }

    public float X1() {
        return this.I2;
    }

    public void X2(float f10) {
        if (this.X2 != f10) {
            this.X2 = f10;
            invalidateSelf();
            G2();
        }
    }

    public void X3(@q0 CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (TextUtils.equals(this.f78615y2, charSequence)) {
            return;
        }
        this.f78615y2 = charSequence;
        this.f78591f3.n(true);
        invalidateSelf();
        G2();
    }

    public float Y1() {
        return this.V2;
    }

    public void Y2(@q int i10) {
        X2(this.Y2.getResources().getDimension(i10));
    }

    public void Y3(@q0 d dVar) {
        this.f78591f3.l(dVar, this.Y2);
    }

    @o0
    public int[] Z1() {
        return this.f78608t3;
    }

    public void Z2(@q0 Drawable drawable) {
        Drawable drawableM1 = M1();
        if (drawableM1 != drawable) {
            float fN1 = n1();
            this.A2 = drawable != null ? drawable.mutate() : null;
            float fN12 = n1();
            n4(drawableM1);
            if (l4()) {
                l1(this.A2);
            }
            invalidateSelf();
            if (fN1 != fN12) {
                G2();
            }
        }
    }

    public void Z3(@h1 int i10) {
        Y3(new d(this.Y2, i10));
    }

    @Override // com.google.android.material.internal.z.b
    public void a() {
        G2();
        invalidateSelf();
    }

    @q0
    public ColorStateList a2() {
        return this.H2;
    }

    @Deprecated
    public void a3(boolean z10) {
        i3(z10);
    }

    public void a4(@l int i10) {
        b4(ColorStateList.valueOf(i10));
    }

    public void b2(@o0 RectF rectF) {
        q1(getBounds(), rectF);
    }

    @Deprecated
    public void b3(@androidx.annotation.h int i10) {
        h3(i10);
    }

    public void b4(@q0 ColorStateList colorStateList) {
        d dVarN2 = n2();
        if (dVarN2 != null) {
            dVarN2.p(colorStateList);
            invalidateSelf();
        }
    }

    public void c3(@v int i10) {
        Z2(e.a.b(this.Y2, i10));
    }

    public void c4(float f10) {
        if (this.U2 != f10) {
            this.U2 = f10;
            invalidateSelf();
            G2();
        }
    }

    public void d3(float f10) {
        if (this.C2 != f10) {
            float fN1 = n1();
            this.C2 = f10;
            float fN12 = n1();
            invalidateSelf();
            if (fN1 != fN12) {
                G2();
            }
        }
    }

    public void d4(@q int i10) {
        c4(this.Y2.getResources().getDimension(i10));
    }

    @Override // com.google.android.material.shape.k, android.graphics.drawable.Drawable
    public void draw(@o0 Canvas canvas) {
        Canvas canvas2;
        int iSaveLayerAlpha;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || getAlpha() == 0) {
            return;
        }
        int i10 = this.f78600o3;
        if (i10 < 255) {
            canvas2 = canvas;
            iSaveLayerAlpha = canvas2.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, i10);
        } else {
            canvas2 = canvas;
            iSaveLayerAlpha = 0;
        }
        C1(canvas2, bounds);
        z1(canvas2, bounds);
        if (this.A3) {
            super.draw(canvas2);
        }
        B1(canvas2, bounds);
        E1(canvas2, bounds);
        A1(canvas2, bounds);
        y1(canvas2, bounds);
        if (this.f78616y3) {
            G1(canvas2, bounds);
        }
        D1(canvas2, bounds);
        F1(canvas2, bounds);
        if (this.f78600o3 < 255) {
            canvas2.restoreToCount(iSaveLayerAlpha);
        }
    }

    public TextUtils.TruncateAt e2() {
        return this.f78614x3;
    }

    public void e3(@q int i10) {
        d3(this.Y2.getResources().getDimension(i10));
    }

    public void e4(@g1 int i10) {
        X3(this.Y2.getResources().getString(i10));
    }

    @q0
    public String f2() {
        d dVarN2 = n2();
        if (dVarN2 != null) {
            return dVarN2.i();
        }
        return null;
    }

    public void f3(@q0 ColorStateList colorStateList) {
        this.D2 = true;
        if (this.B2 != colorStateList) {
            this.B2 = colorStateList;
            if (l4()) {
                this.A2.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void f4(@r float f10) {
        d dVarN2 = n2();
        if (dVarN2 != null) {
            dVarN2.q(f10);
            this.f78591f3.g().setTextSize(f10);
            a();
        }
    }

    @q0
    public j g2() {
        return this.P2;
    }

    public void g3(@n int i10) {
        f3(e.getColorStateList(this.Y2, i10));
    }

    public void g4(float f10) {
        if (this.T2 != f10) {
            this.T2 = f10;
            invalidateSelf();
            G2();
        }
    }

    @Override // com.google.android.material.shape.k, android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f78600o3;
    }

    @Override // android.graphics.drawable.Drawable
    @q0
    public ColorFilter getColorFilter() {
        return this.f78604p3;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.f78602p1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.min(Math.round(this.f78591f3.h(m2().toString()) + this.Q2 + n1() + this.T2 + this.U2 + r1() + this.X2), this.f78618z3);
    }

    @Override // com.google.android.material.shape.k, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // com.google.android.material.shape.k, android.graphics.drawable.Drawable
    public void getOutline(@o0 Outline outline) {
        Outline outline2;
        if (this.A3) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline2 = outline;
            outline2.setRoundRect(0, 0, getIntrinsicWidth(), getIntrinsicHeight(), this.Q1);
        } else {
            outline.setRoundRect(bounds, this.Q1);
            outline2 = outline;
        }
        outline2.setAlpha(getAlpha() / 255.0f);
    }

    public float h2() {
        return this.S2;
    }

    public void h3(@androidx.annotation.h int i10) {
        i3(this.Y2.getResources().getBoolean(i10));
    }

    public void h4(@q int i10) {
        g4(this.Y2.getResources().getDimension(i10));
    }

    public float i2() {
        return this.R2;
    }

    public void i3(boolean z10) {
        if (this.f78617z2 != z10) {
            boolean zL4 = l4();
            this.f78617z2 = z10;
            boolean zL42 = l4();
            if (zL4 != zL42) {
                if (zL42) {
                    l1(this.A2);
                } else {
                    n4(this.A2);
                }
                invalidateSelf();
                G2();
            }
        }
    }

    public void i4(boolean z10) {
        if (this.f78609u3 != z10) {
            this.f78609u3 = z10;
            o4();
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@o0 Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // com.google.android.material.shape.k, android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (C2(this.Z) || C2(this.f78601p0) || C2(this.f78603p2)) {
            return true;
        }
        return (this.f78609u3 && C2(this.f78610v3)) || E2(this.f78591f3.e()) || v1() || D2(this.A2) || D2(this.M2) || C2(this.f78606r3);
    }

    @u0
    public int j2() {
        return this.f78618z3;
    }

    public void j3(float f10) {
        if (this.f78602p1 != f10) {
            this.f78602p1 = f10;
            invalidateSelf();
            G2();
        }
    }

    boolean j4() {
        return this.f78616y3;
    }

    @q0
    public ColorStateList k2() {
        return this.f78613x2;
    }

    public void k3(@q int i10) {
        j3(this.Y2.getResources().getDimension(i10));
    }

    @q0
    public j l2() {
        return this.O2;
    }

    public void l3(float f10) {
        if (this.Q2 != f10) {
            this.Q2 = f10;
            invalidateSelf();
            G2();
        }
    }

    @q0
    public CharSequence m2() {
        return this.f78615y2;
    }

    public void m3(@q int i10) {
        l3(this.Y2.getResources().getDimension(i10));
    }

    float n1() {
        if (l4() || k4()) {
            return this.R2 + d2() + this.S2;
        }
        return 0.0f;
    }

    @q0
    public d n2() {
        return this.f78591f3.e();
    }

    public void n3(@q0 ColorStateList colorStateList) {
        if (this.f78603p2 != colorStateList) {
            this.f78603p2 = colorStateList;
            if (this.A3) {
                X0(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public float o2() {
        return this.U2;
    }

    public void o3(@n int i10) {
        n3(e.getColorStateList(this.Y2, i10));
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i10) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i10);
        if (l4()) {
            zOnLayoutDirectionChanged |= this.A2.setLayoutDirection(i10);
        }
        if (k4()) {
            zOnLayoutDirectionChanged |= this.M2.setLayoutDirection(i10);
        }
        if (m4()) {
            zOnLayoutDirectionChanged |= this.F2.setLayoutDirection(i10);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i10) {
        boolean zOnLevelChange = super.onLevelChange(i10);
        if (l4()) {
            zOnLevelChange |= this.A2.setLevel(i10);
        }
        if (k4()) {
            zOnLevelChange |= this.M2.setLevel(i10);
        }
        if (m4()) {
            zOnLevelChange |= this.F2.setLevel(i10);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // com.google.android.material.shape.k, android.graphics.drawable.Drawable, com.google.android.material.internal.z.b
    public boolean onStateChange(@o0 int[] iArr) {
        if (this.A3) {
            super.onStateChange(iArr);
        }
        return H2(iArr, Z1());
    }

    public float p2() {
        return this.T2;
    }

    public void p3(float f10) {
        if (this.f78611w2 != f10) {
            this.f78611w2 = f10;
            this.Z2.setStrokeWidth(f10);
            if (this.A3) {
                super.a1(f10);
            }
            invalidateSelf();
        }
    }

    public void q3(@q int i10) {
        p3(this.Y2.getResources().getDimension(i10));
    }

    float r1() {
        if (m4()) {
            return this.V2 + this.I2 + this.W2;
        }
        return 0.0f;
    }

    public boolean r2() {
        return this.f78609u3;
    }

    public void s3(@q0 Drawable drawable) {
        Drawable drawableU1 = U1();
        if (drawableU1 != drawable) {
            float fR1 = r1();
            this.F2 = drawable != null ? drawable.mutate() : null;
            p4();
            float fR12 = r1();
            n4(drawableU1);
            if (m4()) {
                l1(this.F2);
            }
            invalidateSelf();
            if (fR1 != fR12) {
                G2();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(@o0 Drawable drawable, @o0 Runnable runnable, long j10) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j10);
        }
    }

    @Override // com.google.android.material.shape.k, android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (this.f78600o3 != i10) {
            this.f78600o3 = i10;
            invalidateSelf();
        }
    }

    @Override // com.google.android.material.shape.k, android.graphics.drawable.Drawable
    public void setColorFilter(@q0 ColorFilter colorFilter) {
        if (this.f78604p3 != colorFilter) {
            this.f78604p3 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // com.google.android.material.shape.k, android.graphics.drawable.Drawable, androidx.core.graphics.drawable.i
    public void setTintList(@q0 ColorStateList colorStateList) {
        if (this.f78606r3 != colorStateList) {
            this.f78606r3 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // com.google.android.material.shape.k, android.graphics.drawable.Drawable, androidx.core.graphics.drawable.i
    public void setTintMode(@o0 PorterDuff.Mode mode) {
        if (this.f78607s3 != mode) {
            this.f78607s3 = mode;
            this.f78605q3 = com.google.android.material.drawable.d.o(this, this.f78606r3, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        boolean visible = super.setVisible(z10, z11);
        if (l4()) {
            visible |= this.A2.setVisible(z10, z11);
        }
        if (k4()) {
            visible |= this.M2.setVisible(z10, z11);
        }
        if (m4()) {
            visible |= this.F2.setVisible(z10, z11);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    public boolean t2() {
        return this.K2;
    }

    public void t3(@q0 CharSequence charSequence) {
        if (this.J2 != charSequence) {
            this.J2 = androidx.core.text.a.c().m(charSequence);
            invalidateSelf();
        }
    }

    @o0
    Paint.Align u1(@o0 Rect rect, @o0 PointF pointF) {
        pointF.set(0.0f, 0.0f);
        Paint.Align align = Paint.Align.LEFT;
        if (this.f78615y2 != null) {
            float fN1 = this.Q2 + n1() + this.T2;
            if (getLayoutDirection() == 0) {
                pointF.x = rect.left + fN1;
            } else {
                pointF.x = rect.right - fN1;
                align = Paint.Align.RIGHT;
            }
            pointF.y = rect.centerY() - t1();
        }
        return align;
    }

    @Deprecated
    public boolean u2() {
        return v2();
    }

    @Deprecated
    public void u3(boolean z10) {
        H3(z10);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(@o0 Drawable drawable, @o0 Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public boolean v2() {
        return this.L2;
    }

    @Deprecated
    public void v3(@androidx.annotation.h int i10) {
        G3(i10);
    }

    @Deprecated
    public boolean w2() {
        return x2();
    }

    public void w3(float f10) {
        if (this.W2 != f10) {
            this.W2 = f10;
            invalidateSelf();
            if (m4()) {
                G2();
            }
        }
    }

    public boolean x2() {
        return this.f78617z2;
    }

    public void x3(@q int i10) {
        w3(this.Y2.getResources().getDimension(i10));
    }

    @Deprecated
    public boolean y2() {
        return A2();
    }

    public void y3(@v int i10) {
        s3(e.a.b(this.Y2, i10));
    }

    public boolean z2() {
        return D2(this.F2);
    }

    public void z3(float f10) {
        if (this.I2 != f10) {
            this.I2 = f10;
            invalidateSelf();
            if (m4()) {
                G2();
            }
        }
    }
}