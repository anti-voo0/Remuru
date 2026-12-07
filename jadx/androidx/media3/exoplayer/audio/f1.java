package androidx.media3.exoplayer.audio;

import android.media.AudioTrack;
import android.os.Build;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: AudioTrackPositionTracker.java */
/* JADX INFO: loaded from: classes3.dex */
final class f1 {
    private static final long C = 10000000;
    private static final long D = 1000000;
    private static final int E = 10;
    private static final long F = 5;
    private static final long G = 200;
    private static final int H = 10;
    private static final int I = 30000;
    private static final int J = 500000;
    private boolean A;
    private long B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f50904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.media3.common.util.k f50905b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long[] f50906c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AudioTrack f50907d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f50908e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f50909f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f50910g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private g0 f50911h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f50912i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f50913j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f50914k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f50915l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @androidx.annotation.q0
    private Method f50916m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f50917n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f50918o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f50919p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f50920q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f50921r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f50922s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f50923t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f50924u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f50925v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f50926w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f50927x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f50928y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f50929z;

    /* JADX INFO: compiled from: AudioTrackPositionTracker.java */
    public interface a {
        void a(long j10);

        void b(long j10, long j11, long j12, long j13);

        void c(long j10, long j11, long j12, long j13);

        void d(long j10);
    }

    public f1(a aVar, androidx.media3.common.util.k kVar, AudioTrack audioTrack, int i10, int i11, int i12) {
        aVar.getClass();
        this.f50904a = aVar;
        this.f50905b = kVar;
        this.f50907d = audioTrack;
        try {
            this.f50916m = AudioTrack.class.getMethod("getLatency", null);
        } catch (NoSuchMethodException unused) {
        }
        this.f50906c = new long[10];
        this.f50929z = -9223372036854775807L;
        this.f50928y = -9223372036854775807L;
        this.f50911h = new g0(audioTrack, aVar);
        int sampleRate = audioTrack.getSampleRate();
        this.f50908e = sampleRate;
        boolean zP1 = androidx.media3.common.util.r1.p1(i10);
        this.f50910g = zP1;
        this.f50909f = zP1 ? androidx.media3.common.util.r1.k2(i12 / i11, sampleRate) : -9223372036854775807L;
        this.f50920q = 0L;
        this.f50921r = 0L;
        this.A = false;
        this.B = 0L;
        this.f50924u = -9223372036854775807L;
        this.f50925v = -9223372036854775807L;
        this.f50918o = 0L;
        this.f50917n = 0L;
        this.f50912i = 1.0f;
        this.f50913j = -9223372036854775807L;
    }

    private long c() {
        if (this.f50924u != -9223372036854775807L) {
            return Math.min(this.f50927x, f());
        }
        long jElapsedRealtime = this.f50905b.elapsedRealtime();
        if (jElapsedRealtime - this.f50919p >= F) {
            r(jElapsedRealtime);
            this.f50919p = jElapsedRealtime;
        }
        return this.f50920q + this.B + (this.f50921r << 32);
    }

    private long d(long j10) {
        long jMax = Math.max(0L, (this.f50923t == 0 ? this.f50924u != -9223372036854775807L ? androidx.media3.common.util.r1.k2(f(), this.f50908e) : e() : androidx.media3.common.util.r1.F0(j10 + this.f50914k, this.f50912i)) - this.f50917n);
        return this.f50924u != -9223372036854775807L ? Math.min(androidx.media3.common.util.r1.k2(this.f50927x, this.f50908e), jMax) : jMax;
    }

    private long e() {
        return androidx.media3.common.util.r1.k2(c(), this.f50908e);
    }

    private long f() {
        AudioTrack audioTrack = this.f50907d;
        audioTrack.getClass();
        if (audioTrack.getPlayState() == 2) {
            return this.f50926w;
        }
        return this.f50926w + androidx.media3.common.util.r1.R(androidx.media3.common.util.r1.F0(androidx.media3.common.util.r1.N1(this.f50905b.elapsedRealtime()) - this.f50924u, this.f50912i), this.f50908e);
    }

    private void j() {
        long jNanoTime = this.f50905b.nanoTime() / 1000;
        if (jNanoTime - this.f50915l >= 30000) {
            long jE = e();
            if (jE != 0) {
                this.f50906c[this.f50922s] = androidx.media3.common.util.r1.M0(jE, this.f50912i) - jNanoTime;
                this.f50922s = (this.f50922s + 1) % 10;
                int i10 = this.f50923t;
                if (i10 < 10) {
                    this.f50923t = i10 + 1;
                }
                this.f50915l = jNanoTime;
                this.f50914k = 0L;
                int i11 = 0;
                while (true) {
                    int i12 = this.f50923t;
                    if (i11 >= i12) {
                        break;
                    }
                    this.f50914k = (this.f50906c[i11] / ((long) i12)) + this.f50914k;
                    i11++;
                }
            } else {
                return;
            }
        }
        this.f50911h.i(jNanoTime, this.f50912i, d(jNanoTime), l(jNanoTime));
    }

