package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.Image;
import androidx.camera.core.c2;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: AndroidImageProxy.java */
/* JADX INFO: loaded from: classes.dex */
final class a implements c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Image f4112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0016a[] f4113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y1 f4114c;

    /* JADX INFO: renamed from: androidx.camera.core.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AndroidImageProxy.java */
    private static final class C0016a implements c2.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Image.Plane f4115a;

        C0016a(Image.Plane plane) {
            this.f4115a = plane;
        }

        @Override // androidx.camera.core.c2.a
        public int a() {
            return this.f4115a.getRowStride();
        }

        @Override // androidx.camera.core.c2.a
        public int b() {
            return this.f4115a.getPixelStride();
        }

        @Override // androidx.camera.core.c2.a
        @androidx.annotation.o0
        public ByteBuffer getBuffer() {
            return this.f4115a.getBuffer();
        }
    }

    a(@androidx.annotation.o0 Image image) {
        this.f4112a = image;
        Image.Plane[] planes = image.getPlanes();
        if (planes != null) {
            this.f4113b = new C0016a[planes.length];
            for (int i10 = 0; i10 < planes.length; i10++) {
                this.f4113b[i10] = new C0016a(planes[i10]);
            }
        } else {
            this.f4113b = new C0016a[0];
        }
        this.f4114c = new i(androidx.camera.core.impl.j3.b(), image.getTimestamp(), 0, new Matrix());
    }

    @Override // androidx.camera.core.c2
    @androidx.annotation.o0
    public Rect b4() {
        return this.f4112a.getCropRect();
    }

    @Override // androidx.camera.core.c2, java.lang.AutoCloseable
    public void close() {
        this.f4112a.close();
    }

    @Override // androidx.camera.core.c2
    public int getFormat() {
        return this.f4112a.getFormat();
    }

    @Override // androidx.camera.core.c2
    public int getHeight() {
        return this.f4112a.getHeight();
    }

    @Override // androidx.camera.core.c2
    public int getWidth() {
        return this.f4112a.getWidth();
    }

    @Override // androidx.camera.core.c2
    @o0
    public Image i0() {
        return this.f4112a;
    }

    @Override // androidx.camera.core.c2
    @androidx.annotation.o0
    public y1 l2() {
        return this.f4114c;
    }

    @Override // androidx.camera.core.c2
    public void r3(@androidx.annotation.q0 Rect rect) {
        this.f4112a.setCropRect(rect);
    }

    @Override // androidx.camera.core.c2
    @androidx.annotation.o0
    public c2.a[] w1() {
        return this.f4113b;
    }
}