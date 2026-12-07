package androidx.camera.core.imagecapture;

import androidx.annotation.m1;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.c2;
import androidx.camera.core.imagecapture.f1;
import androidx.camera.core.j2;
import androidx.camera.core.z0;
import com.google.common.util.concurrent.t1;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: TakePictureManager.java */
/* JADX INFO: loaded from: classes.dex */
public class z0 implements z0.a, f1.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f4408g = "TakePictureManager";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final y f4410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    z f4411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.q0
    private t0 f4412d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<t0> f4413e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @m1
    final Deque<f1> f4409a = new ArrayDeque();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f4414f = false;

    /* JADX INFO: compiled from: TakePictureManager.java */
    class a implements androidx.camera.core.impl.utils.futures.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ l f4415a;

        a(l lVar) {
            this.f4415a = lVar;
        }

        @Override // androidx.camera.core.impl.utils.futures.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(@androidx.annotation.q0 Void r12) {
            z0.this.f4410b.b();
        }

        @Override // androidx.camera.core.impl.utils.futures.c
        public void onFailure(@androidx.annotation.o0 Throwable th) {
            if (this.f4415a.b()) {
                return;
            }
            int iF = this.f4415a.a().get(0).f();
            if (th instanceof ImageCaptureException) {
                z0.this.f4411c.n(new g(iF, (ImageCaptureException) th));
            } else {
                z0.this.f4411c.n(new g(iF, new ImageCaptureException(2, "Failed to submit capture request", th)));
            }
            z0.this.f4410b.b();
        }
    }

    /* JADX INFO: compiled from: TakePictureManager.java */
    @r5.c
    static abstract class b {
        b() {
        }

        static b c(int i10, @androidx.annotation.o0 ImageCaptureException imageCaptureException) {
            return new g(i10, imageCaptureException);
        }

        @androidx.annotation.o0
        abstract ImageCaptureException a();

        abstract int b();
    }

    @androidx.annotation.l0
    public z0(@androidx.annotation.o0 y yVar) {
        androidx.camera.core.impl.utils.x.c();
        this.f4410b = yVar;
        this.f4413e = new ArrayList();
    }

    public static /* synthetic */ void b(z0 z0Var) {
        z0Var.f4412d = null;
        z0Var.j();
    }

    @androidx.annotation.l0
    private t1<Void> o(@androidx.annotation.o0 l lVar) {
        androidx.camera.core.impl.utils.x.c();
        this.f4410b.a();
        t1<Void> t1VarC = this.f4410b.c(lVar.a());
        androidx.camera.core.impl.utils.futures.n.j(t1VarC, new a(lVar), androidx.camera.core.impl.utils.executor.c.f());
        return t1VarC;
    }

    private void p(@androidx.annotation.o0 final t0 t0Var) {
        androidx.core.util.t.o(!i(), null);
        this.f4412d = t0Var;
        t0Var.o().addListener(new Runnable() { // from class: androidx.camera.core.imagecapture.w0
            @Override // java.lang.Runnable
            public final void run() {
                z0.b(this.f4394a);
            }
        }, androidx.camera.core.impl.utils.executor.c.b());
        this.f4413e.add(t0Var);
        t0Var.p().addListener(new Runnable() { // from class: androidx.camera.core.imagecapture.x0
            @Override // java.lang.Runnable
            public final void run() {
                this.f4396a.f4413e.remove(t0Var);
            }
        }, androidx.camera.core.impl.utils.executor.c.b());
    }

    @Override // androidx.camera.core.imagecapture.f1.a
    @androidx.annotation.l0
    public void a(@androidx.annotation.o0 f1 f1Var) {
        androidx.camera.core.impl.utils.x.c();
        j2.a("TakePictureManager", "Add a new request for retrying.");
        this.f4409a.addFirst(f1Var);
        j();
    }

    @Override // androidx.camera.core.z0.a
    public void d(@androidx.annotation.o0 c2 c2Var) {
        androidx.camera.core.impl.utils.executor.c.f().execute(new Runnable() { // from class: androidx.camera.core.imagecapture.y0
            @Override // java.lang.Runnable
            public final void run() {
                this.f4398a.j();
            }
        });
    }

    @androidx.annotation.l0
    public void e() {
        androidx.camera.core.impl.utils.x.c();
        ImageCaptureException imageCaptureException = new ImageCaptureException(3, "Camera is closed.", null);
        Iterator<f1> it = this.f4409a.iterator();
        while (it.hasNext()) {
            it.next().u(imageCaptureException);
        }
        this.f4409a.clear();
        ArrayList arrayList = new ArrayList(this.f4413e);
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            ((t0) obj).l(imageCaptureException);
        }
    }

    @androidx.annotation.q0
    @m1
    public t0 f() {
        return this.f4412d;
    }

    @androidx.annotation.o0
    @m1
    public z g() {
        return this.f4411c;
    }

    @m1
    List<t0> h() {
        return this.f4413e;
    }

    @m1
    boolean i() {
        return this.f4412d != null;
    }

    @androidx.annotation.l0
    void j() {
        f1 f1VarPoll;
        androidx.camera.core.impl.utils.x.c();
        if (i() || this.f4414f || this.f4411c.i() == 0 || (f1VarPoll = this.f4409a.poll()) == null) {
            return;
        }
        t0 t0Var = new t0(f1VarPoll, this);
        p(t0Var);
        androidx.core.util.p<l, q0> pVarE = this.f4411c.e(f1VarPoll, t0Var, t0Var.o());
        l lVar = pVarE.f43661a;
        Objects.requireNonNull(lVar);
        q0 q0Var = pVarE.f43662b;
        Objects.requireNonNull(q0Var);
        this.f4411c.q(q0Var);
        t0Var.t(o(lVar));
    }

    @androidx.annotation.l0
    public void k(@androidx.annotation.o0 f1 f1Var) {
        androidx.camera.core.impl.utils.x.c();
        this.f4409a.offer(f1Var);
        j();
    }

    @androidx.annotation.l0
    public void l() {
        androidx.camera.core.impl.utils.x.c();
        this.f4414f = true;
        t0 t0Var = this.f4412d;
        if (t0Var != null) {
            t0Var.m();
        }
    }

    @androidx.annotation.l0
    public void m() {
        androidx.camera.core.impl.utils.x.c();
        this.f4414f = false;
        j();
    }

    @androidx.annotation.l0
    public void n(@androidx.annotation.o0 z zVar) {
        androidx.camera.core.impl.utils.x.c();
        this.f4411c = zVar;
        zVar.o(this);
    }
}