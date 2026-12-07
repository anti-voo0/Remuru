package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.os.Build;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.core.view.accessibility.b0;
import androidx.core.view.y1;
import com.google.android.material.chip.Chip;
import com.google.android.material.color.u;
import com.google.android.material.internal.g0;
import com.google.android.material.textfield.TextInputLayout;
import d.a;
import java.util.Arrays;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
class ChipTextInputComboView extends FrameLayout implements Checkable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Chip f81283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TextInputLayout f81284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final EditText f81285c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.core.view.a f81286d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextWatcher f81287e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f81288f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CharSequence f81289g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f81290h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ColorStateList f81291i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ColorStateList f81292j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ColorStateList f81293k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ColorStateList f81294l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ColorStateList f81295m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @androidx.annotation.l
    private int f81296n;

    class a extends androidx.core.view.a {
        a() {
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(@o0 View view, @o0 b0 b0Var) {
            super.onInitializeAccessibilityNodeInfo(view, b0Var);
            b0Var.f2(((EditText) view).getText());
            b0Var.C1(ChipTextInputComboView.this.f81288f.getText());
            b0Var.L1(2);
        }
    }

    public ChipTextInputComboView(@o0 Context context) {
        this(context, null);
    }

    private void e() {
        this.f81291i = this.f81283a.I();
        this.f81292j = this.f81283a.getTextColors();
        this.f81293k = this.f81285c.getTextColors();
        this.f81295m = this.f81288f.getTextColors();
        this.f81296n = this.f81284b.T();
        int iD = u.d(this, a.b.I0);
        ColorStateList colorStateListL = u.l(getContext(), a.c.I1);
        ColorStateList colorStateListL2 = u.l(getContext(), a.c.O1);
        if (colorStateListL == null || colorStateListL2 == null) {
            return;
        }
        this.f81283a.I0(colorStateListL);
        this.f81283a.setTextColor(colorStateListL2);
        this.f81285c.setTextColor(colorStateListL2);
        this.f81284b.M1(iD);
        this.f81288f.setTextColor(iD);
        if (Build.VERSION.SDK_INT >= 29) {
            this.f81294l = this.f81284b.b0();
            this.f81284b.Z1(colorStateListL2);
        }
    }

    private void f() {
        this.f81283a.I0(this.f81291i);
        this.f81283a.setTextColor(this.f81292j);
        this.f81285c.setTextColor(this.f81293k);
        this.f81284b.M1(this.f81296n);
        this.f81288f.setTextColor(this.f81295m);
        if (Build.VERSION.SDK_INT >= 29) {
            this.f81284b.Z1(this.f81294l);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String g(CharSequence charSequence) {
        return TimeModel.b(getResources(), charSequence, "%02d");
    }

    private void r() {
        this.f81285c.setImeHintLocales(getContext().getResources().getConfiguration().getLocales());
    }

    public void d(InputFilter inputFilter) {
        InputFilter[] filters = this.f81285c.getFilters();
        InputFilter[] inputFilterArr = (InputFilter[]) Arrays.copyOf(filters, filters.length + 1);
        inputFilterArr[filters.length] = inputFilter;
        this.f81285c.setFilters(inputFilterArr);
    }

    @m1
    CharSequence h() {
        return this.f81289g;
    }

    public TextInputLayout i() {
        return this.f81284b;
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f81283a.isChecked();
    }

    public boolean j() {
        return this.f81290h;
    }

    void k() {
        if (this.f81285c.getVisibility() == 0) {
            this.f81285c.sendAccessibilityEvent(8);
        } else {
            this.f81283a.sendAccessibilityEvent(8);
        }
    }

    public void m(androidx.core.view.a aVar) {
        y1.I1(this.f81283a, aVar);
    }

    public void n(boolean z10) {
        this.f81285c.setCursorVisible(z10);
    }

    public void o(boolean z10) {
        if (this.f81290h == z10) {
            return;
        }
        this.f81290h = z10;
        if (z10) {
            e();
        } else {
            f();
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        r();
    }

    public void p(CharSequence charSequence) {
        this.f81288f.setText(charSequence);
    }

    public void q(CharSequence charSequence) {
        String strG = g(charSequence);
        this.f81289g = strG;
        this.f81283a.setText(strG);
        if (TextUtils.isEmpty(strG)) {
            return;
        }
        this.f81285c.removeTextChangedListener(this.f81287e);
        this.f81285c.setText(strG);
        y1.I1(this.f81285c, this.f81286d);
        this.f81285c.addTextChangedListener(this.f81287e);
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        this.f81283a.setChecked(z10);
        if (z10) {
            this.f81283a.setText("");
            this.f81283a.setImportantForAccessibility(2);
        } else {
            this.f81283a.setText(this.f81289g);
            this.f81283a.setImportantForAccessibility(1);
        }
        this.f81285c.setVisibility(z10 ? 0 : 4);
        if (isChecked()) {
            g0.y(this.f81285c, false);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(@q0 View.OnClickListener onClickListener) {
        this.f81283a.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public void setTag(int i10, Object obj) {
        this.f81283a.setTag(i10, obj);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        this.f81283a.toggle();
    }

    private class b extends com.google.android.material.internal.b0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final String f81298b = "00";

        private b() {
        }

        @Override // com.google.android.material.internal.b0, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (TextUtils.isEmpty(editable)) {
                ChipTextInputComboView chipTextInputComboView = ChipTextInputComboView.this;
                chipTextInputComboView.f81289g = chipTextInputComboView.g("00");
                return;
            }
            String strG = ChipTextInputComboView.this.g(editable);
            ChipTextInputComboView chipTextInputComboView2 = ChipTextInputComboView.this;
            if (TextUtils.isEmpty(strG)) {
                strG = ChipTextInputComboView.this.g("00");
            }
            chipTextInputComboView2.f81289g = strG;
        }

        /* synthetic */ b(ChipTextInputComboView chipTextInputComboView, a aVar) {
            this();
        }
    }

    public ChipTextInputComboView(@o0 Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ChipTextInputComboView(@o0 Context context, @q0 AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f81289g = "";
        this.f81290h = false;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Chip chip = (Chip) layoutInflaterFrom.inflate(a.k.J, (ViewGroup) this, false);
        this.f81283a = chip;
        chip.x0("android.view.View");
        TextInputLayout textInputLayout = (TextInputLayout) layoutInflaterFrom.inflate(a.k.K, (ViewGroup) this, false);
        this.f81284b = textInputLayout;
        EditText editTextF0 = textInputLayout.f0();
        this.f81285c = editTextF0;
        editTextF0.setVisibility(4);
        b bVar = new b(this, null);
        this.f81287e = bVar;
        editTextF0.addTextChangedListener(bVar);
        r();
        addView(chip);
        addView(textInputLayout);
        this.f81288f = (TextView) findViewById(a.h.H0);
        editTextF0.setId(View.generateViewId());
        this.f81288f.setLabelFor(editTextF0.getId());
        editTextF0.setSaveEnabled(false);
        editTextF0.setLongClickable(false);
        this.f81286d = new a();
    }
}