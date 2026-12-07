package net.time4j.format.expert;

/* JADX INFO: compiled from: MergedAttributes.java */
/* JADX INFO: loaded from: classes7.dex */
final class r implements net.time4j.engine.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final net.time4j.engine.d f113772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final net.time4j.engine.d f113773b;

    r(net.time4j.engine.d dVar, net.time4j.engine.d dVar2) {
        this.f113772a = dVar;
        this.f113773b = dVar2;
    }

    @Override // net.time4j.engine.d
    public <A> A a(net.time4j.engine.c<A> cVar) {
        return this.f113772a.c(cVar) ? (A) this.f113772a.a(cVar) : (A) this.f113773b.a(cVar);
    }

    @Override // net.time4j.engine.d
    public <A> A b(net.time4j.engine.c<A> cVar, A a10) {
        return this.f113772a.c(cVar) ? (A) this.f113772a.a(cVar) : (A) this.f113773b.b(cVar, a10);
    }

    @Override // net.time4j.engine.d
    public boolean c(net.time4j.engine.c<?> cVar) {
        return this.f113772a.c(cVar) || this.f113773b.c(cVar);
    }
}