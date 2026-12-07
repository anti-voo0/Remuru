package com.google.android.material.datepicker;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.c1;
import androidx.annotation.g1;
import androidx.annotation.h1;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.appcompat.widget.e2;
import androidx.compose.foundation.text.u4;
import androidx.core.view.d1;
import androidx.core.view.o3;
import androidx.core.view.y1;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w0;
import com.google.android.material.datepicker.CalendarConstraints;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.g0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import k5.a;

/* JADX INFO: compiled from: MaterialDatePicker.java */
/* JADX INFO: loaded from: classes4.dex */
public class o<S> extends androidx.fragment.app.o {
    public static final int B2 = 0;
    public static final int C2 = 1;
    private Button A;
    private boolean B;

    @q0
    private CharSequence C;

    @q0
    private CharSequence D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedHashSet<p<? super S>> f79138a = new LinkedHashSet<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LinkedHashSet<View.OnClickListener> f79139b = new LinkedHashSet<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final LinkedHashSet<DialogInterface.OnCancelListener> f79140c = new LinkedHashSet<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final LinkedHashSet<DialogInterface.OnDismissListener> f79141d = new LinkedHashSet<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @h1
    private int f79142e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @q0
    private DateSelector<S> f79143f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private w<S> f79144g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @q0
    private CalendarConstraints f79145h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @q0
    private DayViewDecorator f79146i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private j<S> f79147j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @g1
    private int f79148k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private CharSequence f79149l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f79150m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f79151n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @g1
    private int f79152o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private CharSequence f79153p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @g1
    private int f79154q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private CharSequence f79155r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @g1
    private int f79156s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private CharSequence f79157t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @g1
    private int f79158u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private CharSequence f79159v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private TextView f79160w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private TextView f79161x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private CheckableImageButton f79162y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @q0
    private com.google.android.material.shape.k f79163z;
    private static final String Q1 = "NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY";

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static final String f79131p0 = "NEGATIVE_BUTTON_TEXT_KEY";

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private static final String f79132p1 = "NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY";

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private static final String f79133p2 = "INPUT_MODE_KEY";
    private static final String E = "OVERRIDE_THEME_RES_ID";
    private static final String F = "DATE_SELECTOR_KEY";
    private static final String G = "CALENDAR_CONSTRAINTS_KEY";
    private static final String H = "DAY_VIEW_DECORATOR_KEY";
    private static final String I = "TITLE_TEXT_RES_ID_KEY";
    private static final String L = "TITLE_TEXT_KEY";
    private static final String M = "POSITIVE_BUTTON_TEXT_RES_ID_KEY";
    private static final String Q = "POSITIVE_BUTTON_TEXT_KEY";
    private static final String X = "POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY";
    private static final String Y = "POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY";
    private static final String Z = "NEGATIVE_BUTTON_TEXT_RES_ID_KEY";

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private static final String f79135x2 = "TEXT_INPUT_FRAGMENT_TAG";

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    private static final String f79134w2 = "CALENDAR_FRAGMENT_TAG";

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    static final Object f79136y2 = "CONFIRM_BUTTON_TAG";

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    static final Object f79137z2 = "CANCEL_BUTTON_TAG";
    static final Object A2 = "TOGGLE_BUTTON_TAG";

    /* JADX INFO: compiled from: MaterialDatePicker.java */
    class a implements d1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f79164a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f79165b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f79166c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f79167d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f79168e;

        a(int i10, View view, int i11, int i12, int i13) {
            this.f79164a = i10;
            this.f79165b = view;
            this.f79166c = i11;
            this.f79167d = i12;
            this.f79168e = i13;
        }

