package androidx.camera.camera2.internal;

import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.core.CameraUnavailableException;

/* JADX INFO: compiled from: CameraUnavailableExceptionHelper.java */
/* JADX INFO: loaded from: classes.dex */
public final class e3 {
    private e3() {
    }

    @androidx.annotation.o0
    public static CameraUnavailableException a(@androidx.annotation.o0 CameraAccessExceptionCompat cameraAccessExceptionCompat) {
        int iD = cameraAccessExceptionCompat.d();
        int i10 = 1;
        if (iD != 1) {
            i10 = 2;
            if (iD != 2) {
                i10 = 3;
                if (iD != 3) {
                    i10 = 4;
                    if (iD != 4) {
                        i10 = 5;
                        if (iD != 5) {
                            i10 = iD != 10001 ? 0 : 6;
                        }
                    }
                }
            }
        }
        return new CameraUnavailableException(i10, cameraAccessExceptionCompat);
    }
}