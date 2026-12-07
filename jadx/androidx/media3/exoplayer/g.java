package androidx.media3.exoplayer;

import android.os.SystemClock;
import androidx.media3.common.z0;

/* JADX INFO: compiled from: DefaultLivePlaybackSpeedControl.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class g implements u3 {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final float f51905t = 0.97f;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final float f51906u = 1.03f;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final long f51907v = 1000;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final float f51908w = 0.1f;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final long f51909x = 500;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final float f51910y = 0.999f;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final long f51911z = 20;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f51912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f51913b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f51914c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f51915d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f51916e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f51917f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f51918g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f51919h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f51920i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f51921j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f51922k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f51923l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f51924m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f51925n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f51926o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f51927p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f51928q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f51929r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f51930s;

    /* JADX INFO: compiled from: DefaultLivePlaybackSpeedControl.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private float f51931a = 0.97f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f51932b = 1.03f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f51933c = 1000;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f51934d = 1.0E-7f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f51935e = androidx.media3.common.util.r1.N1(20);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f51936f = androidx.media3.common.util.r1.N1(500);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private float f51937g = 0.999f;

        public g a() {
            return new g(this.f51931a, this.f51932b, this.f51933c, this.f51934d, this.f51935e, this.f51936f, this.f51937g);
        }

        @y5.a
        public b b(float f10) {
            com.google.common.base.j0.d(f10 >= 1.0f);
            this.f51932b = f10;
            return this;
        }

        @y5.a
        public b c(float f10) {
            com.google.common.base.j0.d(0.0f < f10 && f10 <= 1.0f);
            this.f51931a = f10;
            return this;
        }

        @y5.a
        public b d(long j10) {
            com.google.common.base.j0.d(j10 > 0);
            this.f51935e = androidx.media3.common.util.r1.N1(j10);
            return this;
        }

        @y5.a
        public b e(float f10) {
            com.google.common.base.j0.d(f10 >= 0.0f && f10 < 1.0f);
            this.f51937g = f10;
            return this;
        }

        @y5.a
        public b f(long j10) {
            com.google.common.base.j0.d(j10 > 0);
            this.f51933c = j10;
            return this;
        }

        @y5.a
        public b g(float f10) {
            com.google.common.base.j0.d(f10 > 0.0f);
            this.f51934d = f10 / 1000000.0f;
            return this;
        }

        @y5.a
        public b h(long j10) {
            com.google.common.base.j0.d(j10 >= 0);
            this.f51936f = androidx.media3.common.util.r1.N1(j10);
            return this;
        }
    }

    private void f(long j10) {
        long j11 = (this.f51930s * 3) + this.f51929r;
        if (this.f51924m > j11) {
            float fN1 = androidx.media3.common.util.r1.N1(this.f51914c);
            this.f51924m = com.google.common.primitives.n.t(j11, this.f51921j, this.f51924m - (((long) ((this.f51927p - 1.0f) * fN1)) + ((long) ((this.f51925n - 1.0f) * fN1))));
            return;
        }
        long jY = androidx.media3.common.util.r1.y(j10 - ((long) (Math.max(0.0f, this.f51927p - 1.0f) / this.f51915d)), this.f51924m, j11);
        this.f51924m = jY;
        long j12 = this.f51923l;
        if (j12 == -9223372036854775807L || jY <= j12) {
            return;
        }
        this.f51924m = j12;
    }

    private void g() {
        long j10;
        long j11 = this.f51919h;
        if (j11 != -9223372036854775807L) {
            j10 = this.f51920i;
            if (j10 == -9223372036854775807L) {
                long j12 = this.f51922k;
                if (j12 != -9223372036854775807L && j11 < j12) {
                    j11 = j12;
                }
                j10 = this.f51923l;
                if (j10 == -9223372036854775807L || j11 <= j10) {
                    j10 = j11;
                }
            }
        } else {
            j10 = -9223372036854775807L;
        }
        if (this.f51921j == j10) {
            return;
        }
        this.f51921j = j10;
        this.f51924m = j10;
        this.f51929r = -9223372036854775807L;
        this.f51930s = -9223372036854775807L;
        this.f51928q = -9223372036854775807L;
    }

    private static long h(long j10, long j11, float f10) {
        return (long) (((1.0f - f10) * j11) + (j10 * f10));
    }

    private void i(long j10, long j11) {
        long j12 = j10 - j11;
        long j13 = this.f51929r;
        if (j13 == -9223372036854775807L) {
            this.f51929r = j12;
            this.f51930s = 0L;
        } else {
            long jMax = Math.max(j12, h(j13, j12, this.f51918g));
            this.f51929r = jMax;
            this.f51930s = h(this.f51930s, Math.abs(j12 - jMax), this.f51918g);
        }
    }

    @Override // androidx.media3.exoplayer.u3
    public void a(z0.g gVar) {
        this.f51919h = androidx.media3.common.util.r1.N1(gVar.f49420a);
        this.f51922k = androidx.media3.common.util.r1.N1(gVar.f49421b);
        this.f51923l = androidx.media3.common.util.r1.N1(gVar.f49422c);
        float f10 = gVar.f49423d;
        if (f10 == -3.4028235E38f) {
            f10 = this.f51912a;
        }
        this.f51926o = f10;
        float f11 = gVar.f49424e;
        if (f11 == -3.4028235E38f) {
            f11 = this.f51913b;
        }
        this.f51925n = f11;
        if (f10 == 1.0f && f11 == 1.0f) {
            this.f51919h = -9223372036854775807L;
        }
        g();
    }

    @Override // androidx.media3.exoplayer.u3
    public float b(long j10, long j11) {
        if (this.f51919h == -9223372036854775807L) {
            return 1.0f;
        }
        i(j10, j11);
        if (this.f51928q != -9223372036854775807L && SystemClock.elapsedRealtime() - this.f51928q < this.f51914c) {
            return this.f51927p;
        }
        this.f51928q = SystemClock.elapsedRealtime();
        f(j10);
        long j12 = j10 - this.f51924m;
        if (Math.abs(j12) < this.f51916e) {
            this.f51927p = 1.0f;
        } else {
            this.f51927p = androidx.media3.common.util.r1.w((this.f51915d * j12) + 1.0f, this.f51926o, this.f51925n);
        }
        return this.f51927p;
    }

    @Override // androidx.media3.exoplayer.u3
    public long c() {
        return this.f51924m;
    }

    @Override // androidx.media3.exoplayer.u3
    public void d() {
        long j10 = this.f51924m;
        if (j10 == -9223372036854775807L) {
            return;
        }
        long j11 = j10 + this.f51917f;
        this.f51924m = j11;
        long j12 = this.f51923l;
        if (j12 != -9223372036854775807L && j11 > j12) {
            this.f51924m = j12;
        }
        this.f51928q = -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.u3
    public void e(long j10) {
        this.f51920i = j10;
        g();
    }

    private g(float f10, float f11, long j10, float f12, long j11, long j12, float f13) {
        this.f51912a = f10;
        this.f51913b = f11;
        this.f51914c = j10;
        this.f51915d = f12;
        this.f51916e = j11;
        this.f51917f = j12;
        this.f51918g = f13;
        this.f51919h = -9223372036854775807L;
        this.f51920i = -9223372036854775807L;
        this.f51922k = -9223372036854775807L;
        this.f51923l = -9223372036854775807L;
        this.f51926o = f10;
        this.f51925n = f11;
        this.f51927p = 1.0f;
        this.f51928q = -9223372036854775807L;
        this.f51921j = -9223372036854775807L;
        this.f51924m = -9223372036854775807L;
        this.f51929r = -9223372036854775807L;
        this.f51930s = -9223372036854775807L;
    }
}