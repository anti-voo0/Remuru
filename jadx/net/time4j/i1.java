package net.time4j;

import androidx.compose.foundation.layout.o9;
import androidx.datastore.preferences.protobuf.m2;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.text.ParsePosition;
import java.util.Collections;
import java.util.GregorianCalendar;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: Weekmodel.java */
/* JADX INFO: loaded from: classes7.dex */
public final class i1 implements Serializable {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f113983l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f113984m = 1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f113985n = 2;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f113986o = 3;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Map<Locale, i1> f113987p = new ConcurrentHashMap();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final i1 f113988q = new i1(g1.MONDAY, 4, g1.SATURDAY, g1.SUNDAY);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final net.time4j.format.a0 f113989r;
    private static final long serialVersionUID = 7794495882610436763L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient g1 f113990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient int f113991b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient g1 f113992c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient g1 f113993d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient net.time4j.c<Integer, l0> f113994e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final transient net.time4j.c<Integer, l0> f113995f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final transient net.time4j.c<Integer, l0> f113996g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final transient net.time4j.c<Integer, l0> f113997h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final transient f0<g1> f113998i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final transient Set<net.time4j.engine.q<?>> f113999j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final transient net.time4j.engine.o<net.time4j.base.a> f114000k;

    /* JADX INFO: compiled from: Weekmodel.java */
    class a implements net.time4j.engine.o<net.time4j.base.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g1 f114001a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g1 f114002b;

        a(g1 g1Var, g1 g1Var2) {
            this.f114001a = g1Var;
            this.f114002b = g1Var2;
        }

