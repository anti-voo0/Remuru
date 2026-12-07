package androidx.media3.exoplayer.source;

import androidx.media3.exoplayer.source.s0;
import androidx.media3.exoplayer.upstream.f;
import androidx.media3.extractor.text.q;

/* JADX INFO: compiled from: ForwardingMediaSourceFactory.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public class z implements s0.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s0.a f53854c;

    public z(s0.a aVar) {
        this.f53854c = aVar;
    }

    @Override // androidx.media3.exoplayer.source.s0.a
    public s0.a a(q.a aVar) {
        return this.f53854c.a(aVar);
    }

    @Override // androidx.media3.exoplayer.source.s0.a
    public s0.a b(int i10) {
        return this.f53854c.b(i10);
    }

    @Override // androidx.media3.exoplayer.source.s0.a
    public s0.a c(boolean z10) {
        return this.f53854c.c(z10);
    }

    @Override // androidx.media3.exoplayer.source.s0.a
    public s0.a d(androidx.media3.exoplayer.drm.t tVar) {
        return this.f53854c.d(tVar);
    }

    @Override // androidx.media3.exoplayer.source.s0.a
    public int[] e() {
        return this.f53854c.e();
    }

    @Override // androidx.media3.exoplayer.source.s0.a
    public s0.a f(androidx.media3.exoplayer.upstream.m mVar) {
        return this.f53854c.f(mVar);
    }

    @Override // androidx.media3.exoplayer.source.s0.a
    public s0.a g(f.c cVar) {
        return this.f53854c.g(cVar);
    }

    @Override // androidx.media3.exoplayer.source.s0.a
    public s0 h(androidx.media3.common.z0 z0Var) {
        return this.f53854c.h(z0Var);
    }

    @Override // androidx.media3.exoplayer.source.s0.a
    public s0.a i(com.google.common.base.s0<androidx.media3.exoplayer.util.c> s0Var) {
        return this.f53854c.i(s0Var);
    }
}