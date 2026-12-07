package com.google.android.material.button;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q;
import androidx.annotation.q0;
import androidx.annotation.r;
import androidx.annotation.u0;
import androidx.appcompat.widget.AppCompatButton;
import androidx.customview.view.AbsSavedState;
import androidx.dynamicanimation.animation.n;
import androidx.dynamicanimation.animation.o;
import com.google.android.material.internal.g0;
import com.google.android.material.shape.b0;
import com.google.android.material.shape.c0;
import com.google.android.material.shape.k;
import com.google.android.material.shape.v;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.LinkedHashSet;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
public class MaterialButton extends AppCompatButton implements Checkable, v {
    public static final int A2 = 32;
    private static final float E2 = 0.11f;
    private static final int F2 = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    public static final int f78286p2 = 1;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    public static final int f78287w2 = 2;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    public static final int f78288x2 = 3;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    public static final int f78289y2 = 4;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    public static final int f78290z2 = 16;

    @u0
    private int A;

    @u0
    private int B;

    @q0
    private LinearLayout.LayoutParams C;
    private boolean D;
    private int E;
    private boolean F;

    @u0
    int G;

    @q0
    c0 H;

    @u0
    int I;
    private e L;
    private float M;
    private float Q;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @o0
    private final k f78291d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @o0
    private final LinkedHashSet<c> f78292e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @q0
    private d f78293f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @q0
    private PorterDuff.Mode f78294g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @q0
    private ColorStateList f78295h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @q0
    private Drawable f78296i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @q0
    private PorterDuff.Mode f78297j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @q0
    private ColorStateList f78298k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @q0
    private Drawable f78299l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f78300m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @q0
    private String f78301n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @u0
    private int f78302o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @u0
    private int f78303p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @q0
    private n f78304p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @u0
    private int f78305q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @u0
    private int f78306r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @u0
    private int f78307s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @u0
    private int f78308t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f78309u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f78310v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f78311w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f78312x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f78313y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f78314z;
    private static final String B2 = "MaterialButton";

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private static final int[] f78285p1 = {R.attr.state_checkable};
    private static final int[] Q1 = {R.attr.state_checked};
    private static final int C2 = a.n.fj;

    @androidx.annotation.f
    private static final int D2 = a.c.f104476e9;
    private static final androidx.dynamicanimation.animation.j<MaterialButton> G2 = new a("widthIncrease");

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f78315c;

