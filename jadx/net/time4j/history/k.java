package net.time4j.history;

import java.io.IOException;
import java.io.ObjectStreamException;
import java.text.ParsePosition;
import java.util.Locale;
import net.time4j.engine.ChronoException;
import net.time4j.engine.a0;
import net.time4j.engine.q;
import net.time4j.engine.r;
import net.time4j.format.u;
import net.time4j.format.v;
import net.time4j.format.x;
import net.time4j.l0;

/* JADX INFO: compiled from: HistoricEraElement.java */
/* JADX INFO: loaded from: classes7.dex */
final class k extends net.time4j.format.d<j> implements v<j> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Locale f113952b = new Locale("la");
    private static final long serialVersionUID = 5200533417265981438L;
    private final d history;

    /* JADX INFO: compiled from: HistoricEraElement.java */
    private static class a<C extends r<C>> implements a0<C, j> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f113953a;

        a(d dVar) {
            this.f113953a = dVar;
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
        public j u(C c10) {
            j jVarP = p(c10);
            return jVarP == j.BC ? j.AD : jVarP;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public j v(C c10) {
            j jVarP = p(c10);
            return jVarP == j.AD ? j.BC : jVarP;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public j p(C c10) {
            try {
                return this.f113953a.e((l0) c10.v(l0.f114066p)).c();
            } catch (IllegalArgumentException e10) {
                throw new ChronoException(e10.getMessage(), (Throwable) e10);
            }
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean l(C c10, j jVar) {
            if (jVar == null) {
                return false;
            }
            return this.f113953a.e((l0) c10.v(l0.f114066p)).c() == jVar;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public C o(C c10, j jVar, boolean z10) {
            if (jVar == null) {
                throw new IllegalArgumentException("Missing era value.");
            }
            if (this.f113953a.e((l0) c10.v(l0.f114066p)).c() == jVar) {
                return c10;
            }
            throw new IllegalArgumentException(jVar.name());
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ q r(Object obj) {
            b((r) obj);
            throw null;
        }
    }

    k(d dVar) {
        super("ERA");
        this.history = dVar;
    }

    private u L(net.time4j.engine.d dVar) {
        net.time4j.engine.c cVar = net.time4j.format.a.f113525g;
        x xVar = x.WIDE;
        x xVar2 = (x) dVar.b(cVar, xVar);
        net.time4j.engine.c<Boolean> cVar2 = net.time4j.history.internal.a.f113945c;
        Boolean bool = Boolean.FALSE;
        if (((Boolean) dVar.b(cVar2, bool)).booleanValue()) {
            return net.time4j.format.b.d("historic", f113952b).p(name(), j.class, xVar2 == xVar ? "w" : "a");
        }
        net.time4j.format.b bVarF = net.time4j.format.b.f((Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT));
        if (!((Boolean) dVar.b(net.time4j.history.internal.a.f113944b, bool)).booleanValue()) {
            return bVarF.c(xVar2);
        }
        String str = xVar2 == xVar ? "w" : "a";
        bVarF.getClass();
        return bVarF.p(name(), j.class, str, "alt");
    }

    private Object readResolve() throws ObjectStreamException {
        return this.history.i();
    }

    @Override // net.time4j.engine.e
    protected boolean A(net.time4j.engine.e<?> eVar) {
        return this.history.equals(((k) eVar).history);
    }

    @Override // net.time4j.format.v
    public void J0(net.time4j.engine.p pVar, Appendable appendable, net.time4j.engine.d dVar) throws IOException {
        appendable.append(L(dVar).g((Enum) pVar.v(this)));
    }

    public j N() {
        return j.AD;
    }

    public j P() {
        return j.BC;
    }

    @Override // net.time4j.format.v
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public j z(CharSequence charSequence, ParsePosition parsePosition, net.time4j.engine.d dVar) {
        return (j) L(dVar).d(charSequence, parsePosition, j.class, dVar);
    }

    @Override // net.time4j.engine.q
    public Object Y0() {
        return j.BC;
    }

    @Override // net.time4j.engine.q
    public boolean Z0() {
        return false;
    }

    @Override // net.time4j.engine.q
    public Class<j> getType() {
        return j.class;
    }

    @Override // net.time4j.engine.e, net.time4j.engine.q
    public char l() {
        return 'G';
    }

    @Override // net.time4j.engine.q
    public boolean s0() {
        return true;
    }

    @Override // net.time4j.engine.e
    protected <T extends r<T>> a0<T, j> y(net.time4j.engine.x<T> xVar) {
        if (xVar.R(l0.f114066p)) {
            return new a(this.history);
        }
        return null;
    }

    @Override // net.time4j.engine.q
    public Object y0() {
        return j.AD;
    }
}