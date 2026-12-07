package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import android.view.Surface;
import androidx.camera.camera2.internal.n5;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: SynchronizedCaptureSessionStateCallbacks.java */
/* JADX INFO: loaded from: classes.dex */
final class y5 extends n5.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<n5.c> f4067a;

    y5(@androidx.annotation.o0 List<n5.c> list) {
        ArrayList arrayList = new ArrayList();
        this.f4067a = arrayList;
        arrayList.addAll(list);
    }

    @androidx.annotation.o0
    static n5.c D(@androidx.annotation.o0 n5.c... cVarArr) {
        return new y5(Arrays.asList(cVarArr));
    }

    @Override // androidx.camera.camera2.internal.n5.c
    public void A(@androidx.annotation.o0 n5 n5Var) {
        Iterator<n5.c> it = this.f4067a.iterator();
        while (it.hasNext()) {
            it.next().A(n5Var);
        }
    }

    @Override // androidx.camera.camera2.internal.n5.c
    /* JADX INFO: renamed from: B */
    void H(@androidx.annotation.o0 n5 n5Var) {
        Iterator<n5.c> it = this.f4067a.iterator();
        while (it.hasNext()) {
            it.next().H(n5Var);
        }
    }

    @Override // androidx.camera.camera2.internal.n5.c
    @androidx.annotation.x0(api = 23)
    public void C(@androidx.annotation.o0 n5 n5Var, @androidx.annotation.o0 Surface surface) {
        Iterator<n5.c> it = this.f4067a.iterator();
        while (it.hasNext()) {
            it.next().C(n5Var, surface);
        }
    }

    @Override // androidx.camera.camera2.internal.n5.c
    public void a(@androidx.annotation.o0 n5 n5Var) {
        Iterator<n5.c> it = this.f4067a.iterator();
        while (it.hasNext()) {
            it.next().a(n5Var);
        }
    }

    @Override // androidx.camera.camera2.internal.n5.c
    @androidx.annotation.x0(api = 26)
    public void w(@androidx.annotation.o0 n5 n5Var) {
        Iterator<n5.c> it = this.f4067a.iterator();
        while (it.hasNext()) {
            it.next().w(n5Var);
        }
    }

    @Override // androidx.camera.camera2.internal.n5.c
    public void x(@androidx.annotation.o0 n5 n5Var) {
        Iterator<n5.c> it = this.f4067a.iterator();
        while (it.hasNext()) {
            it.next().x(n5Var);
        }
    }

    @Override // androidx.camera.camera2.internal.n5.c
    public void y(@androidx.annotation.o0 n5 n5Var) {
        Iterator<n5.c> it = this.f4067a.iterator();
        while (it.hasNext()) {
            it.next().y(n5Var);
        }
    }

    @Override // androidx.camera.camera2.internal.n5.c
    public void z(@androidx.annotation.o0 n5 n5Var) {
        Iterator<n5.c> it = this.f4067a.iterator();
        while (it.hasNext()) {
            it.next().z(n5Var);
        }
    }

    /* JADX INFO: compiled from: SynchronizedCaptureSessionStateCallbacks.java */
    static class a extends n5.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @androidx.annotation.o0
        private final CameraCaptureSession.StateCallback f4068a;

        a(@androidx.annotation.o0 CameraCaptureSession.StateCallback stateCallback) {
            this.f4068a = stateCallback;
        }

        @Override // androidx.camera.camera2.internal.n5.c
        public void A(@androidx.annotation.o0 n5 n5Var) {
            this.f4068a.onReady(n5Var.p().e());
        }

        @Override // androidx.camera.camera2.internal.n5.c
        /* JADX INFO: renamed from: B */
        void H(@androidx.annotation.o0 n5 n5Var) {
        }

        @Override // androidx.camera.camera2.internal.n5.c
        @androidx.annotation.x0(api = 23)
        public void C(@androidx.annotation.o0 n5 n5Var, @androidx.annotation.o0 Surface surface) {
            this.f4068a.onSurfacePrepared(n5Var.p().e(), surface);
        }

        @Override // androidx.camera.camera2.internal.n5.c
        public void a(@androidx.annotation.o0 n5 n5Var) {
            this.f4068a.onActive(n5Var.p().e());
        }

        @Override // androidx.camera.camera2.internal.n5.c
        @androidx.annotation.x0(api = 26)
        public void w(@androidx.annotation.o0 n5 n5Var) {
            this.f4068a.onCaptureQueueEmpty(n5Var.p().e());
        }

        @Override // androidx.camera.camera2.internal.n5.c
        public void x(@androidx.annotation.o0 n5 n5Var) {
            this.f4068a.onClosed(n5Var.p().e());
        }

        @Override // androidx.camera.camera2.internal.n5.c
        public void y(@androidx.annotation.o0 n5 n5Var) {
            this.f4068a.onConfigureFailed(n5Var.p().e());
        }

        @Override // androidx.camera.camera2.internal.n5.c
        public void z(@androidx.annotation.o0 n5 n5Var) {
            this.f4068a.onConfigured(n5Var.p().e());
        }

        a(@androidx.annotation.o0 List<CameraCaptureSession.StateCallback> list) {
            this(y2.a(list));
        }
    }
}