package androidx.camera.core.imagecapture;

import java.util.List;

/* JADX INFO: compiled from: CameraRequest.java */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<androidx.camera.core.impl.u0> f4309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v0 f4310b;

    public l(@androidx.annotation.o0 List<androidx.camera.core.impl.u0> list, @androidx.annotation.o0 v0 v0Var) {
        this.f4309a = list;
        this.f4310b = v0Var;
    }

    @androidx.annotation.o0
    List<androidx.camera.core.impl.u0> a() {
        return this.f4309a;
    }

    boolean b() {
        return this.f4310b.isAborted();
    }
}