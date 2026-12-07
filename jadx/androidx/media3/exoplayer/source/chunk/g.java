package androidx.media3.exoplayer.source.chunk;

import androidx.annotation.q0;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.u;
import androidx.media3.exoplayer.analytics.j4;
import androidx.media3.extractor.a1;
import androidx.media3.extractor.text.q;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: ChunkExtractor.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public interface g {

    /* JADX INFO: compiled from: ChunkExtractor.java */
    public interface a {
        @y5.a
        default a a(q.a aVar) {
            return this;
        }

        @u
        @y5.a
        default a b(int i10) {
            return this;
        }

        @u
        @y5.a
        default a c(boolean z10) {
            return this;
        }

        default m0 d(m0 m0Var) {
            return m0Var;
        }

        @q0
        g e(int i10, m0 m0Var, boolean z10, List<m0> list, @q0 a1 a1Var, j4 j4Var);
    }

    /* JADX INFO: compiled from: ChunkExtractor.java */
    public interface b {
        a1 b(int i10, int i11);
    }

    boolean a(androidx.media3.extractor.t tVar) throws IOException;

    @q0
    androidx.media3.extractor.g c();

    void d(@q0 b bVar, long j10, long j11);

    @q0
    m0[] e();

    void release();
}