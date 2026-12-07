package androidx.media3.extractor;

import androidx.media3.common.util.h1;
import androidx.media3.extractor.s0;

/* JADX INFO: compiled from: ForwardingSeekMap.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public class g0 implements s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s0 f55474a;

    public g0(s0 s0Var) {
        this.f55474a = s0Var;
    }

    @Override // androidx.media3.extractor.s0
    public s0.a b(long j10) {
        return this.f55474a.b(j10);
    }

    @Override // androidx.media3.extractor.s0
    public boolean d() {
        return this.f55474a.d();
    }

    @Override // androidx.media3.extractor.s0
    public boolean g() {
        return this.f55474a.g();
    }

    @Override // androidx.media3.extractor.s0
    public long k() {
        return this.f55474a.k();
    }
}