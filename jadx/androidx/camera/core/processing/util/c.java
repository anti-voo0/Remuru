package androidx.camera.core.processing.util;

import android.opengl.EGLSurface;
import androidx.annotation.o0;

/* JADX INFO: compiled from: AutoValue_OutputSurface.java */
/* JADX INFO: loaded from: classes.dex */
final class c extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EGLSurface f5403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f5405c;

    c(EGLSurface eGLSurface, int i10, int i11) {
        if (eGLSurface == null) {
            throw new NullPointerException("Null eglSurface");
        }
        this.f5403a = eGLSurface;
        this.f5404b = i10;
        this.f5405c = i11;
    }

    @Override // androidx.camera.core.processing.util.i
    @o0
    public EGLSurface a() {
        return this.f5403a;
    }

    @Override // androidx.camera.core.processing.util.i
    public int b() {
        return this.f5405c;
    }

    @Override // androidx.camera.core.processing.util.i
    public int c() {
        return this.f5404b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f5403a.equals(iVar.a()) && this.f5404b == iVar.c() && this.f5405c == iVar.b();
    }

    public int hashCode() {
        return ((((this.f5403a.hashCode() ^ 1000003) * 1000003) ^ this.f5404b) * 1000003) ^ this.f5405c;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("OutputSurface{eglSurface=");
        sb2.append(this.f5403a);
        sb2.append(", width=");
        sb2.append(this.f5404b);
        sb2.append(", height=");
        return android.support.v4.media.b.a(sb2, this.f5405c, "}");
    }
}