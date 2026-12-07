package androidx.appcompat.app;

/* JADX INFO: compiled from: TwilightCalculator.java */
/* JADX INFO: loaded from: classes.dex */
class y {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static y f1822d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f1823e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f1824f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f1825g = 0.017453292f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f1826h = 9.0E-4f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final float f1827i = -0.10471976f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float f1828j = 0.0334196f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final float f1829k = 3.49066E-4f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final float f1830l = 5.236E-6f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final float f1831m = 0.4092797f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final long f1832n = 946728000000L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f1833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f1834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1835c;

    y() {
    }

    static y b() {
        if (f1822d == null) {
            f1822d = new y();
        }
        return f1822d;
    }

    public void a(long j10, double d10, double d11) {
        double d12 = (0.01720197f * ((j10 - f1832n) / 8.64E7f)) + 6.24006f;
        double dSin = (Math.sin(r4 * 3.0f) * 5.236000106378924E-6d) + x.a(2.0f * r4, 3.4906598739326E-4d, x.a(d12, 0.03341960161924362d, d12)) + 1.796593063d + 3.141592653589793d;
        double dSin2 = (Math.sin(2.0d * dSin) * (-0.0069d)) + x.a(d12, 0.0053d, ((double) (Math.round(((double) (r3 - f1826h)) - r7) + f1826h)) + ((-d11) / 360.0d));
        double dAsin = Math.asin(Math.sin(0.4092797040939331d) * Math.sin(dSin));
        double d13 = 0.01745329238474369d * d10;
        double dSin3 = (Math.sin(-0.10471975803375244d) - (Math.sin(dAsin) * Math.sin(d13))) / (Math.cos(dAsin) * Math.cos(d13));
        if (dSin3 >= 1.0d) {
            this.f1835c = 1;
            this.f1833a = -1L;
            this.f1834b = -1L;
        } else {
            if (dSin3 <= -1.0d) {
                this.f1835c = 0;
                this.f1833a = -1L;
                this.f1834b = -1L;
                return;
            }
            double dAcos = (float) (Math.acos(dSin3) / 6.283185307179586d);
            this.f1833a = Math.round((dSin2 + dAcos) * 8.64E7d) + f1832n;
            long jRound = Math.round((dSin2 - dAcos) * 8.64E7d) + f1832n;
            this.f1834b = jRound;
            if (jRound >= j10 || this.f1833a <= j10) {
                this.f1835c = 1;
            } else {
                this.f1835c = 0;
            }
        }
    }
}