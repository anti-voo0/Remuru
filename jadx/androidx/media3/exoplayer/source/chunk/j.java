package androidx.media3.exoplayer.source.chunk;

import androidx.media3.common.util.h1;
import androidx.media3.exoplayer.o5;
import androidx.media3.exoplayer.upstream.m;
import androidx.media3.exoplayer.w3;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: ChunkSource.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public interface j {
    boolean a(f fVar, boolean z10, m.d dVar, androidx.media3.exoplayer.upstream.m mVar);

    void b() throws IOException;

    long c(long j10, o5 o5Var);

    void d(f fVar);

    void e(w3 w3Var, long j10, List<? extends n> list, h hVar);

    int g(long j10, List<? extends n> list);

    boolean i(long j10, f fVar, List<? extends n> list);

    void release();
}