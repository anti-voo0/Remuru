package net.time4j;

import java.io.ObjectStreamException;
import net.time4j.engine.ChronoException;

/* JADX INFO: compiled from: WeekdayInMonthElement.java */
/* JADX INFO: loaded from: classes7.dex */
final class h1 extends net.time4j.a<Integer> implements j0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final h1 f113880d = new h1();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f113881e = 5;
    private static final long serialVersionUID = -2378018589067147278L;

    /* JADX INFO: compiled from: WeekdayInMonthElement.java */
    private static class a extends q<l0> {
        private final long A;
        private final g1 B;
        private final net.time4j.engine.v<n0> C;

        /* JADX INFO: renamed from: net.time4j.h1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: WeekdayInMonthElement.java */
        class C1241a implements net.time4j.engine.v<n0> {
            C1241a() {
            }

            @Override // net.time4j.engine.v
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public n0 apply(n0 n0Var) {
                return (n0) a.this.k(n0Var);
            }
        }

        a(int i10, g1 g1Var) {
            super(h1.f113880d, 7);
            if (g1Var == null) {
                throw new NullPointerException("Missing value.");
            }
            this.A = i10;
            this.B = g1Var;
            this.C = new C1241a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public <T extends net.time4j.engine.r<T>> T k(T t10) {
            long jA;
            net.time4j.engine.q<l0> qVar = l0.f114065o;
            if (!t10.o(qVar)) {
                throw new ChronoException("Rule not found for ordinal day of week in month: " + t10);
            }
            l0 l0Var = (l0) t10.v(qVar);
            int iD = this.B.d() - ((g1) l0Var.v(l0.f114073w)).d();
            int iW = l0Var.w() + iD;
            long j10 = this.A;
            if (j10 == 5) {
                jA = ((5 - ((long) (net.time4j.base.c.a(iW - 1, 7) + 1))) * 7) + ((long) iD);
                if (((long) l0Var.w()) + jA > net.time4j.base.b.d(l0Var.l(), l0Var.u())) {
                    jA -= 7;
                }
            } else {
                jA = ((j10 - ((long) (net.time4j.base.c.a(iW - 1, 7) + 1))) * 7) + ((long) iD);
            }
            return (T) t10.J(qVar, (l0) l0Var.S(jA, h.DAYS));
        }

        @Override // net.time4j.q
        net.time4j.engine.v<n0> h() {
            return this.C;
        }

        @Override // net.time4j.engine.v
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public l0 apply(l0 l0Var) {
            return (l0) k(l0Var);
        }
    }

    private h1() {
        super("WEEKDAY_IN_MONTH");
    }

    private q<l0> R(int i10, g1 g1Var) {
        return new a(i10, g1Var);
    }

    private Object readResolve() throws ObjectStreamException {
        return f113880d;
    }

    @Override // net.time4j.engine.e
    protected boolean K() {
        return true;
    }

    @Override // net.time4j.j0
    public q<l0> M(g1 g1Var) {
        return new a(4, g1Var);
    }

    public Integer P() {
        return 5;
    }

    @Override // net.time4j.j0
    public q<l0> P0(g1 g1Var) {
        return new a(3, g1Var);
    }

    public Integer Q() {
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

    @Override // net.time4j.j0
    public q<l0> j(g1 g1Var) {
        return new a(1, g1Var);
    }

    @Override // net.time4j.engine.e, net.time4j.engine.q
    public char l() {
        return 'F';
    }

    @Override // net.time4j.j0
    public q<l0> n(g1 g1Var) {
        return new a(5, g1Var);
    }

    @Override // net.time4j.engine.q
    public boolean s0() {
        return true;
    }

    @Override // net.time4j.j0
    public q<l0> w(g1 g1Var) {
        return new a(2, g1Var);
    }

    @Override // net.time4j.engine.q
    public /* bridge */ /* synthetic */ Object y0() {
        return 5;
    }
}