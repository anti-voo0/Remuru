package androidx.camera.core.impl;

import androidx.camera.core.z2;

/* JADX INFO: compiled from: TimeoutRetryPolicy.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.camera.core.s0
public final class l3 implements androidx.camera.core.z2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f4573e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final androidx.camera.core.z2 f4574f;

    public l3(long j10, @androidx.annotation.o0 androidx.camera.core.z2 z2Var) {
        androidx.core.util.t.b(j10 >= 0, "Timeout must be non-negative.");
        this.f4573e = j10;
        this.f4574f = z2Var;
    }

    @Override // androidx.camera.core.z2
    public long a() {
        return this.f4573e;
    }

    @Override // androidx.camera.core.z2
    @androidx.annotation.o0
    public z2.d d(@androidx.annotation.o0 z2.c cVar) {
        z2.d dVarD = this.f4574f.d(cVar);
        return (this.f4573e <= 0 || cVar.b() < this.f4573e - dVarD.b()) ? dVarD : z2.d.f5797f;
    }
}