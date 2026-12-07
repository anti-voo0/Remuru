package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraDevice;
import androidx.camera.camera2.internal.n5;
import androidx.camera.core.impl.DeferrableSurface;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: CaptureSessionInterface.java */
/* JADX INFO: loaded from: classes.dex */
interface q3 {
    @androidx.annotation.q0
    androidx.camera.core.impl.z2 b();

    @androidx.annotation.o0
    com.google.common.util.concurrent.t1<Void> c(@androidx.annotation.o0 androidx.camera.core.impl.z2 z2Var, @androidx.annotation.o0 CameraDevice cameraDevice, @androidx.annotation.o0 n5.a aVar);

    void close();

    @androidx.annotation.o0
    com.google.common.util.concurrent.t1<Void> d(boolean z10);

    void e(@androidx.annotation.q0 androidx.camera.core.impl.z2 z2Var);

    void f(@androidx.annotation.o0 List<androidx.camera.core.impl.u0> list);

    boolean g();

    void h();

    @androidx.annotation.o0
    List<androidx.camera.core.impl.u0> i();

    void j(@androidx.annotation.o0 Map<DeferrableSurface, Long> map);
}