package androidx.media3.exoplayer.audio;

import android.media.AudioTimestamp;
import android.media.AudioTrack;
import androidx.media3.exoplayer.audio.f1;

/* JADX INFO: compiled from: AudioTimestampPoller.java */
/* JADX INFO: loaded from: classes3.dex */
final class g0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f50932j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f50933k = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f50934l = 2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f50935m = 3;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f50936n = 4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f50937o = 10000;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f50938p = 10000000;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f50939q = 500000;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f50940r = 500000;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final long f50941s = 1000;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f50942t = 2000000;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final long f50943u = 5000000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f50944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f50945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f1.a f50946c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f50947d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f50948e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f50949f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f50950g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f50951h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f50952i;

    /* JADX INFO: compiled from: AudioTimestampPoller.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AudioTrack f50953a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AudioTimestamp f50954b = new AudioTimestamp();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f50955c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f50956d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f50957e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f50958f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f50959g;

        public a(AudioTrack audioTrack) {
            this.f50953a = audioTrack;
        }

        public void a() {
            this.f50958f = true;
        }

        public long b() {
            return this.f50957e;
        }

        public long c() {
            return this.f50954b.nanoTime / 1000;
        }

        public boolean d() {
            boolean timestamp = this.f50953a.getTimestamp(this.f50954b);
            if (timestamp) {
                long j10 = this.f50954b.framePosition;
                long j11 = this.f50956d;
                if (j11 > j10) {
                    if (this.f50958f) {
                        this.f50959g += j11;
                        this.f50958f = false;
                    } else {
                        this.f50955c++;
                    }
                }
                this.f50956d = j10;
                this.f50957e = j10 + this.f50959g + (this.f50955c << 32);
            }
            return timestamp;
        }
    }

    public g0(AudioTrack audioTrack, f1.a aVar) {
        this.f50944a = new a(audioTrack);
        this.f50945b = audioTrack.getSampleRate();
        this.f50946c = aVar;
        k(0);
    }

    private void a(long j10, float f10, long j11) {
        long jC = this.f50944a.c();
        long jB = b(j10, f10);
        if (Math.abs(jC - j10) > 5000000) {
            this.f50946c.c(this.f50944a.b(), jC, j10, j11);
            k(4);
        } else if (Math.abs(jB - j11) > 5000000) {
            this.f50946c.b(this.f50944a.b(), jC, j10, j11);
            k(4);
        } else if (this.f50947d == 4) {
            k(0);
        }
    }

    private long b(long j10, float f10) {
        return c(this.f50944a.b(), this.f50944a.c(), j10, f10);
    }

    private long c(long j10, long j11, long j12, float f10) {
        return androidx.media3.common.util.r1.F0(j12 - j11, f10) + androidx.media3.common.util.r1.k2(j10, this.f50945b);
    }

    private boolean g(long j10, float f10) {
        long jB = this.f50944a.b();
        long j11 = this.f50951h;
        if (jB <= j11) {
            return false;
        }
        return Math.abs(b(j10, f10) - c(j11, this.f50952i, j10, f10)) < 1000;
    }

    private void k(int i10) {
        this.f50947d = i10;
        if (i10 == 0) {
            this.f50950g = 0L;
            this.f50951h = -1L;
            this.f50952i = -9223372036854775807L;
            this.f50948e = System.nanoTime() / 1000;
            this.f50949f = 10000L;
            return;
        }
        if (i10 == 1) {
            this.f50949f = 10000L;
            return;
        }
        if (i10 == 2 || i10 == 3) {
            this.f50949f = 10000000L;
        } else {
            if (i10 != 4) {
                throw new IllegalStateException();
            }
            this.f50949f = 500000L;
        }
    }

    public void d() {
        this.f50944a.a();
    }

    public long e(long j10, float f10) {
        return b(j10, f10);
    }

    public boolean f() {
        return this.f50947d == 2;
    }

    public boolean h() {
        int i10 = this.f50947d;
        return i10 == 0 || i10 == 1;
    }

    public void i(long j10, float f10, long j11, boolean z10) {
        if (z10 || j10 - this.f50950g >= this.f50949f) {
            this.f50950g = j10;
            boolean zD = this.f50944a.d();
            if (zD) {
                a(j10, f10, j11);
            }
            int i10 = this.f50947d;
            if (i10 == 0) {
                if (!zD) {
                    if (j10 - this.f50948e > 500000) {
                        k(3);
                        return;
                    }
                    return;
                } else {
                    if (this.f50944a.c() >= this.f50948e) {
                        this.f50951h = this.f50944a.b();
                        this.f50952i = this.f50944a.c();
                        k(1);
                        return;
                    }
                    return;
                }
            }
            if (i10 == 1) {
                if (!zD) {
                    k(0);
                    return;
                }
                if (g(j10, f10)) {
                    k(2);
                    return;
                } else if (j10 - this.f50948e > z1.A) {
                    k(3);
                    return;
                } else {
                    this.f50951h = this.f50944a.b();
                    this.f50952i = this.f50944a.c();
                    return;
                }
            }
            if (i10 == 2) {
                if (zD) {
                    return;
                }
                k(0);
            } else if (i10 != 3) {
                if (i10 != 4) {
                    throw new IllegalStateException();
                }
            } else if (zD) {
                k(0);
            }
        }
    }

    public void j() {
        k(0);
    }
}