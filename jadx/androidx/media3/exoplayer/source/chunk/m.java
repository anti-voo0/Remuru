package androidx.media3.exoplayer.source.chunk;

import androidx.annotation.q0;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.datasource.k1;
import androidx.media3.datasource.u;
import androidx.media3.datasource.v;
import androidx.media3.exoplayer.source.chunk.g;
import java.io.IOException;

/* JADX INFO: compiled from: InitializationChunk.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class m extends f {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final g f53107j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private g.b f53108k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @q0
    private androidx.media3.extractor.g f53109l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f53110m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private volatile boolean f53111n;

    public m(androidx.media3.datasource.o oVar, v vVar, m0 m0Var, int i10, @q0 Object obj, g gVar) {
        super(oVar, vVar, 2, m0Var, i10, obj, -9223372036854775807L, -9223372036854775807L);
        this.f53107j = gVar;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.e
    public void a() throws IOException {
        if (this.f53110m == 0) {
            this.f53107j.d(this.f53108k, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            v vVarE = this.f53057b.e(this.f53110m);
            k1 k1Var = this.f53064i;
            androidx.media3.extractor.k kVar = new androidx.media3.extractor.k(k1Var, vVarE.f50135g, k1Var.a(vVarE));
            while (!this.f53111n && this.f53107j.a(kVar)) {
                try {
                } finally {
                    this.f53110m = kVar.getPosition() - this.f53057b.f50135g;
                    this.f53109l = this.f53107j.c();
                }
            }
        } finally {
            u.a(this.f53064i);
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.e
    public void c() {
        this.f53111n = true;
    }

    @q0
    public androidx.media3.extractor.g g() {
        return this.f53109l;
    }

    public void h(g.b bVar) {
        this.f53108k = bVar;
    }
}