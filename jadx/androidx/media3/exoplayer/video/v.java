package androidx.media3.exoplayer.video;

import android.content.Context;
import android.view.Surface;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.exoplayer.ExoPlaybackException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: VideoFrameReleaseControl.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class v {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f54968q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f54969r = 1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f54970s = 2;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f54971t = 3;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f54972u = 4;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f54973v = 5;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final long f54974w = 50000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f54975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x f54976b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f54977c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f54978d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f54981g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f54984j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f54987m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f54988n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f54989o;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f54979e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f54980f = -9223372036854775807L;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f54982h = -9223372036854775807L;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f54983i = -9223372036854775807L;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f54985k = 1.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private androidx.media3.common.util.k f54986l = androidx.media3.common.util.k.f48919a;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f54990p = true;

    /* JADX INFO: compiled from: VideoFrameReleaseControl.java */
    @Target({ElementType.TYPE_USE})
    @h1
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    /* JADX INFO: compiled from: VideoFrameReleaseControl.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f54991a = -9223372036854775807L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f54992b = -9223372036854775807L;

        /* JADX INFO: Access modifiers changed from: private */
        public void h() {
            this.f54991a = -9223372036854775807L;
            this.f54992b = -9223372036854775807L;
        }

        public long f() {
            return this.f54991a;
        }

        public long g() {
            return this.f54992b;
        }
    }

    /* JADX INFO: compiled from: VideoFrameReleaseControl.java */
    public interface c {
        boolean M(long j10, long j11, long j12, boolean z10, boolean z11) throws ExoPlaybackException;

        boolean r(long j10, long j11);

        boolean x(long j10, long j11, boolean z10);
    }

    public v(Context context, c cVar, long j10) {
        this.f54975a = cVar;
        this.f54977c = j10;
        this.f54976b = new x(context);
    }

    private long b(long j10, long j11, long j12) {
        long j13 = (long) ((j12 - j10) / ((double) this.f54985k));
        return this.f54978d ? j13 - (r1.N1(this.f54986l.elapsedRealtime()) - j11) : j13;
    }

    private void g(int i10) {
        this.f54979e = Math.min(this.f54979e, i10);
    }

    private boolean s(long j10, long j11, long j12) {
        if (this.f54983i != -9223372036854775807L && !this.f54984j) {
            return false;
        }
        int i10 = this.f54979e;
        if (i10 == 0) {
            return this.f54978d;
        }
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    throw new IllegalStateException();
                }
                long jN1 = r1.N1(this.f54986l.elapsedRealtime()) - this.f54981g;
                if (!this.f54978d) {
                    return false;
                }
                if (!this.f54989o) {
                    long j13 = this.f54980f;
                    if (j13 == -9223372036854775807L || j13 == j10) {
                        return false;
                    }
                }
                if (!this.f54975a.r(j11, jN1)) {
                    return false;
                }
            } else if (j10 < j12) {
                return false;
            }
        }
        return true;
    }

    public void a() {
        if (this.f54979e == 0) {
            this.f54979e = 1;
        }
    }

    void c() {
        this.f54989o = true;
    }

    public int d(long j10, long j11, long j12, long j13, boolean z10, boolean z11, b bVar) throws ExoPlaybackException {
        bVar.h();
        if (this.f54978d && this.f54980f == -9223372036854775807L) {
            this.f54980f = j11;
        }
        if (this.f54982h != j10) {
            this.f54976b.f(j10);
            this.f54982h = j10;
        }
        bVar.f54991a = b(j11, j12, j10);
        if (z10 && !z11) {
            return 3;
        }
        if (!this.f54987m && this.f54990p) {
            if (this.f54975a.M(bVar.f54991a, j11, j12, z11, true)) {
                return 4;
            }
            if (this.f54978d && bVar.f54991a < 30000) {
                return 3;
            }
            this.f54988n = true;
            return 5;
        }
        if (!this.f54990p) {
            this.f54988n = true;
        }
        if (s(j11, bVar.f54991a, j13)) {
            return 0;
        }
        if (this.f54978d && j11 != this.f54980f) {
            long jNanoTime = this.f54986l.nanoTime();
            bVar.f54992b = this.f54976b.a((bVar.f54991a * 1000) + jNanoTime, j10);
            bVar.f54991a = (bVar.f54992b - jNanoTime) / 1000;
            boolean z12 = (this.f54983i == -9223372036854775807L || this.f54984j) ? false : true;
            if (this.f54975a.M(bVar.f54991a, j11, j12, z11, z12)) {
                return 4;
            }
            if (this.f54975a.x(bVar.f54991a, j12, z11)) {
                return z12 ? 3 : 2;
            }
            if (bVar.f54991a <= f54974w) {
                return 1;
            }
        }
        return 5;
    }

    public boolean e(boolean z10) {
        if (z10 && (this.f54979e == 3 || (this.f54988n && (!this.f54987m || !this.f54990p)))) {
            this.f54983i = -9223372036854775807L;
            return true;
        }
        if (this.f54983i == -9223372036854775807L) {
            return false;
        }
        if (this.f54986l.elapsedRealtime() < this.f54983i) {
            return true;
        }
        this.f54983i = -9223372036854775807L;
        return false;
    }

    public void f(boolean z10) {
        this.f54984j = z10;
        this.f54983i = this.f54977c > 0 ? this.f54986l.elapsedRealtime() + this.f54977c : -9223372036854775807L;
    }

    public boolean h() {
        boolean z10 = this.f54979e != 3;
        this.f54979e = 3;
        this.f54981g = r1.N1(this.f54986l.elapsedRealtime());
        return z10;
    }

    public void i() {
        this.f54978d = true;
        this.f54981g = r1.N1(this.f54986l.elapsedRealtime());
        this.f54976b.i();
    }

    public void j() {
        this.f54978d = false;
        this.f54983i = -9223372036854775807L;
        this.f54976b.j();
    }

    public void k(int i10) {
        if (i10 == 0) {
            this.f54979e = 1;
        } else if (i10 == 1) {
            this.f54979e = 0;
        } else {
            if (i10 != 2) {
                throw new IllegalStateException();
            }
            g(2);
        }
        this.f54976b.h();
    }

    public void l() {
        this.f54976b.h();
        this.f54982h = -9223372036854775807L;
        this.f54980f = -9223372036854775807L;
        g(1);
        this.f54983i = -9223372036854775807L;
        this.f54988n = false;
    }

    public void m(int i10) {
        this.f54976b.m(i10);
    }

    public void n(androidx.media3.common.util.k kVar) {
        this.f54986l = kVar;
    }

    public void o(float f10) {
        this.f54976b.e(f10);
    }

    public void p(@androidx.annotation.q0 Surface surface) {
        this.f54987m = surface != null;
        this.f54988n = false;
        this.f54976b.k(surface);
        g(1);
    }

    public void q(@androidx.annotation.x(from = 0.0d, fromInclusive = false) float f10) {
        com.google.common.base.j0.d(f10 > 0.0f);
        if (f10 == this.f54985k) {
            return;
        }
        this.f54985k = f10;
        this.f54976b.g(f10);
    }

    public void r(boolean z10) {
        this.f54990p = z10;
    }
}