package androidx.camera.core.imagecapture;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.annotation.m1;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.c2;
import androidx.camera.core.u1;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: TakePictureRequest.java */
/* JADX INFO: loaded from: classes.dex */
@r5.c
public abstract class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f4289a = new androidx.camera.core.internal.compat.workaround.a().a();

    /* JADX INFO: compiled from: TakePictureRequest.java */
    interface a {
        void a(@androidx.annotation.o0 f1 f1Var);
    }

    public static /* synthetic */ void a(f1 f1Var, ImageCaptureException imageCaptureException) {
        boolean z10 = f1Var.j() != null;
        boolean z11 = f1Var.l() != null;
        if (z10 && !z11) {
            u1.j jVarJ = f1Var.j();
            Objects.requireNonNull(jVarJ);
            jVarJ.d(imageCaptureException);
        } else {
            if (!z11 || z10) {
                throw new IllegalStateException("One and only one callback is allowed.");
            }
            u1.k kVarL = f1Var.l();
            Objects.requireNonNull(kVarL);
            kVarL.d(imageCaptureException);
        }
    }

    public static /* synthetic */ void b(f1 f1Var, u1.m mVar) {
        u1.k kVarL = f1Var.l();
        Objects.requireNonNull(kVarL);
        Objects.requireNonNull(mVar);
        kVarL.e(mVar);
    }

    public static /* synthetic */ void c(f1 f1Var, c2 c2Var) {
        u1.j jVarJ = f1Var.j();
        Objects.requireNonNull(jVarJ);
        Objects.requireNonNull(c2Var);
        jVarJ.c(c2Var);
    }

    public static /* synthetic */ void d(f1 f1Var, Bitmap bitmap) {
        if (f1Var.l() != null) {
            f1Var.l().c(bitmap);
        } else if (f1Var.j() != null) {
            f1Var.j().e(bitmap);
        }
    }

    public static /* synthetic */ void e(f1 f1Var, int i10) {
        if (f1Var.l() != null) {
            f1Var.l().a(i10);
        } else if (f1Var.j() != null) {
            f1Var.j().a(i10);
        }
    }

    @androidx.annotation.o0
    public static f1 s(@androidx.annotation.o0 Executor executor, @androidx.annotation.q0 u1.j jVar, @androidx.annotation.q0 u1.k kVar, @androidx.annotation.q0 u1.l lVar, @androidx.annotation.o0 Rect rect, @androidx.annotation.o0 Matrix matrix, int i10, int i11, int i12, @androidx.annotation.o0 List<androidx.camera.core.impl.r> list) {
        androidx.core.util.t.b((kVar == null) == (lVar == null), "onDiskCallback and outputFileOptions should be both null or both non-null.");
        androidx.core.util.t.b((jVar == null) ^ (kVar == null), "One and only one on-disk or in-memory callback should be present.");
        return new h(executor, jVar, kVar, lVar, rect, matrix, i10, i11, i12, list);
    }

    @androidx.annotation.l0
    boolean f() {
        androidx.camera.core.impl.utils.x.c();
        int i10 = this.f4289a;
        if (i10 <= 0) {
            return false;
        }
        this.f4289a = i10 - 1;
        return true;
    }

    @androidx.annotation.o0
    abstract Executor g();

    abstract int h();

    @androidx.annotation.o0
    abstract Rect i();

    @androidx.annotation.q0
    public abstract u1.j j();

    @androidx.annotation.g0(from = 1, to = 100)
    abstract int k();

    @androidx.annotation.q0
    public abstract u1.k l();

    @androidx.annotation.q0
    abstract u1.l m();

    @androidx.annotation.l0
    @m1
    int n() {
        androidx.camera.core.impl.utils.x.c();
        return this.f4289a;
    }

    abstract int o();

    @androidx.annotation.o0
    abstract Matrix p();

    @androidx.annotation.o0
    abstract List<androidx.camera.core.impl.r> q();

    @androidx.annotation.l0
    void r() {
        androidx.camera.core.impl.utils.x.c();
        this.f4289a++;
    }

    void t(final int i10) {
        g().execute(new Runnable() { // from class: androidx.camera.core.imagecapture.d1
            @Override // java.lang.Runnable
            public final void run() {
                f1.e(this.f4275a, i10);
            }
        });
    }

    void u(@androidx.annotation.o0 final ImageCaptureException imageCaptureException) {
        g().execute(new Runnable() { // from class: androidx.camera.core.imagecapture.e1
            @Override // java.lang.Runnable
            public final void run() {
                f1.a(this.f4283a, imageCaptureException);
            }
        });
    }

    void v(@androidx.annotation.o0 final Bitmap bitmap) {
        g().execute(new Runnable() { // from class: androidx.camera.core.imagecapture.b1
            @Override // java.lang.Runnable
            public final void run() {
                f1.d(this.f4266a, bitmap);
            }
        });
    }

    void w(@androidx.annotation.q0 final u1.m mVar) {
        g().execute(new Runnable() { // from class: androidx.camera.core.imagecapture.c1
            @Override // java.lang.Runnable
            public final void run() {
                f1.b(this.f4271a, mVar);
            }
        });
    }

    void x(@androidx.annotation.q0 final c2 c2Var) {
        g().execute(new Runnable() { // from class: androidx.camera.core.imagecapture.a1
            @Override // java.lang.Runnable
            public final void run() {
                f1.c(this.f4250a, c2Var);
            }
        });
    }
}