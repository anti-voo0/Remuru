package z4;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import com.annimon.stream.function.z0;
import com.applandeo.materialcalendarview.exceptions.UnsupportedMethodsException;
import com.applandeo.materialcalendarview.n;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/* JADX INFO: compiled from: CalendarProperties.java */
/* JADX INFO: loaded from: classes3.dex */
public class f {
    public static final int W = 2401;
    public static final int X = 1200;
    private int A;
    private int B;
    private boolean D;
    private boolean E;
    private boolean F;
    private Drawable G;
    private Drawable H;
    private Calendar J;
    private Calendar K;
    private Calendar L;
    private y4.k M;
    private y4.l N;
    private y4.m O;
    private y4.j P;
    private y4.j Q;
    private Context V;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f119868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f119869b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f119870c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f119871d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f119872e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f119873f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f119874g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f119875h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f119876i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f119877j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f119878k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f119879l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f119880m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f119881n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f119882o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f119883p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f119884q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f119885r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f119886s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f119887t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f119888u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f119889v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f119890w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f119891x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f119892y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f119893z;
    private boolean C = true;
    private Calendar I = i.c();
    private List<com.applandeo.materialcalendarview.m> R = new ArrayList();
    private List<Calendar> S = new ArrayList();
    private List<Calendar> T = new ArrayList();
    private List<p> U = new ArrayList();

    public f(Context context) {
        this.V = context;
    }

    public static /* synthetic */ Calendar a(Calendar calendar) {
        i.k(calendar);
        return calendar;
    }

