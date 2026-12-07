package androidx.camera.core.imagecapture;

import android.graphics.Bitmap;
import androidx.camera.core.imagecapture.i;

/* JADX INFO: compiled from: AutoValue_Bitmap2JpegBytes_In.java */
/* JADX INFO: loaded from: classes.dex */
final class a extends i.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.camera.core.processing.b0<Bitmap> f4248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f4249b;

    a(androidx.camera.core.processing.b0<Bitmap> b0Var, int i10) {
        if (b0Var == null) {
            throw new NullPointerException("Null packet");
        }
        this.f4248a = b0Var;
        this.f4249b = i10;
    }

    @Override // androidx.camera.core.imagecapture.i.b
    int a() {
        return this.f4249b;
    }

    @Override // androidx.camera.core.imagecapture.i.b
    androidx.camera.core.processing.b0<Bitmap> b() {
        return this.f4248a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i.b)) {
            return false;
        }
        i.b bVar = (i.b) obj;
        return this.f4248a.equals(bVar.b()) && this.f4249b == bVar.a();
    }

    public int hashCode() {
        return ((this.f4248a.hashCode() ^ 1000003) * 1000003) ^ this.f4249b;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("In{packet=");
        sb2.append(this.f4248a);
        sb2.append(", jpegQuality=");
        return android.support.v4.media.b.a(sb2, this.f4249b, "}");
    }
}