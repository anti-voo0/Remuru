package androidx.camera.camera2.internal.compat;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import androidx.annotation.x0;
import java.util.Set;

/* JADX INFO: compiled from: CameraManagerCompatApi30Impl.java */
/* JADX INFO: loaded from: classes.dex */
@x0(30)
class n0 extends m0 {
    n0(@androidx.annotation.o0 Context context) {
        super(context, null);
    }

    @Override // androidx.camera.camera2.internal.compat.o0, androidx.camera.camera2.internal.compat.k0.b
    @androidx.annotation.o0
    public Set<Set<String>> f() throws CameraAccessExceptionCompat {
        try {
            return this.f3285a.getConcurrentCameraIds();
        } catch (CameraAccessException e10) {
            throw CameraAccessExceptionCompat.f(e10);
        }
    }
}