package androidx.media3.extractor;

import androidx.media3.common.util.h1;
import androidx.media3.extractor.a1;
import java.io.IOException;

/* JADX INFO: compiled from: ForwardingTrackOutput.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public class h0 implements a1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a1 f55476d;

    public h0(a1 a1Var) {
        this.f55476d = a1Var;
    }

    @Override // androidx.media3.extractor.a1
    public void a(androidx.media3.common.util.s0 s0Var, int i10, int i11) {
        this.f55476d.a(s0Var, i10, i11);
    }

    @Override // androidx.media3.extractor.a1
    public void b(androidx.media3.common.util.s0 s0Var, int i10) {
        this.f55476d.b(s0Var, i10);
    }

    @Override // androidx.media3.extractor.a1
    public void c(long j10) {
        this.f55476d.c(j10);
    }

    @Override // androidx.media3.extractor.a1
    public int d(androidx.media3.common.b0 b0Var, int i10, boolean z10, int i11) throws IOException {
        return this.f55476d.d(b0Var, i10, z10, i11);
    }

    @Override // androidx.media3.extractor.a1
    public void e(androidx.media3.common.m0 m0Var) {
        this.f55476d.e(m0Var);
    }

    @Override // androidx.media3.extractor.a1
    public int f(androidx.media3.common.b0 b0Var, int i10, boolean z10) throws IOException {
        return this.f55476d.f(b0Var, i10, z10);
    }

    @Override // androidx.media3.extractor.a1
    public void g(long j10, int i10, int i11, int i12, @androidx.annotation.q0 a1.a aVar) {
        this.f55476d.g(j10, i10, i11, i12, aVar);
    }
}