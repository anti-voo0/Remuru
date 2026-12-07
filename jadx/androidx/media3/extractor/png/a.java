package androidx.media3.extractor.png;

import androidx.media3.common.util.h1;
import androidx.media3.extractor.q0;
import androidx.media3.extractor.s;
import androidx.media3.extractor.t;
import androidx.media3.extractor.u;
import androidx.media3.extractor.u0;
import java.io.IOException;

/* JADX INFO: compiled from: PngExtractor.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class a implements s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f56478e = 35152;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f56479f = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final u0 f56480d = new u0(f56478e, 2, "image/png");

    @Override // androidx.media3.extractor.s
    public void a(long j10, long j11) {
        this.f56480d.a(j10, j11);
    }

    @Override // androidx.media3.extractor.s
    public int d(t tVar, q0 q0Var) throws IOException {
        return this.f56480d.d(tVar, q0Var);
    }

    @Override // androidx.media3.extractor.s
    public boolean e(t tVar) throws IOException {
        return this.f56480d.e(tVar);
    }

    @Override // androidx.media3.extractor.s
    public void f(u uVar) {
        this.f56480d.f(uVar);
    }

    @Override // androidx.media3.extractor.s
    public void release() {
    }
}