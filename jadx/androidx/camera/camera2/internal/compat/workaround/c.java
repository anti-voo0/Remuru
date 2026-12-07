package androidx.camera.camera2.internal.compat.workaround;

import android.hardware.camera2.CameraCharacteristics;
import androidx.annotation.o0;
import androidx.annotation.q0;

/* JADX INFO: compiled from: CameraCharacteristicsProvider.java */
/* JADX INFO: loaded from: classes.dex */
public interface c {
    @q0
    <T> T b(@o0 CameraCharacteristics.Key<T> key);
}