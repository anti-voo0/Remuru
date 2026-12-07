package androidx.camera.core.processing;

import androidx.camera.core.processing.s;
import androidx.concurrent.futures.d;

/* JADX INFO: compiled from: AutoValue_DefaultSurfaceProcessor_PendingSnapshot.java */
/* JADX INFO: loaded from: classes.dex */
final class a extends s.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d.a<Void> f5210c;

    a(int i10, int i11, d.a<Void> aVar) {
        this.f5208a = i10;
        this.f5209b = i11;
        if (aVar == null) {
            throw new NullPointerException("Null completer");
        }
        this.f5210c = aVar;
    }

    @Override // androidx.camera.core.processing.s.b
    @androidx.annotation.o0
    d.a<Void> a() {
        return this.f5210c;
    }

    @Override // androidx.camera.core.processing.s.b
    @androidx.annotation.g0(from = 0, to = 100)
    int b() {
        return this.f5208a;
    }

    @Override // androidx.camera.core.processing.s.b
    @androidx.annotation.g0(from = 0, to = 359)
    int c() {
        return this.f5209b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof s.b)) {
            return false;
        }
        s.b bVar = (s.b) obj;
        return this.f5208a == bVar.b() && this.f5209b == bVar.c() && this.f5210c.equals(bVar.a());
    }

    public int hashCode() {
        return ((((this.f5208a ^ 1000003) * 1000003) ^ this.f5209b) * 1000003) ^ this.f5210c.hashCode();
    }

    public String toString() {
        return "PendingSnapshot{jpegQuality=" + this.f5208a + ", rotationDegrees=" + this.f5209b + ", completer=" + this.f5210c + "}";
    }
}