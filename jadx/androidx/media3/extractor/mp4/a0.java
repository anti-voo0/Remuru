package androidx.media3.extractor.mp4;

import androidx.annotation.q0;
import androidx.media3.common.util.s0;
import java.io.IOException;

/* JADX INFO: compiled from: TrackFragment.java */
/* JADX INFO: loaded from: classes3.dex */
final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f56028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f56029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f56030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f56031d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f56032e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f56033f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f56039l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @q0
    public z f56041n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f56043p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f56044q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f56045r;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long[] f56034g = new long[0];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f56035h = new int[0];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f56036i = new int[0];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long[] f56037j = new long[0];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean[] f56038k = new boolean[0];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean[] f56040m = new boolean[0];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final s0 f56042o = new s0();

    public void a(s0 s0Var) {
        s0Var.w(this.f56042o.f(), 0, this.f56042o.j());
        this.f56042o.j0(0);
        this.f56043p = false;
    }

    public void b(androidx.media3.extractor.t tVar) throws IOException {
        tVar.readFully(this.f56042o.f(), 0, this.f56042o.j());
        this.f56042o.j0(0);
        this.f56043p = false;
    }

    public long c(int i10) {
        return this.f56037j[i10];
    }

    public void d(int i10) {
        this.f56042o.f0(i10);
        this.f56039l = true;
        this.f56043p = true;
    }

    public void e(int i10, int i11) {
        this.f56032e = i10;
        this.f56033f = i11;
        if (this.f56035h.length < i10) {
            this.f56034g = new long[i10];
            this.f56035h = new int[i10];
        }
        if (this.f56036i.length < i11) {
            int i12 = (i11 * 125) / 100;
            this.f56036i = new int[i12];
            this.f56037j = new long[i12];
            this.f56038k = new boolean[i12];
            this.f56040m = new boolean[i12];
        }
    }

    public void f() {
        this.f56032e = 0;
        this.f56044q = 0L;
        this.f56045r = false;
        this.f56039l = false;
        this.f56043p = false;
        this.f56041n = null;
    }

    public boolean g(int i10) {
        return this.f56039l && this.f56040m[i10];
    }
}