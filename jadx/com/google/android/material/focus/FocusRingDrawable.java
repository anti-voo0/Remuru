package com.google.android.material.focus;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.util.AttributeSet;
import android.util.FloatProperty;
import android.util.StateSet;
import android.util.TypedValue;
import android.view.animation.OvershootInterpolator;
import androidx.annotation.i1;
import androidx.annotation.l;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;
import com.google.android.material.shape.b0;
import com.google.android.material.shape.k;
import com.google.android.material.shape.q;
import com.google.android.material.shape.r;
import com.google.android.material.shape.s;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import k5.a;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes4.dex */
public class FocusRingDrawable extends DrawableWrapper {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final boolean f79416p = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f79420t = 300;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f79422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RectF f79423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Rect f79424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Path f79425d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Path f79426e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Matrix f79427f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final s f79428g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @q0
    private WeakReference<k> f79429h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f79430i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @q0
    private ObjectAnimator f79431j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f79432k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f79433l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f79434m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f79435n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @o0
    private c f79436o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Drawable f79417q = new ColorDrawable(0);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int[] f79418r = {R.attr.state_focused, R.attr.state_window_focused};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final TimeInterpolator f79419s = new OvershootInterpolator(4.0f);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @x0(24)
    private static final FloatProperty<FocusRingDrawable> f79421u = new a("interpolation");

    class a extends FloatProperty<FocusRingDrawable> {
        a(String str) {
            super(str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(FocusRingDrawable focusRingDrawable) {
            return Float.valueOf(focusRingDrawable.f79432k);
        }

        @Override // android.util.FloatProperty
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void setValue(FocusRingDrawable focusRingDrawable, float f10) {
            focusRingDrawable.f79432k = f10;
            focusRingDrawable.invalidateSelf();
        }
    }

    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            super.onAnimationCancel(animator);
            FocusRingDrawable.this.f79432k = 1.0f;
            FocusRingDrawable.this.invalidateSelf();
        }
    }

    private static final class c extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Drawable.ConstantState f79438a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f79439b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f79440c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f79441d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f79442e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f79443f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f79444g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f79445h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f79446i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private float f79447j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f79448k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private float f79449l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f79450m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private float f79451n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f79452o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private float f79453p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f79454q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private float f79455r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f79456s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        @q0
        private q f79457t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f79458u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f79459v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        @q0
        private Rect f79460w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        @o0
        private int[] f79461x;

        c(@q0 c cVar) {
            this.f79439b = 0;
            this.f79440c = false;
            this.f79441d = Integer.MIN_VALUE;
            this.f79442e = false;
            this.f79443f = Integer.MIN_VALUE;
            this.f79444g = Integer.MIN_VALUE;
            this.f79445h = Integer.MIN_VALUE;
            this.f79446i = Integer.MIN_VALUE;
            this.f79447j = Float.NaN;
            this.f79448k = Integer.MIN_VALUE;
            this.f79449l = Float.NaN;
            this.f79450m = Integer.MIN_VALUE;
            this.f79451n = Float.NaN;
            this.f79452o = Integer.MIN_VALUE;
            this.f79453p = Float.NaN;
            this.f79454q = Integer.MIN_VALUE;
            this.f79455r = Float.NaN;
            this.f79456s = Integer.MIN_VALUE;
            this.f79457t = null;
            this.f79458u = Integer.MIN_VALUE;
            this.f79459v = Integer.MIN_VALUE;
            this.f79460w = null;
            this.f79461x = FocusRingDrawable.f79418r;
            if (cVar != null) {
                this.f79438a = cVar.f79438a;
                this.f79439b = cVar.f79439b;
                this.f79440c = cVar.f79440c;
                this.f79441d = cVar.f79441d;
                this.f79442e = cVar.f79442e;
                this.f79443f = cVar.f79443f;
                this.f79444g = cVar.f79444g;
                this.f79445h = cVar.f79445h;
                this.f79446i = cVar.f79446i;
                this.f79447j = cVar.f79447j;
                this.f79448k = cVar.f79448k;
                this.f79449l = cVar.f79449l;
                this.f79450m = cVar.f79450m;
                this.f79451n = cVar.f79451n;
                this.f79452o = cVar.f79452o;
                this.f79453p = cVar.f79453p;
                this.f79454q = cVar.f79454q;
                this.f79455r = cVar.f79455r;
                this.f79456s = cVar.f79456s;
                this.f79458u = cVar.f79458u;
                this.f79459v = cVar.f79459v;
                q qVar = cVar.f79457t;
                if (qVar instanceof r) {
                    this.f79457t = ((r) qVar).F().m();
                } else if (qVar instanceof b0) {
                    this.f79457t = ((b0) qVar).n().j();
                } else {
                    this.f79457t = qVar;
                }
                if (cVar.f79460w != null) {
                    this.f79460w = new Rect(cVar.f79460w);
                }
                int[] iArr = cVar.f79461x;
                this.f79461x = Arrays.copyOf(iArr, iArr.length);
            }
        }

