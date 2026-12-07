package androidx.media3.exoplayer.video.spherical;

import android.opengl.Matrix;
import androidx.media3.common.util.b1;

/* JADX INFO: compiled from: FrameRotationQueue.java */
/* JADX INFO: loaded from: classes3.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f54887a = new float[16];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float[] f54888b = new float[16];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b1<float[]> f54889c = new b1<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f54890d;

    public static void a(float[] fArr, float[] fArr2) {
        Matrix.setIdentityM(fArr, 0);
        float f10 = fArr2[10];
        float f11 = fArr2[8];
        float fSqrt = (float) Math.sqrt((f11 * f11) + (f10 * f10));
        float f12 = fArr2[10];
        fArr[0] = f12 / fSqrt;
        float f13 = fArr2[8];
        fArr[2] = f13 / fSqrt;
        fArr[8] = (-f13) / fSqrt;
        fArr[10] = f12 / fSqrt;
    }

    private static void b(float[] fArr, float[] fArr2) {
        float f10 = fArr2[0];
        float f11 = -fArr2[1];
        float f12 = -fArr2[2];
        float length = Matrix.length(f10, f11, f12);
        if (length != 0.0f) {
            Matrix.setRotateM(fArr, 0, (float) Math.toDegrees(length), f10 / length, f11 / length, f12 / length);
        } else {
            Matrix.setIdentityM(fArr, 0);
        }
    }

    public boolean c(float[] fArr, long j10) {
        float[] fArr2 = (float[]) this.f54889c.j(j10);
        if (fArr2 == null) {
            return false;
        }
        b(this.f54888b, fArr2);
        if (!this.f54890d) {
            a(this.f54887a, this.f54888b);
            this.f54890d = true;
        }
        Matrix.multiplyMM(fArr, 0, this.f54887a, 0, this.f54888b, 0);
        return true;
    }

    public void d() {
        this.f54889c.c();
        this.f54890d = false;
    }

    public void e(long j10, float[] fArr) {
        this.f54889c.a(j10, fArr);
    }
}