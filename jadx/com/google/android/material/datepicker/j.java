package com.google.android.material.datepicker;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.annotation.c1;
import androidx.annotation.h1;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.u0;
import androidx.appcompat.widget.e2;
import androidx.core.view.accessibility.b0;
import androidx.core.view.y1;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import k5.a;

/* JADX INFO: compiled from: MaterialCalendar.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public final class j<S> extends w<S> {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int f79090x = 3;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @h1
    private int f79093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    private DateSelector<S> f79094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @q0
    private CalendarConstraints f79095d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @q0
    private DayViewDecorator f79096e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @q0
    private Month f79097f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private m f79098g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.google.android.material.datepicker.b f79099h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private RecyclerView f79100i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private RecyclerView f79101j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f79102k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private View f79103l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private View f79104m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private View f79105n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private MaterialButton f79106o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private AccessibilityManager f79107p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @q0
    private androidx.recyclerview.widget.a0 f79108q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f79109r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f79085s = "THEME_RES_ID_KEY";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f79086t = "GRID_SELECTOR_KEY";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f79087u = "CALENDAR_CONSTRAINTS_KEY";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f79088v = "DAY_VIEW_DECORATOR_KEY";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f79089w = "CURRENT_MONTH_KEY";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @m1
    static final Object f79091y = "MONTHS_VIEW_GROUP_TAG";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @m1
    static final Object f79092z = "NAVIGATION_PREV_TAG";

    @m1
    static final Object A = "NAVIGATION_NEXT_TAG";

    @m1
    static final Object B = "SELECTOR_TOGGLE_TAG";

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ u f79110a;

        a(u uVar) {
            this.f79110a = uVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int iB2 = j.this.B().B2();
            this.f79110a.j(2);
            j.this.H(this.f79110a.d(iB2 + 1));
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ u f79112a;

        b(u uVar) {
            this.f79112a = uVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int iE2 = j.this.B().E2();
            this.f79112a.j(1);
            j.this.H(this.f79112a.d(iE2 - 1));
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f79114a;

        c(int i10) {
            this.f79114a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            j.this.f79101j.F2(this.f79114a);
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class d extends androidx.core.view.a {
        d() {
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, @o0 b0 b0Var) {
            super.onInitializeAccessibilityNodeInfo(view, b0Var);
            b0Var.m1(null);
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class e extends x {
        final /* synthetic */ int P;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Context context, int i10, boolean z10, int i11) {
            super(context, i10, z10);
            this.P = i11;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        protected void o2(@o0 RecyclerView.a0 a0Var, @o0 int[] iArr) {
            if (this.P == 0) {
                iArr[0] = j.this.f79101j.getWidth();
                iArr[1] = j.this.f79101j.getWidth();
            } else {
                iArr[0] = j.this.f79101j.getHeight();
                iArr[1] = j.this.f79101j.getHeight();
            }
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class f implements n {
        f() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.material.datepicker.j.n
        public void a(long j10) {
            if (j.this.f79095d.g().v0(j10)) {
                j.this.f79094c.w2(j10);
                Iterator<v<S>> it = j.this.f79223a.iterator();
                while (it.hasNext()) {
                    it.next().b(j.this.f79094c.R1());
                }
                j.this.f79101j.t0().notifyDataSetChanged();
                if (j.this.f79100i != null) {
                    j.this.f79100i.t0().notifyDataSetChanged();
                }
            }
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class g implements o {
        g() {
        }

        @Override // com.google.android.material.datepicker.j.o
        public boolean a() {
            return j.this.C(true);
        }

        @Override // com.google.android.material.datepicker.j.o
        public boolean b() {
            return j.this.C(false);
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class h extends androidx.core.view.a {
        h() {
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, @o0 b0 b0Var) {
            super.onInitializeAccessibilityNodeInfo(view, b0Var);
            b0Var.Z1(false);
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class i extends RecyclerView.o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Calendar f79120a = z.x();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Calendar f79121b = z.y(null);

        i() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.o
        public void onDraw(@o0 Canvas canvas, @o0 RecyclerView recyclerView, @o0 RecyclerView.a0 a0Var) {
            if ((recyclerView.t0() instanceof a0) && (recyclerView.M0() instanceof GridLayoutManager)) {
                a0 a0Var2 = (a0) recyclerView.t0();
                GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.M0();
                ArrayList arrayList = (ArrayList) j.this.f79094c.A3();
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    androidx.core.util.p pVar = (androidx.core.util.p) obj;
                    Object obj2 = pVar.f43661a;
                    if (obj2 != null && pVar.f43662b != null) {
                        this.f79120a.setTimeInMillis(((Long) obj2).longValue());
                        this.f79121b.setTimeInMillis(((Long) pVar.f43662b).longValue());
                        int iD = a0Var2.d(this.f79120a.get(1));
                        int iD2 = a0Var2.d(this.f79121b.get(1));
                        View viewO = gridLayoutManager.O(iD);
                        View viewO2 = gridLayoutManager.O(iD2);
                        int iH3 = iD / gridLayoutManager.H3();
                        int iH32 = iD2 / gridLayoutManager.H3();
                        for (int i11 = iH3; i11 <= iH32; i11++) {
                            View viewO3 = gridLayoutManager.O(gridLayoutManager.H3() * i11);
                            if (viewO3 != null) {
                                int top = viewO3.getTop() + j.this.f79099h.f79061d.f();
                                int bottom = viewO3.getBottom() - j.this.f79099h.f79061d.b();
                                canvas.drawRect((i11 != iH3 || viewO == null) ? 0 : (viewO.getWidth() / 2) + viewO.getLeft(), top, (i11 != iH32 || viewO2 == null) ? recyclerView.getWidth() : (viewO2.getWidth() / 2) + viewO2.getLeft(), bottom, j.this.f79099h.f79065h);
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.j$j, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MaterialCalendar.java */
    class C0835j extends androidx.core.view.a {
        C0835j() {
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, @o0 b0 b0Var) {
            super.onInitializeAccessibilityNodeInfo(view, b0Var);
            b0Var.b(new b0.a(16, j.this.f79105n.getVisibility() == 0 ? j.this.getString(a.m.B1) : j.this.getString(a.m.f105939y1)));
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class k extends RecyclerView.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ u f79124a;

        k(u uVar) {
            this.f79124a = uVar;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public void onScrollStateChanged(@o0 RecyclerView recyclerView, int i10) {
            int iW0;
            if (i10 != 0 || j.this.f79108q == null) {
                return;
            }
            View viewH = j.this.f79108q.h(j.this.B());
            if (viewH != null && (iW0 = recyclerView.w0(viewH)) != -1) {
                j.this.f79097f = this.f79124a.d(iW0);
                j.this.f79106o.setText(this.f79124a.e(iW0));
                j.this.N(iW0);
            }
            j.this.M();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public void onScrolled(@o0 RecyclerView recyclerView, int i10, int i11) {
            int iB2 = i10 < 0 ? j.this.B().B2() : j.this.B().E2();
            if (j.this.f79108q == null) {
                j.this.f79097f = this.f79124a.d(iB2);
            }
            j.this.f79106o.setText(this.f79124a.e(iB2));
            j.this.N(iB2);
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class l implements View.OnClickListener {
        l() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            j.this.K();
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    enum m {
        DAY,
        YEAR
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    interface n {
        void a(long j10);
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    interface o {
        boolean a();

        boolean b();
    }

    private static int A(@o0 Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(a.f.Ff) + resources.getDimensionPixelOffset(a.f.Hf) + resources.getDimensionPixelSize(a.f.Gf);
        int dimensionPixelSize = resources.getDimensionPixelSize(a.f.qf);
        int i10 = s.f79198g;
        return dimensionPixelOffset + dimensionPixelSize + (resources.getDimensionPixelOffset(a.f.Ef) * (i10 - 1)) + (resources.getDimensionPixelSize(a.f.lf) * i10) + resources.getDimensionPixelOffset(a.f.f3if);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean C(boolean z10) {
        Month month;
        if (this.f79109r) {
            return false;
        }
        if (this.f79101j.T0() != 0) {
            return true;
        }
        u uVar = (u) this.f79101j.t0();
        if (uVar == null || (month = this.f79097f) == null) {
            return false;
        }
        int iF = uVar.f(month) + (z10 ? 1 : -1);
        if (iF < 0 || iF >= uVar.getItemCount()) {
            return false;
        }
        uVar.j(z10 ? 2 : 1);
        H(uVar.d(iF));
        return true;
    }

    @o0
    public static <T> j<T> D(@o0 DateSelector<T> dateSelector, @h1 int i10, @o0 CalendarConstraints calendarConstraints) {
        return E(dateSelector, i10, calendarConstraints, null);
    }

    @o0
    public static <T> j<T> E(@o0 DateSelector<T> dateSelector, @h1 int i10, @o0 CalendarConstraints calendarConstraints, @q0 DayViewDecorator dayViewDecorator) {
        j<T> jVar = new j<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i10);
        bundle.putParcelable("GRID_SELECTOR_KEY", dateSelector);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", calendarConstraints);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", dayViewDecorator);
        bundle.putParcelable("CURRENT_MONTH_KEY", calendarConstraints.l());
        jVar.setArguments(bundle);
        return jVar;
    }

    private void F(int i10) {
        this.f79101j.post(new c(i10));
    }

    private void J() {
        y1.I1(this.f79101j, new h());
    }

    private void L(@q0 View view) {
        if (view == null) {
            return;
        }
        m mVar = this.f79098g;
        if (mVar == m.YEAR) {
            y1.L1(view, getString(a.m.f105885g1));
        } else if (mVar == m.DAY) {
            y1.L1(view, getString(a.m.f105882f1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M() {
        u uVar = (u) this.f79101j.t0();
        if (uVar == null || this.f79109r) {
            return;
        }
        uVar.k(this.f79097f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N(int i10) {
        View view = this.f79103l;
        if (view != null) {
            view.setEnabled(i10 + 1 < this.f79101j.t0().getItemCount());
        }
        View view2 = this.f79102k;
        if (view2 != null) {
            view2.setEnabled(i10 - 1 >= 0);
        }
    }

    private void u(@o0 View view, @o0 u uVar) {
        MaterialButton materialButton = (MaterialButton) view.findViewById(a.h.X0);
        this.f79106o = materialButton;
        materialButton.setTag(B);
        y1.I1(this.f79106o, new C0835j());
        View viewFindViewById = view.findViewById(a.h.Z0);
        this.f79102k = viewFindViewById;
        viewFindViewById.setTag(f79092z);
        e2.a(this.f79102k, getString(a.m.f105888h1));
        View viewFindViewById2 = view.findViewById(a.h.Y0);
        this.f79103l = viewFindViewById2;
        viewFindViewById2.setTag(A);
        e2.a(this.f79103l, getString(a.m.f105876d1));
        this.f79104m = view.findViewById(a.h.f105692i1);
        this.f79105n = view.findViewById(a.h.f105657b1);
        I(m.DAY);
        this.f79106o.setText(this.f79097f.h());
        this.f79101j.u(new k(uVar));
        this.f79106o.setOnClickListener(new l());
        this.f79103l.setOnClickListener(new a(uVar));
        this.f79102k.setOnClickListener(new b(uVar));
        N(uVar.f(this.f79097f));
    }

    @o0
    private RecyclerView.o v() {
        return new i();
    }

    @u0
    static int z(@o0 Context context) {
        return context.getResources().getDimensionPixelSize(a.f.lf);
    }

    @o0
    LinearLayoutManager B() {
        return (LinearLayoutManager) this.f79101j.M0();
    }

    void G() {
        MaterialButton materialButton = this.f79106o;
        if (materialButton != null) {
            materialButton.sendAccessibilityEvent(8);
        }
    }

    void H(Month month) {
        u uVar = (u) this.f79101j.t0();
        int iF = uVar.f(month);
        AccessibilityManager accessibilityManager = this.f79107p;
        if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
            int iF2 = iF - uVar.f(this.f79097f);
            boolean z10 = Math.abs(iF2) > 3;
            boolean z11 = iF2 > 0;
            this.f79097f = month;
            if (z10 && z11) {
                this.f79101j.d2(iF - 3);
                F(iF);
            } else if (z10) {
                this.f79101j.d2(iF + 3);
                F(iF);
            } else {
                F(iF);
            }
        } else {
            this.f79097f = month;
            this.f79101j.d2(iF);
        }
        M();
        N(iF);
    }

    void I(m mVar) {
        this.f79098g = mVar;
        if (mVar == m.YEAR) {
            this.f79100i.M0().V1(((a0) this.f79100i.t0()).d(this.f79097f.f79021c));
            this.f79104m.setVisibility(0);
            this.f79105n.setVisibility(8);
            this.f79102k.setVisibility(8);
            this.f79103l.setVisibility(8);
            return;
        }
        if (mVar == m.DAY) {
            this.f79104m.setVisibility(8);
            this.f79105n.setVisibility(0);
            this.f79102k.setVisibility(0);
            this.f79103l.setVisibility(0);
            H(this.f79097f);
        }
    }

    void K() {
        m mVar = this.f79098g;
        m mVar2 = m.YEAR;
        if (mVar == mVar2) {
            I(m.DAY);
        } else if (mVar == m.DAY) {
            I(mVar2);
        }
        L(getView());
    }

    @Override // com.google.android.material.datepicker.w
    public boolean e(@o0 v<S> vVar) {
        return this.f79223a.add(vVar);
    }

    @Override // com.google.android.material.datepicker.w
    @q0
    public DateSelector<S> g() {
        return this.f79094c;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@q0 Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f79093b = bundle.getInt("THEME_RES_ID_KEY");
        this.f79094c = (DateSelector) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.f79095d = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f79096e = (DayViewDecorator) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.f79097f = (Month) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    @o0
    public View onCreateView(@o0 LayoutInflater layoutInflater, @q0 ViewGroup viewGroup, @q0 Bundle bundle) {
        int i10;
        int i11;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getContext(), this.f79093b);
        this.f79099h = new com.google.android.material.datepicker.b(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        this.f79107p = (AccessibilityManager) requireContext().getSystemService("accessibility");
        Month monthN = this.f79095d.n();
        boolean zG = com.google.android.material.datepicker.o.G(contextThemeWrapper, R.attr.windowFullscreen);
        this.f79109r = zG;
        if (zG) {
            i10 = a.k.f105825d0;
            i11 = 1;
        } else {
            i10 = a.k.Y;
            i11 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i10, viewGroup, false);
        viewInflate.setMinimumHeight(A(requireContext()));
        GridView gridView = (GridView) viewInflate.findViewById(a.h.f105662c1);
        y1.I1(gridView, new d());
        int iJ = this.f79095d.j();
        gridView.setAdapter((ListAdapter) (iJ > 0 ? new com.google.android.material.datepicker.i(iJ) : new com.google.android.material.datepicker.i()));
        gridView.setNumColumns(monthN.f79022d);
        gridView.setEnabled(false);
        this.f79101j = (RecyclerView) viewInflate.findViewById(a.h.f105677f1);
        this.f79101j.p2(new e(getContext(), i11, false, i11));
        this.f79101j.setTag(f79091y);
        u uVar = new u(contextThemeWrapper, this.f79094c, this.f79095d, this.f79096e, new f(), new g());
        this.f79101j.f2(uVar);
        int integer = contextThemeWrapper.getResources().getInteger(a.i.Z);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(a.h.f105692i1);
        this.f79100i = recyclerView;
        if (recyclerView != null) {
            recyclerView.l2(true);
            this.f79100i.p2(new GridLayoutManager((Context) contextThemeWrapper, integer, 1, false));
            this.f79100i.f2(new a0(this));
            this.f79100i.q(new i());
        }
        if (!this.f79109r) {
            androidx.recyclerview.widget.a0 a0Var = new androidx.recyclerview.widget.a0();
            this.f79108q = a0Var;
            a0Var.b(this.f79101j);
        }
        if (viewInflate.findViewById(a.h.X0) != null) {
            u(viewInflate, uVar);
        }
        this.f79101j.d2(uVar.f(this.f79097f));
        J();
        L(viewInflate);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(@o0 Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f79093b);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.f79094c);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f79095d);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.f79096e);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f79097f);
    }

    @q0
    CalendarConstraints w() {
        return this.f79095d;
    }

    com.google.android.material.datepicker.b x() {
        return this.f79099h;
    }

    @q0
    Month y() {
        return this.f79097f;
    }
}