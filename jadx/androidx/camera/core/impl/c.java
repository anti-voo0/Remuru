package androidx.camera.core.impl;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: AutoValue_CameraThreadConfig.java */
/* JADX INFO: loaded from: classes.dex */
final class c extends s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f4463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f4464b;

    c(Executor executor, Handler handler) {
        if (executor == null) {
            throw new NullPointerException("Null cameraExecutor");
        }
        this.f4463a = executor;
        if (handler == null) {
            throw new NullPointerException("Null schedulerHandler");
        }
        this.f4464b = handler;
    }

    @Override // androidx.camera.core.impl.s0
    @androidx.annotation.o0
    public Executor b() {
        return this.f4463a;
    }

    @Override // androidx.camera.core.impl.s0
    @androidx.annotation.o0
    public Handler c() {
        return this.f4464b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof s0)) {
            return false;
        }
        s0 s0Var = (s0) obj;
        return this.f4463a.equals(s0Var.b()) && this.f4464b.equals(s0Var.c());
    }

    public int hashCode() {
        return ((this.f4463a.hashCode() ^ 1000003) * 1000003) ^ this.f4464b.hashCode();
    }

    public String toString() {
        return "CameraThreadConfig{cameraExecutor=" + this.f4463a + ", schedulerHandler=" + this.f4464b + "}";
    }
}