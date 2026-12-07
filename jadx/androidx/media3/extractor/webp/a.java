package androidx.media3.extractor.webp;

import androidx.media3.common.util.h1;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.q0;
import androidx.media3.extractor.s;
import androidx.media3.extractor.t;
import androidx.media3.extractor.u;
import androidx.media3.extractor.u0;
import java.io.IOException;

/* JADX INFO: compiled from: WebpExtractor.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class a implements s {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f57813f = 4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f57814g = 1380533830;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f57815h = 1464156752;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final s0 f57816d = new s0(4);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final u0 f57817e = new u0(-1, -1, "image/webp");

    @Override // androidx.media3.extractor.s
    public void a(long j10, long j11) {
        this.f57817e.a(j10, j11);
    }

    @Override // androidx.media3.extractor.s
    public int d(t tVar, q0 q0Var) throws IOException {
        return this.f57817e.d(tVar, q0Var);
    }

    @Override // androidx.media3.extractor.s
    public boolean e(t tVar) throws IOException {
        this.f57816d.f0(4);
        tVar.j(this.f57816d.f(), 0, 4);
        if (this.f57816d.W() != 1380533830) {
            return false;
        }
        tVar.q(4);
        this.f57816d.f0(4);
        tVar.j(this.f57816d.f(), 0, 4);
        return this.f57816d.W() == 1464156752;
    }

    @Override // androidx.media3.extractor.s
    public void f(u uVar) {
        this.f57817e.f(uVar);
    }

    @Override // androidx.media3.extractor.s
    public void release() {
    }
}