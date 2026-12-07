package androidx.media3.common.audio;

import androidx.annotation.q0;
import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import com.google.common.base.j0;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: SonicAudioProcessor.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class c0 implements AudioProcessor {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f47661q = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final float f47662r = 1.0E-4f;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f47663s = 1024;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f47664b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f47665c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f47666d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f47667e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private AudioProcessor.a f47668f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private AudioProcessor.a f47669g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AudioProcessor.a f47670h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private AudioProcessor.a f47671i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f47672j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @q0
    private b0 f47673k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ByteBuffer f47674l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ByteBuffer f47675m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f47676n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f47677o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f47678p;

    public c0() {
        this(false);
    }

    private boolean a() {
        return Math.abs(this.f47666d - 1.0f) < 1.0E-4f && Math.abs(this.f47667e - 1.0f) < 1.0E-4f && this.f47669g.f47606a == this.f47668f.f47606a;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public boolean b() {
        if (!this.f47678p) {
            return false;
        }
        b0 b0Var = this.f47673k;
        return b0Var == null || b0Var.t() == 0;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void c(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            b0 b0Var = this.f47673k;
            b0Var.getClass();
            this.f47676n += (long) byteBuffer.remaining();
            b0Var.z(byteBuffer);
        }
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void d() {
        b0 b0Var = this.f47673k;
        if (b0Var != null) {
            b0Var.y();
        }
        this.f47678p = true;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public ByteBuffer e() {
        int iT;
        b0 b0Var = this.f47673k;
        if (b0Var != null && (iT = b0Var.t()) > 0) {
            if (this.f47674l.capacity() < iT) {
                this.f47674l = ByteBuffer.allocateDirect(iT).order(ByteOrder.nativeOrder());
            } else {
                this.f47674l.clear();
            }
            b0Var.s(this.f47674l);
            this.f47674l.flip();
            this.f47677o += (long) iT;
            this.f47675m = this.f47674l;
        }
        ByteBuffer byteBuffer = this.f47675m;
        this.f47675m = AudioProcessor.f47603a;
        return byteBuffer;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void f(AudioProcessor.b bVar) {
        if (isActive()) {
            AudioProcessor.a aVar = this.f47668f;
            this.f47670h = aVar;
            AudioProcessor.a aVar2 = this.f47669g;
            this.f47671i = aVar2;
            if (this.f47672j) {
                this.f47673k = new b0(aVar.f47606a, aVar.f47607b, this.f47666d, this.f47667e, aVar2.f47606a, aVar.f47608c == 4);
            } else {
                b0 b0Var = this.f47673k;
                if (b0Var != null) {
                    b0Var.o();
                }
            }
        }
        this.f47675m = AudioProcessor.f47603a;
        this.f47676n = 0L;
        this.f47677o = 0L;
        this.f47678p = false;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public AudioProcessor.a g(AudioProcessor.a aVar) throws AudioProcessor.UnhandledAudioFormatException {
        int i10 = aVar.f47608c;
        if (i10 != 2 && i10 != 4) {
            throw new AudioProcessor.UnhandledAudioFormatException(aVar);
        }
        int i11 = this.f47665c;
        if (i11 == -1) {
            i11 = aVar.f47606a;
        }
        this.f47668f = aVar;
        AudioProcessor.a aVar2 = new AudioProcessor.a(i11, aVar.f47607b, aVar.f47608c);
        this.f47669g = aVar2;
        this.f47672j = true;
        return aVar2;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public long h(long j10) {
        return j(j10);
    }

    public long i(long j10) {
        if (this.f47677o < 1024) {
            return (long) (((double) this.f47666d) * j10);
        }
        long j11 = this.f47676n;
        b0 b0Var = this.f47673k;
        b0Var.getClass();
        long jU = j11 - ((long) b0Var.u());
        int i10 = this.f47671i.f47606a;
        int i11 = this.f47670h.f47606a;
        return i10 == i11 ? r1.o2(j10, jU, this.f47677o, RoundingMode.DOWN) : r1.o2(j10, jU * ((long) i10), this.f47677o * ((long) i11), RoundingMode.DOWN);
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public boolean isActive() {
        if (this.f47669g.f47606a != -1) {
            return this.f47664b || !a();
        }
        return false;
    }

    public long j(long j10) {
        if (this.f47677o < 1024) {
            return (long) (j10 / ((double) this.f47666d));
        }
        long j11 = this.f47676n;
        b0 b0Var = this.f47673k;
        b0Var.getClass();
        long jU = j11 - ((long) b0Var.u());
        int i10 = this.f47671i.f47606a;
        int i11 = this.f47670h.f47606a;
        return i10 == i11 ? r1.o2(j10, this.f47677o, jU, RoundingMode.DOWN) : r1.o2(j10, this.f47677o * ((long) i11), jU * ((long) i10), RoundingMode.DOWN);
    }

    public long k() {
        long j10 = this.f47676n;
        b0 b0Var = this.f47673k;
        b0Var.getClass();
        return j10 - ((long) b0Var.u());
    }

    public void l(int i10) {
        j0.d(i10 == -1 || i10 > 0);
        this.f47665c = i10;
    }

    public void m(@androidx.annotation.x(from = 0.0d, fromInclusive = false) float f10) {
        j0.d(f10 > 0.0f);
        if (this.f47667e != f10) {
            this.f47667e = f10;
            this.f47672j = true;
        }
    }

    public void n(@androidx.annotation.x(from = 0.0d, fromInclusive = false) float f10) {
        j0.d(f10 > 0.0f);
        if (this.f47666d != f10) {
            this.f47666d = f10;
            this.f47672j = true;
        }
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void reset() {
        this.f47666d = 1.0f;
        this.f47667e = 1.0f;
        AudioProcessor.a aVar = AudioProcessor.a.f47605e;
        this.f47668f = aVar;
        this.f47669g = aVar;
        this.f47670h = aVar;
        this.f47671i = aVar;
        ByteBuffer byteBuffer = AudioProcessor.f47603a;
        this.f47674l = byteBuffer;
        this.f47675m = byteBuffer;
        this.f47665c = -1;
        this.f47672j = false;
        this.f47673k = null;
        this.f47676n = 0L;
        this.f47677o = 0L;
        this.f47678p = false;
    }

    c0(boolean z10) {
        this.f47666d = 1.0f;
        this.f47667e = 1.0f;
        AudioProcessor.a aVar = AudioProcessor.a.f47605e;
        this.f47668f = aVar;
        this.f47669g = aVar;
        this.f47670h = aVar;
        this.f47671i = aVar;
        ByteBuffer byteBuffer = AudioProcessor.f47603a;
        this.f47674l = byteBuffer;
        this.f47675m = byteBuffer;
        this.f47665c = -1;
        this.f47664b = z10;
    }
}