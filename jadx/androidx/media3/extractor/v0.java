package androidx.media3.extractor;

import androidx.media3.common.util.h1;
import androidx.media3.extractor.s0;

/* JADX INFO: compiled from: SingleSampleSeekMap.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class v0 implements s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f57756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f57757b;

    public v0(long j10) {
        this(j10, 0L);
    }

    @Override // androidx.media3.extractor.s0
    public s0.a b(long j10) {
        t0 t0Var = new t0(j10, this.f57757b);
        return new s0.a(t0Var, t0Var);
    }

    @Override // androidx.media3.extractor.s0
    public boolean d() {
        return true;
    }

    @Override // androidx.media3.extractor.s0
    public long k() {
        return this.f57756a;
    }

    public v0(long j10, long j11) {
        this.f57756a = j10;
        this.f57757b = j11;
    }
}