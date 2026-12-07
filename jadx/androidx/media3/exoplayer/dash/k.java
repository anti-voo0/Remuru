package androidx.media3.exoplayer.dash;

import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.q0;
import androidx.compose.material3.ob;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.i1;
import androidx.media3.common.util.r1;
import androidx.media3.datasource.HttpDataSource;
import androidx.media3.datasource.m1;
import androidx.media3.datasource.o;
import androidx.media3.exoplayer.analytics.j4;
import androidx.media3.exoplayer.dash.c;
import androidx.media3.exoplayer.dash.m;
import androidx.media3.exoplayer.o5;
import androidx.media3.exoplayer.source.BehindLiveWindowException;
import androidx.media3.exoplayer.source.chunk.d;
import androidx.media3.exoplayer.source.chunk.g;
import androidx.media3.exoplayer.source.chunk.s;
import androidx.media3.exoplayer.trackselection.v;
import androidx.media3.exoplayer.upstream.h;
import androidx.media3.exoplayer.upstream.m;
import androidx.media3.exoplayer.w3;
import androidx.media3.extractor.text.q;
import com.google.common.collect.m6;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: DefaultDashChunkSource.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public class k implements androidx.media3.exoplayer.dash.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.media3.exoplayer.upstream.o f51425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.media3.exoplayer.dash.b f51426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int[] f51427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f51428d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final androidx.media3.datasource.o f51429e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f51430f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f51431g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @q0
    private final m.c f51432h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @q0
    private final androidx.media3.exoplayer.upstream.f f51433i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final b[] f51434j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private v f51435k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private androidx.media3.exoplayer.dash.manifest.c f51436l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f51437m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @q0
    private IOException f51438n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f51439o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f51440p = -9223372036854775807L;

    /* JADX INFO: compiled from: DefaultDashChunkSource.java */
    public static final class a implements c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final o.a f51441a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f51442b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final g.a f51443c;

        public a(o.a aVar) {
            this(aVar, 1);
        }

        @Override // androidx.media3.exoplayer.dash.c.a
        @y5.a
        public c.a a(q.a aVar) {
            this.f51443c.a(aVar);
            return this;
        }

        @Override // androidx.media3.exoplayer.dash.c.a
        @y5.a
        public c.a b(int i10) {
            this.f51443c.b(i10);
            return this;
        }

        @Override // androidx.media3.exoplayer.dash.c.a
        @y5.a
        public c.a c(boolean z10) {
            this.f51443c.c(z10);
            return this;
        }

        @Override // androidx.media3.exoplayer.dash.c.a
        public m0 d(m0 m0Var) {
            return this.f51443c.d(m0Var);
        }

        @Override // androidx.media3.exoplayer.dash.c.a
        public androidx.media3.exoplayer.dash.c e(androidx.media3.exoplayer.upstream.o oVar, androidx.media3.exoplayer.dash.manifest.c cVar, androidx.media3.exoplayer.dash.b bVar, int i10, int[] iArr, v vVar, int i11, long j10, boolean z10, List<m0> list, @q0 m.c cVar2, @q0 m1 m1Var, j4 j4Var, @q0 androidx.media3.exoplayer.upstream.f fVar) {
            androidx.media3.datasource.o oVarA = this.f51441a.a();
            if (m1Var != null) {
                oVarA.k(m1Var);
            }
            return new k(this.f51443c, oVar, cVar, bVar, i10, iArr, vVar, i11, oVarA, j10, this.f51442b, z10, list, cVar2, j4Var, fVar);
        }

        @y5.a
        public a f(boolean z10) {
            this.f51443c.c(z10);
            return this;
        }

        @y5.a
        public a g(int i10) {
            this.f51443c.b(i10);
            return this;
        }

        @y5.a
        public a h(q.a aVar) {
            this.f51443c.a(aVar);
            return this;
        }

        public a(o.a aVar, int i10) {
            this(new d.c(), aVar, i10);
        }

        public a(g.a aVar, o.a aVar2, int i10) {
            this.f51443c = aVar;
            this.f51441a = aVar2;
            this.f51442b = i10;
        }
    }

    /* JADX INFO: compiled from: DefaultDashChunkSource.java */
    protected static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @q0
        final androidx.media3.exoplayer.source.chunk.g f51444a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final androidx.media3.exoplayer.dash.manifest.j f51445b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final androidx.media3.exoplayer.dash.manifest.b f51446c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @q0
        public final h f51447d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final long f51448e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f51449f;

        b(long j10, androidx.media3.exoplayer.dash.manifest.j jVar, androidx.media3.exoplayer.dash.manifest.b bVar, @q0 androidx.media3.exoplayer.source.chunk.g gVar, long j11, @q0 h hVar) {
            this.f51448e = j10;
            this.f51445b = jVar;
            this.f51446c = bVar;
            this.f51449f = j11;
            this.f51444a = gVar;
            this.f51447d = hVar;
        }

        @androidx.annotation.j
        b b(long j10, androidx.media3.exoplayer.dash.manifest.j jVar) throws BehindLiveWindowException {
            long jE;
            long jE2;
            h hVarL = this.f51445b.l();
            h hVarL2 = jVar.l();
            if (hVarL == null) {
                return new b(j10, jVar, this.f51446c, this.f51444a, this.f51449f, hVarL);
            }
            if (!hVarL.i()) {
                return new b(j10, jVar, this.f51446c, this.f51444a, this.f51449f, hVarL2);
            }
            long jF = hVarL.f(j10);
            if (jF == 0) {
                return new b(j10, jVar, this.f51446c, this.f51444a, this.f51449f, hVarL2);
            }
            hVarL2.getClass();
            long jG = hVarL.g();
            long jA = hVarL.a(jG);
            long j11 = jF + jG;
            long j12 = j11 - 1;
            long jB = hVarL.b(j12, j10) + hVarL.a(j12);
            long jG2 = hVarL2.g();
            long jA2 = hVarL2.a(jG2);
            long j13 = this.f51449f;
            if (jB == jA2) {
                jE = j11 - jG2;
            } else {
                if (jB < jA2) {
                    throw new BehindLiveWindowException();
                }
                if (jA2 < jA) {
                    jE2 = j13 - (hVarL2.e(jA, j10) - jG);
                    return new b(j10, jVar, this.f51446c, this.f51444a, jE2, hVarL2);
                }
                jE = hVarL.e(jA2, j10) - jG2;
            }
            jE2 = jE + j13;
            return new b(j10, jVar, this.f51446c, this.f51444a, jE2, hVarL2);
        }

        @androidx.annotation.j
        b c(h hVar) {
            return new b(this.f51448e, this.f51445b, this.f51446c, this.f51444a, this.f51449f, hVar);
        }

        @androidx.annotation.j
        b d(androidx.media3.exoplayer.dash.manifest.b bVar) {
            return new b(this.f51448e, this.f51445b, bVar, this.f51444a, this.f51449f, this.f51447d);
        }

        public long e(long j10) {
            h hVar = this.f51447d;
            hVar.getClass();
            return hVar.c(this.f51448e, j10) + this.f51449f;
        }

        public long f() {
            h hVar = this.f51447d;
            hVar.getClass();
            return hVar.g() + this.f51449f;
        }

        public long g(long j10) {
            long jE = e(j10);
            h hVar = this.f51447d;
            hVar.getClass();
            return (hVar.j(this.f51448e, j10) + jE) - 1;
        }

        public long h() {
            h hVar = this.f51447d;
            hVar.getClass();
            return hVar.f(this.f51448e);
        }

        public long i(long j10) {
            long jK = k(j10);
            h hVar = this.f51447d;
            hVar.getClass();
            return hVar.b(j10 - this.f51449f, this.f51448e) + jK;
        }

        public long j(long j10) {
            h hVar = this.f51447d;
            hVar.getClass();
            return hVar.e(j10, this.f51448e) + this.f51449f;
        }

        public long k(long j10) {
            h hVar = this.f51447d;
            hVar.getClass();
            return hVar.a(j10 - this.f51449f);
        }

        public androidx.media3.exoplayer.dash.manifest.i l(long j10) {
            h hVar = this.f51447d;
            hVar.getClass();
            return hVar.h(j10 - this.f51449f);
        }

        public boolean m(long j10, long j11) {
            h hVar = this.f51447d;
            hVar.getClass();
            return hVar.i() || j11 == -9223372036854775807L || i(j10) <= j11;
        }
    }

    /* JADX INFO: compiled from: DefaultDashChunkSource.java */
    protected static final class c extends androidx.media3.exoplayer.source.chunk.b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final b f51450e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f51451f;

        public c(b bVar, long j10, long j11, long j12) {
            super(j10, j11);
            this.f51450e = bVar;
            this.f51451f = j12;
        }

        @Override // androidx.media3.exoplayer.source.chunk.o
        public long a() {
            e();
            return this.f51450e.i(f());
        }

        @Override // androidx.media3.exoplayer.source.chunk.o
        public long c() {
            e();
            return this.f51450e.k(f());
        }

        @Override // androidx.media3.exoplayer.source.chunk.o
        public androidx.media3.datasource.v d() {
            e();
            long jF = f();
            androidx.media3.exoplayer.dash.manifest.i iVarL = this.f51450e.l(jF);
            int i10 = this.f51450e.m(jF, this.f51451f) ? 0 : 8;
            b bVar = this.f51450e;
            return i.c(bVar.f51445b, bVar.f51446c.f51488a, iVarL, i10, m6.r());
        }
    }

    public k(g.a aVar, androidx.media3.exoplayer.upstream.o oVar, androidx.media3.exoplayer.dash.manifest.c cVar, androidx.media3.exoplayer.dash.b bVar, int i10, int[] iArr, v vVar, int i11, androidx.media3.datasource.o oVar2, long j10, int i12, boolean z10, List<m0> list, @q0 m.c cVar2, j4 j4Var, @q0 androidx.media3.exoplayer.upstream.f fVar) {
        this.f51425a = oVar;
        this.f51436l = cVar;
        this.f51426b = bVar;
        this.f51427c = iArr;
        this.f51435k = vVar;
        int i13 = i11;
        this.f51428d = i13;
        this.f51429e = oVar2;
        this.f51437m = i10;
        this.f51430f = j10;
        this.f51431g = i12;
        m.c cVar3 = cVar2;
        this.f51432h = cVar3;
        this.f51433i = fVar;
        long jG = cVar.g(i10);
        ArrayList<androidx.media3.exoplayer.dash.manifest.j> arrayListN = n();
        this.f51434j = new b[vVar.length()];
        int i14 = 0;
        while (i14 < this.f51434j.length) {
            androidx.media3.exoplayer.dash.manifest.j jVar = arrayListN.get(vVar.d(i14));
            androidx.media3.exoplayer.dash.manifest.b bVarJ = bVar.j(jVar.f51546d);
            b[] bVarArr = this.f51434j;
            androidx.media3.exoplayer.dash.manifest.b bVar2 = bVarJ == null ? jVar.f51546d.get(0) : bVarJ;
            androidx.media3.exoplayer.source.chunk.g gVarE = aVar.e(i13, jVar.f51545c, z10, list, cVar3, j4Var);
            long j11 = jG;
            int i15 = i14;
            bVarArr[i15] = new b(j11, jVar, bVar2, gVarE, 0L, jVar.l());
            i14 = i15 + 1;
            i13 = i11;
            jG = j11;
            cVar3 = cVar2;
        }
    }

    private m.a j(v vVar, List<androidx.media3.exoplayer.dash.manifest.b> list) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int length = vVar.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            if (vVar.b(i11, jElapsedRealtime)) {
                i10++;
            }
        }
        int iF = androidx.media3.exoplayer.dash.b.f(list);
        return new m.a(iF, iF - this.f51426b.g(list), length, i10);
    }

    private long k(long j10, long j11) {
        if (!this.f51436l.f51495d || this.f51434j[0].h() == 0) {
            return -9223372036854775807L;
        }
        return Math.max(0L, Math.min(m(j10), this.f51434j[0].i(this.f51434j[0].g(j10))) - j11);
    }

    @q0
    private Pair<String, String> l(long j10, androidx.media3.exoplayer.dash.manifest.i iVar, b bVar) {
        long j11 = j10 + 1;
        if (j11 >= bVar.h()) {
            return null;
        }
        androidx.media3.exoplayer.dash.manifest.i iVarL = bVar.l(j11);
        String strA = i1.a(iVar.b(bVar.f51446c.f51488a), iVarL.b(bVar.f51446c.f51488a));
        String strA2 = android.support.v4.media.session.b.a(new StringBuilder(), iVarL.f51539a, "-");
        if (iVarL.f51540b != -1) {
            StringBuilder sbA = ob.a(strA2);
            sbA.append(iVarL.f51539a + iVarL.f51540b);
            strA2 = sbA.toString();
        }
        return new Pair<>(strA, strA2);
    }

    private long m(long j10) {
        androidx.media3.exoplayer.dash.manifest.c cVar = this.f51436l;
        long j11 = cVar.f51492a;
        if (j11 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return j10 - r1.N1(j11 + cVar.d(this.f51437m).f51530b);
    }

    @xc.m({"manifest", "adaptationSetIndices"})
    private ArrayList<androidx.media3.exoplayer.dash.manifest.j> n() {
        List<androidx.media3.exoplayer.dash.manifest.a> list = this.f51436l.d(this.f51437m).f51531c;
        ArrayList<androidx.media3.exoplayer.dash.manifest.j> arrayList = new ArrayList<>();
        for (int i10 : this.f51427c) {
            arrayList.addAll(list.get(i10).f51481c);
        }
        return arrayList;
    }

    private long o(b bVar, @q0 androidx.media3.exoplayer.source.chunk.n nVar, long j10, long j11, long j12) {
        return nVar != null ? nVar.g() : r1.y(bVar.j(j10), j11, j12);
    }

    private b r(int i10) {
        b bVar = this.f51434j[i10];
        androidx.media3.exoplayer.dash.manifest.b bVarJ = this.f51426b.j(bVar.f51445b.f51546d);
        if (bVarJ == null || bVarJ.equals(bVar.f51446c)) {
            return bVar;
        }
        b bVarD = bVar.d(bVarJ);
        this.f51434j[i10] = bVarD;
        return bVarD;
    }

    @Override // androidx.media3.exoplayer.source.chunk.j
    public boolean a(androidx.media3.exoplayer.source.chunk.f fVar, boolean z10, m.d dVar, androidx.media3.exoplayer.upstream.m mVar) {
        m.b bVarB;
        if (!z10) {
            return false;
        }
        m.c cVar = this.f51432h;
        if (cVar == null || !cVar.k(fVar)) {
            if (!this.f51436l.f51495d && (fVar instanceof androidx.media3.exoplayer.source.chunk.n)) {
                IOException iOException = dVar.f54425c;
                if ((iOException instanceof HttpDataSource.InvalidResponseCodeException) && ((HttpDataSource.InvalidResponseCodeException) iOException).f49801h == 404) {
                    b bVar = this.f51434j[this.f51435k.p(fVar.f53059d)];
                    long jH = bVar.h();
                    if (jH != -1 && jH != 0) {
                        if (((androidx.media3.exoplayer.source.chunk.n) fVar).g() > (bVar.f() + jH) - 1) {
                            this.f51439o = true;
                            return true;
                        }
                    }
                }
            }
            b bVar2 = this.f51434j[this.f51435k.p(fVar.f53059d)];
            androidx.media3.exoplayer.dash.manifest.b bVarJ = this.f51426b.j(bVar2.f51445b.f51546d);
            if (bVarJ == null || bVar2.f51446c.equals(bVarJ)) {
                m.a aVarJ = j(this.f51435k, bVar2.f51445b.f51546d);
                if ((!aVarJ.a(2) && !aVarJ.a(1)) || (bVarB = mVar.b(aVarJ, dVar)) == null || !aVarJ.a(bVarB.f54421a)) {
                    return false;
                }
                int i10 = bVarB.f54421a;
                if (i10 == 2) {
                    v vVar = this.f51435k;
                    return vVar.f(vVar.p(fVar.f53059d), bVarB.f54422b);
                }
                if (i10 != 1) {
                    return false;
                }
                this.f51426b.e(bVar2.f51446c, bVarB.f54422b);
                return true;
            }
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.source.chunk.j
    public void b() throws IOException {
        IOException iOException = this.f51438n;
        if (iOException != null) {
            throw iOException;
        }
        this.f51425a.b();
    }

    @Override // androidx.media3.exoplayer.source.chunk.j
    public long c(long j10, o5 o5Var) {
        long j11 = j10;
        b[] bVarArr = this.f51434j;
        int length = bVarArr.length;
        int i10 = 0;
        while (i10 < length) {
            b bVar = bVarArr[i10];
            if (bVar.f51447d != null) {
                long jH = bVar.h();
                if (jH != 0) {
                    long j12 = bVar.j(j11);
                    long jK = bVar.k(j12);
                    return o5Var.a(j11, jK, (jK >= j11 || (jH != -1 && j12 >= (bVar.f() + jH) - 1)) ? jK : bVar.k(j12 + 1));
                }
            }
            i10++;
            j11 = j10;
        }
        return j10;
    }

    @Override // androidx.media3.exoplayer.source.chunk.j
    public void d(androidx.media3.exoplayer.source.chunk.f fVar) {
        if (fVar instanceof androidx.media3.exoplayer.source.chunk.m) {
            int iP = this.f51435k.p(((androidx.media3.exoplayer.source.chunk.m) fVar).f53059d);
            b bVar = this.f51434j[iP];
            if (bVar.f51447d == null) {
                androidx.media3.exoplayer.source.chunk.g gVar = bVar.f51444a;
                gVar.getClass();
                androidx.media3.extractor.g gVarC = gVar.c();
                if (gVarC != null) {
                    this.f51434j[iP] = bVar.c(new j(gVarC, bVar.f51445b.f51547e));
                }
            }
        }
        m.c cVar = this.f51432h;
        if (cVar != null) {
            cVar.j(fVar);
        }
    }

    @Override // androidx.media3.exoplayer.source.chunk.j
    public void e(w3 w3Var, long j10, List<? extends androidx.media3.exoplayer.source.chunk.n> list, androidx.media3.exoplayer.source.chunk.h hVar) {
        h.f fVar;
        int i10;
        androidx.media3.exoplayer.source.chunk.o[] oVarArr;
        boolean z10;
        int i11;
        k kVar;
        androidx.media3.exoplayer.source.chunk.n nVar;
        long j11;
        k kVar2 = this;
        if (kVar2.f51438n != null) {
            return;
        }
        long j12 = w3Var.f55035a;
        long j13 = j10 - j12;
        long jN1 = r1.N1(kVar2.f51436l.d(kVar2.f51437m).f51530b) + r1.N1(kVar2.f51436l.f51492a) + j10;
        m.c cVar = kVar2.f51432h;
        if (cVar == null || !m.this.j(jN1)) {
            long jN12 = r1.N1(r1.G0(kVar2.f51430f));
            long jM = kVar2.m(jN12);
            boolean z11 = true;
            androidx.media3.exoplayer.source.chunk.n nVar2 = list.isEmpty() ? null : (androidx.media3.exoplayer.source.chunk.n) androidx.appcompat.view.menu.d.a(list, 1);
            int length = kVar2.f51435k.length();
            androidx.media3.exoplayer.source.chunk.o[] oVarArr2 = new androidx.media3.exoplayer.source.chunk.o[length];
            int i12 = 0;
            while (i12 < length) {
                b bVar = kVar2.f51434j[i12];
                if (bVar.f51447d == null) {
                    oVarArr2[i12] = androidx.media3.exoplayer.source.chunk.o.f53113a;
                    kVar = kVar2;
                    nVar = nVar2;
                    i10 = length;
                    oVarArr = oVarArr2;
                    z10 = z11;
                    j11 = jM;
                    i11 = i12;
                } else {
                    long jE = bVar.e(jN12);
                    long jG = bVar.g(jN12);
                    i10 = length;
                    oVarArr = oVarArr2;
                    z10 = z11;
                    i11 = i12;
                    long jO = kVar2.o(bVar, nVar2, j10, jE, jG);
                    kVar = kVar2;
                    nVar = nVar2;
                    if (jO < jE) {
                        oVarArr[i11] = androidx.media3.exoplayer.source.chunk.o.f53113a;
                        j11 = jM;
                    } else {
                        long j14 = jM;
                        j11 = j14;
                        oVarArr[i11] = new c(kVar.r(i11), jO, jG, j14);
                    }
                }
                i12 = i11 + 1;
                kVar2 = kVar;
                length = i10;
                oVarArr2 = oVarArr;
                z11 = z10;
                nVar2 = nVar;
                jM = j11;
            }
            k kVar3 = kVar2;
            androidx.media3.exoplayer.source.chunk.n nVar3 = nVar2;
            boolean z12 = z11;
            long j15 = jM;
            kVar3.f51435k.r(j12, j13, kVar3.k(jN12, j12), list, oVarArr2);
            int iC = kVar3.f51435k.c();
            if (kVar3.f51433i == null) {
                fVar = null;
            } else {
                h.f fVar2 = new h.f(kVar3.f51433i, "d");
                fVar2.n(kVar3.f51435k);
                fVar2.e(Math.max(0L, j13));
                fVar2.m(w3Var.f55036b);
                fVar2.i(kVar3.f51436l.f51495d);
                fVar2.g(w3Var.b(kVar3.f51440p));
                fVar2.h(list.isEmpty());
                fVar = fVar2;
            }
            kVar3.f51440p = SystemClock.elapsedRealtime();
            b bVarR = kVar3.r(iC);
            androidx.media3.exoplayer.source.chunk.g gVar = bVarR.f51444a;
            if (gVar != null) {
                androidx.media3.exoplayer.dash.manifest.j jVar = bVarR.f51445b;
                androidx.media3.exoplayer.dash.manifest.i iVarN = gVar.e() == null ? jVar.n() : null;
                androidx.media3.exoplayer.dash.manifest.i iVarM = bVarR.f51447d == null ? jVar.m() : null;
                if (iVarN != null || iVarM != null) {
                    hVar.f53065a = kVar3.p(bVarR, kVar3.f51429e, kVar3.f51435k.n(), kVar3.f51435k.v(), kVar3.f51435k.t(), iVarN, iVarM, fVar);
                    return;
                }
            }
            long j16 = bVarR.f51448e;
            androidx.media3.exoplayer.dash.manifest.c cVar2 = kVar3.f51436l;
            boolean z13 = (cVar2.f51495d && kVar3.f51437m == cVar2.e() + (-1)) ? z12 : false;
            boolean z14 = (z13 && j16 == -9223372036854775807L) ? false : z12;
            if (bVarR.h() == 0) {
                hVar.f53066b = z14;
                return;
            }
            long jE2 = bVarR.e(jN12);
            long jG2 = bVarR.g(jN12);
            if (z13) {
                long jI = bVarR.i(jG2);
                z14 &= (jI - bVarR.k(jG2)) + jI >= j16 ? z12 : false;
            }
            boolean z15 = z14;
            long jO2 = kVar3.o(bVarR, nVar3, j10, jE2, jG2);
            if (jO2 < jE2) {
                kVar3.f51438n = new BehindLiveWindowException();
                return;
            }
            if (jO2 > jG2 || (kVar3.f51439o && jO2 >= jG2)) {
                hVar.f53066b = z15;
                return;
            }
            if (z15 && bVarR.k(jO2) >= j16) {
                hVar.f53066b = z12;
                return;
            }
            int iMin = (int) Math.min(kVar3.f51431g, (jG2 - jO2) + 1);
            if (j16 != -9223372036854775807L) {
                while (iMin > 1 && bVarR.k((((long) iMin) + jO2) - 1) >= j16) {
                    iMin--;
                }
            }
            hVar.f53065a = kVar3.q(bVarR, kVar3.f51429e, kVar3.f51428d, kVar3.f51435k.n(), kVar3.f51435k.v(), kVar3.f51435k.t(), jO2, iMin, list.isEmpty() ? j10 : -9223372036854775807L, j15, fVar);
        }
    }

    @Override // androidx.media3.exoplayer.dash.c
    public void f(v vVar) {
        this.f51435k = vVar;
    }

    @Override // androidx.media3.exoplayer.source.chunk.j
    public int g(long j10, List<? extends androidx.media3.exoplayer.source.chunk.n> list) {
        return (this.f51438n != null || this.f51435k.length() < 2) ? list.size() : this.f51435k.l(j10, list);
    }

    @Override // androidx.media3.exoplayer.dash.c
    public void h(androidx.media3.exoplayer.dash.manifest.c cVar, int i10) {
        try {
            this.f51436l = cVar;
            this.f51437m = i10;
            long jG = cVar.g(i10);
            ArrayList<androidx.media3.exoplayer.dash.manifest.j> arrayListN = n();
            for (int i11 = 0; i11 < this.f51434j.length; i11++) {
                androidx.media3.exoplayer.dash.manifest.j jVar = arrayListN.get(this.f51435k.d(i11));
                b[] bVarArr = this.f51434j;
                bVarArr[i11] = bVarArr[i11].b(jG, jVar);
            }
        } catch (BehindLiveWindowException e10) {
            this.f51438n = e10;
        }
    }

    @Override // androidx.media3.exoplayer.source.chunk.j
    public boolean i(long j10, androidx.media3.exoplayer.source.chunk.f fVar, List<? extends androidx.media3.exoplayer.source.chunk.n> list) {
        if (this.f51438n != null) {
            return false;
        }
        return this.f51435k.j(j10, fVar, list);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    @xc.m({"#1.chunkExtractor"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected androidx.media3.exoplayer.source.chunk.f p(b bVar, androidx.media3.datasource.o oVar, m0 m0Var, int i10, @q0 Object obj, @q0 androidx.media3.exoplayer.dash.manifest.i iVar, @q0 androidx.media3.exoplayer.dash.manifest.i iVar2, @q0 h.f fVar) {
        androidx.media3.exoplayer.dash.manifest.j jVar = bVar.f51445b;
        if (iVar != null) {
            iVar2 = iVar.a(iVar2, bVar.f51446c.f51488a);
            if (iVar2 != null) {
            }
            androidx.media3.datasource.v vVarC = i.c(jVar, bVar.f51446c.f51488a, iVar, 0, m6.r());
            if (fVar != null) {
                fVar.l("i");
                vVarC = fVar.a().a(vVarC);
            }
            return new androidx.media3.exoplayer.source.chunk.m(oVar, vVarC, m0Var, i10, obj, bVar.f51444a);
        }
        iVar2.getClass();
        iVar = iVar2;
        androidx.media3.datasource.v vVarC2 = i.c(jVar, bVar.f51446c.f51488a, iVar, 0, m6.r());
        if (fVar != null) {
        }
        return new androidx.media3.exoplayer.source.chunk.m(oVar, vVarC2, m0Var, i10, obj, bVar.f51444a);
    }

    protected androidx.media3.exoplayer.source.chunk.f q(b bVar, androidx.media3.datasource.o oVar, int i10, m0 m0Var, int i11, @q0 Object obj, long j10, int i12, long j11, long j12, @q0 h.f fVar) {
        androidx.media3.exoplayer.dash.manifest.j jVar = bVar.f51445b;
        long jK = bVar.k(j10);
        androidx.media3.exoplayer.dash.manifest.i iVarL = bVar.l(j10);
        if (bVar.f51444a == null) {
            long jI = bVar.i(j10);
            androidx.media3.datasource.v vVarC = i.c(jVar, bVar.f51446c.f51488a, iVarL, bVar.m(j10, j12) ? 0 : 8, m6.r());
            if (fVar != null) {
                fVar.f(jI - jK);
                Pair<String, String> pairL = l(j10, iVarL, bVar);
                if (pairL != null) {
                    fVar.j((String) pairL.first);
                    fVar.k((String) pairL.second);
                }
                vVarC = fVar.a().a(vVarC);
            }
            return new s(oVar, vVarC, m0Var, i11, obj, jK, jI, j10, i10, m0Var);
        }
        int i13 = 1;
        int i14 = 1;
        while (i13 < i12) {
            androidx.media3.exoplayer.dash.manifest.i iVarA = iVarL.a(bVar.l(((long) i13) + j10), bVar.f51446c.f51488a);
            if (iVarA == null) {
                break;
            }
            i14++;
            i13++;
            iVarL = iVarA;
        }
        long j13 = (((long) i14) + j10) - 1;
        int i15 = i14;
        long jI2 = bVar.i(j13);
        long j14 = bVar.f51448e;
        if (j14 == -9223372036854775807L || j14 > jI2) {
            j14 = -9223372036854775807L;
        }
        androidx.media3.datasource.v vVarC2 = i.c(jVar, bVar.f51446c.f51488a, iVarL, bVar.m(j13, j12) ? 0 : 8, m6.r());
        if (fVar != null) {
            fVar.f(jI2 - jK);
            Pair<String, String> pairL2 = l(j10, iVarL, bVar);
            if (pairL2 != null) {
                fVar.j((String) pairL2.first);
                fVar.k((String) pairL2.second);
            }
            vVarC2 = fVar.a().a(vVarC2);
        }
        androidx.media3.datasource.v vVar = vVarC2;
        long j15 = -jVar.f51547e;
        if (androidx.media3.common.h1.t(m0Var.f48328p)) {
            j15 += jK;
        }
        return new androidx.media3.exoplayer.source.chunk.k(oVar, vVar, m0Var, i11, obj, jK, jI2, j11, j14, j10, i15, j15, bVar.f51444a);
    }

    @Override // androidx.media3.exoplayer.source.chunk.j
    public void release() {
        for (b bVar : this.f51434j) {
            androidx.media3.exoplayer.source.chunk.g gVar = bVar.f51444a;
            if (gVar != null) {
                gVar.release();
            }
        }
    }
}