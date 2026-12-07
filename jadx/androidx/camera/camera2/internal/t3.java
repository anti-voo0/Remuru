package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraDevice;
import androidx.camera.camera2.internal.t3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CaptureSessionRepository.java */
/* JADX INFO: loaded from: classes.dex */
class t3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    final Executor f3855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object f3856b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.b0("mLock")
    final Set<n5> f3857c = new LinkedHashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.b0("mLock")
    final Set<n5> f3858d = new LinkedHashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.b0("mLock")
    final Set<n5> f3859e = new LinkedHashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final CameraDevice.StateCallback f3860f = new a();

    /* JADX INFO: compiled from: CaptureSessionRepository.java */
    class a extends CameraDevice.StateCallback {
        a() {
        }

        public static /* synthetic */ void a(LinkedHashSet linkedHashSet, int i10) {
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                ((n5) it.next()).k(i10);
            }
        }

        private void c() {
            List<n5> listG;
            synchronized (t3.this.f3856b) {
                listG = t3.this.g();
                t3.this.f3859e.clear();
                t3.this.f3857c.clear();
                t3.this.f3858d.clear();
            }
            ArrayList arrayList = (ArrayList) listG;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                ((n5) obj).r();
            }
        }

        private void d(final int i10) {
            final LinkedHashSet linkedHashSet = new LinkedHashSet();
            synchronized (t3.this.f3856b) {
                linkedHashSet.addAll(t3.this.f3859e);
                linkedHashSet.addAll(t3.this.f3857c);
            }
            t3.this.f3855a.execute(new Runnable() { // from class: androidx.camera.camera2.internal.s3
                @Override // java.lang.Runnable
                public final void run() {
                    t3.a.a(linkedHashSet, i10);
                }
            });
        }

        private void e() {
            final LinkedHashSet linkedHashSet = new LinkedHashSet();
            synchronized (t3.this.f3856b) {
                linkedHashSet.addAll(t3.this.f3859e);
                linkedHashSet.addAll(t3.this.f3857c);
            }
            t3.this.f3855a.execute(new Runnable() { // from class: androidx.camera.camera2.internal.r3
                @Override // java.lang.Runnable
                public final void run() {
                    t3.b(linkedHashSet);
                }
            });
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(@androidx.annotation.o0 CameraDevice cameraDevice) {
            e();
            c();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(@androidx.annotation.o0 CameraDevice cameraDevice) {
            e();
            c();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(@androidx.annotation.o0 CameraDevice cameraDevice, int i10) {
            e();
            d(i10);
            c();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(@androidx.annotation.o0 CameraDevice cameraDevice) {
        }
    }

    t3(@androidx.annotation.o0 Executor executor) {
        this.f3855a = executor;
    }

    private void a(@androidx.annotation.o0 n5 n5Var) {
        ArrayList arrayList = (ArrayList) g();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            n5 n5Var2 = (n5) obj;
            if (n5Var2 == n5Var) {
                return;
            } else {
                n5Var2.r();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(@androidx.annotation.o0 Set<n5> set) {
        for (n5 n5Var : set) {
            n5Var.f().x(n5Var);
        }
    }

    @androidx.annotation.o0
    CameraDevice.StateCallback c() {
        return this.f3860f;
    }

    @androidx.annotation.o0
    List<n5> d() {
        ArrayList arrayList;
        synchronized (this.f3856b) {
            arrayList = new ArrayList(this.f3857c);
        }
        return arrayList;
    }

    @androidx.annotation.o0
    List<n5> e() {
        ArrayList arrayList;
        synchronized (this.f3856b) {
            arrayList = new ArrayList(this.f3858d);
        }
        return arrayList;
    }

    @androidx.annotation.o0
    List<n5> f() {
        ArrayList arrayList;
        synchronized (this.f3856b) {
            arrayList = new ArrayList(this.f3859e);
        }
        return arrayList;
    }

    @androidx.annotation.o0
    List<n5> g() {
        ArrayList arrayList;
        synchronized (this.f3856b) {
            arrayList = new ArrayList();
            arrayList.addAll(d());
            arrayList.addAll(f());
        }
        return arrayList;
    }

    void h(@androidx.annotation.o0 n5 n5Var) {
        synchronized (this.f3856b) {
            this.f3857c.remove(n5Var);
            this.f3858d.remove(n5Var);
        }
    }

    void i(@androidx.annotation.o0 n5 n5Var) {
        synchronized (this.f3856b) {
            this.f3858d.add(n5Var);
        }
    }

    void j(@androidx.annotation.o0 n5 n5Var) {
        a(n5Var);
        synchronized (this.f3856b) {
            this.f3859e.remove(n5Var);
        }
    }

    void k(@androidx.annotation.o0 n5 n5Var) {
        synchronized (this.f3856b) {
            this.f3857c.add(n5Var);
            this.f3859e.remove(n5Var);
        }
        a(n5Var);
    }

    void l(@androidx.annotation.o0 n5 n5Var) {
        synchronized (this.f3856b) {
            this.f3859e.add(n5Var);
        }
    }
}