package androidx.camera.camera2.internal;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Range;
import androidx.camera.camera2.impl.a;
import androidx.camera.camera2.internal.o6;
import androidx.camera.core.CameraControl;
import androidx.camera.core.impl.w0;
import androidx.concurrent.futures.d;

/* JADX INFO: compiled from: AndroidRZoomImpl.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.x0(30)
final class c implements o6.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float f3184g = 1.0f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.camera.camera2.internal.compat.w f3185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Range<Float> f3186b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private d.a<Void> f3188d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f3190f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f3187c = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f3189e = 1.0f;

    c(@androidx.annotation.o0 androidx.camera.camera2.internal.compat.w wVar) {
        this.f3190f = false;
        this.f3185a = wVar;
        this.f3186b = (Range) wVar.a(b.a());
        this.f3190f = wVar.e();
    }

    @Override // androidx.camera.camera2.internal.o6.b
    public void a(@androidx.annotation.o0 TotalCaptureResult totalCaptureResult) {
        if (this.f3188d != null) {
            CaptureRequest request = totalCaptureResult.getRequest();
            Float f10 = request == null ? null : (Float) request.get(a.a());
            if (f10 == null) {
                return;
            }
            if (this.f3189e == f10.floatValue()) {
                this.f3188d.c(null);
                this.f3188d = null;
            }
        }
    }

    @Override // androidx.camera.camera2.internal.o6.b
    @androidx.annotation.s0(markerClass = {androidx.camera.camera2.interop.n.class})
    public void b(@androidx.annotation.o0 a.C0013a c0013a) {
        CaptureRequest.Key keyA = a.a();
        Float fValueOf = Float.valueOf(this.f3187c);
        w0.c cVar = w0.c.REQUIRED;
        c0013a.m(keyA, fValueOf, cVar);
        if (this.f3190f) {
            androidx.camera.camera2.internal.compat.params.b.a(c0013a, cVar);
        }
    }

    @Override // androidx.camera.camera2.internal.o6.b
    public float c() {
        return ((Float) this.f3186b.getLower()).floatValue();
    }

    @Override // androidx.camera.camera2.internal.o6.b
    public float d() {
        return ((Float) this.f3186b.getUpper()).floatValue();
    }

    @Override // androidx.camera.camera2.internal.o6.b
    public void e(float f10, @androidx.annotation.o0 d.a<Void> aVar) {
        this.f3187c = f10;
        d.a<Void> aVar2 = this.f3188d;
        if (aVar2 != null) {
            aVar2.f(new CameraControl.OperationCanceledException("There is a new zoomRatio being set"));
        }
        this.f3189e = this.f3187c;
        this.f3188d = aVar;
    }

    @Override // androidx.camera.camera2.internal.o6.b
    public void f() {
        this.f3187c = 1.0f;
        d.a<Void> aVar = this.f3188d;
        if (aVar != null) {
            aVar.f(new CameraControl.OperationCanceledException("Camera is not active."));
            this.f3188d = null;
        }
    }

    @Override // androidx.camera.camera2.internal.o6.b
    @androidx.annotation.o0
    public Rect g() {
        Rect rect = (Rect) this.f3185a.a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        rect.getClass();
        return rect;
    }
}