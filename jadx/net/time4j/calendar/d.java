package net.time4j.calendar;

import androidx.compose.foundation.layout.o9;
import java.io.ObjectStreamException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import net.time4j.g1;
import net.time4j.i1;

/* JADX INFO: compiled from: CommonElements.java */
/* JADX INFO: loaded from: classes7.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @net.time4j.engine.d0(format = "r")
    public static final net.time4j.engine.q<Integer> f113148a = k0.f113330a;

    /* JADX INFO: compiled from: CommonElements.java */
    private static class b<D extends net.time4j.engine.r<D>> implements net.time4j.engine.a0<D, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C1223d<?> f113149a;

        private net.time4j.engine.q<?> b(D d10, boolean z10) {
            f fVarO0 = f.o0(d10.getClass(), ((C1223d) this.f113149a).model);
            int iO = o(d10, 0);
            net.time4j.engine.b0 b0Var = net.time4j.engine.b0.UTC;
            long jLongValue = ((Long) d10.v(b0Var)).longValue();
            int iS = d10.s(((C1223d) this.f113149a).dayElement);
            if (z10) {
                if (((Integer) d10.p(((C1223d) this.f113149a).dayElement)).intValue() < ((long) iS) + (((Long) d10.J(fVarO0, d10.p(fVarO0)).v(b0Var)).longValue() - jLongValue)) {
                    return ((C1223d) this.f113149a).dayElement;
                }
            } else if (iO <= 1) {
                if (((Integer) d10.i(((C1223d) this.f113149a).dayElement)).intValue() > ((long) iS) - (jLongValue - ((Long) d10.J(fVarO0, d10.i(fVarO0)).v(b0Var)).longValue())) {
                    return ((C1223d) this.f113149a).dayElement;
                }
            }
            return fVarO0;
        }

        private int f(D d10) {
            return o(d10, 1);
        }

        private int j(D d10) {
            return o(d10, -1);
        }

        private int n(D d10) {
            return o(d10, 0);
        }

        private int o(D d10, int i10) {
            int iS = d10.s(((C1223d) this.f113149a).dayElement);
            int iE = d.g((((Long) d10.v(net.time4j.engine.b0.UTC)).longValue() - ((long) iS)) + 1).e(((C1223d) this.f113149a).model);
            int i11 = iE <= 8 - ((C1223d) this.f113149a).model.h() ? 2 - iE : 9 - iE;
            if (i10 == -1) {
                iS = 1;
            } else if (i10 != 0) {
                if (i10 != 1) {
                    throw new AssertionError(android.support.v4.media.a.a("Unexpected: ", i10));
                }
                iS = ((Integer) d10.p(((C1223d) this.f113149a).dayElement)).intValue();
            }
            return net.time4j.base.c.a(iS - i11, 7) + 1;
        }

        private D s(D d10, int i10) {
            int iO = o(d10, 0);
            if (i10 == iO) {
                return d10;
            }
            int i11 = (i10 - iO) * 7;
            net.time4j.engine.b0 b0Var = net.time4j.engine.b0.UTC;
            return (D) d10.I(b0Var, ((Long) d10.v(b0Var)).longValue() + ((long) i11));
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> r(D d10) {
            return b(d10, true);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> a(D d10) {
            return b(d10, false);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Integer u(D d10) {
            return Integer.valueOf(o(d10, 1));
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public Integer v(D d10) {
            return Integer.valueOf(o(d10, -1));
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public Integer p(D d10) {
            return Integer.valueOf(o(d10, 0));
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public boolean l(D d10, Integer num) {
            int iIntValue;
            return num != null && (iIntValue = num.intValue()) >= o(d10, -1) && iIntValue <= o(d10, 1);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public D o(D d10, Integer num, boolean z10) {
            if (num != null && (z10 || l(d10, num))) {
                return (D) s(d10, num.intValue());
            }
            throw new IllegalArgumentException("Invalid value: " + num + " (context=" + d10 + ")");
        }

        private b(C1223d<?> c1223d) {
            this.f113149a = c1223d;
        }
    }

    /* JADX INFO: compiled from: CommonElements.java */
    private static class c<D extends net.time4j.engine.r<D>> implements net.time4j.engine.a0<D, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C1223d<?> f113150a;

        private int b(D d10) {
            int iS = d10.s(((C1223d) this.f113150a).dayElement);
            int i10 = i(d10, 0);
            if (i10 > iS) {
                return (((iS + j(d10, -1)) - i(d10, -1)) / 7) + 1;
            }
            if (i(d10, 1) + j(d10, 0) <= iS) {
                return 1;
            }
            return androidx.appcompat.widget.a.a(iS, i10, 7, 1);
        }

        private net.time4j.engine.q<?> c(Object obj) {
            return new f((Class) obj, ((C1223d) this.f113150a).model);
        }

        private int i(D d10, int i10) {
            g1 g1VarQ = q(d10, i10);
            i1 i1Var = ((C1223d) this.f113150a).model;
            int iE = g1VarQ.e(i1Var);
            return iE <= 8 - i1Var.h() ? 2 - iE : 9 - iE;
        }

        private int j(D d10, int i10) {
            int iS = d10.s(((C1223d) this.f113150a).dayElement);
            if (i10 == -1) {
                net.time4j.engine.q qVar = ((C1223d) this.f113150a).dayElement;
                net.time4j.engine.b0 b0Var = net.time4j.engine.b0.UTC;
                return d.h(qVar, d10.I(b0Var, ((Long) d10.v(b0Var)).longValue() - ((long) iS)));
            }
            if (i10 == 0) {
                return d.h(((C1223d) this.f113150a).dayElement, d10);
            }
            if (i10 != 1) {
                throw new AssertionError(android.support.v4.media.a.a("Unexpected: ", i10));
            }
            int iH = d.h(((C1223d) this.f113150a).dayElement, d10);
            net.time4j.engine.q qVar2 = ((C1223d) this.f113150a).dayElement;
            net.time4j.engine.b0 b0Var2 = net.time4j.engine.b0.UTC;
            return d.h(qVar2, d10.I(b0Var2, ((((Long) d10.v(b0Var2)).longValue() + ((long) iH)) + 1) - ((long) iS)));
        }

        private int l(D d10) {
            int iS = d10.s(((C1223d) this.f113150a).dayElement);
            int i10 = i(d10, 0);
            if (i10 > iS) {
                return o9.a(i10, j(d10, -1), i(d10, -1), 7);
            }
            int i11 = i(d10, 1) + j(d10, 0);
            if (i11 <= iS) {
                try {
                    int i12 = i(d10, 1);
                    net.time4j.engine.b0 b0Var = net.time4j.engine.b0.UTC;
                    i11 = i(d10.I(b0Var, ((Long) d10.v(b0Var)).longValue() + 7), 1) + j(d10, 1);
                    i10 = i12;
                } catch (RuntimeException unused) {
                    i11 += 7;
                }
            }
            return (i11 - i10) / 7;
        }

        private g1 q(D d10, int i10) {
            int iS = d10.s(((C1223d) this.f113150a).dayElement);
            if (i10 == -1) {
                net.time4j.engine.b0 b0Var = net.time4j.engine.b0.UTC;
                long jLongValue = ((Long) d10.v(b0Var)).longValue() - ((long) iS);
                return d.g((jLongValue - ((long) d10.I(b0Var, jLongValue).s(((C1223d) this.f113150a).dayElement))) + 1);
            }
            if (i10 == 0) {
                return d.g((((Long) d10.v(net.time4j.engine.b0.UTC)).longValue() - ((long) iS)) + 1);
            }
            if (i10 != 1) {
                throw new AssertionError(android.support.v4.media.a.a("Unexpected: ", i10));
            }
            return d.g(((((Long) d10.v(net.time4j.engine.b0.UTC)).longValue() + ((long) d.h(((C1223d) this.f113150a).dayElement, d10))) + 1) - ((long) iS));
        }

        private D t(D d10, int i10) {
            int iB = b(d10);
            if (i10 == iB) {
                return d10;
            }
            net.time4j.engine.b0 b0Var = net.time4j.engine.b0.UTC;
            return (D) d10.I(b0Var, ((Long) d10.v(b0Var)).longValue() + ((long) ((i10 - iB) * 7)));
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> r(D d10) {
            return c(d10.getClass());
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> a(D d10) {
            return c(d10.getClass());
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public Integer u(D d10) {
            return Integer.valueOf(l(d10));
        }

        public Integer n(D d10) {
            return 1;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public Integer p(D d10) {
            return Integer.valueOf(b(d10));
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public boolean l(D d10, Integer num) {
            int iIntValue;
            return num != null && (iIntValue = num.intValue()) >= 1 && iIntValue <= l(d10);
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ Integer v(Object obj) {
            return 1;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public D o(D d10, Integer num, boolean z10) {
            int iIntValue = num.intValue();
            if (z10 || l(d10, num)) {
                return (D) t(d10, iIntValue);
            }
            throw new IllegalArgumentException("Invalid value: " + iIntValue + " (context=" + d10 + ")");
        }

        private c(C1223d<?> c1223d) {
            this.f113150a = c1223d;
        }
    }

    /* JADX INFO: renamed from: net.time4j.calendar.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CommonElements.java */
    private static class C1223d<T extends net.time4j.engine.r<T>> extends net.time4j.calendar.service.j<T> {
        private static final long serialVersionUID = -7471192143785466686L;
        private final boolean bounded;
        private final net.time4j.engine.q<Integer> dayElement;
        private final i1 model;

        C1223d(String str, Class<T> cls, int i10, int i11, char c10, i1 i1Var, net.time4j.engine.q<Integer> qVar, boolean z10) {
            super(str, cls, i10, i11, c10);
            if (i1Var == null) {
                throw new NullPointerException("Missing week model.");
            }
            this.model = i1Var;
            this.dayElement = qVar;
            this.bounded = z10;
        }

        static <T extends net.time4j.engine.r<T>> C1223d<T> V(String str, Class<T> cls, int i10, int i11, char c10, i1 i1Var, net.time4j.engine.q<Integer> qVar, boolean z10) {
            return new C1223d<>(str, cls, i10, i11, c10, i1Var, qVar, z10);
        }

        @Override // net.time4j.calendar.service.h, net.time4j.engine.e
        protected boolean A(net.time4j.engine.e<?> eVar) {
            if (super.A(eVar)) {
                C1223d c1223d = (C1223d) C1223d.class.cast(eVar);
                if (this.model.equals(c1223d.model) && this.bounded == c1223d.bounded) {
                    return true;
                }
            }
            return false;
        }

        @Override // net.time4j.calendar.service.j, net.time4j.calendar.service.h, net.time4j.calendar.o0
        public net.time4j.engine.v<T> i() {
            return new g(-7);
        }

        @Override // net.time4j.calendar.service.j, net.time4j.calendar.service.h, net.time4j.calendar.o0
        public net.time4j.engine.v<T> m() {
            return new g(7);
        }

        @Override // net.time4j.calendar.service.h
        protected Object readResolve() throws ObjectStreamException {
            return this;
        }

        @Override // net.time4j.engine.e, net.time4j.engine.q
        public boolean x() {
            return true;
        }

        @Override // net.time4j.engine.e
        protected <D extends net.time4j.engine.r<D>> net.time4j.engine.a0<D, Integer> y(net.time4j.engine.x<D> xVar) {
            if (L().equals(xVar.D())) {
                return this.bounded ? new b(this) : new c(this);
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: CommonElements.java */
    private static class e<T extends net.time4j.engine.r<T>> implements net.time4j.engine.a0<T, g1> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final f<?> f113151a;

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ net.time4j.engine.q a(Object obj) {
            return null;
        }

        public net.time4j.engine.q<?> b(T t10) {
            return null;
        }

        public net.time4j.engine.q<?> c(T t10) {
            return null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public g1 u(T t10) {
            net.time4j.engine.x xVarW = net.time4j.engine.x.W(t10.getClass());
            long jE = t10 instanceof net.time4j.engine.m ? xVarW.A(((net.time4j.engine.m) net.time4j.engine.m.class.cast(t10)).t()).e() : xVarW.y().e();
            long jLongValue = ((Long) t10.v(net.time4j.engine.b0.UTC)).longValue();
            return (jLongValue + 7) - ((long) d.g(jLongValue).e(((f) this.f113151a).model)) > jE ? d.g(jE) : this.f113151a.R();
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public g1 v(T t10) {
            net.time4j.engine.x xVarW = net.time4j.engine.x.W(t10.getClass());
            long jG = t10 instanceof net.time4j.engine.m ? xVarW.A(((net.time4j.engine.m) net.time4j.engine.m.class.cast(t10)).t()).g() : xVarW.y().g();
            long jLongValue = ((Long) t10.v(net.time4j.engine.b0.UTC)).longValue();
            return (jLongValue + 1) - ((long) d.g(jLongValue).e(((f) this.f113151a).model)) < jG ? d.g(jG) : this.f113151a.V();
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public g1 p(T t10) {
            return d.g(((Long) t10.v(net.time4j.engine.b0.UTC)).longValue());
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(T t10, g1 g1Var) {
            if (g1Var != null) {
                try {
                    o(t10, g1Var, false);
                    return true;
                } catch (ArithmeticException | IllegalArgumentException unused) {
                }
            }
            return false;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public T o(T t10, g1 g1Var, boolean z10) {
            net.time4j.engine.b0 b0Var = net.time4j.engine.b0.UTC;
            long jLongValue = ((Long) t10.v(b0Var)).longValue();
            g1 g1VarG = d.g(jLongValue);
            if (g1Var == g1VarG) {
                return t10;
            }
            return (T) t10.I(b0Var, (jLongValue + ((long) g1Var.e(((f) this.f113151a).model))) - ((long) g1VarG.e(((f) this.f113151a).model)));
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ net.time4j.engine.q r(Object obj) {
            return null;
        }

        private e(f<?> fVar) {
            this.f113151a = fVar;
        }
    }

    /* JADX INFO: compiled from: CommonElements.java */
    private static class f<T extends net.time4j.engine.r<T>> extends net.time4j.calendar.service.i<g1, T> {
        private static final long serialVersionUID = 5613494586572932860L;
        private final i1 model;

        f(Class<T> cls, i1 i1Var) {
            super("LOCAL_DAY_OF_WEEK", cls, g1.class, 'e');
            this.model = i1Var;
        }

        static <T extends net.time4j.engine.r<T>> f<T> o0(Class<T> cls, i1 i1Var) {
            return new f<>(cls, i1Var);
        }

        @Override // net.time4j.calendar.service.h, net.time4j.engine.e
        protected boolean A(net.time4j.engine.e<?> eVar) {
            if (!super.A(eVar)) {
                return false;
            }
            return this.model.equals(((f) f.class.cast(eVar)).model);
        }

        @Override // net.time4j.engine.e, java.util.Comparator
        /* JADX INFO: renamed from: F0 */
        public int compare(net.time4j.engine.p pVar, net.time4j.engine.p pVar2) {
            int iE = ((g1) pVar.v(this)).e(this.model);
            int iE2 = ((g1) pVar2.v(this)).e(this.model);
            if (iE < iE2) {
                return -1;
            }
            return iE == iE2 ? 0 : 1;
        }

        @Override // net.time4j.calendar.service.i
        protected boolean b0() {
            return true;
        }

        @Override // net.time4j.calendar.service.i, net.time4j.calendar.service.h, net.time4j.calendar.o0
        public net.time4j.engine.v<T> i() {
            return new g(-1);
        }

        @Override // net.time4j.calendar.service.i, net.time4j.engine.q
        /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public g1 y0() {
            return this.model.f().i(6);
        }

        @Override // net.time4j.calendar.service.i, net.time4j.calendar.service.h, net.time4j.calendar.o0
        public net.time4j.engine.v<T> m() {
            return new g(1);
        }

        @Override // net.time4j.calendar.service.i, net.time4j.engine.q
        /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public g1 Y0() {
            return this.model.f();
        }

        @Override // net.time4j.calendar.service.i
        /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public int d0(g1 g1Var) {
            return g1Var.e(this.model);
        }

        @Override // net.time4j.calendar.service.h
        protected Object readResolve() throws ObjectStreamException {
            return this;
        }

        @Override // net.time4j.engine.e
        protected <D extends net.time4j.engine.r<D>> net.time4j.engine.a0<D, g1> y(net.time4j.engine.x<D> xVar) {
            if (L().equals(xVar.D())) {
                return new e(this);
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: CommonElements.java */
    private static class g<T extends net.time4j.engine.r<T>> implements net.time4j.engine.v<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f113152a;

        g(int i10) {
            this.f113152a = i10;
        }

        @Override // net.time4j.engine.v
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public T apply(T t10) {
            net.time4j.engine.b0 b0Var = net.time4j.engine.b0.UTC;
            return (T) t10.I(b0Var, net.time4j.base.c.f(((Long) t10.v(b0Var)).longValue(), this.f113152a));
        }
    }

    /* JADX INFO: compiled from: CommonElements.java */
    static class h implements net.time4j.engine.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<? extends net.time4j.engine.r> f113153a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final net.time4j.engine.q<Integer> f113154b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final net.time4j.engine.q<Integer> f113155c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final i1 f113156d;

        h(Class<? extends net.time4j.engine.r> cls, net.time4j.engine.q<Integer> qVar, net.time4j.engine.q<Integer> qVar2, i1 i1Var) {
            this.f113153a = cls;
            this.f113154b = qVar;
            this.f113155c = qVar2;
            this.f113156d = i1Var;
        }

        @Override // net.time4j.engine.s
        public net.time4j.engine.r<?> a(net.time4j.engine.r<?> rVar, Locale locale, net.time4j.engine.d dVar) {
            return rVar;
        }

        @Override // net.time4j.engine.s
        public Set<net.time4j.engine.q<?>> b(Locale locale, net.time4j.engine.d dVar) {
            i1 i1VarK = locale.getCountry().isEmpty() ? this.f113156d : i1.k(locale);
            HashSet hashSet = new HashSet();
            hashSet.add(f.o0(this.f113153a, i1VarK));
            hashSet.add(C1223d.V("WEEK_OF_MONTH", this.f113153a, 1, 5, 'W', i1VarK, this.f113154b, false));
            hashSet.add(new C1223d("WEEK_OF_YEAR", this.f113153a, 1, 52, 'w', i1VarK, this.f113155c, false));
            hashSet.add(new C1223d("BOUNDED_WEEK_OF_MONTH", this.f113153a, 1, 5, (char) 0, i1VarK, this.f113154b, true));
            hashSet.add(new C1223d("BOUNDED_WEEK_OF_YEAR", this.f113153a, 1, 52, (char) 0, i1VarK, this.f113155c, true));
            return Collections.unmodifiableSet(hashSet);
        }

        @Override // net.time4j.engine.s
        public boolean c(Class<?> cls) {
            return this.f113153a.equals(cls);
        }

        @Override // net.time4j.engine.s
        public boolean d(net.time4j.engine.q<?> qVar) {
            return false;
        }
    }

    private d() {
    }

    public static <T extends net.time4j.engine.r<T> & net.time4j.engine.h> o0<Integer, T> c(net.time4j.engine.x<T> xVar, i1 i1Var) {
        net.time4j.engine.q<Integer> qVarF = f(xVar, "DAY_OF_MONTH");
        if (qVarF != null) {
            return new C1223d("BOUNDED_WEEK_OF_MONTH", xVar.D(), 1, 5, (char) 0, i1Var, qVarF, true);
        }
        throw new IllegalArgumentException("Cannot derive a rule for given chronology: " + xVar);
    }

    public static <T extends net.time4j.engine.r<T> & net.time4j.engine.h> o0<Integer, T> d(net.time4j.engine.x<T> xVar, i1 i1Var) {
        net.time4j.engine.q<Integer> qVarF = f(xVar, "DAY_OF_YEAR");
        if (qVarF != null) {
            return new C1223d("BOUNDED_WEEK_OF_YEAR", xVar.D(), 1, 52, (char) 0, i1Var, qVarF, true);
        }
        throw new IllegalArgumentException("Cannot derive a rule for given chronology: " + xVar);
    }

    private static void e(net.time4j.engine.x<?> xVar) {
        Object[] enumConstants;
        if (net.time4j.engine.h.class.isAssignableFrom(xVar.D())) {
            for (net.time4j.engine.q<?> qVar : xVar.N()) {
                if (qVar.name().equals("DAY_OF_WEEK") && (enumConstants = qVar.getType().getEnumConstants()) != null && enumConstants.length == 7) {
                    return;
                }
            }
        }
        throw new IllegalArgumentException("No 7-day-week: " + xVar);
    }

    private static <D extends net.time4j.engine.r<D>> net.time4j.engine.q<Integer> f(net.time4j.engine.x<D> xVar, String str) {
        e(xVar);
        Iterator<net.time4j.engine.q<?>> it = xVar.N().iterator();
        while (it.hasNext()) {
            net.time4j.engine.q<Integer> qVar = (net.time4j.engine.q) it.next();
            if (qVar.name().equals(str)) {
                if (qVar.getType() == Integer.class) {
                    return qVar;
                }
                return null;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static g1 g(long j10) {
        return g1.k(net.time4j.base.c.d(j10 + 5, 7) + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <D extends net.time4j.engine.r<D>> int h(net.time4j.engine.q<?> qVar, D d10) {
        return ((Integer) Integer.class.cast(d10.p(qVar))).intValue();
    }

    @net.time4j.engine.d0(alt = "c", format = "e")
    public static <T extends net.time4j.engine.r<T> & net.time4j.engine.h> o0<g1, T> i(net.time4j.engine.x<T> xVar, i1 i1Var) {
        e(xVar);
        return new f(xVar.D(), i1Var);
    }

    @net.time4j.engine.d0(format = "W")
    public static <T extends net.time4j.engine.r<T> & net.time4j.engine.h> o0<Integer, T> j(net.time4j.engine.x<T> xVar, i1 i1Var) {
        net.time4j.engine.q<Integer> qVarF = f(xVar, "DAY_OF_MONTH");
        if (qVarF != null) {
            return new C1223d("WEEK_OF_MONTH", xVar.D(), 1, 5, 'W', i1Var, qVarF, false);
        }
        throw new IllegalArgumentException("Cannot derive a rule for given chronology: " + xVar);
    }

    @net.time4j.engine.d0(format = "w")
    public static <T extends net.time4j.engine.r<T> & net.time4j.engine.h> o0<Integer, T> k(net.time4j.engine.x<T> xVar, i1 i1Var) {
        net.time4j.engine.q<Integer> qVarF = f(xVar, "DAY_OF_YEAR");
        if (qVarF != null) {
            return new C1223d("WEEK_OF_YEAR", xVar.D(), 1, 52, 'w', i1Var, qVarF, false);
        }
        throw new IllegalArgumentException("Cannot derive a rule for given chronology: " + xVar);
    }
}