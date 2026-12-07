package androidx.camera.core.imagecapture;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.Image;
import androidx.annotation.c1;
import androidx.camera.core.c2;
import androidx.camera.core.impl.j3;
import androidx.camera.core.impl.utils.l;
import androidx.camera.core.internal.utils.ImageUtil;
import androidx.camera.core.y1;
import java.nio.ByteBuffer;
import java.util.Objects;

/* JADX INFO: compiled from: RgbaImageProxy.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
public final class u0 implements c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f4367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f4368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f4369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.o0
    private final Rect f4370d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.annotation.b0("mLock")
    c2.a[] f4371e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.o0
    private final y1 f4372f;

    /* JADX INFO: compiled from: RgbaImageProxy.java */
    class a implements c2.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f4373a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f4374b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ByteBuffer f4375c;

        a(int i10, int i11, ByteBuffer byteBuffer) {
            this.f4373a = i10;
            this.f4374b = i11;
            this.f4375c = byteBuffer;
        }

        @Override // androidx.camera.core.c2.a
        public int a() {
            return this.f4373a;
        }

        @Override // androidx.camera.core.c2.a
        public int b() {
            return this.f4374b;
        }

        @Override // androidx.camera.core.c2.a
        @androidx.annotation.o0
        public ByteBuffer getBuffer() {
            return this.f4375c;
        }
    }

    /* JADX INFO: compiled from: RgbaImageProxy.java */
    class b implements y1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f4376a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f4377b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Matrix f4378c;

        b(long j10, int i10, Matrix matrix) {
            this.f4376a = j10;
            this.f4377b = i10;
            this.f4378c = matrix;
        }

        @Override // androidx.camera.core.y1
        @androidx.annotation.o0
        public j3 a() {
            throw new UnsupportedOperationException("Custom ImageProxy does not contain TagBundle");
        }

        @Override // androidx.camera.core.y1
        public void b(@androidx.annotation.o0 l.b bVar) {
            throw new UnsupportedOperationException("Custom ImageProxy does not contain Exif data.");
        }

        @Override // androidx.camera.core.y1
        public int c() {
            return this.f4377b;
        }

        @Override // androidx.camera.core.y1
        public long d() {
            return this.f4376a;
        }

        @Override // androidx.camera.core.y1
        @androidx.annotation.o0
        public Matrix e() {
            return new Matrix(this.f4378c);
        }
    }

    public u0(@androidx.annotation.o0 androidx.camera.core.processing.b0<Bitmap> b0Var) {
        this(b0Var.c(), b0Var.b(), b0Var.f(), b0Var.g(), b0Var.a().d());
    }

    private void a() {
        synchronized (this.f4367a) {
            androidx.core.util.t.o(this.f4371e != null, "The image is closed.");
        }
    }

    private static y1 c(long j10, int i10, @androidx.annotation.o0 Matrix matrix) {
        return new b(j10, i10, matrix);
    }

    private static c2.a d(@androidx.annotation.o0 ByteBuffer byteBuffer, int i10, int i11) {
        return new a(i10, i11, byteBuffer);
    }

    @androidx.annotation.o0
    public Bitmap b() {
        Bitmap bitmapE;
        synchronized (this.f4367a) {
            a();
            bitmapE = ImageUtil.e(w1(), getWidth(), getHeight());
        }
        return bitmapE;
    }

    @Override // androidx.camera.core.c2
    @androidx.annotation.o0
    public Rect b4() {
        Rect rect;
        synchronized (this.f4367a) {
            a();
            rect = this.f4370d;
        }
        return rect;
    }

    @Override // androidx.camera.core.c2, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f4367a) {
            a();
            this.f4371e = null;
        }
    }

    @Override // androidx.camera.core.c2
    public int getFormat() {
        synchronized (this.f4367a) {
            a();
        }
        return 1;
    }

    @Override // androidx.camera.core.c2
    public int getHeight() {
        int i10;
        synchronized (this.f4367a) {
            a();
            i10 = this.f4369c;
        }
        return i10;
    }

    @Override // androidx.camera.core.c2
    public int getWidth() {
        int i10;
        synchronized (this.f4367a) {
            a();
            i10 = this.f4368b;
        }
        return i10;
    }

    @Override // androidx.camera.core.c2
    @androidx.annotation.q0
    @androidx.camera.core.o0
    public Image i0() {
        synchronized (this.f4367a) {
            a();
        }
        return null;
    }

    @Override // androidx.camera.core.c2
    @androidx.annotation.o0
    public y1 l2() {
        y1 y1Var;
        synchronized (this.f4367a) {
            a();
            y1Var = this.f4372f;
        }
        return y1Var;
    }

    @Override // androidx.camera.core.c2
    public void r3(@androidx.annotation.q0 Rect rect) {
        synchronized (this.f4367a) {
            try {
                a();
                if (rect != null) {
                    this.f4370d.set(rect);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.c2
    @androidx.annotation.o0
    public c2.a[] w1() {
        c2.a[] aVarArr;
        synchronized (this.f4367a) {
            a();
            c2.a[] aVarArr2 = this.f4371e;
            Objects.requireNonNull(aVarArr2);
            aVarArr = aVarArr2;
        }
        return aVarArr;
    }

    public u0(@androidx.annotation.o0 Bitmap bitmap, @androidx.annotation.o0 Rect rect, int i10, @androidx.annotation.o0 Matrix matrix, long j10) {
        this(ImageUtil.g(bitmap), 4, bitmap.getWidth(), bitmap.getHeight(), rect, i10, matrix, j10);
    }

    public u0(@androidx.annotation.o0 ByteBuffer byteBuffer, int i10, int i11, int i12, @androidx.annotation.o0 Rect rect, int i13, @androidx.annotation.o0 Matrix matrix, long j10) {
        this.f4367a = new Object();
        this.f4368b = i11;
        this.f4369c = i12;
        this.f4370d = rect;
        this.f4372f = new b(j10, i13, matrix);
        byteBuffer.rewind();
        this.f4371e = new c2.a[]{new a(i11 * i10, i10, byteBuffer)};
    }
}