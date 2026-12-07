package androidx.camera.core.impl;

import android.util.Size;
import android.view.Surface;

/* JADX INFO: compiled from: AutoValue_OutputSurface.java */
/* JADX INFO: loaded from: classes.dex */
final class k extends n2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Surface f4551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Size f4552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f4553c;

    k(Surface surface, Size size, int i10) {
        if (surface == null) {
            throw new NullPointerException("Null surface");
        }
        this.f4551a = surface;
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.f4552b = size;
        this.f4553c = i10;
    }

    @Override // androidx.camera.core.impl.n2
    public int b() {
        return this.f4553c;
    }

    @Override // androidx.camera.core.impl.n2
    @androidx.annotation.o0
    public Size c() {
        return this.f4552b;
    }

    @Override // androidx.camera.core.impl.n2
    @androidx.annotation.o0
    public Surface d() {
        return this.f4551a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n2)) {
            return false;
        }
        n2 n2Var = (n2) obj;
        return this.f4551a.equals(n2Var.d()) && this.f4552b.equals(n2Var.c()) && this.f4553c == n2Var.b();
    }

    public int hashCode() {
        return ((((this.f4551a.hashCode() ^ 1000003) * 1000003) ^ this.f4552b.hashCode()) * 1000003) ^ this.f4553c;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("OutputSurface{surface=");
        sb2.append(this.f4551a);
        sb2.append(", size=");
        sb2.append(this.f4552b);
        sb2.append(", imageFormat=");
        return android.support.v4.media.b.a(sb2, this.f4553c, "}");
    }
}