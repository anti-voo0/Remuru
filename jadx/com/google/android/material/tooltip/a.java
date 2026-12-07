package com.google.android.material.tooltip;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.c1;
import androidx.annotation.f;
import androidx.annotation.g1;
import androidx.annotation.h1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.u0;
import androidx.annotation.x;
import androidx.core.graphics.h;
import com.google.android.material.color.u;
import com.google.android.material.internal.c0;
import com.google.android.material.internal.z;
import com.google.android.material.resources.c;
import com.google.android.material.resources.d;
import com.google.android.material.shape.j;
import com.google.android.material.shape.k;
import com.google.android.material.shape.n;
import com.google.android.material.shape.r;
import k5.a;

/* JADX INFO: compiled from: TooltipDrawable.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public class a extends k implements z.b {

    @h1
    private static final int J2 = a.n.gl;

    @f
    private static final int K2 = a.c.Re;
    private int A2;
    private boolean B2;
    private int C2;
    private int D2;
    private float E2;
    private float F2;
    private float G2;
    private float H2;
    private float I2;

    @o0
    private final z Q1;

    @q0
    private CharSequence Z;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @o0
    private final Context f81448p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    @q0
    private final Paint.FontMetrics f81449p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    @o0
    private final View.OnLayoutChangeListener f81450p2;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    @o0
    private final Rect f81451w2;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private int f81452x2;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private int f81453y2;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    private int f81454z2;

    /* JADX INFO: renamed from: com.google.android.material.tooltip.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TooltipDrawable.java */
    class ViewOnLayoutChangeListenerC0845a implements View.OnLayoutChangeListener {
        ViewOnLayoutChangeListenerC0845a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            a.this.O1(view);
        }
    }

    private a(@o0 Context context, AttributeSet attributeSet, @f int i10, @h1 int i11) {
        super(context, attributeSet, i10, i11);
        this.f81449p1 = new Paint.FontMetrics();
        z zVar = new z(this);
        this.Q1 = zVar;
        this.f81450p2 = new ViewOnLayoutChangeListenerC0845a();
        this.f81451w2 = new Rect();
        this.E2 = 1.0f;
        this.F2 = 1.0f;
        this.G2 = 0.5f;
        this.H2 = 0.5f;
        this.I2 = 1.0f;
        this.f81448p0 = context;
        zVar.g().density = context.getResources().getDisplayMetrics().density;
        zVar.g().setTextAlign(Paint.Align.CENTER);
    }

    private float B1() {
        CharSequence charSequence = this.Z;
        if (charSequence == null) {
            return 0.0f;
        }
        return this.Q1.h(charSequence.toString());
    }

    private void C1(@q0 AttributeSet attributeSet, @f int i10, @h1 int i11) {
        TypedArray typedArrayK = c0.k(this.f81448p0, attributeSet, a.o.Hf, i10, i11, new int[0]);
        this.C2 = this.f81448p0.getResources().getDimensionPixelSize(a.f.ai);
        boolean z10 = typedArrayK.getBoolean(a.o.Qf, true);
        this.B2 = z10;
        if (z10) {
            r.b bVarF = f().F();
            bVarF.t(s1());
            n(bVarF.m());
        } else {
            this.C2 = 0;
        }
        J1(typedArrayK.getText(a.o.Of));
        d dVarH = c.h(this.f81448p0, typedArrayK, a.o.If);
        if (dVarH != null && typedArrayK.hasValue(a.o.Jf)) {
            dVarH.p(c.a(this.f81448p0, typedArrayK, a.o.Jf));
        }
        K1(dVarH);
        int iC = u.c(this.f81448p0, a.c.J1, a.class.getCanonicalName());
        D0(ColorStateList.valueOf(typedArrayK.getColor(a.o.Pf, h.v(h.D(iC, 153), h.D(u.c(this.f81448p0, R.attr.colorBackground, a.class.getCanonicalName()), 229)))));
        X0(ColorStateList.valueOf(u.c(this.f81448p0, a.c.f104679s2, a.class.getCanonicalName())));
        this.f81452x2 = typedArrayK.getDimensionPixelSize(a.o.Kf, 0);
        this.f81453y2 = typedArrayK.getDimensionPixelSize(a.o.Mf, 0);
        this.f81454z2 = typedArrayK.getDimensionPixelSize(a.o.Nf, 0);
        this.A2 = typedArrayK.getDimensionPixelSize(a.o.Lf, 0);
        typedArrayK.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O1(@o0 View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        this.D2 = iArr[0];
        view.getWindowVisibleDisplayFrame(this.f81451w2);
    }

    private float m1() {
        int i10;
        if (((this.f81451w2.right - getBounds().right) - this.D2) - this.A2 < 0) {
            i10 = ((this.f81451w2.right - getBounds().right) - this.D2) - this.A2;
        } else {
            if (((this.f81451w2.left - getBounds().left) - this.D2) + this.A2 <= 0) {
                return 0.0f;
            }
            i10 = ((this.f81451w2.left - getBounds().left) - this.D2) + this.A2;
        }
        return i10;
    }

    private float n1() {
        this.Q1.g().getFontMetrics(this.f81449p1);
        Paint.FontMetrics fontMetrics = this.f81449p1;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    private float o1(@o0 Rect rect) {
        return rect.centerY() - n1();
    }

    @o0
    public static a p1(@o0 Context context) {
        return r1(context, null, K2, J2);
    }

    @o0
    public static a q1(@o0 Context context, @q0 AttributeSet attributeSet) {
        return r1(context, attributeSet, K2, J2);
    }

    @o0
    public static a r1(@o0 Context context, @q0 AttributeSet attributeSet, @f int i10, @h1 int i11) {
        a aVar = new a(context, attributeSet, i10, i11);
        aVar.C1(attributeSet, i10, i11);
        return aVar;
    }

    private com.google.android.material.shape.h s1() {
        float f10 = -m1();
        float fWidth = (float) ((((double) getBounds().width()) - (Math.sqrt(2.0d) * ((double) this.C2))) / 2.0d);
        return new n(new j(this.C2), Math.min(Math.max(f10, -fWidth), fWidth));
    }

    private void u1(@o0 Canvas canvas) {
        if (this.Z == null) {
            return;
        }
        int iO1 = (int) o1(getBounds());
        if (this.Q1.e() != null) {
            this.Q1.g().drawableState = getState();
            this.Q1.o(this.f81448p0);
            this.Q1.g().setAlpha((int) (this.I2 * 255.0f));
        }
        CharSequence charSequence = this.Z;
        canvas.drawText(charSequence, 0, charSequence.length(), r0.centerX(), iO1, this.Q1.g());
    }

    public int A1() {
        return this.f81452x2;
    }

    public void D1(@u0 int i10) {
        this.A2 = i10;
        invalidateSelf();
    }

    public void E1(@u0 int i10) {
        this.f81454z2 = i10;
        invalidateSelf();
    }

    public void F1(@u0 int i10) {
        this.f81453y2 = i10;
        invalidateSelf();
    }

    @c1({c1.a.LIBRARY_GROUP})
    public void G1(float f10, float f11) {
        this.G2 = f10;
        this.H2 = f11;
        invalidateSelf();
    }

    public void H1(@q0 View view) {
        if (view == null) {
            return;
        }
        O1(view);
        view.addOnLayoutChangeListener(this.f81450p2);
    }

    public void I1(@x(from = 0.0d, to = 1.0d) float f10) {
        this.E2 = f10;
        this.F2 = f10;
        this.I2 = com.google.android.material.animation.c.b(0.0f, 1.0f, 0.19f, 1.0f, f10);
        invalidateSelf();
    }

    public void J1(@q0 CharSequence charSequence) {
        if (TextUtils.equals(this.Z, charSequence)) {
            return;
        }
        this.Z = charSequence;
        this.Q1.n(true);
        invalidateSelf();
    }

    public void K1(@q0 d dVar) {
        this.Q1.l(dVar, this.f81448p0);
    }

    public void L1(@h1 int i10) {
        K1(new d(this.f81448p0, i10));
    }

    public void M1(@u0 int i10) {
        this.f81452x2 = i10;
        invalidateSelf();
    }

    public void N1(@g1 int i10) {
        J1(this.f81448p0.getResources().getString(i10));
    }

    @Override // com.google.android.material.internal.z.b
    public void a() {
        invalidateSelf();
    }

    @Override // com.google.android.material.shape.k, android.graphics.drawable.Drawable
    public void draw(@o0 Canvas canvas) {
        canvas.save();
        float fM1 = m1();
        float f10 = (float) (-((Math.sqrt(2.0d) * ((double) this.C2)) - ((double) this.C2)));
        canvas.scale(this.E2, this.F2, (getBounds().width() * this.G2) + getBounds().left, (getBounds().height() * this.H2) + getBounds().top);
        canvas.translate(fM1, f10);
        super.draw(canvas);
        u1(canvas);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) Math.max(this.Q1.g().getTextSize(), this.f81454z2);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return (int) Math.max((this.f81452x2 * 2) + B1(), this.f81453y2);
    }

    @Override // com.google.android.material.shape.k, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        if (this.B2) {
            r.b bVarF = f().F();
            bVarF.t(s1());
            n(bVarF.m());
        }
    }

    @Override // com.google.android.material.shape.k, android.graphics.drawable.Drawable, com.google.android.material.internal.z.b
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    public void t1(@q0 View view) {
        if (view == null) {
            return;
        }
        view.removeOnLayoutChangeListener(this.f81450p2);
    }

    public int v1() {
        return this.A2;
    }

    public int w1() {
        return this.f81454z2;
    }

    public int x1() {
        return this.f81453y2;
    }

    @q0
    public CharSequence y1() {
        return this.Z;
    }

    @q0
    public d z1() {
        return this.Q1.e();
    }
}