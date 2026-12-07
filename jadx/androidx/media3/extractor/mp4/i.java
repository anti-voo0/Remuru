package androidx.media3.extractor.mp4;

import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.q0;
import androidx.camera.camera2.internal.o3;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.ParserException;
import androidx.media3.common.g1;
import androidx.media3.common.m0;
import androidx.media3.common.util.c1;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.common.util.s0;
import androidx.media3.container.d;
import androidx.media3.container.m;
import androidx.media3.extractor.a1;
import androidx.media3.extractor.k0;
import androidx.media3.extractor.s0;
import androidx.media3.extractor.text.q;
import androidx.media3.extractor.w0;
import com.google.common.base.j0;
import com.google.common.collect.k6;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.math.RoundingMode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: FragmentedMp4Extractor.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public class i implements androidx.media3.extractor.s {
    public static final int S = 1;
    public static final int T = 2;
    public static final int U = 4;
    public static final int V = 16;
    public static final int W = 32;
    public static final int X = 64;
    public static final int Y = 128;
    public static final int Z = 256;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static final int f56134c0 = 1936025959;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static final m0 f56136e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final int f56137f0 = 100;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final int f56138g0 = 0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final int f56139h0 = 1;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final int f56140i0 = 2;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final int f56141j0 = 3;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private static final int f56142k0 = 4;

    @q0
    private s0 A;
    private long B;
    private int C;
    private long D;
    private long E;
    private long F;

    @q0
    private c G;
    private int H;
    private int I;
    private int J;
    private boolean K;
    private boolean L;
    private androidx.media3.extractor.u M;
    private a1[] N;
    private a1[] O;
    private boolean P;
    private boolean Q;
    private long R;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final q.a f56143d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f56144e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @q0
    private final y f56145f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<m0> f56146g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final SparseArray<c> f56147h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final s0 f56148i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final s0 f56149j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final s0 f56150k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final byte[] f56151l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final s0 f56152m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @q0
    private final c1 f56153n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final androidx.media3.extractor.metadata.emsg.c f56154o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final s0 f56155p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ArrayDeque<d.b> f56156q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ArrayDeque<b> f56157r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final androidx.media3.container.m f56158s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @q0
    private final a1 f56159t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final androidx.media3.extractor.h f56160u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private k6<w0> f56161v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f56162w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f56163x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f56164y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f56165z;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final String f56133b0 = "FragmentedMp4Extractor";

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    @Deprecated
    public static final androidx.media3.extractor.x f56132a0 = new f();

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static final byte[] f56135d0 = {-94, 57, 79, 82, 90, -101, 79, com.google.common.base.c.f81833x, -94, 68, 108, 66, 124, 100, -115, -12};

    /* JADX INFO: compiled from: FragmentedMp4Extractor.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    /* JADX INFO: compiled from: FragmentedMp4Extractor.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f56166a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f56167b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f56168c;

        public b(long j10, boolean z10, int i10) {
            this.f56166a = j10;
            this.f56167b = z10;
            this.f56168c = i10;
        }
    }

    /* JADX INFO: compiled from: FragmentedMp4Extractor.java */
    private static final class c {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final int f56169n = 8;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a1 f56170a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public b0 f56173d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public androidx.media3.extractor.mp4.c f56174e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f56175f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f56176g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f56177h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f56178i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final m0 f56179j;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f56182m;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final a0 f56171b = new a0();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final s0 f56172c = new s0();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final s0 f56180k = new s0(1);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final s0 f56181l = new s0();

        public c(a1 a1Var, b0 b0Var, androidx.media3.extractor.mp4.c cVar, m0 m0Var) {
            this.f56170a = a1Var;
            this.f56173d = b0Var;
            this.f56174e = cVar;
            this.f56179j = m0Var;
            j(b0Var, cVar);
        }

        public int c() {
            int i10 = !this.f56182m ? this.f56173d.f56111g[this.f56175f] : this.f56171b.f56038k[this.f56175f] ? 1 : 0;
            return g() != null ? i10 | 1073741824 : i10;
        }

        public long d() {
            return !this.f56182m ? this.f56173d.f56107c[this.f56175f] : this.f56171b.f56034g[this.f56177h];
        }

        public long e() {
            if (!this.f56182m) {
                return this.f56173d.f56110f[this.f56175f];
            }
            a0 a0Var = this.f56171b;
            return a0Var.f56037j[this.f56175f];
        }

        public int f() {
            return !this.f56182m ? this.f56173d.f56108d[this.f56175f] : this.f56171b.f56036i[this.f56175f];
        }

        @q0
        public z g() {
            if (!this.f56182m) {
                return null;
            }
            androidx.media3.extractor.mp4.c cVar = this.f56171b.f56028a;
            r1.o(cVar);
            int i10 = cVar.f56115a;
            z zVarC = this.f56171b.f56041n;
            if (zVarC == null) {
                zVarC = this.f56173d.f56105a.c(i10);
            }
            if (zVarC == null || !zVarC.f56305a) {
                return null;
            }
            return zVarC;
        }

        public boolean h() {
            this.f56175f++;
            if (!this.f56182m) {
                return false;
            }
            int i10 = this.f56176g + 1;
            this.f56176g = i10;
            int[] iArr = this.f56171b.f56035h;
            int i11 = this.f56177h;
            if (i10 != iArr[i11]) {
                return true;
            }
            this.f56177h = i11 + 1;
            this.f56176g = 0;
            return false;
        }

        public int i(int i10, int i11) {
            s0 s0Var;
            z zVarG = g();
            if (zVarG == null) {
                return 0;
            }
            int length = zVarG.f56308d;
            if (length != 0) {
                s0Var = this.f56171b.f56042o;
            } else {
                byte[] bArr = zVarG.f56309e;
                r1.o(bArr);
                byte[] bArr2 = bArr;
                this.f56181l.h0(bArr2, bArr2.length);
                s0 s0Var2 = this.f56181l;
                length = bArr2.length;
                s0Var = s0Var2;
            }
            boolean zG = this.f56171b.g(this.f56175f);
            boolean z10 = zG || i11 != 0;
            this.f56180k.f()[0] = (byte) ((z10 ? 128 : 0) | length);
            this.f56180k.j0(0);
            this.f56170a.a(this.f56180k, 1, 1);
            this.f56170a.a(s0Var, length, 1);
            if (!z10) {
                return length + 1;
            }
            if (!zG) {
                this.f56172c.f0(8);
                byte[] bArrF = this.f56172c.f();
                bArrF[0] = 0;
                bArrF[1] = 1;
                bArrF[2] = (byte) ((i11 >> 8) & 255);
                bArrF[3] = (byte) (i11 & 255);
                bArrF[4] = (byte) ((i10 >> 24) & 255);
                bArrF[5] = (byte) ((i10 >> 16) & 255);
                bArrF[6] = (byte) ((i10 >> 8) & 255);
                bArrF[7] = (byte) (i10 & 255);
                this.f56170a.a(this.f56172c, 8, 1);
                return length + 9;
            }
            s0 s0Var3 = this.f56171b.f56042o;
            int iC0 = s0Var3.c0();
            s0Var3.l0(-2);
            int i12 = (iC0 * 6) + 2;
            if (i11 != 0) {
                this.f56172c.f0(i12);
                byte[] bArrF2 = this.f56172c.f();
                s0Var3.w(bArrF2, 0, i12);
                int i13 = (((bArrF2[2] & 255) << 8) | (bArrF2[3] & 255)) + i11;
                bArrF2[2] = (byte) ((i13 >> 8) & 255);
                bArrF2[3] = (byte) (i13 & 255);
                s0Var3 = this.f56172c;
            }
            this.f56170a.a(s0Var3, i12, 1);
            return length + 1 + i12;
        }

        public void j(b0 b0Var, androidx.media3.extractor.mp4.c cVar) {
            this.f56173d = b0Var;
            this.f56174e = cVar;
            this.f56170a.e(this.f56179j);
            k();
        }

        public void k() {
            this.f56171b.f();
            this.f56175f = 0;
            this.f56177h = 0;
            this.f56176g = 0;
            this.f56178i = 0;
            this.f56182m = false;
        }

        public void l(long j10) {
            int i10 = this.f56175f;
            while (true) {
                a0 a0Var = this.f56171b;
                if (i10 >= a0Var.f56033f || a0Var.f56037j[i10] > j10) {
                    return;
                }
                if (a0Var.f56038k[i10]) {
                    this.f56178i = i10;
                }
                i10++;
            }
        }

        public void m() {
            z zVarG = g();
            if (zVarG == null) {
                return;
            }
            s0 s0Var = this.f56171b.f56042o;
            int i10 = zVarG.f56308d;
            if (i10 != 0) {
                s0Var.l0(i10);
            }
            if (this.f56171b.g(this.f56175f)) {
                s0Var.l0(s0Var.c0() * 6);
            }
        }

        public void n(DrmInitData drmInitData) {
            y yVar = this.f56173d.f56105a;
            androidx.media3.extractor.mp4.c cVar = this.f56171b.f56028a;
            r1.o(cVar);
            z zVarC = yVar.c(cVar.f56115a);
            DrmInitData drmInitDataG = drmInitData.g(zVarC != null ? zVarC.f56306b : null);
            m0.b bVarB = this.f56179j.b();
            bVarB.d0(drmInitDataG);
            this.f56170a.e(bVarB.Q());
        }
    }

    static {
        m0.b bVar = new m0.b();
        bVar.A0("application/x-emsg");
        f56136e0 = bVar.Q();
    }

    @Deprecated
    public i() {
        this(q.a.f56755a, 32, null, null, k6.I(), null);
    }

    private void A(d.b bVar) throws ParserException {
        long j10;
        boolean z10;
        int i10 = 0;
        boolean z11 = true;
        j0.h0(this.f56145f == null, "Unexpected moov box.");
        DrmInitData drmInitDataO = o(bVar.f49593c2);
        d.b bVarD = bVar.d(1836475768);
        bVarD.getClass();
        SparseArray<androidx.media3.extractor.mp4.c> sparseArray = new SparseArray<>();
        int size = bVarD.f49593c2.size();
        long jC = -9223372036854775807L;
        for (int i11 = 0; i11 < size; i11++) {
            d.c cVar = (d.c) bVarD.f49593c2.get(i11);
            int i12 = cVar.f49591a;
            if (i12 == 1953654136) {
                Pair<Integer, androidx.media3.extractor.mp4.c> pairN = N(cVar.f49595b2);
                sparseArray.put(((Integer) pairN.first).intValue(), (androidx.media3.extractor.mp4.c) pairN.second);
            } else if (i12 == 1835362404) {
                jC = C(cVar.f49595b2);
            }
        }
        d.b bVarD2 = bVar.d(1835365473);
        g1 g1VarI = null;
        g1 g1VarU = bVarD2 != null ? androidx.media3.extractor.mp4.b.u(bVarD2) : null;
        k0 k0Var = new k0();
        d.c cVarE = bVar.e(1969517665);
        if (cVarE != null) {
            g1VarI = androidx.media3.extractor.mp4.b.I(cVarE);
            k0Var.e(g1VarI);
        }
        g1 g1Var = g1VarI;
        d.c cVarE2 = bVar.e(1836476516);
        cVarE2.getClass();
        g1 g1Var2 = new g1(androidx.media3.extractor.mp4.b.w(cVarE2.f49595b2));
        if ((this.f56144e & 16) != 0) {
            j10 = jC;
            z10 = true;
        } else {
            j10 = jC;
            z10 = false;
        }
        List<b0> listH = androidx.media3.extractor.mp4.b.H(bVar, k0Var, j10, drmInitDataO, z10, false, new com.google.common.base.t() { // from class: androidx.media3.extractor.mp4.e
            @Override // com.google.common.base.t
            public final Object apply(Object obj) {
                return this.f56129a.u((y) obj);
            }
        }, false);
        ArrayList arrayList = (ArrayList) listH;
        int size2 = arrayList.size();
        if (this.f56147h.size() != 0) {
            j0.g0(this.f56147h.size() == size2);
            while (i10 < size2) {
                b0 b0Var = (b0) arrayList.get(i10);
                y yVar = b0Var.f56105a;
                this.f56147h.get(yVar.f56292a).j(b0Var, n(sparseArray, yVar.f56292a));
                i10++;
            }
            return;
        }
        String strB = l.b(listH);
        while (i10 < size2) {
            b0 b0Var2 = (b0) arrayList.get(i10);
            y yVar2 = b0Var2.f56105a;
            a1 a1VarB = this.M.b(i10, yVar2.f56293b);
            a1VarB.c(yVar2.f56296e);
            m0.b bVarB = yVar2.f56298g.b();
            bVarB.X(strB);
            k.l(yVar2.f56293b, k0Var, bVarB);
            k.m(yVar2.f56293b, g1VarU, bVarB, yVar2.f56298g.f48324l, g1Var, g1Var2);
            this.f56147h.put(yVar2.f56292a, new c(a1VarB, b0Var2, n(sparseArray, yVar2.f56292a), bVarB.Q()));
            this.E = Math.max(this.E, yVar2.f56296e);
            i10++;
            strB = strB;
            z11 = z11;
        }
        this.M.o();
    }

    private void B(long j10) {
        while (!this.f56157r.isEmpty()) {
            b bVarRemoveFirst = this.f56157r.removeFirst();
            this.C -= bVarRemoveFirst.f56168c;
            long jA = bVarRemoveFirst.f56166a;
            if (bVarRemoveFirst.f56167b) {
                jA += j10;
            }
            c1 c1Var = this.f56153n;
            if (c1Var != null) {
                jA = c1Var.a(jA);
            }
            long j11 = jA;
            for (a1 a1Var : this.N) {
                a1Var.g(j11, 1, bVarRemoveFirst.f56168c, this.C, null);
            }
        }
    }

    private static long C(s0 s0Var) {
        s0Var.j0(8);
        return androidx.media3.extractor.mp4.b.q(s0Var.B()) == 0 ? s0Var.W() : s0Var.b0();
    }

    private static void D(d.b bVar, SparseArray<c> sparseArray, boolean z10, int i10, byte[] bArr) throws ParserException {
        int size = bVar.f49594d2.size();
        for (int i11 = 0; i11 < size; i11++) {
            d.b bVar2 = (d.b) bVar.f49594d2.get(i11);
            if (bVar2.f49591a == 1953653094) {
                M(bVar2, sparseArray, z10, i10, bArr);
            }
        }
    }

    private static void E(s0 s0Var, a0 a0Var) throws ParserException {
        s0Var.j0(8);
        int iB = s0Var.B();
        if ((androidx.media3.extractor.mp4.b.p(iB) & 1) == 1) {
            s0Var.l0(8);
        }
        int iY = s0Var.Y();
        if (iY == 1) {
            a0Var.f56031d += androidx.media3.extractor.mp4.b.q(iB) == 0 ? s0Var.W() : s0Var.b0();
        } else {
            throw ParserException.a("Unexpected saio entry count: " + iY, null);
        }
    }

    private static void F(z zVar, s0 s0Var, a0 a0Var) throws ParserException {
        int i10;
        int i11 = zVar.f56308d;
        s0Var.j0(8);
        if ((androidx.media3.extractor.mp4.b.p(s0Var.B()) & 1) == 1) {
            s0Var.l0(8);
        }
        int iU = s0Var.U();
        int iY = s0Var.Y();
        if (iY > a0Var.f56033f) {
            StringBuilder sbA = o3.a("Saiz sample count ", iY, " is greater than fragment sample count");
            sbA.append(a0Var.f56033f);
            throw ParserException.a(sbA.toString(), null);
        }
        if (iU == 0) {
            boolean[] zArr = a0Var.f56040m;
            i10 = 0;
            for (int i12 = 0; i12 < iY; i12++) {
                int iU2 = s0Var.U();
                i10 += iU2;
                zArr[i12] = iU2 > i11;
            }
        } else {
            i10 = iU * iY;
            Arrays.fill(a0Var.f56040m, 0, iY, iU > i11);
        }
        Arrays.fill(a0Var.f56040m, iY, a0Var.f56033f, false);
        if (i10 > 0) {
            a0Var.d(i10);
        }
    }

    private static void G(d.b bVar, @q0 String str, a0 a0Var) throws ParserException {
        byte[] bArr = null;
        s0 s0Var = null;
        s0 s0Var2 = null;
        for (int i10 = 0; i10 < bVar.f49593c2.size(); i10++) {
            d.c cVar = (d.c) bVar.f49593c2.get(i10);
            s0 s0Var3 = cVar.f49595b2;
            int i11 = cVar.f49591a;
            if (i11 == 1935828848) {
                s0Var3.j0(12);
                if (s0Var3.B() == f56134c0) {
                    s0Var = s0Var3;
                }
            } else if (i11 == 1936158820) {
                s0Var3.j0(12);
                if (s0Var3.B() == f56134c0) {
                    s0Var2 = s0Var3;
                }
            }
        }
        if (s0Var == null || s0Var2 == null) {
            return;
        }
        s0Var.j0(8);
        int iQ = androidx.media3.extractor.mp4.b.q(s0Var.B());
        s0Var.l0(4);
        if (iQ == 1) {
            s0Var.l0(4);
        }
        if (s0Var.B() != 1) {
            throw ParserException.f("Entry count in sbgp != 1 (unsupported).");
        }
        s0Var2.j0(8);
        int iQ2 = androidx.media3.extractor.mp4.b.q(s0Var2.B());
        s0Var2.l0(4);
        if (iQ2 == 1) {
            if (s0Var2.W() == 0) {
                throw ParserException.f("Variable length description in sgpd found (unsupported)");
            }
        } else if (iQ2 >= 2) {
            s0Var2.l0(4);
        }
        if (s0Var2.W() != 1) {
            throw ParserException.f("Entry count in sgpd != 1 (unsupported).");
        }
        s0Var2.l0(1);
        int iU = s0Var2.U();
        int i12 = (iU & androidx.media3.extractor.ts.c0.A) >> 4;
        int i13 = iU & 15;
        boolean z10 = s0Var2.U() == 1;
        if (z10) {
            int iU2 = s0Var2.U();
            byte[] bArr2 = new byte[16];
            s0Var2.w(bArr2, 0, 16);
            if (iU2 == 0) {
                int iU3 = s0Var2.U();
                bArr = new byte[iU3];
                s0Var2.w(bArr, 0, iU3);
            }
            a0Var.f56039l = true;
            a0Var.f56041n = new z(z10, str, iU2, bArr2, i12, i13, bArr);
        }
    }

    private static void H(s0 s0Var, int i10, a0 a0Var) throws ParserException {
        s0Var.j0(i10 + 8);
        int iP = androidx.media3.extractor.mp4.b.p(s0Var.B());
        if ((iP & 1) != 0) {
            throw ParserException.f("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z10 = (iP & 2) != 0;
        int iY = s0Var.Y();
        if (iY == 0) {
            Arrays.fill(a0Var.f56040m, 0, a0Var.f56033f, false);
            return;
        }
        if (iY != a0Var.f56033f) {
            StringBuilder sbA = o3.a("Senc sample count ", iY, " is different from fragment sample count");
            sbA.append(a0Var.f56033f);
            throw ParserException.a(sbA.toString(), null);
        }
        Arrays.fill(a0Var.f56040m, 0, iY, z10);
        a0Var.d(s0Var.a());
        a0Var.a(s0Var);
    }

    private static void I(s0 s0Var, a0 a0Var) throws ParserException {
        H(s0Var, 0, a0Var);
    }

    private static Pair<Long, androidx.media3.extractor.g> J(s0 s0Var, long j10) throws ParserException {
        long jB0;
        long jB02;
        s0 s0Var2 = s0Var;
        s0Var2.j0(8);
        int iQ = androidx.media3.extractor.mp4.b.q(s0Var2.B());
        s0Var2.l0(4);
        long jW = s0Var2.W();
        if (iQ == 0) {
            jB0 = s0Var2.W();
            jB02 = s0Var2.W();
        } else {
            jB0 = s0Var2.b0();
            jB02 = s0Var2.b0();
        }
        long j11 = jB02 + j10;
        long jO2 = r1.o2(jB0, 1000000L, jW, RoundingMode.DOWN);
        s0Var2.l0(2);
        int iC0 = s0Var2.c0();
        int[] iArr = new int[iC0];
        long[] jArr = new long[iC0];
        long[] jArr2 = new long[iC0];
        long[] jArr3 = new long[iC0];
        long j12 = j11;
        long j13 = jO2;
        int i10 = 0;
        while (i10 < iC0) {
            int iB = s0Var2.B();
            if ((Integer.MIN_VALUE & iB) != 0) {
                throw ParserException.a("Unhandled indirect reference", null);
            }
            long jW2 = s0Var2.W();
            iArr[i10] = iB & Integer.MAX_VALUE;
            jArr[i10] = j12;
            jArr3[i10] = j13;
            jB0 += jW2;
            long[] jArr4 = jArr2;
            long[] jArr5 = jArr3;
            long jO22 = r1.o2(jB0, 1000000L, jW, RoundingMode.DOWN);
            jArr4[i10] = jO22 - jArr5[i10];
            s0Var2.l0(4);
            j12 += (long) iArr[i10];
            i10++;
            s0Var2 = s0Var;
            iC0 = iC0;
            j13 = jO22;
            jArr2 = jArr4;
            jArr3 = jArr5;
        }
        return Pair.create(Long.valueOf(jO2), new androidx.media3.extractor.g(iArr, jArr, jArr2, jArr3));
    }

    private static long K(s0 s0Var) {
        s0Var.j0(8);
        return androidx.media3.extractor.mp4.b.q(s0Var.B()) == 1 ? s0Var.b0() : s0Var.W();
    }

    @q0
    private static c L(s0 s0Var, SparseArray<c> sparseArray, boolean z10) {
        s0Var.j0(8);
        int iP = androidx.media3.extractor.mp4.b.p(s0Var.B());
        c cVarValueAt = z10 ? sparseArray.valueAt(0) : sparseArray.get(s0Var.B());
        if (cVarValueAt == null) {
            return null;
        }
        if ((iP & 1) != 0) {
            long jB0 = s0Var.b0();
            a0 a0Var = cVarValueAt.f56171b;
            a0Var.f56030c = jB0;
            a0Var.f56031d = jB0;
        }
        androidx.media3.extractor.mp4.c cVar = cVarValueAt.f56174e;
        cVarValueAt.f56171b.f56028a = new androidx.media3.extractor.mp4.c((iP & 2) != 0 ? s0Var.B() - 1 : cVar.f56115a, (iP & 8) != 0 ? s0Var.B() : cVar.f56116b, (iP & 16) != 0 ? s0Var.B() : cVar.f56117c, (iP & 32) != 0 ? s0Var.B() : cVar.f56118d);
        return cVarValueAt;
    }

    private static void M(d.b bVar, SparseArray<c> sparseArray, boolean z10, int i10, byte[] bArr) throws ParserException {
        d.c cVarE = bVar.e(1952868452);
        cVarE.getClass();
        c cVarL = L(cVarE.f49595b2, sparseArray, z10);
        if (cVarL == null) {
            return;
        }
        a0 a0Var = cVarL.f56171b;
        long j10 = a0Var.f56044q;
        boolean z11 = a0Var.f56045r;
        cVarL.k();
        cVarL.f56182m = true;
        d.c cVarE2 = bVar.e(1952867444);
        if (cVarE2 == null || (i10 & 2) != 0) {
            a0Var.f56044q = j10;
            a0Var.f56045r = z11;
        } else {
            a0Var.f56044q = K(cVarE2.f49595b2);
            a0Var.f56045r = true;
        }
        P(bVar, cVarL, i10);
        y yVar = cVarL.f56173d.f56105a;
        androidx.media3.extractor.mp4.c cVar = a0Var.f56028a;
        cVar.getClass();
        z zVarC = yVar.c(cVar.f56115a);
        d.c cVarE3 = bVar.e(1935763834);
        if (cVarE3 != null) {
            zVarC.getClass();
            F(zVarC, cVarE3.f49595b2, a0Var);
        }
        d.c cVarE4 = bVar.e(1935763823);
        if (cVarE4 != null) {
            E(cVarE4.f49595b2, a0Var);
        }
        d.c cVarE5 = bVar.e(1936027235);
        if (cVarE5 != null) {
            H(cVarE5.f49595b2, 0, a0Var);
        }
        G(bVar, zVarC != null ? zVarC.f56306b : null, a0Var);
        int size = bVar.f49593c2.size();
        for (int i11 = 0; i11 < size; i11++) {
            d.c cVar2 = (d.c) bVar.f49593c2.get(i11);
            if (cVar2.f49591a == 1970628964) {
                Q(cVar2.f49595b2, a0Var, bArr);
            }
        }
    }

    private static Pair<Integer, androidx.media3.extractor.mp4.c> N(s0 s0Var) {
        s0Var.j0(12);
        return Pair.create(Integer.valueOf(s0Var.B()), new androidx.media3.extractor.mp4.c(s0Var.B() - 1, s0Var.B(), s0Var.B(), s0Var.B()));
    }

    private static int O(c cVar, int i10, int i11, s0 s0Var, int i12) throws ParserException {
        boolean z10;
        int iB;
        int i13;
        int iB2;
        int i14;
        int iB3;
        int i15;
        int iB4;
        s0Var.j0(8);
        int iP = androidx.media3.extractor.mp4.b.p(s0Var.B());
        y yVar = cVar.f56173d.f56105a;
        a0 a0Var = cVar.f56171b;
        androidx.media3.extractor.mp4.c cVar2 = a0Var.f56028a;
        a0Var.f56035h[i10] = s0Var.Y();
        long[] jArr = a0Var.f56034g;
        long j10 = a0Var.f56030c;
        jArr[i10] = j10;
        if ((iP & 1) != 0) {
            jArr[i10] = j10 + ((long) s0Var.B());
        }
        boolean z11 = (iP & 4) != 0;
        int iB5 = cVar2.f56118d;
        if (z11) {
            iB5 = s0Var.B();
        }
        boolean z12 = (iP & 256) != 0;
        boolean z13 = (iP & 512) != 0;
        boolean z14 = (iP & 1024) != 0;
        boolean z15 = (iP & 2048) != 0;
        long j11 = s(yVar) ? yVar.f56301j[0] : 0L;
        int[] iArr = a0Var.f56036i;
        long[] jArr2 = a0Var.f56037j;
        boolean[] zArr = a0Var.f56038k;
        boolean z16 = z15;
        boolean z17 = yVar.f56293b == 2 && (i11 & 1) != 0;
        int i16 = i12 + a0Var.f56035h[i10];
        boolean z18 = z11;
        long j12 = yVar.f56294c;
        long j13 = a0Var.f56044q;
        int i17 = i12;
        while (i17 < i16) {
            if (z12) {
                z10 = z17;
                iB = s0Var.B();
            } else {
                z10 = z17;
                iB = cVar2.f56116b;
            }
            k(iB);
            if (z13) {
                i13 = i16;
                iB2 = s0Var.B();
            } else {
                i13 = i16;
                iB2 = cVar2.f56117c;
            }
            k(iB2);
            if (z14) {
                i14 = iB2;
                iB3 = s0Var.B();
            } else if (i17 == 0 && z18) {
                i14 = iB2;
                iB3 = iB5;
            } else {
                i14 = iB2;
                iB3 = cVar2.f56118d;
            }
            if (z16) {
                i15 = iB3;
                iB4 = s0Var.B();
            } else {
                i15 = iB3;
                iB4 = 0;
            }
            int i18 = i17;
            long jO2 = r1.o2((((long) iB4) + j13) - j11, 1000000L, j12, RoundingMode.DOWN);
            jArr2[i18] = jO2;
            if (!a0Var.f56045r) {
                jArr2[i18] = jO2 + cVar.f56173d.f56113i;
            }
            iArr[i18] = i14;
            zArr[i18] = ((i15 >> 16) & 1) == 0 && (!z10 || i18 == 0);
            j13 += (long) iB;
            i17 = i18 + 1;
            i16 = i13;
            z17 = z10;
        }
        int i19 = i16;
        a0Var.f56044q = j13;
        return i19;
    }

    private static void P(d.b bVar, c cVar, int i10) throws ParserException {
        List list = bVar.f49593c2;
        int size = list.size();
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            d.c cVar2 = (d.c) list.get(i13);
            if (cVar2.f49591a == 1953658222) {
                s0 s0Var = cVar2.f49595b2;
                s0Var.j0(12);
                int iY = s0Var.Y();
                if (iY > 0) {
                    i12 += iY;
                    i11++;
                }
            }
        }
        cVar.f56177h = 0;
        cVar.f56176g = 0;
        cVar.f56175f = 0;
        cVar.f56171b.e(i11, i12);
        int i14 = 0;
        int iO = 0;
        for (int i15 = 0; i15 < size; i15++) {
            d.c cVar3 = (d.c) list.get(i15);
            if (cVar3.f49591a == 1953658222) {
                iO = O(cVar, i14, i10, cVar3.f49595b2, iO);
                i14++;
            }
        }
    }

    private static void Q(s0 s0Var, a0 a0Var, byte[] bArr) throws ParserException {
        s0Var.j0(8);
        s0Var.w(bArr, 0, 16);
        if (Arrays.equals(bArr, f56135d0)) {
            H(s0Var, 16, a0Var);
        }
    }

    private void R(long j10) throws ParserException {
        while (!this.f56156q.isEmpty() && this.f56156q.peek().f49592b2 == j10) {
            w(this.f56156q.pop());
        }
        m();
    }

    private boolean S(androidx.media3.extractor.t tVar) throws IOException {
        if (this.f56165z == 0) {
            if (!tVar.e(this.f56155p.f(), 0, 8, true)) {
                return false;
            }
            this.f56165z = 8;
            this.f56155p.j0(0);
            this.f56164y = this.f56155p.W();
            this.f56163x = this.f56155p.B();
        }
        long j10 = this.f56164y;
        if (j10 == 1) {
            tVar.readFully(this.f56155p.f(), 8, 8);
            this.f56165z += 8;
            this.f56164y = this.f56155p.b0();
        } else if (j10 == 0) {
            long length = tVar.getLength();
            if (length == -1 && !this.f56156q.isEmpty()) {
                length = this.f56156q.peek().f49592b2;
            }
            if (length != -1) {
                this.f56164y = (length - tVar.getPosition()) + ((long) this.f56165z);
            }
        }
        long j11 = this.f56164y;
        int i10 = this.f56165z;
        if (j11 < i10) {
            if (this.f56163x != 1718773093 || i10 != 8) {
                throw ParserException.f("Atom size less than header length (unsupported).");
            }
            this.f56164y = i10;
        }
        if (this.R != -1) {
            if (this.f56163x == 1936286840) {
                this.f56152m.f0((int) this.f56164y);
                System.arraycopy(this.f56155p.f(), 0, this.f56152m.f(), 0, 8);
                tVar.readFully(this.f56152m.f(), 8, (int) (this.f56164y - ((long) this.f56165z)));
                this.f56160u.a((androidx.media3.extractor.g) J(this.f56152m, tVar.p()).second);
            } else {
                tVar.d((int) (this.f56164y - ((long) i10)), true);
            }
            m();
            return true;
        }
        long position = tVar.getPosition() - ((long) this.f56165z);
        int i11 = this.f56163x;
        if ((i11 == 1836019558 || i11 == 1835295092) && !this.P) {
            this.M.t(new s0.b(this.E, position));
            this.P = true;
        }
        if (this.f56163x == 1836019558) {
            int size = this.f56147h.size();
            for (int i12 = 0; i12 < size; i12++) {
                a0 a0Var = this.f56147h.valueAt(i12).f56171b;
                a0Var.f56029b = position;
                a0Var.f56031d = position;
                a0Var.f56030c = position;
            }
        }
        int i13 = this.f56163x;
        if (i13 == 1835295092) {
            this.G = null;
            this.B = position + this.f56164y;
            this.f56162w = 2;
            return true;
        }
        if (W(i13)) {
            long position2 = tVar.getPosition();
            long j12 = this.f56164y;
            long j13 = (position2 + j12) - 8;
            if (j12 != this.f56165z && this.f56163x == 1835365473) {
                t(tVar);
            }
            this.f56156q.push(new d.b(this.f56163x, j13));
            if (this.f56164y == this.f56165z) {
                R(j13);
            } else {
                m();
            }
        } else if (X(this.f56163x)) {
            if (this.f56165z != 8) {
                throw ParserException.f("Leaf atom defines extended atom size (unsupported).");
            }
            if (this.f56164y > 2147483647L) {
                throw ParserException.f("Leaf atom with length > 2147483647 (unsupported).");
            }
            androidx.media3.common.util.s0 s0Var = new androidx.media3.common.util.s0((int) this.f56164y);
            System.arraycopy(this.f56155p.f(), 0, s0Var.f(), 0, 8);
            this.A = s0Var;
            this.f56162w = 1;
        } else {
            if (this.f56164y > 2147483647L) {
                throw ParserException.f("Skipping atom with length > 2147483647 (unsupported).");
            }
            this.A = null;
            this.f56162w = 1;
        }
        return true;
    }

    private void T(androidx.media3.extractor.t tVar) throws IOException {
        int i10 = (int) (this.f56164y - ((long) this.f56165z));
        androidx.media3.common.util.s0 s0Var = this.A;
        if (s0Var != null) {
            tVar.readFully(s0Var.f(), 8, i10);
            y(new d.c(this.f56163x, s0Var), tVar);
        } else {
            tVar.r(i10);
        }
        R(tVar.getPosition());
    }

    private void U(androidx.media3.extractor.t tVar) throws IOException {
        int size = this.f56147h.size();
        long j10 = Long.MAX_VALUE;
        c cVarValueAt = null;
        for (int i10 = 0; i10 < size; i10++) {
            a0 a0Var = this.f56147h.valueAt(i10).f56171b;
            if (a0Var.f56043p) {
                long j11 = a0Var.f56031d;
                if (j11 < j10) {
                    cVarValueAt = this.f56147h.valueAt(i10);
                    j10 = j11;
                }
            }
        }
        if (cVarValueAt == null) {
            this.f56162w = 3;
            return;
        }
        int position = (int) (j10 - tVar.getPosition());
        if (position < 0) {
            throw ParserException.a("Offset to encryption data was negative.", null);
        }
        tVar.r(position);
        cVarValueAt.f56171b.b(tVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean V(androidx.media3.extractor.t tVar) throws IOException {
        int iF;
        c cVarP = this.G;
        if (cVarP == null) {
            cVarP = p(this.f56147h);
            if (cVarP == null) {
                int position = (int) (this.B - tVar.getPosition());
                if (position < 0) {
                    throw ParserException.a("Offset to end of mdat was negative.", null);
                }
                tVar.r(position);
                m();
                return false;
            }
            int iD = (int) (cVarP.d() - tVar.getPosition());
            if (iD < 0) {
                androidx.media3.common.util.c0.n("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                iD = 0;
            }
            tVar.r(iD);
            this.G = cVarP;
        }
        if (this.f56162w == 3) {
            this.H = cVarP.f();
            this.K = !j(cVarP.f56173d.f56105a.f56298g);
            if (cVarP.f56175f < cVarP.f56178i) {
                tVar.r(this.H);
                cVarP.m();
                if (!cVarP.h()) {
                    this.G = null;
                }
                this.f56162w = 3;
                return true;
            }
            if (cVarP.f56173d.f56105a.f56299h == 1) {
                this.H -= 8;
                tVar.r(8);
            }
            if ("audio/ac4".equals(cVarP.f56173d.f56105a.f56298g.f48328p)) {
                this.I = cVarP.i(this.H, 7);
                androidx.media3.extractor.c.b(this.H, this.f56152m);
                cVarP.f56170a.b(this.f56152m, 7);
                this.I += 7;
            } else {
                this.I = cVarP.i(this.H, 0);
            }
            this.H += this.I;
            this.f56162w = 4;
            this.J = 0;
        }
        y yVar = cVarP.f56173d.f56105a;
        a1 a1Var = cVarP.f56170a;
        long jE = cVarP.e();
        c1 c1Var = this.f56153n;
        if (c1Var != null) {
            jE = c1Var.a(jE);
        }
        if (yVar.f56302k == 0) {
            while (true) {
                int i10 = this.I;
                int i11 = this.H;
                if (i10 >= i11) {
                    break;
                }
                this.I += a1Var.f(tVar, i11 - i10, false);
            }
        } else {
            byte[] bArrF = this.f56149j.f();
            bArrF[0] = 0;
            bArrF[1] = 0;
            bArrF[2] = 0;
            int i12 = 4 - yVar.f56302k;
            while (this.I < this.H) {
                int i13 = this.J;
                if (i13 != 0) {
                    if (this.L) {
                        this.f56150k.f0(i13);
                        tVar.readFully(this.f56150k.f(), 0, this.J);
                        a1Var.b(this.f56150k, this.J);
                        iF = this.J;
                        int iP = androidx.media3.container.h.P(this.f56150k.f(), this.f56150k.j());
                        this.f56150k.j0(0);
                        this.f56150k.i0(iP);
                        if (yVar.f56298g.f48330r != -1) {
                            int iF2 = this.f56158s.f();
                            int i14 = yVar.f56298g.f48330r;
                            if (iF2 != i14) {
                                this.f56158s.g(i14);
                            }
                        } else if (this.f56158s.f() != 0) {
                            this.f56158s.g(0);
                        }
                        this.f56158s.a(jE, this.f56150k);
                        if ((cVarP.c() & 4) != 0) {
                            this.f56158s.d();
                        }
                    } else {
                        iF = a1Var.f(tVar, i13, false);
                    }
                    this.I += iF;
                    this.J -= iF;
                } else if (this.O.length > 0 || !this.K) {
                    int iS = androidx.media3.container.h.s(yVar.f56298g);
                    if (yVar.f56302k + iS > this.H - this.I) {
                        iS = 0;
                    }
                    tVar.readFully(bArrF, i12, yVar.f56302k + iS);
                    this.f56149j.j0(0);
                    int iB = this.f56149j.B();
                    if (iB < 0) {
                        throw ParserException.a("Invalid NAL length", null);
                    }
                    this.J = iB - iS;
                    this.f56148i.j0(0);
                    a1Var.b(this.f56148i, 4);
                    this.I += 4;
                    this.H += i12;
                    this.L = this.O.length > 0 && iS > 0 && androidx.media3.container.h.q(yVar.f56298g, bArrF, 4);
                    a1Var.b(this.f56149j, iS);
                    this.I += iS;
                    if (iS > 0 && !this.K && androidx.media3.container.h.m(bArrF, 4, iS, yVar.f56298g)) {
                        this.K = true;
                    }
                }
            }
        }
        int iC = cVarP.c();
        if (!this.K) {
            iC |= 67108864;
        }
        int i15 = iC;
        z zVarG = cVarP.g();
        a1Var.g(jE, i15, this.H, 0, zVarG != null ? zVarG.f56307c : null);
        B(jE);
        if (!cVarP.h()) {
            this.G = null;
        }
        this.f56162w = 3;
        return true;
    }

    private static boolean W(int i10) {
        return i10 == 1836019574 || i10 == 1953653099 || i10 == 1835297121 || i10 == 1835626086 || i10 == 1937007212 || i10 == 1836019558 || i10 == 1953653094 || i10 == 1836475768 || i10 == 1701082227 || i10 == 1835365473;
    }

    private static boolean X(int i10) {
        return i10 == 1751411826 || i10 == 1835296868 || i10 == 1836476516 || i10 == 1936286840 || i10 == 1937011556 || i10 == 1937011827 || i10 == 1668576371 || i10 == 1937011555 || i10 == 1937011578 || i10 == 1937013298 || i10 == 1937007471 || i10 == 1668232756 || i10 == 1937011571 || i10 == 1952867444 || i10 == 1952868452 || i10 == 1953196132 || i10 == 1953654136 || i10 == 1953658222 || i10 == 1886614376 || i10 == 1935763834 || i10 == 1935763823 || i10 == 1936027235 || i10 == 1970628964 || i10 == 1935828848 || i10 == 1936158820 || i10 == 1701606260 || i10 == 1835362404 || i10 == 1701671783 || i10 == 1969517665 || i10 == 1801812339 || i10 == 1768715124;
    }

    public static /* synthetic */ androidx.media3.extractor.s[] g(q.a aVar) {
        return new androidx.media3.extractor.s[]{new i(aVar)};
    }

    public static /* synthetic */ androidx.media3.extractor.s[] h() {
        return new androidx.media3.extractor.s[]{new i(q.a.f56755a, 32)};
    }

    private boolean j(m0 m0Var) {
        return Objects.equals(m0Var.f48328p, "video/avc") ? (this.f56144e & 64) != 0 : Objects.equals(m0Var.f48328p, "video/hevc") && (this.f56144e & 128) != 0;
    }

    private static int k(int i10) throws ParserException {
        if (i10 >= 0) {
            return i10;
        }
        throw ParserException.a("Unexpected negative value: " + i10, null);
    }

    public static int l(int i10) {
        int i11 = (i10 & 1) != 0 ? 64 : 0;
        return (i10 & 2) != 0 ? i11 | 128 : i11;
    }

    private void m() {
        this.f56162w = 0;
        this.f56165z = 0;
    }

    private androidx.media3.extractor.mp4.c n(SparseArray<androidx.media3.extractor.mp4.c> sparseArray, int i10) {
        if (sparseArray.size() == 1) {
            return sparseArray.valueAt(0);
        }
        androidx.media3.extractor.mp4.c cVar = sparseArray.get(i10);
        cVar.getClass();
        return cVar;
    }

    @q0
    private static DrmInitData o(List<d.c> list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < size; i10++) {
            d.c cVar = list.get(i10);
            if (cVar.f49591a == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArrF = cVar.f49595b2.f();
                UUID uuidF = u.f(bArrF);
                if (uuidF == null) {
                    androidx.media3.common.util.c0.n("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new DrmInitData.SchemeData(uuidF, null, "video/mp4", bArrF));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new DrmInitData(arrayList);
    }

    @q0
    private static c p(SparseArray<c> sparseArray) {
        int size = sparseArray.size();
        c cVar = null;
        long j10 = Long.MAX_VALUE;
        for (int i10 = 0; i10 < size; i10++) {
            c cVarValueAt = sparseArray.valueAt(i10);
            if ((cVarValueAt.f56182m || cVarValueAt.f56175f != cVarValueAt.f56173d.f56106b) && (!cVarValueAt.f56182m || cVarValueAt.f56177h != cVarValueAt.f56171b.f56032e)) {
                long jD = cVarValueAt.d();
                if (jD < j10) {
                    cVar = cVarValueAt;
                    j10 = jD;
                }
            }
        }
        return cVar;
    }

    private void r() {
        int i10;
        a1[] a1VarArr = new a1[2];
        this.N = a1VarArr;
        a1 a1Var = this.f56159t;
        int i11 = 0;
        if (a1Var != null) {
            a1VarArr[0] = a1Var;
            i10 = 1;
        } else {
            i10 = 0;
        }
        int i12 = 100;
        if ((this.f56144e & 4) != 0) {
            a1VarArr[i10] = this.M.b(100, 5);
            i12 = 101;
            i10++;
        }
        a1[] a1VarArr2 = (a1[]) r1.T1(this.N, i10);
        this.N = a1VarArr2;
        for (a1 a1Var2 : a1VarArr2) {
            a1Var2.e(f56136e0);
        }
        this.O = new a1[this.f56146g.size()];
        while (i11 < this.O.length) {
            a1 a1VarB = this.M.b(i12, 3);
            a1VarB.e(this.f56146g.get(i11));
            this.O[i11] = a1VarB;
            i11++;
            i12++;
        }
    }

    private static boolean s(y yVar) {
        long[] jArr = yVar.f56300i;
        if (jArr != null && jArr.length == 1 && yVar.f56301j != null) {
            long j10 = jArr[0];
            if (j10 == 0 || r1.l2(j10, 1000000L, yVar.f56295d) + r1.o2(yVar.f56301j[0], 1000000L, yVar.f56294c, RoundingMode.DOWN) >= yVar.f56296e) {
                return true;
            }
        }
        return false;
    }

    private void t(androidx.media3.extractor.t tVar) throws IOException {
        this.f56152m.f0(8);
        tVar.j(this.f56152m.f(), 0, 8);
        androidx.media3.extractor.mp4.b.g(this.f56152m);
        tVar.r(this.f56152m.g());
        tVar.o();
    }

    public static androidx.media3.extractor.x v(final q.a aVar) {
        return new androidx.media3.extractor.x() { // from class: androidx.media3.extractor.mp4.g
            @Override // androidx.media3.extractor.x
            public final androidx.media3.extractor.s[] e() {
                return i.g(aVar);
            }
        };
    }

    private void w(d.b bVar) throws ParserException {
        int i10 = bVar.f49591a;
        if (i10 == 1836019574) {
            A(bVar);
        } else if (i10 == 1836019558) {
            z(bVar);
        } else {
            if (this.f56156q.isEmpty()) {
                return;
            }
            this.f56156q.peek().b(bVar);
        }
    }

    private void x(androidx.media3.common.util.s0 s0Var) {
        String strY;
        String strY2;
        long jO2;
        long jO22;
        long jW;
        long jA;
        if (this.N.length == 0) {
            return;
        }
        s0Var.j0(8);
        int iQ = androidx.media3.extractor.mp4.b.q(s0Var.B());
        if (iQ == 0) {
            strY = s0Var.y((char) 0);
            strY.getClass();
            strY2 = s0Var.y((char) 0);
            strY2.getClass();
            long jW2 = s0Var.W();
            long jW3 = s0Var.W();
            RoundingMode roundingMode = RoundingMode.DOWN;
            jO2 = r1.o2(jW3, 1000000L, jW2, roundingMode);
            long j10 = this.F;
            long j11 = j10 != -9223372036854775807L ? j10 + jO2 : -9223372036854775807L;
            jO22 = r1.o2(s0Var.W(), 1000L, jW2, roundingMode);
            jW = s0Var.W();
            jA = j11;
        } else {
            if (iQ != 1) {
                androidx.media3.common.audio.g.a("Skipping unsupported emsg version: ", iQ, "FragmentedMp4Extractor");
                return;
            }
            long jW4 = s0Var.W();
            long jB0 = s0Var.b0();
            RoundingMode roundingMode2 = RoundingMode.DOWN;
            jA = r1.o2(jB0, 1000000L, jW4, roundingMode2);
            long jO23 = r1.o2(s0Var.W(), 1000L, jW4, roundingMode2);
            long jW5 = s0Var.W();
            strY = s0Var.y((char) 0);
            strY.getClass();
            strY2 = s0Var.y((char) 0);
            strY2.getClass();
            jO22 = jO23;
            jW = jW5;
            jO2 = -9223372036854775807L;
        }
        String str = strY;
        String str2 = strY2;
        byte[] bArr = new byte[s0Var.a()];
        s0Var.w(bArr, 0, s0Var.a());
        androidx.media3.common.util.s0 s0Var2 = new androidx.media3.common.util.s0(this.f56154o.a(new androidx.media3.extractor.metadata.emsg.a(str, str2, jO22, jW, bArr)));
        int iA = s0Var2.a();
        for (a1 a1Var : this.N) {
            s0Var2.j0(0);
            a1Var.b(s0Var2, iA);
        }
        if (jA == -9223372036854775807L) {
            this.f56157r.addLast(new b(jO2, true, iA));
            this.C += iA;
            return;
        }
        if (!this.f56157r.isEmpty()) {
            this.f56157r.addLast(new b(jA, false, iA));
            this.C += iA;
            return;
        }
        c1 c1Var = this.f56153n;
        if (c1Var != null && !c1Var.g()) {
            this.f56157r.addLast(new b(jA, false, iA));
            this.C += iA;
            return;
        }
        c1 c1Var2 = this.f56153n;
        if (c1Var2 != null) {
            jA = c1Var2.a(jA);
        }
        long j12 = jA;
        for (a1 a1Var2 : this.N) {
            a1Var2.g(j12, 1, iA, 0, null);
        }
    }

    private void y(d.c cVar, androidx.media3.extractor.t tVar) throws IOException {
        if (!this.f56156q.isEmpty()) {
            this.f56156q.peek().c(cVar);
            return;
        }
        int i10 = cVar.f49591a;
        if (i10 != 1936286840) {
            if (i10 == 1701671783) {
                x(cVar.f49595b2);
                return;
            }
            return;
        }
        Pair<Long, androidx.media3.extractor.g> pairJ = J(cVar.f49595b2, tVar.getPosition());
        this.f56160u.a((androidx.media3.extractor.g) pairJ.second);
        this.F = ((Long) pairJ.first).longValue();
        if (!this.Q) {
            this.M.t(this.f56160u.d() == 1 ? (androidx.media3.extractor.s0) pairJ.second : this.f56160u.c());
            this.P = true;
        }
        if ((this.f56144e & 256) == 0 || this.Q || this.f56160u.d() <= 1) {
            return;
        }
        this.R = tVar.getPosition();
    }

    private void z(d.b bVar) throws ParserException {
        D(bVar, this.f56147h, this.f56145f != null, this.f56144e, this.f56151l);
        DrmInitData drmInitDataO = o(bVar.f49593c2);
        if (drmInitDataO != null) {
            int size = this.f56147h.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f56147h.valueAt(i10).n(drmInitDataO);
            }
        }
        if (this.D != -9223372036854775807L) {
            int size2 = this.f56147h.size();
            for (int i11 = 0; i11 < size2; i11++) {
                this.f56147h.valueAt(i11).l(this.D);
            }
            this.D = -9223372036854775807L;
        }
    }

    @Override // androidx.media3.extractor.s
    public void a(long j10, long j11) {
        int size = this.f56147h.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f56147h.valueAt(i10).k();
        }
        this.f56157r.clear();
        this.C = 0;
        this.f56158s.b();
        this.D = j11;
        this.f56156q.clear();
        m();
    }

    @Override // androidx.media3.extractor.s
    public int d(androidx.media3.extractor.t tVar, androidx.media3.extractor.q0 q0Var) throws IOException {
        while (true) {
            int i10 = this.f56162w;
            if (i10 != 0) {
                if (i10 == 1) {
                    T(tVar);
                } else if (i10 == 2) {
                    U(tVar);
                } else if (V(tVar)) {
                    return 0;
                }
            } else if (!S(tVar)) {
                long j10 = this.R;
                if (j10 == -1) {
                    this.f56158s.d();
                    return -1;
                }
                q0Var.f56481a = j10;
                this.R = -1L;
                this.M.t(this.f56160u.c());
                this.Q = true;
                return 1;
            }
        }
    }

    @Override // androidx.media3.extractor.s
    public boolean e(androidx.media3.extractor.t tVar) throws IOException {
        w0 w0VarB = x.b(tVar);
        this.f56161v = w0VarB != null ? k6.J(w0VarB) : k6.I();
        return w0VarB == null;
    }

    @Override // androidx.media3.extractor.s
    public void f(androidx.media3.extractor.u uVar) {
        this.M = (this.f56144e & 32) == 0 ? new androidx.media3.extractor.text.s(uVar, this.f56143d) : uVar;
        m();
        r();
        y yVar = this.f56145f;
        if (yVar != null) {
            m0.b bVarB = yVar.f56298g.b();
            bVarB.X(l.a(this.f56145f.f56298g));
            this.f56147h.put(0, new c(this.M.b(0, this.f56145f.f56293b), new b0(this.f56145f, new long[0], new int[0], 0, new long[0], new int[0], new int[0], false, 0L, 0), new androidx.media3.extractor.mp4.c(0, 0, 0, 0), bVarB.Q()));
            this.M.o();
        }
    }

    @Override // androidx.media3.extractor.s
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public k6<w0> c() {
        return this.f56161v;
    }

    @Override // androidx.media3.extractor.s
    public void release() {
    }

    @q0
    protected y u(@q0 y yVar) {
        return yVar;
    }

    public i(q.a aVar) {
        this(aVar, 0, null, null, k6.I(), null);
    }

    @Deprecated
    public i(int i10) {
        this(q.a.f56755a, i10 | 32, null, null, k6.I(), null);
    }

    public i(q.a aVar, int i10) {
        this(aVar, i10, null, null, k6.I(), null);
    }

    @Deprecated
    public i(int i10, @q0 c1 c1Var) {
        this(q.a.f56755a, i10 | 32, c1Var, null, k6.I(), null);
    }

    @Deprecated
    public i(int i10, @q0 c1 c1Var, @q0 y yVar) {
        this(q.a.f56755a, i10 | 32, c1Var, yVar, k6.I(), null);
    }

    @Deprecated
    public i(int i10, @q0 c1 c1Var, @q0 y yVar, List<m0> list) {
        this(q.a.f56755a, i10 | 32, c1Var, yVar, list, null);
    }

    @Deprecated
    public i(int i10, @q0 c1 c1Var, @q0 y yVar, List<m0> list, @q0 a1 a1Var) {
        this(q.a.f56755a, i10 | 32, c1Var, yVar, list, a1Var);
    }

    public i(q.a aVar, int i10, @q0 c1 c1Var, @q0 y yVar, List<m0> list, @q0 a1 a1Var) {
        this.f56143d = aVar;
        this.f56144e = i10;
        this.f56153n = c1Var;
        this.f56145f = yVar;
        this.f56146g = Collections.unmodifiableList(list);
        this.f56159t = a1Var;
        this.f56154o = new androidx.media3.extractor.metadata.emsg.c();
        this.f56155p = new androidx.media3.common.util.s0(16);
        this.f56148i = new androidx.media3.common.util.s0(androidx.media3.container.h.F);
        this.f56149j = new androidx.media3.common.util.s0(6);
        this.f56150k = new androidx.media3.common.util.s0();
        byte[] bArr = new byte[16];
        this.f56151l = bArr;
        this.f56152m = new androidx.media3.common.util.s0(bArr);
        this.f56156q = new ArrayDeque<>();
        this.f56157r = new ArrayDeque<>();
        this.f56147h = new SparseArray<>();
        this.f56161v = k6.I();
        this.E = -9223372036854775807L;
        this.D = -9223372036854775807L;
        this.F = -9223372036854775807L;
        this.M = androidx.media3.extractor.u.f57744d1;
        this.N = new a1[0];
        this.O = new a1[0];
        this.f56158s = new androidx.media3.container.m(new m.b() { // from class: androidx.media3.extractor.mp4.h
            @Override // androidx.media3.container.m.b
            public final void a(long j10, androidx.media3.common.util.s0 s0Var) {
                androidx.media3.extractor.f.a(j10, s0Var, this.f56131a.O);
            }
        });
        this.f56160u = new androidx.media3.extractor.h();
        this.R = -1L;
    }
}