package androidx.camera.core.imagecapture;

import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.camera.core.u1;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: AutoValue_TakePictureRequest.java */
/* JADX INFO: loaded from: classes.dex */
final class h extends f1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f4292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final u1.j f4293c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final u1.k f4294d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final u1.l f4295e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Rect f4296f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Matrix f4297g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f4298h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f4299i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f4300j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final List<androidx.camera.core.impl.r> f4301k;

    h(Executor executor, @androidx.annotation.q0 u1.j jVar, @androidx.annotation.q0 u1.k kVar, @androidx.annotation.q0 u1.l lVar, Rect rect, Matrix matrix, int i10, int i11, int i12, List<androidx.camera.core.impl.r> list) {
        if (executor == null) {
            throw new NullPointerException("Null appExecutor");
        }
        this.f4292b = executor;
        this.f4293c = jVar;
        this.f4294d = kVar;
        this.f4295e = lVar;
        if (rect == null) {
            throw new NullPointerException("Null cropRect");
        }
        this.f4296f = rect;
        if (matrix == null) {
            throw new NullPointerException("Null sensorToBufferTransform");
        }
        this.f4297g = matrix;
        this.f4298h = i10;
        this.f4299i = i11;
        this.f4300j = i12;
        if (list == null) {
            throw new NullPointerException("Null sessionConfigCameraCaptureCallbacks");
        }
        this.f4301k = list;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f1)) {
            return false;
        }
        f1 f1Var = (f1) obj;
        if (!this.f4292b.equals(f1Var.g())) {
            return false;
        }
        u1.j jVar = this.f4293c;
        if (jVar == null) {
            if (f1Var.j() != null) {
                return false;
            }
        } else if (!jVar.equals(f1Var.j())) {
            return false;
        }
        u1.k kVar = this.f4294d;
        if (kVar == null) {
            if (f1Var.l() != null) {
                return false;
            }
        } else if (!kVar.equals(f1Var.l())) {
            return false;
        }
        u1.l lVar = this.f4295e;
        if (lVar == null) {
            if (f1Var.m() != null) {
                return false;
            }
        } else if (!lVar.equals(f1Var.m())) {
            return false;
        }
        return this.f4296f.equals(f1Var.i()) && this.f4297g.equals(f1Var.p()) && this.f4298h == f1Var.o() && this.f4299i == f1Var.k() && this.f4300j == f1Var.h() && this.f4301k.equals(f1Var.q());
    }

    @Override // androidx.camera.core.imagecapture.f1
    @androidx.annotation.o0
    Executor g() {
        return this.f4292b;
    }

    @Override // androidx.camera.core.imagecapture.f1
    int h() {
        return this.f4300j;
    }

    public int hashCode() {
        int iHashCode = (this.f4292b.hashCode() ^ 1000003) * 1000003;
        u1.j jVar = this.f4293c;
        int iHashCode2 = (iHashCode ^ (jVar == null ? 0 : jVar.hashCode())) * 1000003;
        u1.k kVar = this.f4294d;
        int iHashCode3 = (iHashCode2 ^ (kVar == null ? 0 : kVar.hashCode())) * 1000003;
        u1.l lVar = this.f4295e;
        return ((((((((((((iHashCode3 ^ (lVar != null ? lVar.hashCode() : 0)) * 1000003) ^ this.f4296f.hashCode()) * 1000003) ^ this.f4297g.hashCode()) * 1000003) ^ this.f4298h) * 1000003) ^ this.f4299i) * 1000003) ^ this.f4300j) * 1000003) ^ this.f4301k.hashCode();
    }

    @Override // androidx.camera.core.imagecapture.f1
    @androidx.annotation.o0
    Rect i() {
        return this.f4296f;
    }

    @Override // androidx.camera.core.imagecapture.f1
    @androidx.annotation.q0
    public u1.j j() {
        return this.f4293c;
    }

    @Override // androidx.camera.core.imagecapture.f1
    @androidx.annotation.g0(from = 1, to = 100)
    int k() {
        return this.f4299i;
    }

    @Override // androidx.camera.core.imagecapture.f1
    @androidx.annotation.q0
    public u1.k l() {
        return this.f4294d;
    }

    @Override // androidx.camera.core.imagecapture.f1
    @androidx.annotation.q0
    u1.l m() {
        return this.f4295e;
    }

    @Override // androidx.camera.core.imagecapture.f1
    int o() {
        return this.f4298h;
    }

    @Override // androidx.camera.core.imagecapture.f1
    @androidx.annotation.o0
    Matrix p() {
        return this.f4297g;
    }

    @Override // androidx.camera.core.imagecapture.f1
    @androidx.annotation.o0
    List<androidx.camera.core.impl.r> q() {
        return this.f4301k;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("TakePictureRequest{appExecutor=");
        sb2.append(this.f4292b);
        sb2.append(", inMemoryCallback=");
        sb2.append(this.f4293c);
        sb2.append(", onDiskCallback=");
        sb2.append(this.f4294d);
        sb2.append(", outputFileOptions=");
        sb2.append(this.f4295e);
        sb2.append(", cropRect=");
        sb2.append(this.f4296f);
        sb2.append(", sensorToBufferTransform=");
        sb2.append(this.f4297g);
        sb2.append(", rotationDegrees=");
        sb2.append(this.f4298h);
        sb2.append(", jpegQuality=");
        sb2.append(this.f4299i);
        sb2.append(", captureMode=");
        sb2.append(this.f4300j);
        sb2.append(", sessionConfigCameraCaptureCallbacks=");
        return androidx.camera.camera2.internal.d.a(sb2, this.f4301k, "}");
    }
}