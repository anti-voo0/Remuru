package androidx.media3.exoplayer.source.chunk;

import androidx.annotation.q0;
import androidx.compose.runtime.l2;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.drm.q;
import androidx.media3.exoplayer.o5;
import androidx.media3.exoplayer.s3;
import androidx.media3.exoplayer.source.a1;
import androidx.media3.exoplayer.source.c0;
import androidx.media3.exoplayer.source.chunk.j;
import androidx.media3.exoplayer.source.g0;
import androidx.media3.exoplayer.source.p1;
import androidx.media3.exoplayer.source.q1;
import androidx.media3.exoplayer.source.r1;
import androidx.media3.exoplayer.upstream.Loader;
import androidx.media3.exoplayer.upstream.m;
import androidx.media3.exoplayer.w3;
import com.google.common.base.j0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: ChunkSampleStream.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public class i<T extends j> implements q1, r1, Loader.b<f>, Loader.f {
    private static final String A = "ChunkSampleStream";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f53067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f53068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m0[] f53069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean[] f53070d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final T f53071e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final r1.a<i<T>> f53072f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a1.a f53073g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final androidx.media3.exoplayer.upstream.m f53074h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Loader f53075i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final h f53076j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final ArrayList<androidx.media3.exoplayer.source.chunk.a> f53077k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final List<androidx.media3.exoplayer.source.chunk.a> f53078l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final p1 f53079m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final p1[] f53080n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final c f53081o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @q0
    private f f53082p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private m0 f53083q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @q0
    private b<T> f53084r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f53085s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f53086t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f53087u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @q0
    private androidx.media3.exoplayer.source.chunk.a f53088v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f53089w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f53090x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f53091y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    boolean f53092z;

    /* JADX INFO: compiled from: ChunkSampleStream.java */
    public final class a implements q1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final i<T> f53093a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p1 f53094b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f53095c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f53096d;

        public a(i<T> iVar, p1 p1Var, int i10) {
            this.f53093a = iVar;
            this.f53094b = p1Var;
            this.f53095c = i10;
        }

        private void a() {
            if (this.f53096d) {
                return;
            }
            i.this.f53073g.j(i.this.f53068b[this.f53095c], i.this.f53069c[this.f53095c], 0, null, i.this.f53086t);
            this.f53096d = true;
        }

        @Override // androidx.media3.exoplayer.source.q1
        public void b() {
        }

        public void c() {
            j0.g0(i.this.f53070d[this.f53095c]);
            i.this.f53070d[this.f53095c] = false;
        }

        @Override // androidx.media3.exoplayer.source.q1
        public boolean isReady() {
            return !i.this.M() && this.f53094b.Q(i.this.f53092z);
        }

        @Override // androidx.media3.exoplayer.source.q1
        public int o(s3 s3Var, DecoderInputBuffer decoderInputBuffer, int i10) {
            if (i.this.M()) {
                return -3;
            }
            if (i.this.f53088v != null && i.this.f53088v.i(this.f53095c + 1) <= this.f53094b.H()) {
                return -3;
            }
            a();
            return this.f53094b.X(s3Var, decoderInputBuffer, i10, i.this.f53092z);
        }

        @Override // androidx.media3.exoplayer.source.q1
        public int r(long j10) throws Throwable {
            if (i.this.M()) {
                return 0;
            }
            int iJ = this.f53094b.J(j10, i.this.f53092z);
            if (i.this.f53088v != null) {
                iJ = Math.min(iJ, i.this.f53088v.i(this.f53095c + 1) - this.f53094b.H());
            }
            this.f53094b.k0(iJ);
            if (iJ > 0) {
                a();
            }
            return iJ;
        }
    }

    /* JADX INFO: compiled from: ChunkSampleStream.java */
    public interface b<T extends j> {
        void b(i<T> iVar);
    }

    public i(int i10, @q0 int[] iArr, @q0 m0[] m0VarArr, T t10, r1.a<i<T>> aVar, androidx.media3.exoplayer.upstream.b bVar, long j10, androidx.media3.exoplayer.drm.r rVar, q.a aVar2, androidx.media3.exoplayer.upstream.m mVar, a1.a aVar3, boolean z10, long j11, @q0 androidx.media3.exoplayer.util.c cVar) {
        this.f53067a = i10;
        iArr = iArr == null ? new int[0] : iArr;
        this.f53068b = iArr;
        this.f53069c = m0VarArr == null ? new m0[0] : m0VarArr;
        this.f53071e = t10;
        this.f53072f = aVar;
        this.f53073g = aVar3;
        this.f53074h = mVar;
        this.f53075i = cVar != null ? new Loader(cVar) : new Loader("ChunkSampleStream");
        this.f53076j = new h();
        ArrayList<androidx.media3.exoplayer.source.chunk.a> arrayList = new ArrayList<>();
        this.f53077k = arrayList;
        this.f53078l = Collections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.f53080n = new p1[length];
        this.f53070d = new boolean[length];
        int i11 = length + 1;
        int[] iArr2 = new int[i11];
        p1[] p1VarArr = new p1[i11];
        p1 p1VarN = p1.n(bVar, rVar, aVar2);
        this.f53079m = p1VarN;
        iArr2[0] = i10;
        p1VarArr[0] = p1VarN;
        int i12 = 0;
        while (i12 < length) {
            p1 p1VarO = p1.o(bVar);
            this.f53080n[i12] = p1VarO;
            int i13 = i12 + 1;
            p1VarArr[i13] = p1VarO;
            iArr2[i13] = this.f53068b[i12];
            i12 = i13;
        }
        this.f53081o = new c(iArr2, p1VarArr);
        this.f53085s = j10;
        this.f53086t = j10;
        this.f53089w = z10;
        if (!z10 || j11 == -9223372036854775807L) {
            return;
        }
        this.f53089w = false;
        this.f53090x = j11 < j10;
    }

    private void E(int i10) {
        int iMin = Math.min(U(i10, 0), this.f53087u);
        if (iMin > 0) {
            androidx.media3.common.util.r1.h2(this.f53077k, 0, iMin);
            this.f53087u -= iMin;
        }
    }

    private void F(int i10) {
        j0.g0(!this.f53075i.k());
        int size = this.f53077k.size();
        while (true) {
            if (i10 >= size) {
                i10 = -1;
                break;
            } else if (!K(i10)) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 == -1) {
            return;
        }
        long j10 = J().f53063h;
        androidx.media3.exoplayer.source.chunk.a aVarG = G(i10);
        if (this.f53077k.isEmpty()) {
            this.f53085s = this.f53086t;
        }
        this.f53092z = false;
        this.f53073g.B(this.f53067a, aVarG.f53062g, j10);
    }

    private androidx.media3.exoplayer.source.chunk.a G(int i10) {
        androidx.media3.exoplayer.source.chunk.a aVar = this.f53077k.get(i10);
        ArrayList<androidx.media3.exoplayer.source.chunk.a> arrayList = this.f53077k;
        androidx.media3.common.util.r1.h2(arrayList, i10, arrayList.size());
        this.f53087u = Math.max(this.f53087u, this.f53077k.size());
        int i11 = 0;
        this.f53079m.y(aVar.i(0));
        while (true) {
            p1[] p1VarArr = this.f53080n;
            if (i11 >= p1VarArr.length) {
                return aVar;
            }
            p1 p1Var = p1VarArr[i11];
            i11++;
            p1Var.y(aVar.i(i11));
        }
    }

    private androidx.media3.exoplayer.source.chunk.a J() {
        return (androidx.media3.exoplayer.source.chunk.a) l2.a(this.f53077k, 1);
    }

    private boolean K(int i10) {
        int iH;
        androidx.media3.exoplayer.source.chunk.a aVar = this.f53077k.get(i10);
        if (this.f53079m.H() > aVar.i(0)) {
            return true;
        }
        int i11 = 0;
        do {
            p1[] p1VarArr = this.f53080n;
            if (i11 >= p1VarArr.length) {
                return false;
            }
            iH = p1VarArr[i11].H();
            i11++;
        } while (iH <= aVar.i(i11));
        return true;
    }

    private boolean L(f fVar) {
        return fVar instanceof androidx.media3.exoplayer.source.chunk.a;
    }

    private void O() {
        int iU = U(this.f53079m.H(), this.f53087u - 1);
        while (true) {
            int i10 = this.f53087u;
            if (i10 > iU) {
                return;
            }
            this.f53087u = i10 + 1;
            P(i10);
        }
    }

    private void P(int i10) {
        androidx.media3.exoplayer.source.chunk.a aVar = this.f53077k.get(i10);
        m0 m0Var = aVar.f53059d;
        if (!m0Var.equals(this.f53083q)) {
            this.f53073g.j(this.f53067a, m0Var, aVar.f53060e, aVar.f53061f, aVar.f53062g);
        }
        this.f53083q = m0Var;
    }

    private int U(int i10, int i11) {
        do {
            i11++;
            if (i11 >= this.f53077k.size()) {
                return this.f53077k.size() - 1;
            }
        } while (this.f53077k.get(i11).i(0) <= i10);
        return i11 - 1;
    }

    private void X() {
        this.f53079m.b0(false);
        for (p1 p1Var : this.f53080n) {
            p1Var.b0(false);
        }
    }

    public boolean D() {
        try {
            return this.f53090x;
        } finally {
            this.f53090x = false;
        }
    }

    public void H(long j10) {
        j0.g0(!this.f53075i.k());
        if (M() || j10 == -9223372036854775807L || this.f53077k.isEmpty()) {
            return;
        }
        androidx.media3.exoplayer.source.chunk.a aVarJ = J();
        long j11 = aVarJ.f53023l;
        if (j11 == -9223372036854775807L) {
            j11 = aVarJ.f53063h;
        }
        if (j11 <= j10) {
            return;
        }
        long jE = this.f53079m.E();
        if (jE <= j10) {
            return;
        }
        this.f53079m.w(Math.max(j10, this.f53079m.F() + 1));
        for (p1 p1Var : this.f53080n) {
            p1Var.w(Math.max(j10, p1Var.F() + 1));
        }
        this.f53073g.B(this.f53067a, j10, jE);
    }

    public T I() {
        return this.f53071e;
    }

    boolean M() {
        return this.f53085s != -9223372036854775807L;
    }

    public boolean N() {
        return ((!this.f53089w && !this.f53090x) || this.f53092z || this.f53075i.j()) ? false : true;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.b
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public void q(f fVar, long j10, long j11, boolean z10) {
        this.f53082p = null;
        this.f53088v = null;
        c0 c0Var = new c0(fVar.f53056a, fVar.f53057b, fVar.f53064i.v(), fVar.f53064i.w(), j10, j11, fVar.f53064i.u());
        this.f53074h.getClass();
        this.f53073g.m(c0Var, fVar.f53058c, this.f53067a, fVar.f53059d, fVar.f53060e, fVar.f53061f, fVar.f53062g, fVar.f53063h);
        if (z10) {
            return;
        }
        if (M()) {
            X();
        } else if (fVar instanceof androidx.media3.exoplayer.source.chunk.a) {
            G(this.f53077k.size() - 1);
            if (this.f53077k.isEmpty()) {
                this.f53085s = this.f53086t;
            }
        }
        this.f53072f.m(this);
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.b
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public void w(f fVar, long j10, long j11) {
        this.f53082p = null;
        this.f53071e.d(fVar);
        c0 c0Var = new c0(fVar.f53056a, fVar.f53057b, fVar.f53064i.v(), fVar.f53064i.w(), j10, j11, fVar.f53064i.u());
        this.f53074h.getClass();
        this.f53073g.p(c0Var, fVar.f53058c, this.f53067a, fVar.f53059d, fVar.f53060e, fVar.f53061f, fVar.f53062g, fVar.f53063h);
        this.f53072f.m(this);
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.b
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public Loader.c h(f fVar, long j10, long j11, IOException iOException, int i10) {
        Loader.c cVarI;
        long jU = fVar.f53064i.u();
        boolean z10 = fVar instanceof androidx.media3.exoplayer.source.chunk.a;
        int size = this.f53077k.size() - 1;
        boolean z11 = (jU != 0 && z10 && K(size)) ? false : true;
        c0 c0Var = new c0(fVar.f53056a, fVar.f53057b, fVar.f53064i.v(), fVar.f53064i.w(), j10, j11, jU);
        m.d dVar = new m.d(c0Var, new g0(fVar.f53058c, this.f53067a, fVar.f53059d, fVar.f53060e, fVar.f53061f, androidx.media3.common.util.r1.Q2(fVar.f53062g), androidx.media3.common.util.r1.Q2(fVar.f53063h)), iOException, i10);
        if (!this.f53071e.a(fVar, z11, dVar, this.f53074h)) {
            cVarI = null;
        } else if (z11) {
            cVarI = Loader.f54079k;
            if (z10) {
                j0.g0(G(size) == fVar);
                if (this.f53077k.isEmpty()) {
                    this.f53085s = this.f53086t;
                }
            }
        } else {
            androidx.media3.common.util.c0.n("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
            cVarI = null;
        }
        if (cVarI == null) {
            long jC = this.f53074h.c(dVar);
            cVarI = jC != -9223372036854775807L ? Loader.i(false, jC) : Loader.f54080l;
        }
        boolean zC = cVarI.c();
        this.f53073g.r(c0Var, fVar.f53058c, this.f53067a, fVar.f53059d, fVar.f53060e, fVar.f53061f, fVar.f53062g, fVar.f53063h, iOException, !zC);
        if (!zC) {
            this.f53082p = null;
            this.f53074h.getClass();
            this.f53072f.m(this);
        }
        return cVarI;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.b
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public void n(f fVar, long j10, long j11, int i10) {
        this.f53073g.x(i10 == 0 ? new c0(fVar.f53056a, fVar.f53057b, j10) : new c0(fVar.f53056a, fVar.f53057b, fVar.f53064i.v(), fVar.f53064i.w(), j10, j11, fVar.f53064i.u()), fVar.f53058c, this.f53067a, fVar.f53059d, fVar.f53060e, fVar.f53061f, fVar.f53062g, fVar.f53063h, i10);
    }

    public void V() {
        W(null);
    }

    public void W(@q0 b<T> bVar) {
        this.f53084r = bVar;
        this.f53079m.W();
        for (p1 p1Var : this.f53080n) {
            p1Var.W();
        }
        this.f53075i.m(this);
    }

    public void Y(long j10) {
        androidx.media3.exoplayer.source.chunk.a aVar;
        boolean zE0;
        androidx.media3.exoplayer.source.chunk.a aVar2;
        this.f53086t = j10;
        int i10 = 0;
        this.f53089w = false;
        this.f53090x = false;
        if (M()) {
            this.f53085s = j10;
            return;
        }
        for (int i11 = 0; i11 < this.f53077k.size(); i11++) {
            aVar = this.f53077k.get(i11);
            long j11 = aVar.f53062g;
            if (j11 == j10 && aVar.f53022k == -9223372036854775807L) {
                break;
            } else {
                if (j11 > j10) {
                    break;
                }
            }
        }
        aVar = null;
        if (aVar != null) {
            zE0 = this.f53079m.d0(aVar.i(0));
        } else {
            long jG = g();
            zE0 = this.f53079m.e0(j10, jG == Long.MIN_VALUE || j10 < jG);
        }
        if (zE0 && (aVar2 = this.f53088v) != null && aVar2.i(0) <= this.f53079m.H()) {
            zE0 = false;
        }
        if (zE0) {
            this.f53087u = U(this.f53079m.H(), 0);
            p1[] p1VarArr = this.f53080n;
            int length = p1VarArr.length;
            while (i10 < length) {
                p1VarArr[i10].e0(j10, true);
                i10++;
            }
            return;
        }
        this.f53085s = j10;
        this.f53092z = false;
        this.f53077k.clear();
        this.f53087u = 0;
        if (!this.f53075i.k()) {
            this.f53075i.h();
            X();
            return;
        }
        this.f53079m.u();
        p1[] p1VarArr2 = this.f53080n;
        int length2 = p1VarArr2.length;
        while (i10 < length2) {
            p1VarArr2[i10].u();
            i10++;
        }
        this.f53075i.g();
    }

    public i<T>.a Z(long j10, int i10) throws Throwable {
        for (int i11 = 0; i11 < this.f53080n.length; i11++) {
            if (this.f53068b[i11] == i10) {
                j0.g0(!this.f53070d[i11]);
                this.f53070d[i11] = true;
                this.f53080n[i11].e0(j10, true);
                return new a(this, this.f53080n[i11], i11);
            }
        }
        throw new IllegalStateException();
    }

    @Override // androidx.media3.exoplayer.source.r1
    public boolean a() {
        return this.f53075i.k();
    }

    public void a0(long j10) {
        this.f53079m.f0(j10);
        for (p1 p1Var : this.f53080n) {
            p1Var.f0(j10);
        }
    }

    @Override // androidx.media3.exoplayer.source.q1
    public void b() throws IOException {
        this.f53075i.b();
        this.f53079m.S();
        if (this.f53075i.k()) {
            return;
        }
        this.f53071e.b();
    }

    public void b0(boolean z10) {
        this.f53091y = z10;
    }

    public long c(long j10, o5 o5Var) {
        return this.f53071e.c(j10, o5Var);
    }

    @Override // androidx.media3.exoplayer.source.r1
    public long d() {
        if (this.f53092z) {
            return Long.MIN_VALUE;
        }
        if (M()) {
            return this.f53085s;
        }
        long jMax = this.f53086t;
        androidx.media3.exoplayer.source.chunk.a aVarJ = J();
        if (!aVarJ.h()) {
            aVarJ = this.f53077k.size() > 1 ? (androidx.media3.exoplayer.source.chunk.a) l2.a(this.f53077k, 2) : null;
        }
        if (aVarJ != null) {
            jMax = Math.max(jMax, aVarJ.f53063h);
        }
        return Math.max(jMax, this.f53079m.E());
    }

    @Override // androidx.media3.exoplayer.source.r1
    public void e(long j10) {
        if (this.f53075i.j() || M()) {
            return;
        }
        if (!this.f53075i.k()) {
            int iG = this.f53071e.g(j10, this.f53078l);
            if (iG < this.f53077k.size()) {
                F(iG);
            }
            if (this.f53079m.N()) {
                this.f53092z = true;
                return;
            }
            return;
        }
        f fVar = this.f53082p;
        fVar.getClass();
        boolean z10 = fVar instanceof androidx.media3.exoplayer.source.chunk.a;
        if (!(z10 && K(this.f53077k.size() - 1)) && this.f53071e.i(j10, fVar, this.f53078l)) {
            this.f53075i.g();
            if (z10) {
                this.f53088v = (androidx.media3.exoplayer.source.chunk.a) fVar;
            }
        }
    }

    @Override // androidx.media3.exoplayer.source.r1
    public boolean f(w3 w3Var) {
        List<androidx.media3.exoplayer.source.chunk.a> list;
        long j10;
        if (!this.f53092z && !this.f53075i.k() && !this.f53075i.j()) {
            boolean zM = M();
            if (zM) {
                list = Collections.EMPTY_LIST;
                j10 = this.f53085s;
            } else {
                list = this.f53078l;
                j10 = J().f53063h;
            }
            this.f53071e.e(w3Var, j10, list, this.f53076j);
            h hVar = this.f53076j;
            boolean z10 = hVar.f53066b;
            f fVar = hVar.f53065a;
            hVar.a();
            if (z10) {
                this.f53085s = -9223372036854775807L;
                this.f53092z = true;
                return true;
            }
            if (fVar != null) {
                this.f53082p = fVar;
                if (fVar instanceof androidx.media3.exoplayer.source.chunk.a) {
                    androidx.media3.exoplayer.source.chunk.a aVar = (androidx.media3.exoplayer.source.chunk.a) fVar;
                    if (zM) {
                        long j11 = aVar.f53062g;
                        long j12 = this.f53085s;
                        if (j11 < j12) {
                            this.f53079m.h0(j12);
                            for (p1 p1Var : this.f53080n) {
                                p1Var.h0(this.f53085s);
                            }
                            this.f53090x = this.f53089w;
                        }
                        this.f53089w = false;
                        this.f53085s = -9223372036854775807L;
                    }
                    aVar.k(this.f53081o);
                    this.f53077k.add(aVar);
                } else if (fVar instanceof m) {
                    ((m) fVar).h(this.f53081o);
                }
                this.f53075i.n(fVar, this, this.f53074h.d(fVar.f53058c));
                return true;
            }
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.source.r1
    public long g() {
        if (M()) {
            return this.f53085s;
        }
        if (this.f53092z) {
            return Long.MIN_VALUE;
        }
        return J().f53063h;
    }

    @Override // androidx.media3.exoplayer.source.q1
    public boolean isReady() {
        return !M() && this.f53079m.Q(this.f53092z);
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.f
    public void m() {
        this.f53079m.Y();
        for (p1 p1Var : this.f53080n) {
            p1Var.Y();
        }
        this.f53071e.release();
        b<T> bVar = this.f53084r;
        if (bVar != null) {
            bVar.b(this);
        }
    }

    @Override // androidx.media3.exoplayer.source.q1
    public int o(s3 s3Var, DecoderInputBuffer decoderInputBuffer, int i10) {
        if (M() || N() || this.f53091y) {
            return -3;
        }
        androidx.media3.exoplayer.source.chunk.a aVar = this.f53088v;
        if (aVar != null && aVar.i(0) <= this.f53079m.H()) {
            return -3;
        }
        O();
        return this.f53079m.X(s3Var, decoderInputBuffer, i10, this.f53092z);
    }

    @Override // androidx.media3.exoplayer.source.q1
    public int r(long j10) throws Throwable {
        if (M() || N() || this.f53091y) {
            return 0;
        }
        int iJ = this.f53079m.J(j10, this.f53092z);
        androidx.media3.exoplayer.source.chunk.a aVar = this.f53088v;
        if (aVar != null) {
            iJ = Math.min(iJ, aVar.i(0) - this.f53079m.H());
        }
        this.f53079m.k0(iJ);
        O();
        return iJ;
    }

    public void x(long j10, boolean z10) {
        if (M()) {
            return;
        }
        int iC = this.f53079m.C();
        this.f53079m.t(j10, z10, true);
        int iC2 = this.f53079m.C();
        if (iC2 > iC) {
            long jD = this.f53079m.D();
            int i10 = 0;
            while (true) {
                p1[] p1VarArr = this.f53080n;
                if (i10 >= p1VarArr.length) {
                    break;
                }
                p1VarArr[i10].t(jD, z10, this.f53070d[i10]);
                i10++;
            }
        }
        E(iC2);
    }
}