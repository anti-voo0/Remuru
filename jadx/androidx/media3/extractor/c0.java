package androidx.media3.extractor;

import androidx.media3.common.util.h1;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: ForwardingExtractor.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public class c0 implements s {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final s f55282d;

    public c0(s sVar) {
        this.f55282d = sVar;
    }

    @Override // androidx.media3.extractor.s
    public void a(long j10, long j11) {
        this.f55282d.a(j10, j11);
    }

    @Override // androidx.media3.extractor.s
    public s b() {
        return this.f55282d.b();
    }

    @Override // androidx.media3.extractor.s
    public List<w0> c() {
        return this.f55282d.c();
    }

    @Override // androidx.media3.extractor.s
    public int d(t tVar, q0 q0Var) throws IOException {
        return this.f55282d.d(tVar, q0Var);
    }

    @Override // androidx.media3.extractor.s
    public boolean e(t tVar) throws IOException {
        return this.f55282d.e(tVar);
    }

    @Override // androidx.media3.extractor.s
    public void f(u uVar) {
        this.f55282d.f(uVar);
    }

    @Override // androidx.media3.extractor.s
    public void release() {
        this.f55282d.release();
    }
}