package net.time4j.engine;

/* JADX INFO: compiled from: StartOfDay.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g0 f113460a = b(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g0 f113461b = b(-21600);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g0 f113462c = b(21600);

    /* JADX INFO: compiled from: StartOfDay.java */
    private static class b extends g0 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f113463d;

        @Override // net.time4j.engine.g0
        public int c(h hVar, net.time4j.tz.k kVar) {
            return this.f113463d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && this.f113463d == ((b) obj).f113463d;
        }

        public int hashCode() {
            return this.f113463d;
        }

        public String toString() {
            return android.support.v4.media.b.a(new StringBuilder("FixedStartOfDay["), this.f113463d, "]");
        }

        private b(int i10) {
            this.f113463d = i10;
        }
    }

    /* JADX INFO: compiled from: StartOfDay.java */
    private static class c<T extends net.time4j.base.f> extends g0 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final t<h, T> f113464d;

        @Override // net.time4j.engine.g0
        public int c(h hVar, net.time4j.tz.k kVar) {
            T tApply = this.f113464d.apply(hVar);
            if (tApply == null) {
                throw new ChronoException("Cannot determine start of day: No event.");
            }
            int iG = net.time4j.base.c.g(((tApply.j() - 63072000) + ((long) net.time4j.tz.l.c0(kVar).I(tApply).m())) - (hVar.d() * 86400));
            return iG >= 43200 ? iG - 86400 : iG;
        }

        private c(t<h, T> tVar) {
            if (tVar == null) {
                throw new NullPointerException("Missing event function.");
            }
            this.f113464d = tVar;
        }
    }

    protected g0() {
    }

    public static <T extends net.time4j.base.f> g0 a(t<h, T> tVar) {
        return new c(tVar);
    }

    private static g0 b(int i10) {
        return new b(i10);
    }

    public static g0 d(int i10) {
        if (i10 == 0) {
            return f113460a;
        }
        if (i10 == -21600) {
            return f113461b;
        }
        if (i10 > 43200 || i10 <= -43200) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Start of day out of range: ", i10));
        }
        return new b(i10);
    }

    public abstract int c(h hVar, net.time4j.tz.k kVar);
}