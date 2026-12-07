package androidx.camera.core.imagecapture;

import android.graphics.Bitmap;
import androidx.annotation.m1;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.c2;
import androidx.camera.core.imagecapture.f1;
import androidx.camera.core.u1;
import androidx.concurrent.futures.d;
import com.google.common.util.concurrent.t1;
import java.util.Objects;

/* JADX INFO: compiled from: RequestWithCallback.java */
/* JADX INFO: loaded from: classes.dex */
public class t0 implements v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f1 f4357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f1.a f4358b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private d.a<Void> f4361e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private d.a<Void> f4362f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.q0
    private t1<Void> f4365i;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f4363g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f4364h = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t1<Void> f4359c = androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.core.imagecapture.r0
        @Override // androidx.concurrent.futures.d.c
        public final Object a(d.a aVar) {
            t0.i(this.f4352a, aVar);
            return "CaptureCompleteFuture";
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final t1<Void> f4360d = androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.core.imagecapture.s0
        @Override // androidx.concurrent.futures.d.c
        public final Object a(d.a aVar) {
            t0.j(this.f4354a, aVar);
            return "RequestCompleteFuture";
        }
    });

    t0(@androidx.annotation.o0 f1 f1Var, @androidx.annotation.o0 f1.a aVar) {
        this.f4357a = f1Var;
        this.f4358b = aVar;
    }

    public static /* synthetic */ Object i(t0 t0Var, d.a aVar) {
        t0Var.f4361e = aVar;
        return "CaptureCompleteFuture";
    }

    public static /* synthetic */ Object j(t0 t0Var, d.a aVar) {
        t0Var.f4362f = aVar;
        return "RequestCompleteFuture";
    }

    @androidx.annotation.l0
    private void k(@androidx.annotation.o0 ImageCaptureException imageCaptureException) {
        androidx.camera.core.impl.utils.x.c();
        this.f4363g = true;
        t1<Void> t1Var = this.f4365i;
        Objects.requireNonNull(t1Var);
        t1Var.cancel(true);
        this.f4361e.f(imageCaptureException);
        this.f4362f.c(null);
    }

    private void n() {
        androidx.core.util.t.o(this.f4359c.isDone(), "onImageCaptured() must be called before onFinalResult()");
    }

    private void r() {
        androidx.core.util.t.o(!this.f4360d.isDone(), "The callback can only complete once.");
        this.f4362f.c(null);
    }

    @androidx.annotation.l0
    private void s(@androidx.annotation.o0 ImageCaptureException imageCaptureException) {
        androidx.camera.core.impl.utils.x.c();
        this.f4357a.u(imageCaptureException);
    }

    @Override // androidx.camera.core.imagecapture.v0
    public void a(int i10) {
        androidx.camera.core.impl.utils.x.c();
        if (this.f4363g) {
            return;
        }
        this.f4357a.t(i10);
    }

    @Override // androidx.camera.core.imagecapture.v0
    @androidx.annotation.l0
    public void b() {
        androidx.camera.core.impl.utils.x.c();
        if (this.f4363g || this.f4364h) {
            return;
        }
        this.f4364h = true;
        u1.j jVarJ = this.f4357a.j();
        if (jVarJ != null) {
            jVarJ.b();
        }
        u1.k kVarL = this.f4357a.l();
        if (kVarL != null) {
            kVarL.b();
        }
    }

    @Override // androidx.camera.core.imagecapture.v0
    public void c(@androidx.annotation.o0 Bitmap bitmap) {
        androidx.camera.core.impl.utils.x.c();
        if (this.f4363g) {
            return;
        }
        this.f4357a.v(bitmap);
    }

    @Override // androidx.camera.core.imagecapture.v0
    @androidx.annotation.l0
    public void d(@androidx.annotation.o0 ImageCaptureException imageCaptureException) {
        androidx.camera.core.impl.utils.x.c();
        if (this.f4363g) {
            return;
        }
        n();
        r();
        s(imageCaptureException);
    }

    @Override // androidx.camera.core.imagecapture.v0
    @androidx.annotation.l0
    public void e(@androidx.annotation.o0 c2 c2Var) {
        androidx.camera.core.impl.utils.x.c();
        if (this.f4363g) {
            c2Var.close();
            return;
        }
        n();
        r();
        this.f4357a.x(c2Var);
    }

    @Override // androidx.camera.core.imagecapture.v0
    @androidx.annotation.l0
    public void f() {
        androidx.camera.core.impl.utils.x.c();
        if (this.f4363g) {
            return;
        }
        if (!this.f4364h) {
            b();
        }
        this.f4361e.c(null);
    }

    @Override // androidx.camera.core.imagecapture.v0
    @androidx.annotation.l0
    public void g(@androidx.annotation.o0 u1.m mVar) {
        androidx.camera.core.impl.utils.x.c();
        if (this.f4363g) {
            return;
        }
        n();
        r();
        this.f4357a.w(mVar);
    }

    @Override // androidx.camera.core.imagecapture.v0
    @androidx.annotation.l0
    public void h(@androidx.annotation.o0 ImageCaptureException imageCaptureException) {
        androidx.camera.core.impl.utils.x.c();
        if (this.f4363g) {
            return;
        }
        boolean zF = this.f4357a.f();
        if (!zF) {
            s(imageCaptureException);
        }
        r();
        this.f4361e.f(imageCaptureException);
        if (zF) {
            this.f4358b.a(this.f4357a);
        }
    }

    @Override // androidx.camera.core.imagecapture.v0
    public boolean isAborted() {
        return this.f4363g;
    }

    @androidx.annotation.l0
    void l(@androidx.annotation.o0 ImageCaptureException imageCaptureException) {
        androidx.camera.core.impl.utils.x.c();
        if (this.f4360d.isDone()) {
            return;
        }
        k(imageCaptureException);
        s(imageCaptureException);
    }

    @androidx.annotation.l0
    void m() {
        androidx.camera.core.impl.utils.x.c();
        if (this.f4360d.isDone()) {
            return;
        }
        k(new ImageCaptureException(3, "The request is aborted silently and retried.", null));
        this.f4358b.a(this.f4357a);
    }

    @androidx.annotation.o0
    @androidx.annotation.l0
    t1<Void> o() {
        androidx.camera.core.impl.utils.x.c();
        return this.f4359c;
    }

    @androidx.annotation.o0
    @androidx.annotation.l0
    t1<Void> p() {
        androidx.camera.core.impl.utils.x.c();
        return this.f4360d;
    }

    @androidx.annotation.o0
    @m1
    public f1 q() {
        return this.f4357a;
    }

    @androidx.annotation.l0
    public void t(@androidx.annotation.o0 t1<Void> t1Var) {
        androidx.camera.core.impl.utils.x.c();
        androidx.core.util.t.o(this.f4365i == null, "CaptureRequestFuture can only be set once.");
        this.f4365i = t1Var;
    }
}