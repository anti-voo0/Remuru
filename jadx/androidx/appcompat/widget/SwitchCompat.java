package androidx.appcompat.widget;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.Property;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import androidx.emoji2.text.g;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import d.a;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class SwitchCompat extends CompoundButton implements v0 {
    private static final int A2 = 1;
    private static final int B2 = 2;
    private static final int D2 = 1;
    private static final int E2 = 2;
    private static final int F2 = 3;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private static final int f2564y2 = 250;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    private static final int f2565z2 = 0;
    private int A;
    private int B;
    private int C;
    private int D;
    private int E;
    private int F;
    private int G;
    private boolean H;
    private final TextPaint I;
    private ColorStateList L;
    private Layout M;
    private Layout Q;
    private final h0 Q1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Drawable f2566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ColorStateList f2567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PorterDuff.Mode f2568c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f2569d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f2570e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Drawable f2571f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ColorStateList f2572g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private PorterDuff.Mode f2573h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f2574i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f2575j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f2576k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f2577l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f2578m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f2579n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CharSequence f2580o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private CharSequence f2581p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @androidx.annotation.q0
    private TransformationMethod f2582p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    ObjectAnimator f2583p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    @androidx.annotation.o0
    private v f2584p2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private CharSequence f2585q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private CharSequence f2586r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f2587s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f2588t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f2589u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f2590v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f2591w;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    @androidx.annotation.q0
    private b f2592w2;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private VelocityTracker f2593x;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private final Rect f2594x2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f2595y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    float f2596z;
    private static final String C2 = "android.widget.Switch";
    private static final Property<SwitchCompat, Float> G2 = new a(Float.class, "thumbPos");
    private static final int[] H2 = {R.attr.state_checked};

    class a extends Property<SwitchCompat, Float> {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(SwitchCompat switchCompat) {
            return Float.valueOf(switchCompat.f2596z);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(SwitchCompat switchCompat, Float f10) {
            switchCompat.V(f10.floatValue());
        }
    }

    static class b extends g.AbstractC0397g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Reference<SwitchCompat> f2597a;

        b(SwitchCompat switchCompat) {
            this.f2597a = new WeakReference(switchCompat);
        }

        @Override // androidx.emoji2.text.g.AbstractC0397g
        public void a(@androidx.annotation.q0 Throwable th) {
            SwitchCompat switchCompat = this.f2597a.get();
            if (switchCompat != null) {
                switchCompat.E();
            }
        }

        @Override // androidx.emoji2.text.g.AbstractC0397g
        public void b() {
            SwitchCompat switchCompat = this.f2597a.get();
            if (switchCompat != null) {
                switchCompat.E();
            }
        }
    }

    public SwitchCompat(@androidx.annotation.o0 Context context) {
        this(context, null);
    }

    private boolean C(float f10, float f11) {
        if (this.f2566a == null) {
            return false;
        }
        int iT = t();
        this.f2566a.getPadding(this.f2594x2);
        int i10 = this.E;
        int i11 = this.f2589u;
        int i12 = i10 - i11;
        int i13 = (this.D + iT) - i11;
        int i14 = this.C + i13;
        Rect rect = this.f2594x2;
        return f10 > ((float) i13) && f10 < ((float) (((i14 + rect.left) + rect.right) + i11)) && f11 > ((float) i12) && f11 < ((float) (this.G + i11));
    }

    private Layout D(CharSequence charSequence) {
        return new StaticLayout(charSequence, this.I, charSequence != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence, r2)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
    }

    private void G() {
        if (Build.VERSION.SDK_INT >= 30) {
            CharSequence string = this.f2585q;
            if (string == null) {
                string = getResources().getString(a.k.f95901g);
            }
            androidx.core.view.y1.B2(this, string);
        }
    }

    private void H() {
        if (Build.VERSION.SDK_INT >= 30) {
            CharSequence string = this.f2580o;
            if (string == null) {
                string = getResources().getString(a.k.f95902h);
            }
            androidx.core.view.y1.B2(this, string);
        }
    }

    private void P(int i10, int i11) {
        O(i10 != 1 ? i10 != 2 ? i10 != 3 ? null : Typeface.MONOSPACE : Typeface.SERIF : Typeface.SANS_SERIF, i11);
    }

    private void R(CharSequence charSequence) {
        this.f2585q = charSequence;
        this.f2586r = h(charSequence);
        this.Q = null;
        if (this.f2587s) {
            e0();
        }
    }

    private void T(CharSequence charSequence) {
        this.f2580o = charSequence;
        this.f2581p = h(charSequence);
        this.M = null;
        if (this.f2587s) {
            e0();
        }
    }

    private void a(boolean z10) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, G2, z10 ? 1.0f : 0.0f);
        this.f2583p1 = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(250L);
        this.f2583p1.setAutoCancel(true);
        this.f2583p1.start();
    }

    private void b() {
        Drawable drawable = this.f2566a;
        if (drawable != null) {
            if (this.f2569d || this.f2570e) {
                Drawable drawableMutate = drawable.mutate();
                this.f2566a = drawableMutate;
                if (this.f2569d) {
                    drawableMutate.setTintList(this.f2567b);
                }
                if (this.f2570e) {
                    this.f2566a.setTintMode(this.f2568c);
                }
                if (this.f2566a.isStateful()) {
                    this.f2566a.setState(getDrawableState());
                }
            }
        }
    }

    private void d() {
        Drawable drawable = this.f2571f;
        if (drawable != null) {
            if (this.f2574i || this.f2575j) {
                Drawable drawableMutate = drawable.mutate();
                this.f2571f = drawableMutate;
                if (this.f2574i) {
                    drawableMutate.setTintList(this.f2572g);
                }
                if (this.f2575j) {
                    this.f2571f.setTintMode(this.f2573h);
                }
                if (this.f2571f.isStateful()) {
                    this.f2571f.setState(getDrawableState());
                }
            }
        }
    }

    private void e() {
        ObjectAnimator objectAnimator = this.f2583p1;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    private void e0() {
        if (this.f2592w2 == null && this.f2584p2.b() && androidx.emoji2.text.g.q()) {
            androidx.emoji2.text.g gVarC = androidx.emoji2.text.g.c();
            int i10 = gVarC.i();
            if (i10 == 3 || i10 == 0) {
                b bVar = new b(this);
                this.f2592w2 = bVar;
                gVarC.B(bVar);
            }
        }
    }

    private void f(MotionEvent motionEvent) {
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.setAction(3);
        super.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    private void f0(MotionEvent motionEvent) {
        this.f2588t = 0;
        boolean zO = true;
        boolean z10 = motionEvent.getAction() == 1 && isEnabled();
        boolean zIsChecked = isChecked();
        if (z10) {
            this.f2593x.computeCurrentVelocity(1000);
            float xVelocity = this.f2593x.getXVelocity();
            if (Math.abs(xVelocity) <= this.f2595y) {
                zO = o();
            } else if (!k2.b(this) ? xVelocity <= 0.0f : xVelocity >= 0.0f) {
                zO = false;
            }
        } else {
            zO = zIsChecked;
        }
        if (zO != zIsChecked) {
            playSoundEffect(0);
        }
        setChecked(zO);
        f(motionEvent);
    }

    private static float g(float f10, float f11, float f12) {
        return f10 < f11 ? f11 : f10 > f12 ? f12 : f10;
    }

    @androidx.annotation.q0
    private CharSequence h(@androidx.annotation.q0 CharSequence charSequence) {
        TransformationMethod transformationMethodF = i().f(this.f2582p0);
        return transformationMethodF != null ? transformationMethodF.getTransformation(charSequence, this) : charSequence;
    }

    @androidx.annotation.o0
    private v i() {
        if (this.f2584p2 == null) {
            this.f2584p2 = new v(this);
        }
        return this.f2584p2;
    }

    private boolean o() {
        return this.f2596z > 0.5f;
    }

    private int t() {
        return (int) (((k2.b(this) ? 1.0f - this.f2596z : this.f2596z) * v()) + 0.5f);
    }

    private int v() {
        Drawable drawable = this.f2571f;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.f2594x2;
        drawable.getPadding(rect);
        Drawable drawable2 = this.f2566a;
        Rect rectD = drawable2 != null ? t0.d(drawable2) : t0.f3034c;
        return ((((this.A - this.C) - rect.left) - rect.right) - rectD.left) - rectD.right;
    }

    @androidx.annotation.q0
    public ColorStateList A() {
        return this.f2572g;
    }

    @androidx.annotation.q0
    public PorterDuff.Mode B() {
        return this.f2573h;
    }

    void E() {
        T(this.f2580o);
        R(this.f2585q);
        requestLayout();
    }

    protected final void F(boolean z10) {
        this.H = z10;
        invalidate();
    }

    public void I(boolean z10) {
        if (this.f2587s != z10) {
            this.f2587s = z10;
            requestLayout();
            if (z10) {
                e0();
            }
        }
    }

    public void J(boolean z10) {
        this.f2579n = z10;
        invalidate();
    }

    public void K(int i10) {
        this.f2577l = i10;
        requestLayout();
    }

    public void L(int i10) {
        this.f2578m = i10;
        requestLayout();
    }

    public void M(Context context, int i10) {
        w1 w1VarE = w1.E(context, i10, a.m.f96128c6);
        ColorStateList colorStateListD = w1VarE.d(a.m.f96164g6);
        if (colorStateListD != null) {
            this.L = colorStateListD;
        } else {
            this.L = getTextColors();
        }
        int iG = w1VarE.g(a.m.f96137d6, 0);
        if (iG != 0) {
            float f10 = iG;
            if (f10 != this.I.getTextSize()) {
                this.I.setTextSize(f10);
                requestLayout();
            }
        }
        P(w1VarE.o(a.m.f96146e6, -1), w1VarE.o(a.m.f96155f6, -1));
        if (w1VarE.a(a.m.f96258r6, false)) {
            this.f2582p0 = new g.a(getContext());
        } else {
            this.f2582p0 = null;
        }
        T(this.f2580o);
        R(this.f2585q);
        w1VarE.I();
    }

    public void N(Typeface typeface) {
        if ((this.I.getTypeface() == null || this.I.getTypeface().equals(typeface)) && (this.I.getTypeface() != null || typeface == null)) {
            return;
        }
        this.I.setTypeface(typeface);
        requestLayout();
        invalidate();
    }

    public void O(Typeface typeface, int i10) {
        if (i10 <= 0) {
            this.I.setFakeBoldText(false);
            this.I.setTextSkewX(0.0f);
            N(typeface);
        } else {
            Typeface typefaceDefaultFromStyle = typeface == null ? Typeface.defaultFromStyle(i10) : Typeface.create(typeface, i10);
            N(typefaceDefaultFromStyle);
            int i11 = (~(typefaceDefaultFromStyle != null ? typefaceDefaultFromStyle.getStyle() : 0)) & i10;
            this.I.setFakeBoldText((i11 & 1) != 0);
            this.I.setTextSkewX((i11 & 2) != 0 ? -0.25f : 0.0f);
        }
    }

    public void Q(CharSequence charSequence) {
        R(charSequence);
        requestLayout();
        if (isChecked()) {
            return;
        }
        G();
    }

    public void S(CharSequence charSequence) {
        T(charSequence);
        requestLayout();
        if (isChecked()) {
            H();
        }
    }

    public void U(Drawable drawable) {
        Drawable drawable2 = this.f2566a;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f2566a = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    void V(float f10) {
        this.f2596z = f10;
        invalidate();
    }

    public void W(int i10) {
        U(e.a.b(getContext(), i10));
    }

    public void X(int i10) {
        this.f2576k = i10;
        requestLayout();
    }

    public void Y(@androidx.annotation.q0 ColorStateList colorStateList) {
        this.f2567b = colorStateList;
        this.f2569d = true;
        b();
    }

    public void Z(@androidx.annotation.q0 PorterDuff.Mode mode) {
        this.f2568c = mode;
        this.f2570e = true;
        b();
    }

    public void a0(Drawable drawable) {
        Drawable drawable2 = this.f2571f;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f2571f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void b0(int i10) {
        a0(e.a.b(getContext(), i10));
    }

    @Override // androidx.appcompat.widget.v0
    public boolean c() {
        return i().b();
    }

    public void c0(@androidx.annotation.q0 ColorStateList colorStateList) {
        this.f2572g = colorStateList;
        this.f2574i = true;
        d();
    }

    public void d0(@androidx.annotation.q0 PorterDuff.Mode mode) {
        this.f2573h = mode;
        this.f2575j = true;
        d();
    }

    @Override // android.view.View
    public void draw(@androidx.annotation.o0 Canvas canvas) {
        int i10;
        int i11;
        Rect rect = this.f2594x2;
        int i12 = this.D;
        int i13 = this.E;
        int i14 = this.F;
        int i15 = this.G;
        int iT = t() + i12;
        Drawable drawable = this.f2566a;
        Rect rectD = drawable != null ? t0.d(drawable) : t0.f3034c;
        Drawable drawable2 = this.f2571f;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i16 = rect.left;
            iT += i16;
            if (rectD != null) {
                int i17 = rectD.left;
                if (i17 > i16) {
                    i12 += i17 - i16;
                }
                int i18 = rectD.top;
                int i19 = rect.top;
                i10 = i18 > i19 ? (i18 - i19) + i13 : i13;
                int i20 = rectD.right;
                int i21 = rect.right;
                if (i20 > i21) {
                    i14 -= i20 - i21;
                }
                int i22 = rectD.bottom;
                int i23 = rect.bottom;
                if (i22 > i23) {
                    i11 = i15 - (i22 - i23);
                }
                this.f2571f.setBounds(i12, i10, i14, i11);
            } else {
                i10 = i13;
            }
            i11 = i15;
            this.f2571f.setBounds(i12, i10, i14, i11);
        }
        Drawable drawable3 = this.f2566a;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i24 = iT - rect.left;
            int i25 = iT + this.C + rect.right;
            this.f2566a.setBounds(i24, i13, i25, i15);
            Drawable background = getBackground();
            if (background != null) {
                background.setHotspotBounds(i24, i13, i25, i15);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableHotspotChanged(float f10, float f11) {
        super.drawableHotspotChanged(f10, f11);
        Drawable drawable = this.f2566a;
        if (drawable != null) {
            drawable.setHotspot(f10, f11);
        }
        Drawable drawable2 = this.f2571f;
        if (drawable2 != null) {
            drawable2.setHotspot(f10, f11);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f2566a;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.f2571f;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (!k2.b(this)) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.A;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.f2578m : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        if (k2.b(this)) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.A;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.f2578m : compoundPaddingRight;
    }

    @Override // android.widget.TextView
    @androidx.annotation.q0
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return androidx.core.widget.q.F(super.getCustomSelectionActionModeCallback());
    }

    public boolean j() {
        return this.f2587s;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f2566a;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f2571f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.f2583p1;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.f2583p1.end();
        this.f2583p1 = null;
    }

    public boolean k() {
        return this.f2579n;
    }

    public int m() {
        return this.f2577l;
    }

    public int n() {
        return this.f2578m;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, H2);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        Rect rect = this.f2594x2;
        Drawable drawable = this.f2571f;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i10 = this.E;
        int i11 = this.G;
        int i12 = i10 + rect.top;
        int i13 = i11 - rect.bottom;
        Drawable drawable2 = this.f2566a;
        if (drawable != null) {
            if (!this.f2579n || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect rectD = t0.d(drawable2);
                drawable2.copyBounds(rect);
                rect.left += rectD.left;
                rect.right -= rectD.right;
                int iSave = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        int iSave2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        Layout layout = o() ? this.M : this.Q;
        if (layout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.L;
            if (colorStateList != null) {
                this.I.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            this.I.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                width = bounds.left + bounds.right;
            } else {
                width = getWidth();
            }
            canvas.translate((width / 2) - (layout.getWidth() / 2), ((i12 + i13) / 2) - (layout.getHeight() / 2));
            layout.draw(canvas);
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("android.widget.Switch");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        if (Build.VERSION.SDK_INT < 30) {
            CharSequence charSequence = isChecked() ? this.f2580o : this.f2585q;
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            CharSequence text = accessibilityNodeInfo.getText();
            if (TextUtils.isEmpty(text)) {
                accessibilityNodeInfo.setText(charSequence);
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(text);
            sb2.append(StringUtil.SPACE);
            sb2.append(charSequence);
            accessibilityNodeInfo.setText(sb2);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int iMax;
        int width;
        int paddingLeft;
        int height;
        int paddingTop;
        super.onLayout(z10, i10, i11, i12, i13);
        int iMax2 = 0;
        if (this.f2566a != null) {
            Rect rect = this.f2594x2;
            Drawable drawable = this.f2571f;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect rectD = t0.d(this.f2566a);
            iMax = Math.max(0, rectD.left - rect.left);
            iMax2 = Math.max(0, rectD.right - rect.right);
        } else {
            iMax = 0;
        }
        if (k2.b(this)) {
            paddingLeft = getPaddingLeft() + iMax;
            width = ((this.A + paddingLeft) - iMax) - iMax2;
        } else {
            width = (getWidth() - getPaddingRight()) - iMax2;
            paddingLeft = (width - this.A) + iMax + iMax2;
        }
        int gravity = getGravity() & org.objectweb.asm.w.Y1;
        if (gravity == 16) {
            int height2 = ((getHeight() + getPaddingTop()) - getPaddingBottom()) / 2;
            int i14 = this.B;
            int i15 = height2 - (i14 / 2);
            height = i14 + i15;
            paddingTop = i15;
        } else if (gravity != 80) {
            paddingTop = getPaddingTop();
            height = this.B + paddingTop;
        } else {
            height = getHeight() - getPaddingBottom();
            paddingTop = height - this.B;
        }
        this.D = paddingLeft;
        this.E = paddingTop;
        this.G = height;
        this.F = width;
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i10, int i11) {
        int intrinsicWidth;
        int intrinsicHeight;
        if (this.f2587s) {
            if (this.M == null) {
                this.M = D(this.f2581p);
            }
            if (this.Q == null) {
                this.Q = D(this.f2586r);
            }
        }
        Rect rect = this.f2594x2;
        Drawable drawable = this.f2566a;
        int intrinsicHeight2 = 0;
        if (drawable != null) {
            drawable.getPadding(rect);
            intrinsicWidth = (this.f2566a.getIntrinsicWidth() - rect.left) - rect.right;
            intrinsicHeight = this.f2566a.getIntrinsicHeight();
        } else {
            intrinsicWidth = 0;
            intrinsicHeight = 0;
        }
        this.C = Math.max(this.f2587s ? (this.f2576k * 2) + Math.max(this.M.getWidth(), this.Q.getWidth()) : 0, intrinsicWidth);
        Drawable drawable2 = this.f2571f;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            intrinsicHeight2 = this.f2571f.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int iMax = rect.left;
        int iMax2 = rect.right;
        Drawable drawable3 = this.f2566a;
        if (drawable3 != null) {
            Rect rectD = t0.d(drawable3);
            iMax = Math.max(iMax, rectD.left);
            iMax2 = Math.max(iMax2, rectD.right);
        }
        int iMax3 = this.H ? Math.max(this.f2577l, (this.C * 2) + iMax + iMax2) : this.f2577l;
        int iMax4 = Math.max(intrinsicHeight2, intrinsicHeight);
        this.A = iMax3;
        this.B = iMax4;
        super.onMeasure(i10, i11);
        if (getMeasuredHeight() < iMax4) {
            setMeasuredDimension(getMeasuredWidthAndState(), iMax4);
        }
    }

    @Override // android.view.View
    public void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.f2580o : this.f2585q;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0089  */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.f2593x.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            if (isEnabled() && C(x10, y10)) {
                this.f2588t = 1;
                this.f2590v = x10;
                this.f2591w = y10;
            }
        } else if (actionMasked == 1) {
            if (this.f2588t == 2) {
                f0(motionEvent);
                super.onTouchEvent(motionEvent);
                return true;
            }
            this.f2588t = 0;
            this.f2593x.clear();
        } else if (actionMasked == 2) {
            int i10 = this.f2588t;
            if (i10 == 1) {
                float x11 = motionEvent.getX();
                float y11 = motionEvent.getY();
                if (Math.abs(x11 - this.f2590v) > this.f2589u || Math.abs(y11 - this.f2591w) > this.f2589u) {
                    this.f2588t = 2;
                    getParent().requestDisallowInterceptTouchEvent(true);
                    this.f2590v = x11;
                    this.f2591w = y11;
                    return true;
                }
            } else if (i10 == 2) {
                float x12 = motionEvent.getX();
                int iV = v();
                float f10 = x12 - this.f2590v;
                float f11 = iV != 0 ? f10 / iV : f10 > 0.0f ? 1.0f : -1.0f;
                if (k2.b(this)) {
                    f11 = -f11;
                }
                float fG = g(this.f2596z + f11, 0.0f, 1.0f);
                if (fG != this.f2596z) {
                    this.f2590v = x12;
                    V(fG);
                }
                return true;
            }
        } else if (actionMasked == 3) {
        }
        return super.onTouchEvent(motionEvent);
    }

    public CharSequence p() {
        return this.f2585q;
    }

    public CharSequence q() {
        return this.f2580o;
    }

    public Drawable r() {
        return this.f2566a;
    }

    @Override // androidx.appcompat.widget.v0
    public void s(boolean z10) {
        i().e(z10);
        T(this.f2580o);
        R(this.f2585q);
        requestLayout();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        i().d(z10);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        super.setChecked(z10);
        boolean zIsChecked = isChecked();
        if (zIsChecked) {
            H();
        } else {
            G();
        }
        if (getWindowToken() != null && isLaidOut()) {
            a(zIsChecked);
        } else {
            e();
            V(zIsChecked ? 1.0f : 0.0f);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(@androidx.annotation.q0 ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(androidx.core.widget.q.G(this, callback));
    }

    @Override // android.widget.TextView
    public void setFilters(@androidx.annotation.o0 InputFilter[] inputFilterArr) {
        super.setFilters(i().a(inputFilterArr));
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }

    @androidx.annotation.x(from = 0.0d, to = 1.0d)
    protected final float u() {
        return this.f2596z;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected boolean verifyDrawable(@androidx.annotation.o0 Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f2566a || drawable == this.f2571f;
    }

    public int w() {
        return this.f2576k;
    }

    @androidx.annotation.q0
    public ColorStateList x() {
        return this.f2567b;
    }

    @androidx.annotation.q0
    public PorterDuff.Mode y() {
        return this.f2568c;
    }

    public Drawable z() {
        return this.f2571f;
    }

    public SwitchCompat(@androidx.annotation.o0 Context context, @androidx.annotation.q0 AttributeSet attributeSet) {
        this(context, attributeSet, a.b.f95575l3);
    }

    public SwitchCompat(@androidx.annotation.o0 Context context, @androidx.annotation.q0 AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f2567b = null;
        this.f2568c = null;
        this.f2569d = false;
        this.f2570e = false;
        this.f2572g = null;
        this.f2573h = null;
        this.f2574i = false;
        this.f2575j = false;
        this.f2593x = VelocityTracker.obtain();
        this.H = true;
        this.f2594x2 = new Rect();
        r1.a(this, getContext());
        TextPaint textPaint = new TextPaint(1);
        this.I = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        w1 w1VarG = w1.G(context, attributeSet, a.m.N5, i10, 0);
        androidx.core.view.y1.G1(this, context, a.m.N5, attributeSet, w1VarG.B(), i10, 0);
        Drawable drawableH = w1VarG.h(a.m.Q5);
        this.f2566a = drawableH;
        if (drawableH != null) {
            drawableH.setCallback(this);
        }
        Drawable drawableH2 = w1VarG.h(a.m.Z5);
        this.f2571f = drawableH2;
        if (drawableH2 != null) {
            drawableH2.setCallback(this);
        }
        T(w1VarG.x(a.m.O5));
        R(w1VarG.x(a.m.P5));
        this.f2587s = w1VarG.a(a.m.R5, true);
        this.f2576k = w1VarG.g(a.m.W5, 0);
        this.f2577l = w1VarG.g(a.m.T5, 0);
        this.f2578m = w1VarG.g(a.m.U5, 0);
        this.f2579n = w1VarG.a(a.m.S5, false);
        ColorStateList colorStateListD = w1VarG.d(a.m.X5);
        if (colorStateListD != null) {
            this.f2567b = colorStateListD;
            this.f2569d = true;
        }
        PorterDuff.Mode modeE = t0.e(w1VarG.o(a.m.Y5, -1), null);
        if (this.f2568c != modeE) {
            this.f2568c = modeE;
            this.f2570e = true;
        }
        if (this.f2569d || this.f2570e) {
            b();
        }
        ColorStateList colorStateListD2 = w1VarG.d(a.m.f96110a6);
        if (colorStateListD2 != null) {
            this.f2572g = colorStateListD2;
            this.f2574i = true;
        }
        PorterDuff.Mode modeE2 = t0.e(w1VarG.o(a.m.f96119b6, -1), null);
        if (this.f2573h != modeE2) {
            this.f2573h = modeE2;
            this.f2575j = true;
        }
        if (this.f2574i || this.f2575j) {
            d();
        }
        int iU = w1VarG.u(a.m.V5, 0);
        if (iU != 0) {
            M(context, iU);
        }
        h0 h0Var = new h0(this);
        this.Q1 = h0Var;
        h0Var.m(attributeSet, i10);
        w1VarG.I();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f2589u = viewConfiguration.getScaledTouchSlop();
        this.f2595y = viewConfiguration.getScaledMinimumFlingVelocity();
        i().c(attributeSet, i10);
        refreshDrawableState();
        setChecked(isChecked());
    }
}