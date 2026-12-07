package androidx.camera.core.internal;

import androidx.annotation.o0;
import androidx.camera.core.impl.o1;
import androidx.camera.core.internal.CameraUseCaseAdapter;

/* JADX INFO: compiled from: AutoValue_CameraUseCaseAdapter_CameraId.java */
/* JADX INFO: loaded from: classes.dex */
final class a extends CameraUseCaseAdapter.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o1 f5016b;

    a(String str, o1 o1Var) {
        if (str == null) {
            throw new NullPointerException("Null cameraIdString");
        }
        this.f5015a = str;
        if (o1Var == null) {
            throw new NullPointerException("Null cameraConfigId");
        }
        this.f5016b = o1Var;
    }

    @Override // androidx.camera.core.internal.CameraUseCaseAdapter.a
    @o0
    public o1 b() {
        return this.f5016b;
    }

    @Override // androidx.camera.core.internal.CameraUseCaseAdapter.a
    @o0
    public String c() {
        return this.f5015a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CameraUseCaseAdapter.a)) {
            return false;
        }
        CameraUseCaseAdapter.a aVar = (CameraUseCaseAdapter.a) obj;
        return this.f5015a.equals(aVar.c()) && this.f5016b.equals(aVar.b());
    }

    public int hashCode() {
        return ((this.f5015a.hashCode() ^ 1000003) * 1000003) ^ this.f5016b.hashCode();
    }

    public String toString() {
        return "CameraId{cameraIdString=" + this.f5015a + ", cameraConfigId=" + this.f5016b + "}";
    }
}