package androidx.camera.lifecycle;

import androidx.camera.core.internal.CameraUseCaseAdapter;
import androidx.camera.lifecycle.e;
import androidx.lifecycle.o0;

/* JADX INFO: compiled from: AutoValue_LifecycleCameraRepository_Key.java */
/* JADX INFO: loaded from: classes.dex */
final class a extends e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o0 f5806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CameraUseCaseAdapter.a f5807b;

    a(o0 o0Var, CameraUseCaseAdapter.a aVar) {
        if (o0Var == null) {
            throw new NullPointerException("Null lifecycleOwner");
        }
        this.f5806a = o0Var;
        if (aVar == null) {
            throw new NullPointerException("Null cameraId");
        }
        this.f5807b = aVar;
    }

    @Override // androidx.camera.lifecycle.e.a
    @androidx.annotation.o0
    public CameraUseCaseAdapter.a b() {
        return this.f5807b;
    }

    @Override // androidx.camera.lifecycle.e.a
    @androidx.annotation.o0
    public o0 c() {
        return this.f5806a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e.a)) {
            return false;
        }
        e.a aVar = (e.a) obj;
        return this.f5806a.equals(aVar.c()) && this.f5807b.equals(aVar.b());
    }

    public int hashCode() {
        return ((this.f5806a.hashCode() ^ 1000003) * 1000003) ^ this.f5807b.hashCode();
    }

    public String toString() {
        return "Key{lifecycleOwner=" + this.f5806a + ", cameraId=" + this.f5807b + "}";
    }
}