package net.time4j;

import java.io.InvalidObjectException;
import java.io.Serializable;
import java.text.ParseException;
import java.util.Locale;
import java.util.Map;
import net.time4j.engine.x;

/* JADX INFO: compiled from: AnnualDate.java */
/* JADX INFO: loaded from: classes7.dex */
@net.time4j.format.c("iso8601")
public final class e extends net.time4j.engine.r<e> implements Comparable<e>, net.time4j.engine.i0<e>, net.time4j.format.h, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @net.time4j.engine.d0(alt = "L", format = "M")
    public static final net.time4j.engine.q<e0> f113437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final net.time4j.engine.q<Integer> f113438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @net.time4j.engine.d0(format = "d")
    public static final net.time4j.engine.q<Integer> f113439c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final net.time4j.engine.x<e> f113440d;
    private static final long serialVersionUID = 7510648008819092983L;
    private final int dayOfMonth;
    private final int month;

    /* JADX INFO: compiled from: AnnualDate.java */
    class a implements net.time4j.engine.v<l0> {
        a() {
        }

        @Override // net.time4j.engine.v
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public l0 apply(l0 l0Var) {
            int iL = l0Var.l();
            int iH = e.this.X().h();
            int iW = e.this.w();
            if (iH < l0Var.u() || (iH == l0Var.u() && iW <= l0Var.w())) {
                iL++;
            }
            if (iH == 2 && iW == 29) {
                while (!net.time4j.base.b.e(iL)) {
                    iL++;
                }
            }
            return l0.x1(iL, iH, iW);
        }
    }

    /* JADX INFO: compiled from: AnnualDate.java */
    class b implements net.time4j.engine.v<l0> {
        b() {
        }

        @Override // net.time4j.engine.v
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public l0 apply(l0 l0Var) {
            int iL = l0Var.l();
            int iH = e.this.X().h();
            int iW = e.this.w();
            if (iH < l0Var.u() || (iH == l0Var.u() && iW <= l0Var.w())) {
                iL++;
            }
            if (iH == 2 && iW == 29 && !net.time4j.base.b.e(iL)) {
                iW = 1;
                iH = 3;
            }
            return l0.x1(iL, iH, iW);
        }
    }

    /* JADX INFO: compiled from: AnnualDate.java */
    private static class c implements net.time4j.engine.e0<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f113443a;

        c(boolean z10) {
            this.f113443a = z10;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> r(e eVar) {
            if (this.f113443a) {
                return null;
            }
            return e.f113439c;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> a(e eVar) {
            if (this.f113443a) {
                return null;
            }
            return e.f113439c;
        }

        @Override // net.time4j.engine.e0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public int getInt(e eVar) {
            return this.f113443a ? eVar.dayOfMonth : eVar.month;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Integer u(e eVar) {
            if (this.f113443a) {
                return Integer.valueOf(e.W(eVar.month));
            }
            return 12;
        }

        public Integer i(e eVar) {
            return 1;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Integer p(e eVar) {
            return Integer.valueOf(getInt(eVar));
        }

        @Override // net.time4j.engine.e0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public boolean k(e eVar, int i10) {
            if (i10 < 1) {
                return false;
            }
            return this.f113443a ? i10 <= e.W(eVar.month) : i10 <= 12;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public boolean l(e eVar, Integer num) {
            if (num == null) {
                return false;
            }
            return k(eVar, num.intValue());
        }

        @Override // net.time4j.engine.e0
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public e d(e eVar, int i10, boolean z10) {
            return this.f113443a ? e.f0(eVar.month, i10) : e.f0(i10, Math.min(eVar.dayOfMonth, e.W(i10)));
        }

        @Override // net.time4j.engine.a0
        public e o(e eVar, Integer num, boolean z10) {
            if (num != null) {
                return d(eVar, num.intValue(), z10);
            }
            throw new IllegalArgumentException("Missing new value.");
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ Integer v(Object obj) {
            return 1;
        }
    }

    /* JADX INFO: compiled from: AnnualDate.java */
    private static class d implements net.time4j.engine.u<e> {
        private d() {
        }

        private static String e(Map<String, String> map, String str) {
            if (map.containsKey(str)) {
                return map.get(str);
            }
            if ("F_MMMMd".equals(str)) {
                return e(map, "F_MMMd");
            }
            if ("F_MMMd".equals(str)) {
                return e(map, "F_MMd");
            }
            if ("F_MMd".equals(str)) {
                return e(map, "F_Md");
            }
            return null;
        }

        @Override // net.time4j.engine.u
        public net.time4j.engine.x<?> a() {
            return null;
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public e k(net.time4j.base.e<?> eVar, net.time4j.engine.d dVar) {
            net.time4j.tz.l lVarE0;
            net.time4j.engine.c<net.time4j.tz.k> cVar = net.time4j.format.a.f113522d;
            if (dVar.c(cVar)) {
                lVarE0 = net.time4j.tz.l.c0((net.time4j.tz.k) dVar.a(cVar));
            } else {
                if (!((net.time4j.format.g) dVar.b(net.time4j.format.a.f113524f, net.time4j.format.g.SMART)).a()) {
                    return null;
                }
                lVarE0 = net.time4j.tz.l.e0();
            }
            l0 l0VarK0 = d0.B0(eVar.a()).o1(lVarE0.G()).K0();
            return e.f0(l0VarK0.u(), l0VarK0.w());
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public e d(net.time4j.engine.r<?> rVar, net.time4j.engine.d dVar, boolean z10, boolean z11) {
            int iS = rVar.s(e.f113439c);
            a aVar = null;
            if (iS != Integer.MIN_VALUE) {
                int iS2 = rVar.s(l0.f114071u);
                if (iS2 == Integer.MIN_VALUE) {
                    net.time4j.engine.q<?> qVar = e.f113437a;
                    if (rVar.o(qVar)) {
                        iS2 = ((e0) rVar.v(qVar)).h();
                    }
                }
                if (iS2 != Integer.MIN_VALUE) {
                    if (iS >= 1 && iS <= e.W(iS2)) {
                        if (iS2 >= 1 && iS2 <= 12) {
                            return new e(iS2, iS, aVar);
                        }
                        rVar.J(net.time4j.engine.p0.ERROR_MESSAGE, "Month out of bounds: " + iS2);
                        return null;
                    }
                    rVar.J(net.time4j.engine.p0.ERROR_MESSAGE, "Day-of-month out of bounds: " + iS);
                }
            }
            return null;
        }

        @Override // net.time4j.engine.u
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.p h(e eVar, net.time4j.engine.d dVar) {
            return eVar;
        }

        @Override // net.time4j.engine.u
        public int g() {
            return l0.Y0().g();
        }

        @Override // net.time4j.engine.u
        public net.time4j.engine.g0 p() {
            return net.time4j.engine.g0.f113460a;
        }

        @Override // net.time4j.engine.u
        public String r(net.time4j.engine.z zVar, Locale locale) {
            Map<String, String> mapO = net.time4j.format.b.f(locale).o();
            int iA = zVar.a();
            String strE = e(mapO, iA != 0 ? iA != 1 ? iA != 2 ? iA != 3 ? null : "F_Md" : "F_MMd" : "F_MMMd" : "F_MMMMd");
            return strE == null ? "MM-dd" : strE;
        }

        d(a aVar) {
        }
    }

    /* JADX INFO: renamed from: net.time4j.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AnnualDate.java */
    private static class C1233e implements net.time4j.engine.a0<e, e0> {
        private C1233e() {
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> r(e eVar) {
            return e.f113439c;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> a(e eVar) {
            return e.f113439c;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public e0 u(e eVar) {
            return e0.DECEMBER;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public e0 v(e eVar) {
            return e0.JANUARY;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public e0 p(e eVar) {
            return eVar.X();
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(e eVar, e0 e0Var) {
            return e0Var != null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public e o(e eVar, e0 e0Var, boolean z10) {
            if (e0Var == null) {
                throw new IllegalArgumentException("Missing new value.");
            }
            int iH = e0Var.h();
            return new e(iH, Math.min(eVar.dayOfMonth, e.W(iH)), null);
        }

        C1233e(a aVar) {
        }
    }

    static {
        f0<e0> f0Var = l0.f114070t;
        f113437a = f0Var;
        q0<Integer, l0> q0Var = l0.f114071u;
        f113438b = q0Var;
        q0<Integer, l0> q0Var2 = l0.f114072v;
        f113439c = q0Var2;
        x.a aVarE = x.a.e(e.class, new d());
        aVarE.a(q0Var2, new c(true));
        aVarE.a(f0Var, new C1233e());
        aVarE.a(q0Var, new c(false));
        f113440d = aVarE.c();
    }

    /* synthetic */ e(int i10, int i11, a aVar) {
        this(i10, i11);
    }

    private static void R(int i10, int i11) {
        if (i10 < 1 || i10 > 12) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Month not in range 1-12: ", i10));
        }
        if (i11 < 1 || i11 > W(i10)) {
            throw new IllegalArgumentException("Out of bounds: " + j0(i10, i11));
        }
    }

    public static net.time4j.engine.x<e> S() {
        return f113440d;
    }

    public static e U(net.time4j.base.a aVar) {
        l0 l0VarD1 = l0.d1(aVar);
        return new e(l0VarD1.u(), l0VarD1.w());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int W(int i10) {
        if (i10 != 2) {
            return (i10 == 4 || i10 == 6 || i10 == 9 || i10 == 11) ? 30 : 31;
        }
        return 29;
    }

    public static e d0() {
        return (e) w0.g().f(f113440d);
    }

    public static e f0(int i10, int i11) {
        R(i10, i11);
        return new e(i10, i11);
    }

    public static e g0(e0 e0Var, int i10) {
        return f0(e0Var.h(), i10);
    }

    public static e h0(String str) throws ParseException {
        if (str.length() != 7 || str.charAt(0) != '-' || str.charAt(1) != '-' || str.charAt(4) != '-') {
            throw new ParseException("Not compatible to standard XML-format: ".concat(str), str.length());
        }
        int iI0 = i0(str, 2);
        return new e((iI0 * 10) + i0(str, 3), (i0(str, 5) * 10) + i0(str, 6));
    }

    private static int i0(String str, int i10) throws ParseException {
        char cCharAt = str.charAt(i10);
        if (cCharAt < '0' || cCharAt > '9') {
            throw new ParseException("Digit expected: ".concat(str), i10);
        }
        return cCharAt - '0';
    }

    private static String j0(int i10, int i11) {
        StringBuilder sb2 = new StringBuilder("--");
        if (i10 < 10) {
            sb2.append('0');
        }
        sb2.append(i10);
        sb2.append(org.objectweb.asm.signature.b.f117578c);
        if (i11 < 10) {
            sb2.append('0');
        }
        sb2.append(i11);
        return sb2.toString();
    }

    private Object readResolve() throws InvalidObjectException {
        try {
            R(this.month, this.dayOfMonth);
            return this;
        } catch (IllegalArgumentException e10) {
            throw new InvalidObjectException(e10.getMessage());
        }
    }

    @Override // net.time4j.engine.r
    protected net.time4j.engine.r A() {
        return this;
    }

    public net.time4j.engine.v<l0> O() {
        return new a();
    }

    public net.time4j.engine.v<l0> P() {
        return new b();
    }

    public l0 Q(int i10) {
        return l0.x1(i10, this.month, this.dayOfMonth);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public int compareTo(e eVar) {
        int i10 = this.month;
        int i11 = eVar.month;
        if (i10 < i11) {
            return -1;
        }
        if (i10 > i11) {
            return 1;
        }
        int i12 = this.dayOfMonth;
        int i13 = eVar.dayOfMonth;
        if (i12 < i13) {
            return -1;
        }
        return i12 > i13 ? 1 : 0;
    }

    protected e V() {
        return this;
    }

    public e0 X() {
        return e0.n(this.month);
    }

    @Override // net.time4j.engine.i0
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public boolean n(e eVar) {
        return compareTo(eVar) > 0;
    }

    @Override // net.time4j.engine.i0
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public boolean h(e eVar) {
        return compareTo(eVar) < 0;
    }

    @Override // net.time4j.engine.i0
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public boolean r(e eVar) {
        return compareTo(eVar) == 0;
    }

    public boolean c0(int i10) {
        if (i10 < -999999999 || i10 > 999999999) {
            return false;
        }
        return (this.month == 2 && this.dayOfMonth == 29 && !net.time4j.base.b.e(i10)) ? false : true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.month == eVar.month && this.dayOfMonth == eVar.dayOfMonth) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.month << 16) + this.dayOfMonth;
    }

    public String toString() {
        return j0(this.month, this.dayOfMonth);
    }

    public int w() {
        return this.dayOfMonth;
    }

    @Override // net.time4j.engine.r
    protected net.time4j.engine.x<e> z() {
        return f113440d;
    }

    private e(int i10, int i11) {
        this.month = i10;
        this.dayOfMonth = i11;
    }
}