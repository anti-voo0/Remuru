package androidx.media3.exoplayer.upstream.experimental;

import android.os.Handler;
import androidx.annotation.m1;
import androidx.media3.common.util.h1;
import androidx.media3.datasource.o;
import androidx.media3.exoplayer.upstream.d;
import com.google.common.base.j0;

/* JADX INFO: compiled from: CombinedParallelSampleBandwidthEstimator.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public class c implements androidx.media3.exoplayer.upstream.experimental.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.media3.exoplayer.upstream.experimental.b f54165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f54166c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f54167d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d.a.C0452a f54168e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final androidx.media3.common.util.k f54169f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f54170g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f54171h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f54172i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f54173j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f54174k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f54175l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f54176m;

    /* JADX INFO: compiled from: CombinedParallelSampleBandwidthEstimator.java */
    public static class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f54178b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f54179c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private androidx.media3.exoplayer.upstream.experimental.b f54177a = new l();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private androidx.media3.common.util.k f54180d = androidx.media3.common.util.k.f48919a;

        public c e() {
            return new c(this);
        }

        @y5.a
        public b f(androidx.media3.exoplayer.upstream.experimental.b bVar) {
            bVar.getClass();
            this.f54177a = bVar;
            return this;
        }

        @m1
        @y5.a
        b g(androidx.media3.common.util.k kVar) {
            this.f54180d = kVar;
            return this;
        }

        @y5.a
        public b h(long j10) {
            j0.d(j10 >= 0);
            this.f54179c = j10;
            return this;
        }

        @y5.a
        public b i(int i10) {
            j0.d(i10 >= 0);
            this.f54178b = i10;
            return this;
        }
    }

    private void i(int i10, long j10, long j11) {
        if (j11 != Long.MIN_VALUE) {
            if (i10 == 0 && j10 == 0 && j11 == this.f54174k) {
                return;
            }
            this.f54174k = j11;
            this.f54168e.c(i10, j10, j11);
        }
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.a
    public void a(d.a aVar) {
        this.f54168e.d(aVar);
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.a
    public long b() {
        return this.f54173j;
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.a
    public void c(Handler handler, d.a aVar) {
        this.f54168e.b(handler, aVar);
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.a
    public void d(o oVar) {
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.a
    public void e(o oVar) {
        j0.g0(this.f54170g > 0);
        int i10 = this.f54170g - 1;
        this.f54170g = i10;
        if (i10 <= 0) {
            long jElapsedRealtime = (int) (this.f54169f.elapsedRealtime() - this.f54171h);
            if (jElapsedRealtime > 0) {
                this.f54165b.a(this.f54172i, 1000 * jElapsedRealtime);
                int i11 = this.f54175l + 1;
                this.f54175l = i11;
                if (i11 > this.f54166c && this.f54176m > this.f54167d) {
                    this.f54173j = this.f54165b.b();
                }
                i((int) jElapsedRealtime, this.f54172i, this.f54173j);
                this.f54172i = 0L;
            }
        }
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.a
    public void f(o oVar, int i10) {
        long j10 = i10;
        this.f54172i += j10;
        this.f54176m += j10;
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.a
    public void g(long j10) {
        long jElapsedRealtime = this.f54169f.elapsedRealtime();
        i(this.f54170g > 0 ? (int) (jElapsedRealtime - this.f54171h) : 0, this.f54172i, j10);
        this.f54165b.reset();
        this.f54173j = Long.MIN_VALUE;
        this.f54171h = jElapsedRealtime;
        this.f54172i = 0L;
        this.f54175l = 0;
        this.f54176m = 0L;
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.a
    public void h(o oVar) {
        if (this.f54170g == 0) {
            this.f54171h = this.f54169f.elapsedRealtime();
        }
        this.f54170g++;
    }

    private c(b bVar) {
        this.f54165b = bVar.f54177a;
        this.f54166c = bVar.f54178b;
        this.f54167d = bVar.f54179c;
        this.f54169f = bVar.f54180d;
        this.f54168e = new d.a.C0452a();
        this.f54173j = Long.MIN_VALUE;
        this.f54174k = Long.MIN_VALUE;
    }
}