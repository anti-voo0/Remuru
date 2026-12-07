package net.time4j;

/* JADX INFO: compiled from: SI.java */
/* JADX INFO: loaded from: classes7.dex */
public enum u0 implements net.time4j.engine.w {
    SECONDS(1.0d),
    NANOSECONDS(1.0E-9d);

    private final double length;

    /* JADX INFO: compiled from: SI.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f114421a;

        static {
            int[] iArr = new int[u0.values().length];
            f114421a = iArr;
            try {
                iArr[u0.SECONDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f114421a[u0.NANOSECONDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    u0(double d10) {
        this.length = d10;
    }

    public long a(d0 d0Var, d0 d0Var2) {
        d0.u0(d0Var);
        d0.u0(d0Var2);
        int i10 = a.f114421a[ordinal()];
        if (i10 == 1) {
            net.time4j.scale.f fVar = net.time4j.scale.f.UTC;
            long jE = d0Var2.e(fVar) - d0Var.e(fVar);
            return jE < 0 ? d0Var2.a() > d0Var.a() ? jE + 1 : jE : (jE <= 0 || d0Var2.a() >= d0Var.a()) ? jE : jE - 1;
        }
        if (i10 != 2) {
            throw new UnsupportedOperationException();
        }
        net.time4j.scale.f fVar2 = net.time4j.scale.f.UTC;
        return net.time4j.base.c.f(net.time4j.base.c.i(net.time4j.base.c.m(d0Var2.e(fVar2), d0Var.e(fVar2)), androidx.media3.common.z.f49248k), d0Var2.a() - d0Var.a());
    }

    @Override // net.time4j.engine.w
    public double getLength() {
        return this.length;
    }

    @Override // net.time4j.engine.w
    public boolean o() {
        return false;
    }
}