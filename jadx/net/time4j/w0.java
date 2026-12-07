package net.time4j;

import java.util.Iterator;

/* JADX INFO: compiled from: SystemClock.java */
/* JADX INFO: loaded from: classes7.dex */
public final class w0 implements net.time4j.base.e<d0> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f114455c = 1000000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f114456d = 1000000000;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final net.time4j.scale.e f114457e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final boolean f114458f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final w0 f114459g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final w0 f114460h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f114461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f114462b;

    /* JADX INFO: compiled from: SystemClock.java */
    private static class b implements net.time4j.scale.e {
        private b() {
        }

        @Override // net.time4j.scale.e
        public long D() {
            return System.nanoTime();
        }

        @Override // net.time4j.scale.e
        public String a() {
            return "";
        }

        b(a aVar) {
        }
    }

    static {
        net.time4j.scale.e bVar;
        String property = System.getProperty("java.vm.name");
        Iterator it = net.time4j.base.d.c().g(net.time4j.scale.e.class).iterator();
        while (true) {
            if (!it.hasNext()) {
                bVar = null;
                break;
            } else {
                bVar = (net.time4j.scale.e) it.next();
                if (property.equals(bVar.a())) {
                    break;
                }
            }
        }
        if (bVar == null) {
            bVar = new b();
        }
        f114457e = bVar;
        f114458f = Boolean.getBoolean("net.time4j.systemclock.nanoTime");
        f114459g = new w0(false, b());
        f114460h = new w0(true, b());
    }

    private w0(boolean z10, long j10) {
        this.f114461a = z10;
        this.f114462b = j10;
    }

    private static long b() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jNanoTime = 0;
        int i10 = 0;
        while (i10 < 10) {
            jNanoTime = f114458f ? System.nanoTime() : f114457e.D();
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (jCurrentTimeMillis == jCurrentTimeMillis2) {
                break;
            }
            i10++;
            jCurrentTimeMillis = jCurrentTimeMillis2;
        }
        return net.time4j.base.c.m(net.time4j.base.c.i(net.time4j.scale.d.v0().e0(net.time4j.base.c.b(jCurrentTimeMillis, 1000)), androidx.media3.common.z.f49248k) + ((long) (net.time4j.base.c.d(jCurrentTimeMillis, 1000) * 1000000)), jNanoTime);
    }

    public static d0 c() {
        return f114459g.a();
    }

    public static k1 g() {
        return k1.g();
    }

    public static k1 h() {
        return new k1(f114459g, net.time4j.tz.l.d0());
    }

    public static k1 i(String str) {
        return new k1(f114459g, str);
    }

    public static k1 j(net.time4j.tz.k kVar) {
        return new k1(f114459g, kVar);
    }

    private long n() {
        return net.time4j.base.c.f(f114458f ? System.nanoTime() : f114457e.D(), this.f114462b);
    }

    @Override // net.time4j.base.e
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public d0 a() {
        if ((this.f114461a || f114458f) && net.time4j.scale.d.v0().U0()) {
            long jN = n();
            return d0.a1(net.time4j.base.c.b(jN, 1000000000), net.time4j.base.c.d(jN, 1000000000), net.time4j.scale.f.UTC);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        return d0.a1(net.time4j.base.c.b(jCurrentTimeMillis, 1000), net.time4j.base.c.d(jCurrentTimeMillis, 1000) * 1000000, net.time4j.scale.f.POSIX);
    }

    public long e() {
        if (!this.f114461a && !f114458f) {
            return net.time4j.base.c.i(System.currentTimeMillis(), 1000L);
        }
        long jN = n();
        return net.time4j.base.c.i(net.time4j.scale.d.v0().f1(net.time4j.base.c.b(jN, 1000000000)), 1000000L) + ((long) net.time4j.base.c.d(jN, 1000));
    }

    public long f() {
        if (!this.f114461a && !f114458f) {
            return System.currentTimeMillis();
        }
        long jN = n();
        return net.time4j.base.c.i(net.time4j.scale.d.v0().f1(net.time4j.base.c.b(jN, 1000000000)), 1000L) + ((long) net.time4j.base.c.d(jN, 1000000));
    }

    public long k() {
        if (this.f114461a || f114458f) {
            return net.time4j.base.c.b(n(), 1000);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        return net.time4j.base.c.i(net.time4j.scale.d.v0().e0(net.time4j.base.c.b(jCurrentTimeMillis, 1000)), 1000000L) + ((long) (net.time4j.base.c.d(jCurrentTimeMillis, 1000) * 1000));
    }

    public w0 l() {
        return new w0(this.f114461a, b());
    }

    public w0 m(net.time4j.base.e<?> eVar) {
        d0 d0VarB0 = d0.B0(eVar.a());
        long jNanoTime = f114458f ? System.nanoTime() : f114457e.D();
        net.time4j.scale.f fVar = net.time4j.scale.f.UTC;
        return new w0(this.f114461a, net.time4j.base.c.m(net.time4j.base.c.i(d0VarB0.e(fVar), androidx.media3.common.z.f49248k) + ((long) d0VarB0.m(fVar)), jNanoTime));
    }
}