package androidx.constraintlayout.core.dsl;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Constraint.java */
/* JADX INFO: loaded from: classes2.dex */
public class c {
    public static final c J = new c("parent");
    static int K = Integer.MIN_VALUE;
    static Map<EnumC0311c, String> L;
    private int A;
    private int B;
    private int C;
    private int D;
    private float E;
    private float F;
    private String[] G;
    private boolean H;
    private boolean I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f38612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f38613b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f38614c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private d f38615d = new d(e.LEFT);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private d f38616e = new d(e.RIGHT);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private g f38617f = new g(h.TOP);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private g f38618g = new g(h.BOTTOM);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private d f38619h = new d(e.START);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private d f38620i = new d(e.END);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private g f38621j = new g(h.BASELINE);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f38622k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f38623l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f38624m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f38625n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f38626o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f38627p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f38628q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f38629r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f38630s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f38631t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f38632u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f38633v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private EnumC0311c f38634w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private EnumC0311c f38635x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private b f38636y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private b f38637z;

    /* JADX INFO: compiled from: Constraint.java */
    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final f f38638a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f38640c;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        a f38639b = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f38641d = Integer.MIN_VALUE;

        a(f fVar) {
            this.f38638a = fVar;
        }

        public void a(StringBuilder sb2) {
            if (this.f38639b != null) {
                sb2.append(this.f38638a.toString().toLowerCase());
                sb2.append(":");
                sb2.append(this);
                sb2.append(",\n");
            }
        }

        public String b() {
            return c.this.f38612a;
        }

