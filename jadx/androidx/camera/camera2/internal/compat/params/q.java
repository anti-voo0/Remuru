package androidx.camera.camera2.internal.compat.params;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.os.Build;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SessionConfigurationCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f3337b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f3338c = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f3339a;

    /* JADX INFO: compiled from: SessionConfigurationCompat.java */
    private static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<k> f3342a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final CameraCaptureSession.StateCallback f3343b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Executor f3344c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f3345d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private j f3346e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private CaptureRequest f3347f = null;

        b(int i10, @o0 List<k> list, @o0 Executor executor, @o0 CameraCaptureSession.StateCallback stateCallback) {
            this.f3345d = i10;
            this.f3342a = Collections.unmodifiableList(new ArrayList(list));
            this.f3343b = stateCallback;
            this.f3344c = executor;
        }

        @Override // androidx.camera.camera2.internal.compat.params.q.c
        @q0
        public j a() {
            return this.f3346e;
        }

        @Override // androidx.camera.camera2.internal.compat.params.q.c
        @o0
        public Executor b() {
            return this.f3344c;
        }

        @Override // androidx.camera.camera2.internal.compat.params.q.c
        public CaptureRequest c() {
            return this.f3347f;
        }

        @Override // androidx.camera.camera2.internal.compat.params.q.c
        @o0
        public List<k> d() {
            return this.f3342a;
        }

        @Override // androidx.camera.camera2.internal.compat.params.q.c
        public void e(@o0 j jVar) {
            if (this.f3345d == 1) {
                throw new UnsupportedOperationException("Method not supported for high speed session types");
            }
            this.f3346e = jVar;
        }

        public boolean equals(@q0 Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (Objects.equals(this.f3346e, bVar.f3346e) && this.f3345d == bVar.f3345d && this.f3342a.size() == bVar.f3342a.size()) {
                    for (int i10 = 0; i10 < this.f3342a.size(); i10++) {
                        if (!this.f3342a.get(i10).equals(bVar.f3342a.get(i10))) {
                            return false;
                        }
                    }
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.camera.camera2.internal.compat.params.q.c
        @o0
        public CameraCaptureSession.StateCallback f() {
            return this.f3343b;
        }

        @Override // androidx.camera.camera2.internal.compat.params.q.c
        @q0
        public Object g() {
            return null;
        }

        @Override // androidx.camera.camera2.internal.compat.params.q.c
        public int h() {
            return this.f3345d;
        }

        public int hashCode() {
            int iHashCode = this.f3342a.hashCode() ^ 31;
            int i10 = (iHashCode << 5) - iHashCode;
            j jVar = this.f3346e;
            int iHashCode2 = (jVar == null ? 0 : jVar.hashCode()) ^ i10;
            return this.f3345d ^ ((iHashCode2 << 5) - iHashCode2);
        }

        @Override // androidx.camera.camera2.internal.compat.params.q.c
        public void i(@o0 CaptureRequest captureRequest) {
            this.f3347f = captureRequest;
        }
    }

    /* JADX INFO: compiled from: SessionConfigurationCompat.java */
    private interface c {
        @q0
        j a();

        @o0
        Executor b();

        @q0
        CaptureRequest c();

        @o0
        List<k> d();

        void e(@o0 j jVar);

        @o0
        CameraCaptureSession.StateCallback f();

        @q0
        Object g();

        int h();

        void i(@o0 CaptureRequest captureRequest);
    }

    /* JADX INFO: compiled from: SessionConfigurationCompat.java */
    @c1({c1.a.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface d {
    }

    public q(int i10, @o0 List<k> list, @o0 Executor executor, @o0 CameraCaptureSession.StateCallback stateCallback) {
        if (Build.VERSION.SDK_INT < 28) {
            this.f3339a = new b(i10, list, executor, stateCallback);
        } else {
            this.f3339a = new a(i10, list, executor, stateCallback);
        }
    }

    @c1({c1.a.LIBRARY})
    @o0
    @x0(24)
    public static List<OutputConfiguration> i(@o0 List<k> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<k> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((OutputConfiguration) it.next().p());
        }
        return arrayList;
    }

    @x0(24)
    static List<k> j(@o0 List<OutputConfiguration> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<OutputConfiguration> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(k.q(it.next()));
        }
        return arrayList;
    }

    @q0
    public static q l(@q0 Object obj) {
        if (obj != null && Build.VERSION.SDK_INT >= 28) {
            return new q(new a(obj));
        }
        return null;
    }

    @o0
    public Executor a() {
        return this.f3339a.b();
    }

    @q0
    public j b() {
        return this.f3339a.a();
    }

    @o0
    public List<k> c() {
        return this.f3339a.d();
    }

    @q0
    public CaptureRequest d() {
        return this.f3339a.c();
    }

    public int e() {
        return this.f3339a.h();
    }

    public boolean equals(@q0 Object obj) {
        if (obj instanceof q) {
            return this.f3339a.equals(((q) obj).f3339a);
        }
        return false;
    }

    @o0
    public CameraCaptureSession.StateCallback f() {
        return this.f3339a.f();
    }

    public void g(@o0 j jVar) {
        this.f3339a.e(jVar);
    }

    public void h(@o0 CaptureRequest captureRequest) {
        this.f3339a.i(captureRequest);
    }

    public int hashCode() {
        return this.f3339a.hashCode();
    }

    @q0
    public Object k() {
        return this.f3339a.g();
    }

    /* JADX INFO: compiled from: SessionConfigurationCompat.java */
    @x0(28)
    private static final class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SessionConfiguration f3340a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<k> f3341b;

        a(@o0 Object obj) {
            SessionConfiguration sessionConfiguration = (SessionConfiguration) obj;
            this.f3340a = sessionConfiguration;
            this.f3341b = Collections.unmodifiableList(q.j(sessionConfiguration.getOutputConfigurations()));
        }

        @Override // androidx.camera.camera2.internal.compat.params.q.c
        public j a() {
            return j.f(this.f3340a.getInputConfiguration());
        }

        @Override // androidx.camera.camera2.internal.compat.params.q.c
        @o0
        public Executor b() {
            return this.f3340a.getExecutor();
        }

        @Override // androidx.camera.camera2.internal.compat.params.q.c
        public CaptureRequest c() {
            return this.f3340a.getSessionParameters();
        }

        @Override // androidx.camera.camera2.internal.compat.params.q.c
        @o0
        public List<k> d() {
            return this.f3341b;
        }

        @Override // androidx.camera.camera2.internal.compat.params.q.c
        public void e(@o0 j jVar) {
            this.f3340a.setInputConfiguration((InputConfiguration) jVar.e());
        }

        public boolean equals(@q0 Object obj) {
            if (obj instanceof a) {
                return Objects.equals(this.f3340a, ((a) obj).f3340a);
            }
            return false;
        }

        @Override // androidx.camera.camera2.internal.compat.params.q.c
        @o0
        public CameraCaptureSession.StateCallback f() {
            return this.f3340a.getStateCallback();
        }

        @Override // androidx.camera.camera2.internal.compat.params.q.c
        @q0
        public Object g() {
            return this.f3340a;
        }

        @Override // androidx.camera.camera2.internal.compat.params.q.c
        public int h() {
            return this.f3340a.getSessionType();
        }

        public int hashCode() {
            return this.f3340a.hashCode();
        }

        @Override // androidx.camera.camera2.internal.compat.params.q.c
        public void i(@o0 CaptureRequest captureRequest) {
            this.f3340a.setSessionParameters(captureRequest);
        }

        a(int i10, @o0 List<k> list, @o0 Executor executor, @o0 CameraCaptureSession.StateCallback stateCallback) {
            this(new SessionConfiguration(i10, q.i(list), executor, stateCallback));
        }
    }

    private q(@o0 c cVar) {
        this.f3339a = cVar;
    }
}