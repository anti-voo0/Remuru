package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCharacteristics;

/* JADX INFO: compiled from: ZslUtil.java */
/* JADX INFO: loaded from: classes.dex */
final class w6 {
    private w6() {
    }

    public static boolean a(@androidx.annotation.o0 androidx.camera.camera2.internal.compat.w wVar, int i10) {
        int[] iArr = (int[]) wVar.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        if (iArr != null) {
            for (int i11 : iArr) {
                if (i11 == i10) {
                    return true;
                }
            }
        }
        return false;
    }
}