        boolean S() {
            return this.f79438a != null;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            Drawable.ConstantState constantState = this.f79438a;
            return (constantState != null ? constantState.getChangingConfigurations() : 0) | this.f79439b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.graphics.drawable.Drawable.ConstantState
        @o0
        public Drawable newDrawable() {
            return new FocusRingDrawable(this, null, 0 == true ? 1 : 0);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @o0
        public Drawable newDrawable(@q0 Resources resources) {
            return new FocusRingDrawable(this, resources, null);
        }
    }

    /* synthetic */ FocusRingDrawable(c cVar, Resources resources, a aVar) {
        this(cVar, resources);
    }

    @q0
    private Path B() {
        if (!this.f79426e.isEmpty()) {
            return this.f79426e;
        }
        WeakReference<k> weakReference = this.f79429h;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        Path pathN = this.f79429h.get().N();
        if (pathN.isEmpty()) {
            return null;
        }
        return pathN;
    }

    private int C(TypedArray typedArray, @i1 int i10) {
        if (typedArray.getType(i10) == 1) {
            return typedArray.getResourceId(i10, Integer.MIN_VALUE);
        }
        return Integer.MIN_VALUE;
    }

    private int D(TypedArray typedArray, @i1 int i10) {
        if (typedArray.getType(i10) != 2) {
            return Integer.MIN_VALUE;
        }
        TypedValue typedValue = new TypedValue();
        if (typedArray.getValue(i10, typedValue)) {
            return typedValue.data;
        }
        return Integer.MIN_VALUE;
    }

    private void E(@o0 Resources resources, @o0 XmlPullParser xmlPullParser, @o0 AttributeSet attributeSet, @q0 Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth();
        Drawable drawableCreateFromXmlInner = null;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1 || (next == 3 && xmlPullParser.getDepth() <= depth)) {
                break;
            } else if (next == 2) {
                drawableCreateFromXmlInner = Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet, theme);
            }
        }
        if (drawableCreateFromXmlInner != null) {
            setDrawable(drawableCreateFromXmlInner);
            this.f79436o.f79438a = drawableCreateFromXmlInner.getConstantState();
        } else {
            Drawable drawable = f79417q;
            setDrawable(drawable);
            this.f79436o.f79438a = drawable.getConstantState();
        }
    }

    private void F(@o0 Resources.Theme theme) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(a.o.f106607s4);
        g0(typedArrayObtainStyledAttributes, theme);
        typedArrayObtainStyledAttributes.recycle();
        e0();
    }

    @q0
    @y5.a
    public static FocusRingDrawable H(@o0 Context context, @o0 LayerDrawable layerDrawable) {
        return I(context, layerDrawable, null);
    }

    @q0
    @y5.a
    public static FocusRingDrawable I(@o0 Context context, @o0 LayerDrawable layerDrawable, @q0 k kVar) {
        if (!Z(context)) {
            return null;
        }
        FocusRingDrawable focusRingDrawable = new FocusRingDrawable(context, f79417q);
        if (kVar != null) {
            focusRingDrawable.T(kVar);
        }
        layerDrawable.addLayer(focusRingDrawable);
        focusRingDrawable.setCallback(layerDrawable);
        return focusRingDrawable;
    }

    private void J(boolean z10) {
        ObjectAnimator objectAnimator = this.f79431j;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            this.f79431j = null;
        }
        if (!z10) {
            this.f79432k = 1.0f;
            return;
        }
        ObjectAnimator objectAnimatorJ = j();
        this.f79431j = objectAnimatorJ;
        objectAnimatorJ.start();
    }

    private int K(int i10, @o0 Resources.Theme theme, @i1 int i11, @o0 TypedArray typedArray, @i1 int i12, int i13) {
        if (i10 != Integer.MIN_VALUE) {
            return i10;
        }
        if (i11 != Integer.MIN_VALUE) {
            TypedValue typedValue = new TypedValue();
            if (theme.resolveAttribute(i11, typedValue, true)) {
                return typedValue.data;
            }
        }
        return typedArray.getColor(i12, i13);
    }

    private float L(float f10, @o0 Resources.Theme theme, @i1 int i10, @o0 TypedArray typedArray, @i1 int i11, @androidx.annotation.q int i12) {
        if (!Float.isNaN(f10)) {
            return f10;
        }
        Resources resources = theme.getResources();
        if (i10 != Float.MIN_VALUE) {
            TypedValue typedValue = new TypedValue();
            if (theme.resolveAttribute(i10, typedValue, true)) {
                return typedValue.getDimension(resources.getDisplayMetrics());
            }
        }
        float dimension = typedArray.getDimension(i11, Float.NaN);
        if (!Float.isNaN(dimension)) {
            return dimension;
        }
        if (i12 == 0) {
            return Float.NaN;
        }
        return resources.getDimension(i12);
    }

    private static boolean Z(@o0 Context context) {
        return com.google.android.material.resources.b.d(context.getTheme(), a.c.F5, false);
    }

    @q0
    private q a0(@q0 Drawable drawable) {
        if (drawable instanceof ShapeDrawable) {
            return c0((ShapeDrawable) drawable);
        }
        if (drawable instanceof GradientDrawable) {
            return b0((GradientDrawable) drawable);
        }
        return null;
    }

    @q0
    private q b0(@o0 GradientDrawable gradientDrawable) {
        float[] fArrO = o(gradientDrawable);
        if (fArrO != null) {
            r.b bVar = new r.b();
            bVar.L(Math.min(fArrO[0], fArrO[1]));
            bVar.Q(Math.min(fArrO[2], fArrO[3]));
            bVar.C(Math.min(fArrO[4], fArrO[5]));
            bVar.x(Math.min(fArrO[6], fArrO[7]));
            return bVar.m();
        }
        float fP = p(gradientDrawable);
        if (fP <= 0.0f) {
            return null;
        }
        r.b bVar2 = new r.b();
        bVar2.o(fP);
        return bVar2.m();
    }

    @q0
    private q c0(@o0 ShapeDrawable shapeDrawable) {
        Outline outline = new Outline();
        shapeDrawable.getOutline(outline);
        if (outline.getRadius() <= 0.0f) {
            return null;
        }
        r.b bVar = new r.b();
        bVar.o(outline.getRadius());
        return bVar.m();
    }

    private void d(RectF rectF) {
        if (this.f79436o.f79460w != null) {
            rectF.set(this.f79436o.f79460w);
            return;
        }
        WeakReference<k> weakReference = this.f79429h;
        if (weakReference != null && weakReference.get() != null) {
            rectF.set(this.f79429h.get().getBounds());
            return;
        }
        if (!(getDrawable() instanceof RippleDrawable)) {
            rectF.set(getBounds());
            return;
        }
        RippleDrawable rippleDrawable = (RippleDrawable) getDrawable();
        rippleDrawable.getHotspotBounds(this.f79424c);
        int radius = rippleDrawable.getRadius();
        if (radius > 0) {
            this.f79424c.inset(Math.max(0, (this.f79424c.width() / 2) - radius), Math.max(0, (this.f79424c.height() / 2) - radius));
        }
        rectF.set(this.f79424c);
    }

    private float e() {
        return ((this.f79436o.f79449l / 2.0f) * this.f79432k) + this.f79436o.f79453p + this.f79436o.f79455r;
    }

    private void e0() {
        this.f79422a.setStyle(Paint.Style.STROKE);
        if (Float.isNaN(this.f79436o.f79447j)) {
            return;
        }
        this.f79422a.setStrokeWidth(this.f79436o.f79447j);
    }

    private float f(float f10) {
        return Math.max(0.0f, f10 - (this.f79436o.f79447j / 2.0f));
    }

    private void f0(q qVar) {
        d(this.f79423b);
        r rVarB = qVar.b(f79418r);
        if (!rVarB.E(this.f79423b)) {
            this.f79428g.f(rVarB, null, 1.0f, this.f79423b, null, this.f79426e);
            this.f79430i = -1.0f;
        } else {
            float fG = g();
            this.f79423b.inset(fG, fG);
            this.f79430i = rVarB.A().a(this.f79423b);
            this.f79426e.reset();
        }
    }

    private float g() {
        return ((this.f79436o.f79447j / 2.0f) * this.f79432k) + this.f79436o.f79453p;
    }

    private void g0(@o0 TypedArray typedArray, @o0 Resources.Theme theme) {
        TypedValue typedValueB;
        if (this.f79436o.f79441d != Integer.MIN_VALUE && (typedValueB = com.google.android.material.resources.b.b(theme, this.f79436o.f79441d)) != null) {
            this.f79436o.f79440c = typedValueB.data != 0;
            this.f79436o.f79442e = true;
        }
        if (!this.f79436o.f79442e) {
            c cVar = this.f79436o;
            cVar.f79440c = com.google.android.material.resources.b.d(theme, a.c.F5, cVar.f79440c);
        }
        if (this.f79436o.f79440c) {
            c cVar2 = this.f79436o;
            cVar2.f79443f = K(cVar2.f79443f, theme, this.f79436o.f79444g, typedArray, a.o.f106696y4, -16777216);
            c cVar3 = this.f79436o;
            cVar3.f79445h = K(cVar3.f79445h, theme, this.f79436o.f79446i, typedArray, a.o.f106637u4, -1);
            c cVar4 = this.f79436o;
            cVar4.f79447j = L(cVar4.f79447j, theme, this.f79436o.f79448k, typedArray, a.o.f106710z4, a.f.Bg);
            c cVar5 = this.f79436o;
            cVar5.f79449l = L(cVar5.f79449l, theme, this.f79436o.f79450m, typedArray, a.o.f106667w4, a.f.Ag);
            c cVar6 = this.f79436o;
            cVar6.f79451n = L(cVar6.f79451n, theme, this.f79436o.f79452o, typedArray, a.o.A4, 0);
            c cVar7 = this.f79436o;
            cVar7.f79453p = L(cVar7.f79453p, theme, this.f79436o.f79454q, typedArray, a.o.f106682x4, 0);
            if (Float.isNaN(this.f79436o.f79453p)) {
                this.f79436o.f79453p = 0.0f;
            }
            c cVar8 = this.f79436o;
            cVar8.f79455r = L(cVar8.f79455r, theme, this.f79436o.f79456s, typedArray, a.o.f106652v4, a.f.zg);
            if (this.f79436o.f79458u != Integer.MIN_VALUE) {
                c cVar9 = this.f79436o;
                cVar9.f79457t = r.n(theme, cVar9.f79458u).m();
            } else {
                TypedValue typedValueB2 = com.google.android.material.resources.b.b(theme, this.f79436o.f79459v != Integer.MIN_VALUE ? this.f79436o.f79459v : a.c.N5);
                if (typedValueB2 != null) {
                    this.f79436o.f79457t = r.n(theme, typedValueB2.resourceId).m();
                }
            }
        }
    }

    private float h() {
        int radius;
        if (!Float.isNaN(this.f79436o.f79451n)) {
            return this.f79436o.f79451n;
        }
        float f10 = this.f79430i;
        if (f10 >= 0.0f) {
            return f10;
        }
        WeakReference<k> weakReference = this.f79429h;
        if (weakReference != null && weakReference.get() != null) {
            float fO = this.f79429h.get().o();
            if (fO >= 0.0f) {
                return Math.max(0.0f, fO - (this.f79436o.f79447j / 2.0f));
            }
        }
        Drawable drawable = getDrawable();
        if (!(drawable instanceof RippleDrawable) || (radius = ((RippleDrawable) drawable).getRadius()) < 0) {
            return 0.0f;
        }
        return radius;
    }

    private void h0(@o0 TypedArray typedArray) {
        this.f79436o.f79441d = D(typedArray, a.o.f106622t4);
        if (this.f79436o.f79441d == Integer.MIN_VALUE && typedArray.hasValue(a.o.f106622t4)) {
            c cVar = this.f79436o;
            cVar.f79440c = typedArray.getBoolean(a.o.f106622t4, cVar.f79440c);
            this.f79436o.f79442e = true;
        }
        this.f79436o.f79444g = D(typedArray, a.o.f106696y4);
        if (this.f79436o.f79444g == Integer.MIN_VALUE) {
            this.f79436o.f79443f = typedArray.getColor(a.o.f106696y4, Integer.MIN_VALUE);
        }
        this.f79436o.f79446i = D(typedArray, a.o.f106637u4);
        if (this.f79436o.f79446i == Integer.MIN_VALUE) {
            this.f79436o.f79445h = typedArray.getColor(a.o.f106637u4, Integer.MIN_VALUE);
        }
        this.f79436o.f79448k = D(typedArray, a.o.f106710z4);
        if (this.f79436o.f79448k == Integer.MIN_VALUE) {
            this.f79436o.f79447j = typedArray.getDimension(a.o.f106710z4, Float.NaN);
        }
        this.f79436o.f79450m = D(typedArray, a.o.f106667w4);
        if (this.f79436o.f79450m == Integer.MIN_VALUE) {
            this.f79436o.f79449l = typedArray.getDimension(a.o.f106667w4, Float.NaN);
        }
        this.f79436o.f79450m = D(typedArray, a.o.f106667w4);
        if (this.f79436o.f79450m == Integer.MIN_VALUE) {
            this.f79436o.f79449l = typedArray.getDimension(a.o.f106667w4, Float.NaN);
        }
        this.f79436o.f79452o = D(typedArray, a.o.A4);
        if (this.f79436o.f79452o == Integer.MIN_VALUE) {
            this.f79436o.f79451n = typedArray.getDimension(a.o.A4, Float.NaN);
        }
        this.f79436o.f79454q = D(typedArray, a.o.f106682x4);
        if (this.f79436o.f79454q == Integer.MIN_VALUE) {
            this.f79436o.f79453p = typedArray.getDimension(a.o.f106682x4, Float.NaN);
        }
        this.f79436o.f79456s = D(typedArray, a.o.f106652v4);
        if (this.f79436o.f79456s == Integer.MIN_VALUE) {
            this.f79436o.f79455r = typedArray.getDimension(a.o.f106652v4, Float.NaN);
        }
        this.f79436o.f79459v = D(typedArray, a.o.B4);
        this.f79436o.f79458u = C(typedArray, a.o.B4);
    }

    private void i() {
        if (this.f79436o.f79457t != null) {
            f0(this.f79436o.f79457t);
        } else {
            if (d0()) {
                return;
            }
            this.f79430i = -1.0f;
            this.f79426e.reset();
        }
    }

    @q0
    public static Drawable i0(@o0 Context context, @q0 Drawable drawable) {
        return !Z(context) ? drawable : new FocusRingDrawable(context, drawable);
    }

    @x0(24)
    private ObjectAnimator j() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f79421u, 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.setInterpolator(f79419s);
        objectAnimatorOfFloat.addListener(new b());
        return objectAnimatorOfFloat;
    }

    private void k(Canvas canvas, Path path, float f10, float f11, int i10) {
        d(this.f79423b);
        float f12 = f10 * 2.0f;
        float fWidth = 1.0f - (f12 / this.f79423b.width());
        float fHeight = 1.0f - (f12 / this.f79423b.height());
        this.f79427f.reset();
        this.f79427f.postScale(fWidth, fHeight, this.f79423b.centerX(), this.f79423b.centerY());
        path.transform(this.f79427f, this.f79425d);
        this.f79422a.setStrokeWidth(f11 * this.f79432k);
        this.f79422a.setColor(i10);
        canvas.drawPath(this.f79425d, this.f79422a);
    }

    private void l(Canvas canvas, float f10, float f11, float f12, int i10) {
        d(this.f79423b);
        this.f79423b.inset(f11, f11);
        this.f79422a.setStrokeWidth(f12 * this.f79432k);
        this.f79422a.setColor(i10);
        canvas.drawRoundRect(this.f79423b, f10, f10, this.f79422a);
    }

    @q0
    public static FocusRingDrawable m(@q0 Drawable drawable) {
        if (drawable instanceof FocusRingDrawable) {
            return (FocusRingDrawable) drawable;
        }
        if (drawable instanceof DrawableWrapper) {
            Drawable drawable2 = ((DrawableWrapper) drawable).getDrawable();
            if (drawable2 instanceof FocusRingDrawable) {
                return (FocusRingDrawable) drawable2;
            }
        }
        if (!(drawable instanceof LayerDrawable)) {
            return null;
        }
        LayerDrawable layerDrawable = (LayerDrawable) drawable;
        for (int i10 = 0; i10 < layerDrawable.getNumberOfLayers(); i10++) {
            Drawable drawable3 = layerDrawable.getDrawable(i10);
            if (drawable3 instanceof FocusRingDrawable) {
                return (FocusRingDrawable) drawable3;
            }
        }
        return null;
    }

    @q0
    public static FocusRingDrawable n(@q0 Drawable drawable) {
        if (drawable == null || m(drawable) == null) {
            return null;
        }
        drawable.mutate();
        return m(drawable);
    }

    @q0
    @x0(api = 24)
    private float[] o(GradientDrawable gradientDrawable) {
        try {
            return gradientDrawable.getCornerRadii();
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @x0(api = 24)
    private float p(GradientDrawable gradientDrawable) {
        try {
            return gradientDrawable.getCornerRadius();
        } catch (NullPointerException unused) {
            return -1.0f;
        }
    }

    @o0
    public int[] A() {
        return this.f79436o.f79461x;
    }

    public boolean G() {
        return this.f79436o.f79440c;
    }

    public void M(int i10, int i11, int i12, int i13) {
        if (this.f79436o.f79460w == null) {
            this.f79436o.f79460w = new Rect();
        }
        this.f79436o.f79460w.set(i10, i11, i12, i13);
    }

    public void N(@q0 Rect rect) {
        this.f79436o.f79460w = rect;
    }

    public void O(boolean z10) {
        this.f79436o.f79440c = z10;
    }

    public void P(float f10) {
        this.f79436o.f79455r = f10;
    }

    public void Q(@l int i10) {
        this.f79436o.f79445h = i10;
    }

    public void R(float f10) {
        this.f79436o.f79449l = f10;
    }

    public void S(float f10) {
        this.f79436o.f79453p = f10;
    }

    public void T(@q0 k kVar) {
        this.f79429h = new WeakReference<>(kVar);
    }

    public void U(@l int i10) {
        this.f79436o.f79443f = i10;
    }

    public void V(float f10) {
        this.f79436o.f79447j = f10;
    }

    public void W(float f10) {
        this.f79436o.f79451n = f10;
    }

    public void X(@q0 q qVar) {
        this.f79436o.f79457t = qVar;
    }

    public void Y(@o0 int[] iArr) {
        this.f79436o.f79461x = iArr;
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public void applyTheme(@o0 Resources.Theme theme) {
        super.applyTheme(theme);
        F(theme);
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        return true;
    }

    public boolean d0() {
        q qVarA0 = a0(getDrawable());
        if (qVarA0 == null) {
            return false;
        }
        f0(qVarA0);
        return true;
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public void draw(@o0 Canvas canvas) {
        super.draw(canvas);
        if (this.f79436o.f79440c && this.f79434m) {
            float fG = g();
            float fE = e();
            Path pathB = B();
            if (pathB != null) {
                k(canvas, pathB, fE, this.f79436o.f79449l, this.f79436o.f79445h);
                k(canvas, pathB, fG, this.f79436o.f79447j, this.f79436o.f79443f);
            } else {
                float fH = h();
                l(canvas, f(fH), fE, this.f79436o.f79449l, this.f79436o.f79445h);
                l(canvas, fH, fG, this.f79436o.f79447j, this.f79436o.f79443f);
            }
        }
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    @q0
    public Drawable.ConstantState getConstantState() {
        if (!this.f79436o.S()) {
            return null;
        }
        this.f79436o.f79439b = getChangingConfigurations();
        return this.f79436o;
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public boolean hasFocusStateSpecified() {
        try {
            if (super.hasFocusStateSpecified()) {
                return true;
            }
            return this.f79436o.f79440c;
        } catch (NoSuchMethodError unused) {
            return this.f79436o.f79440c;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(@o0 Resources resources, @o0 XmlPullParser xmlPullParser, @o0 AttributeSet attributeSet) throws XmlPullParserException, IOException {
        inflate(resources, xmlPullParser, attributeSet, null);
    }

    @Override // android.graphics.drawable.Drawable
    @x0(api = 29)
    public boolean isProjected() {
        Drawable drawable = getDrawable();
        return drawable != null && drawable.isProjected();
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return super.isStateful() || this.f79436o.f79440c;
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        super.jumpToCurrentState();
        ObjectAnimator objectAnimator = this.f79431j;
        if (objectAnimator != null) {
            objectAnimator.end();
            this.f79431j = null;
        }
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    @o0
    @y5.a
    public Drawable mutate() {
        if (!this.f79435n && super.mutate() == this) {
            this.f79436o = new c(this.f79436o);
            Drawable drawable = getDrawable();
            if (drawable != null) {
                this.f79436o.f79438a = drawable.getConstantState();
            }
            this.f79435n = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        if (this.f79436o.f79440c) {
            i();
        }
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    protected boolean onStateChange(@o0 int[] iArr) {
        if (!this.f79436o.f79440c) {
            this.f79434m = false;
            return super.onStateChange(iArr);
        }
        boolean zStateSetMatches = StateSet.stateSetMatches(this.f79436o.f79461x, iArr);
        boolean z10 = this.f79434m != zStateSetMatches;
        this.f79434m = zStateSetMatches;
        if (z10 && iArr.length > 0 && !this.f79433l) {
            J(zStateSetMatches);
        }
        this.f79433l = iArr.length == 0;
        return super.onStateChange(iArr) || z10;
    }

    @q0
    public Rect q() {
        return this.f79436o.f79460w;
    }

    public float r() {
        return this.f79436o.f79455r;
    }

    @l
    public int s() {
        return this.f79436o.f79445h;
    }

    public float t() {
        return this.f79436o.f79449l;
    }

    public float u() {
        return this.f79436o.f79453p;
    }

    @q0
    public k v() {
        WeakReference<k> weakReference = this.f79429h;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @l
    public int w() {
        return this.f79436o.f79443f;
    }

    public float x() {
        return this.f79436o.f79447j;
    }

    public float y() {
        return this.f79436o.f79451n;
    }

    @q0
    public q z() {
        return this.f79436o.f79457t;
    }

    public FocusRingDrawable() {
        super(null);
        this.f79422a = new Paint(1);
        this.f79423b = new RectF();
        this.f79424c = new Rect();
        this.f79425d = new Path();
        this.f79426e = new Path();
        this.f79427f = new Matrix();
        this.f79428g = s.m();
        this.f79430i = -1.0f;
        this.f79432k = 1.0f;
        this.f79434m = false;
        this.f79435n = false;
        this.f79436o = new c(null);
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public void inflate(@o0 Resources resources, @o0 XmlPullParser xmlPullParser, @o0 AttributeSet attributeSet, @q0 Resources.Theme theme) throws XmlPullParserException, IOException {
        super.inflate(resources, xmlPullParser, attributeSet, theme);
        TypedArray typedArrayObtainStyledAttributes = theme != null ? theme.obtainStyledAttributes(attributeSet, a.o.f106607s4, 0, 0) : resources.obtainAttributes(attributeSet, a.o.f106607s4);
        h0(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        E(resources, xmlPullParser, attributeSet, theme);
    }

    public FocusRingDrawable(@o0 Context context, @q0 Drawable drawable) {
        super(drawable);
        this.f79422a = new Paint(1);
        this.f79423b = new RectF();
        this.f79424c = new Rect();
        this.f79425d = new Path();
        this.f79426e = new Path();
        this.f79427f = new Matrix();
        this.f79428g = s.m();
        this.f79430i = -1.0f;
        this.f79432k = 1.0f;
        this.f79434m = false;
        this.f79435n = false;
        c cVar = new c(null);
        this.f79436o = cVar;
        if (drawable != null) {
            cVar.f79438a = drawable.getConstantState();
        }
        F(context.getTheme());
    }

    private FocusRingDrawable(@o0 c cVar, @q0 Resources resources) {
        Drawable drawableNewDrawable;
        super(null);
        this.f79422a = new Paint(1);
        this.f79423b = new RectF();
        this.f79424c = new Rect();
        this.f79425d = new Path();
        this.f79426e = new Path();
        this.f79427f = new Matrix();
        this.f79428g = s.m();
        this.f79430i = -1.0f;
        this.f79432k = 1.0f;
        this.f79434m = false;
        this.f79435n = false;
        c cVar2 = new c(cVar);
        this.f79436o = cVar2;
        Drawable.ConstantState constantState = cVar2.f79438a;
        if (constantState != null) {
            if (resources != null) {
                drawableNewDrawable = constantState.newDrawable(resources);
            } else {
                drawableNewDrawable = constantState.newDrawable();
            }
            setDrawable(drawableNewDrawable);
        }
        e0();
    }
}