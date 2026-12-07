package androidx.media3.extractor;

import androidx.annotation.m1;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: FlacStreamMetadata.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class b0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f55219m = "FlacStreamMetadata";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f55220n = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f55221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f55222b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f55223c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f55224d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f55225e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f55226f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f55227g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f55228h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f55229i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f55230j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @androidx.annotation.q0
    public final a f55231k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @androidx.annotation.q0
    private final androidx.media3.common.g1 f55232l;

    /* JADX INFO: compiled from: FlacStreamMetadata.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long[] f55233a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long[] f55234b;

        public a(long[] jArr, long[] jArr2) {
            this.f55233a = jArr;
            this.f55234b = jArr2;
        }
    }

    public b0(byte[] bArr, int i10) {
        androidx.media3.common.util.r0 r0Var = new androidx.media3.common.util.r0(bArr, bArr.length);
        r0Var.q(i10 * 8);
        this.f55221a = r0Var.h(16);
        this.f55222b = r0Var.h(16);
        this.f55223c = r0Var.h(24);
        this.f55224d = r0Var.h(24);
        int iH = r0Var.h(20);
        this.f55225e = iH;
        this.f55226f = m(iH);
        this.f55227g = r0Var.h(3) + 1;
        int iH2 = r0Var.h(5) + 1;
        this.f55228h = iH2;
        this.f55229i = f(iH2);
        this.f55230j = r0Var.j(36);
        this.f55231k = null;
        this.f55232l = null;
    }

    @androidx.annotation.q0
    private static androidx.media3.common.g1 a(List<String> list, List<androidx.media3.extractor.metadata.flac.a> list2) {
        androidx.media3.common.g1 g1VarD = d1.d(list);
        if (g1VarD == null && list2.isEmpty()) {
            return null;
        }
        return new androidx.media3.common.g1(list2).b(g1VarD);
    }

    private static int f(int i10) {
        if (i10 == 8) {
            return 1;
        }
        if (i10 == 12) {
            return 2;
        }
        if (i10 == 16) {
            return 4;
        }
        if (i10 == 20) {
            return 5;
        }
        if (i10 != 24) {
            return i10 != 32 ? -1 : 7;
        }
        return 6;
    }

    private static int m(int i10) {
        switch (i10) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case p.f56451f /* 192000 */:
                return 3;
            default:
                return -1;
        }
    }

    public b0 b(List<androidx.media3.extractor.metadata.flac.a> list) {
        return new b0(this.f55221a, this.f55222b, this.f55223c, this.f55224d, this.f55225e, this.f55227g, this.f55228h, this.f55230j, this.f55231k, k(new androidx.media3.common.g1(list)));
    }

    public b0 c(@androidx.annotation.q0 a aVar) {
        return new b0(this.f55221a, this.f55222b, this.f55223c, this.f55224d, this.f55225e, this.f55227g, this.f55228h, this.f55230j, aVar, this.f55232l);
    }

    public b0 d(List<String> list) {
        return new b0(this.f55221a, this.f55222b, this.f55223c, this.f55224d, this.f55225e, this.f55227g, this.f55228h, this.f55230j, this.f55231k, k(d1.d(list)));
    }

    public long e() {
        long j10;
        long j11;
        int i10 = this.f55224d;
        if (i10 > 0) {
            j10 = (((long) i10) + ((long) this.f55223c)) / 2;
            j11 = 1;
        } else {
            int i11 = this.f55221a;
            j10 = ((((i11 != this.f55222b || i11 <= 0) ? 4096L : i11) * ((long) this.f55227g)) * ((long) this.f55228h)) / 8;
            j11 = 64;
        }
        return j10 + j11;
    }

    public int g() {
        return this.f55228h * this.f55225e * this.f55227g;
    }

    public long h() {
        long j10 = this.f55230j;
        if (j10 == 0) {
            return -9223372036854775807L;
        }
        return (j10 * 1000000) / ((long) this.f55225e);
    }

    public androidx.media3.common.m0 i(byte[] bArr, @androidx.annotation.q0 androidx.media3.common.g1 g1Var) {
        bArr[4] = -128;
        int i10 = this.f55224d;
        if (i10 <= 0) {
            i10 = -1;
        }
        androidx.media3.common.g1 g1VarK = k(g1Var);
        m0.b bVar = new m0.b();
        bVar.A0("audio/flac");
        bVar.p0(i10);
        bVar.U(this.f55227g);
        bVar.B0(this.f55225e);
        bVar.t0(r1.H0(this.f55228h));
        bVar.l0(Collections.singletonList(bArr));
        bVar.s0(g1VarK);
        return bVar.Q();
    }

    public int j() {
        return (this.f55228h / 8) * this.f55222b * this.f55227g;
    }

    @androidx.annotation.q0
    public androidx.media3.common.g1 k(@androidx.annotation.q0 androidx.media3.common.g1 g1Var) {
        androidx.media3.common.g1 g1Var2 = this.f55232l;
        return g1Var2 == null ? g1Var : g1Var2.b(g1Var);
    }

    public long l(long j10) {
        return r1.y((j10 * ((long) this.f55225e)) / 1000000, 0L, this.f55230j - 1);
    }

    public b0(int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, ArrayList<String> arrayList, ArrayList<androidx.media3.extractor.metadata.flac.a> arrayList2) {
        this(i10, i11, i12, i13, i14, i15, i16, j10, (a) null, a(arrayList, arrayList2));
    }

    @m1
    b0(int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, @androidx.annotation.q0 a aVar, @androidx.annotation.q0 androidx.media3.common.g1 g1Var) {
        this.f55221a = i10;
        this.f55222b = i11;
        this.f55223c = i12;
        this.f55224d = i13;
        this.f55225e = i14;
        this.f55226f = m(i14);
        this.f55227g = i15;
        this.f55228h = i16;
        this.f55229i = f(i16);
        this.f55230j = j10;
        this.f55231k = aVar;
        this.f55232l = g1Var;
    }
}