        c c() {
            return c.this;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("[");
            if (this.f38639b != null) {
                sb2.append("'");
                sb2.append(this.f38639b.b());
                sb2.append("','");
                sb2.append(this.f38639b.f38638a.toString().toLowerCase());
                sb2.append("'");
            }
            if (this.f38640c != 0) {
                sb2.append(",");
                sb2.append(this.f38640c);
            }
            if (this.f38641d != Integer.MIN_VALUE) {
                if (this.f38640c == 0) {
                    sb2.append(",0,");
                    sb2.append(this.f38641d);
                } else {
                    sb2.append(",");
                    sb2.append(this.f38641d);
                }
            }
            sb2.append("]");
            return sb2.toString();
        }
    }

    /* JADX INFO: compiled from: Constraint.java */
    public enum b {
        SPREAD,
        WRAP,
        PERCENT,
        RATIO,
        RESOLVED
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.core.dsl.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Constraint.java */
    public enum EnumC0311c {
        SPREAD,
        SPREAD_INSIDE,
        PACKED
    }

    /* JADX INFO: compiled from: Constraint.java */
    public class d extends a {
        d(e eVar) {
            super(f.valueOf(eVar.name()));
        }
    }

    /* JADX INFO: compiled from: Constraint.java */
    public enum e {
        LEFT,
        RIGHT,
        START,
        END
    }

    /* JADX INFO: compiled from: Constraint.java */
    public enum f {
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        START,
        END,
        BASELINE
    }

    /* JADX INFO: compiled from: Constraint.java */
    public class g extends a {
        g(h hVar) {
            super(f.valueOf(hVar.name()));
        }
    }

    /* JADX INFO: compiled from: Constraint.java */
    public enum h {
        TOP,
        BOTTOM,
        BASELINE
    }

    static {
        HashMap map = new HashMap();
        L = map;
        map.put(EnumC0311c.SPREAD, "spread");
        L.put(EnumC0311c.SPREAD_INSIDE, "spread_inside");
        L.put(EnumC0311c.PACKED, "packed");
    }

    public c(String str) {
        int i10 = K;
        this.f38622k = i10;
        this.f38623l = i10;
        this.f38624m = Float.NaN;
        this.f38625n = Float.NaN;
        this.f38626o = null;
        this.f38627p = null;
        this.f38628q = Integer.MIN_VALUE;
        this.f38629r = Float.NaN;
        this.f38630s = Integer.MIN_VALUE;
        this.f38631t = Integer.MIN_VALUE;
        this.f38632u = Float.NaN;
        this.f38633v = Float.NaN;
        this.f38634w = null;
        this.f38635x = null;
        this.f38636y = null;
        this.f38637z = null;
        this.A = i10;
        this.B = i10;
        this.C = i10;
        this.D = i10;
        this.E = Float.NaN;
        this.F = Float.NaN;
        this.G = null;
        this.H = false;
        this.I = false;
        this.f38612a = str;
    }

    public EnumC0311c A() {
        return this.f38635x;
    }

    public void A0(int i10) {
        this.A = i10;
    }

    public float B() {
        return this.f38632u;
    }

    public void B0(int i10) {
        this.C = i10;
    }

    public int C() {
        return this.f38622k;
    }

    public void C0(float f10) {
        this.E = f10;
    }

    public b D() {
        return this.f38636y;
    }

    public int E() {
        return this.A;
    }

    public int F() {
        return this.C;
    }

    public float G() {
        return this.E;
    }

    public boolean H() {
        return this.I;
    }

    public boolean I() {
        return this.H;
    }

    public void J(g gVar) {
        K(gVar, 0);
    }

    public void K(g gVar, int i10) {
        L(gVar, i10, Integer.MIN_VALUE);
    }

    public void L(g gVar, int i10, int i11) {
        g gVar2 = this.f38621j;
        gVar2.f38639b = gVar;
        gVar2.f38640c = i10;
        gVar2.f38641d = i11;
    }

    public void M(g gVar) {
        N(gVar, 0);
    }

    public void N(g gVar, int i10) {
        O(gVar, i10, Integer.MIN_VALUE);
    }

    public void O(g gVar, int i10, int i11) {
        g gVar2 = this.f38618g;
        gVar2.f38639b = gVar;
        gVar2.f38640c = i10;
        gVar2.f38641d = i11;
    }

    public void P(d dVar) {
        Q(dVar, 0);
    }

    public void Q(d dVar, int i10) {
        R(dVar, i10, Integer.MIN_VALUE);
    }

    public void R(d dVar, int i10, int i11) {
        d dVar2 = this.f38620i;
        dVar2.f38639b = dVar;
        dVar2.f38640c = i10;
        dVar2.f38641d = i11;
    }

    public void S(d dVar) {
        T(dVar, 0);
    }

    public void T(d dVar, int i10) {
        U(dVar, i10, Integer.MIN_VALUE);
    }

    public void U(d dVar, int i10, int i11) {
        d dVar2 = this.f38615d;
        dVar2.f38639b = dVar;
        dVar2.f38640c = i10;
        dVar2.f38641d = i11;
    }

    public void V(d dVar) {
        W(dVar, 0);
    }

    public void W(d dVar, int i10) {
        X(dVar, i10, Integer.MIN_VALUE);
    }

    public void X(d dVar, int i10, int i11) {
        d dVar2 = this.f38616e;
        dVar2.f38639b = dVar;
        dVar2.f38640c = i10;
        dVar2.f38641d = i11;
    }

    public void Y(d dVar) {
        Z(dVar, 0);
    }

    public void Z(d dVar, int i10) {
        a0(dVar, i10, Integer.MIN_VALUE);
    }

    public void a0(d dVar, int i10, int i11) {
        d dVar2 = this.f38619h;
        dVar2.f38639b = dVar;
        dVar2.f38640c = i10;
        dVar2.f38641d = i11;
    }

    protected void b(StringBuilder sb2, String str, float f10) {
        if (Float.isNaN(f10)) {
            return;
        }
        sb2.append(str);
        sb2.append(":");
        sb2.append(f10);
        sb2.append(",\n");
    }

    public void b0(g gVar) {
        c0(gVar, 0);
    }

    public String c(String[] strArr) {
        StringBuilder sb2 = new StringBuilder("[");
        int i10 = 0;
        while (i10 < strArr.length) {
            sb2.append(i10 == 0 ? "'" : ",'");
            sb2.append(strArr[i10]);
            sb2.append("'");
            i10++;
        }
        sb2.append("]");
        return sb2.toString();
    }

    public void c0(g gVar, int i10) {
        d0(gVar, i10, Integer.MIN_VALUE);
    }

    public g d() {
        return this.f38621j;
    }

    public void d0(g gVar, int i10, int i11) {
        g gVar2 = this.f38617f;
        gVar2.f38639b = gVar;
        gVar2.f38640c = i10;
        gVar2.f38641d = i11;
    }

    public g e() {
        return this.f38618g;
    }

    public void e0(float f10) {
        this.f38629r = f10;
    }

    public float f() {
        return this.f38629r;
    }

    public void f0(String str) {
        this.f38627p = str;
    }

    public String g() {
        return this.f38627p;
    }

    public void g0(int i10) {
        this.f38628q = i10;
    }

    public int h() {
        return this.f38628q;
    }

    public void h0(boolean z10) {
        this.I = z10;
    }

    public String i() {
        return this.f38626o;
    }

    public void i0(boolean z10) {
        this.H = z10;
    }

    public int j() {
        return this.f38630s;
    }

    public void j0(String str) {
        this.f38626o = str;
    }

    public int k() {
        return this.f38631t;
    }

    public void k0(int i10) {
        this.f38630s = i10;
    }

    public d l() {
        return this.f38620i;
    }

    public void l0(int i10) {
        this.f38631t = i10;
    }

    public int m() {
        return this.f38623l;
    }

    public void m0(int i10) {
        this.f38623l = i10;
    }

    public b n() {
        return this.f38637z;
    }

    public void n0(b bVar) {
        this.f38637z = bVar;
    }

    public int o() {
        return this.B;
    }

    public void o0(int i10) {
        this.B = i10;
    }

    public int p() {
        return this.D;
    }

    public void p0(int i10) {
        this.D = i10;
    }

    public float q() {
        return this.F;
    }

    public void q0(float f10) {
        this.F = f10;
    }

    public float r() {
        return this.f38624m;
    }

    public void r0(float f10) {
        this.f38624m = f10;
    }

    public EnumC0311c s() {
        return this.f38634w;
    }

    public void s0(EnumC0311c enumC0311c) {
        this.f38634w = enumC0311c;
    }

    public float t() {
        return this.f38633v;
    }

    public void t0(float f10) {
        this.f38633v = f10;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(android.support.v4.media.c.a(new StringBuilder(), this.f38612a, ":{\n"));
        this.f38615d.a(sb2);
        this.f38616e.a(sb2);
        this.f38617f.a(sb2);
        this.f38618g.a(sb2);
        this.f38619h.a(sb2);
        this.f38620i.a(sb2);
        this.f38621j.a(sb2);
        if (this.f38622k != K) {
            sb2.append("width:");
            sb2.append(this.f38622k);
            sb2.append(",\n");
        }
        if (this.f38623l != K) {
            sb2.append("height:");
            sb2.append(this.f38623l);
            sb2.append(",\n");
        }
        b(sb2, "horizontalBias", this.f38624m);
        b(sb2, "verticalBias", this.f38625n);
        if (this.f38626o != null) {
            sb2.append("dimensionRatio:'");
            sb2.append(this.f38626o);
            sb2.append("',\n");
        }
        if (this.f38627p != null && (!Float.isNaN(this.f38629r) || this.f38628q != Integer.MIN_VALUE)) {
            sb2.append("circular:['");
            sb2.append(this.f38627p);
            sb2.append("'");
            if (!Float.isNaN(this.f38629r)) {
                sb2.append(",");
                sb2.append(this.f38629r);
            }
            if (this.f38628q != Integer.MIN_VALUE) {
                if (Float.isNaN(this.f38629r)) {
                    sb2.append(",0,");
                    sb2.append(this.f38628q);
                } else {
                    sb2.append(",");
                    sb2.append(this.f38628q);
                }
            }
            sb2.append("],\n");
        }
        b(sb2, "verticalWeight", this.f38632u);
        b(sb2, "horizontalWeight", this.f38633v);
        if (this.f38634w != null) {
            sb2.append("horizontalChainStyle:'");
            sb2.append(L.get(this.f38634w));
            sb2.append("',\n");
        }
        if (this.f38635x != null) {
            sb2.append("verticalChainStyle:'");
            sb2.append(L.get(this.f38635x));
            sb2.append("',\n");
        }
        if (this.f38636y != null) {
            int i10 = this.A;
            int i11 = K;
            if (i10 == i11 && this.C == i11) {
                sb2.append("width:'");
                sb2.append(this.f38636y.toString().toLowerCase());
                sb2.append("',\n");
            } else {
                sb2.append("width:{value:'");
                sb2.append(this.f38636y.toString().toLowerCase());
                sb2.append("'");
                if (this.A != K) {
                    sb2.append(",max:");
                    sb2.append(this.A);
                }
                if (this.C != K) {
                    sb2.append(",min:");
                    sb2.append(this.C);
                }
                sb2.append("},\n");
            }
        }
        if (this.f38637z != null) {
            int i12 = this.B;
            int i13 = K;
            if (i12 == i13 && this.D == i13) {
                sb2.append("height:'");
                sb2.append(this.f38637z.toString().toLowerCase());
                sb2.append("',\n");
            } else {
                sb2.append("height:{value:'");
                sb2.append(this.f38637z.toString().toLowerCase());
                sb2.append("'");
                if (this.B != K) {
                    sb2.append(",max:");
                    sb2.append(this.B);
                }
                if (this.D != K) {
                    sb2.append(",min:");
                    sb2.append(this.D);
                }
                sb2.append("},\n");
            }
        }
        if (!Double.isNaN(this.E)) {
            sb2.append("width:'");
            sb2.append((int) this.E);
            sb2.append("%',\n");
        }
        if (!Double.isNaN(this.F)) {
            sb2.append("height:'");
            sb2.append((int) this.F);
            sb2.append("%',\n");
        }
        if (this.G != null) {
            sb2.append("referenceIds:");
            sb2.append(c(this.G));
            sb2.append(",\n");
        }
        if (this.H) {
            sb2.append("constrainedWidth:");
            sb2.append(this.H);
            sb2.append(",\n");
        }
        if (this.I) {
            sb2.append("constrainedHeight:");
            sb2.append(this.I);
            sb2.append(",\n");
        }
        sb2.append("},\n");
        return sb2.toString();
    }

    public d u() {
        return this.f38615d;
    }

    public void u0(String[] strArr) {
        this.G = strArr;
    }

    public String[] v() {
        return this.G;
    }

    public void v0(float f10) {
        this.f38625n = f10;
    }

    public d w() {
        return this.f38616e;
    }

    public void w0(EnumC0311c enumC0311c) {
        this.f38635x = enumC0311c;
    }

    public d x() {
        return this.f38619h;
    }

    public void x0(float f10) {
        this.f38632u = f10;
    }

    public g y() {
        return this.f38617f;
    }

    public void y0(int i10) {
        this.f38622k = i10;
    }

    public float z() {
        return this.f38625n;
    }

    public void z0(b bVar) {
        this.f38636y = bVar;
    }
}