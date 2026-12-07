package androidx.media3.exoplayer;

/* JADX INFO: compiled from: StandaloneMediaClock.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class q5 implements x3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.media3.common.util.k f52714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f52715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f52716c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f52717d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private androidx.media3.common.l1 f52718e = androidx.media3.common.l1.f48271d;

    public q5(androidx.media3.common.util.k kVar) {
        this.f52714a = kVar;
    }

    public void a(long j10) {
        this.f52716c = j10;
        if (this.f52715b) {
            this.f52717d = this.f52714a.elapsedRealtime();
        }
    }

    public void b() {
        if (this.f52715b) {
            return;
        }
        this.f52717d = this.f52714a.elapsedRealtime();
        this.f52715b = true;
    }

    @Override // androidx.media3.exoplayer.x3
    public void c(androidx.media3.common.l1 l1Var) {
        if (this.f52715b) {
            a(j());
        }
        this.f52718e = l1Var;
    }

    @Override // androidx.media3.exoplayer.x3
    public androidx.media3.common.l1 d() {
        return this.f52718e;
    }

    public void e() {
        if (this.f52715b) {
            a(j());
            this.f52715b = false;
        }
    }

    @Override // androidx.media3.exoplayer.x3
    public long j() {
        long j10 = this.f52716c;
        if (!this.f52715b) {
            return j10;
        }
        long jElapsedRealtime = this.f52714a.elapsedRealtime() - this.f52717d;
        androidx.media3.common.l1 l1Var = this.f52718e;
        return (l1Var.f48274a == 1.0f ? androidx.media3.common.util.r1.N1(jElapsedRealtime) : l1Var.b(jElapsedRealtime)) + j10;
    }
}