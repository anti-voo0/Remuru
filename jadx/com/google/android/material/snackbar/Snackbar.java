package com.google.android.material.snackbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.c1;
import androidx.annotation.g1;
import androidx.annotation.l;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.r;
import androidx.annotation.v;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
public class Snackbar extends BaseTransientBottomBar<Snackbar> {
    private static final int[] V;
    private static final int[] W;

    @q0
    private final AccessibilityManager S;
    private boolean T;

    @q0
    private BaseTransientBottomBar.s<Snackbar> U;

    @c1({c1.a.LIBRARY_GROUP})
    public static final class SnackbarLayout extends BaseTransientBottomBar.SnackbarBaseLayout {
        public SnackbarLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.SnackbarBaseLayout, android.widget.FrameLayout, android.view.View
        protected void onMeasure(int i10, int i11) {
            super.onMeasure(i10, i11);
            int childCount = getChildCount();
            int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                if (childAt.getLayoutParams().width == -1) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getMeasuredHeight(), 1073741824));
                }
            }
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.SnackbarBaseLayout, android.view.View
        public void setBackground(@q0 Drawable drawable) {
            setBackgroundDrawable(drawable);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.SnackbarBaseLayout, android.view.View
        public /* bridge */ /* synthetic */ void setBackgroundDrawable(@q0 Drawable drawable) {
            super.setBackgroundDrawable(drawable);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.SnackbarBaseLayout, android.view.View
        public /* bridge */ /* synthetic */ void setBackgroundTintList(@q0 ColorStateList colorStateList) {
            super.setBackgroundTintList(colorStateList);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.SnackbarBaseLayout, android.view.View
        public /* bridge */ /* synthetic */ void setBackgroundTintMode(@q0 PorterDuff.Mode mode) {
            super.setBackgroundTintMode(mode);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.SnackbarBaseLayout, android.view.View
        public /* bridge */ /* synthetic */ void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
            super.setLayoutParams(layoutParams);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.SnackbarBaseLayout, android.view.View
        public /* bridge */ /* synthetic */ void setOnClickListener(@q0 View.OnClickListener onClickListener) {
            super.setOnClickListener(onClickListener);
        }

        public SnackbarLayout(Context context) {
            super(context, null);
        }
    }

    public static class a extends BaseTransientBottomBar.s<Snackbar> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f80952f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final int f80953g = 1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final int f80954h = 2;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final int f80955i = 3;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final int f80956j = 4;

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.s
        public /* bridge */ /* synthetic */ void b(Snackbar snackbar) {
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.s
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(Snackbar snackbar, int i10) {
        }

        public void d(Snackbar snackbar) {
        }
    }

    static {
        int i10 = a.c.Sb;
        V = new int[]{i10};
        W = new int[]{i10, a.c.Vb};
    }

    private Snackbar(@o0 Context context, @o0 ViewGroup viewGroup, @o0 View view, @o0 com.google.android.material.snackbar.a aVar) {
        super(context, viewGroup, view, aVar);
        this.S = (AccessibilityManager) viewGroup.getContext().getSystemService("accessibility");
    }

    private BaseTransientBottomBar.SnackbarBaseLayout A0() {
        return this.f80895i;
    }

    @Deprecated
    protected static boolean B0(@o0 Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(V);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId != -1;
    }

    private static boolean C0(@o0 Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(W);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        typedArrayObtainStyledAttributes.recycle();
        return (resourceId == -1 || resourceId2 == -1) ? false : true;
    }

    @o0
    public static Snackbar D0(@o0 Context context, @o0 View view, @o0 CharSequence charSequence, int i10) {
        return G0(context, view, charSequence, i10);
    }

    @o0
    public static Snackbar E0(@o0 View view, @g1 int i10, int i11) {
        return G0(null, view, view.getResources().getText(i10), i11);
    }

    @o0
    public static Snackbar F0(@o0 View view, @o0 CharSequence charSequence, int i10) {
        return G0(null, view, charSequence, i10);
    }

    @o0
    private static Snackbar G0(@q0 Context context, @o0 View view, @o0 CharSequence charSequence, int i10) {
        ViewGroup viewGroupV0 = v0(view);
        if (viewGroupV0 == null) {
            throw new IllegalArgumentException("No suitable parent found from the given view. Please provide a valid view.");
        }
        if (context == null) {
            context = viewGroupV0.getContext();
        }
        SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) LayoutInflater.from(context).inflate(C0(context) ? a.k.f105831g0 : a.k.f105824d, viewGroupV0, false);
        Snackbar snackbar = new Snackbar(context, viewGroupV0, snackbarContentLayout, snackbarContentLayout);
        snackbar.W0(charSequence);
        snackbar.g0(i10);
        return snackbar;
    }

    public static /* synthetic */ void t0(Snackbar snackbar, View.OnClickListener onClickListener, View view) {
        snackbar.getClass();
        onClickListener.onClick(view);
        snackbar.A(1);
    }

    @q0
    private static ViewGroup v0(View view) {
        ViewGroup viewGroup = null;
        while (!(view instanceof CoordinatorLayout)) {
            if (view instanceof FrameLayout) {
                if (view.getId() == 16908290) {
                    return (ViewGroup) view;
                }
                viewGroup = (ViewGroup) view;
            }
            if (view != null) {
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            if (view == null) {
                return viewGroup;
            }
        }
        return (ViewGroup) view;
    }

    private Button w0() {
        return y0().c();
    }

    @o0
    private MaterialButton x0() {
        if (y0().d() instanceof MaterialButton) {
            return (MaterialButton) y0().d();
        }
        throw new IllegalStateException("The layout of this snackbar does not include a close MaterialButton. This might be because the context's theme is not a Material 3 or later theme or because the Snackbar's layout has been replaced with a custom layout.");
    }

    private SnackbarContentLayout y0() {
        return (SnackbarContentLayout) this.f80895i.getChildAt(0);
    }

    private TextView z0() {
        return y0().e();
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar
    public int G() {
        int iG = super.G();
        if (iG == -2) {
            return -2;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            return com.google.android.material.slider.c.a(this.S, iG, (this.T ? 4 : 0) | 3);
        }
        if (this.T && this.S.isTouchExplorationEnabled()) {
            return -2;
        }
        return iG;
    }

    @o0
    @y5.a
    public Snackbar H0(@g1 int i10, View.OnClickListener onClickListener) {
        return I0(F().getText(i10), onClickListener);
    }

    @o0
    @y5.a
    public Snackbar I0(@q0 CharSequence charSequence, @q0 final View.OnClickListener onClickListener) {
        Button buttonW0 = w0();
        if (TextUtils.isEmpty(charSequence) || onClickListener == null) {
            buttonW0.setVisibility(8);
            buttonW0.setOnClickListener(null);
            this.T = false;
            return this;
        }
        this.T = true;
        buttonW0.setVisibility(0);
        buttonW0.setText(charSequence);
        buttonW0.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.snackbar.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Snackbar.t0(this.f80962a, onClickListener, view);
            }
        });
        return this;
    }

    @o0
    @y5.a
    public Snackbar J0(@l int i10) {
        w0().setTextColor(i10);
        return this;
    }

    @o0
    @y5.a
    public Snackbar K0(ColorStateList colorStateList) {
        w0().setTextColor(colorStateList);
        return this;
    }

    @o0
    @y5.a
    public Snackbar L0(@l int i10) {
        return M0(ColorStateList.valueOf(i10));
    }

    @o0
    @y5.a
    public Snackbar M0(@q0 ColorStateList colorStateList) {
        this.f80895i.setBackgroundTintList(colorStateList);
        return this;
    }

    @o0
    @y5.a
    public Snackbar N0(@q0 PorterDuff.Mode mode) {
        this.f80895i.setBackgroundTintMode(mode);
        return this;
    }

    @o0
    @Deprecated
    @y5.a
    public Snackbar O0(@q0 a aVar) {
        BaseTransientBottomBar.s<Snackbar> sVar = this.U;
        if (sVar != null) {
            a0(sVar);
        }
        if (aVar != null) {
            t(aVar);
        }
        this.U = aVar;
        return this;
    }

    @o0
    @y5.a
    public Snackbar P0(@q0 Drawable drawable) {
        x0().J0(drawable);
        return this;
    }

    @o0
    @y5.a
    public Snackbar Q0(@v int i10) {
        x0().M0(i10);
        return this;
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar
    public boolean R() {
        return super.R();
    }

    @o0
    @y5.a
    public Snackbar R0(@l int i10) {
        return S0(ColorStateList.valueOf(i10));
    }

    @o0
    @y5.a
    public Snackbar S0(@q0 ColorStateList colorStateList) {
        x0().O0(colorStateList);
        return this;
    }

    @o0
    @y5.a
    public Snackbar T0(boolean z10) {
        MaterialButton materialButtonX0 = x0();
        materialButtonX0.setVisibility(z10 ? 0 : 8);
        materialButtonX0.setOnClickListener(z10 ? new View.OnClickListener() { // from class: com.google.android.material.snackbar.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f80964a.z();
            }
        } : null);
        this.f80895i.j(z10);
        return this;
    }

    @o0
    @y5.a
    public Snackbar U0(@r int i10) {
        y0().f(i10);
        return this;
    }

    @o0
    @y5.a
    public Snackbar V0(@g1 int i10) {
        return W0(F().getText(i10));
    }

    @o0
    @y5.a
    public Snackbar W0(@o0 CharSequence charSequence) {
        z0().setText(charSequence);
        return this;
    }

    @o0
    @y5.a
    public Snackbar X0(@l int i10) {
        z0().setTextColor(i10);
        return this;
    }

    @o0
    @y5.a
    public Snackbar Y0(ColorStateList colorStateList) {
        z0().setTextColor(colorStateList);
        return this;
    }

    @o0
    @y5.a
    public Snackbar Z0(int i10) {
        z0().setMaxLines(i10);
        return this;
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar
    public void l0() {
        super.l0();
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar
    public void z() {
        A(3);
    }
}