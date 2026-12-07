package androidx.media3.exoplayer.dash;

import androidx.annotation.q0;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.u;
import androidx.media3.datasource.m1;
import androidx.media3.exoplayer.analytics.j4;
import androidx.media3.exoplayer.dash.m;
import androidx.media3.exoplayer.trackselection.v;
import androidx.media3.extractor.text.q;
import java.util.List;

/* JADX INFO: compiled from: DashChunkSource.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public interface c extends androidx.media3.exoplayer.source.chunk.j {

    /* JADX INFO: compiled from: DashChunkSource.java */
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

        c e(androidx.media3.exoplayer.upstream.o oVar, androidx.media3.exoplayer.dash.manifest.c cVar, b bVar, int i10, int[] iArr, v vVar, int i11, long j10, boolean z10, List<m0> list, @q0 m.c cVar2, @q0 m1 m1Var, j4 j4Var, @q0 androidx.media3.exoplayer.upstream.f fVar);
    }

    void f(v vVar);

    void h(androidx.media3.exoplayer.dash.manifest.c cVar, int i10);
}