    public static /* synthetic */ p b(Calendar calendar) {
        i.k(calendar);
        return new p(calendar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean c0(p pVar) {
        return i.b(this.S, pVar.a());
    }

    public static /* synthetic */ Calendar d(Calendar calendar) {
        i.k(calendar);
        return calendar;
    }

    public Calendar A() {
        return this.L;
    }

    public void A0(Calendar calendar) {
        this.K = calendar;
    }

    public int B() {
        return this.f119889v;
    }

    public void B0(int i10) {
        this.f119887t = i10;
    }

    public Calendar C() {
        return this.K;
    }

    public void C0(int i10) {
        this.f119892y = i10;
    }

    public int D() {
        return this.f119887t;
    }

    public void D0(int i10) {
        this.f119893z = i10;
    }

    public int E() {
        return this.f119892y;
    }

    public void E0(y4.k kVar) {
        this.M = kVar;
    }

    public int F() {
        return this.f119893z;
    }

    public void F0(y4.j jVar) {
        this.Q = jVar;
    }

    public y4.k G() {
        return this.M;
    }

    public void G0(y4.j jVar) {
        this.P = jVar;
    }

    public y4.j H() {
        return this.Q;
    }

    public void H0(y4.l lVar) {
        this.N = lVar;
    }

    public y4.j I() {
        return this.P;
    }

    public void I0(y4.m mVar) {
        this.O = mVar;
    }

    public y4.l J() {
        return this.N;
    }

    public void J0(int i10) {
        this.f119880m = i10;
    }

    public y4.m K() {
        return this.O;
    }

    public void K0(int i10) {
        this.f119890w = i10;
    }

    public int L() {
        return this.f119880m;
    }

    public void L0(int i10) {
        this.f119891x = i10;
    }

    public int M() {
        return this.f119890w;
    }

    public void M0(Drawable drawable) {
        this.G = drawable;
    }

    public int N() {
        return this.f119891x;
    }

    public void N0(boolean z10) {
        this.F = z10;
    }

    public Drawable O() {
        return this.G;
    }

    public void O0(int i10) {
        this.f119869b = i10;
    }

    public boolean P() {
        return this.F;
    }

    public void P0(Calendar calendar) {
        Q0(new p(calendar));
    }

    public int Q() {
        return this.f119869b;
    }

    public void Q0(p pVar) {
        this.U.clear();
        this.U.add(pVar);
    }

    public List<p> R() {
        return this.U;
    }

    public void R0(List<Calendar> list) {
        int i10 = this.f119868a;
        if (i10 == 1) {
            throw new UnsupportedMethodsException("ONE_DAY_PICKER DOES NOT SUPPORT MULTIPLE DAYS, USE setDate() METHOD INSTEAD");
        }
        if (i10 == 3 && !i.g(list)) {
            throw new UnsupportedMethodsException("RANGE_PICKER ACCEPTS ONLY CONTINUOUS LIST OF CALENDARS");
        }
        this.U = com.annimon.stream.p.K0(list).g0(new c()).A(new z0() { // from class: z4.d
            @Override // com.annimon.stream.function.z0
            public final boolean test(Object obj) {
                return this.f119867a.c0((p) obj);
            }
        }).Z2();
    }

    public int S() {
        int i10 = this.A;
        return i10 == 0 ? n.g.f73934u0 : i10;
    }

    public void S0(int i10) {
        this.A = i10;
    }

    public int T() {
        int i10 = this.f119872e;
        return i10 == 0 ? androidx.core.content.e.getColor(this.V, n.e.P) : i10;
    }

    public void T0(int i10) {
        this.f119872e = i10;
    }

    public int U() {
        int i10 = this.f119884q;
        return i10 == 0 ? androidx.core.content.e.getColor(this.V, R.color.white) : i10;
    }

    public void U0(int i10) {
        this.f119884q = i10;
    }

    public int V() {
        int i10 = this.f119873f;
        return i10 == 0 ? androidx.core.content.e.getColor(this.V, n.e.P) : i10;
    }

    public void V0(int i10) {
        this.f119873f = i10;
    }

    public boolean W() {
        return this.E;
    }

    public void W0(boolean z10) {
        this.E = z10;
    }

    public int X() {
        int i10 = this.B;
        return i10 == 0 ? n.g.f73934u0 : i10;
    }

    public void X0(int i10) {
        this.B = i10;
    }

    public int Y() {
        return this.f119875h;
    }

    public void Y0(int i10) {
        this.f119875h = i10;
    }

    public int Z() {
        int i10 = this.f119874g;
        return i10 == 0 ? androidx.core.content.e.getColor(this.V, n.e.P) : i10;
    }

    public void Z0(int i10) {
        this.f119874g = i10;
    }

    public boolean a0() {
        return this.A != 0;
    }

    public boolean b0() {
        return this.B != 0;
    }

    public void d0(int i10) {
        this.f119881n = i10;
    }

    public int e() {
        return this.f119881n;
    }

    public void e0(int i10) {
        this.f119888u = i10;
    }

    public int f() {
        return this.f119888u;
    }

    public void f0(int i10) {
        this.f119882o = i10;
    }

    public int g() {
        return this.f119882o;
    }

    public void g0(int i10) {
        this.f119885r = i10;
    }

    public int h() {
        int i10 = this.f119885r;
        return i10 == 0 ? androidx.core.content.e.getColor(this.V, n.e.f73803p0) : i10;
    }

    public void h0(Calendar calendar) {
        this.J = calendar;
    }

    public Calendar i() {
        return this.J;
    }

    public void i0(int i10) {
        this.f119868a = i10;
    }

    public int j() {
        return this.f119868a;
    }

    public void j0(boolean z10) {
        this.C = z10;
    }

    public boolean k() {
        return this.C;
    }

    public void k0(int i10) {
        this.f119885r = i10;
    }

    public int l() {
        int i10 = this.f119885r;
        return i10 == 0 ? androidx.core.content.e.getColor(this.V, n.e.M) : i10;
    }

    public void l0(int i10) {
        this.f119883p = i10;
    }

    public int m() {
        int i10 = this.f119883p;
        return i10 == 0 ? androidx.core.content.e.getColor(this.V, n.e.L) : i10;
    }

    public void m0(int i10) {
        this.f119876i = i10;
    }

    public int n() {
        return this.f119876i;
    }

    public void n0(List<Calendar> list) {
        this.U.removeAll(list);
        this.S = com.annimon.stream.p.K0(list).g0(new b()).Z2();
    }

    public List<Calendar> o() {
        return this.S;
    }

    public void o0(int i10) {
        this.f119878k = i10;
    }

    public int p() {
        int i10 = this.f119878k;
        return i10 == 0 ? androidx.core.content.e.getColor(this.V, n.e.f73803p0) : i10;
    }

    public void p0(List<com.applandeo.materialcalendarview.m> list) {
        this.R = list;
    }

    public List<com.applandeo.materialcalendarview.m> q() {
        return this.R;
    }

    public void q0(boolean z10) {
        this.D = z10;
    }

    public boolean r() {
        return this.D;
    }

    public void r0(Drawable drawable) {
        this.H = drawable;
    }

    public Calendar s() {
        return this.I;
    }

    public void s0(int i10) {
        this.f119870c = i10;
    }

    public Drawable t() {
        return this.H;
    }

    public void t0(int i10) {
        this.f119871d = i10;
    }

    public int u() {
        int i10 = this.f119870c;
        return i10 <= 0 ? i10 : androidx.core.content.e.getColor(this.V, i10);
    }

    public void u0(int i10) {
        this.f119886s = i10;
    }

    public int v() {
        int i10 = this.f119871d;
        return i10 <= 0 ? i10 : androidx.core.content.e.getColor(this.V, i10);
    }

    public void v0(List<Calendar> list) {
        this.T = com.annimon.stream.p.K0(list).g0(new e()).Z2();
    }

    public int w() {
        return this.f119886s;
    }

    public void w0(int i10) {
        this.f119879l = i10;
    }

    public List<Calendar> x() {
        return this.T;
    }

    public void x0(int i10) {
        this.f119877j = i10;
    }

    public int y() {
        int i10 = this.f119879l;
        return i10 == 0 ? androidx.core.content.e.getColor(this.V, n.e.f73803p0) : i10;
    }

    public void y0(Calendar calendar) {
        this.L = calendar;
    }

    public int z() {
        return this.f119877j;
    }

    public void z0(int i10) {
        this.f119889v = i10;
    }
}