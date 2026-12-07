package androidx.media3.exoplayer.upstream.experimental;

import android.os.Handler;
import androidx.annotation.m1;
import androidx.media3.common.util.h1;
import androidx.media3.datasource.o;
import androidx.media3.exoplayer.upstream.d;
import com.google.common.base.j0;

/* JADX INFO: compiled from: SplitParallelSampleBandwidthEstimator.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public class m implements androidx.media3.exoplayer.upstream.experimental.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.media3.exoplayer.upstream.experimental.b f54253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f54254c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f54255d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final androidx.media3.common.util.k f54256e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final d.a.C0452a f54257f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f54258g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f54259h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f54260i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f54261j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f54262k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f54263l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f54264m;

    /* JADX INFO: compiled from: SplitParallelSampleBandwidthEstimator.java */
    public static class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f54266b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f54267c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private androidx.media3.exoplayer.upstream.experimental.b f54265a = new l();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private androidx.media3.common.util.k f54268d = androidx.media3.common.util.k.f48919a;

        public m e() {
            return new m(this);
        }

        @y5.a
        public b f(androidx.media3.exoplayer.upstream.experimental.b bVar) {
            bVar.getClass();
            this.f54265a = bVar;
            return this;
        }

        @m1
        @y5.a
        b g(androidx.media3.common.util.k kVar) {
            this.f54268d = kVar;
            return this;
        }

        @y5.a
        public b h(long j10) {
            j0.d(j10 >= 0);
            this.f54267c = j10;
            return this;
        }

        @y5.a
        public b i(int i10) {
            j0.d(i10 >= 0);
            this.f54266b = i10;
            return this;
        }
    }

    private void i(int i10, long j10, long j11) {
        if (j11 != Long.MIN_VALUE) {
            if (i10 == 0 && j10 == 0 && j11 == this.f54262k) {
                return;
            }
            this.f54262k = j11;
            this.f54257f.c(i10, j10, j11);
        }
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.a
    public void a(d.a aVar) {
        this.f54257f.d(aVar);
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.a
    public long b() {
        return this.f54261j;
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.a
    public void c(Handler handler, d.a aVar) {
        this.f54257f.b(handler, aVar);
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.a
    public void d(o oVar) {
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.a
    public void e(o oVar) {
        j0.g0(this.f54258g > 0);
        long jElapsedRealtime = this.f54256e.elapsedRealtime();
        long j10 = (int) (jElapsedRealtime - this.f54259h);
        if (j10 > 0) {
            this.f54253b.a(this.f54260i, 1000 * j10);
            int i10 = this.f54263l + 1;
            this.f54263l = i10;
            if (i10 > this.f54254c && this.f54264m > this.f54255d) {
                this.f54261j = this.f54253b.b();
            }
            i((int) j10, this.f54260i, this.f54261j);
            this.f54259h = jElapsedRealtime;
            this.f54260i = 0L;
        }
        this.f54258g--;
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.a
    public void f(o oVar, int i10) {
        long j10 = i10;
        this.f54260i += j10;
        this.f54264m += j10;
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.a
    public void g(long j10) {
        long jElapsedRealtime = this.f54256e.elapsedRealtime();
        i(this.f54258g > 0 ? (int) (jElapsedRealtime - this.f54259h) : 0, this.f54260i, j10);
        this.f54253b.reset();
        this.f54261j = Long.MIN_VALUE;
        this.f54259h = jElapsedRealtime;
        this.f54260i = 0L;
        this.f54263l = 0;
        this.f54264m = 0L;
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.a
    public void h(o oVar) {
        if (this.f54258g == 0) {
            this.f54259h = this.f54256e.elapsedRealtime();
        }
        this.f54258g++;
    }

    private m(b bVar) {
        this.f54253b = bVar.f54265a;
        this.f54254c = bVar.f54266b;
        this.f54255d = bVar.f54267c;
        this.f54256e = bVar.f54268d;
        this.f54257f = new d.a.C0452a();
        this.f54261j = Long.MIN_VALUE;
        this.f54262k = Long.MIN_VALUE;
    }
}