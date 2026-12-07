package net.time4j;

import androidx.compose.foundation.layout.o9;
import java.io.ObjectStreamException;

/* JADX INFO: compiled from: YOWElement.java */
/* JADX INFO: loaded from: classes7.dex */
final class j1 extends net.time4j.a<Integer> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final net.time4j.engine.o0 f114038f = new c();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final j1 f114039g = new j1("YEAR_OF_WEEKDATE");
    private static final long serialVersionUID = -6907291758376370420L;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient q<l0> f114040d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient q<l0> f114041e;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: YOWElement.java */
    static class b<T extends net.time4j.engine.r<T>> implements net.time4j.engine.a0<T, Integer> {
        private b() {
        }

        private net.time4j.engine.q<?> b() {
            return i1.f113988q.p();
        }

        private static l0 m(l0 l0Var, int i10) {
            int iB0 = j1.b0(i10);
            int iE0 = j1.e0(l0Var);
            long jH = net.time4j.engine.b0.UNIX.h(net.time4j.base.b.j(i10, 1, 1), net.time4j.engine.b0.MODIFIED_JULIAN_DATE) + ((long) (iB0 - 1)) + ((long) ((iE0 - 1) * 7)) + ((long) (l0Var.i1().e(i1.f113988q) - 1));
            if (iE0 == 53) {
                if (o9.a(j1.b0(i10 + 1), net.time4j.base.b.e(i10) ? 366 : 365, iB0, 7) < 53) {
                    jH -= 7;
                }
            }
            return l0Var.K1(jH - 730);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> r(T t10) {
            return i1.f113988q.p();
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> a(T t10) {
            return i1.f113988q.p();
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Integer u(T t10) {
            j1.f114039g.getClass();
            return l0.f114058h;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Integer v(T t10) {
            j1.f114039g.getClass();
            return l0.f114057g;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Integer p(T t10) {
            l0 l0Var = (l0) t10.v(l0.f114065o);
            int iL = l0Var.l();
            int iJ1 = l0Var.j1();
            int iC0 = j1.c0(l0Var, 0);
            if (iC0 > iJ1) {
                iL--;
            } else if (androidx.appcompat.widget.a.a(iJ1, iC0, 7, 1) >= 53 && j1.c0(l0Var, 1) + j1.d0(l0Var, 0) <= iJ1) {
                iL++;
            }
            return Integer.valueOf(iL);
        }

        @Override // net.time4j.engine.a0
        public boolean l(T t10, Integer num) {
            int iIntValue;
            return num != null && (iIntValue = num.intValue()) >= -999999999 && iIntValue <= 999999999;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public T o(T t10, Integer num, boolean z10) {
            if (num == null) {
                throw new IllegalArgumentException("Missing element value.");
            }
            net.time4j.engine.q<l0> qVar = l0.f114065o;
            return (T) t10.J(qVar, m((l0) t10.v(qVar), num.intValue()));
        }

        b(a aVar) {
        }
    }

    /* JADX INFO: compiled from: YOWElement.java */
    private static class c<T extends net.time4j.engine.r<T>> implements net.time4j.engine.o0<T> {
        private c() {
        }

        @Override // net.time4j.engine.o0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public T b(T t10, long j10) {
            if (j10 == 0) {
                return t10;
            }
            int iG = net.time4j.base.c.g(net.time4j.base.c.f(((Integer) t10.v(j1.f114039g)).intValue(), j10));
            net.time4j.engine.q<l0> qVar = l0.f114065o;
            l0 l0Var = (l0) t10.v(qVar);
            int iM1 = l0Var.m1();
            g1 g1VarI1 = l0Var.i1();
            if (iM1 == 53) {
                iM1 = ((Integer) l0.z1(iG, 26, g1VarI1).p(i1.f113988q.p())).intValue();
            }
            return (T) t10.J(qVar, l0.z1(iG, iM1, g1VarI1));
        }

        @Override // net.time4j.engine.o0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public long a(T t10, T t11) {
            net.time4j.engine.q<l0> qVar = l0.f114065o;
            l0 l0Var = (l0) t10.v(qVar);
            l0 l0Var2 = (l0) t11.v(qVar);
            j1 j1Var = j1.f114039g;
            long jIntValue = ((Integer) l0Var2.v(j1Var)).intValue() - ((Integer) l0Var.v(j1Var)).intValue();
            if (jIntValue == 0) {
                return jIntValue;
            }
            int iE0 = j1.e0(l0Var);
            int iE02 = j1.e0(l0Var2);
            if (jIntValue > 0 && iE0 > iE02) {
                jIntValue--;
            } else if (jIntValue < 0 && iE0 < iE02) {
                jIntValue++;
            }
            if (jIntValue == 0 || iE0 != iE02) {
                return jIntValue;
            }
            int iD = l0Var.i1().d();
            int iD2 = l0Var2.i1().d();
            if (jIntValue > 0 && iD > iD2) {
                jIntValue--;
            } else if (jIntValue < 0 && iD < iD2) {
                jIntValue++;
            }
            if (jIntValue == 0 || iD != iD2) {
                return jIntValue;
            }
            net.time4j.engine.q<m0> qVar2 = m0.f114111r;
            if (!t10.o(qVar2) || !t11.o(qVar2)) {
                return jIntValue;
            }
            m0 m0Var = (m0) t10.v(qVar2);
            m0 m0Var2 = (m0) t11.v(qVar2);
            return (jIntValue <= 0 || !m0Var.n(m0Var2)) ? (jIntValue >= 0 || !m0Var.h(m0Var2)) ? jIntValue : jIntValue + 1 : jIntValue - 1;
        }

        c(a aVar) {
        }
    }

    /* JADX INFO: compiled from: YOWElement.java */
    private static class d extends q<l0> {
        private final long A;
        private final net.time4j.engine.v<n0> B;

        /* JADX INFO: compiled from: YOWElement.java */
        class a implements net.time4j.engine.v<n0> {
            a() {
            }

            @Override // net.time4j.engine.v
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public n0 apply(n0 n0Var) {
                return (n0) j1.g0().b(n0Var, d.this.A);
            }
        }

        @Override // net.time4j.q
        net.time4j.engine.v<n0> h() {
            return this.B;
        }

        @Override // net.time4j.engine.v
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public l0 apply(l0 l0Var) {
            return (l0) j1.g0().b(l0Var, this.A);
        }

        private d(long j10) {
            super(j1.f114039g, 8);
            this.A = j10;
            this.B = new a();
        }
    }

    private j1(String str) {
        super(str);
        this.f114040d = new d(-1L);
        this.f114041e = new d(1L);
    }

    static <T extends net.time4j.engine.r<T>> net.time4j.engine.a0<T, Integer> W(Class<T> cls) {
        return new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int b0(int i10) {
        g1 g1VarK = g1.k(net.time4j.base.b.c(i10, 1, 1));
        i1 i1Var = i1.f113988q;
        int iE = g1VarK.e(i1Var);
        return iE <= 8 - i1Var.h() ? 2 - iE : 9 - iE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int c0(l0 l0Var, int i10) {
        return b0(l0Var.l() + i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int d0(l0 l0Var, int i10) {
        return net.time4j.base.b.e(l0Var.l() + i10) ? 366 : 365;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int e0(l0 l0Var) {
        int iJ1 = l0Var.j1();
        int iB0 = b0(l0Var.l());
        if (iB0 > iJ1) {
            return (((iJ1 + d0(l0Var, -1)) - b0(l0Var.l() - 1)) / 7) + 1;
        }
        int iA = androidx.appcompat.widget.a.a(iJ1, iB0, 7, 1);
        if (iA < 53 || b0(l0Var.l() + 1) + d0(l0Var, 0) > iJ1) {
            return iA;
        }
        return 1;
    }

    static <T extends net.time4j.engine.r<T>> net.time4j.engine.o0<T> g0() {
        return f114038f;
    }

    private Object readResolve() throws ObjectStreamException {
        return f114039g;
    }

    @Override // net.time4j.engine.e
    protected boolean K() {
        return true;
    }

    @Override // net.time4j.engine.q
    public Object Y0() {
        return l0.f114057g;
    }

    public Integer Z() {
        return l0.f114058h;
    }

    @Override // net.time4j.engine.q
    public boolean Z0() {
        return false;
    }

    public Integer a0() {
        return l0.f114057g;
    }

    @Override // net.time4j.engine.q
    public Class<Integer> getType() {
        return Integer.class;
    }

    @Override // net.time4j.a, net.time4j.c
    public q<l0> i() {
        return this.f114040d;
    }

    @Override // net.time4j.engine.e, net.time4j.engine.q
    public char l() {
        return 'Y';
    }

    @Override // net.time4j.a, net.time4j.c
    public q<l0> m() {
        return this.f114041e;
    }

    @Override // net.time4j.engine.q
    public boolean s0() {
        return true;
    }

    @Override // net.time4j.engine.q
    public Object y0() {
        return l0.f114058h;
    }
}