package net.time4j.history;

import java.io.ObjectStreamException;
import net.time4j.engine.ChronoException;
import net.time4j.engine.a0;
import net.time4j.engine.q;
import net.time4j.engine.r;
import net.time4j.engine.x;
import net.time4j.l0;

/* JADX INFO: compiled from: HistoricDateElement.java */
/* JADX INFO: loaded from: classes7.dex */
final class i extends net.time4j.engine.e<h> {
    private static final long serialVersionUID = -5386613740709845550L;
    private final d history;

    /* JADX INFO: compiled from: HistoricDateElement.java */
    private static class a<C extends r<C>> implements a0<C, h> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f113942a;

        a(d dVar) {
            this.f113942a = dVar;
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ q a(Object obj) {
            c((r) obj);
            throw null;
        }

        public q<?> b(C c10) {
            throw new UnsupportedOperationException("Never called.");
        }

        public q<?> c(C c10) {
            throw new UnsupportedOperationException("Never called.");
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public h u(C c10) {
            d dVar = this.f113942a;
            return dVar == d.f113901s ? h.g(j.BYZANTINE, 999984973, 8, 31) : dVar == d.f113900r ? h.g(j.AD, 999979465, 12, 31) : dVar == d.f113899q ? h.g(j.AD, 999999999, 12, 31) : h.g(j.AD, 9999, 12, 31);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public h v(C c10) {
            d dVar = this.f113942a;
            return dVar == d.f113901s ? h.g(j.BYZANTINE, 0, 9, 1) : dVar == d.f113900r ? h.g(j.BC, 999979466, 1, 1) : dVar == d.f113899q ? h.g(j.BC, 1000000000, 1, 1) : h.g(j.BC, 45, 1, 1);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public h p(C c10) {
            try {
                return this.f113942a.e((l0) c10.v(l0.f114066p));
            } catch (IllegalArgumentException e10) {
                throw new ChronoException(e10.getMessage(), (Throwable) e10);
            }
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(C c10, h hVar) {
            return this.f113942a.B(hVar);
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public C o(C c10, h hVar, boolean z10) {
            if (hVar == null) {
                throw new IllegalArgumentException("Missing historic date.");
            }
            return (C) c10.J(l0.f114066p, this.f113942a.d(hVar));
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ q r(Object obj) {
            b((r) obj);
            throw null;
        }
    }

    i(d dVar) {
        super("HISTORIC_DATE");
        this.history = dVar;
    }

    private Object readResolve() throws ObjectStreamException {
        return this.history.f();
    }

    @Override // net.time4j.engine.e
    protected boolean A(net.time4j.engine.e<?> eVar) {
        return this.history.equals(((i) eVar).history);
    }

    @Override // net.time4j.engine.q
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public h y0() {
        return h.g(j.AD, 9999, 12, 31);
    }

    @Override // net.time4j.engine.q
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public h Y0() {
        return h.g(j.BC, 45, 1, 1);
    }

    @Override // net.time4j.engine.q
    public boolean Z0() {
        return false;
    }

    @Override // net.time4j.engine.q
    public Class<h> getType() {
        return h.class;
    }

    @Override // net.time4j.engine.q
    public boolean s0() {
        return true;
    }

    @Override // net.time4j.engine.e
    protected <T extends r<T>> a0<T, h> y(x<T> xVar) {
        if (xVar.R(l0.f114066p)) {
            return new a(this.history);
        }
        return null;
    }
}