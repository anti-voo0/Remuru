package androidx.media3.exoplayer.audio;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.m0;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.analytics.j4;
import androidx.media3.exoplayer.audio.AudioOutput;
import androidx.media3.exoplayer.audio.AudioOutputProvider;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.audio.e1;
import androidx.media3.exoplayer.audio.p1;
import androidx.media3.exoplayer.audio.q;
import com.google.common.collect.k6;
import com.google.common.collect.mb;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: DefaultAudioSink.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class o1 implements AudioSink {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private static final int f51023m0 = 1000000;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private static final int f51024n0 = 300000;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private static final int f51025o0 = 100;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static final int f51026p0 = 20;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final float f51027q0 = 1.0f;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final float f51028r0 = 0.1f;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final float f51029s0 = 8.0f;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static final float f51030t0 = 0.1f;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static final float f51031u0 = 8.0f;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private static final boolean f51032v0 = false;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static final int f51033w0 = 0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public static final int f51034x0 = 1;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public static final int f51035y0 = 2;
    private androidx.media3.common.audio.o A;
    private AudioOutputProvider B;
    private AudioOutputProvider.d C;

    @androidx.annotation.q0
    private AudioOutput D;
    private androidx.media3.common.h E;

    @androidx.annotation.q0
    private j F;
    private j G;
    private androidx.media3.common.l1 H;
    private boolean I;
    private long J;
    private long K;
    private long L;
    private long M;
    private int N;
    private boolean O;
    private boolean P;
    private long Q;
    private float R;

    @androidx.annotation.q0
    private ByteBuffer S;
    private int T;

    @androidx.annotation.q0
    private ByteBuffer U;
    private boolean V;
    private boolean W;
    private boolean X;
    private boolean Y;
    private boolean Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private int f51037a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private boolean f51038b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private androidx.media3.common.m f51039c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    @androidx.annotation.q0
    private AudioDeviceInfo f51040d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private int f51041e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private boolean f51042f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private long f51043g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.q0
    private final Context f51044h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private boolean f51045h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final androidx.media3.common.audio.p f51046i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private boolean f51047i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f51048j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private long f51049j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final g1 f51050k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private long f51051k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final g2 f51052l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private Handler f51053l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final androidx.media3.common.audio.g0 f51054m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final f2 f51055n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final k6<AudioProcessor> f51056o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final ArrayDeque<j> f51057p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f51058q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f51059r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @androidx.annotation.q0
    private c f51060s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final l<AudioSink.InitializationException> f51061t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final l<AudioSink.WriteException> f51062u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @androidx.annotation.q0
    private final ExoPlayer.a f51063v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @androidx.annotation.q0
    private j4 f51064w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @androidx.annotation.q0
    private AudioSink.b f51065x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @androidx.annotation.q0
    private h f51066y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private h f51067z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private static final String f51036z0 = "DefaultAudioSink";
    private static final AtomicInteger A0 = new AtomicInteger();

    /* JADX INFO: compiled from: DefaultAudioSink.java */
    public interface b {
        q a(androidx.media3.common.m0 m0Var, androidx.media3.common.h hVar);
    }

    /* JADX INFO: compiled from: DefaultAudioSink.java */
    private final class c implements AudioOutput.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AudioOutputProvider.e f51068a;

        @Override // androidx.media3.exoplayer.audio.AudioOutput.a
        public void a(long j10) {
            if (equals(o1.this.f51060s) && o1.this.f51065x != null) {
                o1.this.f51065x.a(j10);
            }
        }

        @Override // androidx.media3.exoplayer.audio.AudioOutput.a
        public void b() {
            o1.A0.getAndDecrement();
            if (o1.this.f51065x != null) {
                AudioSink.b bVar = o1.this.f51065x;
                AudioOutputProvider.e eVar = this.f51068a;
                bVar.d(new AudioSink.a(eVar.f50753a, eVar.f50754b, eVar.f50755c, eVar.f50756d, eVar.f50757e, eVar.f50758f));
            }
        }

        @Override // androidx.media3.exoplayer.audio.AudioOutput.a
        public void c() {
            long jK2;
            if (equals(o1.this.f51060s) && o1.this.f51065x != null) {
                if (o1.this.f51067z.f51086d != -1) {
                    long j10 = o1.this.f51067z.f51087e.f50758f / o1.this.f51067z.f51086d;
                    AudioOutput audioOutput = o1.this.D;
                    audioOutput.getClass();
                    jK2 = androidx.media3.common.util.r1.k2(j10, audioOutput.t());
                } else {
                    jK2 = -9223372036854775807L;
                }
                o1.this.f51065x.h(o1.this.f51067z.f51087e.f50758f, androidx.media3.common.util.r1.Q2(jK2), SystemClock.elapsedRealtime() - o1.this.f51043g0);
            }
        }

        @Override // androidx.media3.exoplayer.audio.AudioOutput.a
        public void d() {
            if (equals(o1.this.f51060s) && o1.this.f51065x != null && o1.this.Y) {
                o1.this.f51065x.l();
            }
        }

        @Override // androidx.media3.exoplayer.audio.AudioOutput.a
        public void e() {
            if (equals(o1.this.f51060s) && o1.this.W) {
                o1.this.X = true;
            }
        }

        private c(AudioOutputProvider.e eVar) {
            this.f51068a = eVar;
        }
    }

    /* JADX INFO: compiled from: DefaultAudioSink.java */
    @Deprecated
    public interface d extends androidx.media3.common.audio.p {
    }

    /* JADX INFO: compiled from: DefaultAudioSink.java */
    public interface e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f51070a = new p1(new p1.a());

        int a(int i10, int i11, int i12, int i13, int i14, int i15, double d10);
    }

    /* JADX INFO: compiled from: DefaultAudioSink.java */
    @Deprecated
    public interface f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f51071a = new q1();

        default int a(int i10) {
            return androidx.media3.common.util.r1.d0(i10);
        }

        AudioTrack b(AudioSink.a aVar, androidx.media3.common.h hVar, int i10, @androidx.annotation.q0 Context context);
    }

    /* JADX INFO: compiled from: DefaultAudioSink.java */
    private static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.media3.common.m0 f51083a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final androidx.media3.common.m0 f51084b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f51085c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f51086d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final AudioOutputProvider.e f51087e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final androidx.media3.common.audio.o f51088f;

        /* JADX INFO: Access modifiers changed from: private */
        public AudioSink.a l() {
            AudioOutputProvider.e eVar = this.f51087e;
            return new AudioSink.a(eVar.f50753a, eVar.f50754b, eVar.f50755c, eVar.f50756d, eVar.f50757e, eVar.f50758f);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public h m(AudioOutputProvider.e eVar) {
            return new h(this.f51083a, this.f51084b, this.f51085c, this.f51086d, eVar, this.f51088f);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long n(long j10) {
            return androidx.media3.common.util.r1.k2(j10, this.f51087e.f50754b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long o(long j10) {
            return androidx.media3.common.util.r1.k2(j10, this.f51083a.I);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean p() {
            return Objects.equals(this.f51083a.f48328p, "audio/raw");
        }

        private h(androidx.media3.common.m0 m0Var, androidx.media3.common.m0 m0Var2, int i10, int i11, AudioOutputProvider.e eVar, androidx.media3.common.audio.o oVar) {
            this.f51083a = m0Var;
            this.f51084b = m0Var2;
            this.f51085c = i10;
            this.f51086d = i11;
            this.f51087e = eVar;
            this.f51088f = oVar;
        }
    }

    /* JADX INFO: compiled from: DefaultAudioSink.java */
    public static class i implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AudioProcessor[] f51089a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final z1 f51090b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final androidx.media3.common.audio.c0 f51091c;

        public i(AudioProcessor... audioProcessorArr) {
            this(audioProcessorArr, new z1(), new androidx.media3.common.audio.c0());
        }

        @Override // androidx.media3.common.audio.p
        public AudioProcessor[] a() {
            return this.f51089a;
        }

        @Override // androidx.media3.common.audio.p
        public androidx.media3.common.l1 b(androidx.media3.common.l1 l1Var) {
            this.f51091c.n(l1Var.f48274a);
            this.f51091c.m(l1Var.f48275b);
            return l1Var;
        }

        @Override // androidx.media3.common.audio.p
        public long c() {
            return this.f51090b.w();
        }

        @Override // androidx.media3.common.audio.p
        public long d(long j10) {
            return this.f51091c.isActive() ? this.f51091c.i(j10) : j10;
        }

        @Override // androidx.media3.common.audio.p
        public boolean e(boolean z10) {
            this.f51090b.F(z10);
            return z10;
        }

        public i(AudioProcessor[] audioProcessorArr, z1 z1Var, androidx.media3.common.audio.c0 c0Var) {
            AudioProcessor[] audioProcessorArr2 = new AudioProcessor[audioProcessorArr.length + 2];
            this.f51089a = audioProcessorArr2;
            System.arraycopy(audioProcessorArr, 0, audioProcessorArr2, 0, audioProcessorArr.length);
            this.f51090b = z1Var;
            this.f51091c = c0Var;
            audioProcessorArr2[audioProcessorArr.length] = z1Var;
            audioProcessorArr2[audioProcessorArr.length + 1] = c0Var;
        }
    }

    /* JADX INFO: compiled from: DefaultAudioSink.java */
    private static final class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.media3.common.l1 f51092a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f51093b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f51094c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f51095d;

        private j(androidx.media3.common.l1 l1Var, long j10, long j11) {
            this.f51092a = l1Var;
            this.f51093b = j10;
            this.f51094c = j11;
        }
    }

    /* JADX INFO: compiled from: DefaultAudioSink.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface k {
    }

    /* JADX INFO: compiled from: DefaultAudioSink.java */
    private static final class l<T extends Exception> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final int f51096d = 200;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final int f51097e = 50;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @androidx.annotation.q0
        private T f51098a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f51099b = -9223372036854775807L;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f51100c = -9223372036854775807L;

        public void a() {
            this.f51098a = null;
            this.f51099b = -9223372036854775807L;
            this.f51100c = -9223372036854775807L;
        }

        public boolean b() {
            if (this.f51098a == null) {
                return false;
            }
            return o1.i0() || SystemClock.elapsedRealtime() < this.f51100c;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: T extends java.lang.Exception */
        public void c(T t10) throws Exception {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (this.f51098a == null) {
                this.f51098a = t10;
            }
            if (this.f51099b == -9223372036854775807L && !o1.i0()) {
                this.f51099b = 200 + jElapsedRealtime;
            }
            long j10 = this.f51099b;
            if (j10 == -9223372036854775807L || jElapsedRealtime < j10) {
                this.f51100c = jElapsedRealtime + 50;
                return;
            }
            T t11 = this.f51098a;
            if (t11 != t10) {
                t11.addSuppressed(t10);
            }
            T t12 = this.f51098a;
            a();
            throw t12;
        }
    }

    private boolean A0(int i10) {
        return this.f51048j && androidx.media3.common.util.r1.o1(i10);
    }

    private boolean B0() {
        h hVar = this.f51067z;
        return hVar != null && hVar.f51087e.f50762j;
    }

    public static /* synthetic */ void G(o1 o1Var) {
        AudioSink.b bVar = o1Var.f51065x;
        if (bVar != null) {
            bVar.i();
        }
    }

    private void S(long j10) {
        androidx.media3.common.l1 l1VarB;
        if (B0()) {
            l1VarB = androidx.media3.common.l1.f48271d;
        } else {
            l1VarB = z0() ? this.f51046i.b(this.H) : androidx.media3.common.l1.f48271d;
            this.H = l1VarB;
        }
        androidx.media3.common.l1 l1Var = l1VarB;
        this.I = z0() ? this.f51046i.e(this.I) : false;
        this.f51057p.add(new j(l1Var, Math.max(0L, j10), this.f51067z.n(f0())));
        y0();
        AudioSink.b bVar = this.f51065x;
        if (bVar != null) {
            bVar.e(this.I);
        }
    }

    private long T(long j10) {
        while (!this.f51057p.isEmpty() && j10 >= this.f51057p.getFirst().f51094c) {
            this.G = this.f51057p.remove();
        }
        j jVar = this.G;
        long j11 = j10 - jVar.f51094c;
        long jF0 = androidx.media3.common.util.r1.F0(j11, jVar.f51092a.f48274a);
        if (!this.f51057p.isEmpty()) {
            j jVar2 = this.G;
            return jVar2.f51093b + jF0 + jVar2.f51095d;
        }
        long jD = this.f51046i.d(j11);
        j jVar3 = this.G;
        long j12 = jVar3.f51093b + jD;
        jVar3.f51095d = jD - jF0;
        return j12;
    }

    private long U(long j10) {
        long jC = this.f51046i.c();
        long jN = j10 + this.f51067z.n(jC);
        long j11 = this.f51049j0;
        if (jC > j11) {
            long jN2 = this.f51067z.n(jC - j11);
            this.f51049j0 = jC;
            g0(jN2);
        }
        return jN;
    }

    private AudioOutput V(AudioOutputProvider.e eVar) throws AudioSink.InitializationException {
        try {
            return this.B.k(eVar);
        } catch (AudioOutputProvider.InitializationException e10) {
            AudioSink.InitializationException initializationException = new AudioSink.InitializationException(0, eVar.f50754b, eVar.f50755c, eVar.f50753a, eVar.f50758f, this.f51067z.f51083a, eVar.f50757e, e10);
            AudioSink.b bVar = this.f51065x;
            if (bVar == null) {
                throw initializationException;
            }
            bVar.f(initializationException);
            throw initializationException;
        }
    }

    private AudioOutput W() throws AudioSink.InitializationException {
        try {
            return V(this.f51067z.f51087e);
        } catch (AudioSink.InitializationException e10) {
            int i10 = this.f51067z.f51087e.f50758f;
            while (i10 > 1000000) {
                i10 /= 2;
                int i11 = this.f51067z.f51086d != -1 ? this.f51067z.f51086d : 1;
                int i12 = i10 % i11;
                if (i12 != 0) {
                    i10 = (i11 - i12) + i10;
                }
                AudioOutputProvider.e.a aVarA = this.f51067z.f51087e.a();
                aVarA.o(i10);
                AudioOutputProvider.e eVarL = aVarA.l();
                try {
                    AudioOutput audioOutputV = V(eVarL);
                    this.f51067z = this.f51067z.m(eVarL);
                    return audioOutputV;
                } catch (AudioSink.InitializationException e11) {
                    e10.addSuppressed(e11);
                }
            }
            m0();
            throw e10;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void X(long j10) throws Exception {
        AudioSink.b bVar;
        if (this.U == null || this.f51062u.b()) {
            return;
        }
        int iRemaining = this.U.remaining();
        try {
            boolean zP = this.D.p(this.U, this.T, j10);
            this.f51043g0 = SystemClock.elapsedRealtime();
            this.f51062u.a();
            if (this.D.v()) {
                if (this.M > 0) {
                    this.f51047i0 = false;
                }
                if (this.Y && (bVar = this.f51065x) != null && !zP && !this.f51047i0) {
                    bVar.j();
                }
            }
            if (this.f51067z.p()) {
                this.L += (long) (iRemaining - this.U.remaining());
            }
            if (zP) {
                if (!this.f51067z.p()) {
                    com.google.common.base.j0.g0(this.U == this.S);
                    this.M = (((long) this.N) * ((long) this.T)) + this.M;
                }
                this.U = null;
            }
        } catch (AudioOutput.WriteException e10) {
            if (!e10.f50720b) {
                z = false;
            } else if (f0() <= 0) {
                if (this.D.v()) {
                    m0();
                }
            }
            AudioSink.WriteException writeException = new AudioSink.WriteException(e10.f50719a, this.f51067z.f51083a, z);
            AudioSink.b bVar2 = this.f51065x;
            if (bVar2 != null) {
                bVar2.f(writeException);
            }
            if (e10.f50720b) {
                throw writeException;
            }
            this.f51062u.c(writeException);
        }
    }

    private boolean Y() throws Exception {
        ByteBuffer byteBuffer;
        if (!this.A.h()) {
            X(Long.MIN_VALUE);
            return this.U == null;
        }
        this.A.j();
        q0(Long.MIN_VALUE);
        return this.A.g() && ((byteBuffer = this.U) == null || !byteBuffer.hasRemaining());
    }

    @androidx.annotation.x0(34)
    private static int Z(Context context) {
        return t0(context.getDeviceId());
    }

    private AudioOutputProvider.b a0(androidx.media3.common.m0 m0Var) {
        return b0(m0Var, -1);
    }

    private AudioOutputProvider.b b0(androidx.media3.common.m0 m0Var, int i10) {
        AudioOutputProvider.b.a aVar = new AudioOutputProvider.b.a(m0Var);
        aVar.l(this.E);
        aVar.n(this.f51048j);
        aVar.p(this.f51058q);
        aVar.o(this.f51059r != 0);
        aVar.s(this.f51040d0);
        aVar.m(this.f51037a0);
        aVar.q(this.f51042f0);
        aVar.r(i10);
        aVar.t(this.f51041e0);
        return aVar.k();
    }

    static int c0(int i10, ByteBuffer byteBuffer) {
        if (i10 == 20) {
            return androidx.media3.container.j.h(byteBuffer);
        }
        if (i10 != 30) {
            switch (i10) {
                case 5:
                case 6:
                    break;
                case 7:
                case 8:
                    break;
                case 9:
                    int iM = androidx.media3.extractor.o0.m(androidx.media3.common.util.r1.h0(byteBuffer, byteBuffer.position()));
                    if (iM != -1) {
                        return iM;
                    }
                    throw new IllegalArgumentException();
                case 10:
                    return 1024;
                case 11:
                case 12:
                    return 2048;
                default:
                    switch (i10) {
                        case 14:
                            int iB = androidx.media3.extractor.b.b(byteBuffer);
                            if (iB == -1) {
                                return 0;
                            }
                            return androidx.media3.extractor.b.i(byteBuffer, iB) * 16;
                        case 15:
                            return 512;
                        case 16:
                            return 1024;
                        case 17:
                            return androidx.media3.extractor.c.f(byteBuffer);
                        case 18:
                            break;
                        default:
                            throw new IllegalStateException(android.support.v4.media.a.a("Unexpected audio encoding: ", i10));
                    }
                    break;
            }
            return androidx.media3.extractor.b.e(byteBuffer);
        }
        return androidx.media3.extractor.p.g(byteBuffer);
    }

    private static int d0(int i10) {
        int iB = androidx.media3.extractor.v.b(i10);
        com.google.common.base.j0.g0(iB != -2147483647);
        return iB;
    }

    private long e0() {
        return this.f51067z.p() ? this.J / ((long) this.f51067z.f51085c) : this.K;
    }

    private long f0() {
        return this.f51067z.p() ? androidx.media3.common.util.r1.r(this.L, this.f51067z.f51086d) : this.M;
    }

    private void g0(long j10) {
        this.f51051k0 += j10;
        if (this.f51053l0 == null) {
            this.f51053l0 = new Handler(Looper.myLooper());
        }
        this.f51053l0.removeCallbacksAndMessages(null);
        this.f51053l0.postDelayed(new Runnable() { // from class: androidx.media3.exoplayer.audio.n1
            @Override // java.lang.Runnable
            public final void run() {
                this.f51019a.o0();
            }
        }, 100L);
    }

    private boolean h0(long j10) {
        long j11 = this.D.j();
        AudioOutput audioOutput = this.D;
        audioOutput.getClass();
        return j10 > androidx.media3.common.util.r1.R(j11, audioOutput.t());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean i0() {
        return A0.get() > 0;
    }

    private boolean j0() throws AudioSink.InitializationException {
        if (this.f51061t.b()) {
            return false;
        }
        this.D = W();
        c cVar = new c(this.f51067z.f51087e);
        this.f51060s = cVar;
        this.D.r(cVar);
        if (this.f51063v != null) {
            this.D.v();
        }
        if (this.D.v() && this.f51067z.f51087e.f50763k) {
            this.D.k(this.f51067z.f51083a.K, this.f51067z.f51083a.L);
        }
        j4 j4Var = this.f51064w;
        if (j4Var != null) {
            this.D.e(j4Var);
        }
        x0();
        int i10 = this.f51039c0.f48285a;
        if (i10 != 0) {
            this.D.n(i10);
            this.D.u(this.f51039c0.f48286b);
        }
        AudioDeviceInfo audioDeviceInfo = this.f51040d0;
        if (audioDeviceInfo != null) {
            this.D.i(audioDeviceInfo);
        }
        this.P = true;
        int iS = this.D.s();
        boolean z10 = iS != this.f51037a0;
        this.f51037a0 = iS;
        AudioSink.b bVar = this.f51065x;
        if (bVar != null) {
            bVar.c(this.f51067z.l());
            if (z10) {
                this.f51038b0 = true;
                h hVar = this.f51067z;
                AudioOutputProvider.e.a aVarA = hVar.f51087e.a();
                aVarA.n(this.f51037a0);
                this.f51067z = hVar.m(aVarA.l());
                h hVar2 = this.f51066y;
                if (hVar2 != null) {
                    AudioOutputProvider.e.a aVarA2 = hVar2.f51087e.a();
                    aVarA2.n(this.f51037a0);
                    this.f51066y = hVar2.m(aVarA2.l());
                }
                this.f51065x.b(this.f51037a0);
            }
        }
        return true;
    }

    private boolean k0() {
        return this.D != null;
    }

    private void l0() {
        if (this.C != null || this.f51044h == null) {
            return;
        }
        AudioOutputProvider.d dVar = new AudioOutputProvider.d() { // from class: androidx.media3.exoplayer.audio.m1
            @Override // androidx.media3.exoplayer.audio.AudioOutputProvider.d
            public final void a() {
                o1.G(this.f51017a);
            }
        };
        this.C = dVar;
        this.B.m(dVar);
    }

    private void m0() {
        if (this.f51067z.f51087e.f50757e) {
            this.f51045h0 = true;
        }
    }

    private ByteBuffer n0(ByteBuffer byteBuffer) {
        if (this.f51067z.p()) {
            int iR = (int) androidx.media3.common.util.r1.R(androidx.media3.common.util.r1.N1(20L), this.f51067z.f51087e.f50754b);
            long jF0 = f0();
            if (jF0 < iR) {
                return y1.a(byteBuffer, this.f51067z.f51087e.f50753a, this.f51067z.f51086d, (int) jF0, iR);
            }
        }
        return byteBuffer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o0() {
        if (this.f51051k0 >= 300000) {
            this.f51065x.g();
            this.f51051k0 = 0L;
        }
    }

    private void p0() {
        if (this.W) {
            return;
        }
        this.W = true;
        if (this.D.v()) {
            this.X = false;
        }
        this.D.stop();
    }

    private void q0(long j10) throws Exception {
        X(j10);
        if (this.U != null) {
            return;
        }
        if (!this.A.h()) {
            ByteBuffer byteBuffer = this.S;
            if (byteBuffer != null) {
                w0(byteBuffer);
                X(j10);
                return;
            }
            return;
        }
        while (!this.A.g()) {
            do {
                ByteBuffer byteBufferE = this.A.e();
                if (byteBufferE.hasRemaining()) {
                    w0(byteBufferE);
                    X(j10);
                } else {
                    ByteBuffer byteBuffer2 = this.S;
                    if (byteBuffer2 == null || !byteBuffer2.hasRemaining()) {
                        return;
                    } else {
                        this.A.k(this.S);
                    }
                }
            } while (this.U == null);
            return;
        }
    }

    private void r0() {
        if (this.f51067z != null) {
            h hVar = this.f51066y;
            if (hVar != null) {
                this.f51067z = hVar;
                this.f51066y = null;
            }
            try {
                this.f51067z = new h(this.f51067z.f51083a, this.f51067z.f51084b, this.f51067z.f51085c, this.f51067z.f51086d, this.B.l(b0(this.f51067z.f51084b, -1)), this.f51067z.f51088f);
            } catch (AudioOutputProvider.ConfigurationException e10) {
                throw new IllegalStateException(new AudioSink.ConfigurationException(e10, this.f51067z.f51083a));
            }
        }
        flush();
    }

    private void s0() {
        this.J = 0L;
        this.K = 0L;
        this.L = 0L;
        this.M = 0L;
        this.f51047i0 = false;
        this.N = 0;
        this.G = new j(this.H, 0L, 0L);
        this.Q = 0L;
        this.F = null;
        this.f51057p.clear();
        this.S = null;
        this.T = 0;
        this.U = null;
        this.W = false;
        this.V = false;
        this.X = false;
        this.f51052l.p();
        y0();
    }

    private static int t0(int i10) {
        if (i10 == 0 || i10 == -1) {
            return -1;
        }
        return i10;
    }

    private void u0() {
        if (k0()) {
            this.D.c(this.H);
            this.H = this.D.d();
        }
    }

    private void v0(androidx.media3.common.l1 l1Var) {
        j jVar = new j(l1Var, -9223372036854775807L, -9223372036854775807L);
        if (k0()) {
            this.F = jVar;
        } else {
            this.G = jVar;
        }
    }

    private void w0(ByteBuffer byteBuffer) {
        com.google.common.base.j0.g0(this.U == null);
        if (byteBuffer.hasRemaining()) {
            this.U = n0(byteBuffer);
        }
    }

    private void x0() {
        if (k0()) {
            this.D.g(this.R);
        }
    }

    private void y0() {
        androidx.media3.common.audio.o oVar = this.f51067z.f51088f;
        this.A = oVar;
        oVar.b();
    }

    private boolean z0() {
        return (this.f51042f0 || !this.f51067z.p() || A0(this.f51067z.f51083a.J)) ? false : true;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void A(AudioOutputProvider audioOutputProvider) {
        if (audioOutputProvider.equals(this.B)) {
            return;
        }
        this.B.release();
        this.B = audioOutputProvider;
        AudioOutputProvider.d dVar = this.C;
        if (dVar != null) {
            audioOutputProvider.m(dVar);
        }
        r0();
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x0102, code lost:
    
        if (r5 == 0) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0093 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x019c  */
    @Override // androidx.media3.exoplayer.audio.AudioSink
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean B(ByteBuffer byteBuffer, long j10, int i10) throws Exception {
        AudioSink.b bVar;
        ByteBuffer byteBuffer2 = this.S;
        com.google.common.base.j0.d(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.f51066y == null) {
            if (k0()) {
                try {
                    if (j0()) {
                        this.f51061t.a();
                        if (this.P) {
                            this.Q = Math.max(0L, j10);
                            this.O = false;
                            this.P = false;
                            if (B0()) {
                                u0();
                            }
                            S(j10);
                            if (this.Y) {
                                play();
                            }
                        }
                        if (this.S == null) {
                            com.google.common.base.j0.d(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
                            if (byteBuffer.hasRemaining()) {
                                if (!this.f51067z.p() && this.N == 0) {
                                    int iC0 = c0(this.f51067z.f51087e.f50753a, byteBuffer);
                                    this.N = iC0;
                                }
                                if (this.F == null) {
                                    long jO = this.Q + this.f51067z.o(e0() - this.f51052l.o());
                                    if (!this.O && Math.abs(jO - j10) > 200000) {
                                        bVar = this.f51065x;
                                        if (bVar != null) {
                                            bVar.f(new AudioSink.UnexpectedDiscontinuityException(j10, jO));
                                        }
                                        this.O = true;
                                    }
                                    if (this.O) {
                                        if (Y()) {
                                            long j11 = j10 - jO;
                                            this.Q += j11;
                                            this.O = false;
                                            S(j10);
                                            AudioSink.b bVar2 = this.f51065x;
                                            if (bVar2 != null && j11 != 0) {
                                                bVar2.k();
                                            }
                                        }
                                    }
                                    if (this.f51067z.p()) {
                                        this.K = (((long) this.N) * ((long) i10)) + this.K;
                                    } else {
                                        this.J += (long) byteBuffer.remaining();
                                    }
                                    this.S = byteBuffer;
                                    this.T = i10;
                                    q0(j10);
                                    if (!this.S.hasRemaining()) {
                                    }
                                } else if (Y()) {
                                    S(j10);
                                    this.F = null;
                                    long jO2 = this.Q + this.f51067z.o(e0() - this.f51052l.o());
                                    if (!this.O) {
                                        bVar = this.f51065x;
                                        if (bVar != null) {
                                        }
                                        this.O = true;
                                    }
                                    if (this.O) {
                                    }
                                    if (this.f51067z.p()) {
                                    }
                                    this.S = byteBuffer;
                                    this.T = i10;
                                    q0(j10);
                                    if (!this.S.hasRemaining()) {
                                    }
                                }
                            }
                            return true;
                        }
                        q0(j10);
                        if (!this.S.hasRemaining()) {
                            this.S = null;
                            this.T = 0;
                            return true;
                        }
                        if (this.D.l()) {
                            androidx.media3.common.util.c0.n("DefaultAudioSink", "Resetting stalled audio output");
                            flush();
                            return true;
                        }
                    }
                } catch (AudioSink.InitializationException e10) {
                    if (e10.f50784b) {
                        throw e10;
                    }
                    this.f51061t.c(e10);
                    return false;
                }
            }
        } else if (Y()) {
            AudioOutput audioOutput = this.D;
            if (audioOutput == null || audioOutput.m(this.f51067z.f51087e, b0(this.f51066y.f51084b, -1), this.f51066y.f51087e)) {
                this.f51067z = this.f51066y;
                this.f51066y = null;
                AudioOutput audioOutput2 = this.D;
                if (audioOutput2 != null && audioOutput2.v() && this.f51067z.f51087e.f50763k) {
                    this.D.o();
                    this.D.k(this.f51067z.f51083a.K, this.f51067z.f51083a.L);
                    this.f51047i0 = true;
                }
            } else {
                p0();
                if (!z()) {
                    flush();
                }
            }
            S(j10);
            if (k0()) {
            }
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void C() throws AudioSink.WriteException {
        if (!this.V && k0() && Y()) {
            p0();
            this.V = true;
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public long D(boolean z10) {
        if (!k0() || this.P) {
            return Long.MIN_VALUE;
        }
        return U(T(Math.min(this.D.j(), this.f51067z.n(f0()))));
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void F() {
        this.O = true;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public boolean a(androidx.media3.common.m0 m0Var) {
        return x(m0Var) != 0;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public boolean b() {
        if (k0()) {
            return this.V && !z();
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void c(androidx.media3.common.l1 l1Var) {
        if (B0()) {
            this.H = l1Var;
            u0();
        } else {
            androidx.media3.common.l1 l1Var2 = new androidx.media3.common.l1(androidx.media3.common.util.r1.w(l1Var.f48274a, 0.1f, 8.0f), androidx.media3.common.util.r1.w(l1Var.f48275b, 0.1f, 8.0f));
            this.H = l1Var2;
            v0(l1Var2);
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public androidx.media3.common.l1 d() {
        return this.H;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void e(@androidx.annotation.q0 j4 j4Var) {
        this.f51064w = j4Var;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public androidx.media3.common.h f() {
        return this.E;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void flush() {
        if (k0()) {
            s0();
            this.f51060s = null;
            h hVar = this.f51066y;
            if (hVar != null) {
                this.f51067z = hVar;
                this.f51066y = null;
            }
            A0.incrementAndGet();
            this.D.release();
            this.D = null;
        }
        this.f51062u.a();
        this.f51061t.a();
        this.f51049j0 = 0L;
        this.f51051k0 = 0L;
        Handler handler = this.f51053l0;
        if (handler != null) {
            handler.getClass();
            handler.removeCallbacksAndMessages(null);
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void g(float f10) {
        if (this.R != f10) {
            this.R = f10;
            x0();
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void h(androidx.media3.common.util.k kVar) {
        this.B.h(kVar);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void i(@androidx.annotation.q0 AudioDeviceInfo audioDeviceInfo) {
        this.f51040d0 = audioDeviceInfo;
        AudioOutput audioOutput = this.D;
        if (audioOutput != null) {
            audioOutput.i(audioDeviceInfo);
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void j(int i10) {
        int iT0 = t0(i10);
        if (this.f51041e0 == iT0) {
            return;
        }
        this.f51041e0 = iT0;
        r0();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    @androidx.annotation.x0(29)
    public void k(int i10, int i11) {
        h hVar;
        AudioOutput audioOutput = this.D;
        if (audioOutput == null || !audioOutput.v() || (hVar = this.f51067z) == null || !hVar.f51087e.f50763k) {
            return;
        }
        this.D.k(i10, i11);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void l(androidx.media3.common.h hVar) {
        if (this.E.equals(hVar)) {
            return;
        }
        this.E = hVar;
        if (this.f51042f0) {
            return;
        }
        r0();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public boolean m() {
        return this.I;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void n(androidx.media3.common.m mVar) {
        if (this.f51039c0.equals(mVar)) {
            return;
        }
        int i10 = mVar.f48285a;
        float f10 = mVar.f48286b;
        AudioOutput audioOutput = this.D;
        if (audioOutput != null) {
            if (this.f51039c0.f48285a != i10) {
                audioOutput.n(i10);
            }
            if (i10 != 0) {
                this.D.u(f10);
            }
        }
        this.f51039c0 = mVar;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void o(int i10) {
        if (this.f51038b0) {
            if (this.f51037a0 != i10) {
                return;
            } else {
                this.f51038b0 = false;
            }
        }
        if (this.f51037a0 != i10) {
            this.f51037a0 = i10;
            this.Z = i10 != 0;
            r0();
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public long p() {
        if (k0()) {
            return this.f51067z.p() ? this.f51067z.n(this.D.w()) : androidx.media3.common.util.r1.o2(this.D.w(), 1000000L, d0(this.f51067z.f51087e.f50753a), RoundingMode.DOWN);
        }
        return -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void pause() {
        this.Y = false;
        if (k0()) {
            this.D.pause();
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void play() {
        this.Y = true;
        if (k0()) {
            this.D.play();
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void q(AudioSink.b bVar) {
        this.f51065x = bVar;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    @androidx.annotation.x0(29)
    public void r(int i10) {
        com.google.common.base.j0.g0(Build.VERSION.SDK_INT >= 29);
        this.f51059r = i10;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void release() {
        this.B.release();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void reset() {
        flush();
        mb<AudioProcessor> it = this.f51056o.iterator();
        while (it.hasNext()) {
            it.next().reset();
        }
        this.f51054m.reset();
        this.f51055n.reset();
        androidx.media3.common.audio.o oVar = this.A;
        if (oVar != null) {
            oVar.l();
        }
        this.Y = false;
        this.f51045h0 = false;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void s() {
        if (this.f51042f0) {
            this.f51042f0 = false;
            r0();
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void t(boolean z10) {
        this.I = z10;
        v0(B0() ? androidx.media3.common.l1.f48271d : this.H);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void u(androidx.media3.common.m0 m0Var, int i10, @androidx.annotation.q0 int[] iArr) throws AudioSink.ConfigurationException {
        androidx.media3.common.audio.o oVar;
        androidx.media3.common.m0 m0Var2;
        int i11;
        int iJ0;
        l0();
        if ("audio/raw".equals(m0Var.f48328p)) {
            com.google.common.base.j0.d(androidx.media3.common.util.r1.p1(m0Var.J));
            int iJ02 = androidx.media3.common.util.r1.j0(m0Var.J) * m0Var.H;
            k6.a aVar = new k6.a();
            aVar.l(this.f51056o);
            if (A0(m0Var.J)) {
                aVar.j(this.f51055n);
            } else {
                aVar.j(this.f51054m);
                aVar.k(this.f51046i.a());
            }
            oVar = new androidx.media3.common.audio.o(aVar.e());
            if (oVar.equals(this.A)) {
                oVar = this.A;
            }
            this.f51052l.q(m0Var.K, m0Var.L);
            this.f51050k.o(iArr);
            try {
                AudioProcessor.a aVarA = oVar.a(new AudioProcessor.a(m0Var));
                m0.b bVarB = m0Var.b();
                bVarB.t0(aVarA.f47608c);
                bVarB.B0(aVarA.f47606a);
                bVarB.U(aVarA.f47607b);
                androidx.media3.common.m0 m0VarQ = bVarB.Q();
                i11 = iJ02;
                m0Var2 = m0VarQ;
                iJ0 = androidx.media3.common.util.r1.j0(aVarA.f47608c) * aVarA.f47607b;
            } catch (AudioProcessor.UnhandledAudioFormatException e10) {
                throw new AudioSink.ConfigurationException(e10, m0Var);
            }
        } else {
            oVar = new androidx.media3.common.audio.o(k6.I());
            m0Var2 = m0Var;
            i11 = -1;
            iJ0 = -1;
        }
        androidx.media3.common.audio.o oVar2 = oVar;
        if (i10 == 0) {
            i10 = -1;
        }
        AudioOutputProvider.b bVarB0 = b0(m0Var2, i10);
        try {
            AudioOutputProvider.e eVarL = this.B.l(bVarB0);
            if (eVarL.f50753a == 0) {
                throw new AudioSink.ConfigurationException(androidx.appcompat.app.h.a(new StringBuilder("Invalid output encoding (isOffload="), eVarL.f50757e, ")"), bVarB0.f50724a);
            }
            if (eVarL.f50755c == 0) {
                throw new AudioSink.ConfigurationException(androidx.appcompat.app.h.a(new StringBuilder("Invalid output channel config (isOffload="), eVarL.f50757e, ")"), bVarB0.f50724a);
            }
            this.f51045h0 = false;
            h hVar = new h(m0Var, m0Var2, i11, iJ0, eVarL, oVar2);
            if (k0()) {
                this.f51066y = hVar;
            } else {
                this.f51067z = hVar;
            }
        } catch (AudioOutputProvider.ConfigurationException e11) {
            throw new AudioSink.ConfigurationException(e11, m0Var);
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void v() {
        com.google.common.base.j0.g0(this.Z);
        if (this.f51042f0) {
            return;
        }
        this.f51042f0 = true;
        r0();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    @androidx.annotation.q0
    public androidx.media3.exoplayer.audio.e w() {
        AudioOutputProvider audioOutputProvider = this.B;
        if (audioOutputProvider instanceof e1) {
            return ((e1) audioOutputProvider).c();
        }
        return null;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public int x(androidx.media3.common.m0 m0Var) {
        boolean z10;
        if (androidx.media3.common.util.r1.p1(m0Var.J)) {
            boolean zA0 = A0(m0Var.J);
            if (!zA0 || m0Var.J == 4) {
                z10 = false;
            } else {
                m0.b bVarB = m0Var.b();
                bVarB.t0(4);
                m0Var = bVarB.Q();
                z10 = true;
            }
            if (!zA0 && m0Var.J != 2) {
                m0.b bVarB2 = m0Var.b();
                bVarB2.t0(2);
                m0Var = bVarB2.Q();
                z10 = true;
            }
        } else {
            z10 = false;
        }
        int i10 = this.B.i(b0(m0Var, -1)).f50748d;
        if (i10 == 1) {
            return 1;
        }
        if (i10 != 2) {
            return 0;
        }
        return z10 ? 1 : 2;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public q y(androidx.media3.common.m0 m0Var) {
        if (this.f51045h0) {
            return q.f51124d;
        }
        AudioOutputProvider.c cVarI = this.B.i(b0(m0Var, -1));
        q.b bVar = new q.b();
        bVar.e(cVarI.f50745a);
        bVar.f(cVarI.f50746b);
        bVar.g(cVarI.f50747c);
        return bVar.d();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public boolean z() {
        if (k0()) {
            return !(Build.VERSION.SDK_INT >= 29 && this.D.v() && this.X) && h0(f0());
        }
        return false;
    }

    @xc.m({"#1.audioProcessorChain"})
    private o1(g gVar) {
        this.f51044h = gVar.f51072a == null ? null : gVar.f51072a.getApplicationContext();
        this.E = androidx.media3.common.h.f48100i;
        this.f51046i = gVar.f51074c;
        this.f51048j = gVar.f51075d;
        this.f51058q = gVar.f51076e;
        this.f51059r = 0;
        this.B = gVar.f51079h;
        g1 g1Var = new g1();
        this.f51050k = g1Var;
        g2 g2Var = new g2();
        this.f51052l = g2Var;
        this.f51054m = new androidx.media3.common.audio.g0();
        this.f51055n = new f2();
        this.f51056o = k6.M(g2Var, g1Var);
        this.R = 1.0f;
        this.f51037a0 = 0;
        this.f51039c0 = new androidx.media3.common.m(0, 0.0f);
        androidx.media3.common.l1 l1Var = androidx.media3.common.l1.f48271d;
        this.G = new j(l1Var, 0L, 0L);
        this.H = l1Var;
        this.I = false;
        this.f51057p = new ArrayDeque<>();
        this.f51061t = new l<>();
        this.f51062u = new l<>();
        this.f51063v = gVar.f51082k;
        this.f51041e0 = (Build.VERSION.SDK_INT < 34 || gVar.f51072a == null) ? -1 : Z(gVar.f51072a);
    }

    /* JADX INFO: compiled from: DefaultAudioSink.java */
    public static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @androidx.annotation.q0
        private final Context f51072a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private androidx.media3.exoplayer.audio.e f51073b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @androidx.annotation.q0
        private androidx.media3.common.audio.p f51074c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f51075d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f51076e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f51077f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private e f51078g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private AudioOutputProvider f51079h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private f f51080i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private b f51081j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @androidx.annotation.q0
        private ExoPlayer.a f51082k;

        @Deprecated
        public g() {
            this.f51072a = null;
            this.f51073b = androidx.media3.exoplayer.audio.e.f50850i;
        }

        public o1 g() {
            com.google.common.base.j0.g0(!this.f51077f);
            this.f51077f = true;
            if (this.f51074c == null) {
                this.f51074c = new i(new AudioProcessor[0]);
            }
            if (this.f51079h == null) {
                if (this.f51081j == null) {
                    this.f51081j = new l1(this.f51072a);
                }
                if (this.f51078g == null) {
                    this.f51078g = e.f51070a;
                }
                e1.b bVar = new e1.b(this.f51072a);
                bVar.i(this.f51072a != null ? null : this.f51073b);
                bVar.j(this.f51081j);
                bVar.k(this.f51078g);
                bVar.m(this.f51080i);
                this.f51079h = bVar.h();
            } else {
                com.google.common.base.j0.g0(this.f51081j == null);
                com.google.common.base.j0.g0(this.f51078g == null);
                com.google.common.base.j0.g0(this.f51080i == null);
            }
            return new o1(this);
        }

        @Deprecated
        @y5.a
        public g h(androidx.media3.exoplayer.audio.e eVar) {
            eVar.getClass();
            this.f51073b = eVar;
            return this;
        }

        @Deprecated
        @y5.a
        public g i(b bVar) {
            this.f51081j = bVar;
            return this;
        }

        @y5.a
        public g j(AudioOutputProvider audioOutputProvider) {
            com.google.common.base.j0.h0(this.f51072a != null, "Cannot set AudioOutputProvider without a Context");
            this.f51079h = audioOutputProvider;
            return this;
        }

        @y5.a
        public g k(androidx.media3.common.audio.p pVar) {
            pVar.getClass();
            this.f51074c = pVar;
            return this;
        }

        @y5.a
        public g l(AudioProcessor[] audioProcessorArr) {
            audioProcessorArr.getClass();
            this.f51074c = new i(audioProcessorArr);
            return this;
        }

        @Deprecated
        @y5.a
        public g m(e eVar) {
            this.f51078g = eVar;
            return this;
        }

        @Deprecated
        @y5.a
        public g n(f fVar) {
            this.f51080i = fVar;
            return this;
        }

        @y5.a
        public g o(boolean z10) {
            this.f51076e = z10;
            return this;
        }

        @Deprecated
        @y5.a
        public g p(boolean z10) {
            this.f51076e = z10;
            return this;
        }

        @y5.a
        public g q(boolean z10) {
            this.f51075d = z10;
            return this;
        }

        @androidx.media3.common.util.u
        @y5.a
        public g r(@androidx.annotation.q0 ExoPlayer.a aVar) {
            this.f51082k = aVar;
            return this;
        }

        public g(Context context) {
            this.f51072a = context;
            this.f51073b = androidx.media3.exoplayer.audio.e.f50850i;
        }
    }
}