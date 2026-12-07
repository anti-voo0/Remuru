package net.time4j;

/* JADX INFO: compiled from: TimeOperator.java */
/* JADX INFO: loaded from: classes7.dex */
final class z0 extends q<m0> {
    private final Object A;

    z0(net.time4j.engine.q<?> qVar, int i10) {
        this(qVar, i10, null);
    }

    private static <V, T extends net.time4j.engine.r<T>> net.time4j.engine.v<T> j(net.time4j.engine.q<V> qVar, boolean z10) {
        String strName = qVar.name();
        return (strName.equals("MILLI_OF_SECOND") || strName.equals("MILLI_OF_DAY")) ? new s('3', z10) : (strName.equals("MICRO_OF_SECOND") || strName.equals("MICRO_OF_DAY")) ? new s('6', z10) : (strName.equals("NANO_OF_SECOND") || strName.equals("NANO_OF_DAY")) ? new s('9', z10) : z10 ? net.time4j.engine.h0.c(qVar) : net.time4j.engine.h0.d(qVar);
    }

    private static <V> Object k(net.time4j.engine.q<V> qVar, Object obj) {
        return b1.b(net.time4j.engine.h0.o(qVar.getType().cast(obj), qVar), obj);
    }

    private static <V> Object l(net.time4j.engine.q<V> qVar, Object obj) {
        return b1.b(net.time4j.engine.h0.n(qVar.getType().cast(obj), qVar), obj);
    }

    @Override // net.time4j.q
    net.time4j.engine.v<n0> h() {
        return (net.time4j.engine.v) this.A;
    }

    @Override // net.time4j.engine.v
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public m0 apply(m0 m0Var) {
        return (m0) ((net.time4j.engine.v) this.A).apply(m0Var);
    }

    z0(net.time4j.engine.q<?> qVar, int i10, Object obj) {
        super(qVar, i10);
        switch (i10) {
            case -1:
                this.A = l(qVar, obj);
                return;
            case 0:
                this.A = net.time4j.engine.h0.l(qVar);
                return;
            case 1:
                this.A = net.time4j.engine.h0.j(qVar);
                return;
            case 2:
                this.A = net.time4j.engine.h0.f(qVar);
                return;
            case 3:
                this.A = net.time4j.engine.h0.h(qVar);
                return;
            case 4:
                this.A = j(qVar, false);
                return;
            case 5:
                this.A = j(qVar, true);
                return;
            case 6:
                this.A = k(qVar, obj);
                return;
            default:
                throw new AssertionError("Unknown: " + d());
        }
    }
}