        @Override // androidx.core.view.d1
        public o3 onApplyWindowInsets(View view, o3 o3Var) {
            androidx.core.graphics.m mVarF = o3Var.f(519);
            if (this.f79164a >= 0) {
                this.f79165b.getLayoutParams().height = this.f79164a + mVarF.f43021b;
                View view2 = this.f79165b;
                view2.setLayoutParams(view2.getLayoutParams());
            }
            View view3 = this.f79165b;
            view3.setPadding(this.f79166c + mVarF.f43020a, this.f79167d + mVarF.f43021b, this.f79168e + mVarF.f43022c, view3.getPaddingBottom());
            return o3Var;
        }
    }

    /* JADX INFO: compiled from: MaterialDatePicker.java */
    class b extends v<S> {
        b() {
        }

        @Override // com.google.android.material.datepicker.v
        public void a() {
            o.this.A.setEnabled(false);
        }

        @Override // com.google.android.material.datepicker.v
        public void b(S s10) {
            o oVar = o.this;
            oVar.O(oVar.u());
            o.this.A.setEnabled(o.this.r().I1());
        }
    }

    /* JADX INFO: compiled from: MaterialDatePicker.java */
    public static final class c<S> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final DateSelector<S> f79171a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        CalendarConstraints f79173c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @q0
        DayViewDecorator f79174d;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f79172b = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f79175e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        CharSequence f79176f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f79177g = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        CharSequence f79178h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f79179i = 0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        CharSequence f79180j = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f79181k = 0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        CharSequence f79182l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f79183m = 0;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        CharSequence f79184n = null;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        @q0
        S f79185o = null;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f79186p = 0;

        private c(DateSelector<S> dateSelector) {
            this.f79171a = dateSelector;
        }

        private Month b() {
            if (!((ArrayList) this.f79171a.N1()).isEmpty()) {
                Month monthC = Month.c(((Long) ((ArrayList) this.f79171a.N1()).iterator().next()).longValue());
                if (f(monthC, this.f79173c)) {
                    return monthC;
                }
            }
            Month monthD = Month.d();
            return f(monthD, this.f79173c) ? monthD : this.f79173c.n();
        }

        @c1({c1.a.LIBRARY_GROUP})
        @o0
        public static <S> c<S> c(@o0 DateSelector<S> dateSelector) {
            return new c<>(dateSelector);
        }

        @o0
        public static c<Long> d() {
            return new c<>(new SingleDateSelector());
        }

        @o0
        public static c<androidx.core.util.p<Long, Long>> e() {
            return new c<>(new RangeDateSelector());
        }

        private static boolean f(Month month, CalendarConstraints calendarConstraints) {
            return month.compareTo(calendarConstraints.n()) >= 0 && month.compareTo(calendarConstraints.h()) <= 0;
        }

        @o0
        public o<S> a() {
            if (this.f79173c == null) {
                this.f79173c = new CalendarConstraints.b().a();
            }
            if (this.f79175e == 0) {
                this.f79175e = this.f79171a.Q();
            }
            S s10 = this.f79185o;
            if (s10 != null) {
                this.f79171a.m1(s10);
            }
            if (this.f79173c.l() == null) {
                this.f79173c.r(b());
            }
            return o.D(this);
        }

        @o0
        @y5.a
        public c<S> g(CalendarConstraints calendarConstraints) {
            this.f79173c = calendarConstraints;
            return this;
        }

        @o0
        @y5.a
        public c<S> h(@q0 DayViewDecorator dayViewDecorator) {
            this.f79174d = dayViewDecorator;
            return this;
        }

        @o0
        @y5.a
        public c<S> i(int i10) {
            this.f79186p = i10;
            return this;
        }

        @o0
        @y5.a
        public c<S> j(@g1 int i10) {
            this.f79183m = i10;
            this.f79184n = null;
            return this;
        }

        @o0
        @y5.a
        public c<S> k(@q0 CharSequence charSequence) {
            this.f79184n = charSequence;
            this.f79183m = 0;
            return this;
        }

        @o0
        @y5.a
        public c<S> l(@g1 int i10) {
            this.f79181k = i10;
            this.f79182l = null;
            return this;
        }

        @o0
        @y5.a
        public c<S> m(@q0 CharSequence charSequence) {
            this.f79182l = charSequence;
            this.f79181k = 0;
            return this;
        }

        @o0
        @y5.a
        public c<S> n(@g1 int i10) {
            this.f79179i = i10;
            this.f79180j = null;
            return this;
        }

        @o0
        @y5.a
        public c<S> o(@q0 CharSequence charSequence) {
            this.f79180j = charSequence;
            this.f79179i = 0;
            return this;
        }

        @o0
        @y5.a
        public c<S> p(@g1 int i10) {
            this.f79177g = i10;
            this.f79178h = null;
            return this;
        }

        @o0
        @y5.a
        public c<S> q(@q0 CharSequence charSequence) {
            this.f79178h = charSequence;
            this.f79177g = 0;
            return this;
        }

        @o0
        @y5.a
        public c<S> r(S s10) {
            this.f79185o = s10;
            return this;
        }

        @o0
        @y5.a
        public c<S> s(@q0 SimpleDateFormat simpleDateFormat) {
            this.f79171a.B1(simpleDateFormat);
            return this;
        }

        @o0
        @y5.a
        public c<S> t(@h1 int i10) {
            this.f79172b = i10;
            return this;
        }

        @o0
        @y5.a
        public c<S> u(@g1 int i10) {
            this.f79175e = i10;
            this.f79176f = null;
            return this;
        }

        @o0
        @y5.a
        public c<S> v(@q0 CharSequence charSequence) {
            this.f79176f = charSequence;
            this.f79175e = 0;
            return this;
        }
    }

    /* JADX INFO: compiled from: MaterialDatePicker.java */
    @c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface d {
    }

    static boolean A(@o0 Context context) {
        return G(context, R.attr.windowFullscreen);
    }

    private boolean B() {
        return getResources().getConfiguration().orientation == 2;
    }

    static boolean C(@o0 Context context) {
        return G(context, a.c.f104672ra);
    }

    @o0
    static <S> o<S> D(@o0 c<S> cVar) {
        o<S> oVar = new o<>();
        Bundle bundle = new Bundle();
        bundle.putInt("OVERRIDE_THEME_RES_ID", cVar.f79172b);
        bundle.putParcelable("DATE_SELECTOR_KEY", cVar.f79171a);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", cVar.f79173c);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", cVar.f79174d);
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", cVar.f79175e);
        bundle.putCharSequence("TITLE_TEXT_KEY", cVar.f79176f);
        bundle.putInt("INPUT_MODE_KEY", cVar.f79186p);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", cVar.f79177g);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", cVar.f79178h);
        bundle.putInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", cVar.f79179i);
        bundle.putCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY", cVar.f79180j);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", cVar.f79181k);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", cVar.f79182l);
        bundle.putInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", cVar.f79183m);
        bundle.putCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY", cVar.f79184n);
        oVar.setArguments(bundle);
        return oVar;
    }

    static boolean G(@o0 Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(com.google.android.material.resources.b.m(context, a.c.J8, j.class.getCanonicalName()).data, new int[]{i10});
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z10;
    }

    private void L() {
        int iY = y(requireContext());
        String str = this.f79151n == 1 ? "TEXT_INPUT_FRAGMENT_TAG" : "CALENDAR_FRAGMENT_TAG";
        Fragment fragmentW0 = getChildFragmentManager().w0(str);
        j<S> jVarE = fragmentW0 instanceof w ? (w<S>) ((w) fragmentW0) : null;
        if (jVarE == null) {
            if (this.f79151n == 1) {
                jVarE = r.i(r(), iY, this.f79145h);
            } else {
                jVarE = j.E(r(), iY, this.f79145h, this.f79146i);
                this.f79147j = jVarE;
            }
        }
        this.f79144g = jVarE;
        jVarE.e(new b());
        P();
        O(u());
        w0 w0VarW = getChildFragmentManager().w();
        w0VarW.D(a.h.f105667d1, this.f79144g, str);
        w0VarW.s();
    }

    public static long M() {
        return Month.d().f79024f;
    }

    public static long N() {
        return z.v().getTimeInMillis();
    }

    private void P() {
        this.f79160w.setText((this.f79151n == 1 && B()) ? this.D : this.C);
    }

    private void Q(@o0 CheckableImageButton checkableImageButton) {
        this.f79162y.setContentDescription(this.f79151n == 1 ? checkableImageButton.getContext().getString(a.m.f105933w1) : checkableImageButton.getContext().getString(a.m.f105942z1));
    }

    private void R(@o0 CheckableImageButton checkableImageButton) {
        e2.a(this.f79162y, this.f79151n == 1 ? checkableImageButton.getContext().getString(a.m.f105936x1) : checkableImageButton.getContext().getString(a.m.A1));
    }

    public static /* synthetic */ void e(o oVar, View view) {
        oVar.A.setEnabled(oVar.r().I1());
        oVar.f79162y.toggle();
        oVar.f79151n = oVar.f79151n == 1 ? 0 : 1;
        oVar.Q(oVar.f79162y);
        oVar.R(oVar.f79162y);
        oVar.L();
    }

    @o0
    private static Drawable p(Context context) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, e.a.b(context, a.g.f105591g0));
        stateListDrawable.addState(new int[0], e.a.b(context, a.g.f105597i0));
        return stateListDrawable;
    }

    private void q(Window window) {
        if (this.B) {
            return;
        }
        View viewFindViewById = requireView().findViewById(a.h.f105686h0);
        com.google.android.material.internal.e.b(window, true, g0.j(viewFindViewById), null);
        int paddingTop = viewFindViewById.getPaddingTop();
        y1.l2(viewFindViewById, new a(viewFindViewById.getLayoutParams().height, viewFindViewById, viewFindViewById.getPaddingLeft(), paddingTop, viewFindViewById.getPaddingRight()));
        this.B = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public DateSelector<S> r() {
        if (this.f79143f == null) {
            this.f79143f = (DateSelector) getArguments().getParcelable("DATE_SELECTOR_KEY");
        }
        return this.f79143f;
    }

    @q0
    private static CharSequence s(@q0 CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        String[] strArrSplit = TextUtils.split(String.valueOf(charSequence), "\n");
        return strArrSplit.length > 1 ? strArrSplit[0] : charSequence;
    }

    private String t() {
        return r().G2(requireContext());
    }

    private static int w(@o0 Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(a.f.jf);
        int i10 = Month.d().f79022d;
        return u4.a(i10, 1, resources.getDimensionPixelOffset(a.f.Df), (resources.getDimensionPixelSize(a.f.pf) * i10) + (dimensionPixelOffset * 2));
    }

    private int y(Context context) {
        int i10 = this.f79142e;
        return i10 != 0 ? i10 : r().c0(context);
    }

    private void z(Context context) {
        this.f79162y.setTag(A2);
        this.f79162y.setImageDrawable(p(context));
        this.f79162y.setChecked(this.f79151n != 0);
        y1.I1(this.f79162y, null);
        Q(this.f79162y);
        R(this.f79162y);
        this.f79162y.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.datepicker.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                o.e(this.f79128a, view);
            }
        });
    }

    public void E(@o0 View view) {
        Iterator<View.OnClickListener> it = this.f79139b.iterator();
        while (it.hasNext()) {
            it.next().onClick(view);
        }
        dismiss();
    }

    public void F(@o0 View view) {
        Iterator<p<? super S>> it = this.f79138a.iterator();
        while (it.hasNext()) {
            it.next().a(x());
        }
        dismiss();
    }

    public boolean H(DialogInterface.OnCancelListener onCancelListener) {
        return this.f79140c.remove(onCancelListener);
    }

    public boolean I(DialogInterface.OnDismissListener onDismissListener) {
        return this.f79141d.remove(onDismissListener);
    }

    public boolean J(View.OnClickListener onClickListener) {
        return this.f79139b.remove(onClickListener);
    }

    public boolean K(p<? super S> pVar) {
        return this.f79138a.remove(pVar);
    }

    @m1
    void O(String str) {
        this.f79161x.setContentDescription(t());
        this.f79161x.setText(str);
    }

    public boolean h(DialogInterface.OnCancelListener onCancelListener) {
        return this.f79140c.add(onCancelListener);
    }

    public boolean i(DialogInterface.OnDismissListener onDismissListener) {
        return this.f79141d.add(onDismissListener);
    }

    public boolean j(View.OnClickListener onClickListener) {
        return this.f79139b.add(onClickListener);
    }

    public boolean k(p<? super S> pVar) {
        return this.f79138a.add(pVar);
    }

    public void l() {
        this.f79140c.clear();
    }

    public void m() {
        this.f79141d.clear();
    }

    public void n() {
        this.f79139b.clear();
    }

    public void o() {
        this.f79138a.clear();
    }

    @Override // androidx.fragment.app.o, android.content.DialogInterface.OnCancelListener
    public final void onCancel(@o0 DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnCancelListener> it = this.f79140c.iterator();
        while (it.hasNext()) {
            it.next().onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public final void onCreate(@q0 Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f79142e = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.f79143f = (DateSelector) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f79145h = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f79146i = (DayViewDecorator) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.f79148k = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.f79149l = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.f79151n = bundle.getInt("INPUT_MODE_KEY");
        this.f79152o = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f79153p = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
        this.f79154q = bundle.getInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.f79155r = bundle.getCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        this.f79156s = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f79157t = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
        this.f79158u = bundle.getInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.f79159v = bundle.getCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        CharSequence text = this.f79149l;
        if (text == null) {
            text = requireContext().getResources().getText(this.f79148k);
        }
        this.C = text;
        this.D = s(text);
    }

    @Override // androidx.fragment.app.o
    @o0
    public final Dialog onCreateDialog(@q0 Bundle bundle) {
        Dialog dialog = new Dialog(requireContext(), y(requireContext()));
        Context context = dialog.getContext();
        this.f79150m = G(context, R.attr.windowFullscreen);
        this.f79163z = new com.google.android.material.shape.k(context, null, a.c.J8, a.n.Nj);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, a.o.E6, a.c.J8, a.n.Nj);
        int color = typedArrayObtainStyledAttributes.getColor(a.o.G6, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f79163z.m0(context);
        this.f79163z.D0(ColorStateList.valueOf(color));
        this.f79163z.C0(dialog.getWindow().getDecorView().getElevation());
        return dialog;
    }

    @Override // androidx.fragment.app.Fragment
    @o0
    public final View onCreateView(@o0 LayoutInflater layoutInflater, @q0 ViewGroup viewGroup, @q0 Bundle bundle) {
        View viewInflate = layoutInflater.inflate(this.f79150m ? a.k.f105839k0 : a.k.f105837j0, viewGroup);
        Context context = viewInflate.getContext();
        if (this.f79150m) {
            viewInflate.findViewById(a.h.f105667d1).setLayoutParams(new LinearLayout.LayoutParams(w(context), -2));
        } else {
            viewInflate.findViewById(a.h.f105672e1).setLayoutParams(new LinearLayout.LayoutParams(w(context), -1));
        }
        TextView textView = (TextView) viewInflate.findViewById(a.h.f105735s1);
        this.f79161x = textView;
        textView.setAccessibilityLiveRegion(1);
        this.f79162y = (CheckableImageButton) viewInflate.findViewById(a.h.f105743u1);
        this.f79160w = (TextView) viewInflate.findViewById(a.h.f105759y1);
        z(context);
        this.A = (Button) viewInflate.findViewById(a.h.f105753x);
        if (r().I1()) {
            this.A.setEnabled(true);
        } else {
            this.A.setEnabled(false);
        }
        this.A.setTag(f79136y2);
        CharSequence charSequence = this.f79153p;
        if (charSequence != null) {
            this.A.setText(charSequence);
        } else {
            int i10 = this.f79152o;
            if (i10 != 0) {
                this.A.setText(i10);
            }
        }
        CharSequence charSequence2 = this.f79155r;
        if (charSequence2 != null) {
            this.A.setContentDescription(charSequence2);
        } else if (this.f79154q != 0) {
            this.A.setContentDescription(getContext().getResources().getText(this.f79154q));
        }
        this.A.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.datepicker.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f79129a.F(view);
            }
        });
        Button button = (Button) viewInflate.findViewById(a.h.f105717o);
        button.setTag(f79137z2);
        CharSequence charSequence3 = this.f79157t;
        if (charSequence3 != null) {
            button.setText(charSequence3);
        } else {
            int i11 = this.f79156s;
            if (i11 != 0) {
                button.setText(i11);
            }
        }
        CharSequence charSequence4 = this.f79159v;
        if (charSequence4 != null) {
            button.setContentDescription(charSequence4);
        } else if (this.f79158u != 0) {
            button.setContentDescription(getContext().getResources().getText(this.f79158u));
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.datepicker.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f79130a.E(view);
            }
        });
        return viewInflate;
    }

    @Override // androidx.fragment.app.o, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(@o0 DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnDismissListener> it = this.f79141d.iterator();
        while (it.hasNext()) {
            it.next().onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) getView();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(@o0 Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.f79142e);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f79143f);
        CalendarConstraints.b bVar = new CalendarConstraints.b(this.f79145h);
        j<S> jVar = this.f79147j;
        Month monthY = jVar == null ? null : jVar.y();
        if (monthY != null) {
            bVar.d(monthY.f79024f);
        }
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", bVar.a());
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.f79146i);
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.f79148k);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.f79149l);
        bundle.putInt("INPUT_MODE_KEY", this.f79151n);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.f79152o);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.f79153p);
        bundle.putInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f79154q);
        bundle.putCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f79155r);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.f79156s);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.f79157t);
        bundle.putInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f79158u);
        bundle.putCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f79159v);
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Window window = requireDialog().getWindow();
        if (this.f79150m) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.f79163z);
            q(window);
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(a.f.rf);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.f79163z, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new m5.a(requireDialog(), rect));
        }
        L();
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public void onStop() {
        this.f79144g.f();
        super.onStop();
    }

    public String u() {
        return r().I2(getContext());
    }

    public int v() {
        return this.f79151n;
    }

    @q0
    public final S x() {
        return (S) r().R1();
    }
}