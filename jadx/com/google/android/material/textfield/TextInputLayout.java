package com.google.android.material.textfield;

import android.R;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.c1;
import androidx.annotation.g0;
import androidx.annotation.g1;
import androidx.annotation.h1;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.u0;
import androidx.annotation.x0;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.t0;
import androidx.appcompat.widget.w1;
import androidx.core.view.y1;
import androidx.customview.view.AbsSavedState;
import androidx.transition.Fade;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.StaticLayoutBuilderCompat;
import com.google.android.material.shape.r;
import d.a;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.LinkedHashSet;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
public class TextInputLayout extends LinearLayout implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: i3, reason: collision with root package name */
    private static final int f81092i3 = 167;

    /* JADX INFO: renamed from: j3, reason: collision with root package name */
    private static final int f81093j3 = 87;

    /* JADX INFO: renamed from: k3, reason: collision with root package name */
    private static final int f81094k3 = 67;

    /* JADX INFO: renamed from: l3, reason: collision with root package name */
    private static final int f81095l3 = -1;

    /* JADX INFO: renamed from: m3, reason: collision with root package name */
    private static final int f81096m3 = -1;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    public static final int f81099p3 = 0;

    /* JADX INFO: renamed from: q3, reason: collision with root package name */
    public static final int f81100q3 = 1;

    /* JADX INFO: renamed from: r3, reason: collision with root package name */
    public static final int f81101r3 = 2;

    /* JADX INFO: renamed from: s3, reason: collision with root package name */
    public static final int f81102s3 = -1;

    /* JADX INFO: renamed from: t3, reason: collision with root package name */
    public static final int f81103t3 = 0;

    /* JADX INFO: renamed from: u3, reason: collision with root package name */
    public static final int f81104u3 = 1;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    public static final int f81105v3 = 2;

    /* JADX INFO: renamed from: w3, reason: collision with root package name */
    public static final int f81106w3 = 3;

    @q0
    private ColorStateList A;

    @androidx.annotation.l
    private int A2;

    @q0
    private ColorStateList B;

    @androidx.annotation.l
    private int B2;

    @q0
    private ColorStateList C;
    private final Rect C2;
    private boolean D;
    private final Rect D2;
    private CharSequence E;
    private final RectF E2;
    private boolean F;
    private Typeface F2;

    @q0
    private com.google.android.material.shape.k G;

    @q0
    private Drawable G2;
    private com.google.android.material.shape.k H;
    private int H2;
    private StateListDrawable I;
    private final LinkedHashSet<i> I2;

    @q0
    private Drawable J2;
    private int K2;
    private boolean L;
    private Drawable L2;

    @q0
    private com.google.android.material.shape.k M;
    private ColorStateList M2;
    private ColorStateList N2;

    @androidx.annotation.l
    private int O2;

    @androidx.annotation.l
    private int P2;

    @q0
    private com.google.android.material.shape.k Q;
    private final int Q1;

    @androidx.annotation.l
    private int Q2;
    private ColorStateList R2;

    @androidx.annotation.l
    private int S2;

    @androidx.annotation.l
    private int T2;

    @androidx.annotation.l
    private int U2;

    @androidx.annotation.l
    private int V2;

    @androidx.annotation.l
    private int W2;
    int X2;
    private boolean Y2;
    final com.google.android.material.internal.b Z2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final FrameLayout f81107a;

    /* JADX INFO: renamed from: a3, reason: collision with root package name */
    private boolean f81108a3;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    private final b0 f81109b;

    /* JADX INFO: renamed from: b3, reason: collision with root package name */
    private boolean f81110b3;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    private final t f81111c;

    /* JADX INFO: renamed from: c3, reason: collision with root package name */
    private ValueAnimator f81112c3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f81113d;

    /* JADX INFO: renamed from: d3, reason: collision with root package name */
    private boolean f81114d3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    EditText f81115e;

    /* JADX INFO: renamed from: e3, reason: collision with root package name */
    private boolean f81116e3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CharSequence f81117f;

    /* JADX INFO: renamed from: f3, reason: collision with root package name */
    private boolean f81118f3;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f81119g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f81120h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f81121i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f81122j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final w f81123k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    boolean f81124l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f81125m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f81126n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @o0
    private h f81127o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @q0
    private TextView f81128p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @o0
    private com.google.android.material.shape.r f81129p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private boolean f81130p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private int f81131p2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f81132q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f81133r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private CharSequence f81134s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f81135t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private TextView f81136u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @q0
    private ColorStateList f81137v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f81138w;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    private int f81139w2;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @q0
    private Fade f81140x;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private int f81141x2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @q0
    private Fade f81142y;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private int f81143y2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @q0
    private ColorStateList f81144z;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    private int f81145z2;

    /* JADX INFO: renamed from: o3, reason: collision with root package name */
    private static final String f81098o3 = "TextInputLayout";

    /* JADX INFO: renamed from: g3, reason: collision with root package name */
    private static final String f81090g3 = "TextInputLayout";

    /* JADX INFO: renamed from: h3, reason: collision with root package name */
    private static final int f81091h3 = a.n.f106138md;

    /* JADX INFO: renamed from: n3, reason: collision with root package name */
    private static final int[][] f81097n3 = {new int[]{R.attr.state_pressed}, new int[0]};

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @q0
        CharSequence f81146c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f81147d;

        class a implements Parcelable.ClassLoaderCreator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            @q0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(@o0 Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            @o0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(@o0 Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            @o0
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @o0
        public String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f81146c) + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@o0 Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            TextUtils.writeToParcel(this.f81146c, parcel, i10);
            parcel.writeInt(this.f81147d ? 1 : 0);
        }

        SavedState(@o0 Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f81146c = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f81147d = parcel.readInt() == 1;
        }
    }

    class a implements TextWatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f81148a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ EditText f81149b;

        a(EditText editText) {
            this.f81149b = editText;
            this.f81148a = editText.getLineCount();
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@o0 Editable editable) {
            TextInputLayout.this.Y3(!r0.f81116e3);
            TextInputLayout textInputLayout = TextInputLayout.this;
            if (textInputLayout.f81124l) {
                textInputLayout.N3(editable);
            }
            if (TextInputLayout.this.f81135t) {
                TextInputLayout.this.c4(editable);
            }
            int lineCount = this.f81149b.getLineCount();
            int i10 = this.f81148a;
            if (lineCount != i10) {
                if (lineCount < i10) {
                    int minimumHeight = this.f81149b.getMinimumHeight();
                    int i11 = TextInputLayout.this.X2;
                    if (minimumHeight != i11) {
                        this.f81149b.setMinimumHeight(i11);
                    }
                }
                this.f81148a = lineCount;
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class b extends androidx.core.view.a {
        b() {
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(@o0 View view, @o0 androidx.core.view.accessibility.b0 b0Var) {
            super.onInitializeAccessibilityNodeInfo(view, b0Var);
            b0Var.r2(false);
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f81111c.k();
        }
    }

    class d implements ValueAnimator.AnimatorUpdateListener {
        d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@o0 ValueAnimator valueAnimator) {
            TextInputLayout.this.Z2.F0(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public static class e extends androidx.core.view.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TextInputLayout f81154a;

        public e(@o0 TextInputLayout textInputLayout) {
            this.f81154a = textInputLayout;
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(@o0 View view, @o0 androidx.core.view.accessibility.b0 b0Var) {
            super.onInitializeAccessibilityNodeInfo(view, b0Var);
            EditText editTextF0 = this.f81154a.f0();
            CharSequence text = editTextF0 != null ? editTextF0.getText() : null;
            CharSequence charSequenceV0 = this.f81154a.v0();
            CharSequence charSequenceT0 = this.f81154a.t0();
            CharSequence charSequenceN0 = this.f81154a.n0();
            CharSequence charSequenceM0 = this.f81154a.M0();
            int iX = this.f81154a.X();
            CharSequence charSequenceY = this.f81154a.Y();
            boolean zIsEmpty = TextUtils.isEmpty(text);
            boolean zIsEmpty2 = TextUtils.isEmpty(charSequenceV0);
            boolean zL1 = this.f81154a.l1();
            boolean zIsEmpty3 = TextUtils.isEmpty(charSequenceN0);
            boolean z10 = (zIsEmpty3 && TextUtils.isEmpty(charSequenceY)) ? false : true;
            String string = !zIsEmpty2 ? charSequenceV0.toString() : "";
            if (!TextUtils.isEmpty(charSequenceT0) && this.f81154a.f81123k.y()) {
                if (TextUtils.isEmpty(string)) {
                    string = charSequenceT0.toString();
                } else {
                    string = string + ", " + ((Object) charSequenceT0);
                }
            }
            this.f81154a.f81109b.C(b0Var);
            if (!zIsEmpty) {
                b0Var.f2(text);
            } else if (!TextUtils.isEmpty(string)) {
                b0Var.f2(string);
                if (!zL1 && charSequenceM0 != null) {
                    b0Var.f2(string + ", " + ((Object) charSequenceM0));
                }
            } else if (charSequenceM0 != null) {
                b0Var.f2(charSequenceM0);
            }
            if (!TextUtils.isEmpty(string)) {
                b0Var.C1(string);
                b0Var.b2(zIsEmpty);
            }
            if (text == null || text.length() != iX) {
                iX = -1;
            }
            b0Var.L1(iX);
            if (z10) {
                if (zIsEmpty3) {
                    charSequenceN0 = charSequenceY;
                }
                b0Var.w1(charSequenceN0);
            }
            this.f81154a.f81111c.q().o(view, b0Var);
        }

        @Override // androidx.core.view.a
        public void onPopulateAccessibilityEvent(@o0 View view, @o0 AccessibilityEvent accessibilityEvent) {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            this.f81154a.f81111c.q().p(view, accessibilityEvent);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface f {
    }

    @c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface g {
    }

    public interface h {
        int a(@q0 Editable editable);
    }

    public interface i {
        void a(@o0 TextInputLayout textInputLayout);
    }

    public interface j {
        void a(@o0 TextInputLayout textInputLayout, int i10);
    }

    public TextInputLayout(@o0 Context context) {
        this(context, null);
    }

    private int A0(int i10, boolean z10) {
        int iC;
        if (!z10 && P0() != null) {
            iC = this.f81109b.d();
        } else {
            if (!z10 || X0() == null) {
                return this.f81115e.getCompoundPaddingLeft() + i10;
            }
            iC = this.f81111c.C();
        }
        return i10 + iC;
    }

    private int B0(int i10, boolean z10) {
        return i10 - ((z10 || X0() == null) ? (!z10 || P0() == null) ? this.f81115e.getCompoundPaddingRight() : this.f81109b.d() : this.f81111c.C());
    }

    private void C() {
        if (F()) {
            ((com.google.android.material.textfield.h) this.G).p1();
        }
    }

    private void D(boolean z10) {
        ValueAnimator valueAnimator = this.f81112c3;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f81112c3.cancel();
        }
        if (z10 && this.f81110b3) {
            n(1.0f);
        } else {
            this.Z2.F0(1.0f);
        }
        this.Y2 = false;
        if (F()) {
            u1();
        }
        b4();
        this.f81109b.n(false);
        this.f81111c.N(false);
    }

    private void D1() {
        TextView textView = this.f81136u;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    private Fade E() {
        Fade fade = new Fade();
        fade.F0(com.google.android.material.resources.b.h(getContext(), a.c.S9, 87));
        fade.H0(com.google.android.material.motion.k.g(getContext(), a.c.f104446ca, com.google.android.material.animation.c.f77797a));
        return fade;
    }

    private boolean F() {
        return this.D && !TextUtils.isEmpty(this.E) && (this.G instanceof com.google.android.material.textfield.h);
    }

    private boolean G3() {
        return (this.f81111c.L() || ((this.f81111c.E() && e1()) || this.f81111c.A() != null)) && this.f81111c.getMeasuredWidth() > 0;
    }

    private void H() {
        Iterator<i> it = this.I2.iterator();
        while (it.hasNext()) {
            it.next().a(this);
        }
    }

    private Drawable H0() {
        if (this.I == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.I = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, I0());
            this.I.addState(new int[0], e0(false));
        }
        return this.I;
    }

    private boolean H3() {
        return (U0() != null || (P0() != null && R0().getVisibility() == 0)) && this.f81109b.getMeasuredWidth() > 0;
    }

    private void I(Canvas canvas) {
        com.google.android.material.shape.k kVar;
        if (this.Q == null || (kVar = this.M) == null) {
            return;
        }
        kVar.draw(canvas);
        if (this.f81115e.isFocused()) {
            Rect bounds = this.Q.getBounds();
            Rect bounds2 = this.M.getBounds();
            float fI = this.Z2.I();
            int iCenterX = bounds2.centerX();
            bounds.left = com.google.android.material.animation.c.c(iCenterX, bounds2.left, fI);
            bounds.right = com.google.android.material.animation.c.c(iCenterX, bounds2.right, fI);
            this.Q.draw(canvas);
        }
    }

    private Drawable I0() {
        if (this.H == null) {
            this.H = e0(true);
        }
        return this.H;
    }

    private void I3() {
        if (this.f81136u == null || !this.f81135t || TextUtils.isEmpty(this.f81134s)) {
            return;
        }
        this.f81136u.setText(this.f81134s);
        androidx.transition.c0.b(this.f81107a, this.f81140x);
        this.f81136u.setVisibility(0);
        this.f81136u.bringToFront();
    }

    private void J(@o0 Canvas canvas) {
        if (this.D) {
            this.Z2.k(canvas);
        }
    }

    private static Drawable J0(Context context, com.google.android.material.shape.k kVar, int i10, int[][] iArr) {
        int iC = com.google.android.material.color.u.c(context, a.c.f104679s2, "TextInputLayout");
        com.google.android.material.shape.k kVar2 = new com.google.android.material.shape.k(kVar.f());
        int iT = com.google.android.material.color.u.t(i10, iC, 0.1f);
        kVar2.D0(new ColorStateList(iArr, new int[]{iT, 0}));
        kVar2.setTint(iC);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iT, iC});
        com.google.android.material.shape.k kVar3 = new com.google.android.material.shape.k(kVar.f());
        kVar3.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, kVar2, kVar3), kVar});
    }

    private void J3() {
        if (this.f81131p2 == 1) {
            if (com.google.android.material.resources.c.l(getContext())) {
                this.f81139w2 = getResources().getDimensionPixelSize(a.f.f105244de);
            } else if (com.google.android.material.resources.c.k(getContext())) {
                this.f81139w2 = getResources().getDimensionPixelSize(a.f.ce);
            }
        }
    }

    private void K(boolean z10) {
        ValueAnimator valueAnimator = this.f81112c3;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f81112c3.cancel();
        }
        if (z10 && this.f81110b3) {
            n(0.0f);
        } else {
            this.Z2.F0(0.0f);
        }
        if (F() && ((com.google.android.material.textfield.h) this.G).o1()) {
            C();
        }
        this.Y2 = true;
        b1();
        this.f81109b.n(true);
        this.f81111c.N(true);
    }

    private void K3(@o0 Rect rect) {
        com.google.android.material.shape.k kVar = this.M;
        if (kVar != null) {
            int i10 = rect.bottom;
            kVar.setBounds(rect.left, i10 - this.f81143y2, rect.right, i10);
        }
        com.google.android.material.shape.k kVar2 = this.Q;
        if (kVar2 != null) {
            int i11 = rect.bottom;
            kVar2.setBounds(rect.left, i11 - this.f81145z2, rect.right, i11);
        }
    }

    private void L3(int i10) {
        this.Z2.W0(i10);
        Rect rect = this.C2;
        com.google.android.material.internal.d.a(this, this.f81115e, rect);
        this.Z2.i0(t(rect));
        X3();
        m();
        V3(i10);
    }

    private void M3() {
        if (this.f81128p != null) {
            EditText editText = this.f81115e;
            N3(editText == null ? null : editText.getText());
        }
    }

    private void N2(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.E)) {
            return;
        }
        this.E = charSequence;
        this.Z2.Q0(charSequence);
        if (this.Y2) {
            return;
        }
        u1();
    }

    private static void O3(@o0 Context context, @o0 TextView textView, int i10, int i11, boolean z10) {
        textView.setContentDescription(context.getString(z10 ? a.m.f105904n : a.m.f105901m, Integer.valueOf(i10), Integer.valueOf(i11)));
    }

    private void P3() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        TextView textView = this.f81128p;
        if (textView != null) {
            C3(textView, this.f81126n ? this.f81132q : this.f81133r);
            if (!this.f81126n && (colorStateList2 = this.f81144z) != null) {
                this.f81128p.setTextColor(colorStateList2);
            }
            if (!this.f81126n || (colorStateList = this.A) == null) {
                return;
            }
            this.f81128p.setTextColor(colorStateList);
        }
    }

    @x0(29)
    private void Q3() {
        ColorStateList colorStateList;
        ColorStateList colorStateListL = this.B;
        if (colorStateListL == null) {
            colorStateListL = com.google.android.material.color.u.l(getContext(), a.b.F0);
        }
        EditText editText = this.f81115e;
        if (editText == null || editText.getTextCursorDrawable() == null) {
            return;
        }
        Drawable drawableMutate = this.f81115e.getTextCursorDrawable().mutate();
        if (n1() && (colorStateList = this.C) != null) {
            colorStateListL = colorStateList;
        }
        drawableMutate.setTintList(colorStateListL);
    }

    private void T3() {
        this.f81115e.setBackground(g0());
    }

    private void V3(int i10) {
        if (this.f81115e == null) {
            return;
        }
        float fE = this.Z2.E();
        float height = 0.0f;
        if (this.f81134s != null) {
            TextPaint textPaint = new TextPaint(129);
            textPaint.set(this.f81136u.getPaint());
            textPaint.setTextSize(this.f81136u.getTextSize());
            textPaint.setTypeface(this.f81136u.getTypeface());
            textPaint.setLetterSpacing(this.f81136u.getLetterSpacing());
            try {
                StaticLayoutBuilderCompat staticLayoutBuilderCompatC = StaticLayoutBuilderCompat.c(this.f81134s, textPaint, i10);
                staticLayoutBuilderCompatC.i(getLayoutDirection() == 1);
                staticLayoutBuilderCompatC.h(true);
                staticLayoutBuilderCompatC.j(this.f81136u.getLineSpacingExtra(), this.f81136u.getLineSpacingMultiplier());
                staticLayoutBuilderCompatC.m(new com.google.android.material.internal.y() { // from class: com.google.android.material.textfield.f0
                    @Override // com.google.android.material.internal.y
                    public final void a(StaticLayout.Builder builder) {
                        builder.setBreakStrategy(this.f81186a.f81136u.getBreakStrategy());
                    }
                });
                height = staticLayoutBuilderCompatC.a().getHeight() + (this.f81131p2 == 1 ? this.Z2.r() + this.f81139w2 + this.f81113d : 0.0f);
            } catch (StaticLayoutBuilderCompat.StaticLayoutBuilderCompatException e10) {
                e10.getCause().getMessage();
            }
        }
        float fMax = Math.max(fE, height);
        if (this.f81115e.getMeasuredHeight() < fMax) {
            this.f81115e.setMinimumHeight(Math.round(fMax));
        }
    }

    private boolean W3() {
        int iMax;
        if (this.f81115e == null || this.f81115e.getMeasuredHeight() >= (iMax = Math.max(this.f81111c.getMeasuredHeight(), this.f81109b.getMeasuredHeight()))) {
            return false;
        }
        this.f81115e.setMinimumHeight(iMax);
        return true;
    }

    private void X3() {
        if (this.f81131p2 != 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f81107a.getLayoutParams();
            int iX = x();
            if (iX != layoutParams.topMargin) {
                layoutParams.topMargin = iX;
                this.f81107a.requestLayout();
            }
        }
    }

    private void Z3(boolean z10, boolean z11) {
        ColorStateList colorStateList;
        TextView textView;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.f81115e;
        boolean z12 = false;
        boolean z13 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.f81115e;
        if (editText2 != null && editText2.hasFocus()) {
            z12 = true;
        }
        ColorStateList colorStateList2 = this.M2;
        if (colorStateList2 != null) {
            this.Z2.g0(colorStateList2);
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList3 = this.M2;
            this.Z2.g0(ColorStateList.valueOf(colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.W2) : this.W2));
        } else if (F3()) {
            this.Z2.g0(this.f81123k.r());
        } else if (this.f81126n && (textView = this.f81128p) != null) {
            this.Z2.g0(textView.getTextColors());
        } else if (z12 && (colorStateList = this.N2) != null) {
            this.Z2.n0(colorStateList);
        }
        if (z13 || !this.f81108a3 || (isEnabled() && z12)) {
            if (z11 || this.Y2) {
                D(z10);
                return;
            }
            return;
        }
        if (z11 || !this.Y2) {
            K(z10);
        }
    }

    private void a4() {
        EditText editText;
        if (this.f81136u == null || (editText = this.f81115e) == null) {
            return;
        }
        this.f81136u.setGravity(editText.getGravity());
        this.f81136u.setPadding(this.f81115e.getCompoundPaddingLeft(), this.f81115e.getCompoundPaddingTop(), this.f81115e.getCompoundPaddingRight(), this.f81115e.getCompoundPaddingBottom());
    }

    private void b1() {
        TextView textView = this.f81136u;
        if (textView == null || !this.f81135t) {
            return;
        }
        textView.setText((CharSequence) null);
        androidx.transition.c0.b(this.f81107a, this.f81142y);
        this.f81136u.setVisibility(4);
    }

    private void b4() {
        EditText editText = this.f81115e;
        c4(editText == null ? null : editText.getText());
    }

    public static /* synthetic */ int c(Editable editable) {
        if (editable != null) {
            return editable.length();
        }
        return 0;
    }

    private void c2() {
        EditText editText = this.f81115e;
        if (editText instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i10 = this.f81131p2;
                if (i10 == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(I0());
                } else if (i10 == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(H0());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c4(@q0 Editable editable) {
        if (this.f81127o.a(editable) != 0 || this.Y2) {
            b1();
        } else {
            I3();
        }
    }

    private void d2(EditText editText) {
        if (this.f81115e != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (k0() != 3) {
            boolean z10 = editText instanceof TextInputEditText;
        }
        this.f81115e = editText;
        int i10 = this.f81119g;
        if (i10 != -1) {
            V2(i10);
        } else {
            W2(this.f81121i);
        }
        int i11 = this.f81120h;
        if (i11 != -1) {
            S2(i11);
        } else {
            T2(this.f81122j);
        }
        this.L = false;
        t1();
        D3(new e(this));
        this.Z2.T0(this.f81115e.getTypeface());
        this.Z2.C0(this.f81115e.getTextSize());
        this.Z2.w0(this.f81115e.getLetterSpacing());
        int gravity = this.f81115e.getGravity();
        this.Z2.o0((gravity & (-113)) | 48);
        this.Z2.B0(gravity);
        this.X2 = editText.getMinimumHeight();
        this.f81115e.addTextChangedListener(new a(editText));
        if (this.M2 == null) {
            this.M2 = this.f81115e.getHintTextColors();
        }
        if (this.D) {
            if (TextUtils.isEmpty(this.E)) {
                CharSequence hint = this.f81115e.getHint();
                this.f81117f = hint;
                K2(hint);
                this.f81115e.setHint((CharSequence) null);
            }
            this.F = true;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            Q3();
        }
        if (this.f81128p != null) {
            N3(this.f81115e.getText());
        }
        S3();
        this.f81123k.e();
        this.f81109b.bringToFront();
        this.f81111c.bringToFront();
        H();
        this.f81111c.F0();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        Z3(false, true);
    }

    private void d4(boolean z10, boolean z11) {
        int defaultColor = this.R2.getDefaultColor();
        int colorForState = this.R2.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.R2.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z10) {
            this.A2 = colorForState2;
        } else if (z11) {
            this.A2 = colorForState;
        } else {
            this.A2 = defaultColor;
        }
    }

    private com.google.android.material.shape.k e0(boolean z10) {
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(a.f.sh);
        float f10 = z10 ? dimensionPixelOffset : 0.0f;
        EditText editText = this.f81115e;
        float fQ = editText instanceof MaterialAutoCompleteTextView ? ((MaterialAutoCompleteTextView) editText).q() : getResources().getDimensionPixelOffset(a.f.f105357l6);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(a.f.eg);
        r.b bVar = new r.b();
        bVar.L(f10);
        bVar.Q(f10);
        bVar.x(dimensionPixelOffset);
        bVar.C(dimensionPixelOffset);
        com.google.android.material.shape.r rVarM = bVar.m();
        EditText editText2 = this.f81115e;
        com.google.android.material.shape.k kVarW = com.google.android.material.shape.k.w(getContext(), fQ, editText2 instanceof MaterialAutoCompleteTextView ? ((MaterialAutoCompleteTextView) editText2).n() : null);
        kVarW.n(rVarM);
        kVarW.G0(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        return kVarW;
    }

    @q0
    private Drawable g0() {
        EditText editText = this.f81115e;
        if (!(editText instanceof AutoCompleteTextView) || q.a(editText)) {
            return this.G;
        }
        int iD = com.google.android.material.color.u.d(this.f81115e, a.b.G0);
        int i10 = this.f81131p2;
        if (i10 == 2) {
            return J0(getContext(), this.G, iD, f81097n3);
        }
        if (i10 == 1) {
            return s0(this.G, this.B2, iD, f81097n3);
        }
        return null;
    }

    private void i3(boolean z10) {
        if (this.f81135t == z10) {
            return;
        }
        if (z10) {
            l();
        } else {
            D1();
            this.f81136u = null;
        }
        this.f81135t = z10;
    }

    private void l() {
        TextView textView = this.f81136u;
        if (textView != null) {
            this.f81107a.addView(textView);
            this.f81136u.setVisibility(0);
        }
    }

    private void m() {
        if (this.f81115e == null || this.f81131p2 != 1) {
            return;
        }
        if (!m1()) {
            EditText editText = this.f81115e;
            editText.setPaddingRelative(editText.getPaddingStart(), (int) (this.Z2.r() + this.f81113d), this.f81115e.getPaddingEnd(), getResources().getDimensionPixelSize(a.f.Yd));
        } else if (com.google.android.material.resources.c.l(getContext())) {
            EditText editText2 = this.f81115e;
            editText2.setPaddingRelative(editText2.getPaddingStart(), getResources().getDimensionPixelSize(a.f.be), this.f81115e.getPaddingEnd(), getResources().getDimensionPixelSize(a.f.ae));
        } else if (com.google.android.material.resources.c.k(getContext())) {
            EditText editText3 = this.f81115e;
            editText3.setPaddingRelative(editText3.getPaddingStart(), getResources().getDimensionPixelSize(a.f.Zd), this.f81115e.getPaddingEnd(), getResources().getDimensionPixelSize(a.f.Yd));
        }
    }

    private boolean m1() {
        return y0() == 1;
    }

    private boolean n1() {
        if (F3()) {
            return true;
        }
        return this.f81128p != null && this.f81126n;
    }

    private void o() {
        com.google.android.material.shape.k kVar = this.G;
        if (kVar == null) {
            return;
        }
        com.google.android.material.shape.r rVarF = kVar.f();
        com.google.android.material.shape.r rVar = this.f81129p0;
        if (rVarF != rVar) {
            this.G.n(rVar);
        }
        if (y()) {
            this.G.V0(this.f81141x2, this.A2);
        }
        int iS = s();
        this.B2 = iS;
        this.G.D0(ColorStateList.valueOf(iS));
        p();
        U3();
    }

    private void p() {
        if (this.M == null || this.Q == null) {
            return;
        }
        if (z()) {
            this.M.D0(this.f81115e.isFocused() ? ColorStateList.valueOf(this.O2) : ColorStateList.valueOf(this.A2));
            this.Q.D0(ColorStateList.valueOf(this.A2));
        }
        invalidate();
    }

    private void q(@o0 RectF rectF) {
        float f10 = rectF.left;
        int i10 = this.Q1;
        rectF.left = f10 - i10;
        rectF.right += i10;
    }

    private boolean q1() {
        return this.f81131p2 == 1 && this.f81115e.getMinLines() <= 1;
    }

    private void r() {
        int i10 = this.f81131p2;
        if (i10 == 0) {
            this.G = null;
            this.M = null;
            this.Q = null;
        } else if (i10 == 1) {
            this.G = new com.google.android.material.shape.k(this.f81129p0);
            this.M = new com.google.android.material.shape.k();
            this.Q = new com.google.android.material.shape.k();
        } else {
            if (i10 != 2) {
                throw new IllegalArgumentException(android.support.v4.media.b.a(new StringBuilder(), this.f81131p2, " is illegal; only @BoxBackgroundMode constants are supported."));
            }
            if (!this.D || (this.G instanceof com.google.android.material.textfield.h)) {
                this.G = new com.google.android.material.shape.k(this.f81129p0);
            } else {
                this.G = com.google.android.material.textfield.h.m1(this.f81129p0);
            }
            this.M = null;
            this.Q = null;
        }
    }

    private int s() {
        int i10 = this.B2;
        if (this.f81131p2 != 1) {
            return i10;
        }
        return androidx.core.graphics.h.v(this.B2, com.google.android.material.color.u.b(getContext(), a.c.f104679s2, 0));
    }

    private static Drawable s0(com.google.android.material.shape.k kVar, int i10, int i11, int[][] iArr) {
        return new RippleDrawable(new ColorStateList(iArr, new int[]{com.google.android.material.color.u.t(i11, i10, 0.1f), i10}), kVar, kVar);
    }

    @o0
    private Rect t(@o0 Rect rect) {
        if (this.f81115e == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.D2;
        boolean z10 = getLayoutDirection() == 1;
        rect2.bottom = rect.bottom;
        int i10 = this.f81131p2;
        if (i10 == 1) {
            rect2.left = A0(rect.left, z10);
            rect2.top = rect.top + this.f81139w2;
            rect2.right = B0(rect.right, z10);
            return rect2;
        }
        if (i10 != 2) {
            rect2.left = A0(rect.left, z10);
            rect2.top = getPaddingTop();
            rect2.right = B0(rect.right, z10);
            return rect2;
        }
        rect2.left = this.f81115e.getPaddingLeft() + rect.left;
        rect2.top = rect.top - x();
        rect2.right = rect.right - this.f81115e.getPaddingRight();
        return rect2;
    }

    private void t1() {
        r();
        U3();
        e4();
        J3();
        m();
        if (this.f81131p2 != 0) {
            X3();
        }
        c2();
    }

    private int u(@o0 Rect rect, @o0 Rect rect2, float f10) {
        return q1() ? (int) (rect2.top + f10) : rect.bottom - this.f81115e.getCompoundPaddingBottom();
    }

    private void u1() {
        if (F()) {
            RectF rectF = this.E2;
            this.Z2.o(rectF, this.f81115e.getWidth(), this.f81115e.getGravity());
            if (rectF.width() <= 0.0f || rectF.height() <= 0.0f) {
                return;
            }
            q(rectF);
            rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.f81141x2);
            rectF.top = 0.0f;
            ((com.google.android.material.textfield.h) this.G).r1(rectF);
        }
    }

    private int v(@o0 Rect rect, float f10) {
        if (q1()) {
            return (int) (rect.centerY() - (f10 / 2.0f));
        }
        return (this.f81115e.getCompoundPaddingTop() + rect.top) - ((this.f81131p2 != 0 || m1()) ? 0 : (int) (this.Z2.F() / 2.0f));
    }

    @o0
    private Rect w(@o0 Rect rect) {
        if (this.f81115e == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.D2;
        float F = m1() ? this.Z2.F() : this.Z2.C() * this.Z2.z();
        rect2.left = this.f81115e.getCompoundPaddingLeft() + rect.left;
        rect2.top = v(rect, F);
        rect2.right = rect.right - this.f81115e.getCompoundPaddingRight();
        rect2.bottom = u(rect, rect2, F);
        return rect2;
    }

    private void w1() {
        if (!F() || this.Y2) {
            return;
        }
        C();
        u1();
    }

    private int x() {
        if (!this.D) {
            return 0;
        }
        int i10 = this.f81131p2;
        if (i10 == 0) {
            return (int) this.Z2.r();
        }
        if (i10 != 2) {
            return 0;
        }
        return m1() ? (int) (this.Z2.r() / 2.0f) : Math.max(0, (int) (this.Z2.r() - (this.Z2.n() / 2.0f)));
    }

    private static void x1(@o0 ViewGroup viewGroup, boolean z10) {
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            childAt.setEnabled(z10);
            if (childAt instanceof ViewGroup) {
                x1((ViewGroup) childAt, z10);
            }
        }
    }

    private boolean y() {
        return this.f81131p2 == 2 && z();
    }

    private boolean z() {
        return this.f81141x2 > -1 && this.A2 != 0;
    }

    public void A() {
        this.I2.clear();
    }

    public void A1() {
        this.f81109b.o();
    }

    public void A2(@q0 ColorStateList colorStateList) {
        this.f81111c.m0(colorStateList);
    }

    public void A3(@h1 int i10) {
        this.f81111c.x0(i10);
    }

    public void B() {
        this.f81111c.l();
    }

    public void B1(@o0 i iVar) {
        this.I2.remove(iVar);
    }

    public void B2(@q0 PorterDuff.Mode mode) {
        this.f81111c.n0(mode);
    }

    public void B3(@o0 ColorStateList colorStateList) {
        this.f81111c.y0(colorStateList);
    }

    @o0
    public h C0() {
        return this.f81127o;
    }

    public void C1(@o0 j jVar) {
        this.f81111c.S(jVar);
    }

    public void C2(@h1 int i10) {
        this.f81123k.L(i10);
    }

    void C3(@o0 TextView textView, @h1 int i10) {
        try {
            textView.setTextAppearance(i10);
            if (textView.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        textView.setTextAppearance(a.l.K2);
        textView.setTextColor(androidx.core.content.e.getColor(getContext(), a.e.C));
    }

    public int D0() {
        return this.f81120h;
    }

    public void D2(@q0 ColorStateList colorStateList) {
        this.f81123k.M(colorStateList);
    }

    public void D3(@q0 e eVar) {
        EditText editText = this.f81115e;
        if (editText != null) {
            y1.I1(editText, eVar);
        }
    }

    @u0
    public int E0() {
        return this.f81122j;
    }

    public void E1(@androidx.annotation.l int i10) {
        if (this.B2 != i10) {
            this.B2 = i10;
            this.S2 = i10;
            this.U2 = i10;
            this.V2 = i10;
            o();
        }
    }

    public void E2(boolean z10) {
        if (this.f81108a3 != z10) {
            this.f81108a3 = z10;
            Y3(false);
        }
    }

    public void E3(@q0 Typeface typeface) {
        if (typeface != this.F2) {
            this.F2 = typeface;
            this.Z2.T0(typeface);
            this.f81123k.R(typeface);
            TextView textView = this.f81128p;
            if (textView != null) {
                textView.setTypeface(typeface);
            }
        }
    }

    public int F0() {
        return this.f81119g;
    }

    public void F1(@androidx.annotation.n int i10) {
        E1(androidx.core.content.e.getColor(getContext(), i10));
    }

    public void F2(@q0 CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            if (i1()) {
                H2(false);
            }
        } else {
            if (!i1()) {
                H2(true);
            }
            this.f81123k.V(charSequence);
        }
    }

    boolean F3() {
        return this.f81123k.l();
    }

    @m1
    boolean G() {
        return F() && ((com.google.android.material.textfield.h) this.G).o1();
    }

    @u0
    public int G0() {
        return this.f81121i;
    }

    public void G1(@o0 ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.S2 = defaultColor;
        this.B2 = defaultColor;
        this.T2 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.U2 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.V2 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        o();
    }

    public void G2(@q0 ColorStateList colorStateList) {
        this.f81123k.P(colorStateList);
    }

    public void H1(int i10) {
        if (i10 == this.f81131p2) {
            return;
        }
        this.f81131p2 = i10;
        if (this.f81115e != null) {
            t1();
        }
    }

    public void H2(boolean z10) {
        this.f81123k.O(z10);
    }

    public void I1(int i10) {
        this.f81139w2 = i10;
    }

    public void I2(@h1 int i10) {
        this.f81123k.N(i10);
    }

    public void J1(int i10) {
        r.b bVarF = this.f81129p0.F();
        bVarF.J(i10, this.f81129p0.A());
        bVarF.O(i10, this.f81129p0.C());
        bVarF.v(i10, this.f81129p0.s());
        bVarF.A(i10, this.f81129p0.u());
        this.f81129p0 = bVarF.m();
        o();
    }

    public void J2(@g1 int i10) {
        K2(i10 != 0 ? getResources().getText(i10) : null);
    }

    @q0
    @Deprecated
    public CharSequence K0() {
        return this.f81111c.y();
    }

    public void K1(float f10, float f11, float f12, float f13) {
        boolean z10 = getLayoutDirection() == 1;
        this.f81130p1 = z10;
        float f14 = z10 ? f11 : f10;
        if (!z10) {
            f10 = f11;
        }
        float f15 = z10 ? f13 : f12;
        if (!z10) {
            f12 = f13;
        }
        com.google.android.material.shape.k kVar = this.G;
        if (kVar != null && kVar.f0() == f14 && this.G.g0() == f10 && this.G.C() == f15 && this.G.D() == f12) {
            return;
        }
        r.b bVarF = this.f81129p0.F();
        bVarF.L(f14);
        bVarF.Q(f10);
        bVarF.x(f15);
        bVarF.C(f12);
        this.f81129p0 = bVarF.m();
        o();
    }

    public void K2(@q0 CharSequence charSequence) {
        if (this.D) {
            N2(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    @o0
    com.google.android.material.shape.k L() {
        int i10 = this.f81131p2;
        if (i10 == 1 || i10 == 2) {
            return this.G;
        }
        throw new IllegalStateException();
    }

    @q0
    @Deprecated
    public Drawable L0() {
        return this.f81111c.z();
    }

    public void L1(@androidx.annotation.q int i10, @androidx.annotation.q int i11, @androidx.annotation.q int i12, @androidx.annotation.q int i13) {
        K1(getContext().getResources().getDimension(i10), getContext().getResources().getDimension(i11), getContext().getResources().getDimension(i13), getContext().getResources().getDimension(i12));
    }

    public void L2(boolean z10) {
        this.f81110b3 = z10;
    }

    public int M() {
        return this.B2;
    }

    @q0
    public CharSequence M0() {
        if (this.f81135t) {
            return this.f81134s;
        }
        return null;
    }

    public void M1(@androidx.annotation.l int i10) {
        if (this.Q2 != i10) {
            this.Q2 = i10;
            e4();
        }
    }

    public void M2(boolean z10) {
        if (z10 != this.D) {
            this.D = z10;
            if (z10) {
                CharSequence hint = this.f81115e.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.E)) {
                        K2(hint);
                    }
                    this.f81115e.setHint((CharSequence) null);
                }
                this.F = true;
            } else {
                this.F = false;
                if (!TextUtils.isEmpty(this.E) && TextUtils.isEmpty(this.f81115e.getHint())) {
                    this.f81115e.setHint(this.E);
                }
                N2(null);
            }
            if (this.f81115e != null) {
                X3();
            }
        }
    }

    public int N() {
        return this.f81131p2;
    }

    @h1
    public int N0() {
        return this.f81138w;
    }

    public void N1(@o0 ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.O2 = colorStateList.getDefaultColor();
            this.W2 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.P2 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.Q2 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.Q2 != colorStateList.getDefaultColor()) {
            this.Q2 = colorStateList.getDefaultColor();
        }
        e4();
    }

    void N3(@q0 Editable editable) {
        int iA = this.f81127o.a(editable);
        boolean z10 = this.f81126n;
        int i10 = this.f81125m;
        if (i10 == -1) {
            this.f81128p.setText(String.valueOf(iA));
            this.f81128p.setContentDescription(null);
            this.f81126n = false;
        } else {
            this.f81126n = iA > i10;
            O3(getContext(), this.f81128p, iA, this.f81125m, this.f81126n);
            if (z10 != this.f81126n) {
                P3();
            }
            this.f81128p.setText(androidx.core.text.a.c().q(getContext().getString(a.m.f105907o, Integer.valueOf(iA), Integer.valueOf(this.f81125m))));
        }
        if (this.f81115e == null || z10 == this.f81126n) {
            return;
        }
        Y3(false);
        e4();
        S3();
    }

    public int O() {
        return this.f81139w2;
    }

    @q0
    public ColorStateList O0() {
        return this.f81137v;
    }

    public void O1(@q0 ColorStateList colorStateList) {
        if (this.R2 != colorStateList) {
            this.R2 = colorStateList;
            e4();
        }
    }

    public void O2(int i10) {
        this.Z2.k0(i10);
        this.Z2.x0(i10);
        requestLayout();
    }

    public float P() {
        return getLayoutDirection() == 1 ? this.f81129p0.s().a(this.E2) : this.f81129p0.u().a(this.E2);
    }

    @q0
    public CharSequence P0() {
        return this.f81109b.b();
    }

    public void P1(int i10) {
        this.f81143y2 = i10;
        e4();
    }

    public void P2(@h1 int i10) {
        this.Z2.l0(i10);
        this.N2 = this.Z2.p();
        if (this.f81115e != null) {
            Y3(false);
            X3();
        }
    }

    public float Q() {
        return getLayoutDirection() == 1 ? this.f81129p0.u().a(this.E2) : this.f81129p0.s().a(this.E2);
    }

    @q0
    public ColorStateList Q0() {
        return this.f81109b.c();
    }

    public void Q1(int i10) {
        this.f81145z2 = i10;
        e4();
    }

    public void Q2(@q0 ColorStateList colorStateList) {
        if (this.N2 != colorStateList) {
            if (this.M2 == null) {
                this.Z2.n0(colorStateList);
            }
            this.N2 = colorStateList;
            if (this.f81115e != null) {
                Y3(false);
            }
        }
    }

    public float R() {
        return getLayoutDirection() == 1 ? this.f81129p0.A().a(this.E2) : this.f81129p0.C().a(this.E2);
    }

    @o0
    public TextView R0() {
        return this.f81109b.e();
    }

    public void R1(@androidx.annotation.q int i10) {
        Q1(getResources().getDimensionPixelSize(i10));
    }

    public void R2(@o0 h hVar) {
        this.f81127o = hVar;
    }

    boolean R3() {
        boolean z10;
        if (this.f81115e == null) {
            return false;
        }
        boolean z11 = true;
        if (H3()) {
            int iMax = Math.max(0, this.f81109b.getMeasuredWidth() - this.f81115e.getPaddingLeft());
            if (this.G2 == null || this.H2 != iMax) {
                ColorDrawable colorDrawable = new ColorDrawable();
                this.G2 = colorDrawable;
                this.H2 = iMax;
                colorDrawable.setBounds(0, 0, iMax, 1);
            }
            Drawable[] compoundDrawablesRelative = this.f81115e.getCompoundDrawablesRelative();
            Drawable drawable = compoundDrawablesRelative[0];
            Drawable drawable2 = this.G2;
            if (drawable != drawable2) {
                this.f81115e.setCompoundDrawablesRelative(drawable2, compoundDrawablesRelative[1], compoundDrawablesRelative[2], compoundDrawablesRelative[3]);
                z10 = true;
            }
            z10 = false;
        } else {
            if (this.G2 != null) {
                Drawable[] compoundDrawablesRelative2 = this.f81115e.getCompoundDrawablesRelative();
                this.f81115e.setCompoundDrawablesRelative(null, compoundDrawablesRelative2[1], compoundDrawablesRelative2[2], compoundDrawablesRelative2[3]);
                this.G2 = null;
                z10 = true;
            }
            z10 = false;
        }
        if (G3()) {
            int measuredWidth = this.f81111c.D().getMeasuredWidth() - this.f81115e.getPaddingRight();
            CheckableImageButton checkableImageButtonO = this.f81111c.o();
            if (checkableImageButtonO != null) {
                measuredWidth = ((ViewGroup.MarginLayoutParams) checkableImageButtonO.getLayoutParams()).getMarginStart() + checkableImageButtonO.getMeasuredWidth() + measuredWidth;
            }
            int iMax2 = Math.max(0, measuredWidth);
            Drawable[] compoundDrawablesRelative3 = this.f81115e.getCompoundDrawablesRelative();
            Drawable drawable3 = this.J2;
            if (drawable3 != null && this.K2 != iMax2) {
                this.K2 = iMax2;
                drawable3.setBounds(0, 0, iMax2, 1);
                this.f81115e.setCompoundDrawablesRelative(compoundDrawablesRelative3[0], compoundDrawablesRelative3[1], this.J2, compoundDrawablesRelative3[3]);
                return true;
            }
            if (drawable3 == null) {
                ColorDrawable colorDrawable2 = new ColorDrawable();
                this.J2 = colorDrawable2;
                this.K2 = iMax2;
                colorDrawable2.setBounds(0, 0, iMax2, 1);
            }
            Drawable drawable4 = compoundDrawablesRelative3[2];
            Drawable drawable5 = this.J2;
            if (drawable4 != drawable5) {
                this.L2 = drawable4;
                this.f81115e.setCompoundDrawablesRelative(compoundDrawablesRelative3[0], compoundDrawablesRelative3[1], drawable5, compoundDrawablesRelative3[3]);
                return true;
            }
        } else if (this.J2 != null) {
            Drawable[] compoundDrawablesRelative4 = this.f81115e.getCompoundDrawablesRelative();
            if (compoundDrawablesRelative4[2] == this.J2) {
                this.f81115e.setCompoundDrawablesRelative(compoundDrawablesRelative4[0], compoundDrawablesRelative4[1], this.L2, compoundDrawablesRelative4[3]);
            } else {
                z11 = z10;
            }
            this.J2 = null;
            return z11;
        }
        return z10;
    }

    public float S() {
        return getLayoutDirection() == 1 ? this.f81129p0.C().a(this.E2) : this.f81129p0.A().a(this.E2);
    }

    @o0
    public com.google.android.material.shape.r S0() {
        return this.f81129p0;
    }

    public void S1(@androidx.annotation.q int i10) {
        P1(getResources().getDimensionPixelSize(i10));
    }

    public void S2(int i10) {
        this.f81120h = i10;
        EditText editText = this.f81115e;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMaxEms(i10);
    }

    void S3() {
        Drawable background;
        TextView textView;
        EditText editText = this.f81115e;
        if (editText == null || this.f81131p2 != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        t0.a(background);
        Drawable drawableMutate = background.mutate();
        if (F3()) {
            drawableMutate.setColorFilter(androidx.appcompat.widget.s.e(q0(), PorterDuff.Mode.SRC_IN));
        } else if (this.f81126n && (textView = this.f81128p) != null) {
            drawableMutate.setColorFilter(androidx.appcompat.widget.s.e(textView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            drawableMutate.clearColorFilter();
            this.f81115e.refreshDrawableState();
        }
    }

    public int T() {
        return this.Q2;
    }

    @q0
    public CharSequence T0() {
        return this.f81109b.f();
    }

    public void T1(boolean z10) {
        if (this.f81124l != z10) {
            if (z10) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null);
                this.f81128p = appCompatTextView;
                appCompatTextView.setId(a.h.R2);
                Typeface typeface = this.F2;
                if (typeface != null) {
                    this.f81128p.setTypeface(typeface);
                }
                this.f81128p.setMaxLines(1);
                this.f81123k.d(this.f81128p, 2);
                ((ViewGroup.MarginLayoutParams) this.f81128p.getLayoutParams()).setMarginStart(getResources().getDimensionPixelOffset(a.f.Vh));
                P3();
                M3();
            } else {
                this.f81123k.G(this.f81128p, 2);
                this.f81128p = null;
            }
            this.f81124l = z10;
        }
    }

    public void T2(@u0 int i10) {
        this.f81122j = i10;
        EditText editText = this.f81115e;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMaxWidth(i10);
    }

    @q0
    public ColorStateList U() {
        return this.R2;
    }

    @q0
    public Drawable U0() {
        return this.f81109b.g();
    }

    public void U1(int i10) {
        if (this.f81125m != i10) {
            if (i10 > 0) {
                this.f81125m = i10;
            } else {
                this.f81125m = -1;
            }
            if (this.f81124l) {
                M3();
            }
        }
    }

    public void U2(@androidx.annotation.q int i10) {
        T2(getContext().getResources().getDimensionPixelSize(i10));
    }

    void U3() {
        EditText editText = this.f81115e;
        if (editText == null || this.G == null) {
            return;
        }
        if ((this.L || editText.getBackground() == null) && this.f81131p2 != 0) {
            T3();
            this.L = true;
        }
    }

    public int V() {
        return this.f81143y2;
    }

    public int V0() {
        return this.f81109b.h();
    }

    public void V1(int i10) {
        if (this.f81132q != i10) {
            this.f81132q = i10;
            P3();
        }
    }

    public void V2(int i10) {
        this.f81119g = i10;
        EditText editText = this.f81115e;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMinEms(i10);
    }

    public int W() {
        return this.f81145z2;
    }

    @o0
    public ImageView.ScaleType W0() {
        return this.f81109b.i();
    }

    public void W1(@q0 ColorStateList colorStateList) {
        if (this.A != colorStateList) {
            this.A = colorStateList;
            P3();
        }
    }

    public void W2(@u0 int i10) {
        this.f81121i = i10;
        EditText editText = this.f81115e;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMinWidth(i10);
    }

    public int X() {
        return this.f81125m;
    }

    @q0
    public CharSequence X0() {
        return this.f81111c.A();
    }

    public void X1(int i10) {
        if (this.f81133r != i10) {
            this.f81133r = i10;
            P3();
        }
    }

    public void X2(@androidx.annotation.q int i10) {
        W2(getContext().getResources().getDimensionPixelSize(i10));
    }

    @q0
    CharSequence Y() {
        TextView textView;
        if (this.f81124l && this.f81126n && (textView = this.f81128p) != null) {
            return textView.getContentDescription();
        }
        return null;
    }

    @q0
    public ColorStateList Y0() {
        return this.f81111c.B();
    }

    public void Y1(@q0 ColorStateList colorStateList) {
        if (this.f81144z != colorStateList) {
            this.f81144z = colorStateList;
            P3();
        }
    }

    @Deprecated
    public void Y2(@g1 int i10) {
        this.f81111c.p0(i10);
    }

    void Y3(boolean z10) {
        Z3(z10, false);
    }

    @q0
    public ColorStateList Z() {
        return this.A;
    }

    @o0
    public TextView Z0() {
        return this.f81111c.D();
    }

    @x0(29)
    public void Z1(@q0 ColorStateList colorStateList) {
        if (this.B != colorStateList) {
            this.B = colorStateList;
            Q3();
        }
    }

    @Deprecated
    public void Z2(@q0 CharSequence charSequence) {
        this.f81111c.q0(charSequence);
    }

    @q0
    public ColorStateList a0() {
        return this.f81144z;
    }

    @q0
    public Typeface a1() {
        return this.F2;
    }

    @x0(29)
    public void a2(@q0 ColorStateList colorStateList) {
        if (this.C != colorStateList) {
            this.C = colorStateList;
            if (n1()) {
                Q3();
            }
        }
    }

    @Deprecated
    public void a3(@androidx.annotation.v int i10) {
        this.f81111c.r0(i10);
    }

    @Override // android.view.ViewGroup
    public void addView(@o0 View view, int i10, @o0 ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i10, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        this.f81107a.addView(view, layoutParams2);
        this.f81107a.setLayoutParams(layoutParams);
        X3();
        d2((EditText) view);
    }

    @q0
    @x0(29)
    public ColorStateList b0() {
        return this.B;
    }

    public void b2(@q0 ColorStateList colorStateList) {
        this.M2 = colorStateList;
        this.N2 = colorStateList;
        if (this.f81115e != null) {
            Y3(false);
        }
    }

    @Deprecated
    public void b3(@q0 Drawable drawable) {
        this.f81111c.s0(drawable);
    }

    @q0
    @x0(29)
    public ColorStateList c0() {
        return this.C;
    }

    public boolean c1() {
        return this.f81124l;
    }

    @Deprecated
    public void c3(boolean z10) {
        this.f81111c.t0(z10);
    }

    @q0
    public ColorStateList d0() {
        return this.M2;
    }

    public boolean d1() {
        return this.f81111c.I();
    }

    @Deprecated
    public void d3(@q0 ColorStateList colorStateList) {
        this.f81111c.u0(colorStateList);
    }

    @Override // android.view.ViewGroup, android.view.View
    @x0(26)
    public void dispatchProvideAutofillStructure(@o0 ViewStructure viewStructure, int i10) {
        EditText editText = this.f81115e;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i10);
            return;
        }
        if (this.f81117f != null) {
            boolean z10 = this.F;
            this.F = false;
            CharSequence hint = editText.getHint();
            this.f81115e.setHint(this.f81117f);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i10);
                return;
            } finally {
                this.f81115e.setHint(hint);
                this.F = z10;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i10);
        onProvideAutofillVirtualStructure(viewStructure, i10);
        viewStructure.setChildCount(this.f81107a.getChildCount());
        for (int i11 = 0; i11 < this.f81107a.getChildCount(); i11++) {
            View childAt = this.f81107a.getChildAt(i11);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i11);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i10);
            if (childAt == this.f81115e) {
                viewStructureNewChild.setHint(v0());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(@o0 SparseArray<Parcelable> sparseArray) {
        this.f81116e3 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.f81116e3 = false;
    }

    @Override // android.view.View
    public void draw(@o0 Canvas canvas) {
        super.draw(canvas);
        J(canvas);
        I(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.f81114d3) {
            return;
        }
        this.f81114d3 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        com.google.android.material.internal.b bVar = this.Z2;
        boolean zO0 = bVar != null ? bVar.O0(drawableState) : false;
        if (this.f81115e != null) {
            Y3(isLaidOut() && isEnabled());
        }
        S3();
        e4();
        if (zO0) {
            invalidate();
        }
        this.f81114d3 = false;
    }

    public boolean e1() {
        return this.f81111c.K();
    }

    public void e2(boolean z10) {
        this.f81111c.U(z10);
    }

    @Deprecated
    public void e3(@q0 PorterDuff.Mode mode) {
        this.f81111c.v0(mode);
    }

    void e4() {
        TextView textView;
        EditText editText;
        EditText editText2;
        if (this.G == null || this.f81131p2 == 0) {
            return;
        }
        boolean z10 = isFocused() || ((editText2 = this.f81115e) != null && editText2.hasFocus());
        boolean z11 = isHovered() || ((editText = this.f81115e) != null && editText.isHovered());
        if (!isEnabled()) {
            this.A2 = this.W2;
        } else if (F3()) {
            if (this.R2 != null) {
                d4(z10, z11);
            } else {
                this.A2 = q0();
            }
        } else if (!this.f81126n || (textView = this.f81128p) == null) {
            if (z10) {
                this.A2 = this.Q2;
            } else if (z11) {
                this.A2 = this.P2;
            } else {
                this.A2 = this.O2;
            }
        } else if (this.R2 != null) {
            d4(z10, z11);
        } else {
            this.A2 = textView.getCurrentTextColor();
        }
        if (Build.VERSION.SDK_INT >= 29) {
            Q3();
        }
        this.f81111c.O();
        A1();
        if (this.f81131p2 == 2) {
            int i10 = this.f81141x2;
            if (z10 && isEnabled()) {
                this.f81141x2 = this.f81145z2;
            } else {
                this.f81141x2 = this.f81143y2;
            }
            if (this.f81141x2 != i10) {
                w1();
            }
        }
        if (this.f81131p2 == 1) {
            if (!isEnabled()) {
                this.B2 = this.T2;
            } else if (z11 && !z10) {
                this.B2 = this.V2;
            } else if (z10) {
                this.B2 = this.U2;
            } else {
                this.B2 = this.S2;
            }
        }
        o();
        if (k0() == 3) {
            EditText editText3 = this.f81115e;
            if (!(editText3 instanceof AutoCompleteTextView) || q.a(editText3)) {
                m0().setFocusable(true);
                m0().setClickable(true);
            } else {
                m0().setFocusable(false);
                m0().setClickable(false);
            }
        }
    }

    @q0
    public EditText f0() {
        return this.f81115e;
    }

    public boolean f1() {
        return this.f81123k.E();
    }

    public void f2(boolean z10) {
        this.f81111c.V(z10);
    }

    public void f3(@q0 CharSequence charSequence) {
        if (this.f81136u == null) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null);
            this.f81136u = appCompatTextView;
            appCompatTextView.setId(a.h.U2);
            this.f81136u.setImportantForAccessibility(1);
            this.f81136u.setAccessibilityLiveRegion(1);
            Fade fadeE = E();
            this.f81140x = fadeE;
            fadeE.L0(67L);
            this.f81142y = E();
            g3(this.f81138w);
            h3(this.f81137v);
            y1.I1(this.f81136u, new b());
        }
        if (TextUtils.isEmpty(charSequence)) {
            i3(false);
        } else {
            if (!this.f81135t) {
                i3(true);
            }
            this.f81134s = charSequence;
        }
        b4();
    }

    public boolean g1() {
        return this.f81108a3;
    }

    public void g2(@g1 int i10) {
        this.f81111c.W(i10);
    }

    public void g3(@h1 int i10) {
        this.f81138w = i10;
        TextView textView = this.f81136u;
        if (textView != null) {
            textView.setTextAppearance(i10);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f81115e;
        if (editText == null) {
            return super.getBaseline();
        }
        return getPaddingTop() + editText.getBaseline() + x();
    }

    @q0
    public CharSequence h0() {
        return this.f81111c.p();
    }

    @m1
    final boolean h1() {
        return this.f81123k.x();
    }

    public void h2(@q0 CharSequence charSequence) {
        this.f81111c.X(charSequence);
    }

    public void h3(@q0 ColorStateList colorStateList) {
        if (this.f81137v != colorStateList) {
            this.f81137v = colorStateList;
            TextView textView = this.f81136u;
            if (textView == null || colorStateList == null) {
                return;
            }
            textView.setTextColor(colorStateList);
        }
    }

    @q0
    public Drawable i0() {
        return this.f81111c.r();
    }

    public boolean i1() {
        return this.f81123k.F();
    }

    public void i2(@androidx.annotation.v int i10) {
        this.f81111c.Y(i10);
    }

    public void j(@o0 i iVar) {
        this.I2.add(iVar);
        if (this.f81115e != null) {
            iVar.a(this);
        }
    }

    public int j0() {
        return this.f81111c.s();
    }

    public boolean j1() {
        return this.f81110b3;
    }

    public void j2(@q0 Drawable drawable) {
        this.f81111c.Z(drawable);
    }

    public void j3(@q0 CharSequence charSequence) {
        this.f81109b.p(charSequence);
    }

    public void k(@o0 j jVar) {
        this.f81111c.i(jVar);
    }

    public int k0() {
        return this.f81111c.t();
    }

    public boolean k1() {
        return this.D;
    }

    public void k2(@g0(from = 0) int i10) {
        this.f81111c.a0(i10);
    }

    public void k3(@h1 int i10) {
        this.f81109b.q(i10);
    }

    @o0
    public ImageView.ScaleType l0() {
        return this.f81111c.u();
    }

    final boolean l1() {
        return this.Y2;
    }

    public void l2(int i10) {
        this.f81111c.b0(i10);
    }

    public void l3(@o0 ColorStateList colorStateList) {
        this.f81109b.r(colorStateList);
    }

    @o0
    CheckableImageButton m0() {
        return this.f81111c.v();
    }

    public void m2(@q0 View.OnClickListener onClickListener) {
        this.f81111c.c0(onClickListener);
    }

    public void m3(@o0 com.google.android.material.shape.r rVar) {
        com.google.android.material.shape.k kVar = this.G;
        if (kVar == null || kVar.f() == rVar) {
            return;
        }
        this.f81129p0 = rVar;
        o();
    }

    @m1
    void n(float f10) {
        if (this.Z2.I() == f10) {
            return;
        }
        if (this.f81112c3 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f81112c3 = valueAnimator;
            valueAnimator.setInterpolator(com.google.android.material.motion.k.g(getContext(), a.c.f104416aa, com.google.android.material.animation.c.f77798b));
            this.f81112c3.setDuration(com.google.android.material.resources.b.h(getContext(), a.c.Q9, 167));
            this.f81112c3.addUpdateListener(new d());
        }
        this.f81112c3.setFloatValues(this.Z2.I(), f10);
        this.f81112c3.start();
    }

    @q0
    public CharSequence n0() {
        if (this.f81123k.E()) {
            return this.f81123k.p();
        }
        return null;
    }

    public void n2(@q0 View.OnLongClickListener onLongClickListener) {
        this.f81111c.d0(onLongClickListener);
    }

    public void n3(boolean z10) {
        this.f81109b.s(z10);
    }

    public int o0() {
        return this.f81123k.n();
    }

    @Deprecated
    public boolean o1() {
        return this.f81111c.M();
    }

    public void o2(@o0 ImageView.ScaleType scaleType) {
        this.f81111c.e0(scaleType);
    }

    public void o3(@g1 int i10) {
        p3(i10 != 0 ? getResources().getText(i10) : null);
    }

    @Override // android.view.View
    protected void onConfigurationChanged(@o0 Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.Z2.b0(configuration);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.f81111c.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        this.f81118f3 = false;
        boolean zW3 = W3();
        boolean zR3 = R3();
        if (zW3 || zR3) {
            this.f81115e.post(new Runnable() { // from class: com.google.android.material.textfield.d0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f81170a.f81115e.requestLayout();
                }
            });
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        EditText editText = this.f81115e;
        if (editText != null) {
            Rect rect = this.C2;
            com.google.android.material.internal.d.a(this, editText, rect);
            K3(rect);
            if (this.D) {
                this.Z2.C0(this.f81115e.getTextSize());
                int gravity = this.f81115e.getGravity();
                this.Z2.o0((gravity & (-113)) | 48);
                this.Z2.B0(gravity);
                this.Z2.i0(t(rect));
                this.Z2.v0(w(rect));
                this.Z2.e0(false);
                if (!F() || this.Y2) {
                    return;
                }
                u1();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (!this.f81118f3) {
            this.f81111c.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.f81118f3 = true;
        }
        a4();
        this.f81111c.F0();
        if (m1()) {
            return;
        }
        L3((this.f81115e.getMeasuredWidth() - this.f81115e.getCompoundPaddingLeft()) - this.f81115e.getCompoundPaddingRight());
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(@q0 Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.a());
        s2(savedState.f81146c);
        if (savedState.f81147d) {
            post(new c());
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        boolean z10 = i10 == 1;
        if (z10 != this.f81130p1) {
            float fA = this.f81129p0.A().a(this.E2);
            float fA2 = this.f81129p0.C().a(this.E2);
            float fA3 = this.f81129p0.s().a(this.E2);
            float fA4 = this.f81129p0.u().a(this.E2);
            com.google.android.material.shape.f fVarZ = this.f81129p0.z();
            com.google.android.material.shape.f fVarB = this.f81129p0.B();
            com.google.android.material.shape.f fVarR = this.f81129p0.r();
            com.google.android.material.shape.f fVarT = this.f81129p0.t();
            r.b bVar = new r.b();
            bVar.K(fVarB);
            bVar.P(fVarZ);
            bVar.w(fVarT);
            bVar.B(fVarR);
            bVar.L(fA2);
            bVar.Q(fA);
            bVar.x(fA4);
            bVar.C(fA3);
            com.google.android.material.shape.r rVarM = bVar.m();
            this.f81130p1 = z10;
            m3(rVarM);
        }
    }

    @Override // android.view.View
    @q0
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        if (F3()) {
            savedState.f81146c = n0();
        }
        savedState.f81147d = this.f81111c.J();
        return savedState;
    }

    @q0
    public CharSequence p0() {
        return this.f81123k.o();
    }

    @c1({c1.a.LIBRARY_GROUP})
    public boolean p1() {
        return this.F;
    }

    public void p2(@q0 ColorStateList colorStateList) {
        this.f81111c.f0(colorStateList);
    }

    public void p3(@q0 CharSequence charSequence) {
        this.f81109b.t(charSequence);
    }

    @androidx.annotation.l
    public int q0() {
        return this.f81123k.q();
    }

    public void q2(@q0 PorterDuff.Mode mode) {
        this.f81111c.g0(mode);
    }

    public void q3(@androidx.annotation.v int i10) {
        r3(i10 != 0 ? e.a.b(getContext(), i10) : null);
    }

    @q0
    public Drawable r0() {
        return this.f81111c.w();
    }

    public boolean r1() {
        return this.f81109b.l();
    }

    public void r2(boolean z10) {
        this.f81111c.h0(z10);
    }

    public void r3(@q0 Drawable drawable) {
        this.f81109b.u(drawable);
    }

    public boolean s1() {
        return this.f81109b.m();
    }

    public void s2(@q0 CharSequence charSequence) {
        if (!this.f81123k.E()) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                v2(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            this.f81123k.z();
        } else {
            this.f81123k.U(charSequence);
        }
    }

    public void s3(@g0(from = 0) int i10) {
        this.f81109b.v(i10);
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        x1(this, z10);
        super.setEnabled(z10);
    }

    @q0
    public CharSequence t0() {
        if (this.f81123k.F()) {
            return this.f81123k.s();
        }
        return null;
    }

    public void t2(int i10) {
        this.f81123k.I(i10);
    }

    public void t3(@q0 View.OnClickListener onClickListener) {
        this.f81109b.w(onClickListener);
    }

    @androidx.annotation.l
    public int u0() {
        return this.f81123k.v();
    }

    public void u2(@q0 CharSequence charSequence) {
        this.f81123k.J(charSequence);
    }

    public void u3(@q0 View.OnLongClickListener onLongClickListener) {
        this.f81109b.x(onLongClickListener);
    }

    @q0
    public CharSequence v0() {
        if (this.D) {
            return this.E;
        }
        return null;
    }

    @Deprecated
    public void v1(boolean z10) {
        this.f81111c.C0(z10);
    }

    public void v2(boolean z10) {
        this.f81123k.K(z10);
    }

    public void v3(@o0 ImageView.ScaleType scaleType) {
        this.f81109b.y(scaleType);
    }

    @m1
    final float w0() {
        return this.Z2.r();
    }

    public void w2(@androidx.annotation.v int i10) {
        this.f81111c.i0(i10);
    }

    public void w3(@q0 ColorStateList colorStateList) {
        this.f81109b.z(colorStateList);
    }

    @m1
    final int x0() {
        return this.Z2.w();
    }

    public void x2(@q0 Drawable drawable) {
        this.f81111c.j0(drawable);
    }

    public void x3(@q0 PorterDuff.Mode mode) {
        this.f81109b.A(mode);
    }

    public int y0() {
        return this.Z2.A();
    }

    public void y1() {
        this.f81111c.P();
    }

    public void y2(@q0 View.OnClickListener onClickListener) {
        this.f81111c.k0(onClickListener);
    }

    public void y3(boolean z10) {
        this.f81109b.B(z10);
    }

    @q0
    public ColorStateList z0() {
        return this.N2;
    }

    public void z1() {
        this.f81111c.Q();
    }

    public void z2(@q0 View.OnLongClickListener onLongClickListener) {
        this.f81111c.l0(onLongClickListener);
    }

    public void z3(@q0 CharSequence charSequence) {
        this.f81111c.w0(charSequence);
    }

    public TextInputLayout(@o0 Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, a.c.je);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TextInputLayout(@o0 Context context, @q0 AttributeSet attributeSet, int i10) {
        int i11 = f81091h3;
        super(q5.a.d(context, attributeSet, i10, i11), attributeSet, i10);
        this.f81119g = -1;
        this.f81120h = -1;
        this.f81121i = -1;
        this.f81122j = -1;
        this.f81123k = new w(this);
        this.f81127o = new e0();
        this.C2 = new Rect();
        this.D2 = new Rect();
        this.E2 = new RectF();
        this.I2 = new LinkedHashSet<>();
        com.google.android.material.internal.b bVar = new com.google.android.material.internal.b(this);
        this.Z2 = bVar;
        this.f81118f3 = false;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f81107a = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        TimeInterpolator timeInterpolator = com.google.android.material.animation.c.f77797a;
        bVar.R0(timeInterpolator);
        bVar.M0(timeInterpolator);
        bVar.o0(8388659);
        w1 w1VarL = com.google.android.material.internal.c0.l(context2, attributeSet, a.o.fe, i10, i11, a.o.Ce, a.o.Ae, a.o.Ue, a.o.Ze, a.o.ef);
        b0 b0Var = new b0(this, w1VarL);
        this.f81109b = b0Var;
        this.D = w1VarL.a(a.o.cf, true);
        K2(w1VarL.x(a.o.ke));
        this.f81110b3 = w1VarL.a(a.o.bf, true);
        this.f81108a3 = w1VarL.a(a.o.We, true);
        if (w1VarL.C(a.o.me)) {
            V2(w1VarL.o(a.o.me, -1));
        } else if (w1VarL.C(a.o.je)) {
            W2(w1VarL.g(a.o.je, -1));
        }
        if (w1VarL.C(a.o.le)) {
            S2(w1VarL.o(a.o.le, -1));
        } else if (w1VarL.C(a.o.ie)) {
            T2(w1VarL.g(a.o.ie, -1));
        }
        this.f81129p0 = com.google.android.material.shape.r.l(context2, attributeSet, i10, i11, 0).m();
        this.Q1 = context2.getResources().getDimensionPixelOffset(a.f.Sh);
        this.f81139w2 = w1VarL.f(a.o.pe, 0);
        this.f81113d = getResources().getDimensionPixelSize(a.f.f105436qa);
        this.f81143y2 = w1VarL.g(a.o.we, context2.getResources().getDimensionPixelSize(a.f.Th));
        this.f81145z2 = w1VarL.g(a.o.xe, context2.getResources().getDimensionPixelSize(a.f.Uh));
        this.f81141x2 = this.f81143y2;
        float fE = w1VarL.e(a.o.te, -1.0f);
        float fE2 = w1VarL.e(a.o.se, -1.0f);
        float fE3 = w1VarL.e(a.o.qe, -1.0f);
        float fE4 = w1VarL.e(a.o.re, -1.0f);
        r.b bVarF = this.f81129p0.F();
        if (fE >= 0.0f) {
            bVarF.L(fE);
        }
        if (fE2 >= 0.0f) {
            bVarF.Q(fE2);
        }
        if (fE3 >= 0.0f) {
            bVarF.C(fE3);
        }
        if (fE4 >= 0.0f) {
            bVarF.x(fE4);
        }
        this.f81129p0 = bVarF.m();
        ColorStateList colorStateListB = com.google.android.material.resources.c.b(context2, w1VarL, a.o.ne);
        if (colorStateListB != null) {
            int defaultColor = colorStateListB.getDefaultColor();
            this.S2 = defaultColor;
            this.B2 = defaultColor;
            if (colorStateListB.isStateful()) {
                this.T2 = colorStateListB.getColorForState(new int[]{-16842910}, -1);
                this.U2 = colorStateListB.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.V2 = colorStateListB.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.U2 = this.S2;
                ColorStateList colorStateList = androidx.core.content.e.getColorStateList(context2, a.e.cf);
                this.T2 = colorStateList.getColorForState(new int[]{-16842910}, -1);
                this.V2 = colorStateList.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            this.B2 = 0;
            this.S2 = 0;
            this.T2 = 0;
            this.U2 = 0;
            this.V2 = 0;
        }
        if (w1VarL.C(a.o.he)) {
            ColorStateList colorStateListD = w1VarL.d(a.o.he);
            this.N2 = colorStateListD;
            this.M2 = colorStateListD;
        }
        ColorStateList colorStateListB2 = com.google.android.material.resources.c.b(context2, w1VarL, a.o.ue);
        this.Q2 = w1VarL.c(a.o.ue, 0);
        this.O2 = androidx.core.content.e.getColor(context2, a.e.Df);
        this.W2 = androidx.core.content.e.getColor(context2, a.e.Ef);
        this.P2 = androidx.core.content.e.getColor(context2, a.e.Hf);
        if (colorStateListB2 != null) {
            N1(colorStateListB2);
        }
        if (w1VarL.C(a.o.ve)) {
            O1(com.google.android.material.resources.c.b(context2, w1VarL, a.o.ve));
        }
        if (w1VarL.u(a.o.ef, -1) != -1) {
            P2(w1VarL.u(a.o.ef, 0));
        }
        this.B = w1VarL.d(a.o.Ee);
        this.C = w1VarL.d(a.o.Fe);
        int iU = w1VarL.u(a.o.Ue, 0);
        CharSequence charSequenceX = w1VarL.x(a.o.Pe);
        int iO = w1VarL.o(a.o.Oe, 1);
        boolean zA = w1VarL.a(a.o.Qe, false);
        int iU2 = w1VarL.u(a.o.Ze, 0);
        boolean zA2 = w1VarL.a(a.o.Ye, false);
        CharSequence charSequenceX2 = w1VarL.x(a.o.Xe);
        int iU3 = w1VarL.u(a.o.mf, 0);
        CharSequence charSequenceX3 = w1VarL.x(a.o.lf);
        boolean zA3 = w1VarL.a(a.o.ye, false);
        U1(w1VarL.o(a.o.ze, -1));
        this.f81133r = w1VarL.u(a.o.Ce, 0);
        this.f81132q = w1VarL.u(a.o.Ae, 0);
        H1(w1VarL.o(a.o.oe, 0));
        u2(charSequenceX);
        t2(iO);
        V1(this.f81132q);
        I2(iU2);
        C2(iU);
        X1(this.f81133r);
        f3(charSequenceX3);
        g3(iU3);
        if (w1VarL.C(a.o.Ve)) {
            D2(w1VarL.d(a.o.Ve));
        }
        if (w1VarL.C(a.o.af)) {
            G2(w1VarL.d(a.o.af));
        }
        if (w1VarL.C(a.o.ff)) {
            Q2(w1VarL.d(a.o.ff));
        }
        if (w1VarL.C(a.o.De)) {
            Y1(w1VarL.d(a.o.De));
        }
        if (w1VarL.C(a.o.Be)) {
            W1(w1VarL.d(a.o.Be));
        }
        if (w1VarL.C(a.o.nf)) {
            h3(w1VarL.d(a.o.nf));
        }
        t tVar = new t(this, w1VarL);
        this.f81111c = tVar;
        boolean zA4 = w1VarL.a(a.o.ge, true);
        O2(w1VarL.o(a.o.df, 1));
        w1VarL.I();
        setImportantForAccessibility(2);
        setImportantForAutofill(1);
        frameLayout.addView(b0Var);
        frameLayout.addView(tVar);
        addView(frameLayout);
        setEnabled(zA4);
        H2(zA2);
        v2(zA);
        T1(zA3);
        F2(charSequenceX2);
    }
}