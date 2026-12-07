package net.time4j;

/* JADX INFO: compiled from: WallTimeOperator.java */
/* JADX INFO: loaded from: classes7.dex */
final class d1 extends q<n0> {
    private final int A;
    private final m0 B;

    d1(int i10, m0 m0Var) {
        super(m0.f114112s, i10);
        if (m0Var == null) {
            throw new NullPointerException("Missing target wall time.");
        }
        this.A = i10;
        this.B = m0Var;
    }

    private n0 j(n0 n0Var) {
        switch (this.A) {
            case 9:
            case 11:
                return n0Var.S(1L, h.DAYS).Q0(this.B);
            case 10:
            case 12:
                return n0Var.Q0(this.B);
            default:
                throw new AssertionError("Unknown: " + this.A);
        }
    }

    private n0 k(n0 n0Var) {
        switch (this.A) {
            case 9:
            case 11:
                return n0Var.Q0(this.B);
            case 10:
            case 12:
                return n0Var.Q(1L, h.DAYS).Q0(this.B);
            default:
                throw new AssertionError("Unknown: " + this.A);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private n0 l(n0 n0Var) {
        l0 l0VarI0 = n0Var.i0();
        switch (this.A) {
            case 9:
            case 11:
                l0 l0Var = (l0) l0VarI0.S(1L, h.DAYS);
                l0Var.getClass();
                return n0.E0(l0Var, m0.f114107p);
            case 10:
            case 12:
                l0VarI0.getClass();
                return n0.E0(l0VarI0, m0.f114107p);
            default:
                throw new AssertionError("Unknown: " + this.A);
        }
    }

    private n0 m(n0 n0Var) {
        switch (this.A) {
            case 9:
                return n0Var.S(1L, h.DAYS);
            case 10:
                return n0Var.Q(1L, h.DAYS);
            case 11:
            case 12:
                return n0Var;
            default:
                throw new AssertionError("Unknown: " + this.A);
        }
    }

    @Override // net.time4j.q
    net.time4j.engine.v<n0> h() {
        return this;
    }

    @Override // net.time4j.engine.v
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public n0 apply(n0 n0Var) {
        m0 m0VarK0 = n0Var.k0();
        return this.B.r(m0VarK0) ? m(n0Var) : this.B.b() == 24 ? l(n0Var) : this.B.compareTo(m0VarK0) > 0 ? k(n0Var) : j(n0Var);
    }
}