        class a implements Parcelable.ClassLoaderCreator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            @o0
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

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private void b(@o0 Parcel parcel) {
            this.f78315c = parcel.readInt() == 1;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@o0 Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f78315c ? 1 : 0);
        }

        public SavedState(@o0 Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                getClass().getClassLoader();
            }
            b(parcel);
        }
    }

    class a extends androidx.dynamicanimation.animation.j<MaterialButton> {
        a(String str) {
            super(str);
        }

        @Override // androidx.dynamicanimation.animation.j
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public float b(MaterialButton materialButton) {
            return MaterialButton.w(materialButton);
        }

        @Override // androidx.dynamicanimation.animation.j
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void c(MaterialButton materialButton, float f10) {
            materialButton.I0(f10);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    public interface c {
        void a(MaterialButton materialButton, boolean z10);
    }

    interface d {
        void a(MaterialButton materialButton, boolean z10);
    }

    enum e {
        NONE,
        START,
        END,
        BOTH
    }

    public MaterialButton(@o0 Context context) {
        this(context, null);
    }

    private int A() {
        int iOrdinal = this.L.ordinal();
        if (iOrdinal == 1 || iOrdinal == 2) {
            return this.I / 2;
        }
        if (iOrdinal != 3) {
            return 0;
        }
        return this.I;
    }

    private boolean B(int i10) {
        Layout.Alignment alignmentF = F();
        return i10 == 1 || i10 == 3 || (i10 == 2 && alignmentF == Layout.Alignment.ALIGN_NORMAL) || (i10 == 4 && alignmentF == Layout.Alignment.ALIGN_OPPOSITE);
    }

    private o D() {
        return com.google.android.material.motion.k.h(getContext(), a.c.f104582la, a.n.f106172p2);
    }

    private void D0(boolean z10) {
        if (!l0() || this.f78309u == z10) {
            return;
        }
        this.f78309u = z10;
        refreshDrawableState();
        if (getParent() instanceof MaterialButtonToggleGroup) {
            ((MaterialButtonToggleGroup) getParent()).o0(this, this.f78309u);
        }
        if (this.f78310v) {
            return;
        }
        this.f78310v = true;
        Iterator<c> it = this.f78292e.iterator();
        while (it.hasNext()) {
            it.next().a(this, this.f78309u);
        }
        this.f78310v = false;
    }

    private Layout.Alignment F() {
        int textAlignment = getTextAlignment();
        return textAlignment != 1 ? (textAlignment == 6 || textAlignment == 3) ? Layout.Alignment.ALIGN_OPPOSITE : textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER : K();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I0(float f10) {
        if (this.M != f10) {
            this.M = f10;
            s1();
            invalidate();
            if (getParent() instanceof MaterialButtonGroup) {
                ((MaterialButtonGroup) getParent()).K(this, (int) this.M);
            }
        }
    }

    private float J() {
        return this.M;
    }

    private Layout.Alignment K() {
        int gravity = getGravity() & 8388615;
        return gravity != 1 ? (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    private int N(int i10, int i11) {
        int intrinsicWidth;
        int intrinsicWidth2;
        Drawable drawable = this.f78296i;
        if (drawable != null) {
            intrinsicWidth = this.f78302o;
            if (intrinsicWidth == 0) {
                intrinsicWidth = drawable.getIntrinsicWidth();
            }
        } else {
            intrinsicWidth = 0;
        }
        Drawable drawable2 = this.f78299l;
        if (drawable2 != null) {
            intrinsicWidth2 = this.f78302o;
            if (intrinsicWidth2 == 0) {
                intrinsicWidth2 = drawable2.getIntrinsicWidth();
            }
        } else {
            intrinsicWidth2 = 0;
        }
        int iH0 = (((((i10 - h0()) - getPaddingEnd()) - intrinsicWidth) - intrinsicWidth2) - this.f78306r) - getPaddingStart();
        if (F() == Layout.Alignment.ALIGN_CENTER) {
            iH0 /= 2;
        }
        return q0() != (i11 == 4) ? -iH0 : iH0;
    }

    private int S(int i10, int i11) {
        return Math.max(0, (((((i10 - g0()) - getPaddingTop()) - i11) - this.f78306r) - getPaddingBottom()) / 2);
    }

    private int X() {
        com.google.android.material.shape.k kVarI;
        if (this.D && this.F && (kVarI = this.f78291d.i()) != null) {
            return (int) (kVarI.G() * E2);
        }
        return 0;
    }

    private int g0() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, string.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    public static /* synthetic */ void h(MaterialButton materialButton) {
        materialButton.E = materialButton.X();
        materialButton.s1();
        materialButton.invalidate();
    }

    private int h0() {
        int lineCount = getLineCount();
        float fMax = 0.0f;
        for (int i10 = 0; i10 < lineCount; i10++) {
            fMax = Math.max(fMax, getLayout().getLineWidth(i10));
        }
        return (int) Math.ceil(fMax);
    }

    @q0
    private Drawable i0(int i10) {
        if (i10 == 0) {
            if (this.f78299l == null || !t0()) {
                return null;
            }
            return this.f78299l;
        }
        if (i10 == 1) {
            if (this.f78299l == null || !u0()) {
                return null;
            }
            return this.f78299l;
        }
        if (i10 == 2 && this.f78299l != null && s0()) {
            return this.f78299l;
        }
        return null;
    }

    @q0
    private Drawable j0(int i10) {
        if (i10 == 0) {
            if (this.f78296i == null || !n0()) {
                return null;
            }
            return this.f78296i;
        }
        if (i10 == 1) {
            if (this.f78296i == null || !m0()) {
                return null;
            }
            return this.f78296i;
        }
        if (i10 == 2 && this.f78296i != null && m0()) {
            return this.f78296i;
        }
        return null;
    }

    private void k0() {
        n nVar = new n(this, G2);
        this.f78304p0 = nVar;
        nVar.G(D());
    }

    private boolean m0() {
        int i10 = this.f78311w;
        return i10 == 3 || i10 == 4;
    }

    private boolean n0() {
        int i10 = this.f78311w;
        return i10 == 1 || i10 == 2;
    }

    private boolean o0() {
        int i10 = this.f78311w;
        return i10 == 16 || i10 == 32;
    }

    private boolean p0() {
        return (getParent() instanceof MaterialButtonGroup) && ((MaterialButtonGroup) getParent()).getOrientation() == 0;
    }

    private boolean q0() {
        return getLayoutDirection() == 1;
    }

    private void q1(boolean z10) {
        Drawable drawable = this.f78296i;
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            this.f78296i = drawableMutate;
            drawableMutate.setTintList(this.f78295h);
            PorterDuff.Mode mode = this.f78294g;
            if (mode != null) {
                this.f78296i.setTintMode(mode);
            }
            int intrinsicWidth = this.f78302o;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.f78296i.getIntrinsicWidth();
            }
            int intrinsicHeight = this.f78302o;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.f78296i.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f78296i;
            int i10 = this.f78303p;
            int i11 = this.f78305q;
            drawable2.setBounds(i10, i11, intrinsicWidth + i10, intrinsicHeight + i11);
            this.f78296i.setVisible(true, z10);
        }
        v1();
        if (this.f78296i == null && this.f78299l != null && z()) {
            return;
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        boolean z11 = (n0() && compoundDrawablesRelative[0] != this.f78296i) || (m0() && compoundDrawablesRelative[2] != this.f78296i) || (o0() && compoundDrawablesRelative[1] != this.f78296i);
        if (z10 || z11) {
            if (n0()) {
                setCompoundDrawablesRelative(this.f78296i, i0(1), i0(2), null);
            } else if (m0()) {
                setCompoundDrawablesRelative(i0(0), i0(1), this.f78296i, null);
            } else if (o0()) {
                setCompoundDrawablesRelative(i0(0), this.f78296i, i0(2), null);
            }
        }
    }

    private void r1(int i10, int i11) {
        if (this.f78296i == null || getLayout() == null) {
            return;
        }
        if (n0() || m0()) {
            this.f78305q = 0;
            if (B(this.f78311w)) {
                this.f78303p = 0;
                q1(false);
                return;
            }
            int iN = N(i10, this.f78311w);
            if (this.f78303p != iN) {
                this.f78303p = iN;
                q1(false);
                return;
            }
            return;
        }
        if (o0()) {
            this.f78303p = 0;
            if (this.f78311w == 16) {
                this.f78305q = 0;
                q1(false);
                return;
            }
            int intrinsicHeight = this.f78302o;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.f78296i.getIntrinsicHeight();
            }
            int iS = S(i11, intrinsicHeight);
            if (this.f78305q != iS) {
                this.f78305q = iS;
                q1(false);
            }
        }
    }

    private boolean s0() {
        int i10 = this.f78312x;
        return i10 == 3 || i10 == 4;
    }

    private void s1() {
        int i10 = (int) (this.M - this.Q);
        int i11 = (i10 / 2) + (q0() ? -this.E : this.E);
        if (getLayoutParams() != null) {
            getLayoutParams().width = (int) (this.f78314z + i10);
        }
        setPaddingRelative(this.A + i11, getPaddingTop(), (this.B + i10) - i11, getPaddingBottom());
    }

    private boolean t0() {
        int i10 = this.f78312x;
        return i10 == 1 || i10 == 2;
    }

    private void t1(boolean z10) {
        Drawable drawable = this.f78299l;
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            this.f78299l = drawableMutate;
            drawableMutate.setTintList(this.f78298k);
            PorterDuff.Mode mode = this.f78297j;
            if (mode != null) {
                this.f78299l.setTintMode(mode);
            }
            int intrinsicWidth = this.f78302o;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.f78299l.getIntrinsicWidth();
            }
            int intrinsicHeight = this.f78302o;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.f78299l.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f78299l;
            int i10 = this.f78307s;
            int i11 = this.f78308t;
            drawable2.setBounds(i10, i11, intrinsicWidth + i10, intrinsicHeight + i11);
            this.f78299l.setVisible(true, z10);
        }
        w1();
        if (this.f78299l == null) {
            if (this.f78300m) {
                return;
            }
            if (this.f78296i != null && z()) {
                return;
            }
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        boolean z11 = (t0() && compoundDrawablesRelative[0] != this.f78299l) || (s0() && compoundDrawablesRelative[2] != this.f78299l) || (u0() && compoundDrawablesRelative[1] != this.f78299l);
        if (z10 || z11) {
            if (t0()) {
                setCompoundDrawablesRelative(this.f78299l, j0(1), j0(2), null);
            } else if (s0()) {
                setCompoundDrawablesRelative(j0(0), j0(1), this.f78299l, null);
            } else if (u0()) {
                setCompoundDrawablesRelative(j0(0), this.f78299l, j0(2), null);
            }
        }
    }

    public static /* synthetic */ void u(MaterialButton materialButton, Runnable runnable) {
        materialButton.getClass();
        runnable.run();
        materialButton.z0();
        materialButton.requestLayout();
    }

    private boolean u0() {
        int i10 = this.f78312x;
        return i10 == 16 || i10 == 32;
    }

    private void u1(int i10, int i11) {
        if (this.f78299l == null || getLayout() == null) {
            return;
        }
        if (t0() || s0()) {
            this.f78308t = 0;
            if (B(this.f78312x)) {
                this.f78307s = 0;
                t1(false);
                return;
            }
            int iN = N(i10, this.f78312x);
            if (this.f78307s != iN) {
                this.f78307s = iN;
                t1(false);
                return;
            }
            return;
        }
        if (u0()) {
            this.f78307s = 0;
            if (this.f78312x == 16) {
                this.f78308t = 0;
                t1(false);
                return;
            }
            int intrinsicHeight = this.f78302o;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.f78299l.getIntrinsicHeight();
            }
            int iS = S(i11, intrinsicHeight);
            if (this.f78308t != iS) {
                this.f78308t = iS;
                t1(false);
            }
        }
    }

    public static /* synthetic */ void v(MaterialButton materialButton, float f10) {
        int i10 = (int) (f10 * E2);
        if (materialButton.E != i10) {
            materialButton.E = i10;
            materialButton.s1();
            materialButton.invalidate();
        }
    }

    private void v1() {
        if (this.f78296i != null && this.f78299l != null && z()) {
            throw new IllegalArgumentException("iconGravity cannot have the same alignment as secondaryIconGravity");
        }
    }

    static float w(MaterialButton materialButton) {
        return materialButton.M;
    }

    private boolean w0() {
        k kVar = this.f78291d;
        return (kVar == null || kVar.s()) ? false : true;
    }

    private void w1() {
        if (this.f78299l != null && this.f78296i != null && z()) {
            throw new IllegalArgumentException("secondaryIconGravity cannot have the same alignment as iconGravity");
        }
    }

    private void x0(boolean z10) {
        if (this.H == null) {
            return;
        }
        if (this.f78304p0 == null) {
            k0();
        }
        if (this.F) {
            this.f78304p0.C(Math.min(A(), this.H.f(getDrawableState()).f80511a.a(getWidth())));
            if (z10) {
                this.f78304p0.H();
            }
        }
    }

    private boolean y0(final Runnable runnable) {
        n nVar = this.f78304p0;
        if (nVar == null || !nVar.m()) {
            return false;
        }
        post(new Runnable() { // from class: com.google.android.material.button.b
            @Override // java.lang.Runnable
            public final void run() {
                MaterialButton.u(this.f78349a, runnable);
            }
        });
        return true;
    }

    private boolean z() {
        if (n0() && t0()) {
            return true;
        }
        if (m0() && s0()) {
            return true;
        }
        return o0() && u0();
    }

    public void A0(@o0 c cVar) {
        this.f78292e.remove(cVar);
    }

    @c1({c1.a.LIBRARY_GROUP})
    public void B0(@q0 String str) {
        this.f78301n = str;
    }

    public void C() {
        this.f78292e.clear();
    }

    public void C0(boolean z10) {
        if (w0()) {
            this.f78291d.y(z10);
        }
    }

    @o0
    @SuppressLint({"KotlinPropertyAccess"})
    String E() {
        if (TextUtils.isEmpty(this.f78301n)) {
            return (l0() ? CompoundButton.class : Button.class).getName();
        }
        return this.f78301n;
    }

    public void E0(@u0 int i10) {
        if (w0()) {
            this.f78291d.z(i10);
        }
    }

    public void F0(@q int i10) {
        if (w0()) {
            E0(getResources().getDimensionPixelSize(i10));
        }
    }

    @u0
    int G() {
        return this.G;
    }

    @c1({c1.a.LIBRARY_GROUP})
    public void G0(@o0 o oVar) {
        this.f78291d.B(oVar);
    }

    @u0
    public int H() {
        if (w0()) {
            return this.f78291d.b();
        }
        return 0;
    }

    void H0(int i10) {
        this.Q = Math.min(i10, this.G);
        s1();
        invalidate();
    }

    @q0
    @c1({c1.a.LIBRARY_GROUP})
    public o I() {
        return this.f78291d.c();
    }

    public void J0(@q0 final Drawable drawable) {
        if (this.f78296i == drawable || y0(new Runnable() { // from class: com.google.android.material.button.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f78351a.J0(drawable);
            }
        })) {
            return;
        }
        this.f78314z = -2.1474836E9f;
        this.f78296i = drawable;
        q1(true);
        r1(getMeasuredWidth(), getMeasuredHeight());
    }

    public void K0(int i10) {
        if (this.f78311w != i10) {
            v1();
            this.f78311w = i10;
            r1(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public Drawable L() {
        return this.f78296i;
    }

    public void L0(@u0 int i10) {
        if (this.f78306r != i10) {
            this.f78306r = i10;
            setCompoundDrawablePadding(i10);
        }
    }

    public int M() {
        return this.f78311w;
    }

    public void M0(@androidx.annotation.v int i10) {
        J0(i10 != 0 ? e.a.b(getContext(), i10) : null);
    }

    public void N0(@u0 final int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.f78302o == i10 || y0(new Runnable() { // from class: com.google.android.material.button.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f78353a.N0(i10);
            }
        })) {
            return;
        }
        this.f78314z = -2.1474836E9f;
        this.f78302o = i10;
        q1(true);
        t1(true);
    }

    @u0
    public int O() {
        return this.f78306r;
    }

    public void O0(@q0 ColorStateList colorStateList) {
        if (this.f78295h != colorStateList) {
            this.f78295h = colorStateList;
            q1(false);
        }
    }

    @u0
    public int P() {
        return this.f78302o;
    }

    public void P0(PorterDuff.Mode mode) {
        if (this.f78294g != mode) {
            this.f78294g = mode;
            q1(false);
        }
    }

    public ColorStateList Q() {
        return this.f78295h;
    }

    public void Q0(@androidx.annotation.n int i10) {
        O0(androidx.core.content.e.getColorStateList(getContext(), i10));
    }

    public PorterDuff.Mode R() {
        return this.f78294g;
    }

    public void R0(@r int i10) {
        this.f78291d.C(i10);
    }

    public void S0(@r int i10) {
        this.f78291d.D(i10);
    }

    @r
    public int T() {
        return this.f78291d.d();
    }

    public void T0(@r int i10) {
        this.f78291d.E(i10);
    }

    @r
    public int U() {
        return this.f78291d.e();
    }

    public void U0(@r int i10) {
        this.f78291d.F(i10);
    }

    @r
    public int V() {
        return this.f78291d.f();
    }

    void V0(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    @r
    public int W() {
        return this.f78291d.g();
    }

    void W0(@q0 d dVar) {
        this.f78293f = dVar;
    }

    public void X0(boolean z10) {
        if (this.D != z10) {
            this.D = z10;
            if (z10) {
                this.f78291d.A(new k.e() { // from class: com.google.android.material.button.e
                    @Override // com.google.android.material.shape.k.e
                    public final void a(float f10) {
                        MaterialButton.v(this.f78355a, f10);
                    }
                });
            } else {
                this.f78291d.A(null);
            }
            post(new Runnable() { // from class: com.google.android.material.button.f
                @Override // java.lang.Runnable
                public final void run() {
                    MaterialButton.h(this.f78356a);
                }
            });
        }
    }

    @q0
    public ColorStateList Y() {
        if (w0()) {
            return this.f78291d.k();
        }
        return null;
    }

    public void Y0(@q0 ColorStateList colorStateList) {
        if (w0()) {
            this.f78291d.H(colorStateList);
        }
    }

    @q0
    public Drawable Z() {
        return this.f78299l;
    }

    public void Z0(@androidx.annotation.n int i10) {
        if (w0()) {
            Y0(androidx.core.content.e.getColorStateList(getContext(), i10));
        }
    }

    public int a0() {
        return this.f78312x;
    }

    public void a1(@q0 final Drawable drawable) {
        if (this.f78299l == drawable || y0(new Runnable() { // from class: com.google.android.material.button.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f78347a.J0(drawable);
            }
        })) {
            return;
        }
        this.f78314z = -2.1474836E9f;
        this.f78299l = drawable;
        this.f78300m = false;
        t1(true);
        u1(getMeasuredWidth(), getMeasuredHeight());
    }

    public ColorStateList b0() {
        return this.f78298k;
    }

    public void b1(int i10) {
        if (this.f78312x != i10) {
            w1();
            this.f78312x = i10;
            u1(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public PorterDuff.Mode c0() {
        return this.f78297j;
    }

    public void c1(@androidx.annotation.v int i10) {
        a1(i10 != 0 ? e.a.b(getContext(), i10) : null);
    }

    @c1({c1.a.LIBRARY_GROUP})
    @o0
    public com.google.android.material.shape.q d0() {
        if (w0()) {
            return this.f78291d.l();
        }
        throw new IllegalStateException("Attempted to get ShapeAppearance from a MaterialButton which has an overwritten background.");
    }

    public void d1(@q0 ColorStateList colorStateList) {
        if (this.f78298k != colorStateList) {
            this.f78298k = colorStateList;
            t1(false);
        }
    }

    public ColorStateList e0() {
        if (w0()) {
            return this.f78291d.n();
        }
        return null;
    }

    public void e1(PorterDuff.Mode mode) {
        if (this.f78297j != mode) {
            this.f78297j = mode;
            t1(false);
        }
    }

    @Override // com.google.android.material.shape.v
    @o0
    public com.google.android.material.shape.r f() {
        if (w0()) {
            return this.f78291d.m();
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    @u0
    public int f0() {
        if (w0()) {
            return this.f78291d.o();
        }
        return 0;
    }

    public void f1(@androidx.annotation.n int i10) {
        d1(androidx.core.content.e.getColorStateList(getContext(), i10));
    }

    @c1({c1.a.LIBRARY_GROUP})
    public void g1(@o0 com.google.android.material.shape.q qVar) {
        if (!w0()) {
            throw new IllegalStateException("Attempted to set ShapeAppearance on a MaterialButton which has an overwritten background.");
        }
        if (this.f78291d.c() == null && qVar.f()) {
            this.f78291d.B(D());
        }
        this.f78291d.I(qVar);
    }

    @Override // android.view.View
    @q0
    public ColorStateList getBackgroundTintList() {
        return m();
    }

    @Override // android.view.View
    @q0
    public PorterDuff.Mode getBackgroundTintMode() {
        return t();
    }

    void h1(boolean z10) {
        if (w0()) {
            this.f78291d.J(z10);
        }
    }

    void i1(@o0 c0 c0Var) {
        if (this.H != c0Var) {
            this.H = c0Var;
            x0(true);
        }
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f78309u;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, androidx.core.view.t1
    @c1({c1.a.LIBRARY_GROUP})
    public void j(@q0 PorterDuff.Mode mode) {
        if (w0()) {
            this.f78291d.N(mode);
        } else {
            super.j(mode);
        }
    }

    public void j1(@q0 ColorStateList colorStateList) {
        if (w0()) {
            this.f78291d.K(colorStateList);
        }
    }

    public void k1(@androidx.annotation.n int i10) {
        if (w0()) {
            j1(androidx.core.content.e.getColorStateList(getContext(), i10));
        }
    }

    public boolean l0() {
        k kVar = this.f78291d;
        return kVar != null && kVar.t();
    }

    public void l1(@u0 int i10) {
        if (w0()) {
            this.f78291d.L(i10);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, androidx.core.view.t1
    @q0
    @c1({c1.a.LIBRARY_GROUP})
    public ColorStateList m() {
        return w0() ? this.f78291d.p() : super.m();
    }

    public void m1(@q int i10) {
        if (w0()) {
            l1(getResources().getDimensionPixelSize(i10));
        }
    }

    @Override // com.google.android.material.shape.v
    public void n(@o0 com.google.android.material.shape.r rVar) {
        if (!w0()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.f78291d.I(rVar);
    }

    public void n1(boolean z10) {
        this.f78291d.O(z10);
    }

    void o1(@o0 e eVar) {
        if (this.L != eVar) {
            this.L = eVar;
            x0(true);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (w0()) {
            com.google.android.material.shape.l.f(this, this.f78291d.i());
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        if (l0()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f78285p1);
        }
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, Q1);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void onInitializeAccessibilityEvent(@o0 AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(E());
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void onInitializeAccessibilityNodeInfo(@o0 AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(E());
        accessibilityNodeInfo.setCheckable(l0());
        accessibilityNodeInfo.setChecked(isChecked());
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int i14;
        super.onLayout(z10, i10, i11, i12, i13);
        r1(getMeasuredWidth(), getMeasuredHeight());
        u1(getMeasuredWidth(), getMeasuredHeight());
        int i15 = getResources().getConfiguration().orientation;
        if (this.f78313y != i15) {
            this.f78313y = i15;
            this.f78314z = -2.1474836E9f;
        }
        if (this.f78314z == -2.1474836E9f) {
            this.f78314z = getMeasuredWidth();
            if (this.C == null && (getParent() instanceof MaterialButtonGroup) && ((MaterialButtonGroup) getParent()).m() != null) {
                this.C = (LinearLayout.LayoutParams) getLayoutParams();
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.C);
                layoutParams.width = (int) this.f78314z;
                setLayoutParams(layoutParams);
            }
        }
        if (this.G == Integer.MIN_VALUE) {
            if (this.f78296i == null) {
                i14 = 0;
            } else {
                int iO = O();
                int intrinsicWidth = this.f78302o;
                if (intrinsicWidth == 0) {
                    intrinsicWidth = this.f78296i.getIntrinsicWidth();
                }
                i14 = iO + intrinsicWidth;
            }
            this.G = (getMeasuredWidth() - h0()) - i14;
        }
        if (this.A == Integer.MIN_VALUE) {
            this.A = getPaddingStart();
        }
        if (this.B == Integer.MIN_VALUE) {
            this.B = getPaddingEnd();
        }
        this.F = p0();
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(@q0 Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.a());
        setChecked(savedState.f78315c);
    }

    @Override // android.widget.TextView, android.view.View
    @o0
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f78315c = this.f78309u;
        return savedState;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        super.onTextChanged(charSequence, i10, i11, i12);
        r1(getMeasuredWidth(), getMeasuredHeight());
        u1(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, androidx.core.view.t1
    @c1({c1.a.LIBRARY_GROUP})
    public void p(@q0 ColorStateList colorStateList) {
        if (w0()) {
            this.f78291d.M(colorStateList);
        } else {
            super.p(colorStateList);
        }
    }

    void p1(@u0 int i10) {
        if (this.I != i10) {
            this.I = i10;
            x0(true);
        }
    }

    @Override // android.view.View
    public boolean performClick() {
        boolean z10;
        if (isEnabled() && this.f78291d.u()) {
            toggle();
            z10 = true;
        } else {
            z10 = false;
        }
        boolean zPerformClick = super.performClick();
        if (z10 && !zPerformClick) {
            playSoundEffect(0);
        }
        return zPerformClick;
    }

    public boolean r0() {
        return this.D;
    }

    @Override // android.view.View
    public void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.f78296i != null) {
            if (this.f78296i.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    @Override // android.view.View
    public void setBackground(@o0 Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(@androidx.annotation.l int i10) {
        if (w0()) {
            this.f78291d.w(i10);
        } else {
            super.setBackgroundColor(i10);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundDrawable(@o0 Drawable drawable) {
        if (!w0()) {
            super.setBackgroundDrawable(drawable);
        } else if (drawable == getBackground()) {
            getBackground().setState(drawable.getState());
        } else {
            this.f78291d.x();
            super.setBackgroundDrawable(drawable);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundResource(@androidx.annotation.v int i10) {
        setBackgroundDrawable(i10 != 0 ? e.a.b(getContext(), i10) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(@q0 ColorStateList colorStateList) {
        p(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(@q0 PorterDuff.Mode mode) {
        j(mode);
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        D0(z10);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablePadding(@u0 int i10) {
        if (getCompoundDrawablePadding() != i10) {
            this.f78314z = -2.1474836E9f;
        }
        super.setCompoundDrawablePadding(i10);
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        if (w0()) {
            this.f78291d.i().C0(f10);
        }
    }

    @Override // android.view.View
    public void setPressed(boolean z10) {
        d dVar = this.f78293f;
        if (dVar != null) {
            dVar.a(this, z10);
        }
        super.setPressed(z10);
        x0(false);
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        this.f78314z = -2.1474836E9f;
        super.setText(charSequence, bufferType);
    }

    @Override // android.view.View
    public void setTextAlignment(int i10) {
        super.setTextAlignment(i10);
        r1(getMeasuredWidth(), getMeasuredHeight());
        u1(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView
    public void setTextAppearance(Context context, int i10) {
        this.f78314z = -2.1474836E9f;
        super.setTextAppearance(context, i10);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView
    public void setTextSize(int i10, float f10) {
        this.f78314z = -2.1474836E9f;
        super.setTextSize(i10, f10);
    }

    @Override // android.widget.TextView
    public void setWidth(@u0 int i10) {
        this.f78314z = -2.1474836E9f;
        super.setWidth(i10);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, androidx.core.view.t1
    @q0
    @c1({c1.a.LIBRARY_GROUP})
    public PorterDuff.Mode t() {
        return w0() ? this.f78291d.q() : super.t();
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f78309u);
    }

    public boolean v0() {
        return this.f78291d.u();
    }

    public void y(@o0 c cVar) {
        this.f78292e.add(cVar);
    }

    void z0() {
        LinearLayout.LayoutParams layoutParams = this.C;
        if (layoutParams != null) {
            setLayoutParams(layoutParams);
            this.C = null;
            this.f78314z = -2.1474836E9f;
        }
    }

    public MaterialButton(@o0 Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, a.c.f104715u8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialButton(@o0 Context context, @q0 AttributeSet attributeSet, int i10) {
        ColorStateList colorStateListA;
        int i11 = C2;
        super(q5.a.e(context, attributeSet, i10, i11, new int[]{D2}), attributeSet, i10);
        this.f78292e = new LinkedHashSet<>();
        this.f78309u = false;
        this.f78310v = false;
        this.f78313y = Integer.MIN_VALUE;
        this.f78314z = -2.1474836E9f;
        this.A = Integer.MIN_VALUE;
        this.B = Integer.MIN_VALUE;
        this.G = Integer.MIN_VALUE;
        this.L = e.BOTH;
        Context context2 = getContext();
        TypedArray typedArrayK = com.google.android.material.internal.c0.k(context2, attributeSet, a.o.G5, i10, i11, new int[0]);
        this.f78306r = typedArrayK.getDimensionPixelSize(a.o.U5, 0);
        int i12 = typedArrayK.getInt(a.o.X5, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.f78294g = g0.t(i12, mode);
        this.f78295h = com.google.android.material.resources.c.a(getContext(), typedArrayK, a.o.W5);
        this.f78296i = com.google.android.material.resources.c.e(getContext(), typedArrayK, a.o.S5);
        this.f78311w = typedArrayK.getInteger(a.o.T5, 1);
        this.f78302o = typedArrayK.getDimensionPixelSize(a.o.V5, 0);
        this.f78297j = g0.t(typedArrayK.getInt(a.o.f106383d6, -1), mode);
        if (typedArrayK.hasValue(a.o.f106368c6)) {
            colorStateListA = com.google.android.material.resources.c.a(getContext(), typedArrayK, a.o.f106368c6);
        } else {
            colorStateListA = this.f78295h;
        }
        this.f78298k = colorStateListA;
        this.f78312x = typedArrayK.getInteger(a.o.f106353b6, 3);
        Drawable drawableE = com.google.android.material.resources.c.e(getContext(), typedArrayK, a.o.f106338a6);
        this.f78299l = drawableE;
        this.f78300m = drawableE == null;
        com.google.android.material.shape.q qVarH = b0.h(context2, typedArrayK, a.o.f106399e6);
        qVarH = qVarH == null ? com.google.android.material.shape.r.l(context2, attributeSet, i10, i11, 0).m() : qVarH;
        boolean z10 = typedArrayK.getBoolean(a.o.Y5, false);
        k kVar = new k(this, qVarH);
        this.f78291d = kVar;
        kVar.v(typedArrayK);
        D0(typedArrayK.getBoolean(a.o.I5, false));
        if (qVarH instanceof b0) {
            kVar.B(D());
        }
        X0(z10);
        typedArrayK.recycle();
        setCompoundDrawablePadding(this.f78306r);
        q1(this.f78296i != null);
        t1(this.f78299l != null);
    }
}