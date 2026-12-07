package androidx.media3.exoplayer.source.chunk;

import android.util.SparseArray;
import androidx.media3.common.b0;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.exoplayer.analytics.j4;
import androidx.media3.exoplayer.source.chunk.g;
import androidx.media3.extractor.a1;
import androidx.media3.extractor.q0;
import androidx.media3.extractor.s0;
import androidx.media3.extractor.text.q;
import androidx.media3.extractor.u;
import com.google.common.base.j0;
import java.io.IOException;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: BundledChunkExtractor.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class d implements u, g {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Deprecated
    public static final c f53032k = new c();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final q0 f53033l = new q0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.media3.extractor.s f53034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f53035b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m0 f53036c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SparseArray<b> f53037d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final InterfaceC0448d f53038e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f53039f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.q0
    private g.b f53040g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f53041h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private s0 f53042i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private m0[] f53043j;

    /* JADX INFO: compiled from: BundledChunkExtractor.java */
    private static final class b implements a1 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f53044d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f53045e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @androidx.annotation.q0
        private final m0 f53046f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final androidx.media3.extractor.o f53047g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final InterfaceC0448d f53048h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public m0 f53049i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private a1 f53050j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f53051k;

        @Override // androidx.media3.extractor.a1
        public void a(androidx.media3.common.util.s0 s0Var, int i10, int i11) {
            a1 a1Var = this.f53050j;
            r1.o(a1Var);
            a1Var.b(s0Var, i10);
        }

        @Override // androidx.media3.extractor.a1
        public int d(b0 b0Var, int i10, boolean z10, int i11) throws IOException {
            a1 a1Var = this.f53050j;
            r1.o(a1Var);
            return a1Var.f(b0Var, i10, z10);
        }

        @Override // androidx.media3.extractor.a1
        public void e(m0 m0Var) {
            this.f53049i = this.f53048h.a(m0Var, this.f53046f);
            a1 a1Var = this.f53050j;
            r1.o(a1Var);
            a1Var.e(this.f53049i);
        }

        @Override // androidx.media3.extractor.a1
        public void g(long j10, int i10, int i11, int i12, @androidx.annotation.q0 a1.a aVar) {
            long j11 = this.f53051k;
            if (j11 != -9223372036854775807L && j10 >= j11) {
                this.f53050j = this.f53047g;
            }
            a1 a1Var = this.f53050j;
            r1.o(a1Var);
            a1Var.g(j10, i10, i11, i12, aVar);
        }

        public void h(@androidx.annotation.q0 g.b bVar, long j10) {
            if (bVar == null) {
                this.f53050j = this.f53047g;
                return;
            }
            this.f53051k = j10;
            a1 a1VarB = bVar.b(this.f53044d, this.f53045e);
            this.f53050j = a1VarB;
            m0 m0Var = this.f53049i;
            if (m0Var != null) {
                a1VarB.e(m0Var);
            }
        }

        private b(int i10, int i11, @androidx.annotation.q0 m0 m0Var, InterfaceC0448d interfaceC0448d) {
            this.f53044d = i10;
            this.f53045e = i11;
            this.f53046f = m0Var;
            this.f53047g = new androidx.media3.extractor.o();
            this.f53048h = interfaceC0448d;
        }
    }

    /* JADX INFO: compiled from: BundledChunkExtractor.java */
    public static final class c implements g.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f53053b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private q.a f53052a = new androidx.media3.extractor.text.g();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f53054c = 3;

        @Override // androidx.media3.exoplayer.source.chunk.g.a
        @y5.a
        public g.a a(q.a aVar) {
            aVar.getClass();
            this.f53052a = aVar;
            return this;
        }

        @Override // androidx.media3.exoplayer.source.chunk.g.a
        @y5.a
        public g.a b(int i10) {
            this.f53054c = i10;
            return this;
        }

        @Override // androidx.media3.exoplayer.source.chunk.g.a
        @y5.a
        public g.a c(boolean z10) {
            this.f53053b = z10;
            return this;
        }

        @Override // androidx.media3.exoplayer.source.chunk.g.a
        public m0 d(m0 m0Var) {
            String str;
            if (!this.f53053b || !this.f53052a.a(m0Var)) {
                return m0Var;
            }
            m0.b bVarB = m0Var.b();
            bVarB.A0("application/x-media3-cues");
            bVarB.Z(this.f53052a.b(m0Var));
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m0Var.f48328p);
            if (m0Var.f48323k != null) {
                str = " " + m0Var.f48323k;
            } else {
                str = "";
            }
            sb2.append(str);
            bVarB.V(sb2.toString());
            bVarB.E0(Long.MAX_VALUE);
            return bVarB.Q();
        }

        @Override // androidx.media3.exoplayer.source.chunk.g.a
        @androidx.annotation.q0
        public g e(int i10, m0 m0Var, boolean z10, List<m0> list, @androidx.annotation.q0 a1 a1Var, j4 j4Var) {
            androidx.media3.extractor.s iVar;
            String str = m0Var.f48327o;
            if (!androidx.media3.common.h1.v(str)) {
                if (androidx.media3.common.h1.u(str)) {
                    iVar = new androidx.media3.extractor.mkv.f(this.f53052a, this.f53053b ? 1 : 3);
                } else if (Objects.equals(str, "image/jpeg")) {
                    iVar = new androidx.media3.extractor.jpeg.a(1);
                } else if (Objects.equals(str, "image/png")) {
                    iVar = new androidx.media3.extractor.png.a();
                } else {
                    int i11 = z10 ? 4 : 0;
                    if (!this.f53053b) {
                        i11 |= 32;
                    }
                    iVar = new androidx.media3.extractor.mp4.i(this.f53052a, i11 | androidx.media3.extractor.mp4.i.l(this.f53054c), null, null, list, a1Var);
                }
            } else {
                if (!this.f53053b) {
                    return null;
                }
                iVar = new androidx.media3.extractor.text.m(this.f53052a.c(m0Var), m0Var);
            }
            return new d(iVar, i10, m0Var);
        }

        @y5.a
        public c f(boolean z10) {
            this.f53053b = z10;
            return this;
        }

        @y5.a
        public c g(int i10) {
            this.f53054c = i10;
            return this;
        }

        @y5.a
        public c h(q.a aVar) {
            aVar.getClass();
            this.f53052a = aVar;
            return this;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.source.chunk.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BundledChunkExtractor.java */
    public interface InterfaceC0448d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final InterfaceC0448d f53055a = new e();

        static /* synthetic */ m0 b(m0 m0Var, m0 m0Var2) {
            return m0Var2 != null ? m0Var.m(m0Var2) : m0Var;
        }

        m0 a(m0 m0Var, @androidx.annotation.q0 m0 m0Var2);
    }

    public d(androidx.media3.extractor.s sVar, int i10, m0 m0Var) {
        this(sVar, i10, m0Var, InterfaceC0448d.f53055a);
    }

    @Override // androidx.media3.exoplayer.source.chunk.g
    public boolean a(androidx.media3.extractor.t tVar) throws IOException {
        int iD = this.f53034a.d(tVar, f53033l);
        j0.g0(iD != 1);
        return iD == 0;
    }

    @Override // androidx.media3.extractor.u
    public a1 b(int i10, int i11) {
        b bVar = this.f53037d.get(i10);
        if (bVar != null) {
            return bVar;
        }
        j0.g0(this.f53043j == null);
        b bVar2 = new b(i10, i11, i11 == this.f53035b ? this.f53036c : null, this.f53038e);
        bVar2.h(this.f53040g, this.f53041h);
        this.f53037d.put(i10, bVar2);
        return bVar2;
    }

    @Override // androidx.media3.exoplayer.source.chunk.g
    @androidx.annotation.q0
    public androidx.media3.extractor.g c() {
        s0 s0Var = this.f53042i;
        if (s0Var instanceof androidx.media3.extractor.g) {
            return (androidx.media3.extractor.g) s0Var;
        }
        if (s0Var instanceof androidx.media3.extractor.i) {
            return ((androidx.media3.extractor.i) s0Var).c();
        }
        return null;
    }

    @Override // androidx.media3.exoplayer.source.chunk.g
    public void d(@androidx.annotation.q0 g.b bVar, long j10, long j11) {
        this.f53040g = bVar;
        this.f53041h = j11;
        if (!this.f53039f) {
            this.f53034a.f(this);
            if (j10 != -9223372036854775807L) {
                this.f53034a.a(0L, j10);
            }
            this.f53039f = true;
            return;
        }
        androidx.media3.extractor.s sVar = this.f53034a;
        if (j10 == -9223372036854775807L) {
            j10 = 0;
        }
        sVar.a(0L, j10);
        for (int i10 = 0; i10 < this.f53037d.size(); i10++) {
            this.f53037d.valueAt(i10).h(bVar, j11);
        }
    }

    @Override // androidx.media3.exoplayer.source.chunk.g
    @androidx.annotation.q0
    public m0[] e() {
        return this.f53043j;
    }

    @Override // androidx.media3.extractor.u
    public void o() {
        m0[] m0VarArr = new m0[this.f53037d.size()];
        for (int i10 = 0; i10 < this.f53037d.size(); i10++) {
            m0 m0Var = this.f53037d.valueAt(i10).f53049i;
            m0Var.getClass();
            m0VarArr[i10] = m0Var;
        }
        this.f53043j = m0VarArr;
    }

    @Override // androidx.media3.exoplayer.source.chunk.g
    public void release() {
        this.f53034a.release();
    }

    @Override // androidx.media3.extractor.u
    public void t(s0 s0Var) {
        this.f53042i = s0Var;
    }

    public d(androidx.media3.extractor.s sVar, int i10, m0 m0Var, InterfaceC0448d interfaceC0448d) {
        this.f53034a = sVar;
        this.f53035b = i10;
        this.f53036c = m0Var;
        this.f53037d = new SparseArray<>();
        this.f53038e = interfaceC0448d;
    }
}