    private void k(long j10) {
        long j11 = this.f50913j;
        if (j11 == -9223372036854775807L || j10 < j11) {
            return;
        }
        long jCurrentTimeMillis = this.f50905b.currentTimeMillis() - androidx.media3.common.util.r1.Q2(androidx.media3.common.util.r1.M0(j10 - j11, this.f50912i));
        this.f50913j = -9223372036854775807L;
        this.f50904a.a(jCurrentTimeMillis);
    }

    private boolean l(long j10) {
        Method method;
        long j11 = this.f50917n;
        if (this.f50910g && (method = this.f50916m) != null && j10 - this.f50918o >= 500000) {
            try {
                AudioTrack audioTrack = this.f50907d;
                audioTrack.getClass();
                Integer num = (Integer) method.invoke(audioTrack, null);
                androidx.media3.common.util.r1.o(num);
                long jIntValue = (((long) num.intValue()) * 1000) - this.f50909f;
                this.f50917n = jIntValue;
                long jMax = Math.max(jIntValue, 0L);
                this.f50917n = jMax;
                if (jMax > C) {
                    this.f50904a.d(jMax);
                    this.f50917n = 0L;
                }
            } catch (Exception unused) {
                this.f50916m = null;
            }
            this.f50918o = j10;
        }
        return j11 != this.f50917n;
    }

    private void o() {
        this.f50914k = 0L;
        this.f50923t = 0;
        this.f50922s = 0;
        this.f50915l = 0L;
        this.f50928y = -9223372036854775807L;
        this.f50929z = -9223372036854775807L;
    }

    private void r(long j10) {
        AudioTrack audioTrack = this.f50907d;
        audioTrack.getClass();
        int playState = audioTrack.getPlayState();
        if (playState == 1) {
            return;
        }
        long playbackHeadPosition = ((long) audioTrack.getPlaybackHeadPosition()) & 4294967295L;
        if (Build.VERSION.SDK_INT <= 29) {
            if (playbackHeadPosition == 0 && this.f50920q > 0 && playState == 3) {
                if (this.f50925v == -9223372036854775807L) {
                    this.f50925v = j10;
                    return;
                }
                return;
            }
            this.f50925v = -9223372036854775807L;
        }
        long j11 = this.f50920q;
        if (j11 > playbackHeadPosition) {
            if (this.A) {
                this.B += j11;
                this.A = false;
            } else {
                this.f50921r++;
            }
        }
        this.f50920q = playbackHeadPosition;
    }

    public void a() {
        this.A = true;
        this.f50911h.d();
    }

    public long b() {
        AudioTrack audioTrack = this.f50907d;
        audioTrack.getClass();
        if (audioTrack.getPlayState() == 3) {
            j();
        }
        long jNanoTime = this.f50905b.nanoTime() / 1000;
        boolean zF = this.f50911h.f();
        long jE = zF ? this.f50911h.e(jNanoTime, this.f50912i) : d(jNanoTime);
        int playState = audioTrack.getPlayState();
        if (playState != 3) {
            if (playState == 1) {
                k(jE);
            }
            return jE;
        }
        if (zF || !this.f50911h.h()) {
            k(jE);
        }
        long j10 = this.f50929z;
        if (j10 != -9223372036854775807L) {
            long j11 = jE - this.f50928y;
            long jF0 = androidx.media3.common.util.r1.F0(jNanoTime - j10, this.f50912i);
            long j12 = this.f50928y + jF0;
            long jAbs = Math.abs(j12 - jE);
            if (j11 != 0 && jAbs < 1000000) {
                long j13 = (jF0 * 10) / 100;
                jE = androidx.media3.common.util.r1.y(jE, j12 - j13, j12 + j13);
            }
        }
        this.f50929z = jNanoTime;
        this.f50928y = jE;
        return jE;
    }

    public void g(long j10) {
        this.f50926w = c();
        this.f50924u = androidx.media3.common.util.r1.N1(this.f50905b.elapsedRealtime());
        this.f50927x = j10;
    }

    public boolean h() {
        AudioTrack audioTrack = this.f50907d;
        audioTrack.getClass();
        return audioTrack.getPlayState() == 3;
    }

    public boolean i(long j10) {
        return this.f50925v != -9223372036854775807L && j10 > 0 && this.f50905b.elapsedRealtime() - this.f50925v >= G;
    }

    public void m() {
        o();
        if (this.f50924u == -9223372036854775807L) {
            this.f50911h.j();
        }
        this.f50926w = c();
    }

    public void n() {
        o();
        this.f50911h = new g0(this.f50907d, this.f50904a);
        this.f50920q = 0L;
        this.f50921r = 0L;
        this.A = false;
        this.B = 0L;
        this.f50924u = -9223372036854775807L;
        this.f50925v = -9223372036854775807L;
        this.f50918o = 0L;
        this.f50917n = 0L;
        this.f50912i = 1.0f;
        this.f50913j = -9223372036854775807L;
    }

    public void p(float f10) {
        this.f50912i = f10;
        this.f50911h.j();
        o();
    }

    public void q() {
        if (this.f50924u != -9223372036854775807L) {
            this.f50924u = androidx.media3.common.util.r1.N1(this.f50905b.elapsedRealtime());
        }
        this.f50913j = e();
        this.f50911h.j();
    }
}