        @Override // net.time4j.engine.o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(net.time4j.base.a aVar) {
            g1 g1VarK = g1.k(net.time4j.base.b.c(aVar.l(), aVar.u(), aVar.w()));
            return g1VarK == this.f114001a || g1VarK == this.f114002b;
        }
    }

    /* JADX INFO: compiled from: Weekmodel.java */
    private static class b<T extends net.time4j.engine.r<T>> implements net.time4j.engine.a0<T, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f114004a;

        /* synthetic */ b(d dVar, a aVar) {
            this(dVar);
        }

        /* JADX WARN: Multi-variable type inference failed */
        private net.time4j.engine.q<?> b(T t10, boolean z10) {
            l0 l0Var = (l0) t10.v(l0.f114065o);
            f0<g1> f0VarJ = d.P(this.f114004a).j();
            int iIntValue = p(t10).intValue();
            if (z10) {
                if (iIntValue >= (this.f114004a.a0() ? 52 : 4)) {
                    l0 l0Var2 = (l0) l0Var.J(f0VarJ, t10.p(f0VarJ));
                    if (this.f114004a.a0()) {
                        if (l0Var2.j1() < l0Var.j1()) {
                            return l0.f114074x;
                        }
                    } else if (l0Var2.w() < l0Var.w()) {
                        return l0.f114072v;
                    }
                }
            } else if (iIntValue <= 1) {
                l0 l0Var3 = (l0) l0Var.J(f0VarJ, t10.i(f0VarJ));
                if (this.f114004a.a0()) {
                    if (l0Var3.j1() > l0Var.j1()) {
                        return l0.f114074x;
                    }
                } else if (l0Var3.w() > l0Var.w()) {
                    return l0.f114072v;
                }
            }
            return f0VarJ;
        }

        private int f(l0 l0Var) {
            return this.f114004a.a0() ? net.time4j.base.b.e(l0Var.l()) ? 366 : 365 : net.time4j.base.b.d(l0Var.l(), l0Var.u());
        }

        private int i(l0 l0Var) {
            return q(l0Var, 1);
        }

        private int l(l0 l0Var) {
            return q(l0Var, -1);
        }

        private int o(l0 l0Var) {
            return q(l0Var, 0);
        }

        private int q(l0 l0Var, int i10) {
            int iJ1 = this.f114004a.a0() ? l0Var.j1() : l0Var.w();
            int iE = i1.c((l0Var.k1() - ((long) iJ1)) + 1).e(i1.this);
            int i11 = iE <= 8 - i1.this.h() ? 2 - iE : 9 - iE;
            if (i10 == -1) {
                iJ1 = 1;
            } else if (i10 != 0) {
                if (i10 != 1) {
                    throw new AssertionError(android.support.v4.media.a.a("Unexpected: ", i10));
                }
                iJ1 = f(l0Var);
            }
            return net.time4j.base.c.a(iJ1 - i11, 7) + 1;
        }

        private l0 t(l0 l0Var, int i10) {
            int iQ = q(l0Var, 0);
            if (i10 == iQ) {
                return l0Var;
            }
            return l0Var.K1(l0Var.k1() + ((long) ((i10 - iQ) * 7)));
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> r(T t10) {
            return b(t10, true);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> a(T t10) {
            return b(t10, false);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Integer u(T t10) {
            return Integer.valueOf(q((l0) t10.v(l0.f114065o), 1));
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public Integer v(T t10) {
            return Integer.valueOf(q((l0) t10.v(l0.f114065o), -1));
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public Integer p(T t10) {
            return Integer.valueOf(q((l0) t10.v(l0.f114065o), 0));
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public boolean l(T t10, Integer num) {
            if (num == null) {
                return false;
            }
            int iIntValue = num.intValue();
            l0 l0Var = (l0) t10.v(l0.f114065o);
            return iIntValue >= q(l0Var, -1) && iIntValue <= q(l0Var, 1);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public T o(T t10, Integer num, boolean z10) {
            net.time4j.engine.q<l0> qVar = l0.f114065o;
            l0 l0Var = (l0) t10.v(qVar);
            if (num != null && (z10 || g(t10, num))) {
                return (T) t10.J(qVar, t(l0Var, num.intValue()));
            }
            throw new IllegalArgumentException("Invalid value: " + num + " (context=" + t10 + ")");
        }

        private b(d dVar) {
            this.f114004a = dVar;
        }
    }

    /* JADX INFO: compiled from: Weekmodel.java */
    private static class c<T extends net.time4j.engine.r<T>> implements net.time4j.engine.a0<T, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f114005a;

        /* synthetic */ c(d dVar, a aVar) {
            this(dVar);
        }

        private int b(l0 l0Var) {
            int iJ1 = this.f114005a.a0() ? l0Var.j1() : l0Var.w();
            int i10 = i(l0Var, 0);
            if (i10 > iJ1) {
                return (((iJ1 + j(l0Var, -1)) - i(l0Var, -1)) / 7) + 1;
            }
            int iA = androidx.appcompat.widget.a.a(iJ1, i10, 7, 1);
            if ((iA >= 53 || (!this.f114005a.a0() && iA >= 5)) && i(l0Var, 1) + j(l0Var, 0) <= iJ1) {
                return 1;
            }
            return iA;
        }

        private net.time4j.engine.q<?> c() {
            return d.P(this.f114005a).j();
        }

        private int i(l0 l0Var, int i10) {
            g1 g1VarQ = q(l0Var, i10);
            i1 i1Var = i1.this;
            int iE = g1VarQ.e(i1Var);
            return iE <= 8 - i1Var.h() ? 2 - iE : 9 - iE;
        }

        private int j(l0 l0Var, int i10) {
            if (this.f114005a.a0()) {
                return net.time4j.base.b.e(l0Var.l() + i10) ? 366 : 365;
            }
            int iL = l0Var.l();
            int iU = l0Var.u() + i10;
            if (iU == 0) {
                iL--;
                iU = 12;
            } else if (iU == 13) {
                iL++;
                iU = 1;
            }
            return net.time4j.base.b.d(iL, iU);
        }

        private int l(l0 l0Var) {
            int iJ1 = this.f114005a.a0() ? l0Var.j1() : l0Var.w();
            int i10 = i(l0Var, 0);
            if (i10 > iJ1) {
                return o9.a(i10, j(l0Var, -1), i(l0Var, -1), 7);
            }
            int i11 = i(l0Var, 1) + j(l0Var, 0);
            if (i11 <= iJ1) {
                try {
                    int i12 = i(l0Var, 1);
                    i11 = i(l0Var, 2) + j(l0Var, 1);
                    i10 = i12;
                } catch (RuntimeException unused) {
                    i11 += 7;
                }
            }
            return (i11 - i10) / 7;
        }

        private g1 q(l0 l0Var, int i10) {
            if (this.f114005a.a0()) {
                return g1.k(net.time4j.base.b.c(l0Var.l() + i10, 1, 1));
            }
            int iL = l0Var.l();
            int iU = l0Var.u() + i10;
            if (iU == 0) {
                iL--;
                iU = 12;
            } else if (iU == 13) {
                iL++;
                iU = 1;
            } else if (iU == 14) {
                iL++;
                iU = 2;
            }
            return g1.k(net.time4j.base.b.c(iL, iU, 1));
        }

        private l0 t(l0 l0Var, int i10) {
            int iB = b(l0Var);
            if (i10 == iB) {
                return l0Var;
            }
            return l0Var.K1(l0Var.k1() + ((long) ((i10 - iB) * 7)));
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> r(T t10) {
            return c();
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> a(T t10) {
            return c();
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public Integer u(T t10) {
            return Integer.valueOf(l((l0) t10.v(l0.f114065o)));
        }

        public Integer n(T t10) {
            return 1;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public Integer p(T t10) {
            return Integer.valueOf(b((l0) t10.v(l0.f114065o)));
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public boolean l(T t10, Integer num) {
            if (num == null) {
                return false;
            }
            int iIntValue = num.intValue();
            if (this.f114005a.a0() && iIntValue >= 1 && iIntValue <= 52) {
                return true;
            }
            if (!this.f114005a.a0() || iIntValue == 53) {
                return iIntValue >= 1 && iIntValue <= l((l0) t10.v(l0.f114065o));
            }
            return false;
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ Integer v(Object obj) {
            return 1;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public T o(T t10, Integer num, boolean z10) {
            net.time4j.engine.q<l0> qVar = l0.f114065o;
            l0 l0Var = (l0) t10.v(qVar);
            if (num != null && (z10 || g(t10, num))) {
                return (T) t10.J(qVar, t(l0Var, num.intValue()));
            }
            throw new IllegalArgumentException("Invalid value: " + num + " (context=" + t10 + ")");
        }

        private c(d dVar) {
            this.f114005a = dVar;
        }
    }

    /* JADX INFO: compiled from: Weekmodel.java */
    private class d extends net.time4j.a<Integer> {
        private static final long serialVersionUID = -5936254509996557266L;
        private final int category;

        d(String str, int i10) {
            super(str);
            this.category = i10;
        }

        static i1 P(d dVar) {
            return i1.this;
        }

        private i1 W() {
            return i1.this;
        }

        private boolean Z() {
            return this.category >= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean a0() {
            return this.category % 2 == 0;
        }

        private Object readResolve() throws ObjectStreamException {
            i1 i1Var = i1.this;
            int i10 = this.category;
            if (i10 == 0) {
                return i1Var.p();
            }
            if (i10 == 1) {
                return i1Var.o();
            }
            if (i10 == 2) {
                return i1Var.b();
            }
            if (i10 == 3) {
                return i1Var.a();
            }
            throw new InvalidObjectException("Unknown category: " + this.category);
        }

        @Override // net.time4j.engine.e
        protected boolean A(net.time4j.engine.e<?> eVar) {
            return i1.this.equals(i1.this);
        }

        @Override // net.time4j.engine.e
        protected net.time4j.engine.q<?> C() {
            return l0.f114076z;
        }

        @Override // net.time4j.engine.q
        /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
        public Integer y0() {
            return Integer.valueOf(a0() ? 52 : 5);
        }

        @Override // net.time4j.format.d, net.time4j.engine.e, net.time4j.engine.q
        public String S(Locale locale) {
            String str = net.time4j.format.b.f(locale).o().get("L_week");
            return str == null ? name() : str;
        }

        public Integer V() {
            return 1;
        }

        @Override // net.time4j.engine.q
        public /* bridge */ /* synthetic */ Object Y0() {
            return 1;
        }

        @Override // net.time4j.engine.q
        public boolean Z0() {
            return false;
        }

        @Override // net.time4j.engine.q
        public Class<Integer> getType() {
            return Integer.class;
        }

        @Override // net.time4j.engine.e, net.time4j.engine.q
        public char l() {
            int i10 = this.category;
            if (i10 != 0) {
                return i10 != 1 ? (char) 0 : 'W';
            }
            return 'w';
        }

        @Override // net.time4j.engine.q
        public boolean s0() {
            return true;
        }

        @Override // net.time4j.engine.e, net.time4j.engine.q
        public boolean x() {
            return true;
        }

        @Override // net.time4j.engine.e
        protected <T extends net.time4j.engine.r<T>> net.time4j.engine.a0<T, Integer> y(net.time4j.engine.x<T> xVar) {
            a aVar = null;
            if (xVar.R(l0.f114065o)) {
                return Z() ? new b(this, aVar) : new c(this, aVar);
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: Weekmodel.java */
    private static class e<T extends net.time4j.engine.r<T>> implements net.time4j.engine.a0<T, g1> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final f f114006a;

        /* synthetic */ e(f fVar, a aVar) {
            this(fVar);
        }

        private net.time4j.engine.q<?> b(T t10) {
            net.time4j.engine.q<m0> qVar = m0.f114111r;
            if (t10.o(qVar)) {
                return qVar;
            }
            return null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> r(T t10) {
            return b(t10);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> a(T t10) {
            return b(t10);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public g1 u(T t10) {
            l0 l0Var = (l0) t10.v(l0.f114065o);
            return (l0Var.d() + 7) - ((long) l0Var.i1().e(f.P(this.f114006a))) > l0.Y0().y().e() ? g1.FRIDAY : this.f114006a.y0();
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public g1 v(T t10) {
            l0 l0Var = (l0) t10.v(l0.f114065o);
            return (l0Var.d() + 1) - ((long) l0Var.i1().e(f.P(this.f114006a))) < l0.Y0().y().g() ? g1.MONDAY : this.f114006a.Y0();
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public g1 p(T t10) {
            return ((l0) t10.v(l0.f114065o)).i1();
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public boolean l(T t10, g1 g1Var) {
            if (g1Var != null) {
                try {
                    h(t10, g1Var, false);
                    return true;
                } catch (RuntimeException unused) {
                }
            }
            return false;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public T o(T t10, g1 g1Var, boolean z10) {
            if (g1Var == null) {
                throw new IllegalArgumentException("Missing weekday.");
            }
            net.time4j.engine.q<l0> qVar = l0.f114065o;
            l0 l0Var = (l0) t10.v(qVar);
            long jK1 = l0Var.k1();
            g1 g1VarC = i1.c(jK1);
            if (g1Var == g1VarC) {
                return t10;
            }
            return (T) t10.J(qVar, l0Var.K1((jK1 + ((long) g1Var.e(i1.this))) - ((long) g1VarC.e(i1.this))));
        }

        private e(f fVar) {
            this.f114006a = fVar;
        }
    }

    /* JADX INFO: compiled from: Weekmodel.java */
    private class f extends net.time4j.a<g1> implements f0<g1>, net.time4j.format.l<g1>, net.time4j.format.v<g1> {
        private static final long serialVersionUID = 1945670789283677398L;

        f() {
            super("LOCAL_DAY_OF_WEEK");
        }

        static i1 P(f fVar) {
            return i1.this;
        }

        private net.time4j.format.u Q(net.time4j.engine.d dVar, net.time4j.format.m mVar) {
            return net.time4j.format.b.f((Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT)).r((net.time4j.format.x) dVar.b(net.time4j.format.a.f113525g, net.time4j.format.x.WIDE), mVar);
        }

        private i1 W() {
            return i1.this;
        }

        private Object readResolve() throws ObjectStreamException {
            return i1.this.j();
        }

        @Override // net.time4j.engine.e
        protected boolean A(net.time4j.engine.e<?> eVar) {
            return i1.this.equals(i1.this);
        }

        @Override // net.time4j.engine.e
        protected net.time4j.engine.q<?> C() {
            return l0.f114073w;
        }

        @Override // net.time4j.engine.e, java.util.Comparator
        /* JADX INFO: renamed from: F0 */
        public int compare(net.time4j.engine.p pVar, net.time4j.engine.p pVar2) {
            int iE = ((g1) pVar.v(this)).e(i1.this);
            int iE2 = ((g1) pVar2.v(this)).e(i1.this);
            if (iE < iE2) {
                return -1;
            }
            return iE == iE2 ? 0 : 1;
        }

        @Override // net.time4j.format.v
        public void J0(net.time4j.engine.p pVar, Appendable appendable, net.time4j.engine.d dVar) throws IOException {
            appendable.append(Q(dVar, (net.time4j.format.m) dVar.b(net.time4j.format.a.f113526h, net.time4j.format.m.FORMAT)).g((Enum) pVar.v(this)));
        }

        @Override // net.time4j.format.l
        public boolean L0(net.time4j.engine.r<?> rVar, int i10) {
            for (g1 g1Var : g1.values()) {
                if (g1Var.e(i1.this) == i10) {
                    rVar.J(this, g1Var);
                    return true;
                }
            }
            return false;
        }

        @Override // net.time4j.engine.q
        /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
        public g1 y0() {
            return i1.this.f().i(6);
        }

        @Override // net.time4j.format.d, net.time4j.engine.e, net.time4j.engine.q
        public String S(Locale locale) {
            String str = net.time4j.format.b.f(locale).o().get("L_weekday");
            return str == null ? name() : str;
        }

        @Override // net.time4j.engine.q
        /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
        public g1 Y0() {
            return i1.this.f();
        }

        @Override // net.time4j.format.l
        /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
        public int d0(g1 g1Var) {
            return g1Var.e(i1.this);
        }

        @Override // net.time4j.engine.q
        public boolean Z0() {
            return false;
        }

        @Override // net.time4j.format.v
        /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
        public g1 z(CharSequence charSequence, ParsePosition parsePosition, net.time4j.engine.d dVar) {
            int index = parsePosition.getIndex();
            net.time4j.engine.c<net.time4j.format.m> cVar = net.time4j.format.a.f113526h;
            net.time4j.format.m mVar = net.time4j.format.m.FORMAT;
            net.time4j.format.m mVar2 = (net.time4j.format.m) dVar.b(cVar, mVar);
            g1 g1Var = (g1) Q(dVar, mVar2).d(charSequence, parsePosition, g1.class, dVar);
            if (g1Var != null || !((Boolean) dVar.b(net.time4j.format.a.f113529k, Boolean.TRUE)).booleanValue()) {
                return g1Var;
            }
            parsePosition.setErrorIndex(-1);
            parsePosition.setIndex(index);
            if (mVar2 == mVar) {
                mVar = net.time4j.format.m.STANDALONE;
            }
            return (g1) Q(dVar, mVar).d(charSequence, parsePosition, g1.class, dVar);
        }

        @Override // net.time4j.format.l
        /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
        public int E(g1 g1Var, net.time4j.engine.p pVar, net.time4j.engine.d dVar) {
            return X(g1Var);
        }

        @Override // net.time4j.f0
        /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
        public q<l0> O(g1 g1Var) {
            return new h0(this, 9, g1Var);
        }

        @Override // net.time4j.f0
        /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
        public q<l0> G(g1 g1Var) {
            return new h0(this, 11, g1Var);
        }

        @Override // net.time4j.f0
        /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
        public q<l0> H0(g1 g1Var) {
            return new h0(this, 10, g1Var);
        }

        @Override // net.time4j.f0
        /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
        public q<l0> C0(g1 g1Var) {
            return new h0(this, 12, g1Var);
        }

        @Override // net.time4j.engine.q
        public Class<g1> getType() {
            return g1.class;
        }

        @Override // net.time4j.engine.e, net.time4j.engine.q
        public char l() {
            return 'e';
        }

        @Override // net.time4j.engine.q
        public boolean s0() {
            return true;
        }

        @Override // net.time4j.engine.e
        protected <T extends net.time4j.engine.r<T>> net.time4j.engine.a0<T, g1> y(net.time4j.engine.x<T> xVar) {
            a aVar = null;
            if (xVar.R(l0.f114065o)) {
                return new e(this, aVar);
            }
            return null;
        }
    }

    static {
        Iterator it = net.time4j.base.d.c().g(net.time4j.format.a0.class).iterator();
        f113989r = it.hasNext() ? (net.time4j.format.a0) it.next() : null;
    }

    private i1(g1 g1Var, int i10, g1 g1Var2, g1 g1Var3) {
        if (g1Var == null) {
            throw new NullPointerException("Missing first day of week.");
        }
        if (i10 < 1 || i10 > 7) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Minimal days in first week out of range: ", i10));
        }
        if (g1Var2 == null) {
            throw new NullPointerException("Missing start of weekend.");
        }
        if (g1Var3 == null) {
            throw new NullPointerException("Missing end of weekend.");
        }
        this.f113990a = g1Var;
        this.f113991b = i10;
        this.f113992c = g1Var2;
        this.f113993d = g1Var3;
        d dVar = new d("WEEK_OF_YEAR", 0);
        this.f113994e = dVar;
        d dVar2 = new d("WEEK_OF_MONTH", 1);
        this.f113995f = dVar2;
        d dVar3 = new d("BOUNDED_WEEK_OF_YEAR", 2);
        this.f113996g = dVar3;
        d dVar4 = new d("BOUNDED_WEEK_OF_MONTH", 3);
        this.f113997h = dVar4;
        f fVar = new f();
        this.f113998i = fVar;
        this.f114000k = new a(g1Var2, g1Var3);
        HashSet hashSet = new HashSet();
        hashSet.add(dVar);
        hashSet.add(dVar2);
        hashSet.add(fVar);
        hashSet.add(dVar3);
        hashSet.add(dVar4);
        this.f113999j = Collections.unmodifiableSet(hashSet);
    }

    static g1 c(long j10) {
        return g1.k(net.time4j.base.c.d(j10 + 5, 7) + 1);
    }

    public static i1 k(Locale locale) {
        if (locale.getCountry().isEmpty()) {
            return f113988q;
        }
        Map<Locale, i1> map = f113987p;
        i1 i1Var = map.get(locale);
        if (i1Var != null) {
            return i1Var;
        }
        net.time4j.format.a0 a0Var = f113989r;
        if (a0Var == null) {
            GregorianCalendar gregorianCalendar = new GregorianCalendar(locale);
            int firstDayOfWeek = gregorianCalendar.getFirstDayOfWeek();
            return l(g1.k(firstDayOfWeek == 1 ? 7 : firstDayOfWeek - 1), gregorianCalendar.getMinimalDaysInFirstWeek());
        }
        i1 i1Var2 = new i1(g1.k(a0Var.d(locale)), a0Var.c(locale), g1.k(a0Var.b(locale)), g1.k(a0Var.a(locale)));
        if (map.size() > 150) {
            map.clear();
        }
        map.put(locale, i1Var2);
        return i1Var2;
    }

    public static i1 l(g1 g1Var, int i10) {
        return m(g1Var, i10, g1.SATURDAY, g1.SUNDAY);
    }

    public static i1 m(g1 g1Var, int i10, g1 g1Var2, g1 g1Var3) {
        return (g1Var == g1.MONDAY && i10 == 4 && g1Var2 == g1.SATURDAY && g1Var3 == g1.SUNDAY) ? f113988q : new i1(g1Var, i10, g1Var2, g1Var3);
    }

    public static i1 n() {
        return k(Locale.getDefault());
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Serialization proxy required.");
    }

    private Object writeReplace() {
        return new SPX(this, 3);
    }

    public net.time4j.c<Integer, l0> a() {
        return this.f113997h;
    }

    public net.time4j.c<Integer, l0> b() {
        return this.f113996g;
    }

    Set<net.time4j.engine.q<?>> d() {
        return this.f113999j;
    }

    public g1 e() {
        return this.f113993d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof i1) {
            i1 i1Var = (i1) obj;
            if (this.f113990a == i1Var.f113990a && this.f113991b == i1Var.f113991b && this.f113992c == i1Var.f113992c && this.f113993d == i1Var.f113993d) {
                return true;
            }
        }
        return false;
    }

    public g1 f() {
        return this.f113990a;
    }

    public g1 g() {
        return this.f113993d.i(1);
    }

    public int h() {
        return this.f113991b;
    }

    public int hashCode() {
        return (this.f113991b * 37) + (this.f113990a.name().hashCode() * 17);
    }

    public g1 i() {
        return this.f113992c;
    }

    @net.time4j.engine.d0(alt = "c", format = "e")
    public f0<g1> j() {
        return this.f113998i;
    }

    @net.time4j.engine.d0(format = "W")
    public net.time4j.c<Integer, l0> o() {
        return this.f113995f;
    }

    @net.time4j.engine.d0(format = "w")
    public net.time4j.c<Integer, l0> p() {
        return this.f113994e;
    }

    public net.time4j.engine.o<net.time4j.base.a> q() {
        return this.f114000k;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        m2.a(i1.class, sb2, "[firstDayOfWeek=");
        sb2.append(this.f113990a);
        sb2.append(",minimalDaysInFirstWeek=");
        sb2.append(this.f113991b);
        sb2.append(",startOfWeekend=");
        sb2.append(this.f113992c);
        sb2.append(",endOfWeekend=");
        sb2.append(this.f113993d);
        sb2.append(']');
        return sb2.toString();
    }
}