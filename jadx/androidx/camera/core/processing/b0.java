package androidx.camera.core.processing;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.c2;
import androidx.camera.core.internal.utils.ImageUtil;

/* JADX INFO: compiled from: Packet.java */
/* JADX INFO: loaded from: classes.dex */
@r5.c
public abstract class b0<T> {
    @androidx.annotation.o0
    public static b0<Bitmap> j(@androidx.annotation.o0 Bitmap bitmap, @androidx.annotation.o0 androidx.camera.core.impl.utils.j jVar, @androidx.annotation.o0 Rect rect, int i10, @androidx.annotation.o0 Matrix matrix, @androidx.annotation.o0 androidx.camera.core.impl.v vVar) {
        return new b(bitmap, jVar, 42, new Size(bitmap.getWidth(), bitmap.getHeight()), rect, i10, matrix, vVar);
    }

    @androidx.annotation.o0
    public static b0<c2> k(@androidx.annotation.o0 c2 c2Var, @androidx.annotation.q0 androidx.camera.core.impl.utils.j jVar, @androidx.annotation.o0 Rect rect, int i10, @androidx.annotation.o0 Matrix matrix, @androidx.annotation.o0 androidx.camera.core.impl.v vVar) {
        return l(c2Var, jVar, new Size(c2Var.getWidth(), c2Var.getHeight()), rect, i10, matrix, vVar);
    }

    @androidx.annotation.o0
    public static b0<c2> l(@androidx.annotation.o0 c2 c2Var, @androidx.annotation.q0 androidx.camera.core.impl.utils.j jVar, @androidx.annotation.o0 Size size, @androidx.annotation.o0 Rect rect, int i10, @androidx.annotation.o0 Matrix matrix, @androidx.annotation.o0 androidx.camera.core.impl.v vVar) {
        if (ImageUtil.n(c2Var.getFormat())) {
            androidx.core.util.t.m(jVar, "JPEG image must have Exif.");
        }
        return new b(c2Var, jVar, c2Var.getFormat(), size, rect, i10, matrix, vVar);
    }

    @androidx.annotation.o0
    public static b0<byte[]> m(@androidx.annotation.o0 byte[] bArr, @androidx.annotation.o0 androidx.camera.core.impl.utils.j jVar, int i10, @androidx.annotation.o0 Size size, @androidx.annotation.o0 Rect rect, int i11, @androidx.annotation.o0 Matrix matrix, @androidx.annotation.o0 androidx.camera.core.impl.v vVar) {
        return new b(bArr, jVar, i10, size, rect, i11, matrix, vVar);
    }

    @androidx.annotation.o0
    public abstract androidx.camera.core.impl.v a();

    @androidx.annotation.o0
    public abstract Rect b();

    @androidx.annotation.o0
    public abstract T c();

    @androidx.annotation.q0
    public abstract androidx.camera.core.impl.utils.j d();

    public abstract int e();

    public abstract int f();

    @androidx.annotation.o0
    public abstract Matrix g();

    @androidx.annotation.o0
    public abstract Size h();

    public boolean i() {
        return androidx.camera.core.impl.utils.y.i(b(), h());
    }
}