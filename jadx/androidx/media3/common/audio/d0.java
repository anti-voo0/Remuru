package androidx.media3.common.audio;

import androidx.annotation.c1;
import androidx.annotation.m1;
import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.util.d1;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.common.util.w0;
import com.google.common.base.j0;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: compiled from: SpeedChangingAudioProcessor.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class d0 implements AudioProcessor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f47680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e0 f47681c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f0 f47682d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.b0("lock")
    private final androidx.media3.common.util.e0 f47683e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.b0("lock")
    private final Queue<d1> f47684f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f47685g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final w0.a f47686h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f47687i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f47688j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f47689k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @androidx.annotation.b0("lock")
    private AudioProcessor.a f47690l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private AudioProcessor.a f47691m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private AudioProcessor.a f47692n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f47693o;

    public d0(e0 e0Var) {
        this(e0Var, false);
    }

    private static long a(e0 e0Var, int i10, long j10) {
        return r1.k2(k(e0Var, i10, r1.o2(j10, i10, 1000000L, RoundingMode.HALF_EVEN)), i10);
    }

    @m1
    static long i(e0 e0Var, @androidx.annotation.g0(from = 1) int i10, @androidx.annotation.g0(from = 0) long j10) {
        j0.d(i10 > 0);
        j0.d(j10 >= 0);
        long jQ = 0;
        for (long j11 = j10; j11 > 0; j11 = 0) {
            w0.b(e0Var, jQ, i10);
            w0.c(e0Var, jQ, i10);
            b0.p(i10, i10, 1.0f, 1.0f, (-1) - jQ);
            jQ += b0.q(i10, i10, 1.0f, 1.0f, j11);
        }
        return jQ;
    }

    public static long k(e0 e0Var, @androidx.annotation.g0(from = 1) int i10, @androidx.annotation.g0(from = 0) long j10) {
        j0.d(e0Var != null);
        j0.d(i10 > 0);
        long j11 = 0;
        j0.d(j10 >= 0);
        long jP = 0;
        while (j11 < j10) {
            w0.b(e0Var, j11, i10);
            w0.c(e0Var, j11, i10);
            jP += b0.p(i10, i10, 1.0f, 1.0f, j10 - j11);
            j11 = j10;
        }
        return jP;
    }

    private void n() {
        synchronized (this.f47680b) {
            try {
                if (this.f47690l.f47606a == -1) {
                    return;
                }
                while (!this.f47684f.isEmpty()) {
                    this.f47684f.remove().a(a(this.f47681c, this.f47690l.f47606a, this.f47683e.g()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void o(boolean z10) {
        if (z10) {
            this.f47687i = 1.0f;
        }
        this.f47688j = 0L;
        this.f47689k = false;
    }

    private void p(float f10) {
        if (f10 != this.f47687i) {
            this.f47687i = f10;
            this.f47682d.m(f10);
            this.f47682d.l(f10);
            this.f47682d.f(AudioProcessor.b.f47610b);
            this.f47689k = false;
        }
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public boolean b() {
        return this.f47693o && this.f47682d.b();
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void c(ByteBuffer byteBuffer) {
        AudioProcessor.a aVar;
        synchronized (this.f47680b) {
            aVar = this.f47690l;
        }
        w0.c(this.f47681c, this.f47688j, aVar.f47606a);
        w0.b(this.f47681c, this.f47688j, aVar.f47606a);
        p(1.0f);
        int iLimit = byteBuffer.limit();
        long jPosition = byteBuffer.position();
        this.f47682d.c(byteBuffer);
        long jPosition2 = ((long) byteBuffer.position()) - jPosition;
        j0.h0(jPosition2 % ((long) aVar.f47609d) == 0, "A frame was not queued completely.");
        this.f47688j = (jPosition2 / ((long) aVar.f47609d)) + this.f47688j;
        byteBuffer.limit(iLimit);
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void d() {
        this.f47693o = true;
        if (this.f47689k) {
            return;
        }
        this.f47682d.d();
        this.f47689k = true;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public ByteBuffer e() {
        return this.f47682d.e();
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void f(AudioProcessor.b bVar) {
        this.f47693o = false;
        o(false);
        synchronized (this.f47680b) {
            try {
                this.f47690l = this.f47691m;
                this.f47682d.f(bVar);
                n();
                long jB = bVar.f47611a;
                if (this.f47685g) {
                    jB = this.f47686h.b(jB);
                }
                this.f47688j = r1.R(jB, this.f47690l.f47606a);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public AudioProcessor.a g(AudioProcessor.a aVar) throws AudioProcessor.UnhandledAudioFormatException {
        this.f47691m = aVar;
        AudioProcessor.a aVarG = this.f47682d.g(aVar);
        this.f47692n = aVarG;
        return aVarG;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public long h(long j10) {
        return this.f47685g ? j10 : w0.a(this.f47681c, j10);
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public boolean isActive() {
        return !this.f47692n.equals(AudioProcessor.a.f47605e);
    }

    public long j(long j10) {
        int i10;
        synchronized (this.f47680b) {
            i10 = this.f47690l.f47606a;
        }
        if (i10 == -1) {
            return j10;
        }
        return r1.k2(i(this.f47681c, i10, r1.o2(j10, i10, 1000000L, RoundingMode.HALF_EVEN)), i10);
    }

    public void l(long j10, d1 d1Var) {
        synchronized (this.f47680b) {
            try {
                int i10 = this.f47690l.f47606a;
                if (i10 != -1) {
                    d1Var.a(a(this.f47681c, i10, j10));
                } else {
                    this.f47683e.a(j10);
                    this.f47684f.add(d1Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public e0 m() {
        return this.f47681c;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void reset() {
        f(AudioProcessor.b.f47610b);
        AudioProcessor.a aVar = AudioProcessor.a.f47605e;
        this.f47691m = aVar;
        this.f47692n = aVar;
        synchronized (this.f47680b) {
            this.f47690l = aVar;
            this.f47683e.c();
            this.f47684f.clear();
        }
        o(true);
        this.f47682d.reset();
    }

    @c1({c1.a.LIBRARY_GROUP})
    public d0(e0 e0Var, boolean z10) {
        AudioProcessor.a aVar = AudioProcessor.a.f47605e;
        this.f47691m = aVar;
        this.f47692n = aVar;
        this.f47690l = aVar;
        this.f47681c = e0Var;
        this.f47686h = new w0.a(e0Var);
        Object obj = new Object();
        this.f47680b = obj;
        this.f47682d = new f0(obj, true);
        this.f47683e = new androidx.media3.common.util.e0();
        this.f47684f = new ArrayDeque();
        this.f47687i = 1.0f;
        this.f47685g = z10;
    }
}