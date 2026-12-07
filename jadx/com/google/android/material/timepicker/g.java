package com.google.android.material.timepicker;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.c1;
import androidx.annotation.g0;
import androidx.annotation.g1;
import androidx.annotation.h1;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.v;
import androidx.appcompat.widget.e2;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.timepicker.TimePickerView;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import k5.a;

/* JADX INFO: compiled from: MaterialTimePicker.java */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends androidx.fragment.app.o implements TimePickerView.d {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f81354x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f81355y = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TimePickerView f81361e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ViewStub f81362f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @q0
    private j f81363g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @q0
    private p f81364h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @q0
    private l f81365i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @v
    private int f81366j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @v
    private int f81367k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private CharSequence f81369m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CharSequence f81371o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private CharSequence f81373q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private MaterialButton f81374r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Button f81375s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Button f81376t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private TimeModel f81378v;
    static final String A = "TIME_PICKER_INPUT_MODE";
    static final String B = "TIME_PICKER_TITLE_RES";
    static final String C = "TIME_PICKER_TITLE_TEXT";
    static final String D = "TIME_PICKER_POSITIVE_BUTTON_TEXT_RES";
    static final String E = "TIME_PICKER_POSITIVE_BUTTON_TEXT";
    static final String F = "TIME_PICKER_NEGATIVE_BUTTON_TEXT_RES";
    static final String G = "TIME_PICKER_NEGATIVE_BUTTON_TEXT";
    static final String H = "TIME_PICKER_OVERRIDE_THEME_RES_ID";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    static final String f81356z = "TIME_PICKER_TIME_MODEL";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<View.OnClickListener> f81357a = new LinkedHashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<View.OnClickListener> f81358b = new LinkedHashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<DialogInterface.OnCancelListener> f81359c = new LinkedHashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set<DialogInterface.OnDismissListener> f81360d = new LinkedHashSet();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @g1
    private int f81368l = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @g1
    private int f81370n = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @g1
    private int f81372p = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f81377u = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f81379w = 0;

    /* JADX INFO: compiled from: MaterialTimePicker.java */
    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @q0
        private Integer f81381b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private CharSequence f81383d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private CharSequence f81385f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private CharSequence f81387h;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private TimeModel f81380a = new TimeModel();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @g1
        private int f81382c = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @g1
        private int f81384e = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @g1
        private int f81386g = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f81388i = 0;

        @o0
        public g j() {
            return g.y(this);
        }

        @o0
        @y5.a
        public a k(@g0(from = 0, to = 23) int i10) {
            this.f81380a.g(i10);
            return this;
        }

        @o0
        @y5.a
        public a l(int i10) {
            this.f81381b = Integer.valueOf(i10);
            return this;
        }

        @o0
        @y5.a
        public a m(@g0(from = 0, to = 59) int i10) {
            this.f81380a.h(i10);
            return this;
        }

        @o0
        @y5.a
        public a n(@g1 int i10) {
            this.f81386g = i10;
            return this;
        }

        @o0
        @y5.a
        public a o(@q0 CharSequence charSequence) {
            this.f81387h = charSequence;
            return this;
        }

        @o0
        @y5.a
        public a p(@g1 int i10) {
            this.f81384e = i10;
            return this;
        }

        @o0
        @y5.a
        public a q(@q0 CharSequence charSequence) {
            this.f81385f = charSequence;
            return this;
        }

        @o0
        @y5.a
        public a r(@h1 int i10) {
            this.f81388i = i10;
            return this;
        }

        @o0
        @y5.a
        public a s(int i10) {
            TimeModel timeModel = this.f81380a;
            int i11 = timeModel.f81335b;
            int i12 = timeModel.f81336c;
            TimeModel timeModel2 = new TimeModel(i10);
            this.f81380a = timeModel2;
            timeModel2.h(i12);
            this.f81380a.g(i11);
            return this;
        }

        @o0
        @y5.a
        public a t(@g1 int i10) {
            this.f81382c = i10;
            return this;
        }

        @o0
        @y5.a
        public a u(@q0 CharSequence charSequence) {
            this.f81383d = charSequence;
            return this;
        }
    }

    /* JADX INFO: compiled from: MaterialTimePicker.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @v
        final int f81389a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @g1
        final int f81390b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @g1
        final int f81391c;

        b(@v int i10, @g1 int i11, @g1 int i12) {
            this.f81389a = i10;
            this.f81390b = i11;
            this.f81391c = i12;
        }
    }

    private void D(@q0 Bundle bundle) {
        if (bundle == null) {
            return;
        }
        TimeModel timeModel = (TimeModel) bundle.getParcelable("TIME_PICKER_TIME_MODEL");
        this.f81378v = timeModel;
        if (timeModel == null) {
            this.f81378v = new TimeModel();
        }
        int i10 = 1;
        if (!getResources().getBoolean(a.d.f104795c) && this.f81378v.f81334a != 1) {
            i10 = 0;
        }
        this.f81377u = bundle.getInt("TIME_PICKER_INPUT_MODE", i10);
        this.f81368l = bundle.getInt("TIME_PICKER_TITLE_RES", 0);
        this.f81369m = bundle.getCharSequence("TIME_PICKER_TITLE_TEXT");
        this.f81370n = bundle.getInt("TIME_PICKER_POSITIVE_BUTTON_TEXT_RES", 0);
        this.f81371o = bundle.getCharSequence("TIME_PICKER_POSITIVE_BUTTON_TEXT");
        this.f81372p = bundle.getInt("TIME_PICKER_NEGATIVE_BUTTON_TEXT_RES", 0);
        this.f81373q = bundle.getCharSequence("TIME_PICKER_NEGATIVE_BUTTON_TEXT");
        this.f81379w = bundle.getInt("TIME_PICKER_OVERRIDE_THEME_RES_ID", 0);
    }

    private void H() {
        Button button = this.f81376t;
        if (button != null) {
            button.setVisibility(isCancelable() ? 0 : 8);
        }
    }

    private void I(MaterialButton materialButton) {
        if (materialButton == null || this.f81361e == null || this.f81362f == null) {
            return;
        }
        l lVar = this.f81365i;
        if (lVar != null) {
            lVar.c();
        }
        l lVarX = x(this.f81377u, this.f81361e, this.f81362f);
        this.f81365i = lVarX;
        lVarX.a();
        this.f81365i.invalidate();
        b bVarU = u(this.f81377u);
        materialButton.M0(bVarU.f81389a);
        materialButton.setContentDescription(getResources().getString(bVarU.f81390b));
        e2.a(materialButton, getResources().getString(bVarU.f81391c));
        materialButton.sendAccessibilityEvent(4);
    }

    public static /* synthetic */ void e(g gVar, ViewGroup viewGroup, View view) {
        l lVar = gVar.f81365i;
        if (lVar instanceof p) {
            p pVar = (p) lVar;
            if (pVar.u()) {
                pVar.G(viewGroup);
                pVar.n();
                return;
            }
        }
        Iterator<View.OnClickListener> it = gVar.f81357a.iterator();
        while (it.hasNext()) {
            it.next().onClick(view);
        }
        gVar.dismiss();
    }

    public static /* synthetic */ void f(g gVar, View view) {
        Iterator<View.OnClickListener> it = gVar.f81358b.iterator();
        while (it.hasNext()) {
            it.next().onClick(view);
        }
        gVar.dismiss();
    }

    public static /* synthetic */ void g(g gVar, View view) {
        gVar.f81377u = gVar.f81377u == 0 ? 1 : 0;
        gVar.I(gVar.f81374r);
    }

    public static /* synthetic */ void h(g gVar) {
        l lVar = gVar.f81365i;
        if (lVar instanceof p) {
            ((p) lVar).y();
        }
    }

    private b u(int i10) {
        if (i10 == 0) {
            return new b(this.f81366j, a.m.f105914q0, a.m.f105917r0);
        }
        if (i10 == 1) {
            return new b(this.f81367k, a.m.f105887h0, a.m.f105890i0);
        }
        throw new IllegalArgumentException(android.support.v4.media.a.a("no button data for mode: ", i10));
    }

    private int v() {
        int i10 = this.f81379w;
        if (i10 != 0) {
            return i10;
        }
        TypedValue typedValueA = com.google.android.material.resources.b.a(requireContext(), a.c.f104611n9);
        if (typedValueA == null) {
            return 0;
        }
        return typedValueA.data;
    }

    private l x(int i10, @o0 TimePickerView timePickerView, @o0 ViewStub viewStub) {
        if (i10 == 0) {
            j jVar = this.f81363g;
            if (jVar == null) {
                jVar = new j(timePickerView, this.f81378v);
            }
            this.f81363g = jVar;
            return jVar;
        }
        if (this.f81364h == null) {
            this.f81364h = new p((LinearLayout) viewStub.inflate(), this.f81378v);
        }
        this.f81364h.r();
        this.f81364h.q();
        return this.f81364h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @o0
    public static g y(@o0 a aVar) {
        g gVar = new g();
        Bundle bundle = new Bundle();
        bundle.putParcelable("TIME_PICKER_TIME_MODEL", aVar.f81380a);
        if (aVar.f81381b != null) {
            bundle.putInt("TIME_PICKER_INPUT_MODE", aVar.f81381b.intValue());
        }
        bundle.putInt("TIME_PICKER_TITLE_RES", aVar.f81382c);
        if (aVar.f81383d != null) {
            bundle.putCharSequence("TIME_PICKER_TITLE_TEXT", aVar.f81383d);
        }
        bundle.putInt("TIME_PICKER_POSITIVE_BUTTON_TEXT_RES", aVar.f81384e);
        if (aVar.f81385f != null) {
            bundle.putCharSequence("TIME_PICKER_POSITIVE_BUTTON_TEXT", aVar.f81385f);
        }
        bundle.putInt("TIME_PICKER_NEGATIVE_BUTTON_TEXT_RES", aVar.f81386g);
        if (aVar.f81387h != null) {
            bundle.putCharSequence("TIME_PICKER_NEGATIVE_BUTTON_TEXT", aVar.f81387h);
        }
        bundle.putInt("TIME_PICKER_OVERRIDE_THEME_RES_ID", aVar.f81388i);
        gVar.setArguments(bundle);
        return gVar;
    }

    public boolean A(@o0 DialogInterface.OnDismissListener onDismissListener) {
        return this.f81360d.remove(onDismissListener);
    }

    public boolean B(@o0 View.OnClickListener onClickListener) {
        return this.f81358b.remove(onClickListener);
    }

    public boolean C(@o0 View.OnClickListener onClickListener) {
        return this.f81357a.remove(onClickListener);
    }

    @m1
    void E(@q0 l lVar) {
        this.f81365i = lVar;
    }

    public void F(@g0(from = 0, to = 23) int i10) {
        this.f81378v.g(i10);
        l lVar = this.f81365i;
        if (lVar != null) {
            lVar.invalidate();
        }
    }

    public void G(@g0(from = 0, to = 59) int i10) {
        this.f81378v.h(i10);
        l lVar = this.f81365i;
        if (lVar != null) {
            lVar.invalidate();
        }
    }

    @Override // com.google.android.material.timepicker.TimePickerView.d
    @c1({c1.a.LIBRARY_GROUP})
    public void b() {
        this.f81377u = 1;
        I(this.f81374r);
        this.f81364h.y();
    }

    public boolean j(@o0 DialogInterface.OnCancelListener onCancelListener) {
        return this.f81359c.add(onCancelListener);
    }

    public boolean k(@o0 DialogInterface.OnDismissListener onDismissListener) {
        return this.f81360d.add(onDismissListener);
    }

    public boolean l(@o0 View.OnClickListener onClickListener) {
        return this.f81358b.add(onClickListener);
    }

    public boolean m(@o0 View.OnClickListener onClickListener) {
        return this.f81357a.add(onClickListener);
    }

    public void n() {
        this.f81359c.clear();
    }

    public void o() {
        this.f81360d.clear();
    }

    @Override // androidx.fragment.app.o, android.content.DialogInterface.OnCancelListener
    public final void onCancel(@o0 DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnCancelListener> it = this.f81359c.iterator();
        while (it.hasNext()) {
            it.next().onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public void onCreate(@q0 Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        D(bundle);
    }

    @Override // androidx.fragment.app.o
    @o0
    public final Dialog onCreateDialog(@q0 Bundle bundle) {
        Dialog dialog = new Dialog(requireContext(), v());
        Context context = dialog.getContext();
        com.google.android.material.shape.k kVar = new com.google.android.material.shape.k(context, null, a.c.f104596m9, a.n.Sk);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, a.o.f106536n8, a.c.f104596m9, a.n.Sk);
        this.f81367k = typedArrayObtainStyledAttributes.getResourceId(a.o.f106566p8, 0);
        this.f81366j = typedArrayObtainStyledAttributes.getResourceId(a.o.f106581q8, 0);
        int color = typedArrayObtainStyledAttributes.getColor(a.o.f106551o8, 0);
        typedArrayObtainStyledAttributes.recycle();
        kVar.m0(context);
        kVar.D0(ColorStateList.valueOf(color));
        Window window = dialog.getWindow();
        window.setBackgroundDrawable(kVar);
        window.requestFeature(1);
        window.setLayout(-2, -2);
        kVar.C0(window.getDecorView().getElevation());
        return dialog;
    }

    @Override // androidx.fragment.app.Fragment
    @o0
    public final View onCreateView(@o0 LayoutInflater layoutInflater, @q0 ViewGroup viewGroup, @q0 Bundle bundle) {
        final ViewGroup viewGroup2 = (ViewGroup) layoutInflater.inflate(a.k.M, viewGroup);
        TimePickerView timePickerView = (TimePickerView) viewGroup2.findViewById(a.h.P0);
        this.f81361e = timePickerView;
        timePickerView.n0(this);
        this.f81362f = (ViewStub) viewGroup2.findViewById(a.h.K0);
        this.f81374r = (MaterialButton) viewGroup2.findViewById(a.h.N0);
        this.f81375s = (Button) viewGroup2.findViewById(a.h.O0);
        this.f81376t = (Button) viewGroup2.findViewById(a.h.L0);
        TextView textView = (TextView) viewGroup2.findViewById(a.h.f105701k0);
        int i10 = this.f81368l;
        if (i10 != 0) {
            textView.setText(i10);
        } else if (!TextUtils.isEmpty(this.f81369m)) {
            textView.setText(this.f81369m);
        }
        I(this.f81374r);
        this.f81375s.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.timepicker.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                g.e(this.f81349a, viewGroup2, view);
            }
        });
        int i11 = this.f81370n;
        if (i11 != 0) {
            this.f81375s.setText(i11);
        } else if (!TextUtils.isEmpty(this.f81371o)) {
            this.f81375s.setText(this.f81371o);
        }
        this.f81376t.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.timepicker.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                g.f(this.f81351a, view);
            }
        });
        int i12 = this.f81372p;
        if (i12 != 0) {
            this.f81376t.setText(i12);
        } else if (!TextUtils.isEmpty(this.f81373q)) {
            this.f81376t.setText(this.f81373q);
        }
        H();
        this.f81374r.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.timepicker.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                g.g(this.f81352a, view);
            }
        });
        return viewGroup2;
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f81365i = null;
        this.f81363g = null;
        this.f81364h = null;
        TimePickerView timePickerView = this.f81361e;
        if (timePickerView != null) {
            timePickerView.n0(null);
            this.f81361e = null;
        }
    }

    @Override // androidx.fragment.app.o, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(@o0 DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnDismissListener> it = this.f81360d.iterator();
        while (it.hasNext()) {
            it.next().onDismiss(dialogInterface);
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public void onSaveInstanceState(@o0 Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("TIME_PICKER_TIME_MODEL", this.f81378v);
        bundle.putInt("TIME_PICKER_INPUT_MODE", this.f81377u);
        bundle.putInt("TIME_PICKER_TITLE_RES", this.f81368l);
        bundle.putCharSequence("TIME_PICKER_TITLE_TEXT", this.f81369m);
        bundle.putInt("TIME_PICKER_POSITIVE_BUTTON_TEXT_RES", this.f81370n);
        bundle.putCharSequence("TIME_PICKER_POSITIVE_BUTTON_TEXT", this.f81371o);
        bundle.putInt("TIME_PICKER_NEGATIVE_BUTTON_TEXT_RES", this.f81372p);
        bundle.putCharSequence("TIME_PICKER_NEGATIVE_BUTTON_TEXT", this.f81373q);
        bundle.putInt("TIME_PICKER_OVERRIDE_THEME_RES_ID", this.f81379w);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@o0 View view, @q0 Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (this.f81365i instanceof p) {
            view.postDelayed(new Runnable() { // from class: com.google.android.material.timepicker.f
                @Override // java.lang.Runnable
                public final void run() {
                    g.h(this.f81353a);
                }
            }, 100L);
        }
    }

    public void p() {
        this.f81358b.clear();
    }

    public void q() {
        this.f81357a.clear();
    }

    @g0(from = 0, to = 23)
    public int r() {
        return this.f81378v.f81335b % 24;
    }

    public int s() {
        return this.f81377u;
    }

    @Override // androidx.fragment.app.o
    public void setCancelable(boolean z10) {
        super.setCancelable(z10);
        H();
    }

    @g0(from = 0, to = 59)
    public int t() {
        return this.f81378v.f81336c;
    }

    @q0
    j w() {
        return this.f81363g;
    }

    public boolean z(@o0 DialogInterface.OnCancelListener onCancelListener) {
        return this.f81359c.remove(onCancelListener);
    }
}