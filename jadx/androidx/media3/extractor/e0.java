package androidx.media3.extractor;

import androidx.media3.common.util.h1;

/* JADX INFO: compiled from: ForwardingExtractorOutput.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public class e0 implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u f55346a;

    public e0(u uVar) {
        this.f55346a = uVar;
    }

    @Override // androidx.media3.extractor.u
    public a1 b(int i10, int i11) {
        return this.f55346a.b(i10, i11);
    }

    @Override // androidx.media3.extractor.u
    public void o() {
        this.f55346a.o();
    }

    @Override // androidx.media3.extractor.u
    public void t(s0 s0Var) {
        this.f55346a.t(s0Var);
    }
}