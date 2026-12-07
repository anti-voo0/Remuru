package com.google.android.material.timepicker;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.media.AudioManager;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.o0;
import androidx.core.view.y1;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.internal.b0;
import com.google.android.material.internal.g0;
import com.google.android.material.timepicker.TimePickerView;
import java.util.Locale;
import k5.a;

/* JADX INFO: compiled from: TimePickerTextInputPresenter.java */
/* JADX INFO: loaded from: classes4.dex */
class p implements TimePickerView.f, l {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f81413r = 59;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f81414s = 12;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f81415t = 23;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f81416u = 2;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f81417v = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayout f81418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TimeModel f81419b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TextWatcher f81420c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final TextWatcher f81421d = new b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ChipTextInputComboView f81422e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ChipTextInputComboView f81423f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final m f81424g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final EditText f81425h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final EditText f81426i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final TextView f81427j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final TextView f81428k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f81429l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f81430m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final String f81431n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f81432o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final String f81433p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private MaterialButtonToggleGroup f81434q;

    /* JADX INFO: compiled from: TimePickerTextInputPresenter.java */
    class a extends b0 {
        a() {
        }

        @Override // com.google.android.material.internal.b0, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            try {
                if (TextUtils.isEmpty(editable)) {
                    p.this.f81419b.h(0);
                    p.this.t();
                } else if (editable.length() > 2) {
                    editable.delete(2, editable.length());
                    p pVar = p.this;
                    pVar.G(pVar.f81425h);
                } else {
                    int i10 = Integer.parseInt(editable.toString());
                    if (i10 > 59) {
                        p.this.A();
                    } else {
                        p.this.t();
                    }
                    p.this.f81419b.h(i10);
                }
            } catch (NumberFormatException unused) {
                p.this.A();
            }
        }
    }

    /* JADX INFO: compiled from: TimePickerTextInputPresenter.java */
    class b extends b0 {
        b() {
        }

        @Override // com.google.android.material.internal.b0, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            try {
                if (TextUtils.isEmpty(editable)) {
                    p.this.f81419b.f(0);
                    p.this.s();
                    return;
                }
                if (editable.length() > 2) {
                    editable.delete(2, editable.length());
                    p pVar = p.this;
                    pVar.G(pVar.f81426i);
                    return;
                }
                int i10 = Integer.parseInt(editable.toString());
                if ((p.this.f81419b.f81334a != 0 || i10 <= 12) && (p.this.f81419b.f81334a != 1 || i10 <= 23)) {
                    p.this.s();
                } else {
                    p.this.z();
                }
                p.this.f81419b.f(i10);
            } catch (NumberFormatException unused) {
                p.this.z();
            }
        }
    }

    /* JADX INFO: compiled from: TimePickerTextInputPresenter.java */
    class c extends com.google.android.material.timepicker.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Resources f81437b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ TimeModel f81438c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Context context, int i10, Resources resources, TimeModel timeModel) {
            super(context, i10);
            this.f81437b = resources;
            this.f81438c = timeModel;
        }

        @Override // com.google.android.material.timepicker.a, androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, androidx.core.view.accessibility.b0 b0Var) {
            super.onInitializeAccessibilityNodeInfo(view, b0Var);
            b0Var.p1(this.f81437b.getString(a.m.f105893j0) + " " + view.getResources().getString(this.f81438c.c(), String.valueOf(this.f81438c.d())));
        }
    }

    /* JADX INFO: compiled from: TimePickerTextInputPresenter.java */
    class d extends com.google.android.material.timepicker.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Resources f81440b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ TimeModel f81441c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Context context, int i10, Resources resources, TimeModel timeModel) {
            super(context, i10);
            this.f81440b = resources;
            this.f81441c = timeModel;
        }

        @Override // com.google.android.material.timepicker.a, androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, androidx.core.view.accessibility.b0 b0Var) {
            super.onInitializeAccessibilityNodeInfo(view, b0Var);
            b0Var.p1(this.f81440b.getString(a.m.f105902m0) + " " + view.getResources().getString(a.m.X, String.valueOf(this.f81441c.f81336c)));
        }
    }

    /* JADX INFO: compiled from: TimePickerTextInputPresenter.java */
    class e extends View.AccessibilityDelegate {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Resources f81443a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f81444b;

        e(Resources resources, int i10) {
            this.f81443a = resources;
            this.f81444b = i10;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.setText(this.f81443a.getString(this.f81444b));
        }
    }

    public p(LinearLayout linearLayout, TimeModel timeModel) {
        this.f81418a = linearLayout;
        this.f81419b = timeModel;
        Resources resources = linearLayout.getResources();
        ChipTextInputComboView chipTextInputComboView = (ChipTextInputComboView) linearLayout.findViewById(a.h.I0);
        this.f81422e = chipTextInputComboView;
        ChipTextInputComboView chipTextInputComboView2 = (ChipTextInputComboView) linearLayout.findViewById(a.h.F0);
        this.f81423f = chipTextInputComboView2;
        TextView textView = (TextView) chipTextInputComboView.findViewById(a.h.H0);
        this.f81427j = textView;
        TextView textView2 = (TextView) chipTextInputComboView2.findViewById(a.h.H0);
        this.f81428k = textView2;
        textView.setText(resources.getString(a.m.f105902m0));
        textView.setImportantForAccessibility(2);
        textView2.setText(resources.getString(a.m.f105893j0));
        textView2.setImportantForAccessibility(2);
        this.f81429l = resources.getString(a.m.f105902m0);
        this.f81430m = resources.getString(a.m.f105893j0);
        this.f81431n = resources.getString(a.m.f105905n0);
        this.f81432o = resources.getString(a.m.f105896k0);
        this.f81433p = resources.getString(a.m.f105899l0);
        chipTextInputComboView.setTag(a.h.A2, 12);
        chipTextInputComboView2.setTag(a.h.A2, 10);
        if (timeModel.f81334a == 0) {
            D();
        }
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.google.android.material.timepicker.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                p.d(this.f81412a, view);
            }
        };
        chipTextInputComboView2.setOnClickListener(onClickListener);
        chipTextInputComboView.setOnClickListener(onClickListener);
        EditText editTextF0 = chipTextInputComboView2.i().f0();
        this.f81426i = editTextF0;
        editTextF0.setAccessibilityDelegate(new e(linearLayout.getResources(), a.m.f105893j0));
        EditText editTextF02 = chipTextInputComboView.i().f0();
        this.f81425h = editTextF02;
        editTextF02.setAccessibilityDelegate(new e(linearLayout.getResources(), a.m.f105902m0));
        this.f81424g = new m(chipTextInputComboView2, chipTextInputComboView, timeModel);
        chipTextInputComboView2.m(new c(linearLayout.getContext(), a.m.U, resources, timeModel));
        chipTextInputComboView.m(new d(linearLayout.getContext(), a.m.W, resources, timeModel));
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"FlaggedApi"})
    public void A() {
        this.f81422e.o(true);
        this.f81427j.setText(this.f81431n);
        TextView textView = this.f81427j;
        textView.announceForAccessibility(textView.getText());
        G(this.f81427j);
    }

    private void B(TimeModel timeModel) {
        w();
        Locale locale = this.f81418a.getResources().getConfiguration().locale;
        String str = String.format(locale, "%02d", Integer.valueOf(timeModel.f81336c));
        String str2 = String.format(locale, "%02d", Integer.valueOf(timeModel.d()));
        this.f81422e.q(str);
        this.f81423f.q(str2);
        o();
        f(timeModel.f81337d);
    }

    private View.AccessibilityDelegate C(Resources resources, int i10) {
        return new e(resources, i10);
    }

    private void D() {
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) this.f81418a.findViewById(a.h.E0);
        this.f81434q = materialButtonToggleGroup;
        materialButtonToggleGroup.b0(new MaterialButtonToggleGroup.b() { // from class: com.google.android.material.timepicker.n
            @Override // com.google.android.material.button.MaterialButtonToggleGroup.b
            public final void a(MaterialButtonToggleGroup materialButtonToggleGroup2, int i10, boolean z10) {
                p.e(this.f81411a, materialButtonToggleGroup2, i10, z10);
            }
        });
        this.f81434q.setVisibility(0);
        E();
    }

    private void E() {
        MaterialButtonToggleGroup materialButtonToggleGroup = this.f81434q;
        if (materialButtonToggleGroup == null) {
            return;
        }
        materialButtonToggleGroup.c0(this.f81419b.f81338e == 0 ? a.h.C0 : a.h.D0);
    }

    private void F(@o0 View view) {
        y1.r1(view, 17);
    }

    public static /* synthetic */ void d(p pVar, View view) {
        pVar.getClass();
        pVar.f(((Integer) view.getTag(a.h.A2)).intValue());
    }

    public static /* synthetic */ void e(p pVar, MaterialButtonToggleGroup materialButtonToggleGroup, int i10, boolean z10) {
        pVar.getClass();
        if (z10) {
            pVar.f81419b.i(i10 == a.h.D0 ? 1 : 0);
        }
    }

    private void o() {
        this.f81426i.addTextChangedListener(this.f81421d);
        this.f81425h.addTextChangedListener(this.f81420c);
    }

    private void p(@o0 Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (audioManager != null) {
            audioManager.playSoundEffect(9);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s() {
        this.f81423f.o(false);
        this.f81428k.setText(this.f81430m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t() {
        this.f81422e.o(false);
        this.f81427j.setText(this.f81429l);
    }

    private static boolean v(@o0 Context context) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
        return accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled();
    }

    private void w() {
        this.f81426i.removeTextChangedListener(this.f81421d);
        this.f81425h.removeTextChangedListener(this.f81420c);
    }

    private void x(@o0 ChipTextInputComboView chipTextInputComboView, @o0 TextView textView) {
        chipTextInputComboView.k();
        textView.announceForAccessibility(textView.getText());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"FlaggedApi"})
    public void z() {
        this.f81423f.o(true);
        this.f81428k.setText(this.f81419b.f81334a == 1 ? this.f81433p : this.f81432o);
        TextView textView = this.f81428k;
        textView.announceForAccessibility(textView.getText());
        G(this.f81428k);
    }

    void G(@o0 View view) {
        F(view);
        if (v(view.getContext())) {
            return;
        }
        p(view.getContext());
    }

    @Override // com.google.android.material.timepicker.l
    public void a() {
        this.f81418a.setVisibility(0);
        f(this.f81419b.f81337d);
    }

    @Override // com.google.android.material.timepicker.l
    public void b() {
        o();
        B(this.f81419b);
        this.f81424g.a();
    }

    @Override // com.google.android.material.timepicker.l
    public void c() {
        View focusedChild = this.f81418a.getFocusedChild();
        if (focusedChild != null) {
            g0.r(focusedChild, false);
        }
        this.f81418a.setVisibility(8);
    }

    @Override // com.google.android.material.timepicker.TimePickerView.f
    public void f(int i10) {
        this.f81419b.f81337d = i10;
        this.f81422e.setChecked(i10 == 12);
        this.f81423f.setChecked(i10 == 10);
        E();
    }

    @Override // com.google.android.material.timepicker.l
    public void invalidate() {
        B(this.f81419b);
    }

    void n() {
        if (this.f81423f.j()) {
            x(this.f81423f, this.f81428k);
        } else if (this.f81422e.j()) {
            x(this.f81422e, this.f81427j);
        }
    }

    public void q() {
        this.f81422e.setChecked(false);
        this.f81423f.setChecked(false);
    }

    void r() {
        t();
        s();
    }

    boolean u() {
        return this.f81422e.j() || this.f81423f.j();
    }

    public void y() {
        this.f81422e.setChecked(this.f81419b.f81337d == 12);
        this.f81423f.setChecked(this.f81419b.f81337d == 10);
    }
}