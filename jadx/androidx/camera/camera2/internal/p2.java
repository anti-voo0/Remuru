package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.view.Surface;
import androidx.camera.camera2.interop.m;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.w0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Camera2CaptureRequestBuilder.java */
/* JADX INFO: loaded from: classes.dex */
class p2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3749a = "Camera2CaptureRequestBuilder";

    /* JADX INFO: compiled from: Camera2CaptureRequestBuilder.java */
    @androidx.annotation.x0(23)
    static class a {
        private a() {
        }

        static CaptureRequest.Builder a(@androidx.annotation.o0 CameraDevice cameraDevice, @androidx.annotation.o0 TotalCaptureResult totalCaptureResult) throws CameraAccessException {
            return cameraDevice.createReprocessCaptureRequest(totalCaptureResult);
        }
    }

    private p2() {
    }

    @androidx.annotation.s0(markerClass = {androidx.camera.camera2.interop.n.class})
    private static void a(@androidx.annotation.o0 androidx.camera.core.impl.u0 u0Var, @androidx.annotation.o0 CaptureRequest.Builder builder) {
        if (u0Var.e().equals(androidx.camera.core.impl.f3.f4514a)) {
            return;
        }
        builder.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, u0Var.e());
    }

    @androidx.annotation.s0(markerClass = {androidx.camera.camera2.interop.n.class})
    private static void b(CaptureRequest.Builder builder, androidx.camera.core.impl.w0 w0Var) {
        androidx.camera.camera2.interop.m mVarBuild = m.a.l(w0Var).build();
        for (w0.a<?> aVar : mVarBuild.i()) {
            CaptureRequest.Key key = (CaptureRequest.Key) aVar.d();
            try {
                builder.set(key, mVarBuild.c(aVar));
            } catch (IllegalArgumentException unused) {
                androidx.camera.core.j2.c("Camera2CaptureRequestBuilder", "CaptureRequest.Key is not supported: " + key);
            }
        }
    }

    private static void c(@androidx.annotation.o0 CaptureRequest.Builder builder, int i10, @androidx.annotation.o0 androidx.camera.camera2.internal.compat.workaround.y yVar) {
        for (Map.Entry entry : yVar.a(i10).entrySet()) {
            builder.set((CaptureRequest.Key) entry.getKey(), entry.getValue());
        }
    }

    @androidx.annotation.m1
    static void d(@androidx.annotation.o0 androidx.camera.core.impl.u0 u0Var, @androidx.annotation.o0 CaptureRequest.Builder builder) {
        if (u0Var.h() == 1 || u0Var.l() == 1) {
            builder.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 0);
        } else if (u0Var.h() == 2) {
            builder.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 2);
        } else if (u0Var.l() == 2) {
            builder.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 1);
        }
    }

    @androidx.annotation.q0
    public static CaptureRequest e(@androidx.annotation.o0 androidx.camera.core.impl.u0 u0Var, @androidx.annotation.q0 CameraDevice cameraDevice, @androidx.annotation.o0 Map<DeferrableSurface, Surface> map, boolean z10, @androidx.annotation.o0 androidx.camera.camera2.internal.compat.workaround.y yVar) throws CameraAccessException {
        CaptureRequest.Builder builderCreateCaptureRequest;
        if (cameraDevice == null) {
            return null;
        }
        ArrayList arrayList = (ArrayList) g(u0Var.i(), map);
        if (arrayList.isEmpty()) {
            return null;
        }
        androidx.camera.core.impl.v vVarD = u0Var.d();
        if (u0Var.k() == 5 && vVarD != null && (vVarD.j() instanceof TotalCaptureResult)) {
            androidx.camera.core.j2.a("Camera2CaptureRequestBuilder", "createReprocessCaptureRequest");
            builderCreateCaptureRequest = cameraDevice.createReprocessCaptureRequest((TotalCaptureResult) vVarD.j());
        } else {
            androidx.camera.core.j2.a("Camera2CaptureRequestBuilder", "createCaptureRequest");
            if (u0Var.k() == 5) {
                builderCreateCaptureRequest = cameraDevice.createCaptureRequest(z10 ? 1 : 2);
            } else {
                builderCreateCaptureRequest = cameraDevice.createCaptureRequest(u0Var.k());
            }
        }
        c(builderCreateCaptureRequest, u0Var.k(), yVar);
        a(u0Var, builderCreateCaptureRequest);
        d(u0Var, builderCreateCaptureRequest);
        androidx.camera.core.impl.w0 w0VarG = u0Var.g();
        w0.a<Integer> aVar = androidx.camera.core.impl.u0.f4666j;
        if (w0VarG.g(aVar)) {
            builderCreateCaptureRequest.set(CaptureRequest.JPEG_ORIENTATION, (Integer) u0Var.g().c(aVar));
        }
        androidx.camera.core.impl.w0 w0VarG2 = u0Var.g();
        w0.a<Integer> aVar2 = androidx.camera.core.impl.u0.f4667k;
        if (w0VarG2.g(aVar2)) {
            builderCreateCaptureRequest.set(CaptureRequest.JPEG_QUALITY, Byte.valueOf(((Integer) u0Var.g().c(aVar2)).byteValue()));
        }
        b(builderCreateCaptureRequest, u0Var.g());
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            builderCreateCaptureRequest.addTarget((Surface) obj);
        }
        builderCreateCaptureRequest.setTag(u0Var.j());
        return builderCreateCaptureRequest.build();
    }

    @androidx.annotation.q0
    public static CaptureRequest f(@androidx.annotation.o0 androidx.camera.core.impl.u0 u0Var, @androidx.annotation.q0 CameraDevice cameraDevice, @androidx.annotation.o0 androidx.camera.camera2.internal.compat.workaround.y yVar) throws CameraAccessException {
        if (cameraDevice == null) {
            return null;
        }
        androidx.camera.core.j2.a("Camera2CaptureRequestBuilder", "template type = " + u0Var.k());
        CaptureRequest.Builder builderCreateCaptureRequest = cameraDevice.createCaptureRequest(u0Var.k());
        c(builderCreateCaptureRequest, u0Var.k(), yVar);
        b(builderCreateCaptureRequest, u0Var.g());
        return builderCreateCaptureRequest.build();
    }

    @androidx.annotation.o0
    private static List<Surface> g(List<DeferrableSurface> list, Map<DeferrableSurface, Surface> map) {
        ArrayList arrayList = new ArrayList();
        Iterator<DeferrableSurface> it = list.iterator();
        while (it.hasNext()) {
            Surface surface = map.get(it.next());
            if (surface == null) {
                throw new IllegalArgumentException("DeferrableSurface not in configuredSurfaceMap");
            }
            arrayList.add(surface);
        }
        return arrayList;
    }
}