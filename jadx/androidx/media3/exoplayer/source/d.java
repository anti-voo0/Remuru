package androidx.media3.exoplayer.source;

import androidx.media3.common.StreamKey;
import androidx.media3.common.m0;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.o5;
import androidx.media3.exoplayer.s3;
import androidx.media3.exoplayer.source.ClippingMediaSource;
import androidx.media3.exoplayer.source.r0;
import androidx.media3.exoplayer.w3;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: ClippingMediaPeriod.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class d implements r0, r0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r0 f53131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f53132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.q0
    private r0.a f53133c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a[] f53134d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f53135e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f53136f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    long f53137g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    long f53138h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.q0
    private ClippingMediaSource.IllegalClippingException f53139i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f53140j;

    /* JADX INFO: compiled from: ClippingMediaPeriod.java */
    private final class a implements q1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final q1 f53141a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f53142b;

        public a(q1 q1Var) {
            this.f53141a = q1Var;
        }

        public void a() {
            this.f53142b = false;
        }

        @Override // androidx.media3.exoplayer.source.q1
        public void b() throws IOException {
            this.f53141a.b();
        }

        @Override // androidx.media3.exoplayer.source.q1
        public boolean isReady() {
            return !d.this.w() && this.f53141a.isReady();
        }

        @Override // androidx.media3.exoplayer.source.q1
        public int o(s3 s3Var, DecoderInputBuffer decoderInputBuffer, int i10) {
            if (d.this.w()) {
                return -3;
            }
            if (d.this.f53140j) {
                int iO = this.f53141a.o(s3Var, decoderInputBuffer, i10);
                if (iO != -5) {
                    return iO;
                }
                d dVar = d.this;
                d.C(s3Var, dVar.f53137g, dVar.f53138h);
                return -5;
            }
            if (this.f53142b) {
                decoderInputBuffer.o(4);
                return -4;
            }
            long jD = d.this.d();
            int iO2 = this.f53141a.o(s3Var, decoderInputBuffer, i10);
            if (d.this.f53136f != -9223372036854775807L && iO2 != -3) {
                d.this.f53136f = -9223372036854775807L;
            }
            if (iO2 == -5) {
                d dVar2 = d.this;
                d.C(s3Var, dVar2.f53137g, dVar2.f53138h);
                return -5;
            }
            long j10 = d.this.f53138h;
            if (j10 == Long.MIN_VALUE || ((iO2 != -4 || decoderInputBuffer.f50214f < j10) && !(iO2 == -3 && jD == Long.MIN_VALUE && !decoderInputBuffer.f50213e))) {
                return iO2;
            }
            decoderInputBuffer.f();
            decoderInputBuffer.o(4);
            this.f53142b = true;
            return -4;
        }

        @Override // androidx.media3.exoplayer.source.q1
        public int r(long j10) {
            if (d.this.w()) {
                return -3;
            }
            return this.f53141a.r(j10);
        }
    }

    public d(r0 r0Var, boolean z10, long j10, long j11) {
        this(r0Var, z10, j10, j11, false);
    }

    private static boolean A(long j10, long j11, androidx.media3.exoplayer.trackselection.v[] vVarArr) {
        if (j10 < j11) {
            return true;
        }
        if (j10 != 0) {
            for (androidx.media3.exoplayer.trackselection.v vVar : vVarArr) {
                if (vVar != null) {
                    androidx.media3.common.m0 m0VarN = vVar.n();
                    if (!androidx.media3.common.h1.a(m0VarN.f48328p, m0VarN.f48323k)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void C(s3 s3Var, long j10, long j11) {
        androidx.media3.common.m0 m0Var = s3Var.f52820b;
        m0Var.getClass();
        int i10 = m0Var.K;
        if (i10 == 0 && m0Var.L == 0) {
            return;
        }
        if (j10 != 0) {
            i10 = 0;
        }
        int i11 = j11 == Long.MIN_VALUE ? m0Var.L : 0;
        m0.b bVarB = m0Var.b();
        bVarB.e0(i10);
        bVarB.f0(i11);
        s3Var.f52820b = bVarB.Q();
    }

    private o5 r(long j10, o5 o5Var) {
        long jY = androidx.media3.common.util.r1.y(o5Var.f52413a, 0L, j10 - this.f53137g);
        long j11 = o5Var.f52414b;
        long j12 = this.f53138h;
        long jY2 = androidx.media3.common.util.r1.y(j11, 0L, j12 == Long.MIN_VALUE ? Long.MAX_VALUE : j12 - j10);
        return (jY == o5Var.f52413a && jY2 == o5Var.f52414b) ? o5Var : new o5(jY, jY2);
    }

    private static long t(long j10, long j11, long j12) {
        long jMax = Math.max(j10, j11);
        return j12 != Long.MIN_VALUE ? Math.min(jMax, j12) : jMax;
    }

    public void B(long j10, long j11) {
        this.f53137g = j10;
        this.f53138h = j11;
        if (this.f53132b) {
            long jL = this.f53131a.l(j11);
            com.google.common.base.j0.v0(jL == Long.MIN_VALUE || jL == j11, "Period updating end positions not supported, %s!=%s", jL, j11);
            this.f53140j = jL == j11;
        }
    }

    @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
    public boolean a() {
        return this.f53131a.a();
    }

    @Override // androidx.media3.exoplayer.source.r0
    public long c(long j10, o5 o5Var) {
        long j11 = this.f53137g;
        if (j10 == j11) {
            return j11;
        }
        return this.f53131a.c(j10, r(j10, o5Var));
    }

    @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
    public long d() {
        long jD = this.f53131a.d();
        if (!this.f53140j) {
            if (jD != Long.MIN_VALUE) {
                long j10 = this.f53138h;
                if (j10 == Long.MIN_VALUE || jD < j10) {
                }
            }
            return Long.MIN_VALUE;
        }
        long j11 = this.f53138h;
        if (j11 != Long.MIN_VALUE && jD != Long.MIN_VALUE) {
            return Math.min(j11, jD);
        }
        return jD;
    }

    @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
    public void e(long j10) {
        this.f53131a.e(j10);
    }

    @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
    public boolean f(w3 w3Var) {
        return this.f53131a.f(w3Var);
    }

    @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
    public long g() {
        long jG = this.f53131a.g();
        if (!this.f53140j) {
            if (jG != Long.MIN_VALUE) {
                long j10 = this.f53138h;
                if (j10 == Long.MIN_VALUE || jG < j10) {
                }
            }
            return Long.MIN_VALUE;
        }
        long j11 = this.f53138h;
        if (j11 != Long.MIN_VALUE && jG != Long.MIN_VALUE) {
            return Math.min(j11, jG);
        }
        return jG;
    }

    @Override // androidx.media3.exoplayer.source.r0.a
    public void h(r0 r0Var) {
        if (this.f53139i != null) {
            return;
        }
        r0.a aVar = this.f53133c;
        aVar.getClass();
        aVar.h(this);
    }

    @Override // androidx.media3.exoplayer.source.r0
    public List<StreamKey> i(List<androidx.media3.exoplayer.trackselection.v> list) {
        return this.f53131a.i(list);
    }

    @Override // androidx.media3.exoplayer.source.r0
    public long j(long j10) {
        this.f53135e = -9223372036854775807L;
        for (a aVar : this.f53134d) {
            if (aVar != null) {
                aVar.a();
            }
        }
        return t(this.f53131a.j(j10), this.f53137g, this.f53138h);
    }

    @Override // androidx.media3.exoplayer.source.r0
    public long k() {
        if (w()) {
            long j10 = this.f53135e;
            this.f53135e = -9223372036854775807L;
            this.f53136f = j10;
            long jK = k();
            return jK != -9223372036854775807L ? jK : j10;
        }
        long jK2 = this.f53131a.k();
        if (jK2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        long jT = t(jK2, this.f53137g, this.f53138h);
        if (jT == this.f53136f) {
            return -9223372036854775807L;
        }
        this.f53136f = jT;
        return jT;
    }

    @Override // androidx.media3.exoplayer.source.r0
    public f2 p() {
        return this.f53131a.p();
    }

    @Override // androidx.media3.exoplayer.source.r0
    public long s(androidx.media3.exoplayer.trackselection.v[] vVarArr, boolean[] zArr, q1[] q1VarArr, boolean[] zArr2, long j10) {
        this.f53134d = new a[q1VarArr.length];
        q1[] q1VarArr2 = new q1[q1VarArr.length];
        int i10 = 0;
        while (true) {
            q1 q1Var = null;
            if (i10 >= q1VarArr.length) {
                break;
            }
            a[] aVarArr = this.f53134d;
            a aVar = (a) q1VarArr[i10];
            aVarArr[i10] = aVar;
            if (aVar != null) {
                q1Var = aVar.f53141a;
            }
            q1VarArr2[i10] = q1Var;
            i10++;
        }
        long jS = this.f53131a.s(vVarArr, zArr, q1VarArr2, zArr2, j10);
        long jT = t(jS, j10, this.f53138h);
        this.f53135e = (w() && A(jS, j10, vVarArr)) ? jT : -9223372036854775807L;
        for (int i11 = 0; i11 < q1VarArr.length; i11++) {
            q1 q1Var2 = q1VarArr2[i11];
            if (q1Var2 == null) {
                this.f53134d[i11] = null;
            } else {
                a[] aVarArr2 = this.f53134d;
                a aVar2 = aVarArr2[i11];
                if (aVar2 == null || aVar2.f53141a != q1Var2) {
                    aVarArr2[i11] = new a(q1Var2);
                }
            }
            q1VarArr[i11] = this.f53134d[i11];
        }
        return jT;
    }

    @Override // androidx.media3.exoplayer.source.r0
    public void u() throws IOException {
        ClippingMediaSource.IllegalClippingException illegalClippingException = this.f53139i;
        if (illegalClippingException != null) {
            throw illegalClippingException;
        }
        this.f53131a.u();
    }

    @Override // androidx.media3.exoplayer.source.r0
    public void v(r0.a aVar, long j10) {
        this.f53133c = aVar;
        this.f53131a.v(this, j10);
    }

    boolean w() {
        return this.f53135e != -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.source.r0
    public void x(long j10, boolean z10) {
        this.f53131a.x(j10, z10);
    }

    @Override // androidx.media3.exoplayer.source.r1.a
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void m(r0 r0Var) {
        r0.a aVar = this.f53133c;
        aVar.getClass();
        aVar.m(this);
    }

    public void z(ClippingMediaSource.IllegalClippingException illegalClippingException) {
        this.f53139i = illegalClippingException;
    }

    @androidx.media3.common.util.u
    public d(r0 r0Var, boolean z10, long j10, long j11, boolean z11) {
        this.f53131a = r0Var;
        this.f53134d = new a[0];
        this.f53135e = z10 ? j10 : -9223372036854775807L;
        this.f53136f = -9223372036854775807L;
        this.f53132b = z11;
        B(j10, j11);
    }
}