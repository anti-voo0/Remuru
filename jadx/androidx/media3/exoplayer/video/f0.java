package androidx.media3.exoplayer.video;

import androidx.media3.common.b5;
import androidx.media3.common.util.b1;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.video.v;

/* JADX INFO: compiled from: VideoFrameRenderControl.java */
/* JADX INFO: loaded from: classes3.dex */
final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f54671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v f54672b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final w f54677g;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f54682l;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v.b f54673c = new v.b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b1<b5> f54674d = new b1<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b1<Long> f54675e = new b1<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final androidx.media3.common.util.e0 f54676f = new androidx.media3.common.util.e0();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f54678h = -9223372036854775807L;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private b5 f54681k = b5.f47838h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f54679i = -9223372036854775807L;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f54680j = -9223372036854775807L;

    /* JADX INFO: compiled from: VideoFrameRenderControl.java */
    interface a {
        void a(b5 b5Var);

        void b(long j10, long j11, boolean z10);

        void c();
    }

    public f0(a aVar, v vVar, w wVar) {
        this.f54671a = aVar;
        this.f54672b = vVar;
        this.f54677g = wVar;
    }

    private void a() {
        this.f54676f.g();
        this.f54671a.c();
    }

    private static <T> T c(b1<T> b1Var) {
        com.google.common.base.j0.d(b1Var.l() > 0);
        while (b1Var.l() > 1) {
            b1Var.i();
        }
        T t10 = (T) b1Var.i();
        t10.getClass();
        return t10;
    }

    private boolean e(long j10) {
        Long l10 = (Long) this.f54675e.j(j10);
        if (l10 == null || l10.longValue() == this.f54682l) {
            return false;
        }
        this.f54682l = l10.longValue();
        return true;
    }

    private boolean f(long j10) {
        b5 b5Var = (b5) this.f54674d.j(j10);
        if (b5Var == null || b5Var.equals(b5.f47838h) || b5Var.equals(this.f54681k)) {
            return false;
        }
        this.f54681k = b5Var;
        return true;
    }

    private void k(boolean z10) {
        long jG = this.f54676f.g();
        if (f(jG)) {
            this.f54671a.a(this.f54681k);
        }
        this.f54671a.b(z10 ? androidx.media3.common.util.k.f48919a.nanoTime() : this.f54673c.g(), jG, this.f54672b.h());
    }

    public void b() {
        this.f54676f.c();
        this.f54678h = -9223372036854775807L;
        this.f54679i = -9223372036854775807L;
        this.f54680j = -9223372036854775807L;
        if (this.f54675e.l() > 0) {
            this.f54682l = ((Long) c(this.f54675e)).longValue();
        }
        if (this.f54674d.l() > 0) {
            this.f54674d.a(0L, (b5) c(this.f54674d));
        }
    }

    public boolean d() {
        long j10 = this.f54680j;
        return j10 != -9223372036854775807L && this.f54679i == j10;
    }

    public void g(long j10) {
        this.f54676f.a(j10);
        this.f54678h = j10;
        this.f54680j = -9223372036854775807L;
    }

    public void h(int i10, long j10) {
        if (this.f54676f.f()) {
            this.f54672b.k(i10);
            this.f54682l = j10;
        } else {
            b1<Long> b1Var = this.f54675e;
            long j11 = this.f54678h;
            b1Var.a(j11 == -9223372036854775807L ? -4611686018427387904L : j11 + 1, Long.valueOf(j10));
        }
    }

    public void i(int i10, int i11) {
        b1<b5> b1Var = this.f54674d;
        long j10 = this.f54678h;
        b1Var.a(j10 == -9223372036854775807L ? 0L : j10 + 1, new b5(i10, i11));
    }

    public void j(long j10, long j11) throws ExoPlaybackException {
        while (!this.f54676f.f()) {
            long jE = this.f54676f.e();
            if (e(jE)) {
                this.f54672b.k(2);
            }
            int iD = this.f54672b.d(jE, j10, j11, this.f54682l, false, false, this.f54673c);
            if (iD != 5 && iD != 4) {
                this.f54677g.b(jE, this.f54673c.f());
            }
            if (iD == 0 || iD == 1) {
                this.f54679i = jE;
                k(iD == 0);
            } else if (iD == 2 || iD == 3) {
                this.f54679i = jE;
                a();
            } else {
                if (iD != 4) {
                    if (iD != 5) {
                        throw new IllegalStateException(String.valueOf(iD));
                    }
                    return;
                }
                this.f54679i = jE;
            }
        }
    }

    public void l() {
        if (this.f54678h == -9223372036854775807L) {
            this.f54678h = Long.MIN_VALUE;
            this.f54679i = Long.MIN_VALUE;
        }
        this.f54680j = this.f54678h;
    }
}