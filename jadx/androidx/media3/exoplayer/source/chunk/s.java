package androidx.media3.exoplayer.source.chunk;

import androidx.annotation.q0;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.datasource.u;
import androidx.media3.datasource.v;
import androidx.media3.extractor.a1;
import java.io.IOException;

/* JADX INFO: compiled from: SingleSampleMediaChunk.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
@Deprecated
public final class s extends a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f53127o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final m0 f53128p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f53129q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f53130r;

    public s(androidx.media3.datasource.o oVar, v vVar, m0 m0Var, int i10, @q0 Object obj, long j10, long j11, long j12, int i11, m0 m0Var2) {
        super(oVar, vVar, m0Var, i10, obj, j10, j11, -9223372036854775807L, -9223372036854775807L, j12);
        this.f53127o = i11;
        this.f53128p = m0Var2;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.e
    public void a() throws IOException {
        c cVarJ = j();
        cVarJ.c(0L);
        a1 a1VarB = cVarJ.b(0, this.f53127o);
        a1VarB.e(this.f53128p);
        try {
            long jA = this.f53064i.a(this.f53057b.e(this.f53129q));
            if (jA != -1) {
                jA += this.f53129q;
            }
            androidx.media3.extractor.k kVar = new androidx.media3.extractor.k(this.f53064i, this.f53129q, jA);
            for (int iF = 0; iF != -1; iF = a1VarB.f(kVar, Integer.MAX_VALUE, true)) {
                this.f53129q += (long) iF;
            }
            a1VarB.g(this.f53062g, 1, (int) this.f53129q, 0, null);
            u.a(this.f53064i);
            this.f53130r = true;
        } catch (Throwable th) {
            u.a(this.f53064i);
            throw th;
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.e
    public void c() {
    }

    @Override // androidx.media3.exoplayer.source.chunk.n
    public boolean h() {
        return this.f53130r;
    }
}