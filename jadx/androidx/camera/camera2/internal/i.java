package androidx.camera.camera2.internal;

import android.hardware.camera2.CaptureFailure;
import androidx.camera.core.impl.t;

/* JADX INFO: compiled from: Camera2CameraCaptureFailure.java */
/* JADX INFO: loaded from: classes.dex */
public final class i extends androidx.camera.core.impl.t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CaptureFailure f3545b;

    public i(@androidx.annotation.o0 t.a aVar, @androidx.annotation.o0 CaptureFailure captureFailure) {
        super(aVar);
        this.f3545b = captureFailure;
    }

    @Override // androidx.camera.core.impl.t
    @androidx.annotation.o0
    public Object a() {
        return this.f3545b;
    }
}