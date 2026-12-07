package androidx.media3.extractor.avif;

import androidx.media3.common.util.h1;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.q0;
import androidx.media3.extractor.s;
import androidx.media3.extractor.t;
import androidx.media3.extractor.u;
import androidx.media3.extractor.u0;
import java.io.IOException;

/* JADX INFO: compiled from: AvifExtractor.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class a implements s {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f55190f = 1718909296;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f55191g = 1635150182;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f55192h = 4;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final s0 f55193d = new s0(4);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final u0 f55194e = new u0(-1, -1, "image/avif");

    private boolean g(t tVar, int i10) throws IOException {
        this.f55193d.f0(4);
        tVar.j(this.f55193d.f(), 0, 4);
        return this.f55193d.W() == ((long) i10);
    }

    @Override // androidx.media3.extractor.s
    public void a(long j10, long j11) {
        this.f55194e.a(j10, j11);
    }

    @Override // androidx.media3.extractor.s
    public int d(t tVar, q0 q0Var) throws IOException {
        return this.f55194e.d(tVar, q0Var);
    }

    @Override // androidx.media3.extractor.s
    public boolean e(t tVar) throws IOException {
        tVar.q(4);
        return g(tVar, f55190f) && g(tVar, f55191g);
    }

    @Override // androidx.media3.extractor.s
    public void f(u uVar) {
        this.f55194e.f(uVar);
    }

    @Override // androidx.media3.extractor.s
    public void release() {
    }
}