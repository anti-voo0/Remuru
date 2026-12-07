package androidx.media3.exoplayer.source.chunk;

import androidx.annotation.q0;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.datasource.v;

/* JADX INFO: compiled from: MediaChunk.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public abstract class n extends f {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f53112j;

    public n(androidx.media3.datasource.o oVar, v vVar, m0 m0Var, int i10, @q0 Object obj, long j10, long j11, long j12) {
        super(oVar, vVar, 1, m0Var, i10, obj, j10, j11);
        m0Var.getClass();
        this.f53112j = j12;
    }

    public long g() {
        long j10 = this.f53112j;
        if (j10 != -1) {
            return j10 + 1;
        }
        return -1L;
    }

    public abstract boolean h();
}