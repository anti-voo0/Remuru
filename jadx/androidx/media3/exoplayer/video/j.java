package androidx.media3.exoplayer.video;

import androidx.annotation.m1;
import java.util.Arrays;

/* JADX INFO: compiled from: FixedFrameRateEstimator.java */
/* JADX INFO: loaded from: classes3.dex */
final class j {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f54695g = 15;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @m1
    static final long f54696h = 1000000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f54699c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f54700d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f54702f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f54697a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f54698b = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f54701e = -9223372036854775807L;

    /* JADX INFO: compiled from: FixedFrameRateEstimator.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f54703a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f54704b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f54705c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f54706d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f54707e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f54708f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean[] f54709g = new boolean[15];

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f54710h;

        private static int c(long j10) {
            return (int) (j10 % 15);
        }

        public long a() {
            long j10 = this.f54707e;
            if (j10 == 0) {
                return 0L;
            }
            return this.f54708f / j10;
        }

        public long b() {
            return this.f54708f;
        }

        public boolean d() {
            long j10 = this.f54706d;
            if (j10 == 0) {
                return false;
            }
            return this.f54709g[(int) ((j10 - 1) % 15)];
        }

        public boolean e() {
            return this.f54706d > 15 && this.f54710h == 0;
        }

        public void f(long j10) {
            long j11 = this.f54706d;
            if (j11 == 0) {
                this.f54703a = j10;
            } else if (j11 == 1) {
                long j12 = j10 - this.f54703a;
                this.f54704b = j12;
                this.f54708f = j12;
                this.f54707e = 1L;
            } else {
                long j13 = j10 - this.f54705c;
                int i10 = (int) (j11 % 15);
                if (Math.abs(j13 - this.f54704b) <= 1000000) {
                    this.f54707e++;
                    this.f54708f += j13;
                    boolean[] zArr = this.f54709g;
                    if (zArr[i10]) {
                        zArr[i10] = false;
                        this.f54710h--;
                    }
                } else {
                    boolean[] zArr2 = this.f54709g;
                    if (!zArr2[i10]) {
                        zArr2[i10] = true;
                        this.f54710h++;
                    }
                }
            }
            this.f54706d++;
            this.f54705c = j10;
        }

        public void g() {
            this.f54706d = 0L;
            this.f54707e = 0L;
            this.f54708f = 0L;
            this.f54710h = 0;
            Arrays.fill(this.f54709g, false);
        }
    }

    public long a() {
        if (this.f54697a.e()) {
            return this.f54697a.a();
        }
        return -9223372036854775807L;
    }

    public float b() {
        if (this.f54697a.e()) {
            return (float) (1.0E9d / this.f54697a.a());
        }
        return -1.0f;
    }

    public int c() {
        return this.f54702f;
    }

    public long d() {
        if (this.f54697a.e()) {
            return this.f54697a.b();
        }
        return -9223372036854775807L;
    }

    public boolean e() {
        return this.f54697a.e();
    }

    public void f(long j10) {
        this.f54697a.f(j10);
        if (this.f54697a.e() && !this.f54700d) {
            this.f54699c = false;
        } else if (this.f54701e != -9223372036854775807L) {
            if (!this.f54699c || this.f54698b.d()) {
                this.f54698b.g();
                this.f54698b.f(this.f54701e);
            }
            this.f54699c = true;
            this.f54698b.f(j10);
        }
        if (this.f54699c && this.f54698b.e()) {
            a aVar = this.f54697a;
            this.f54697a = this.f54698b;
            this.f54698b = aVar;
            this.f54699c = false;
            this.f54700d = false;
        }
        this.f54701e = j10;
        this.f54702f = this.f54697a.e() ? 0 : this.f54702f + 1;
    }

    public void g() {
        this.f54697a.g();
        this.f54698b.g();
        this.f54699c = false;
        this.f54701e = -9223372036854775807L;
        this.f54702f = 0;
    }
}