package androidx.camera.core.processing;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;

/* JADX INFO: compiled from: AutoValue_Packet.java */
/* JADX INFO: loaded from: classes.dex */
final class b<T> extends b0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f5211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.camera.core.impl.utils.j f5212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f5213c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Size f5214d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Rect f5215e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f5216f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Matrix f5217g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final androidx.camera.core.impl.v f5218h;

    b(T t10, @androidx.annotation.q0 androidx.camera.core.impl.utils.j jVar, int i10, Size size, Rect rect, int i11, Matrix matrix, androidx.camera.core.impl.v vVar) {
        if (t10 == null) {
            throw new NullPointerException("Null data");
        }
        this.f5211a = t10;
        this.f5212b = jVar;
        this.f5213c = i10;
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.f5214d = size;
        if (rect == null) {
            throw new NullPointerException("Null cropRect");
        }
        this.f5215e = rect;
        this.f5216f = i11;
        if (matrix == null) {
            throw new NullPointerException("Null sensorToBufferTransform");
        }
        this.f5217g = matrix;
        if (vVar == null) {
            throw new NullPointerException("Null cameraCaptureResult");
        }
        this.f5218h = vVar;
    }

    @Override // androidx.camera.core.processing.b0
    @androidx.annotation.o0
    public androidx.camera.core.impl.v a() {
        return this.f5218h;
    }

    @Override // androidx.camera.core.processing.b0
    @androidx.annotation.o0
    public Rect b() {
        return this.f5215e;
    }

    @Override // androidx.camera.core.processing.b0
    @androidx.annotation.o0
    public T c() {
        return this.f5211a;
    }

    @Override // androidx.camera.core.processing.b0
    @androidx.annotation.q0
    public androidx.camera.core.impl.utils.j d() {
        return this.f5212b;
    }

    @Override // androidx.camera.core.processing.b0
    public int e() {
        return this.f5213c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        if (!this.f5211a.equals(b0Var.c())) {
            return false;
        }
        androidx.camera.core.impl.utils.j jVar = this.f5212b;
        if (jVar == null) {
            if (b0Var.d() != null) {
                return false;
            }
        } else if (!jVar.equals(b0Var.d())) {
            return false;
        }
        return this.f5213c == b0Var.e() && this.f5214d.equals(b0Var.h()) && this.f5215e.equals(b0Var.b()) && this.f5216f == b0Var.f() && this.f5217g.equals(b0Var.g()) && this.f5218h.equals(b0Var.a());
    }

    @Override // androidx.camera.core.processing.b0
    public int f() {
        return this.f5216f;
    }

    @Override // androidx.camera.core.processing.b0
    @androidx.annotation.o0
    public Matrix g() {
        return this.f5217g;
    }

    @Override // androidx.camera.core.processing.b0
    @androidx.annotation.o0
    public Size h() {
        return this.f5214d;
    }

    public int hashCode() {
        int iHashCode = (this.f5211a.hashCode() ^ 1000003) * 1000003;
        androidx.camera.core.impl.utils.j jVar = this.f5212b;
        return ((((((((((((iHashCode ^ (jVar == null ? 0 : jVar.hashCode())) * 1000003) ^ this.f5213c) * 1000003) ^ this.f5214d.hashCode()) * 1000003) ^ this.f5215e.hashCode()) * 1000003) ^ this.f5216f) * 1000003) ^ this.f5217g.hashCode()) * 1000003) ^ this.f5218h.hashCode();
    }

    public String toString() {
        return "Packet{data=" + this.f5211a + ", exif=" + this.f5212b + ", format=" + this.f5213c + ", size=" + this.f5214d + ", cropRect=" + this.f5215e + ", rotationDegrees=" + this.f5216f + ", sensorToBufferTransform=" + this.f5217g + ", cameraCaptureResult=" + this.f5218h + "}";
    }
}