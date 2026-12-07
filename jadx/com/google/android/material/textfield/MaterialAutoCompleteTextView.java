package com.google.android.material.textfield;

import android.R;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Filterable;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.annotation.j0;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import androidx.appcompat.widget.ListPopupWindow;
import com.google.android.material.focus.FocusRingDrawable;
import d.a;
import java.util.List;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
public class MaterialAutoCompleteTextView extends AppCompatAutoCompleteTextView {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f81073n = 15;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f81074o = "SwitchAccess";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @o0
    private final ListPopupWindow f81075e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @q0
    private final AccessibilityManager f81076f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @o0
    private final int[] f81077g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @o0
    private final Rect f81078h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @j0
    private final int f81079i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float f81080j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @q0
    private ColorStateList f81081k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f81082l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @q0
    private ColorStateList f81083m;

    class a implements AdapterView.OnItemClickListener {
        a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
            MaterialAutoCompleteTextView materialAutoCompleteTextView = MaterialAutoCompleteTextView.this;
            Object objC = i10 < 0 ? materialAutoCompleteTextView.f81075e.C() : materialAutoCompleteTextView.getAdapter().getItem(i10);
            MaterialAutoCompleteTextView materialAutoCompleteTextView2 = MaterialAutoCompleteTextView.this;
            materialAutoCompleteTextView2.setText(materialAutoCompleteTextView2.convertSelectionToString(objC), false);
            AdapterView.OnItemClickListener onItemClickListener = MaterialAutoCompleteTextView.this.getOnItemClickListener();
            if (onItemClickListener != null) {
                if (view == null || i10 < 0) {
                    view = MaterialAutoCompleteTextView.this.f81075e.F();
                    i10 = MaterialAutoCompleteTextView.this.f81075e.E();
                    j10 = MaterialAutoCompleteTextView.this.f81075e.D();
                }
                onItemClickListener.onItemClick(MaterialAutoCompleteTextView.this.f81075e.k(), view, i10, j10);
            }
            MaterialAutoCompleteTextView.this.f81075e.dismiss();
        }
    }

    private class b<T> extends ArrayAdapter<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @q0
        private ColorStateList f81085a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @q0
        private ColorStateList f81086b;

        b(@o0 Context context, int i10, @o0 String[] strArr) {
            super(context, i10, strArr);
            f();
        }

        @q0
        private ColorStateList a() {
            if (!c() || !d()) {
                return null;
            }
            int[] iArr = {R.attr.state_hovered, -16842919};
            int[] iArr2 = {R.attr.state_selected, -16842919};
            int colorForState = MaterialAutoCompleteTextView.this.f81083m.getColorForState(iArr2, 0);
            int colorForState2 = MaterialAutoCompleteTextView.this.f81083m.getColorForState(iArr, 0);
            return new ColorStateList(new int[][]{iArr2, iArr, new int[0]}, new int[]{androidx.core.graphics.h.v(colorForState, MaterialAutoCompleteTextView.this.f81082l), androidx.core.graphics.h.v(colorForState2, MaterialAutoCompleteTextView.this.f81082l), MaterialAutoCompleteTextView.this.f81082l});
        }

        @q0
        private Drawable b() {
            if (!c()) {
                return null;
            }
            ColorDrawable colorDrawable = new ColorDrawable(MaterialAutoCompleteTextView.this.f81082l);
            if (this.f81086b == null) {
                return colorDrawable;
            }
            colorDrawable.setTintList(this.f81085a);
            RippleDrawable rippleDrawable = new RippleDrawable(this.f81086b, colorDrawable, null);
            FocusRingDrawable focusRingDrawableH = FocusRingDrawable.H(getContext(), rippleDrawable);
            if (focusRingDrawableH != null) {
                focusRingDrawableH.Y(MaterialAutoCompleteTextView.this.f81077g);
            }
            return rippleDrawable;
        }

        private boolean c() {
            return MaterialAutoCompleteTextView.this.f81082l != 0;
        }

        private boolean d() {
            return MaterialAutoCompleteTextView.this.f81083m != null;
        }

        private ColorStateList e() {
            if (!d()) {
                return null;
            }
            int[] iArr = {R.attr.state_pressed};
            return new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{MaterialAutoCompleteTextView.this.f81083m.getColorForState(iArr, 0), 0});
        }

        void f() {
            this.f81086b = e();
            this.f81085a = a();
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i10, @q0 View view, ViewGroup viewGroup) {
            View view2 = super.getView(i10, view, viewGroup);
            if (view2 instanceof TextView) {
                TextView textView = (TextView) view2;
                textView.setBackground(MaterialAutoCompleteTextView.this.getText().toString().contentEquals(textView.getText()) ? b() : null);
            }
            return view2;
        }
    }

    public MaterialAutoCompleteTextView(@o0 Context context) {
        this(context, null);
    }

    @q0
    private TextInputLayout l() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    private boolean v() {
        return x() || w();
    }

    private boolean w() {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        AccessibilityManager accessibilityManager = this.f81076f;
        if (accessibilityManager != null && accessibilityManager.isEnabled() && (enabledAccessibilityServiceList = this.f81076f.getEnabledAccessibilityServiceList(16)) != null) {
            for (AccessibilityServiceInfo accessibilityServiceInfo : enabledAccessibilityServiceList) {
                if (accessibilityServiceInfo.getSettingsActivityName() != null && accessibilityServiceInfo.getSettingsActivityName().contains("SwitchAccess")) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean x() {
        AccessibilityManager accessibilityManager = this.f81076f;
        return accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled();
    }

    private int y() {
        ListAdapter adapter = getAdapter();
        TextInputLayout textInputLayoutL = l();
        int i10 = 0;
        if (adapter == null || textInputLayoutL == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMin = Math.min(adapter.getCount(), Math.max(0, this.f81075e.E()) + 15);
        View view = null;
        int iMax = 0;
        for (int iMax2 = Math.max(0, iMin - 15); iMax2 < iMin; iMax2++) {
            int itemViewType = adapter.getItemViewType(iMax2);
            if (itemViewType != i10) {
                view = null;
                i10 = itemViewType;
            }
            view = adapter.getView(iMax2, view, textInputLayoutL);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax = Math.max(iMax, view.getMeasuredWidth());
        }
        Drawable drawableE = this.f81075e.e();
        if (drawableE != null) {
            drawableE.getPadding(this.f81078h);
            Rect rect = this.f81078h;
            iMax += rect.left + rect.right;
        }
        return textInputLayoutL.m0().getMeasuredWidth() + iMax;
    }

    private void z() {
        TextInputLayout textInputLayoutL = l();
        if (textInputLayoutL != null) {
            textInputLayoutL.U3();
        }
    }

    public void A(@androidx.annotation.l int i10) {
        B(ColorStateList.valueOf(i10));
    }

    public void B(@q0 ColorStateList colorStateList) {
        this.f81081k = colorStateList;
        Drawable dropDownBackground = getDropDownBackground();
        if (dropDownBackground instanceof com.google.android.material.shape.k) {
            ((com.google.android.material.shape.k) dropDownBackground).D0(this.f81081k);
        }
    }

    public void C(int i10) {
        this.f81082l = i10;
        if (getAdapter() instanceof b) {
            ((b) getAdapter()).f();
        }
    }

    public void D(@q0 ColorStateList colorStateList) {
        this.f81083m = colorStateList;
        if (getAdapter() instanceof b) {
            ((b) getAdapter()).f();
        }
    }

    public void E(@androidx.annotation.e int i10) {
        F(getResources().getStringArray(i10));
    }

    public void F(@o0 String[] strArr) {
        setAdapter(new b(getContext(), this.f81079i, strArr));
    }

    @m1
    boolean G(int i10) {
        boolean z10 = i10 == 66 || i10 == 23;
        return getKeyListener() != null ? z10 && getMaxLines() == 1 : z10 || (i10 == 62);
    }

    @Override // android.widget.AutoCompleteTextView
    public void dismissDropDown() {
        if (v()) {
            this.f81075e.dismiss();
        } else {
            super.dismissDropDown();
        }
    }

    @Override // android.widget.TextView
    @q0
    public CharSequence getHint() {
        TextInputLayout textInputLayoutL = l();
        return (textInputLayoutL == null || !textInputLayoutL.p1()) ? super.getHint() : textInputLayoutL.v0();
    }

    @Override // android.widget.AutoCompleteTextView
    public boolean isPopupShowing() {
        ListPopupWindow listPopupWindow = this.f81075e;
        if (listPopupWindow == null || !listPopupWindow.c()) {
            return super.isPopupShowing();
        }
        return true;
    }

    @q0
    public ColorStateList n() {
        return this.f81081k;
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        TextInputLayout textInputLayoutL = l();
        if (textInputLayoutL != null && textInputLayoutL.p1() && super.getHint() == null && com.google.android.material.internal.l.d()) {
            setHint("");
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f81075e.dismiss();
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, @o0 KeyEvent keyEvent) {
        if (isPopupShowing()) {
            return super.onKeyDown(i10, keyEvent);
        }
        if (!G(i10)) {
            return super.onKeyDown(i10, keyEvent);
        }
        TextInputLayout textInputLayoutL = l();
        if (textInputLayoutL == null) {
            return true;
        }
        textInputLayoutL.m0().performClick();
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (View.MeasureSpec.getMode(i10) == Integer.MIN_VALUE) {
            setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), y()), View.MeasureSpec.getSize(i10)), getMeasuredHeight());
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public void onWindowFocusChanged(boolean z10) {
        if (v()) {
            return;
        }
        super.onWindowFocusChanged(z10);
    }

    public float q() {
        return this.f81080j;
    }

    public int r() {
        return this.f81082l;
    }

    @Override // android.widget.AutoCompleteTextView
    public <T extends ListAdapter & Filterable> void setAdapter(@q0 T t10) {
        super.setAdapter(t10);
        this.f81075e.q(getAdapter());
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundDrawable(Drawable drawable) {
        super.setDropDownBackgroundDrawable(drawable);
        ListPopupWindow listPopupWindow = this.f81075e;
        if (listPopupWindow != null) {
            listPopupWindow.b(drawable);
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setOnItemSelectedListener(@q0 AdapterView.OnItemSelectedListener onItemSelectedListener) {
        super.setOnItemSelectedListener(onItemSelectedListener);
        this.f81075e.g0(getOnItemSelectedListener());
    }

    @Override // android.widget.TextView
    public void setRawInputType(int i10) {
        super.setRawInputType(i10);
        z();
    }

    @Override // android.widget.AutoCompleteTextView
    public void showDropDown() {
        if (v()) {
            this.f81075e.a();
        } else {
            super.showDropDown();
        }
    }

    @q0
    public ColorStateList u() {
        return this.f81083m;
    }

    public MaterialAutoCompleteTextView(@o0 Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, a.b.S);
    }

    public MaterialAutoCompleteTextView(@o0 Context context, @q0 AttributeSet attributeSet, int i10) {
        super(q5.a.d(context, attributeSet, i10, 0), attributeSet, i10);
        this.f81077g = new int[]{R.attr.state_selected};
        this.f81078h = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayK = com.google.android.material.internal.c0.k(context2, attributeSet, a.o.f106697y5, i10, a.l.f96066u4, new int[0]);
        if (typedArrayK.hasValue(a.o.f106711z5) && typedArrayK.getInt(a.o.f106711z5, 0) == 0) {
            setKeyListener(null);
        }
        this.f81079i = typedArrayK.getResourceId(a.o.C5, a.k.U);
        this.f81080j = typedArrayK.getDimensionPixelOffset(a.o.A5, a.f.cg);
        if (typedArrayK.hasValue(a.o.B5)) {
            this.f81081k = ColorStateList.valueOf(typedArrayK.getColor(a.o.B5, 0));
        }
        this.f81082l = typedArrayK.getColor(a.o.D5, 0);
        this.f81083m = com.google.android.material.resources.c.a(context2, typedArrayK, a.o.E5);
        this.f81076f = (AccessibilityManager) context2.getSystemService("accessibility");
        ListPopupWindow listPopupWindow = new ListPopupWindow(context2);
        this.f81075e = listPopupWindow;
        listPopupWindow.d0(true);
        listPopupWindow.S(this);
        listPopupWindow.a0(2);
        listPopupWindow.q(getAdapter());
        listPopupWindow.f0(new a());
        if (typedArrayK.hasValue(a.o.F5)) {
            E(typedArrayK.getResourceId(a.o.F5, 0));
        }
        typedArrayK.recycle();
    }
}