package androidx.camera.core.imagecapture;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.c2;
import androidx.camera.core.u1;
import com.google.common.util.concurrent.t1;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: ProcessingRequest.java */
/* JADX INFO: loaded from: classes.dex */
class q0 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final int f4339l = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f4340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.q0
    private final u1.l f4341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.o0
    private final Rect f4342c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f4343d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f4344e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.o0
    private final Matrix f4345f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.o0
    private final v0 f4346g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.o0
    private final String f4347h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.o0
    private final List<Integer> f4348i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @androidx.annotation.o0
    final t1<Void> f4349j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f4350k;

    q0(@androidx.annotation.o0 androidx.camera.core.impl.t0 t0Var, @androidx.annotation.q0 u1.l lVar, @androidx.annotation.o0 Rect rect, int i10, int i11, @androidx.annotation.o0 Matrix matrix, @androidx.annotation.o0 v0 v0Var, @androidx.annotation.o0 t1<Void> t1Var) {
        this(t0Var, lVar, rect, i10, i11, matrix, v0Var, t1Var, 0);
    }

    @androidx.annotation.o0
    t1<Void> a() {
        return this.f4349j;
    }

    @androidx.annotation.o0
    Rect b() {
        return this.f4342c;
    }

    int c() {
        return this.f4344e;
    }

    @androidx.annotation.q0
    u1.l d() {
        return this.f4341b;
    }

    public int e() {
        return this.f4340a;
    }

    int f() {
        return this.f4343d;
    }

    @androidx.annotation.o0
    Matrix g() {
        return this.f4345f;
    }

    @androidx.annotation.o0
    List<Integer> h() {
        return this.f4348i;
    }

    @androidx.annotation.o0
    String i() {
        return this.f4347h;
    }

    boolean j() {
        return this.f4346g.isAborted();
    }

    boolean k() {
        return d() == null;
    }

    @androidx.annotation.l0
    void l(@androidx.annotation.o0 ImageCaptureException imageCaptureException) {
        this.f4346g.h(imageCaptureException);
    }

    @androidx.annotation.l0
    void m(int i10) {
        if (this.f4350k != i10) {
            this.f4350k = i10;
            this.f4346g.a(i10);
        }
    }

    @androidx.annotation.l0
    void n() {
        this.f4346g.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @androidx.annotation.l0
    public void o(@androidx.annotation.o0 u1.m mVar) {
        this.f4346g.g(mVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @androidx.annotation.l0
    public void p(@androidx.annotation.o0 c2 c2Var) {
        this.f4346g.e(c2Var);
    }

    @androidx.annotation.l0
    void q() {
        if (this.f4350k != -1) {
            m(100);
        }
        this.f4346g.f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r(@androidx.annotation.o0 Bitmap bitmap) {
        this.f4346g.c(bitmap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @androidx.annotation.l0
    public void s(@androidx.annotation.o0 ImageCaptureException imageCaptureException) {
        this.f4346g.d(imageCaptureException);
    }

    q0(@androidx.annotation.o0 androidx.camera.core.impl.t0 t0Var, @androidx.annotation.q0 u1.l lVar, @androidx.annotation.o0 Rect rect, int i10, int i11, @androidx.annotation.o0 Matrix matrix, @androidx.annotation.o0 v0 v0Var, @androidx.annotation.o0 t1<Void> t1Var, int i12) {
        this.f4350k = -1;
        this.f4340a = i12;
        this.f4341b = lVar;
        this.f4344e = i11;
        this.f4343d = i10;
        this.f4342c = rect;
        this.f4345f = matrix;
        this.f4346g = v0Var;
        this.f4347h = String.valueOf(t0Var.hashCode());
        this.f4348i = new ArrayList();
        List<androidx.camera.core.impl.v0> listA = t0Var.a();
        Objects.requireNonNull(listA);
        for (androidx.camera.core.impl.v0 v0Var2 : listA) {
            List<Integer> list = this.f4348i;
            v0Var2.getClass();
            list.add(0);
        }
        this.f4349j = t1Var;
    }
}