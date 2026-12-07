package androidx.camera.core.impl;

/* JADX INFO: compiled from: PreviewConfig.java */
/* JADX INFO: loaded from: classes.dex */
public final class p2 implements s3<androidx.camera.core.u2>, u1, androidx.camera.core.internal.n {
    private final m2 M;

    public p2(@androidx.annotation.o0 m2 m2Var) {
        this.M = m2Var;
    }

    @Override // androidx.camera.core.impl.u2
    @androidx.annotation.o0
    public w0 getConfig() {
        return this.M;
    }

    @Override // androidx.camera.core.impl.t1
    public int getInputFormat() {
        return ((Integer) c(t1.f4661j)).intValue();
    }
}