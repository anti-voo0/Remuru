package androidx.media3.extractor.mp4;

import android.util.Pair;
import androidx.annotation.q0;
import androidx.camera.camera2.internal.i1;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.ParserException;
import androidx.media3.common.a0;
import androidx.media3.common.g1;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r0;
import androidx.media3.common.util.r1;
import androidx.media3.common.util.s0;
import androidx.media3.container.d;
import androidx.media3.container.h;
import androidx.media3.extractor.a;
import androidx.media3.extractor.d1;
import androidx.media3.extractor.e1;
import androidx.media3.extractor.k0;
import androidx.media3.extractor.l0;
import androidx.media3.extractor.mp4.d;
import androidx.work.z0;
import com.google.common.base.j0;
import com.google.common.collect.k6;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: BoxParser.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f56047b = 1668047728;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f56048c = 1835299937;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f56049d = 1835365473;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f56050e = 1852009571;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f56051f = 1852009592;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f56052g = 1935832172;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f56053h = 1936684398;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f56054i = 1937072756;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f56055j = 1937072752;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f56056k = 1952807028;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f56057l = 1986618469;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f56058m = 8000;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f56059n = 16000;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f56060o = 4;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f56061p = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f56046a = "BoxParsers";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final byte[] f56062q = r1.Y0("OpusHead");

    /* JADX INFO: compiled from: BoxParser.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f56063a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f56064b;

        public a(long j10, long j11) {
            this.f56063a = j10;
            this.f56064b = j11;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.extractor.mp4.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BoxParser.java */
    private static final class C0466b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f56065a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f56066b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f56067c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f56068d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f56069e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final s0 f56070f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final s0 f56071g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f56072h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f56073i;

        public C0466b(s0 s0Var, s0 s0Var2, boolean z10) throws ParserException {
            this.f56071g = s0Var;
            this.f56070f = s0Var2;
            this.f56069e = z10;
            s0Var2.j0(12);
            this.f56065a = s0Var2.Y();
            s0Var.j0(12);
            this.f56073i = s0Var.Y();
            androidx.media3.extractor.v.a(s0Var.B() == 1, "first_chunk must be 1");
            this.f56066b = -1;
        }

        public boolean a() {
            int i10 = this.f56066b + 1;
            this.f56066b = i10;
            if (i10 == this.f56065a) {
                return false;
            }
            this.f56068d = this.f56069e ? this.f56070f.b0() : this.f56070f.W();
            if (this.f56066b == this.f56072h) {
                this.f56067c = this.f56071g.Y();
                this.f56071g.l0(4);
                int i11 = this.f56073i - 1;
                this.f56073i = i11;
                this.f56072h = i11 > 0 ? this.f56071g.Y() - 1 : -1;
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: BoxParser.java */
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f56074a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f56075b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f56076c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f56077d;

        public c(String str, byte[] bArr, long j10, long j11) {
            this.f56074a = str;
            this.f56075b = bArr;
            this.f56076c = j10;
            this.f56077d = j11;
        }
    }

    /* JADX INFO: compiled from: BoxParser.java */
    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final g f56078a;

        public d(g gVar) {
            this.f56078a = gVar;
        }
    }

    /* JADX INFO: compiled from: BoxParser.java */
    private static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f56079a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f56080b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @q0
        private final String f56081c;

        public e(long j10, long j11, @q0 String str) {
            this.f56079a = j10;
            this.f56080b = j11;
            this.f56081c = str;
        }
    }

    /* JADX INFO: compiled from: BoxParser.java */
    private interface f {
        int a();

        int b();

        int c();
    }

    /* JADX INFO: compiled from: BoxParser.java */
    private static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f56082a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f56083b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f56084c;

        public g(boolean z10, boolean z11, boolean z12) {
            this.f56082a = z10;
            this.f56083b = z11;
            this.f56084c = z12;
        }
    }

    /* JADX INFO: compiled from: BoxParser.java */
    private static final class h {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f56085e = 8;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final z[] f56086a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @q0
        public m0 f56087b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f56088c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f56089d = 0;

        public h(int i10) {
            this.f56086a = new z[i10];
        }
    }

    /* JADX INFO: compiled from: BoxParser.java */
    static final class i implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f56090a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f56091b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final s0 f56092c;

        public i(d.c cVar, m0 m0Var) {
            s0 s0Var = cVar.f49595b2;
            this.f56092c = s0Var;
            s0Var.j0(12);
            int iY = s0Var.Y();
            if ("audio/raw".equals(m0Var.f48328p)) {
                int iL0 = r1.L0(m0Var.J, m0Var.H);
                if (iY % iL0 != 0) {
                    androidx.media3.common.util.c0.n("BoxParsers", "Audio sample size mismatch. stsd sample size: " + iL0 + ", stsz sample size: " + iY);
                    iY = iL0;
                }
            }
            this.f56090a = iY == 0 ? -1 : iY;
            this.f56091b = s0Var.Y();
        }

        @Override // androidx.media3.extractor.mp4.b.f
        public int a() {
            int i10 = this.f56090a;
            return i10 == -1 ? this.f56092c.Y() : i10;
        }

        @Override // androidx.media3.extractor.mp4.b.f
        public int b() {
            return this.f56091b;
        }

        @Override // androidx.media3.extractor.mp4.b.f
        public int c() {
            return this.f56090a;
        }
    }

    /* JADX INFO: compiled from: BoxParser.java */
    static final class j implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final s0 f56093a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f56094b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f56095c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f56096d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f56097e;

        public j(d.c cVar) {
            s0 s0Var = cVar.f49595b2;
            this.f56093a = s0Var;
            s0Var.j0(12);
            this.f56095c = s0Var.Y() & 255;
            this.f56094b = s0Var.Y();
        }

        @Override // androidx.media3.extractor.mp4.b.f
        public int a() {
            int i10 = this.f56095c;
            if (i10 == 8) {
                return this.f56093a.U();
            }
            if (i10 == 16) {
                return this.f56093a.c0();
            }
            int i11 = this.f56096d;
            this.f56096d = i11 + 1;
            if (i11 % 2 != 0) {
                return this.f56097e & 15;
            }
            int iU = this.f56093a.U();
            this.f56097e = iU;
            return (iU & androidx.media3.extractor.ts.c0.A) >> 4;
        }

        @Override // androidx.media3.extractor.mp4.b.f
        public int b() {
            return this.f56094b;
        }

        @Override // androidx.media3.extractor.mp4.b.f
        public int c() {
            return -1;
        }
    }

    /* JADX INFO: compiled from: BoxParser.java */
    private static final class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f56098a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f56099b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f56100c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f56101d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f56102e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f56103f;

        public k(int i10, long j10, int i11, int i12, int i13, int i14) {
            this.f56098a = i10;
            this.f56099b = j10;
            this.f56100c = i11;
            this.f56101d = i12;
            this.f56102e = i13;
            this.f56103f = i14;
        }
    }

    /* JADX INFO: compiled from: BoxParser.java */
    static final class l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @q0
        private final d f56104a;

        public l(d dVar) {
            this.f56104a = dVar;
        }

        public boolean b() {
            d dVar = this.f56104a;
            return dVar != null && dVar.f56078a.f56082a && this.f56104a.f56078a.f56083b;
        }
    }

    private b() {
    }

    @q0
    private static z A(s0 s0Var, int i10, int i11, String str) {
        int i12;
        int i13;
        int i14 = i10 + 8;
        while (true) {
            byte[] bArr = null;
            if (i14 - i10 >= i11) {
                return null;
            }
            s0Var.j0(i14);
            int iB = s0Var.B();
            if (s0Var.B() == 1952804451) {
                int iQ = q(s0Var.B());
                s0Var.l0(1);
                if (iQ == 0) {
                    s0Var.l0(1);
                    i13 = 0;
                    i12 = 0;
                } else {
                    int iU = s0Var.U();
                    i12 = iU & 15;
                    i13 = (iU & androidx.media3.extractor.ts.c0.A) >> 4;
                }
                boolean z10 = s0Var.U() == 1;
                int iU2 = s0Var.U();
                byte[] bArr2 = new byte[16];
                s0Var.w(bArr2, 0, 16);
                if (z10 && iU2 == 0) {
                    int iU3 = s0Var.U();
                    bArr = new byte[iU3];
                    s0Var.w(bArr, 0, iU3);
                }
                return new z(z10, str, iU2, bArr2, i13, i12, bArr);
            }
            i14 += iB;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x0202, code lost:
    
        r4 = r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x017d  */
    /* JADX WARN: Type inference failed for: r26v2 */
    /* JADX WARN: Type inference failed for: r26v3 */
    /* JADX WARN: Type inference failed for: r26v4 */
    /* JADX WARN: Type inference failed for: r26v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r26v8 */
    /* JADX WARN: Type inference failed for: r29v0 */
    /* JADX WARN: Type inference failed for: r29v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r29v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static b0 B(y yVar, d.b bVar, k0 k0Var, boolean z10) throws ParserException {
        f jVar;
        boolean z11;
        int iY;
        int iY2;
        int iY3;
        int i10;
        int i11;
        long[] jArr;
        int[] iArrCopyOf;
        ArrayList arrayList;
        int[] iArr;
        int i12;
        int i13;
        int i14;
        int length;
        long[] jArr2;
        long j10;
        int[] iArr2;
        long j11;
        int i15;
        int i16;
        ArrayList arrayList2;
        long j12;
        long[] jArr3;
        long j13;
        int[] iArr3;
        y yVarA;
        int[] iArr4;
        long[] jArr4;
        int i17;
        int i18;
        int i19;
        int i20;
        long jO2;
        y yVarA2 = yVar;
        d.c cVarE = bVar.e(1937011578);
        if (cVarE != null) {
            jVar = new i(cVarE, yVarA2.f56298g);
        } else {
            d.c cVarE2 = bVar.e(1937013298);
            if (cVarE2 == null) {
                throw ParserException.a("Track has no sample table size information", null);
            }
            jVar = new j(cVarE2);
        }
        int iB = jVar.b();
        if (iB == 0) {
            return new b0(yVarA2, new long[0], new int[0], 0, new long[0], new int[0], new int[0], false, 0L, 0);
        }
        if (yVarA2.f56293b == 2) {
            long j14 = yVarA2.f56297f;
            if (j14 > 0) {
                float f10 = iB / (j14 / 1000000.0f);
                m0.b bVarB = yVarA2.f56298g.b();
                bVarB.g0(f10);
                yVarA2 = yVarA2.a(bVarB.Q());
            }
        }
        d.c cVarE3 = bVar.e(1937007471);
        if (cVarE3 == null) {
            cVarE3 = bVar.e(1668232756);
            cVarE3.getClass();
            z11 = true;
        } else {
            z11 = false;
        }
        s0 s0Var = cVarE3.f49595b2;
        d.c cVarE4 = bVar.e(1937011555);
        cVarE4.getClass();
        s0 s0Var2 = cVarE4.f49595b2;
        d.c cVarE5 = bVar.e(1937011827);
        cVarE5.getClass();
        s0 s0Var3 = cVarE5.f49595b2;
        d.c cVarE6 = bVar.e(1937011571);
        s0 s0Var4 = cVarE6 != null ? cVarE6.f49595b2 : null;
        d.c cVarE7 = bVar.e(1668576371);
        s0 s0Var5 = cVarE7 != null ? cVarE7.f49595b2 : null;
        C0466b c0466b = new C0466b(s0Var2, s0Var, z11);
        s0Var3.j0(12);
        int iY4 = s0Var3.Y() - 1;
        int iY5 = s0Var3.Y();
        int iY6 = s0Var3.Y();
        if (s0Var5 != null) {
            s0Var5.j0(12);
            iY = s0Var5.Y();
        } else {
            iY = 0;
        }
        if (s0Var4 != null) {
            s0Var4.j0(12);
            iY2 = s0Var4.Y();
            if (iY2 <= 0) {
                iY3 = -1;
                i10 = 1;
                s0Var4 = null;
                int iC = jVar.c();
                String str = yVarA2.f56298g.f48328p;
                i11 = (iC == -1 && ("audio/raw".equals(str) || "audio/g711-mlaw".equals(str) || "audio/g711-alaw".equals(str)) && iY4 == 0 && iY == 0 && iY2 == 0) ? i10 : 0;
                ArrayList arrayList3 = new ArrayList();
                ?? r29 = s0Var4 != null ? i10 : 0;
                if (i11 == 0) {
                    int i21 = c0466b.f56065a;
                    long[] jArr5 = new long[i21];
                    int[] iArr5 = new int[i21];
                    while (c0466b.a()) {
                        int i22 = c0466b.f56066b;
                        jArr5[i22] = c0466b.f56068d;
                        iArr5[i22] = c0466b.f56067c;
                    }
                    d.b bVarA = androidx.media3.extractor.mp4.d.a(iC, jArr5, iArr5, iY6);
                    long[] jArr6 = z10 ? new long[0] : bVarA.f56122a;
                    int[] iArr6 = z10 ? new int[0] : bVarA.f56123b;
                    jArr = z10 ? new long[0] : bVarA.f56125d;
                    iArrCopyOf = z10 ? new int[0] : bVarA.f56126e;
                    int i23 = bVarA.f56124c;
                    long j15 = bVarA.f56127f;
                    j10 = bVarA.f56128g;
                    length = bVarA.f56122a.length;
                    jArr2 = jArr6;
                    iArr2 = iArr6;
                    arrayList = arrayList3;
                    i15 = i23;
                    j11 = j15;
                } else {
                    long[] jArr7 = z10 ? new long[0] : new long[iB];
                    s0 s0Var6 = s0Var5;
                    int[] iArrCopyOf2 = z10 ? new int[0] : new int[iB];
                    f fVar = jVar;
                    jArr = z10 ? new long[0] : new long[iB];
                    int i24 = iY2;
                    iArrCopyOf = z10 ? new int[0] : new int[iB];
                    int i25 = iY3;
                    int i26 = iY;
                    int iY7 = i25;
                    int i27 = iY4;
                    s0 s0Var7 = s0Var4;
                    long j16 = 0;
                    long j17 = 0;
                    int i28 = i24;
                    int i29 = 0;
                    int i30 = 0;
                    int iB2 = 0;
                    int i31 = 0;
                    int iY8 = 0;
                    long j18 = 0;
                    while (true) {
                        if (i30 >= iB) {
                            arrayList = arrayList3;
                            break;
                        }
                        long j19 = j17;
                        ?? A = i10;
                        while (i31 == 0) {
                            A = c0466b.a();
                            if (A == 0) {
                                break;
                            }
                            ArrayList arrayList4 = arrayList3;
                            long j20 = c0466b.f56068d;
                            i31 = c0466b.f56067c;
                            j19 = j20;
                            arrayList3 = arrayList4;
                            iY6 = iY6;
                            iB = iB;
                            A = A;
                        }
                        int i32 = iB;
                        arrayList = arrayList3;
                        int i33 = iY6;
                        if (A == 0) {
                            androidx.media3.common.util.c0.n("BoxParsers", "Unexpected end of chunk data");
                            if (z10) {
                                iArr = iArrCopyOf2;
                                iB = i30;
                            } else {
                                long[] jArrCopyOf = Arrays.copyOf(jArr7, i30);
                                iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i30);
                                long[] jArrCopyOf2 = Arrays.copyOf(jArr, i30);
                                jArr7 = jArrCopyOf;
                                iArrCopyOf = Arrays.copyOf(iArrCopyOf, i30);
                                iB = i30;
                                jArr = jArrCopyOf2;
                            }
                        } else {
                            if (s0Var6 != null) {
                                while (iY8 == 0 && i26 > 0) {
                                    iY8 = s0Var6.Y();
                                    iB2 = s0Var6.B();
                                    i26--;
                                }
                                iY8--;
                            }
                            int iA = fVar.a();
                            long j21 = iA;
                            j16 += j21;
                            if (iA > i29) {
                                i29 = iA;
                            }
                            if (z10) {
                                i16 = i29;
                            } else {
                                jArr7[i30] = j19;
                                iArrCopyOf2[i30] = iA;
                                i16 = i29;
                                jArr[i30] = j18 + ((long) iB2);
                                iArrCopyOf[i30] = s0Var7 == null ? i10 : 0;
                                if (i30 == iY7) {
                                    iArrCopyOf[i30] = i10;
                                    arrayList2 = arrayList;
                                    arrayList2.add(Integer.valueOf(i30));
                                }
                                if (s0Var7 != null && i30 == iY7 && i28 - 1 > 0) {
                                    iY7 = s0Var7.Y() - 1;
                                }
                                ArrayList arrayList5 = arrayList2;
                                C0466b c0466b2 = c0466b;
                                int iB3 = i33;
                                j18 += (long) iB3;
                                iY5--;
                                if (iY5 != 0 && i27 > 0) {
                                    i27--;
                                    iY5 = s0Var3.Y();
                                    iB3 = s0Var3.B();
                                }
                                long j22 = j19 + j21;
                                i31--;
                                i30++;
                                iY6 = iB3;
                                i29 = i16;
                                arrayList3 = arrayList5;
                                c0466b = c0466b2;
                                j17 = j22;
                                iB = i32;
                            }
                            arrayList2 = arrayList;
                            if (s0Var7 != null) {
                                iY7 = s0Var7.Y() - 1;
                            }
                            ArrayList arrayList52 = arrayList2;
                            C0466b c0466b22 = c0466b;
                            int iB32 = i33;
                            j18 += (long) iB32;
                            iY5--;
                            if (iY5 != 0) {
                            }
                            long j222 = j19 + j21;
                            i31--;
                            i30++;
                            iY6 = iB32;
                            i29 = i16;
                            arrayList3 = arrayList52;
                            c0466b = c0466b22;
                            j17 = j222;
                            iB = i32;
                        }
                    }
                    int i34 = i31;
                    long j23 = j18 + ((long) iB2);
                    if (s0Var6 != null) {
                        for (int i35 = i26; i35 > 0; i35--) {
                            if (s0Var6.Y() != 0) {
                                i12 = 0;
                                break;
                            }
                            s0Var6.B();
                        }
                        i12 = i10;
                        if (i28 != 0 && iY5 == 0 && i34 == 0 && i27 == 0 && iY8 == 0 && i12 != 0) {
                            i13 = i29;
                            i14 = iB;
                        } else {
                            StringBuilder sb2 = new StringBuilder("Inconsistent stbl box for track ");
                            i13 = i29;
                            i14 = iB;
                            androidx.compose.ui.spatial.d.a(sb2, yVarA2.f56292a, ": remainingSynchronizationSamples ", i28, ", remainingSamplesAtTimestampDelta ");
                            androidx.compose.ui.spatial.d.a(sb2, iY5, ", remainingSamplesInChunk ", i34, ", remainingTimestampDeltaChanges ");
                            sb2.append(i27);
                            sb2.append(", remainingSamplesAtTimestampOffset ");
                            sb2.append(iY8);
                            sb2.append(i12 != 0 ? ", ctts invalid" : "");
                            androidx.media3.common.util.c0.n("BoxParsers", sb2.toString());
                        }
                        length = i14;
                        jArr2 = jArr7;
                        j10 = j16;
                        iArr2 = iArr;
                        j11 = j23;
                        i15 = i13;
                    } else {
                        i12 = i10;
                        if (i28 != 0) {
                            StringBuilder sb22 = new StringBuilder("Inconsistent stbl box for track ");
                            i13 = i29;
                            i14 = iB;
                            androidx.compose.ui.spatial.d.a(sb22, yVarA2.f56292a, ": remainingSynchronizationSamples ", i28, ", remainingSamplesAtTimestampDelta ");
                            androidx.compose.ui.spatial.d.a(sb22, iY5, ", remainingSamplesInChunk ", i34, ", remainingTimestampDeltaChanges ");
                            sb22.append(i27);
                            sb22.append(", remainingSamplesAtTimestampOffset ");
                            sb22.append(iY8);
                            sb22.append(i12 != 0 ? ", ctts invalid" : "");
                            androidx.media3.common.util.c0.n("BoxParsers", sb22.toString());
                            length = i14;
                            jArr2 = jArr7;
                            j10 = j16;
                            iArr2 = iArr;
                            j11 = j23;
                            i15 = i13;
                        }
                    }
                }
                long[] jArr8 = jArr;
                j12 = yVarA2.f56297f;
                if (j12 > 0) {
                    long jO22 = r1.o2(j10 * 8, 1000000L, j12, RoundingMode.HALF_DOWN);
                    if (jO22 > 0 && jO22 < 2147483647L) {
                        m0.b bVarB2 = yVarA2.f56298g.b();
                        bVarB2.T((int) jO22);
                        yVarA2 = yVarA2.a(bVarB2.Q());
                    }
                }
                long j24 = yVarA2.f56294c;
                RoundingMode roundingMode = RoundingMode.DOWN;
                long jO23 = r1.o2(j11, 1000000L, j24, roundingMode);
                int[] iArrE = com.google.common.primitives.l.E(arrayList);
                jArr3 = yVarA2.f56300i;
                if (jArr3 != null) {
                    if (!z10) {
                        r1.n2(jArr8, 1000000L, yVarA2.f56294c);
                    }
                    return new b0(yVarA2, jArr2, iArr2, i15, jArr8, iArrCopyOf, iArrE, r29, jO23, length);
                }
                y yVar2 = yVarA2;
                ArrayList arrayList6 = arrayList;
                int[] iArr7 = iArrCopyOf;
                if (z10) {
                    long[] jArr9 = yVar2.f56301j;
                    jArr9.getClass();
                    long[] jArr10 = yVar2.f56300i;
                    if (jArr10.length == i10 && jArr10[0] == 0) {
                        jO2 = r1.o2(j11 - jArr9[0], 1000000L, yVar2.f56294c, roundingMode);
                    } else {
                        long j25 = 0;
                        int i36 = 0;
                        while (true) {
                            long[] jArr11 = yVar2.f56300i;
                            if (i36 >= jArr11.length) {
                                break;
                            }
                            if (jArr9[i36] != -1) {
                                j25 += jArr11[i36];
                            }
                            i36++;
                        }
                        jO2 = r1.o2(j25, 1000000L, yVar2.f56295d, RoundingMode.DOWN);
                    }
                    return new b0(yVar2, jArr2, iArr2, i15, jArr8, iArr7, iArrE, r29, jO2, length);
                }
                if (jArr3.length == 1 && yVar2.f56293b == 1 && jArr8.length >= 2) {
                    long[] jArr12 = yVar2.f56301j;
                    jArr12.getClass();
                    long j26 = jArr12[0];
                    j13 = -1;
                    long jO24 = r1.o2(yVar2.f56300i[0], yVar2.f56294c, yVar2.f56295d, roundingMode) + j26;
                    if (b(jArr8, j11, j26, jO24)) {
                        long jMax = Math.max(0L, j11 - jO24);
                        long jO25 = r1.o2(j26 - jArr8[0], yVar2.f56298g.I, yVar2.f56294c, roundingMode);
                        long jO26 = r1.o2(jMax, yVar2.f56298g.I, yVar2.f56294c, roundingMode);
                        if ((jO25 != 0 || jO26 != 0) && jO25 <= 2147483647L && jO26 <= 2147483647L) {
                            k0Var.f55553a = (int) jO25;
                            k0Var.f55554b = (int) jO26;
                            r1.n2(jArr8, 1000000L, yVar2.f56294c);
                            return new b0(yVar2, jArr2, iArr2, i15, jArr8, iArr7, iArrE, r29, r1.o2(yVar2.f56300i[0], 1000000L, yVar2.f56295d, roundingMode), length);
                        }
                    }
                } else {
                    j13 = -1;
                }
                long[] jArr13 = yVar2.f56300i;
                if (jArr13.length == 1 && jArr13[0] == 0) {
                    long[] jArr14 = yVar2.f56301j;
                    jArr14.getClass();
                    long j27 = jArr14[0];
                    for (int i37 = 0; i37 < jArr8.length; i37++) {
                        jArr8[i37] = r1.o2(jArr8[i37] - j27, 1000000L, yVar2.f56294c, RoundingMode.DOWN);
                    }
                    return new b0(yVar2, jArr2, iArr2, i15, jArr8, iArr7, iArrE, r29, r1.o2(j11 - j27, 1000000L, yVar2.f56294c, RoundingMode.DOWN), length);
                }
                long[] jArr15 = jArr2;
                int[] iArr8 = iArr2;
                int i38 = length;
                boolean z12 = yVar2.f56293b == 1;
                int[] iArr9 = new int[jArr13.length];
                int[] iArr10 = new int[jArr13.length];
                long[] jArr16 = yVar2.f56301j;
                jArr16.getClass();
                int i39 = 0;
                boolean z13 = false;
                int i40 = 0;
                int i41 = 0;
                while (true) {
                    long[] jArr17 = yVar2.f56300i;
                    iArr3 = iArr10;
                    if (i39 >= jArr17.length) {
                        break;
                    }
                    ArrayList arrayList7 = arrayList6;
                    long j28 = jArr16[i39];
                    if (j28 != j13) {
                        long j29 = jArr17[i39];
                        iArr4 = iArr9;
                        jArr4 = jArr16;
                        long jO27 = r1.o2(j29, yVar2.f56294c, yVar2.f56295d, RoundingMode.DOWN) + j28;
                        i17 = i39;
                        iArr4[i17] = r1.n(jArr8, j28, true, true);
                        int iJ = r1.j(jArr8, jO27, z12, false);
                        int i42 = iJ - 1;
                        int i43 = 0;
                        while (true) {
                            i18 = i42;
                            if (iJ >= jArr8.length) {
                                break;
                            }
                            if (jArr8[iJ] < jO27) {
                                i42 = iJ;
                            } else {
                                i43++;
                                if (i43 > yVar2.f56298g.f48330r) {
                                    break;
                                }
                                i42 = i18;
                            }
                            iJ++;
                        }
                        iArr3[i17] = i18 + 1;
                        int i44 = iArr4[i17];
                        while (true) {
                            i19 = iArr4[i17];
                            if (i19 <= 0) {
                                i20 = 1;
                                break;
                            }
                            i20 = 1;
                            if ((iArr7[i19] & 1) != 0) {
                                break;
                            }
                            iArr4[i17] = i19 - 1;
                        }
                        if (i19 == 0 && (iArr7[0] & i20) == 0) {
                            iArr4[i17] = i44;
                            while (true) {
                                int i45 = iArr4[i17];
                                if (i45 >= iArr3[i17] || (iArr7[i45] & i20) != 0) {
                                    break;
                                }
                                iArr4[i17] = i45 + 1;
                                i20 = 1;
                            }
                        }
                        int i46 = iArr3[i17];
                        int i47 = iArr4[i17];
                        int i48 = (i46 - i47) + i40;
                        boolean z14 = i41 != i47;
                        i41 = i46;
                        z13 = z14 | z13;
                        i40 = i48;
                    } else {
                        iArr4 = iArr9;
                        jArr4 = jArr16;
                        i17 = i39;
                    }
                    i39 = i17 + 1;
                    iArr9 = iArr4;
                    iArr10 = iArr3;
                    jArr16 = jArr4;
                    arrayList6 = arrayList7;
                }
                ArrayList arrayList8 = arrayList6;
                int[] iArr11 = iArr9;
                boolean z15 = false;
                boolean z16 = (i40 != i38) | z13;
                long[] jArr18 = z16 ? new long[i40] : jArr15;
                int[] iArr12 = z16 ? new int[i40] : iArr8;
                int i49 = z16 ? 0 : i15;
                int[] iArr13 = z16 ? new int[i40] : iArr7;
                ArrayList arrayList9 = z16 ? new ArrayList() : arrayList8;
                long[] jArr19 = new long[i40];
                int i50 = i49;
                int i51 = 0;
                int i52 = 0;
                long j30 = 0;
                while (i51 < yVar2.f56300i.length) {
                    long j31 = yVar2.f56301j[i51];
                    int i53 = iArr11[i51];
                    int i54 = iArr3[i51];
                    boolean z17 = z16;
                    if (z16) {
                        int i55 = i54 - i53;
                        System.arraycopy(jArr15, i53, jArr18, i52, i55);
                        System.arraycopy(iArr8, i53, iArr12, i52, i55);
                        System.arraycopy(iArr7, i53, iArr13, i52, i55);
                    }
                    int i56 = i50;
                    while (i53 < i54) {
                        int[] iArr14 = iArr12;
                        long[] jArr20 = jArr15;
                        long j32 = yVar2.f56295d;
                        RoundingMode roundingMode2 = RoundingMode.DOWN;
                        long jO28 = r1.o2(j30, 1000000L, j32, roundingMode2);
                        long jO29 = r1.o2(jArr8[i53] - j31, 1000000L, yVar2.f56294c, roundingMode2);
                        if (jO29 < 0) {
                            z15 = true;
                        }
                        jArr19[i52] = jO28 + jO29;
                        if (z17 && iArr14[i52] > i56) {
                            i56 = iArr8[i53];
                        }
                        if (z17 && r29 == 0 && (iArr13[i52] & 1) != 0) {
                            arrayList9.add(Integer.valueOf(i52));
                        }
                        i52++;
                        i53++;
                        jArr15 = jArr20;
                        iArr12 = iArr14;
                    }
                    j30 += yVar2.f56300i[i51];
                    i51++;
                    i50 = i56;
                    iArr12 = iArr12;
                    z16 = z17;
                }
                int[] iArr15 = iArr12;
                long jO210 = r1.o2(j30, 1000000L, yVar2.f56295d, RoundingMode.DOWN);
                if (z15) {
                    m0.b bVarB3 = yVar2.f56298g.b();
                    bVarB3.h0(true);
                    yVarA = yVar2.a(bVarB3.Q());
                } else {
                    yVarA = yVar2;
                }
                return new b0(yVarA, jArr18, iArr15, i50, jArr19, iArr13, com.google.common.primitives.l.E(arrayList9), r29, jO210, jArr18.length);
            }
            iY3 = s0Var4.Y() - 1;
        } else {
            iY2 = 0;
            iY3 = -1;
        }
        i10 = 1;
        int iC2 = jVar.c();
        String str2 = yVarA2.f56298g.f48328p;
        if (iC2 == -1) {
        }
        ArrayList arrayList32 = new ArrayList();
        if (s0Var4 != null) {
        }
        if (i11 == 0) {
        }
        long[] jArr82 = jArr;
        j12 = yVarA2.f56297f;
        if (j12 > 0) {
        }
        long j242 = yVarA2.f56294c;
        RoundingMode roundingMode3 = RoundingMode.DOWN;
        long jO232 = r1.o2(j11, 1000000L, j242, roundingMode3);
        int[] iArrE2 = com.google.common.primitives.l.E(arrayList);
        jArr3 = yVarA2.f56300i;
        if (jArr3 != null) {
        }
    }

    @q0
    private static d C(s0 s0Var, int i10, int i11) throws ParserException {
        s0Var.j0(i10 + 8);
        int iG = s0Var.g();
        while (iG - i10 < i11) {
            s0Var.j0(iG);
            int iB = s0Var.B();
            androidx.media3.extractor.v.a(iB > 0, "childAtomSize must be positive");
            if (s0Var.B() == 1937011305) {
                s0Var.l0(4);
                int iU = s0Var.U();
                return new d(new g((iU & 1) == 1, (iU & 2) == 2, (iU & 8) == 8));
            }
            iG += iB;
        }
        return null;
    }

    private static h D(s0 s0Var, k kVar, @q0 String str, @q0 DrmInitData drmInitData, boolean z10) throws ParserException {
        s0Var.j0(12);
        int iB = s0Var.B();
        h hVar = new h(iB);
        for (int i10 = 0; i10 < iB; i10++) {
            int iG = s0Var.g();
            int iB2 = s0Var.B();
            androidx.media3.extractor.v.a(iB2 > 0, "childAtomSize must be positive");
            int iB3 = s0Var.B();
            if (iB3 == 1635148593 || iB3 == 1635148595 || iB3 == 1701733238 || iB3 == 1831958048 || iB3 == 1836070006 || iB3 == 1752589105 || iB3 == 1751479857 || iB3 == 1987470129 || iB3 == 1987471665 || iB3 == 1932670515 || iB3 == 1211250227 || iB3 == 1748121139 || iB3 == 1987063864 || iB3 == 1987063865 || iB3 == 1635135537 || iB3 == 1685479798 || iB3 == 1685479729 || iB3 == 1685481573 || iB3 == 1685481521 || iB3 == 1634760241 || iB3 == 1684108849) {
                L(s0Var, iB3, iG, iB2, kVar.f56098a, str, kVar.f56101d, drmInitData, hVar, i10);
            } else if (iB3 == 1836069985 || iB3 == 1701733217 || iB3 == 1633889587 || iB3 == 1700998451 || iB3 == 1633889588 || iB3 == 1835823201 || iB3 == 1685353315 || iB3 == 1685353317 || iB3 == 1685353320 || iB3 == 1685353324 || iB3 == 1685353336 || iB3 == 1935764850 || iB3 == 1935767394 || iB3 == 1819304813 || iB3 == 1936684916 || iB3 == 1953984371 || iB3 == 778924082 || iB3 == 778924083 || iB3 == 1835557169 || iB3 == 1835560241 || iB3 == 1634492771 || iB3 == 1634492791 || iB3 == 1970037111 || iB3 == 1332770163 || iB3 == 1716281667 || iB3 == 1767992678 || iB3 == 1768973165 || iB3 == 1718641517) {
                i(s0Var, iB3, iG, iB2, kVar.f56098a, str, z10, drmInitData, hVar, i10);
            } else if (iB3 == 1414810956 || iB3 == 1954034535 || iB3 == 2004251764 || iB3 == 1937010800 || iB3 == 1664495672 || iB3 == 1836070003) {
                h hVar2 = hVar;
                E(s0Var, iB3, iG, iB2, kVar, str, hVar2);
                hVar = hVar2;
            } else if (iB3 == 1835365492) {
                v(s0Var, iB3, iG, kVar.f56098a, hVar);
            } else if (iB3 == 1667329389) {
                m0.b bVar = new m0.b();
                bVar.j0(kVar.f56098a);
                bVar.A0("application/x-camera-motion");
                hVar.f56087b = bVar.Q();
            }
            s0Var.j0(iG + iB2);
        }
        return hVar;
    }

    private static void E(s0 s0Var, int i10, int i11, int i12, k kVar, @q0 String str, h hVar) {
        s0Var.j0(i11 + 16);
        String str2 = "application/ttml+xml";
        k6 k6VarJ = null;
        long j10 = Long.MAX_VALUE;
        if (i10 != 1414810956) {
            if (i10 == 1954034535) {
                int i13 = i12 - 16;
                byte[] bArr = new byte[i13];
                s0Var.w(bArr, 0, i13);
                k6VarJ = k6.J(bArr);
                str2 = "application/x-quicktime-tx3g";
            } else if (i10 == 2004251764) {
                str2 = "application/x-mp4-vtt";
            } else if (i10 == 1937010800) {
                j10 = 0;
            } else if (i10 == 1664495672) {
                hVar.f56089d = 1;
                str2 = "application/x-mp4-cea-608";
            } else {
                if (i10 != 1836070003) {
                    throw new IllegalStateException();
                }
                int iG = s0Var.g();
                s0Var.l0(4);
                if (s0Var.B() == 1702061171) {
                    c cVarN = n(s0Var, iG);
                    if (cVarN.f56075b == null || cVarN.f56075b.length != 64) {
                        return;
                    }
                    k6VarJ = k6.J(d(cVarN.f56075b, kVar.f56102e, kVar.f56103f).getBytes(StandardCharsets.UTF_8));
                    str2 = "application/vobsub";
                } else {
                    str2 = null;
                }
            }
        }
        if (str2 != null) {
            m0.b bVar = new m0.b();
            bVar.j0(kVar.f56098a);
            bVar.A0(str2);
            bVar.o0(str);
            bVar.E0(j10);
            bVar.l0(k6VarJ);
            hVar.f56087b = bVar.Q();
        }
    }

    private static k F(s0 s0Var) {
        long j10;
        s0Var.j0(8);
        int iQ = q(s0Var.B());
        s0Var.l0(iQ == 0 ? 8 : 16);
        int iB = s0Var.B();
        s0Var.l0(4);
        int iG = s0Var.g();
        int i10 = iQ == 0 ? 4 : 8;
        int i11 = 0;
        while (true) {
            j10 = -9223372036854775807L;
            if (i11 >= i10) {
                s0Var.l0(i10);
                break;
            }
            if (s0Var.f()[iG + i11] != -1) {
                long jW = iQ == 0 ? s0Var.W() : s0Var.b0();
                if (jW != 0) {
                    j10 = jW;
                }
            } else {
                i11++;
            }
        }
        s0Var.l0(10);
        int i12 = 0;
        long j11 = j10;
        int iC0 = s0Var.c0();
        s0Var.l0(4);
        int iB2 = s0Var.B();
        int iB3 = s0Var.B();
        s0Var.l0(4);
        int iB4 = s0Var.B();
        int iB5 = s0Var.B();
        if (iB2 == 0 && iB3 == 65536 && ((iB4 == -65536 || iB4 == 65536) && iB5 == 0)) {
            i12 = 90;
        } else if (iB2 == 0 && iB3 == -65536 && ((iB4 == 65536 || iB4 == -65536) && iB5 == 0)) {
            i12 = 270;
        } else if ((iB2 == -65536 || iB2 == 65536) && iB3 == 0 && iB4 == 0 && iB5 == -65536) {
            i12 = org.objectweb.asm.w.f117711o3;
        }
        int i13 = i12;
        s0Var.l0(16);
        short sQ = s0Var.Q();
        s0Var.l0(2);
        return new k(iB, j11, iC0, i13, sQ, s0Var.Q());
    }

    @q0
    public static y G(d.b bVar, d.c cVar, long j10, @q0 DrmInitData drmInitData, boolean z10, boolean z11) throws ParserException {
        long[] jArr;
        long[] jArr2;
        m0 m0VarQ;
        d.b bVarD;
        Pair<long[], long[]> pairM;
        d.b bVarD2 = bVar.d(1835297121);
        bVarD2.getClass();
        d.c cVarE = bVarD2.e(1751411826);
        cVarE.getClass();
        int iF = f(r(cVarE.f49595b2));
        if (iF == -1) {
            return null;
        }
        d.c cVarE2 = bVar.e(1953196132);
        cVarE2.getClass();
        k kVarF = F(cVarE2.f49595b2);
        long j11 = j10 == -9223372036854775807L ? kVarF.f56099b : j10;
        long j12 = w(cVar.f49595b2).f49603c;
        long jO2 = j11 != -9223372036854775807L ? r1.o2(j11, 1000000L, j12, RoundingMode.DOWN) : -9223372036854775807L;
        d.b bVarD3 = bVarD2.d(1835626086);
        bVarD3.getClass();
        d.b bVarD4 = bVarD3.d(1937007212);
        bVarD4.getClass();
        d.c cVarE3 = bVarD2.e(1835296868);
        cVarE3.getClass();
        e eVarT = t(cVarE3.f49595b2);
        d.c cVarE4 = bVarD4.e(1937011556);
        if (cVarE4 == null) {
            androidx.media3.common.util.c0.n("BoxParsers", "Ignoring track where sample table (stbl) box is missing a sample description (stsd).");
            return null;
        }
        h hVarD = D(cVarE4.f49595b2, kVarF, eVarT.f56081c, drmInitData, z11);
        if (z10 || (bVarD = bVar.d(1701082227)) == null || (pairM = m(bVarD)) == null) {
            jArr = null;
            jArr2 = null;
        } else {
            long[] jArr3 = (long[]) pairM.first;
            jArr2 = (long[]) pairM.second;
            jArr = jArr3;
        }
        if (hVarD.f56087b == null) {
            return null;
        }
        if (kVarF.f56100c != 0) {
            androidx.media3.container.c cVar2 = new androidx.media3.container.c(kVarF.f56100c);
            m0.b bVarB = hVarD.f56087b.b();
            g1 g1Var = hVarD.f56087b.f48324l;
            bVarB.s0(g1Var != null ? g1Var.a(cVar2) : new g1(cVar2));
            m0VarQ = bVarB.Q();
        } else {
            m0VarQ = hVarD.f56087b;
        }
        return new y(kVarF.f56098a, iF, eVarT.f56079a, j12, jO2, eVarT.f56080b, m0VarQ, hVarD.f56089d, hVarD.f56086a, hVarD.f56088c, jArr, jArr2);
    }

    public static List<b0> H(d.b bVar, k0 k0Var, long j10, @q0 DrmInitData drmInitData, boolean z10, boolean z11, com.google.common.base.t<y, y> tVar, boolean z12) throws ParserException {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < bVar.f49594d2.size(); i10++) {
            d.b bVar2 = (d.b) bVar.f49594d2.get(i10);
            if (bVar2.f49591a == 1953653099) {
                d.c cVarE = bVar.e(1836476516);
                cVarE.getClass();
                y yVarApply = tVar.apply(G(bVar2, cVarE, j10, drmInitData, z10, z11));
                if (yVarApply != null) {
                    d.b bVarD = bVar2.d(1835297121);
                    bVarD.getClass();
                    d.b bVarD2 = bVarD.d(1835626086);
                    bVarD2.getClass();
                    d.b bVarD3 = bVarD2.d(1937007212);
                    bVarD3.getClass();
                    arrayList.add(B(yVarApply, bVarD3, k0Var, z12));
                }
            }
        }
        return arrayList;
    }

    public static g1 I(d.c cVar) {
        s0 s0Var = cVar.f49595b2;
        s0Var.j0(8);
        g1 g1Var = new g1(new g1.a[0]);
        while (s0Var.a() >= 8) {
            int iG = s0Var.g();
            int iB = s0Var.B();
            int iB2 = s0Var.B();
            if (iB2 == f56049d) {
                s0Var.j0(iG);
                g1Var = g1Var.b(J(s0Var, iG + iB));
            } else if (iB2 == 1936553057) {
                s0Var.j0(iG);
                g1Var = g1Var.b(w.b(s0Var, iG + iB));
            } else if (iB2 == -1451722374) {
                g1Var = g1Var.b(M(s0Var));
            }
            s0Var.j0(iG + iB);
        }
        return g1Var;
    }

    @q0
    private static g1 J(s0 s0Var, int i10) {
        s0Var.l0(8);
        g(s0Var);
        while (s0Var.g() < i10) {
            int iG = s0Var.g();
            int iB = s0Var.B();
            if (s0Var.B() == 1768715124) {
                s0Var.j0(iG);
                return s(s0Var, iG + iB);
            }
            s0Var.j0(iG + iB);
        }
        return null;
    }

    @q0
    static l K(s0 s0Var, int i10, int i11) throws ParserException {
        s0Var.j0(i10 + 8);
        int iG = s0Var.g();
        d dVarC = null;
        while (iG - i10 < i11) {
            s0Var.j0(iG);
            int iB = s0Var.B();
            androidx.media3.extractor.v.a(iB > 0, "childAtomSize must be positive");
            if (s0Var.B() == 1702454643) {
                dVarC = C(s0Var, iG, iB);
            }
            iG += iB;
        }
        if (dVarC == null) {
            return null;
        }
        return new l(dVarC);
    }

    /* JADX WARN: Removed duplicated region for block: B:217:0x0530  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void L(s0 s0Var, int i10, int i11, int i12, int i13, @q0 String str, int i14, @q0 DrmInitData drmInitData, h hVar, int i15) throws ParserException {
        DrmInitData drmInitData2;
        int i16;
        int i17;
        List list;
        int i18;
        int i19;
        int i20;
        int i21;
        byte[] bArr;
        String str2;
        androidx.media3.container.a aVar;
        String str3;
        String str4;
        int i22;
        String str5;
        int i23;
        int iP;
        DrmInitData drmInitData3;
        int i24;
        String str6;
        int i25;
        int i26;
        List list2;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32 = i11;
        int i33 = i12;
        DrmInitData drmInitDataG = drmInitData;
        h hVar2 = hVar;
        s0Var.j0(i32 + 16);
        s0Var.l0(16);
        int iC0 = s0Var.c0();
        int iC02 = s0Var.c0();
        s0Var.l0(50);
        int iG = s0Var.g();
        int iIntValue = i10;
        if (iIntValue == 1701733238) {
            Pair<Integer, z> pairZ = z(s0Var, i32, i33);
            if (pairZ != null) {
                iIntValue = ((Integer) pairZ.first).intValue();
                drmInitDataG = drmInitDataG == null ? null : drmInitDataG.g(((z) pairZ.second).f56306b);
                hVar2.f56086a[i15] = (z) pairZ.second;
            }
            s0Var.j0(iG);
        }
        String str7 = "video/3gpp";
        String str8 = iIntValue == 1831958048 ? "video/mpeg" : iIntValue == 1211250227 ? "video/3gpp" : null;
        int i34 = 8;
        int i35 = 8;
        float fX = 1.0f;
        List listJ = null;
        ByteBuffer byteBufferA = null;
        androidx.media3.container.a aVarA = null;
        String strF = null;
        byte[] bArrY = null;
        int i36 = -1;
        int i37 = -1;
        int i38 = -1;
        int i39 = -1;
        int i40 = -1;
        int iO = -1;
        int i41 = -1;
        int i42 = -1;
        a aVarK = null;
        c cVarN = null;
        h.k kVar = null;
        boolean z10 = false;
        while (true) {
            if (iG - i32 >= i33) {
                drmInitData2 = drmInitDataG;
                i16 = i35;
                i17 = i34;
                list = listJ;
                i18 = i36;
                i19 = iO;
                i20 = i41;
                i21 = i42;
                bArr = null;
                str2 = str8;
                aVar = aVarA;
                break;
            }
            s0Var.j0(iG);
            int iG2 = s0Var.g();
            int iB = s0Var.B();
            if (iB == 0 && s0Var.g() - i11 == i33) {
                drmInitData2 = drmInitDataG;
                i16 = i35;
                i17 = i34;
                list = listJ;
                aVar = aVarA;
                i18 = i36;
                i19 = iO;
                i20 = i41;
                i21 = i42;
                bArr = null;
                str2 = str8;
                break;
            }
            androidx.media3.extractor.v.a(iB > 0, "childAtomSize must be positive");
            int iB2 = s0Var.B();
            if (iB2 == 1635148611) {
                androidx.media3.extractor.v.a(str8 == null, null);
                s0Var.j0(iG2 + 8);
                androidx.media3.extractor.d dVarB = androidx.media3.extractor.d.b(s0Var);
                listJ = dVarB.f55287a;
                hVar2.f56088c = dVarB.f55288b;
                if (!z10) {
                    fX = dVarB.f55297k;
                }
                String str9 = dVarB.f55298l;
                int i43 = dVarB.f55296j;
                strF = str9;
                drmInitData3 = drmInitDataG;
                i22 = iG;
                iO = dVarB.f55293g;
                i25 = iIntValue;
                str5 = str7;
                i23 = dVarB.f55294h;
                iP = dVarB.f55295i;
                str6 = "video/avc";
                i34 = dVarB.f55291e;
                i37 = i43;
                i35 = dVarB.f55292f;
            } else {
                i22 = iG;
                if (iB2 == 1752589123) {
                    androidx.media3.extractor.v.a(str8 == null, null);
                    s0Var.j0(iG2 + 8);
                    l0 l0VarA = l0.a(s0Var);
                    listJ = l0VarA.f55555a;
                    hVar2.f56088c = l0VarA.f55556b;
                    if (!z10) {
                        fX = l0VarA.f55568n;
                    }
                    int i44 = l0VarA.f55569o;
                    int i45 = l0VarA.f55557c;
                    String str10 = l0VarA.f55570p;
                    int i46 = l0VarA.f55567m;
                    if (i46 != -1) {
                        i36 = i46;
                    }
                    int i47 = l0VarA.f55560f;
                    int i48 = l0VarA.f55561g;
                    int i49 = l0VarA.f55564j;
                    int i50 = l0VarA.f55565k;
                    int i51 = l0VarA.f55566l;
                    int i52 = l0VarA.f55562h;
                    int i53 = l0VarA.f55563i;
                    kVar = l0VarA.f55571q;
                    drmInitData3 = drmInitDataG;
                    str6 = "video/hevc";
                    i25 = iIntValue;
                    str5 = str7;
                    iO = i49;
                    i23 = i50;
                    iP = i51;
                    i38 = i45;
                    i39 = i47;
                    i37 = i44;
                    i34 = i52;
                    i35 = i53;
                    strF = str10;
                    i40 = i48;
                } else {
                    str5 = str7;
                    if (iB2 == 1818785347) {
                        androidx.media3.extractor.v.a("video/hevc".equals(str8), "lhvC must follow hvcC atom");
                        h.k kVar2 = kVar;
                        androidx.media3.extractor.v.a(kVar2 != null && kVar2.f49681b.size() >= 2, "must have at least two layers");
                        s0Var.j0(iG2 + 8);
                        kVar2.getClass();
                        l0 l0VarC = l0.c(s0Var, kVar2);
                        androidx.media3.extractor.v.a(hVar2.f56088c == l0VarC.f55556b, "nalUnitLengthFieldLength must be same for both hvcC and lhvC atoms");
                        int i54 = l0VarC.f55564j;
                        int i55 = iO;
                        if (i54 != -1) {
                            androidx.media3.extractor.v.a(i55 == i54, "colorSpace must be the same for both views");
                        }
                        int i56 = l0VarC.f55565k;
                        int i57 = i41;
                        if (i56 != -1) {
                            androidx.media3.extractor.v.a(i57 == i56, "colorRange must be the same for both views");
                        }
                        int i58 = l0VarC.f55566l;
                        if (i58 != -1) {
                            i31 = i42;
                            i30 = i55;
                            androidx.media3.extractor.v.a(i31 == i58, "colorTransfer must be the same for both views");
                        } else {
                            i30 = i55;
                            i31 = i42;
                        }
                        androidx.media3.extractor.v.a(i34 == l0VarC.f55562h, "bitdepthLuma must be the same for both views");
                        androidx.media3.extractor.v.a(i35 == l0VarC.f55563i, "bitdepthChroma must be the same for both views");
                        if (listJ != null) {
                            k6.a aVarS = k6.s();
                            aVarS.l(listJ);
                            aVarS.l(l0VarC.f55555a);
                            listJ = aVarS.e();
                        } else {
                            androidx.media3.extractor.v.a(false, "initializationData must be already set from hvcC atom");
                        }
                        kVar = kVar2;
                        drmInitData3 = drmInitDataG;
                        str6 = "video/mv-hevc";
                        i25 = iIntValue;
                        i23 = i57;
                        iP = i31;
                        iO = i30;
                        strF = l0VarC.f55570p;
                    } else {
                        int i59 = iO;
                        i23 = i41;
                        iP = i42;
                        h.k kVar3 = kVar;
                        if (iB2 == 1987470147) {
                            androidx.media3.extractor.v.a(str8 == null, null);
                            s0Var.j0(iG2 + 8);
                            e1 e1VarA = e1.a(s0Var);
                            listJ = e1VarA.f55347a;
                            hVar2.f56088c = e1VarA.f55348b;
                            String str11 = e1VarA.f55349c;
                            i34 = e1VarA.f55350d;
                            kVar = kVar3;
                            drmInitData3 = drmInitDataG;
                            strF = str11;
                            iO = i59;
                            str6 = "video/vvc";
                            i25 = iIntValue;
                            i37 = 16;
                            i35 = i34;
                        } else if (iB2 == 1986361461) {
                            l lVarK = K(s0Var, iG2, iB);
                            if (lVarK == null || lVarK.f56104a == null) {
                                i29 = i36;
                                i36 = i29;
                                kVar = kVar3;
                                drmInitData3 = drmInitDataG;
                                iO = i59;
                                str6 = str8;
                                i25 = iIntValue;
                            } else if (kVar3 == null || kVar3.f49681b.size() < 2) {
                                i29 = i36;
                                if (i29 == -1) {
                                    i36 = lVarK.f56104a.f56078a.f56084c ? 5 : 4;
                                } else {
                                    i36 = i29;
                                }
                                kVar = kVar3;
                                drmInitData3 = drmInitDataG;
                                iO = i59;
                                str6 = str8;
                                i25 = iIntValue;
                            } else {
                                androidx.media3.extractor.v.a(lVarK.b(), "both eye views must be marked as available");
                                androidx.media3.extractor.v.a(!lVarK.f56104a.f56078a.f56084c, "for MV-HEVC, eye_views_reversed must be set to false");
                                i29 = i36;
                                i36 = i29;
                                kVar = kVar3;
                                drmInitData3 = drmInitDataG;
                                iO = i59;
                                str6 = str8;
                                i25 = iIntValue;
                            }
                        } else {
                            int i60 = i36;
                            if (iB2 == 1685480259 || iB2 == 1685485123 || iB2 == 1685485379) {
                                drmInitData3 = drmInitDataG;
                                i24 = i35;
                                str6 = str8;
                                i25 = iIntValue;
                                i26 = i34;
                                list2 = listJ;
                                i27 = iP;
                                aVarA = androidx.media3.container.a.a(s0Var);
                            } else {
                                if (iB2 == 1987076931) {
                                    androidx.media3.extractor.v.a(str8 == null, null);
                                    String str12 = iIntValue == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                                    s0Var.j0(iG2 + 12);
                                    byte bU = (byte) s0Var.U();
                                    byte bU2 = (byte) s0Var.U();
                                    int iU = s0Var.U();
                                    i34 = iU >> 4;
                                    byte b10 = (byte) ((iU >> 1) & 7);
                                    if (str12.equals("video/x-vnd.on2.vp9")) {
                                        listJ = androidx.media3.common.util.m.o(bU, bU2, (byte) i34, b10);
                                    }
                                    boolean z11 = (iU & 1) != 0;
                                    int iU2 = s0Var.U();
                                    int iU3 = s0Var.U();
                                    drmInitData3 = drmInitDataG;
                                    iO = androidx.media3.common.a0.o(iU2);
                                    i35 = i34;
                                    kVar = kVar3;
                                    i23 = z11 ? 1 : 2;
                                    iP = androidx.media3.common.a0.p(iU3);
                                    str6 = str12;
                                    i25 = iIntValue;
                                } else if (iB2 == 1635135811) {
                                    int i61 = iB - 8;
                                    byte[] bArr2 = new byte[i61];
                                    s0Var.w(bArr2, 0, i61);
                                    listJ = k6.J(bArr2);
                                    s0Var.j0(iG2 + 8);
                                    androidx.media3.common.a0 a0VarJ = j(s0Var);
                                    int i62 = a0VarJ.f47590e;
                                    i35 = a0VarJ.f47591f;
                                    int i63 = a0VarJ.f47586a;
                                    int i64 = a0VarJ.f47587b;
                                    iP = a0VarJ.f47588c;
                                    drmInitData3 = drmInitDataG;
                                    iO = i63;
                                    i23 = i64;
                                    i25 = iIntValue;
                                    str6 = "video/av01";
                                    kVar = kVar3;
                                    i34 = i62;
                                    i36 = i60;
                                } else if (iB2 == 1668050025) {
                                    if (byteBufferA == null) {
                                        byteBufferA = a();
                                    }
                                    ByteBuffer byteBuffer = byteBufferA;
                                    byteBuffer.position(21);
                                    byteBuffer.putShort(s0Var.Q());
                                    byteBuffer.putShort(s0Var.Q());
                                    byteBufferA = byteBuffer;
                                    drmInitData3 = drmInitDataG;
                                    iO = i59;
                                    str6 = str8;
                                    i25 = iIntValue;
                                    kVar = kVar3;
                                } else {
                                    if (iB2 == 1835295606) {
                                        if (byteBufferA == null) {
                                            byteBufferA = a();
                                        }
                                        ByteBuffer byteBuffer2 = byteBufferA;
                                        short sQ = s0Var.Q();
                                        short sQ2 = s0Var.Q();
                                        str6 = str8;
                                        short sQ3 = s0Var.Q();
                                        i25 = iIntValue;
                                        short sQ4 = s0Var.Q();
                                        short sQ5 = s0Var.Q();
                                        int i65 = i35;
                                        short sQ6 = s0Var.Q();
                                        int i66 = i34;
                                        short sQ7 = s0Var.Q();
                                        drmInitData3 = drmInitDataG;
                                        short sQ8 = s0Var.Q();
                                        long jW = s0Var.W();
                                        long jW2 = s0Var.W();
                                        byteBuffer2.position(1);
                                        byteBuffer2.putShort(sQ5);
                                        byteBuffer2.putShort(sQ6);
                                        byteBuffer2.putShort(sQ);
                                        byteBuffer2.putShort(sQ2);
                                        byteBuffer2.putShort(sQ3);
                                        byteBuffer2.putShort(sQ4);
                                        byteBuffer2.putShort(sQ7);
                                        byteBuffer2.putShort(sQ8);
                                        byteBuffer2.putShort((short) (jW / 10000));
                                        byteBuffer2.putShort((short) (jW2 / 10000));
                                        byteBufferA = byteBuffer2;
                                        iO = i59;
                                        i35 = i65;
                                        i34 = i66;
                                        listJ = listJ;
                                    } else {
                                        drmInitData3 = drmInitDataG;
                                        i24 = i35;
                                        str6 = str8;
                                        i25 = iIntValue;
                                        i26 = i34;
                                        list2 = listJ;
                                        if (iB2 == 1681012275) {
                                            androidx.media3.extractor.v.a(str6 == null, null);
                                            iO = i59;
                                            i35 = i24;
                                            str6 = str5;
                                        } else if (iB2 == 1702061171) {
                                            androidx.media3.extractor.v.a(str6 == null, null);
                                            cVarN = n(s0Var, iG2);
                                            String str13 = cVarN.f56074a;
                                            byte[] bArr3 = cVarN.f56075b;
                                            listJ = bArr3 != null ? k6.J(bArr3) : list2;
                                            str6 = str13;
                                            iO = i59;
                                            i35 = i24;
                                            i34 = i26;
                                        } else {
                                            if (iB2 == 1651798644) {
                                                aVarK = k(s0Var, iG2);
                                            } else if (iB2 == 1885434736) {
                                                fX = x(s0Var, iG2);
                                                iO = i59;
                                                i35 = i24;
                                                i34 = i26;
                                                listJ = list2;
                                                z10 = true;
                                                kVar = kVar3;
                                            } else if (iB2 == 1937126244) {
                                                bArrY = y(s0Var, iG2, iB);
                                            } else if (iB2 == 1936995172) {
                                                int iU4 = s0Var.U();
                                                s0Var.l0(3);
                                                if (iU4 != 0) {
                                                    i28 = i60;
                                                    i35 = i24;
                                                    i34 = i26;
                                                    listJ = list2;
                                                    kVar = kVar3;
                                                    i36 = i28;
                                                    iO = i59;
                                                } else {
                                                    int iU5 = s0Var.U();
                                                    if (iU5 == 0) {
                                                        i28 = 0;
                                                    } else if (iU5 == 1) {
                                                        i28 = 1;
                                                    } else if (iU5 == 2) {
                                                        i28 = 2;
                                                    } else if (iU5 == 3) {
                                                        i28 = 3;
                                                    }
                                                    i35 = i24;
                                                    i34 = i26;
                                                    listJ = list2;
                                                    kVar = kVar3;
                                                    i36 = i28;
                                                    iO = i59;
                                                }
                                            } else {
                                                if (iB2 == 1634760259) {
                                                    int i67 = iB - 12;
                                                    byte[] bArr4 = new byte[i67];
                                                    s0Var.j0(iG2 + 12);
                                                    s0Var.w(bArr4, 0, i67);
                                                    strF = androidx.media3.common.util.m.f(bArr4);
                                                    listJ = k6.J(bArr4);
                                                    androidx.media3.common.a0 a0VarH = h(new s0(bArr4));
                                                    int i68 = a0VarH.f47590e;
                                                    int i69 = a0VarH.f47591f;
                                                    int i70 = a0VarH.f47586a;
                                                    int i71 = a0VarH.f47587b;
                                                    iP = a0VarH.f47588c;
                                                    i34 = i68;
                                                    iO = i70;
                                                    i23 = i71;
                                                    str6 = "video/apv";
                                                    kVar = kVar3;
                                                    i35 = i69;
                                                } else if (iB2 == 1668246642) {
                                                    i27 = iP;
                                                    if (i59 == -1 && i27 == -1) {
                                                        int iB3 = s0Var.B();
                                                        if (iB3 == f56051f || iB3 == f56050e) {
                                                            int iC03 = s0Var.c0();
                                                            int iC04 = s0Var.c0();
                                                            s0Var.l0(2);
                                                            boolean z12 = iB == 19 && (s0Var.U() & 128) != 0;
                                                            iO = androidx.media3.common.a0.o(iC03);
                                                            int i72 = z12 ? 1 : 2;
                                                            iP = androidx.media3.common.a0.p(iC04);
                                                            i23 = i72;
                                                            i35 = i24;
                                                            i34 = i26;
                                                            listJ = list2;
                                                            kVar = kVar3;
                                                        } else {
                                                            androidx.media3.common.util.c0.n("BoxParsers", "Unsupported color type: " + androidx.media3.container.d.a(iB3));
                                                        }
                                                    }
                                                } else {
                                                    i27 = iP;
                                                }
                                            }
                                            iO = i59;
                                            i35 = i24;
                                        }
                                        i34 = i26;
                                        listJ = list2;
                                    }
                                    kVar = kVar3;
                                }
                                i36 = i60;
                            }
                            iP = i27;
                            iO = i59;
                            i35 = i24;
                            i34 = i26;
                            listJ = list2;
                            kVar = kVar3;
                            i36 = i60;
                        }
                    }
                }
            }
            iG = i22 + iB;
            i32 = i11;
            i33 = i12;
            hVar2 = hVar;
            str8 = str6;
            iIntValue = i25;
            str7 = str5;
            i41 = i23;
            i42 = iP;
            drmInitDataG = drmInitData3;
        }
        if (aVar != null) {
            str3 = aVar.f49493c;
            str4 = "video/dolby-vision";
        } else {
            str3 = strF;
            str4 = str2;
        }
        if (str4 == null) {
            return;
        }
        m0.b bVar = new m0.b();
        bVar.j0(i13);
        bVar.A0(str4);
        bVar.V(str3);
        bVar.H0(iC0);
        bVar.i0(iC02);
        bVar.c0(i39);
        bVar.b0(i40);
        bVar.v0(fX);
        bVar.z0(i14);
        bVar.x0(bArrY);
        bVar.D0(i18);
        bVar.l0(list);
        bVar.q0(i37);
        bVar.r0(i38);
        bVar.d0(drmInitData2);
        bVar.o0(str);
        a0.b bVar2 = new a0.b();
        bVar2.d(i19);
        bVar2.c(i20);
        bVar2.e(i21);
        bVar2.f(byteBufferA != null ? byteBufferA.array() : bArr);
        bVar2.g(i17);
        bVar2.b(i16);
        bVar.W(bVar2.a());
        if (aVarK != null) {
            bVar.T(com.google.common.primitives.l.A(aVarK.f56063a));
            bVar.u0(com.google.common.primitives.l.A(aVarK.f56064b));
        } else if (cVarN != null) {
            bVar.T(com.google.common.primitives.l.A(cVarN.f56076c));
            bVar.u0(com.google.common.primitives.l.A(cVarN.f56077d));
        }
        hVar.f56087b = bVar.Q();
    }

    @q0
    private static g1 M(s0 s0Var) {
        short sQ = s0Var.Q();
        s0Var.l0(2);
        String strS = s0Var.S(sQ, StandardCharsets.UTF_8);
        int iMax = Math.max(strS.lastIndexOf(43), strS.lastIndexOf(45));
        try {
            return new g1(new androidx.media3.container.e(Float.parseFloat(strS.substring(0, iMax)), Float.parseFloat(strS.substring(iMax, strS.length() - 1))));
        } catch (IndexOutOfBoundsException | NumberFormatException unused) {
            return null;
        }
    }

    private static int N(int i10) {
        int i11 = (i10 >> 16) & 255;
        int i12 = ((i10 >> 8) & 255) + z0.f65976n;
        int iA = androidx.datastore.preferences.protobuf.r.a(i12, 14075, 10000, i11);
        int i13 = (i10 & 255) + z0.f65976n;
        int i14 = (i11 - ((i13 * 3455) / 10000)) - ((i12 * 7169) / 10000);
        int iA2 = androidx.datastore.preferences.protobuf.r.a(i13, 17790, 10000, i11);
        return r1.x(iA2, 0, 255) | (r1.x(iA, 0, 255) << 16) | (r1.x(i14, 0, 255) << 8);
    }

    private static ByteBuffer a() {
        return ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
    }

    private static boolean b(long[] jArr, long j10, long j11, long j12) {
        int length = jArr.length - 1;
        return jArr[0] <= j11 && j11 < jArr[r1.x(4, 0, length)] && jArr[r1.x(jArr.length - 4, 0, length)] < j12 && j12 <= j10 + 2;
    }

    private static int c(s0 s0Var, int i10, int i11, int i12) throws ParserException {
        int iG = s0Var.g();
        androidx.media3.extractor.v.a(iG >= i11, null);
        while (iG - i11 < i12) {
            s0Var.j0(iG);
            int iB = s0Var.B();
            androidx.media3.extractor.v.a(iB > 0, "childAtomSize must be positive");
            if (s0Var.B() == i10) {
                return iG;
            }
            iG += iB;
        }
        return -1;
    }

    private static String d(byte[] bArr, int i10, int i11) {
        j0.g0(bArr.length == 64);
        ArrayList arrayList = new ArrayList(16);
        for (int i12 = 0; i12 < bArr.length - 3; i12 += 4) {
            arrayList.add(String.format("%06x", Integer.valueOf(N(com.google.common.primitives.l.l(bArr[i12], bArr[i12 + 1], bArr[i12 + 2], bArr[i12 + 3])))));
        }
        StringBuilder sbA = i1.a("size: ", i10, "x", i11, "\npalette: ");
        sbA.append(com.google.common.base.a0.p(", ").m(arrayList.iterator()));
        sbA.append("\n");
        return sbA.toString();
    }

    @q0
    private static String e(int i10) {
        char[] cArr = {(char) (((i10 >> 10) & 31) + 96), (char) (((i10 >> 5) & 31) + 96), (char) ((i10 & 31) + 96)};
        for (int i11 = 0; i11 < 3; i11++) {
            char c10 = cArr[i11];
            if (c10 < 'a' || c10 > 'z') {
                return null;
            }
        }
        return new String(cArr);
    }

    private static int f(int i10) {
        if (i10 == f56053h) {
            return 1;
        }
        if (i10 == f56057l) {
            return 2;
        }
        if (i10 == f56056k || i10 == f56052g || i10 == f56054i || i10 == f56047b || i10 == f56055j) {
            return 3;
        }
        return i10 == f56049d ? 5 : -1;
    }

    public static void g(s0 s0Var) {
        int iG = s0Var.g();
        s0Var.l0(4);
        if (s0Var.B() != 1751411826) {
            iG += 4;
        }
        s0Var.j0(iG);
    }

    private static androidx.media3.common.a0 h(s0 s0Var) {
        a0.b bVar = new a0.b();
        byte[] bArrF = s0Var.f();
        r0 r0Var = new r0(bArrF, bArrF.length);
        r0Var.q(s0Var.g() * 8);
        r0Var.t(1);
        int iH = r0Var.h(8);
        for (int i10 = 0; i10 < iH; i10++) {
            r0Var.t(1);
            int iH2 = r0Var.h(8);
            for (int i11 = 0; i11 < iH2; i11++) {
                r0Var.s(6);
                boolean zG = r0Var.g();
                r0Var.r();
                r0Var.t(11);
                r0Var.s(4);
                int iH3 = r0Var.h(4) + 8;
                bVar.g(iH3);
                bVar.b(iH3);
                r0Var.t(1);
                if (zG) {
                    int iH4 = r0Var.h(8);
                    int iH5 = r0Var.h(8);
                    r0Var.t(1);
                    boolean zG2 = r0Var.g();
                    bVar.d(androidx.media3.common.a0.o(iH4));
                    bVar.c(zG2 ? 1 : 2);
                    bVar.e(androidx.media3.common.a0.p(iH5));
                }
            }
        }
        return bVar.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x03aa A[PHI: r2 r8 r9 r11 r16 r23
      0x03aa: PHI (r2v13 java.util.List) = (r2v2 java.util.List), (r2v2 java.util.List), (r2v12 java.util.List), (r2v2 java.util.List), (r2v22 java.util.List) binds: [B:241:0x0453, B:243:0x0461, B:246:0x046b, B:234:0x041d, B:207:0x037a] A[DONT_GENERATE, DONT_INLINE]
      0x03aa: PHI (r8v11 int) = (r8v8 int), (r8v8 int), (r8v8 int), (r8v8 int), (r8v15 int) binds: [B:241:0x0453, B:243:0x0461, B:246:0x046b, B:234:0x041d, B:207:0x037a] A[DONT_GENERATE, DONT_INLINE]
      0x03aa: PHI (r9v8 int) = (r9v5 int), (r9v5 int), (r9v5 int), (r9v5 int), (r9v10 int) binds: [B:241:0x0453, B:243:0x0461, B:246:0x046b, B:234:0x041d, B:207:0x037a] A[DONT_GENERATE, DONT_INLINE]
      0x03aa: PHI (r11v11 java.lang.String) = 
      (r11v9 java.lang.String)
      (r11v10 java.lang.String)
      (r11v10 java.lang.String)
      (r11v12 java.lang.String)
      (r11v9 java.lang.String)
     binds: [B:241:0x0453, B:243:0x0461, B:246:0x046b, B:234:0x041d, B:207:0x037a] A[DONT_GENERATE, DONT_INLINE]
      0x03aa: PHI (r16v3 androidx.media3.extractor.mp4.b$c) = 
      (r16v1 androidx.media3.extractor.mp4.b$c)
      (r16v2 androidx.media3.extractor.mp4.b$c)
      (r16v2 androidx.media3.extractor.mp4.b$c)
      (r16v1 androidx.media3.extractor.mp4.b$c)
      (r16v1 androidx.media3.extractor.mp4.b$c)
     binds: [B:241:0x0453, B:243:0x0461, B:246:0x046b, B:234:0x041d, B:207:0x037a] A[DONT_GENERATE, DONT_INLINE]
      0x03aa: PHI (r23v2 int) = (r23v1 int), (r23v1 int), (r23v1 int), (r23v3 int), (r23v4 int) binds: [B:241:0x0453, B:243:0x0461, B:246:0x046b, B:234:0x041d, B:207:0x037a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x015a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void i(s0 s0Var, int i10, int i11, int i12, int i13, @q0 String str, boolean z10, @q0 DrmInitData drmInitData, h hVar, int i14) throws ParserException {
        int iC0;
        int iC02;
        int iV;
        int iB;
        int i15;
        int i16;
        String str2;
        int i17;
        String str3;
        String str4;
        String str5;
        String str6;
        int iI0;
        int i18;
        int iIntValue = i10;
        int i19 = i12;
        DrmInitData drmInitDataG = drmInitData;
        s0Var.j0(i11 + 16);
        if (z10) {
            iC0 = s0Var.c0();
            s0Var.l0(6);
        } else {
            s0Var.l0(8);
            iC0 = 0;
        }
        if (iC0 == 0 || iC0 == 1) {
            iC02 = s0Var.c0();
            s0Var.l0(6);
            iV = s0Var.V();
            s0Var.j0(s0Var.g() - 4);
            iB = s0Var.B();
            i15 = 2;
            if (iC0 == 1) {
                s0Var.l0(16);
            }
            i16 = -1;
        } else {
            if (iC0 != 2) {
                return;
            }
            s0Var.l0(16);
            iV = (int) Math.round(s0Var.z());
            int iY = s0Var.Y();
            s0Var.l0(4);
            int iY2 = s0Var.Y();
            int iY3 = s0Var.Y();
            boolean z11 = (iY3 & 1) != 0;
            boolean z12 = (iY3 & 2) != 0;
            if (z11) {
                if (!z12 && iY2 == 32) {
                    i16 = 4;
                }
                s0Var.l0(8);
                iC02 = iY;
                i15 = 2;
                iB = 0;
            } else {
                i16 = iY2 == 8 ? 3 : iY2 == 16 ? z12 ? 268435456 : 2 : iY2 == 24 ? z12 ? 1342177280 : 21 : iY2 == 32 ? z12 ? 1610612736 : 22 : -1;
                s0Var.l0(8);
                iC02 = iY;
                i15 = 2;
                iB = 0;
            }
        }
        if (iIntValue == 1767992678) {
            iV = -1;
            iC02 = -1;
        } else {
            if (iIntValue != 1935764850) {
                iV = iIntValue == 1935767394 ? f56059n : 8000;
            }
            iC02 = 1;
        }
        int iG = s0Var.g();
        if (iIntValue == 1701733217) {
            Pair<Integer, z> pairZ = z(s0Var, i11, i19);
            if (pairZ != null) {
                iIntValue = ((Integer) pairZ.first).intValue();
                drmInitDataG = drmInitDataG == null ? null : drmInitDataG.g(((z) pairZ.second).f56306b);
                hVar.f56086a[i14] = (z) pairZ.second;
            }
            s0Var.j0(iG);
        }
        String str7 = "audio/mhm1";
        if (iIntValue == 1633889587) {
            str2 = "audio/ac3";
        } else if (iIntValue == 1700998451) {
            str2 = "audio/eac3";
        } else if (iIntValue == 1633889588) {
            str2 = "audio/ac4";
        } else if (iIntValue == 1685353315) {
            str2 = "audio/vnd.dts";
        } else if (iIntValue == 1685353320 || iIntValue == 1685353324) {
            str2 = "audio/vnd.dts.hd";
        } else if (iIntValue == 1685353317) {
            str2 = "audio/vnd.dts.hd;profile=lbr";
        } else if (iIntValue == 1685353336) {
            str2 = "audio/vnd.dts.uhd;profile=p2";
        } else if (iIntValue == 1935764850) {
            str2 = "audio/3gpp";
        } else {
            if (iIntValue != 1935767394) {
                if (iIntValue != 1936684916) {
                    if (iIntValue == 1953984371) {
                        str3 = "audio/raw";
                        i17 = 268435456;
                    } else if (iIntValue == 1819304813) {
                        i17 = i16 == -1 ? i15 : i16;
                        str3 = "audio/raw";
                    } else if (iIntValue == 778924082 || iIntValue == 778924083) {
                        str2 = "audio/mpeg";
                    } else if (iIntValue == 1835557169) {
                        str2 = "audio/mha1";
                    } else if (iIntValue == 1835560241) {
                        i17 = i16;
                        str3 = "audio/mhm1";
                    } else if (iIntValue == 1634492771) {
                        str2 = "audio/alac";
                    } else if (iIntValue == 1634492791) {
                        str2 = "audio/g711-alaw";
                    } else if (iIntValue == 1970037111) {
                        str2 = "audio/g711-mlaw";
                    } else if (iIntValue == 1332770163) {
                        str2 = "audio/opus";
                    } else if (iIntValue == 1716281667) {
                        str2 = "audio/flac";
                    } else if (iIntValue == 1835823201) {
                        str2 = "audio/true-hd";
                    } else if (iIntValue == 1767992678) {
                        str2 = "audio/iamf";
                    } else {
                        i17 = i16;
                        str3 = null;
                    }
                }
                int iH0 = i17;
                List listE = null;
                String str8 = null;
                c cVarN = null;
                a aVarK = null;
                while (iG - i11 < i19) {
                    s0Var.j0(iG);
                    int iB2 = s0Var.B();
                    String str9 = str8;
                    androidx.media3.extractor.v.a(iB2 > 0, "childAtomSize must be positive");
                    int iB3 = s0Var.B();
                    if (iB3 == 1835557187) {
                        s0Var.j0(iG + 8);
                        s0Var.l0(1);
                        int iU = s0Var.U();
                        s0Var.l0(1);
                        String str10 = Objects.equals(str3, str7) ? String.format("mhm1.%02X", Integer.valueOf(iU)) : String.format("mha1.%02X", Integer.valueOf(iU));
                        int iC03 = s0Var.c0();
                        str9 = str10;
                        byte[] bArr = new byte[iC03];
                        str4 = str7;
                        s0Var.w(bArr, 0, iC03);
                        listE = listE == null ? k6.J(bArr) : k6.M(bArr, (byte[]) listE.get(0));
                    } else {
                        str4 = str7;
                        if (iB3 == 1835557200) {
                            s0Var.j0(iG + 8);
                            int iU2 = s0Var.U();
                            if (iU2 > 0) {
                                byte[] bArr2 = new byte[iU2];
                                s0Var.w(bArr2, 0, iU2);
                                listE = listE == null ? k6.J(bArr2) : k6.M((byte[]) listE.get(0), bArr2);
                            }
                        } else {
                            if (iB3 == 1702061171 || (z10 && iB3 == 2002876005)) {
                                int iC = iB3 == 1702061171 ? iG : c(s0Var, 1702061171, iG, iB2);
                                if (iC != -1) {
                                    cVarN = n(s0Var, iC);
                                    str3 = cVarN.f56074a;
                                    byte[] bArr3 = cVarN.f56075b;
                                    if (bArr3 == null) {
                                        str6 = str9;
                                    } else if ("audio/vorbis".equals(str3)) {
                                        listE = d1.e(bArr3);
                                        str6 = str9;
                                    } else {
                                        if ("audio/mp4a-latm".equals(str3)) {
                                            a.c cVarF = androidx.media3.extractor.a.f(bArr3);
                                            iV = cVarF.f55091a;
                                            iC02 = cVarF.f55092b;
                                            str5 = cVarF.f55093c;
                                        } else {
                                            str5 = str9;
                                        }
                                        k6 k6VarJ = k6.J(bArr3);
                                        str6 = str5;
                                        listE = k6VarJ;
                                    }
                                }
                            } else if (iB3 == 1651798644) {
                                aVarK = k(s0Var, iG);
                            } else {
                                if (iB3 == 1684103987) {
                                    s0Var.j0(iG + 8);
                                    hVar.f56087b = androidx.media3.extractor.b.d(s0Var, Integer.toString(i13), str, drmInitDataG);
                                } else if (iB3 == 1684366131) {
                                    s0Var.j0(iG + 8);
                                    hVar.f56087b = androidx.media3.extractor.b.h(s0Var, Integer.toString(i13), str, drmInitDataG);
                                } else if (iB3 == 1684103988) {
                                    s0Var.j0(iG + 8);
                                    hVar.f56087b = androidx.media3.extractor.c.e(s0Var, Integer.toString(i13), str, drmInitDataG);
                                } else if (iB3 == 1684892784) {
                                    if (iB <= 0) {
                                        throw ParserException.a("Invalid sample rate for Dolby TrueHD MLP stream: " + iB, null);
                                    }
                                    str6 = str9;
                                    iV = iB;
                                    iC02 = i15;
                                } else if (iB3 == 1684305011 || iB3 == 1969517683) {
                                    m0.b bVar = new m0.b();
                                    bVar.j0(i13);
                                    bVar.A0(str3);
                                    bVar.U(iC02);
                                    bVar.B0(iV);
                                    bVar.d0(drmInitDataG);
                                    bVar.o0(str);
                                    hVar.f56087b = bVar.Q();
                                    str6 = str9;
                                } else if (iB3 == 1682927731) {
                                    int i20 = iB2 - 8;
                                    byte[] bArr4 = f56062q;
                                    byte[] bArrCopyOf = Arrays.copyOf(bArr4, bArr4.length + i20);
                                    s0Var.j0(iG + 8);
                                    s0Var.w(bArrCopyOf, bArr4.length, i20);
                                    listE = androidx.media3.container.j.a(bArrCopyOf);
                                } else if (iB3 == 1684425825) {
                                    byte[] bArr5 = new byte[iB2 - 8];
                                    bArr5[0] = 102;
                                    bArr5[1] = 76;
                                    bArr5[i15] = 97;
                                    bArr5[3] = 67;
                                    s0Var.j0(iG + 12);
                                    s0Var.w(bArr5, 4, iB2 - 12);
                                    listE = k6.J(bArr5);
                                } else {
                                    if (iB3 == 1634492771) {
                                        int i21 = iB2 - 12;
                                        byte[] bArr6 = new byte[i21];
                                        s0Var.j0(iG + 12);
                                        s0Var.w(bArr6, 0, i21);
                                        int[] iArrN = androidx.media3.common.util.m.N(bArr6);
                                        int i22 = iArrN[0];
                                        iC02 = iArrN[1];
                                        iV = i22;
                                        iH0 = r1.H0(iArrN[i15]);
                                        listE = k6.J(bArr6);
                                    } else if (iB3 == 1767990114) {
                                        s0Var.j0(iG + 9);
                                        int iZ = s0Var.Z();
                                        byte[] bArr7 = new byte[iZ];
                                        s0Var.w(bArr7, 0, iZ);
                                        String strM = androidx.media3.common.util.m.m(bArr7);
                                        k6 k6VarJ2 = k6.J(bArr7);
                                        str6 = strM;
                                        listE = k6VarJ2;
                                    } else if (iB3 == 1885564227) {
                                        s0Var.j0(iG + 12);
                                        ByteOrder byteOrder = (s0Var.U() & 1) != 0 ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN;
                                        int iU3 = s0Var.U();
                                        if (iIntValue == 1768973165) {
                                            iI0 = r1.I0(iU3, byteOrder);
                                            i18 = -1;
                                        } else {
                                            iI0 = (iIntValue == 1718641517 && iU3 == 32 && byteOrder.equals(ByteOrder.LITTLE_ENDIAN)) ? 4 : iH0;
                                            i18 = -1;
                                        }
                                        iH0 = iI0;
                                        if (iI0 != i18) {
                                            str3 = "audio/raw";
                                        }
                                    }
                                    str6 = str9;
                                }
                                str6 = str9;
                            }
                            iG += iB2;
                            str7 = str4;
                            str8 = str6;
                            i19 = i12;
                        }
                    }
                    str6 = str9;
                    iG += iB2;
                    str7 = str4;
                    str8 = str6;
                    i19 = i12;
                }
                String str11 = str8;
                if (hVar.f56087b == null || str3 == null) {
                }
                m0.b bVar2 = new m0.b();
                bVar2.j0(i13);
                bVar2.A0(str3);
                bVar2.V(str11);
                bVar2.U(iC02);
                bVar2.B0(iV);
                bVar2.t0(iH0);
                bVar2.l0(listE);
                bVar2.d0(drmInitDataG);
                bVar2.o0(str);
                if (cVarN != null) {
                    bVar2.T(com.google.common.primitives.l.A(cVarN.f56076c));
                    bVar2.u0(com.google.common.primitives.l.A(cVarN.f56077d));
                } else if (aVarK != null) {
                    bVar2.T(com.google.common.primitives.l.A(aVarK.f56063a));
                    bVar2.u0(com.google.common.primitives.l.A(aVarK.f56064b));
                }
                hVar.f56087b = bVar2.Q();
                return;
            }
            str2 = "audio/amr-wb";
        }
        String str12 = str2;
        i17 = i16;
        str3 = str12;
        int iH02 = i17;
        List listE2 = null;
        String str82 = null;
        c cVarN2 = null;
        a aVarK2 = null;
        while (iG - i11 < i19) {
        }
        String str112 = str82;
        if (hVar.f56087b == null) {
        }
    }

    private static androidx.media3.common.a0 j(s0 s0Var) {
        a0.b bVar = new a0.b();
        byte[] bArrF = s0Var.f();
        r0 r0Var = new r0(bArrF, bArrF.length);
        r0Var.q(s0Var.g() * 8);
        r0Var.t(1);
        int iH = r0Var.h(3);
        r0Var.s(6);
        boolean zG = r0Var.g();
        boolean zG2 = r0Var.g();
        if (iH == 2 && zG) {
            bVar.g(zG2 ? 12 : 10);
            bVar.b(zG2 ? 12 : 10);
        } else if (iH <= 2) {
            bVar.g(zG ? 10 : 8);
            bVar.b(zG ? 10 : 8);
        }
        r0Var.s(13);
        r0Var.r();
        int iH2 = r0Var.h(4);
        if (iH2 != 1) {
            androidx.media3.common.util.c0.h("BoxParsers", "Unsupported obu_type: " + iH2);
            return bVar.a();
        }
        if (r0Var.g()) {
            androidx.media3.common.util.c0.h("BoxParsers", "Unsupported obu_extension_flag");
            return bVar.a();
        }
        boolean zG3 = r0Var.g();
        r0Var.r();
        if (zG3 && r0Var.h(8) > 127) {
            androidx.media3.common.util.c0.h("BoxParsers", "Excessive obu_size");
            return bVar.a();
        }
        int iH3 = r0Var.h(3);
        r0Var.r();
        if (r0Var.g()) {
            androidx.media3.common.util.c0.h("BoxParsers", "Unsupported reduced_still_picture_header");
            return bVar.a();
        }
        if (r0Var.g()) {
            androidx.media3.common.util.c0.h("BoxParsers", "Unsupported timing_info_present_flag");
            return bVar.a();
        }
        if (r0Var.g()) {
            androidx.media3.common.util.c0.h("BoxParsers", "Unsupported initial_display_delay_present_flag");
            return bVar.a();
        }
        int iH4 = r0Var.h(5);
        boolean z10 = false;
        for (int i10 = 0; i10 <= iH4; i10++) {
            r0Var.s(12);
            if (r0Var.h(5) > 7) {
                r0Var.r();
            }
        }
        int iH5 = r0Var.h(4);
        int iH6 = r0Var.h(4);
        r0Var.s(iH5 + 1);
        r0Var.s(iH6 + 1);
        if (r0Var.g()) {
            r0Var.s(7);
        }
        r0Var.s(7);
        boolean zG4 = r0Var.g();
        if (zG4) {
            r0Var.s(2);
        }
        if ((r0Var.g() ? 2 : r0Var.h(1)) > 0 && !r0Var.g()) {
            r0Var.s(1);
        }
        if (zG4) {
            r0Var.s(3);
        }
        r0Var.s(3);
        boolean zG5 = r0Var.g();
        if (iH3 == 2 && zG5) {
            r0Var.r();
        }
        if (iH3 != 1 && r0Var.g()) {
            z10 = true;
        }
        if (r0Var.g()) {
            int iH7 = r0Var.h(8);
            int iH8 = r0Var.h(8);
            int iH9 = (!z10 && iH7 == 1 && iH8 == 13 && r0Var.h(8) == 0) ? 1 : r0Var.h(1);
            bVar.d(androidx.media3.common.a0.o(iH7));
            bVar.c(iH9 != 1 ? 2 : 1);
            bVar.e(androidx.media3.common.a0.p(iH8));
        }
        return bVar.a();
    }

    private static a k(s0 s0Var, int i10) {
        s0Var.j0(i10 + 8);
        s0Var.l0(4);
        return new a(s0Var.W(), s0Var.W());
    }

    @q0
    static Pair<Integer, z> l(s0 s0Var, int i10, int i11) throws ParserException {
        int i12 = i10 + 8;
        int i13 = -1;
        int i14 = 0;
        String strS = null;
        Integer numValueOf = null;
        while (i12 - i10 < i11) {
            s0Var.j0(i12);
            int iB = s0Var.B();
            int iB2 = s0Var.B();
            if (iB2 == 1718775137) {
                numValueOf = Integer.valueOf(s0Var.B());
            } else if (iB2 == 1935894637) {
                s0Var.l0(4);
                strS = s0Var.S(4, StandardCharsets.UTF_8);
            } else if (iB2 == 1935894633) {
                i13 = i12;
                i14 = iB;
            }
            i12 += iB;
        }
        if (!"cenc".equals(strS) && !"cbc1".equals(strS) && !"cens".equals(strS) && !"cbcs".equals(strS)) {
            return null;
        }
        androidx.media3.extractor.v.a(numValueOf != null, "frma atom is mandatory");
        androidx.media3.extractor.v.a(i13 != -1, "schi atom is mandatory");
        z zVarA = A(s0Var, i13, i14, strS);
        androidx.media3.extractor.v.a(zVarA != null, "tenc atom is mandatory");
        return Pair.create(numValueOf, zVarA);
    }

    @q0
    private static Pair<long[], long[]> m(d.b bVar) {
        d.c cVarE = bVar.e(1701606260);
        if (cVarE == null) {
            return null;
        }
        s0 s0Var = cVarE.f49595b2;
        s0Var.j0(8);
        int iQ = q(s0Var.B());
        int iY = s0Var.Y();
        long[] jArr = new long[iY];
        long[] jArr2 = new long[iY];
        for (int i10 = 0; i10 < iY; i10++) {
            jArr[i10] = iQ == 1 ? s0Var.b0() : s0Var.W();
            jArr2[i10] = iQ == 1 ? s0Var.N() : s0Var.B();
            if (s0Var.Q() != 1) {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            s0Var.l0(2);
        }
        return Pair.create(jArr, jArr2);
    }

    private static c n(s0 s0Var, int i10) {
        s0Var.j0(i10 + 12);
        s0Var.l0(1);
        o(s0Var);
        s0Var.l0(2);
        int iU = s0Var.U();
        if ((iU & 128) != 0) {
            s0Var.l0(2);
        }
        if ((iU & 64) != 0) {
            s0Var.l0(s0Var.U());
        }
        if ((iU & 32) != 0) {
            s0Var.l0(2);
        }
        s0Var.l0(1);
        o(s0Var);
        String strI = androidx.media3.common.h1.i(s0Var.U());
        if ("audio/mpeg".equals(strI) || "audio/vnd.dts".equals(strI) || "audio/vnd.dts.hd".equals(strI)) {
            return new c(strI, null, -1L, -1L);
        }
        s0Var.l0(4);
        long jW = s0Var.W();
        long jW2 = s0Var.W();
        s0Var.l0(1);
        int iO = o(s0Var);
        long j10 = jW2;
        byte[] bArr = new byte[iO];
        s0Var.w(bArr, 0, iO);
        if (j10 <= 0) {
            j10 = -1;
        }
        return new c(strI, bArr, j10, jW > 0 ? jW : -1L);
    }

    private static int o(s0 s0Var) {
        int iU = s0Var.U();
        int i10 = iU & 127;
        while ((iU & 128) == 128) {
            iU = s0Var.U();
            i10 = (i10 << 7) | (iU & 127);
        }
        return i10;
    }

    public static int p(int i10) {
        return i10 & 16777215;
    }

    public static int q(int i10) {
        return (i10 >> 24) & 255;
    }

    private static int r(s0 s0Var) {
        s0Var.j0(16);
        return s0Var.B();
    }

    @q0
    private static g1 s(s0 s0Var, int i10) {
        s0Var.l0(8);
        ArrayList arrayList = new ArrayList();
        while (s0Var.g() < i10) {
            g1.a aVarD = androidx.media3.extractor.mp4.k.d(s0Var);
            if (aVarD != null) {
                arrayList.add(aVarD);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new g1(arrayList);
    }

    private static e t(s0 s0Var) {
        long j10;
        s0Var.j0(8);
        int iQ = q(s0Var.B());
        s0Var.l0(iQ == 0 ? 8 : 16);
        long jW = s0Var.W();
        int iG = s0Var.g();
        int i10 = iQ == 0 ? 4 : 8;
        int i11 = 0;
        while (true) {
            j10 = -9223372036854775807L;
            if (i11 >= i10) {
                s0Var.l0(i10);
                break;
            }
            if (s0Var.f()[iG + i11] != -1) {
                long jW2 = iQ == 0 ? s0Var.W() : s0Var.b0();
                if (jW2 != 0) {
                    long jO2 = r1.o2(jW2, 1000000L, jW, RoundingMode.DOWN);
                    jW = jW;
                    j10 = jO2;
                }
            } else {
                i11++;
            }
        }
        return new e(jW, j10, e(s0Var.c0()));
    }

    @q0
    public static g1 u(d.b bVar) {
        d.c cVarE = bVar.e(1751411826);
        d.c cVarE2 = bVar.e(1801812339);
        d.c cVarE3 = bVar.e(1768715124);
        if (cVarE == null || cVarE2 == null || cVarE3 == null || r(cVarE.f49595b2) != f56048c) {
            return null;
        }
        s0 s0Var = cVarE2.f49595b2;
        s0Var.j0(12);
        int iB = s0Var.B();
        String[] strArr = new String[iB];
        for (int i10 = 0; i10 < iB; i10++) {
            int iB2 = s0Var.B();
            s0Var.l0(4);
            strArr[i10] = s0Var.S(iB2 - 8, StandardCharsets.UTF_8);
        }
        s0 s0Var2 = cVarE3.f49595b2;
        s0Var2.j0(8);
        ArrayList arrayList = new ArrayList();
        while (s0Var2.a() > 8) {
            int iG = s0Var2.g();
            int iB3 = s0Var2.B();
            int iB4 = s0Var2.B() - 1;
            if (iB4 < 0 || iB4 >= iB) {
                androidx.media3.common.audio.g.a("Skipped metadata with unknown key index: ", iB4, "BoxParsers");
            } else {
                androidx.media3.container.b bVarI = androidx.media3.extractor.mp4.k.i(s0Var2, iG + iB3, strArr[iB4]);
                if (bVarI != null) {
                    arrayList.add(bVarI);
                }
            }
            s0Var2.j0(iG + iB3);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new g1(arrayList);
    }

    private static void v(s0 s0Var, int i10, int i11, int i12, h hVar) {
        s0Var.j0(i11 + 16);
        if (i10 == 1835365492) {
            s0Var.y((char) 0);
            String strY = s0Var.y((char) 0);
            if (strY != null) {
                m0.b bVar = new m0.b();
                bVar.j0(i12);
                bVar.A0(strY);
                hVar.f56087b = bVar.Q();
            }
        }
    }

    public static androidx.media3.container.g w(s0 s0Var) {
        long jN;
        long jN2;
        s0Var.j0(8);
        if (q(s0Var.B()) == 0) {
            jN = s0Var.W();
            jN2 = s0Var.W();
        } else {
            jN = s0Var.N();
            jN2 = s0Var.N();
        }
        return new androidx.media3.container.g(jN, jN2, s0Var.W());
    }

    private static float x(s0 s0Var, int i10) {
        s0Var.j0(i10 + 8);
        return s0Var.Y() / s0Var.Y();
    }

    @q0
    private static byte[] y(s0 s0Var, int i10, int i11) {
        int i12 = i10 + 8;
        while (i12 - i10 < i11) {
            s0Var.j0(i12);
            int iB = s0Var.B();
            if (s0Var.B() == 1886547818) {
                return Arrays.copyOfRange(s0Var.f(), i12, iB + i12);
            }
            i12 += iB;
        }
        return null;
    }

    @q0
    private static Pair<Integer, z> z(s0 s0Var, int i10, int i11) throws ParserException {
        Pair<Integer, z> pairL;
        int iG = s0Var.g();
        while (iG - i10 < i11) {
            s0Var.j0(iG);
            int iB = s0Var.B();
            androidx.media3.extractor.v.a(iB > 0, "childAtomSize must be positive");
            if (s0Var.B() == 1936289382 && (pairL = l(s0Var, iG, iB)) != null) {
                return pairL;
            }
            iG += iB;
        }
        return null;
    }
}