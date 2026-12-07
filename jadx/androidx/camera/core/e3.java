package androidx.camera.core;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: SingleCloseImageProxy.java */
/* JADX INFO: loaded from: classes.dex */
final class e3 extends z0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicBoolean f4188d;

    e3(c2 c2Var) {
        super(c2Var);
        this.f4188d = new AtomicBoolean(false);
    }

    @Override // androidx.camera.core.z0, androidx.camera.core.c2, java.lang.AutoCloseable
    public void close() {
        if (this.f4188d.getAndSet(true)) {
            return;
        }
        super.close();
    }
}