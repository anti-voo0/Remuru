package androidx.camera.core.internal.compat;

import android.hardware.Camera;

/* JADX INFO: compiled from: MediaActionSoundCompatBaseImpl.java */
/* JADX INFO: loaded from: classes.dex */
class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f5024a = 0;

    private g() {
    }

    static boolean a() {
        if (Camera.getNumberOfCameras() < 1) {
            return false;
        }
        try {
            Camera.getCameraInfo(0, new Camera.CameraInfo());
            return !r0.canDisableShutterSound;
        } catch (RuntimeException unused) {
            return false;
        }
    }
}