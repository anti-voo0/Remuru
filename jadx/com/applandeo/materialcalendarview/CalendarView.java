package com.applandeo.materialcalendarview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.annimon.stream.p;
import com.applandeo.materialcalendarview.exceptions.OutOfDateRangeException;
import com.applandeo.materialcalendarview.extensions.CalendarViewPager;
import com.applandeo.materialcalendarview.n;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class CalendarView extends LinearLayout {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f73519l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f73520m = 1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f73521n = 2;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f73522o = 3;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f73523p = 4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f73524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.applandeo.materialcalendarview.adapters.g f73525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ImageButton f73526c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageButton f73527d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f73528e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f73529f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CalendarViewPager f73530g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private z4.f f73531h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final View.OnClickListener f73532i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final View.OnClickListener f73533j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final ViewPager.i f73534k;

    class a implements ViewPager.i {
        a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void a(int i10, float f10, int i11) {
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void b(int i10) {
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void d(int i10) {
            Calendar calendar = (Calendar) CalendarView.this.f73531h.s().clone();
            calendar.add(2, i10);
            if (CalendarView.this.q(calendar, i10)) {
                return;
            }
            CalendarView.this.D(calendar, i10);
        }
    }

    public CalendarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f73532i = new View.OnClickListener() { // from class: com.applandeo.materialcalendarview.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f73555a.r(view);
            }
        };
        this.f73533j = new View.OnClickListener() { // from class: com.applandeo.materialcalendarview.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f73556a.s(view);
            }
        };
        this.f73534k = new a();
        o(context, attributeSet);
        m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D(Calendar calendar, int i10) {
        this.f73528e.setText(z4.i.e(this.f73524a, calendar));
        g(i10);
    }

    private void O(Calendar calendar) {
        z4.i.k(calendar);
        if (this.f73531h.j() == 1) {
            this.f73531h.P0(calendar);
        }
        this.f73531h.s().setTime(calendar.getTime());
        this.f73531h.s().add(2, com.qiniu.android.http.e.F);
        this.f73530g.Y(1200);
    }

    public static /* synthetic */ Calendar a(Calendar calendar) {
        return calendar;
    }

    private void g(int i10) {
        if (i10 > this.f73529f && this.f73531h.H() != null) {
            this.f73531h.H().a();
        }
        if (i10 < this.f73529f && this.f73531h.I() != null) {
            this.f73531h.I().a();
        }
        this.f73529f = i10;
    }

    private void l() {
        z4.a.e(getRootView(), this.f73531h.u());
        z4.a.g(getRootView(), this.f73531h.w());
        z4.a.b(getRootView(), this.f73531h.f());
        z4.a.h(getRootView(), this.f73531h.D());
        z4.a.f(getRootView(), this.f73531h.v());
        z4.a.a(getRootView(), this.f73531h.e());
        z4.a.c(getRootView(), this.f73531h.g(), this.f73531h.s().getFirstDayOfWeek());
        z4.a.i(getRootView(), this.f73531h.L());
        z4.a.j(getRootView(), this.f73531h.O());
        z4.a.d(getRootView(), this.f73531h.t());
        this.f73530g.p0(this.f73531h.W());
        v();
    }

    private void m() {
        com.applandeo.materialcalendarview.adapters.g gVar = new com.applandeo.materialcalendarview.adapters.g(this.f73524a, this.f73531h);
        this.f73525b = gVar;
        this.f73530g.X(gVar);
        this.f73530g.c(this.f73534k);
        O(Calendar.getInstance());
    }

    private void n(TypedArray typedArray) {
        this.f73531h.s0(typedArray.getColor(n.C0780n.P3, 0));
        this.f73531h.t0(typedArray.getColor(n.C0780n.Q3, 0));
        this.f73531h.d0(typedArray.getColor(n.C0780n.H3, 0));
        this.f73531h.f0(typedArray.getColor(n.C0780n.I3, 0));
        this.f73531h.J0(typedArray.getColor(n.C0780n.T3, 0));
        this.f73531h.l0(typedArray.getColor(n.C0780n.L3, 0));
        this.f73531h.g0(typedArray.getColor(n.C0780n.J3, 0));
        this.f73531h.Z0(typedArray.getColor(n.C0780n.Z3, 0));
        this.f73531h.T0(typedArray.getColor(n.C0780n.V3, 0));
        this.f73531h.V0(typedArray.getColor(n.C0780n.X3, 0));
        this.f73531h.U0(typedArray.getColor(n.C0780n.W3, 0));
        this.f73531h.o0(typedArray.getColor(n.C0780n.M3, 0));
        this.f73531h.w0(typedArray.getColor(n.C0780n.R3, 0));
        this.f73531h.i0(typedArray.getInt(n.C0780n.f74269a4, 0));
        this.f73531h.z0(typedArray.getInt(n.C0780n.S3, 0));
        if (typedArray.getBoolean(n.C0780n.K3, false)) {
            this.f73531h.i0(1);
        }
        this.f73531h.q0(typedArray.getBoolean(n.C0780n.N3, this.f73531h.j() == 0));
        this.f73531h.W0(typedArray.getBoolean(n.C0780n.Y3, true));
        this.f73531h.M0(typedArray.getDrawable(n.C0780n.U3));
        this.f73531h.r0(typedArray.getDrawable(n.C0780n.O3));
    }

    private void o(Context context, AttributeSet attributeSet) {
        this.f73524a = context;
        this.f73531h = new z4.f(context);
        ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(n.k.C, this);
        p();
        u(attributeSet);
    }

    private void p() {
        ImageButton imageButton = (ImageButton) findViewById(n.i.W);
        this.f73526c = imageButton;
        imageButton.setOnClickListener(this.f73532i);
        ImageButton imageButton2 = (ImageButton) findViewById(n.i.C0);
        this.f73527d = imageButton2;
        imageButton2.setOnClickListener(this.f73533j);
        this.f73528e = (TextView) findViewById(n.i.J);
        this.f73530g = (CalendarViewPager) findViewById(n.i.D);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean q(Calendar calendar, int i10) {
        if (!this.f73531h.P()) {
            return false;
        }
        if (z4.i.i(this.f73531h.C(), calendar)) {
            this.f73530g.Y(i10 + 1);
            return true;
        }
        if (!z4.i.h(this.f73531h.A(), calendar)) {
            return false;
        }
        this.f73530g.Y(i10 - 1);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r(View view) {
        CalendarViewPager calendarViewPager = this.f73530g;
        calendarViewPager.Y(calendarViewPager.x() + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s(View view) {
        this.f73530g.Y(r2.x() - 1);
    }

    private void u(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, n.C0780n.G3);
        try {
            n(typedArrayObtainStyledAttributes);
            l();
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private void v() {
        if (this.f73531h.r()) {
            this.f73531h.x0(n.k.D);
        } else {
            this.f73531h.x0(n.k.F);
        }
    }

    public void A(Drawable drawable) {
        this.f73531h.r0(drawable);
        z4.a.d(getRootView(), this.f73531h.t());
    }

    public void B(@androidx.annotation.n int i10) {
        this.f73531h.s0(i10);
        z4.a.e(getRootView(), this.f73531h.u());
    }

    public void C(@androidx.annotation.n int i10) {
        this.f73531h.t0(i10);
        z4.a.f(getRootView(), this.f73531h.v());
    }

    public void E(int i10) {
        this.f73531h.u0(i10);
        z4.a.g(getRootView(), this.f73531h.w());
    }

    public void F(List<Calendar> list) {
        this.f73531h.v0(list);
    }

    public void G(Calendar calendar) {
        this.f73531h.y0(calendar);
    }

    public void H(Calendar calendar) {
        this.f73531h.A0(calendar);
    }

    public void I(y4.k kVar) {
        this.f73531h.E0(kVar);
    }

    public void J(y4.j jVar) {
        this.f73531h.F0(jVar);
    }

    public void K(y4.j jVar) {
        this.f73531h.G0(jVar);
    }

    public void L(Drawable drawable) {
        this.f73531h.M0(drawable);
        z4.a.j(getRootView(), this.f73531h.O());
    }

    public void M(List<Calendar> list) {
        this.f73531h.R0(list);
        this.f73525b.l();
    }

    public void N(boolean z10) {
        this.f73531h.W0(z10);
        this.f73530g.p0(this.f73531h.W());
    }

    public void P() {
        CalendarViewPager calendarViewPager = this.f73530g;
        calendarViewPager.Z(calendarViewPager.x() - z4.i.f(z4.i.c(), h()), true);
    }

    public Calendar h() {
        Calendar calendar = (Calendar) this.f73531h.s().clone();
        calendar.set(5, 1);
        calendar.add(2, this.f73530g.x());
        return calendar;
    }

    public Calendar i() {
        return (Calendar) p.K0(this.f73525b.x()).g0(new e()).C().h();
    }

    @Deprecated
    public Calendar j() {
        return i();
    }

    public List<Calendar> k() {
        return p.K0(this.f73525b.x()).g0(new e()).u2(com.annimon.stream.c.h(new f())).Z2();
    }

    public void t(int i10) {
        this.f73531h.e0(i10);
        z4.a.b(getRootView(), this.f73531h.f());
    }

    public void w(Calendar calendar) throws OutOfDateRangeException {
        if (this.f73531h.C() != null && calendar.before(this.f73531h.C())) {
            throw new OutOfDateRangeException("SET DATE EXCEEDS THE MINIMUM DATE");
        }
        if (this.f73531h.A() != null && calendar.after(this.f73531h.A())) {
            throw new OutOfDateRangeException("SET DATE EXCEEDS THE MAXIMUM DATE");
        }
        O(calendar);
        this.f73528e.setText(z4.i.e(this.f73524a, calendar));
        this.f73525b.l();
    }

    public void x(Date date) throws OutOfDateRangeException {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        w(calendar);
    }

    public void y(List<Calendar> list) {
        this.f73531h.n0(list);
    }

    public void z(List<m> list) {
        if (this.f73531h.r()) {
            this.f73531h.p0(list);
            this.f73525b.l();
        }
    }

    public CalendarView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f73532i = new View.OnClickListener() { // from class: com.applandeo.materialcalendarview.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f73555a.r(view);
            }
        };
        this.f73533j = new View.OnClickListener() { // from class: com.applandeo.materialcalendarview.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f73556a.s(view);
            }
        };
        this.f73534k = new a();
        o(context, attributeSet);
        m();
    }

    protected CalendarView(Context context, z4.f fVar) {
        super(context);
        this.f73532i = new View.OnClickListener() { // from class: com.applandeo.materialcalendarview.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f73555a.r(view);
            }
        };
        this.f73533j = new View.OnClickListener() { // from class: com.applandeo.materialcalendarview.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f73556a.s(view);
            }
        };
        this.f73534k = new a();
        this.f73524a = context;
        this.f73531h = fVar;
        ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(n.k.C, this);
        p();
        l();
        m();
    }
}