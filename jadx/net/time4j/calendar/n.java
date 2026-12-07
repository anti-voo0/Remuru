package net.time4j.calendar;

/* JADX INFO: compiled from: EastAsianYear.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class n {

    /* JADX INFO: compiled from: EastAsianYear.java */
    static class a extends n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f113354a;

        a(int i10) {
            this.f113354a = i10;
        }

        @Override // net.time4j.calendar.n
        public int f() {
            return net.time4j.base.c.e(this.f113354a, 2636);
        }
    }

    public static n a(int i10) {
        if (i10 >= 1) {
            return new a(net.time4j.base.c.e(i10, -2333));
        }
        throw new IllegalArgumentException(android.support.v4.media.a.a("Dangi year must not be smaller than 1: ", i10));
    }

    public static n b(int i10) {
        return new a(i10);
    }

    public static n c(int i10) {
        if (i10 >= 1) {
            return new a(net.time4j.base.c.e(i10, 1911));
        }
        throw new IllegalArgumentException(android.support.v4.media.a.a("Juche year must not be smaller than 1: ", i10));
    }

    public static n d(int i10) {
        if (i10 >= 1) {
            return new a(net.time4j.base.c.e(i10, 1911));
        }
        throw new IllegalArgumentException(android.support.v4.media.a.a("Minguo year must not be smaller than 1: ", i10));
    }

    public final int e() {
        return net.time4j.base.c.a(f(), 60) + 1;
    }

    public abstract int f();

    public final g g() {
        int iC = net.time4j.base.c.c(f() + 1, 60);
        return g.r(iC != 0 ? iC : 60);
    }
}