package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraCharacteristics;
import androidx.camera.camera2.internal.compat.w;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: CameraCharacteristicsBaseImpl.java */
/* JADX INFO: loaded from: classes.dex */
class u implements w.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    protected final CameraCharacteristics f3397a;

    u(@androidx.annotation.o0 CameraCharacteristics cameraCharacteristics) {
        this.f3397a = cameraCharacteristics;
    }

    @Override // androidx.camera.camera2.internal.compat.w.a
    @androidx.annotation.o0
    public CameraCharacteristics a() {
        return this.f3397a;
    }

    @Override // androidx.camera.camera2.internal.compat.w.a
    @androidx.annotation.q0
    public <T> T b(@androidx.annotation.o0 CameraCharacteristics.Key<T> key) {
        return (T) this.f3397a.get(key);
    }

    @Override // androidx.camera.camera2.internal.compat.w.a
    @androidx.annotation.o0
    public Set<String> c() {
        return Collections.EMPTY_SET;
    }
}