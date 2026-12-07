package androidx.media3.exoplayer.source;

import androidx.media3.common.StreamKey;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.o5;
import androidx.media3.exoplayer.s3;
import androidx.media3.exoplayer.source.r0;
import androidx.media3.exoplayer.w3;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: TimeOffsetMediaPeriod.java */
/* JADX INFO: loaded from: classes3.dex */
final class a2 implements r0, r0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r0 f52918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f52919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private r0.a f52920c;

    /* JADX INFO: compiled from: TimeOffsetMediaPeriod.java */
    private static final class a implements q1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final q1 f52921a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f52922b;

        public a(q1 q1Var, long j10) {
            this.f52921a = q1Var;
            this.f52922b = j10;
        }

        public q1 a() {
            return this.f52921a;
        }

        @Override // androidx.media3.exoplayer.source.q1
        public void b() throws IOException {
            this.f52921a.b();
        }

        @Override // androidx.media3.exoplayer.source.q1
        public boolean isReady() {
            return this.f52921a.isReady();
        }

        @Override // androidx.media3.exoplayer.source.q1
        public int o(s3 s3Var, DecoderInputBuffer decoderInputBuffer, int i10) {
            int iO = this.f52921a.o(s3Var, decoderInputBuffer, i10);
            if (iO == -4) {
                decoderInputBuffer.f50214f += this.f52922b;
            }
            return iO;
        }

        @Override // androidx.media3.exoplayer.source.q1
        public int r(long j10) {
            return this.f52921a.r(j10 - this.f52922b);
        }
    }

    public a2(r0 r0Var, long j10) {
        this.f52918a = r0Var;
        this.f52919b = j10;
    }

    @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
    public boolean a() {
        return this.f52918a.a();
    }

    public r0 b() {
        return this.f52918a;
    }

    @Override // androidx.media3.exoplayer.source.r0
    public long c(long j10, o5 o5Var) {
        return this.f52918a.c(j10 - this.f52919b, o5Var) + this.f52919b;
    }

    @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
    public long d() {
        long jD = this.f52918a.d();
        if (jD == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jD + this.f52919b;
    }

    @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
    public void e(long j10) {
        this.f52918a.e(j10 - this.f52919b);
    }

    @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
    public boolean f(w3 w3Var) {
        r0 r0Var = this.f52918a;
        w3.b bVarA = w3Var.a();
        bVarA.f(w3Var.f55035a - this.f52919b);
        return r0Var.f(bVarA.d());
    }

    @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
    public long g() {
        long jG = this.f52918a.g();
        if (jG == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jG + this.f52919b;
    }

    @Override // androidx.media3.exoplayer.source.r0.a
    public void h(r0 r0Var) {
        r0.a aVar = this.f52920c;
        aVar.getClass();
        aVar.h(this);
    }

    @Override // androidx.media3.exoplayer.source.r0
    public List<StreamKey> i(List<androidx.media3.exoplayer.trackselection.v> list) {
        return this.f52918a.i(list);
    }

    @Override // androidx.media3.exoplayer.source.r0
    public long j(long j10) {
        return this.f52918a.j(j10 - this.f52919b) + this.f52919b;
    }

    @Override // androidx.media3.exoplayer.source.r0
    public long k() {
        long jK = this.f52918a.k();
        if (jK == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return jK + this.f52919b;
    }

    @Override // androidx.media3.exoplayer.source.r0
    public long l(long j10) {
        long jL = this.f52918a.l(j10 == Long.MIN_VALUE ? Long.MIN_VALUE : j10 - this.f52919b);
        if (jL == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jL + this.f52919b;
    }

    @Override // androidx.media3.exoplayer.source.r1.a
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void m(r0 r0Var) {
        r0.a aVar = this.f52920c;
        aVar.getClass();
        aVar.m(this);
    }

    @Override // androidx.media3.exoplayer.source.r0
    public f2 p() {
        return this.f52918a.p();
    }

    @Override // androidx.media3.exoplayer.source.r0
    public long s(androidx.media3.exoplayer.trackselection.v[] vVarArr, boolean[] zArr, q1[] q1VarArr, boolean[] zArr2, long j10) {
        q1[] q1VarArr2 = new q1[q1VarArr.length];
        int i10 = 0;
        while (true) {
            q1 q1VarA = null;
            if (i10 >= q1VarArr.length) {
                break;
            }
            a aVar = (a) q1VarArr[i10];
            if (aVar != null) {
                q1VarA = aVar.a();
            }
            q1VarArr2[i10] = q1VarA;
            i10++;
        }
        long jS = this.f52918a.s(vVarArr, zArr, q1VarArr2, zArr2, j10 - this.f52919b);
        for (int i11 = 0; i11 < q1VarArr.length; i11++) {
            q1 q1Var = q1VarArr2[i11];
            if (q1Var == null) {
                q1VarArr[i11] = null;
            } else {
                q1 q1Var2 = q1VarArr[i11];
                if (q1Var2 == null || ((a) q1Var2).a() != q1Var) {
                    q1VarArr[i11] = new a(q1Var, this.f52919b);
                }
            }
        }
        return jS + this.f52919b;
    }

    @Override // androidx.media3.exoplayer.source.r0
    public void u() throws IOException {
        this.f52918a.u();
    }

    @Override // androidx.media3.exoplayer.source.r0
    public void v(r0.a aVar, long j10) {
        this.f52920c = aVar;
        this.f52918a.v(this, j10 - this.f52919b);
    }

    @Override // androidx.media3.exoplayer.source.r0
    public void x(long j10, boolean z10) {
        this.f52918a.x(j10 - this.f52919b, z10);
    }
}