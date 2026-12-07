package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.os.Handler;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.c;
import androidx.camera.camera2.internal.compat.x;
import androidx.camera.core.j2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: CameraDeviceCompatBaseImpl.java */
/* JADX INFO: loaded from: classes.dex */
class g0 implements x.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final CameraDevice f3248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object f3249b;

    /* JADX INFO: compiled from: CameraDeviceCompatBaseImpl.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Handler f3250a;

        a(@androidx.annotation.o0 Handler handler) {
            this.f3250a = handler;
        }
    }

    g0(@androidx.annotation.o0 CameraDevice cameraDevice, @androidx.annotation.q0 Object obj) {
        cameraDevice.getClass();
        this.f3248a = cameraDevice;
        this.f3249b = obj;
    }

    private static void c(CameraDevice cameraDevice, @androidx.annotation.o0 List<androidx.camera.camera2.internal.compat.params.k> list) {
        String id2 = cameraDevice.getId();
        Iterator<androidx.camera.camera2.internal.compat.params.k> it = list.iterator();
        while (it.hasNext()) {
            String strF = it.next().f();
            if (strF != null && !strF.isEmpty()) {
                j2.q("CameraDeviceCompat", f0.a("Camera ", id2, ": Camera doesn't support physicalCameraId ", strF, ". Ignoring."));
            }
        }
    }

    static void d(CameraDevice cameraDevice, androidx.camera.camera2.internal.compat.params.q qVar) {
        cameraDevice.getClass();
        qVar.getClass();
        qVar.f().getClass();
        List<androidx.camera.camera2.internal.compat.params.k> listC = qVar.c();
        if (listC == null) {
            throw new IllegalArgumentException("Invalid output configurations");
        }
        if (qVar.a() == null) {
            throw new IllegalArgumentException("Invalid executor");
        }
        c(cameraDevice, listC);
    }

    static g0 e(@androidx.annotation.o0 CameraDevice cameraDevice, @androidx.annotation.o0 Handler handler) {
        return new g0(cameraDevice, new a(handler));
    }

    static List<Surface> g(@androidx.annotation.o0 List<androidx.camera.camera2.internal.compat.params.k> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<androidx.camera.camera2.internal.compat.params.k> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().h());
        }
        return arrayList;
    }

    @Override // androidx.camera.camera2.internal.compat.x.a
    @androidx.annotation.o0
    public CameraDevice a() {
        return this.f3248a;
    }

    @Override // androidx.camera.camera2.internal.compat.x.a
    public void b(@androidx.annotation.o0 androidx.camera.camera2.internal.compat.params.q qVar) throws CameraAccessExceptionCompat {
        d(this.f3248a, qVar);
        if (qVar.b() != null) {
            throw new IllegalArgumentException("Reprocessing sessions not supported until API 23");
        }
        if (qVar.e() == 1) {
            throw new IllegalArgumentException("High speed capture sessions not supported until API 23");
        }
        c.C0015c c0015c = new c.C0015c(qVar.a(), qVar.f());
        f(this.f3248a, g(qVar.c()), c0015c, ((a) this.f3249b).f3250a);
    }

    void f(@androidx.annotation.o0 CameraDevice cameraDevice, @androidx.annotation.o0 List<Surface> list, @androidx.annotation.o0 CameraCaptureSession.StateCallback stateCallback, @androidx.annotation.o0 Handler handler) throws CameraAccessExceptionCompat {
        try {
            cameraDevice.createCaptureSession(list, stateCallback, handler);
        } catch (CameraAccessException e10) {
            throw CameraAccessExceptionCompat.f(e10);
        }
    }
}