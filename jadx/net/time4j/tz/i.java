package net.time4j.tz;

/* JADX INFO: compiled from: SimpleUT.java */
/* JADX INFO: loaded from: classes7.dex */
class i implements net.time4j.base.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f114300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f114301b;

    private i(long j10, int i10) {
        this.f114300a = j10;
        this.f114301b = i10;
    }

    static net.time4j.base.f b(long j10, int i10) {
        if (i10 == 0) {
            j10--;
        }
        return new i(j10, i10 == 0 ? 999999999 : i10 - 1);
    }

    static net.time4j.base.f c(net.time4j.base.f fVar) {
        return b(fVar.j(), fVar.a());
    }

    @Override // net.time4j.base.f
    public int a() {
        return this.f114301b;
    }

    @Override // net.time4j.base.f
    public long j() {
        return this.f114300a;
    }
}