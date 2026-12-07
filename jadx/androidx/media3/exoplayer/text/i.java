package androidx.media3.exoplayer.text;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.q0;
import androidx.media3.common.m0;
import androidx.media3.common.util.c0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.u;
import androidx.media3.decoder.DecoderException;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.i5;
import androidx.media3.exoplayer.s3;
import androidx.media3.exoplayer.source.s0;
import androidx.media3.extractor.text.SubtitleDecoderException;
import androidx.media3.extractor.text.k;
import androidx.media3.extractor.text.n;
import androidx.media3.extractor.text.o;
import com.google.common.base.j0;
import com.google.common.collect.k6;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Objects;
import xc.m;

/* JADX INFO: compiled from: TextRenderer.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class i extends androidx.media3.exoplayer.b implements Handler.Callback {
    private static final String X = "TextRenderer";
    private static final int Y = 0;
    private static final int Z = 1;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static final int f53874p0 = 2;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private static final int f53875p1 = 1;

    @q0
    private o A;

    @q0
    private o B;
    private int C;

    @q0
    private final Handler D;
    private final h E;
    private final s3 F;
    private boolean G;
    private boolean H;

    @q0
    private m0 I;
    private long L;
    private long M;
    private boolean Q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final androidx.media3.extractor.text.a f53876s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final DecoderInputBuffer f53877t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private a f53878u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final g f53879v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f53880w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f53881x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @q0
    private k f53882y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @q0
    private n f53883z;

    public i(h hVar, @q0 Looper looper) {
        this(hVar, looper, g.f53872a);
    }

    private void A0(SubtitleDecoderException subtitleDecoderException) {
        c0.e("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.I, subtitleDecoderException);
        v0();
        K0();
    }

    private static boolean B0(@q0 androidx.media3.extractor.text.j jVar, long j10) {
        return jVar != null && jVar.b() > 0 && jVar.a(jVar.b() - 1) > j10;
    }

    private void C0() {
        this.f53880w = true;
        g gVar = this.f53879v;
        m0 m0Var = this.I;
        m0Var.getClass();
        k kVarB = gVar.b(m0Var);
        this.f53882y = kVarB;
        kVarB.c(Z());
    }

    private void D0(androidx.media3.common.text.e eVar) {
        this.E.s(eVar.f48737a);
        this.E.x(eVar);
    }

    @md.e
    private static boolean E0(m0 m0Var) {
        return Objects.equals(m0Var.f48328p, "application/x-media3-cues");
    }

    @m({"this.cuesResolver"})
    private boolean F0(long j10) {
        if (this.G || r0(this.F, this.f53877t, 0) != -4) {
            return false;
        }
        if (this.f53877t.j()) {
            this.G = true;
            return false;
        }
        this.f53877t.r();
        ByteBuffer byteBuffer = this.f53877t.f50212d;
        byteBuffer.getClass();
        androidx.media3.extractor.text.d dVarA = this.f53876s.a(this.f53877t.f50214f, byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.limit());
        this.f53877t.f();
        return this.f53878u.d(dVarA, j10);
    }

    private void G0() {
        this.f53883z = null;
        this.C = -1;
        o oVar = this.A;
        if (oVar != null) {
            oVar.p();
            this.A = null;
        }
        o oVar2 = this.B;
        if (oVar2 != null) {
            oVar2.p();
            this.B = null;
        }
    }

    private void H0() {
        G0();
        k kVar = this.f53882y;
        kVar.getClass();
        kVar.release();
        this.f53882y = null;
        this.f53881x = 0;
    }

    @m({"this.cuesResolver"})
    private void I0(long j10) {
        boolean zF0 = F0(j10);
        long jB = this.f53878u.b(this.L);
        if (jB == Long.MIN_VALUE && this.G && !zF0) {
            this.H = true;
        }
        if (jB != Long.MIN_VALUE && jB <= j10) {
            zF0 = true;
        }
        if (zF0) {
            k6<androidx.media3.common.text.a> k6VarA = this.f53878u.a(j10);
            long jE = this.f53878u.e(j10);
            M0(new androidx.media3.common.text.e(k6VarA, z0(jE)));
            this.f53878u.c(jE);
        }
        this.L = j10;
    }

    private void J0(long j10) throws DecoderException {
        boolean z10;
        this.L = j10;
        if (this.B == null) {
            k kVar = this.f53882y;
            kVar.getClass();
            kVar.f(j10);
            try {
                k kVar2 = this.f53882y;
                kVar2.getClass();
                this.B = (o) kVar2.a();
            } catch (SubtitleDecoderException e10) {
                A0(e10);
                return;
            }
        }
        if (getState() != 2) {
            return;
        }
        if (this.A != null) {
            long jY0 = y0();
            z10 = false;
            while (jY0 <= j10) {
                this.C++;
                jY0 = y0();
                z10 = true;
            }
        } else {
            z10 = false;
        }
        o oVar = this.B;
        if (oVar != null) {
            if (oVar.j()) {
                if (!z10 && y0() == Long.MAX_VALUE) {
                    if (this.f53881x == 2) {
                        K0();
                    } else {
                        G0();
                        this.H = true;
                    }
                }
            } else if (oVar.f50233b <= j10) {
                o oVar2 = this.A;
                if (oVar2 != null) {
                    oVar2.p();
                }
                this.C = oVar.c(j10);
                this.A = oVar;
                this.B = null;
                z10 = true;
            }
        }
        if (z10) {
            this.A.getClass();
            M0(new androidx.media3.common.text.e(this.A.d(j10), z0(x0(j10))));
        }
        if (this.f53881x == 2) {
            return;
        }
        while (!this.G) {
            try {
                n nVar = this.f53883z;
                if (nVar == null) {
                    k kVar3 = this.f53882y;
                    kVar3.getClass();
                    nVar = (n) kVar3.d();
                    if (nVar == null) {
                        return;
                    } else {
                        this.f53883z = nVar;
                    }
                }
                if (this.f53881x == 1) {
                    nVar.o(4);
                    k kVar4 = this.f53882y;
                    kVar4.getClass();
                    kVar4.b(nVar);
                    this.f53883z = null;
                    this.f53881x = 2;
                    return;
                }
                int iR0 = r0(this.F, nVar, 0);
                if (iR0 == -4) {
                    if (nVar.j()) {
                        this.G = true;
                        this.f53880w = false;
                    } else {
                        m0 m0Var = this.F.f52820b;
                        if (m0Var == null) {
                            return;
                        }
                        nVar.f56733m = m0Var.f48333u;
                        nVar.r();
                        this.f53880w &= !nVar.l();
                    }
                    if (!this.f53880w) {
                        k kVar5 = this.f53882y;
                        kVar5.getClass();
                        kVar5.b(nVar);
                        this.f53883z = null;
                    }
                } else if (iR0 == -3) {
                    return;
                }
            } catch (SubtitleDecoderException e11) {
                A0(e11);
                return;
            }
        }
    }

    private void K0() {
        H0();
        C0();
    }

    private void M0(androidx.media3.common.text.e eVar) {
        Handler handler = this.D;
        if (handler != null) {
            handler.obtainMessage(1, eVar).sendToTarget();
        } else {
            D0(eVar);
        }
    }

    @m({"streamFormat"})
    private void u0() {
        j0.B0(this.Q || Objects.equals(this.I.f48328p, "application/cea-608") || Objects.equals(this.I.f48328p, "application/x-mp4-cea-608") || Objects.equals(this.I.f48328p, "application/cea-708"), "Legacy decoding is disabled, can't handle %s samples (expected %s).", this.I.f48328p, "application/x-media3-cues");
    }

    private void v0() {
        M0(new androidx.media3.common.text.e(k6.I(), z0(this.L)));
    }

    @md.e
    @m({"subtitle"})
    private long x0(long j10) {
        int iC = this.A.c(j10);
        if (iC == 0 || this.A.b() == 0) {
            return this.A.f50233b;
        }
        if (iC != -1) {
            return this.A.a(iC - 1);
        }
        return this.A.a(r2.b() - 1);
    }

    private long y0() {
        if (this.C == -1) {
            return Long.MAX_VALUE;
        }
        this.A.getClass();
        if (this.C >= this.A.b()) {
            return Long.MAX_VALUE;
        }
        return this.A.a(this.C);
    }

    @md.e
    private long z0(long j10) {
        j0.g0(j10 != -9223372036854775807L);
        return j10 - d0();
    }

    public void L0(long j10) {
        j0.g0(s());
        this.M = j10;
    }

    @Override // androidx.media3.exoplayer.i5
    public int a(m0 m0Var) {
        if (E0(m0Var) || this.f53879v.a(m0Var)) {
            return i5.l(m0Var.Q == 0 ? 4 : 2, 0, 0, 0);
        }
        return androidx.media3.common.h1.v(m0Var.f48328p) ? i5.l(1, 0, 0, 0) : i5.l(0, 0, 0, 0);
    }

    @Override // androidx.media3.exoplayer.h5
    public boolean b() {
        return this.H;
    }

    @Override // androidx.media3.exoplayer.h5
    public void f(long j10, long j11) throws DecoderException {
        if (s()) {
            long j12 = this.M;
            if (j12 != -9223372036854775807L && j10 >= j12) {
                G0();
                this.H = true;
            }
        }
        if (this.H) {
            return;
        }
        m0 m0Var = this.I;
        m0Var.getClass();
        if (Objects.equals(m0Var.f48328p, "application/x-media3-cues")) {
            this.f53878u.getClass();
            I0(j10);
        } else {
            u0();
            J0(j10);
        }
    }

    @Override // androidx.media3.exoplayer.b
    protected void g0() {
        this.I = null;
        this.M = -9223372036854775807L;
        v0();
        this.L = -9223372036854775807L;
        if (this.f53882y != null) {
            H0();
        }
    }

    @Override // androidx.media3.exoplayer.h5, androidx.media3.exoplayer.i5
    public String getName() {
        return "TextRenderer";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        D0((androidx.media3.common.text.e) message.obj);
        return true;
    }

    @Override // androidx.media3.exoplayer.h5
    public boolean isReady() {
        m0 m0Var = this.I;
        if (m0Var == null) {
            return true;
        }
        m0Var.getClass();
        if (!Objects.equals(m0Var.f48328p, "application/x-media3-cues")) {
            return !this.H && (!this.G || B0(this.A, this.L) || B0(this.B, this.L) || this.f53883z == null);
        }
        a aVar = this.f53878u;
        aVar.getClass();
        if (aVar.b(this.L) != Long.MIN_VALUE) {
            return true;
        }
        try {
            K();
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // androidx.media3.exoplayer.b
    protected void j0(long j10, boolean z10, boolean z11) {
        this.L = j10;
        a aVar = this.f53878u;
        if (aVar != null) {
            aVar.clear();
        }
        v0();
        this.G = false;
        this.H = false;
        this.M = -9223372036854775807L;
        m0 m0Var = this.I;
        if (m0Var == null || E0(m0Var)) {
            return;
        }
        if (this.f53881x != 0) {
            K0();
            return;
        }
        G0();
        k kVar = this.f53882y;
        kVar.getClass();
        kVar.flush();
        kVar.c(Z());
    }

    @Override // androidx.media3.exoplayer.b
    protected void p0(m0[] m0VarArr, long j10, long j11, s0.b bVar) {
        m0 m0Var = m0VarArr[0];
        this.I = m0Var;
        if (E0(m0Var)) {
            this.f53878u = this.I.N == 1 ? new e() : new f();
            return;
        }
        u0();
        if (this.f53882y != null) {
            this.f53881x = 1;
        } else {
            C0();
        }
    }

    @u
    @Deprecated
    public void w0(boolean z10) {
        this.Q = z10;
    }

    public i(h hVar, @q0 Looper looper, g gVar) {
        super(3);
        hVar.getClass();
        this.E = hVar;
        this.D = looper == null ? null : new Handler(looper, this);
        this.f53879v = gVar;
        this.f53876s = new androidx.media3.extractor.text.a();
        this.f53877t = new DecoderInputBuffer(1, 0);
        this.F = new s3();
        this.M = -9223372036854775807L;
        this.L = -9223372036854775807L;
        this.Q = false;
    }
}