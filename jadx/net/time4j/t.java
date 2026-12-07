package net.time4j;

/* JADX INFO: compiled from: FullValueOperator.java */
/* JADX INFO: loaded from: classes7.dex */
final class t extends q<m0> {
    static final t B = new t(13);
    static final t C = new t(14);
    static final t D = new t(15);
    static final t E = new t(16);
    private final net.time4j.engine.v<n0> A;

    /* JADX INFO: compiled from: FullValueOperator.java */
    class a implements net.time4j.engine.v<n0> {
        a() {
        }

        @Override // net.time4j.engine.v
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public n0 apply(n0 n0Var) {
            m0 m0VarK = t.this.k(n0Var.k0());
            return m0VarK.b() == 24 ? n0.E0((l0) n0Var.i0().S(1L, h.DAYS), m0.f114107p) : n0Var.Q0(m0VarK);
        }
    }

    private t(int i10) {
        super(m0.f114112s, i10);
        this.A = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public m0 k(m0 m0Var) {
        int iB = m0Var.b();
        int iC = m0Var.c();
        int i10 = 0;
        switch (d()) {
            case 13:
                if (iC >= 30 && (iB = iB + 1) == 25) {
                    iB = 1;
                }
                return m0.f1(iB);
            case 14:
                if (m0Var.q() >= 30) {
                    if (iB == 24) {
                        iB = 0;
                        iC = 1;
                    } else {
                        iC++;
                        if (iC == 60) {
                            iB++;
                            iC = 0;
                        }
                    }
                }
                return m0.g1(iB, iC);
            case 15:
                int i11 = iB + 1;
                return m0.f1(i11 != 25 ? i11 : 1);
            case 16:
                if (iB == 24) {
                    iB = 0;
                    i10 = 1;
                } else {
                    int i12 = iC + 1;
                    if (i12 == 60) {
                        iB++;
                    } else {
                        i10 = i12;
                    }
                }
                return m0.g1(iB, i10);
            default:
                throw new AssertionError("Unknown: " + d());
        }
    }

    @Override // net.time4j.engine.v
    public Object apply(Object obj) {
        return k((m0) obj);
    }

    @Override // net.time4j.q
    net.time4j.engine.v<n0> h() {
        return this.A;
    }

    public m0 j(m0 m0Var) {
        return k(m0Var);
    }
}