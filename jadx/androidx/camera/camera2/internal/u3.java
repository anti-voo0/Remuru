package androidx.camera.camera2.internal;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.camera2.impl.a;
import androidx.camera.camera2.internal.o6;
import androidx.camera.core.CameraControl;
import androidx.camera.core.impl.w0;
import androidx.concurrent.futures.d;

/* JADX INFO: compiled from: CropRegionZoomImpl.java */
/* JADX INFO: loaded from: classes.dex */
final class u3 implements o6.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f3896e = 1.0f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.camera.camera2.internal.compat.w f3897a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d.a<Void> f3899c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Rect f3898b = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Rect f3900d = null;

    u3(@androidx.annotation.o0 androidx.camera.camera2.internal.compat.w wVar) {
        this.f3897a = wVar;
    }

    @androidx.annotation.o0
    private static Rect h(@androidx.annotation.o0 Rect rect, float f10) {
        float fWidth = rect.width() / f10;
        float fHeight = rect.height() / f10;
        float fWidth2 = (rect.width() - fWidth) / 2.0f;
        float fHeight2 = (rect.height() - fHeight) / 2.0f;
        return new Rect((int) fWidth2, (int) fHeight2, (int) (fWidth2 + fWidth), (int) (fHeight2 + fHeight));
    }

    private Rect i() {
        Rect rect = (Rect) this.f3897a.a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        rect.getClass();
        return rect;
    }

    @Override // androidx.camera.camera2.internal.o6.b
    public void a(@androidx.annotation.o0 TotalCaptureResult totalCaptureResult) {
        if (this.f3899c != null) {
            CaptureRequest request = totalCaptureResult.getRequest();
            Rect rect = request == null ? null : (Rect) request.get(CaptureRequest.SCALER_CROP_REGION);
            Rect rect2 = this.f3900d;
            if (rect2 == null || !rect2.equals(rect)) {
                return;
            }
            this.f3899c.c(null);
            this.f3899c = null;
            this.f3900d = null;
        }
    }

    @Override // androidx.camera.camera2.internal.o6.b
    @androidx.annotation.s0(markerClass = {androidx.camera.camera2.interop.n.class})
    public void b(@androidx.annotation.o0 a.C0013a c0013a) {
        Rect rect = this.f3898b;
        if (rect != null) {
            c0013a.m(CaptureRequest.SCALER_CROP_REGION, rect, w0.c.REQUIRED);
        }
    }

    @Override // androidx.camera.camera2.internal.o6.b
    public float c() {
        return 1.0f;
    }

    @Override // androidx.camera.camera2.internal.o6.b
    public float d() {
        Float f10 = (Float) this.f3897a.a(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
        if (f10 != null && f10.floatValue() >= 1.0f) {
            return f10.floatValue();
        }
        return 1.0f;
    }

    @Override // androidx.camera.camera2.internal.o6.b
    public void e(float f10, @androidx.annotation.o0 d.a<Void> aVar) {
        this.f3898b = h(i(), f10);
        d.a<Void> aVar2 = this.f3899c;
        if (aVar2 != null) {
            aVar2.f(new CameraControl.OperationCanceledException("There is a new zoomRatio being set"));
        }
        this.f3900d = this.f3898b;
        this.f3899c = aVar;
    }

    @Override // androidx.camera.camera2.internal.o6.b
    public void f() {
        this.f3900d = null;
        this.f3898b = null;
        d.a<Void> aVar = this.f3899c;
        if (aVar != null) {
            aVar.f(new CameraControl.OperationCanceledException("Camera is not active."));
            this.f3899c = null;
        }
    }

    @Override // androidx.camera.camera2.internal.o6.b
    @androidx.annotation.o0
    public Rect g() {
        Rect rect = this.f3898b;
        return rect != null ? rect : i();
    }
}