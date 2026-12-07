package androidx.media3.exoplayer.source.chunk;

import androidx.annotation.q0;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.s0;
import androidx.media3.datasource.k1;
import androidx.media3.datasource.u;
import androidx.media3.datasource.v;
import androidx.media3.exoplayer.source.chunk.g;
import androidx.media3.extractor.a1;
import java.io.IOException;

/* JADX INFO: compiled from: ContainerMediaChunk.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public class k extends a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f53098o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final long f53099p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final g f53100q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f53101r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private volatile boolean f53102s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f53103t;

    public k(androidx.media3.datasource.o oVar, v vVar, m0 m0Var, int i10, @q0 Object obj, long j10, long j11, long j12, long j13, long j14, int i11, long j15, g gVar) {
        super(oVar, vVar, m0Var, i10, obj, j10, j11, j12, j13, j14);
        this.f53098o = i11;
        this.f53099p = j15;
        this.f53100q = gVar;
    }

    private void o(c cVar) {
        if (androidx.media3.common.h1.t(this.f53059d.f48327o)) {
            m0 m0Var = this.f53059d;
            int i10 = m0Var.O;
            if ((i10 <= 1 && m0Var.P <= 1) || i10 == -1 || m0Var.P == -1) {
                return;
            }
            a1 a1VarB = cVar.b(0, 4);
            m0 m0Var2 = this.f53059d;
            int i11 = m0Var2.O * m0Var2.P;
            long j10 = (this.f53063h - this.f53062g) / ((long) i11);
            for (int i12 = 1; i12 < i11; i12++) {
                a1VarB.b(new s0(), 0);
                a1VarB.g(((long) i12) * j10, 0, 0, 0, null);
            }
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.e
    public final void a() throws IOException {
        c cVarJ = j();
        if (this.f53101r == 0) {
            cVarJ.c(this.f53099p);
            g gVar = this.f53100q;
            g.b bVarM = m(cVarJ);
            long j10 = this.f53022k;
            long j11 = j10 == -9223372036854775807L ? -9223372036854775807L : j10 - this.f53099p;
            long j12 = this.f53023l;
            gVar.d(bVarM, j11, j12 != -9223372036854775807L ? j12 - this.f53099p : -9223372036854775807L);
        }
        try {
            v vVarE = this.f53057b.e(this.f53101r);
            k1 k1Var = this.f53064i;
            androidx.media3.extractor.k kVar = new androidx.media3.extractor.k(k1Var, vVarE.f50135g, k1Var.a(vVarE));
            do {
                try {
                    if (this.f53102s) {
                        break;
                    }
                } finally {
                    this.f53101r = kVar.getPosition() - this.f53057b.f50135g;
                }
            } while (this.f53100q.a(kVar));
            o(cVarJ);
            this.f53101r = kVar.getPosition() - this.f53057b.f50135g;
            u.a(this.f53064i);
            this.f53103t = !this.f53102s;
        } catch (Throwable th) {
            u.a(this.f53064i);
            throw th;
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.e
    public final void c() {
        this.f53102s = true;
    }

    @Override // androidx.media3.exoplayer.source.chunk.n
    public long g() {
        return this.f53112j + ((long) this.f53098o);
    }

    @Override // androidx.media3.exoplayer.source.chunk.n
    public boolean h() {
        return this.f53103t;
    }

    public final long l() {
        return this.f53101r;
    }

    protected g.b m(c cVar) {
        return cVar;
    }

    public final boolean n() {
        return this.f53102s;
    }

    @y5.g
    protected void p() {
    }
}