package androidx.media3.exoplayer.source;

import android.net.Uri;
import androidx.media3.common.m0;
import androidx.media3.common.q4;
import androidx.media3.common.z0;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.o5;
import androidx.media3.exoplayer.s3;
import androidx.media3.exoplayer.source.r0;
import androidx.media3.exoplayer.source.s0;
import androidx.media3.exoplayer.w3;
import java.util.ArrayList;

/* JADX INFO: compiled from: SilenceMediaSource.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class t1 extends androidx.media3.exoplayer.source.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f53735j = "SilenceMediaSource";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f53736k = 44100;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f53737l = 2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f53738m = 2;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final androidx.media3.common.m0 f53739n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final androidx.media3.common.z0 f53740o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final byte[] f53741p;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f53742h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.b0("this")
    private androidx.media3.common.z0 f53743i;

    /* JADX INFO: compiled from: SilenceMediaSource.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f53744a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.annotation.q0
        private Object f53745b;

        public t1 a() {
            com.google.common.base.j0.g0(this.f53744a > 0);
            long j10 = this.f53744a;
            z0.c cVarA = t1.f53740o.a();
            cVarA.L(this.f53745b);
            return new t1(j10, cVarA.a());
        }

        @y5.a
        public b b(@androidx.annotation.g0(from = 1) long j10) {
            this.f53744a = j10;
            return this;
        }

        @y5.a
        public b c(@androidx.annotation.q0 Object obj) {
            this.f53745b = obj;
            return this;
        }
    }

    /* JADX INFO: compiled from: SilenceMediaSource.java */
    private static final class c implements r0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final f2 f53746c = new f2(new q4("", t1.f53739n));

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f53747a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ArrayList<q1> f53748b = new ArrayList<>();

        public c(long j10) {
            this.f53747a = j10;
        }

        private long b(long j10) {
            return androidx.media3.common.util.r1.y(j10, 0L, this.f53747a);
        }

        @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
        public boolean a() {
            return false;
        }

        @Override // androidx.media3.exoplayer.source.r0
        public long c(long j10, o5 o5Var) {
            return b(j10);
        }

        @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
        public long d() {
            return Long.MIN_VALUE;
        }

        @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
        public void e(long j10) {
        }

        @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
        public boolean f(w3 w3Var) {
            return false;
        }

        @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
        public long g() {
            return Long.MIN_VALUE;
        }

        @Override // androidx.media3.exoplayer.source.r0
        public long j(long j10) {
            long jB = b(j10);
            for (int i10 = 0; i10 < this.f53748b.size(); i10++) {
                ((d) this.f53748b.get(i10)).a(jB);
            }
            return jB;
        }

        @Override // androidx.media3.exoplayer.source.r0
        public long k() {
            return -9223372036854775807L;
        }

        @Override // androidx.media3.exoplayer.source.r0
        public f2 p() {
            return f53746c;
        }

        @Override // androidx.media3.exoplayer.source.r0
        public long s(androidx.media3.exoplayer.trackselection.v[] vVarArr, boolean[] zArr, q1[] q1VarArr, boolean[] zArr2, long j10) {
            long jB = b(j10);
            for (int i10 = 0; i10 < vVarArr.length; i10++) {
                q1 q1Var = q1VarArr[i10];
                if (q1Var != null && (vVarArr[i10] == null || !zArr[i10])) {
                    this.f53748b.remove(q1Var);
                    q1VarArr[i10] = null;
                }
                if (q1VarArr[i10] == null && vVarArr[i10] != null) {
                    d dVar = new d(this.f53747a);
                    dVar.a(jB);
                    this.f53748b.add(dVar);
                    q1VarArr[i10] = dVar;
                    zArr2[i10] = true;
                }
            }
            return jB;
        }

        @Override // androidx.media3.exoplayer.source.r0
        public void u() {
        }

        @Override // androidx.media3.exoplayer.source.r0
        public void v(r0.a aVar, long j10) {
            aVar.h(this);
        }

        @Override // androidx.media3.exoplayer.source.r0
        public void x(long j10, boolean z10) {
        }
    }

    /* JADX INFO: compiled from: SilenceMediaSource.java */
    private static final class d implements q1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f53749a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f53750b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f53751c;

        public d(long j10) {
            this.f53749a = t1.A0(j10);
        }

        public void a(long j10) {
            this.f53751c = androidx.media3.common.util.r1.y(t1.A0(j10), 0L, this.f53749a);
        }

        @Override // androidx.media3.exoplayer.source.q1
        public void b() {
        }

        @Override // androidx.media3.exoplayer.source.q1
        public boolean isReady() {
            return true;
        }

        @Override // androidx.media3.exoplayer.source.q1
        public int o(s3 s3Var, DecoderInputBuffer decoderInputBuffer, int i10) {
            if (!this.f53750b || (i10 & 2) != 0) {
                s3Var.f52820b = t1.f53739n;
                this.f53750b = true;
                return -5;
            }
            long j10 = this.f53749a;
            long j11 = this.f53751c;
            long j12 = j10 - j11;
            if (j12 == 0) {
                decoderInputBuffer.e(4);
                return -4;
            }
            decoderInputBuffer.f50214f = t1.B0(j11);
            decoderInputBuffer.e(1);
            int iMin = (int) Math.min(t1.f53741p.length, j12);
            if ((i10 & 4) == 0) {
                decoderInputBuffer.q(iMin);
                decoderInputBuffer.f50212d.put(t1.f53741p, 0, iMin);
            }
            if ((i10 & 1) == 0) {
                this.f53751c += (long) iMin;
            }
            return -4;
        }

        @Override // androidx.media3.exoplayer.source.q1
        public int r(long j10) {
            long j11 = this.f53751c;
            a(j10);
            return (int) ((this.f53751c - j11) / ((long) t1.f53741p.length));
        }
    }

    static {
        m0.b bVar = new m0.b();
        bVar.A0("audio/raw");
        bVar.U(2);
        bVar.B0(f53736k);
        bVar.t0(2);
        androidx.media3.common.m0 m0VarQ = bVar.Q();
        f53739n = m0VarQ;
        z0.c cVar = new z0.c();
        cVar.E("SilenceMediaSource");
        cVar.M(Uri.EMPTY);
        cVar.G(m0VarQ.f48328p);
        f53740o = cVar.a();
        f53741p = new byte[androidx.media3.common.util.r1.j0(2) * 2048];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long A0(long j10) {
        return ((long) (androidx.media3.common.util.r1.j0(2) * 2)) * androidx.media3.common.util.r1.R(j10, f53736k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long B0(long j10) {
        return androidx.media3.common.util.r1.k2(j10 / ((long) androidx.media3.common.util.r1.L0(2, 2)), f53736k);
    }

    @Override // androidx.media3.exoplayer.source.s0
    public r0 D(s0.b bVar, androidx.media3.exoplayer.upstream.b bVar2, long j10) {
        return new c(this.f53742h);
    }

    @Override // androidx.media3.exoplayer.source.s0
    public synchronized void M(androidx.media3.common.z0 z0Var) {
        this.f53743i = z0Var;
    }

    @Override // androidx.media3.exoplayer.source.s0
    public boolean R(androidx.media3.common.z0 z0Var) {
        return true;
    }

    @Override // androidx.media3.exoplayer.source.s0
    public synchronized androidx.media3.common.z0 b() {
        return this.f53743i;
    }

    @Override // androidx.media3.exoplayer.source.a
    protected void o0(@androidx.annotation.q0 androidx.media3.datasource.m1 m1Var) {
        p0(new u1(this.f53742h, true, false, false, (Object) null, b()));
    }

    @Override // androidx.media3.exoplayer.source.a
    protected void q0() {
    }

    @Override // androidx.media3.exoplayer.source.s0
    public void r(r0 r0Var) {
    }

    @Override // androidx.media3.exoplayer.source.s0
    public void v() {
    }

    public t1(long j10) {
        this(j10, f53740o);
    }

    private t1(long j10, androidx.media3.common.z0 z0Var) {
        com.google.common.base.j0.d(j10 >= 0);
        this.f53742h = j10;
        this.f53743i = z0Var;
    }
}