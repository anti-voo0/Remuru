package net.time4j;

/* JADX INFO: compiled from: CalendarOperator.java */
/* JADX INFO: loaded from: classes7.dex */
final class g extends q<l0> {
    static final g B = new g(17);
    static final g C = new g(18);
    static final g D = new g(19);
    static final g E = new g(20);
    static final g F = new g(21);
    static final g G = new g(22);
    private final net.time4j.engine.v<n0> A;

    /* JADX INFO: compiled from: CalendarOperator.java */
    class a implements net.time4j.engine.v<n0> {
        a() {
        }

        @Override // net.time4j.engine.v
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public n0 apply(n0 n0Var) {
            return n0Var.P0(g.this.k(n0Var.i0()));
        }
    }

    private g(int i10) {
        super(l0.f114066p, i10);
        this.A = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public l0 k(l0 l0Var) {
        int iL = l0Var.l();
        int iU = l0Var.u();
        int i10 = 12;
        switch (d()) {
            case 17:
                int i11 = iU + 1;
                if (i11 >= 13) {
                    iL++;
                    i11 = 1;
                }
                return l0.x1(iL, i11, 1);
            case 18:
                s0 s0VarG = e0.n(iU).g();
                int iH = e0.c(s0VarG.h(1)).h();
                if (s0VarG == s0.Q4) {
                    iL++;
                }
                return l0.x1(iL, iH, 1);
            case 19:
                return l0.x1(iL + 1, 1, 1);
            case 20:
                int i12 = iU - 1;
                if (i12 <= 0) {
                    iL--;
                } else {
                    i10 = i12;
                }
                return l0.x1(iL, i10, net.time4j.base.b.d(iL, i10));
            case 21:
                s0 s0VarH = e0.n(iU).g().h(-1);
                int iH2 = e0.b(s0VarH).h();
                return s0VarH == s0.Q4 ? l0.x1(iL - 1, iH2, 31) : s0VarH == s0.Q1 ? l0.x1(iL, iH2, 31) : l0.x1(iL, iH2, 30);
            case 22:
                return l0.x1(iL - 1, 12, 31);
            default:
                throw new AssertionError("Unknown: " + d());
        }
    }

    @Override // net.time4j.engine.v
    public Object apply(Object obj) {
        return k((l0) obj);
    }

    @Override // net.time4j.q
    net.time4j.engine.v<n0> h() {
        return this.A;
    }

    public l0 j(l0 l0Var) {
        return k(l0Var);
    }
}