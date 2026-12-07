package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraCharacteristics;
import androidx.annotation.x0;
import androidx.camera.core.j2;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: CameraCharacteristicsApi28Impl.java */
/* JADX INFO: loaded from: classes.dex */
@x0(28)
class t extends u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f3396b = "CameraCharacteristicsImpl";

    t(@androidx.annotation.o0 CameraCharacteristics cameraCharacteristics) {
        super(cameraCharacteristics);
    }

    @Override // androidx.camera.camera2.internal.compat.u, androidx.camera.camera2.internal.compat.w.a
    @androidx.annotation.o0
    public Set<String> c() {
        try {
            return this.f3397a.getPhysicalCameraIds();
        } catch (Exception e10) {
            j2.d("CameraCharacteristicsImpl", "CameraCharacteristics.getPhysicalCameraIds throws an exception.", e10);
            return Collections.EMPTY_SET;
        }
    }
}