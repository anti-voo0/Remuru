package androidx.media3.exoplayer.image;

import android.graphics.Bitmap;
import android.os.Trace;
import androidx.annotation.q0;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.i5;
import androidx.media3.exoplayer.image.c;
import androidx.media3.exoplayer.s3;
import androidx.media3.exoplayer.source.s0;
import com.google.common.base.j0;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: ImageRenderer.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public class f extends androidx.media3.exoplayer.b {
    private static final long Q1 = 30000;
    private static final String Y = "ImageRenderer";
    private static final int Z = 0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static final int f52074p0 = 2;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private static final int f52075p1 = 3;
    private int A;
    private int B;

    @q0
    private m0 C;

    @q0
    private c D;

    @q0
    private DecoderInputBuffer E;
    private ImageOutput F;

    @q0
    private d G;

    @q0
    private Bitmap H;
    private boolean I;

    @q0
    private b L;

    @q0
    private b M;
    private int Q;
    private boolean X;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final c.a f52076s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final DecoderInputBuffer f52077t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final ArrayDeque<a> f52078u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f52079v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f52080w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private a f52081x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f52082y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f52083z;

    /* JADX INFO: compiled from: ImageRenderer.java */
    private static final class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f52084c = new a(-9223372036854775807L, -9223372036854775807L);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f52085a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f52086b;

        public a(long j10, long j11) {
            this.f52085a = j10;
            this.f52086b = j11;
        }
    }

    /* JADX INFO: compiled from: ImageRenderer.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f52087a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f52088b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Bitmap f52089c;

        public b(int i10, long j10) {
            this.f52087a = i10;
            this.f52088b = j10;
        }

        public long a() {
            return this.f52088b;
        }

        @q0
        public Bitmap b() {
            return this.f52089c;
        }

        public int c() {
            return this.f52087a;
        }

        public boolean d() {
            return this.f52089c != null;
        }

        public void e(Bitmap bitmap) {
            this.f52089c = bitmap;
        }
    }

    public f(c.a aVar, @q0 ImageOutput imageOutput) {
        super(4);
        this.f52076s = aVar;
        this.F = imageOutput == null ? ImageOutput.f52057a : imageOutput;
        this.f52077t = DecoderInputBuffer.t();
        this.f52081x = a.f52084c;
        this.f52078u = new ArrayDeque<>();
        this.f52083z = -9223372036854775807L;
        this.f52082y = -9223372036854775807L;
        this.A = 0;
        this.B = 1;
    }

    private void A0(int i10) {
        this.B = Math.min(this.B, i10);
    }

    private void B0(long j10, DecoderInputBuffer decoderInputBuffer) {
        boolean z10 = true;
        if (decoderInputBuffer.j()) {
            this.I = true;
            return;
        }
        int i10 = this.Q;
        b bVar = new b(i10, decoderInputBuffer.f50214f);
        this.M = bVar;
        this.Q = i10 + 1;
        if (!this.I) {
            long jA = bVar.a();
            boolean z11 = jA - 30000 <= j10 && j10 <= 30000 + jA;
            b bVar2 = this.L;
            boolean z12 = bVar2 != null && bVar2.a() <= j10 && j10 < jA;
            b bVar3 = this.M;
            bVar3.getClass();
            boolean zZ0 = z0(bVar3);
            if (!z11 && !z12 && !zZ0) {
                z10 = false;
            }
            this.I = z10;
            if (z12 && !z11) {
                return;
            }
        }
        this.L = this.M;
        this.M = null;
    }

    private boolean C0() throws ExoPlaybackException {
        if (!this.X) {
            return true;
        }
        m0 m0Var = this.C;
        m0Var.getClass();
        if (!u0(m0Var)) {
            throw T(new ImageDecoderException("Provided decoder factory can't create decoder for format."), this.C, 4005);
        }
        c cVar = this.D;
        if (cVar != null) {
            cVar.release();
        }
        this.D = this.f52076s.b();
        this.X = false;
        return true;
    }

    private void E0(long j10) {
        this.f52082y = j10;
        while (!this.f52078u.isEmpty() && j10 >= this.f52078u.peek().f52085a) {
            this.f52081x = this.f52078u.removeFirst();
        }
    }

    private void G0() {
        this.E = null;
        this.A = 0;
        this.f52083z = -9223372036854775807L;
        c cVar = this.D;
        if (cVar != null) {
            cVar.release();
            this.D = null;
        }
    }

    private void H0(@q0 ImageOutput imageOutput) {
        if (imageOutput == null) {
            imageOutput = ImageOutput.f52057a;
        }
        this.F = imageOutput;
    }

    private boolean I0() {
        boolean z10 = getState() == 2;
        int i10 = this.B;
        if (i10 == 0) {
            return z10;
        }
        if (i10 == 1) {
            return true;
        }
        if (i10 == 3) {
            return false;
        }
        throw new IllegalStateException();
    }

    private boolean u0(m0 m0Var) {
        int iA = this.f52076s.a(m0Var);
        return iA == i5.l(4, 0, 0, 0) || iA == i5.l(3, 0, 0, 0);
    }

    private Bitmap v0(int i10) {
        this.H.getClass();
        int width = this.H.getWidth();
        m0 m0Var = this.C;
        m0Var.getClass();
        int i11 = width / m0Var.O;
        int height = this.H.getHeight();
        m0 m0Var2 = this.C;
        m0Var2.getClass();
        int i12 = height / m0Var2.P;
        int i13 = this.C.O;
        return Bitmap.createBitmap(this.H, (i10 % i13) * i11, (i10 / i13) * i12, i11, i12);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean w0(long j10, long j11) throws ExoPlaybackException, ImageDecoderException {
        Bitmap bitmapB;
        Bitmap bitmapV0;
        if ((this.H == null || this.L != null) && (this.B != 0 || getState() == 2)) {
            if (this.H == null) {
                this.D.getClass();
                e eVarA = this.D.a();
                if (eVarA != null) {
                    if (!eVarA.j()) {
                        j0.F(eVarA.f52073e, "Non-EOS buffer came back from the decoder without bitmap.");
                        this.H = eVarA.f52073e;
                        eVarA.p();
                        if (this.I && this.H != null && this.L != null) {
                            this.C.getClass();
                            m0 m0Var = this.C;
                            int i10 = m0Var.O;
                            boolean z10 = ((i10 != 1 && m0Var.P == 1) || i10 == -1 || m0Var.P == -1) ? false : true;
                            if (!this.L.d()) {
                                b bVar = this.L;
                                if (z10) {
                                    bitmapV0 = v0(bVar.c());
                                } else {
                                    bitmapV0 = this.H;
                                    bitmapV0.getClass();
                                }
                                bVar.e(bitmapV0);
                            }
                            bitmapB = this.L.b();
                            bitmapB.getClass();
                            if (F0(j10, j11, bitmapB, this.L.a())) {
                                b bVar2 = this.L;
                                bVar2.getClass();
                                E0(bVar2.a());
                                this.B = 3;
                                if (z10) {
                                    b bVar3 = this.L;
                                    bVar3.getClass();
                                    int iC = bVar3.c();
                                    m0 m0Var2 = this.C;
                                    m0Var2.getClass();
                                    int i11 = m0Var2.P;
                                    m0 m0Var3 = this.C;
                                    m0Var3.getClass();
                                    if (iC == (i11 * m0Var3.O) - 1) {
                                        this.H = null;
                                    }
                                }
                                this.L = this.M;
                                this.M = null;
                                return true;
                            }
                        }
                    } else {
                        if (this.A == 3) {
                            G0();
                            this.C.getClass();
                            C0();
                            return false;
                        }
                        eVarA.p();
                        if (this.f52078u.isEmpty()) {
                            this.f52080w = true;
                            return false;
                        }
                    }
                }
            } else if (this.I) {
                this.C.getClass();
                m0 m0Var4 = this.C;
                int i102 = m0Var4.O;
                if (i102 != 1) {
                    if (!this.L.d()) {
                    }
                    bitmapB = this.L.b();
                    bitmapB.getClass();
                    if (F0(j10, j11, bitmapB, this.L.a())) {
                    }
                } else {
                    if (!this.L.d()) {
                    }
                    bitmapB = this.L.b();
                    bitmapB.getClass();
                    if (F0(j10, j11, bitmapB, this.L.a())) {
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean x0(long j10) throws ImageDecoderException {
        boolean z10;
        if (!this.I || this.L == null) {
            s3 s3VarX = X();
            c cVar = this.D;
            if (cVar != null && this.A != 3 && !this.f52079v) {
                if (this.E == null) {
                    DecoderInputBuffer decoderInputBuffer = (DecoderInputBuffer) cVar.d();
                    this.E = decoderInputBuffer;
                    if (decoderInputBuffer != null) {
                        if (this.A == 2) {
                            this.E.getClass();
                            this.E.o(4);
                            c cVar2 = this.D;
                            cVar2.getClass();
                            cVar2.b(this.E);
                            this.E = null;
                            this.A = 3;
                            return false;
                        }
                        int iR0 = r0(s3VarX, this.E, 0);
                        if (iR0 == -5) {
                            m0 m0Var = s3VarX.f52820b;
                            m0Var.getClass();
                            this.C = m0Var;
                            this.X = true;
                            this.A = 2;
                            return true;
                        }
                        if (iR0 == -4) {
                            this.E.r();
                            ByteBuffer byteBuffer = this.E.f50212d;
                            if (byteBuffer == null || byteBuffer.remaining() <= 0) {
                                DecoderInputBuffer decoderInputBuffer2 = this.E;
                                decoderInputBuffer2.getClass();
                                z10 = decoderInputBuffer2.j();
                            }
                            if (z10) {
                                DecoderInputBuffer decoderInputBuffer3 = this.E;
                                decoderInputBuffer3.getClass();
                                decoderInputBuffer3.f50210b = this.C;
                                c cVar3 = this.D;
                                cVar3.getClass();
                                DecoderInputBuffer decoderInputBuffer4 = this.E;
                                decoderInputBuffer4.getClass();
                                cVar3.b(decoderInputBuffer4);
                                this.Q = 0;
                            }
                            DecoderInputBuffer decoderInputBuffer5 = this.E;
                            decoderInputBuffer5.getClass();
                            B0(j10, decoderInputBuffer5);
                            DecoderInputBuffer decoderInputBuffer6 = this.E;
                            decoderInputBuffer6.getClass();
                            if (decoderInputBuffer6.j()) {
                                this.f52079v = true;
                                this.E = null;
                                return false;
                            }
                            long j11 = this.f52083z;
                            DecoderInputBuffer decoderInputBuffer7 = this.E;
                            decoderInputBuffer7.getClass();
                            this.f52083z = Math.max(j11, decoderInputBuffer7.f50214f);
                            if (z10) {
                                this.E = null;
                            } else {
                                DecoderInputBuffer decoderInputBuffer8 = this.E;
                                decoderInputBuffer8.getClass();
                                decoderInputBuffer8.f();
                            }
                            return !this.I;
                        }
                        if (iR0 != -3) {
                            throw new IllegalStateException();
                        }
                    }
                }
            }
        }
        return false;
    }

    private static ImageOutput y0(@q0 ImageOutput imageOutput) {
        return imageOutput == null ? ImageOutput.f52057a : imageOutput;
    }

    private boolean z0(b bVar) {
        m0 m0Var = this.C;
        m0Var.getClass();
        if (m0Var.O != -1 && this.C.P != -1) {
            int iC = bVar.c();
            m0 m0Var2 = this.C;
            m0Var2.getClass();
            if (iC != (m0Var2.P * this.C.O) - 1) {
                return false;
            }
        }
        return true;
    }

    protected boolean D0() throws ExoPlaybackException {
        return true;
    }

    protected boolean F0(long j10, long j11, Bitmap bitmap, long j12) throws ExoPlaybackException {
        long j13 = j12 - j10;
        if (!I0() && j13 >= 30000) {
            return false;
        }
        d dVar = this.G;
        if (dVar != null) {
            long j14 = j12 - this.f52081x.f52086b;
            m0 m0Var = this.C;
            m0Var.getClass();
            dVar.a(j14, m0Var);
        }
        this.F.onImageAvailable(j12 - this.f52081x.f52086b, bitmap);
        return true;
    }

    @Override // androidx.media3.exoplayer.i5
    public int a(m0 m0Var) {
        return this.f52076s.a(m0Var);
    }

    @Override // androidx.media3.exoplayer.h5
    public boolean b() {
        return this.f52080w;
    }

    @Override // androidx.media3.exoplayer.h5
    public void f(long j10, long j11) throws ExoPlaybackException {
        if (this.f52080w) {
            return;
        }
        if (this.C == null) {
            s3 s3VarX = X();
            this.f52077t.f();
            int iR0 = r0(s3VarX, this.f52077t, 2);
            if (iR0 != -5) {
                if (iR0 == -4) {
                    j0.g0(this.f52077t.j());
                    this.f52079v = true;
                    this.f52080w = true;
                    return;
                }
                return;
            }
            m0 m0Var = s3VarX.f52820b;
            m0Var.getClass();
            this.C = m0Var;
            this.X = true;
        }
        if (this.D == null) {
            C0();
        }
        try {
            Trace.beginSection("drainAndFeedDecoder");
            while (w0(j10, j11)) {
            }
            while (x0(j10)) {
            }
            Trace.endSection();
        } catch (ImageDecoderException e10) {
            throw T(e10, null, 4003);
        }
    }

    @Override // androidx.media3.exoplayer.b
    protected void g0() {
        this.C = null;
        this.f52081x = a.f52084c;
        this.f52078u.clear();
        G0();
        this.F.a();
    }

    @Override // androidx.media3.exoplayer.h5, androidx.media3.exoplayer.i5
    public String getName() {
        return "ImageRenderer";
    }

    @Override // androidx.media3.exoplayer.b
    protected void h0(boolean z10, boolean z11) throws ExoPlaybackException {
        this.B = z11 ? 1 : 0;
    }

    @Override // androidx.media3.exoplayer.h5
    public boolean isReady() {
        int i10 = this.B;
        if (i10 != 3) {
            return i10 == 0 && this.I;
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.b
    protected void j0(long j10, boolean z10, boolean z11) throws ExoPlaybackException {
        A0(1);
        this.f52080w = false;
        this.f52079v = false;
        this.H = null;
        this.L = null;
        this.M = null;
        this.I = false;
        this.E = null;
        c cVar = this.D;
        if (cVar != null) {
            cVar.flush();
        }
        this.f52078u.clear();
    }

    @Override // androidx.media3.exoplayer.b
    protected void k0() {
        G0();
    }

    @Override // androidx.media3.exoplayer.b
    protected void m0() {
        G0();
        A0(1);
    }

    @Override // androidx.media3.exoplayer.b, androidx.media3.exoplayer.e5.b
    public void o(int i10, @q0 Object obj) throws ExoPlaybackException {
        if (i10 == 15) {
            H0(obj instanceof ImageOutput ? (ImageOutput) obj : null);
        } else {
            if (i10 != 23) {
                return;
            }
            this.G = (d) obj;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        if (r2 >= r5) goto L15;
     */
    @Override // androidx.media3.exoplayer.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void p0(m0[] m0VarArr, long j10, long j11, s0.b bVar) throws ExoPlaybackException {
        if (this.f52081x.f52086b != -9223372036854775807L) {
            if (this.f52078u.isEmpty()) {
                long j12 = this.f52083z;
                if (j12 != -9223372036854775807L) {
                    long j13 = this.f52082y;
                    if (j13 != -9223372036854775807L) {
                    }
                }
            }
            this.f52078u.add(new a(this.f52083z, j11));
            return;
        }
        this.f52081x = new a(-9223372036854775807L, j11);
    }
}