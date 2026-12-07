package net.time4j.engine;

import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.time4j.engine.r;

/* JADX INFO: compiled from: BridgeChronology.java */
/* JADX INFO: loaded from: classes7.dex */
public final class g<S, T extends r<T>> extends x<S> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final y<S, T> f113456h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final x<T> f113457i;

    /* JADX INFO: compiled from: BridgeChronology.java */
    private static class a<S, T> implements l<S> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final y<S, T> f113458a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final l<T> f113459b;

        a(y<S, T> yVar, l<T> lVar) {
            this.f113458a = yVar;
            this.f113459b = lVar;
        }

        @Override // net.time4j.engine.l
        public long a(S s10) {
            return this.f113459b.a(this.f113458a.b(s10));
        }

        @Override // net.time4j.engine.l
        public List<j> b() {
            return this.f113459b.b();
        }

        @Override // net.time4j.engine.l
        public long e() {
            return this.f113459b.e();
        }

        @Override // net.time4j.engine.l
        public S f(long j10) {
            return (S) this.f113458a.c(this.f113459b.f(j10));
        }

        @Override // net.time4j.engine.l
        public long g() {
            return this.f113459b.g();
        }
    }

    public g(y<S, T> yVar, x<T> xVar) {
        super(yVar.a());
        if (!r.class.isAssignableFrom(xVar.D())) {
            throw new IllegalArgumentException("Target chronology not compatible with ChronoEntity.");
        }
        this.f113456h = yVar;
        this.f113457i = xVar;
    }

    @Override // net.time4j.engine.x
    public l<S> A(String str) {
        return new a(this.f113456h, this.f113457i.A(str));
    }

    @Override // net.time4j.engine.x
    public List<s> K() {
        return Collections.EMPTY_LIST;
    }

    @Override // net.time4j.engine.x
    public Set<q<?>> N() {
        return Collections.EMPTY_SET;
    }

    @Override // net.time4j.engine.x
    public boolean Q() {
        return this.f113457i.Q();
    }

    @Override // net.time4j.engine.x
    public boolean V(q<?> qVar) {
        return false;
    }

    @Override // net.time4j.engine.x, net.time4j.engine.u
    public x<?> a() {
        return this.f113457i;
    }

    @Override // net.time4j.engine.x, net.time4j.engine.u
    public S d(r<?> rVar, d dVar, boolean z10, boolean z11) {
        T tCast = this.f113457i.D().isInstance(rVar) ? this.f113457i.D().cast(rVar) : this.f113457i.d(rVar, dVar, z10, z11);
        if (tCast == null) {
            return null;
        }
        return (S) this.f113456h.c(tCast);
    }

    @Override // net.time4j.engine.x, net.time4j.engine.u
    public int g() {
        return this.f113457i.g();
    }

    @Override // net.time4j.engine.x, net.time4j.engine.u
    public p h(S s10, d dVar) {
        return this.f113457i.h(this.f113456h.b(s10), dVar);
    }

    @Override // net.time4j.engine.x, net.time4j.engine.u
    public S k(net.time4j.base.e<?> eVar, d dVar) {
        T tK = this.f113457i.k(eVar, dVar);
        if (tK == null) {
            return null;
        }
        return this.f113456h.c(tK);
    }

    @Override // net.time4j.engine.x, net.time4j.engine.u
    public g0 p() {
        return this.f113457i.p();
    }

    @Override // net.time4j.engine.x, net.time4j.engine.u
    public String r(z zVar, Locale locale) {
        throw new UnsupportedOperationException("Localized format patterns are not available for foreign types.");
    }

    @Override // net.time4j.engine.x
    public l<S> y() {
        return new a(this.f113456h, this.f113457i.y());
    }
}