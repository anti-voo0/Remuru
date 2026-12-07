package androidx.camera.core.impl.utils;

import android.opengl.Matrix;
import androidx.annotation.o0;
import java.util.Locale;

/* JADX INFO: compiled from: MatrixExt.java */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float[] f4918a = new float[16];

    private r() {
    }

    private static void a(float[] fArr, float f10, float f11) {
        Matrix.translateM(fArr, 0, -f10, -f11, 0.0f);
    }

    private static void b(float[] fArr, float f10, float f11) {
        Matrix.translateM(fArr, 0, f10, f11, 0.0f);
    }

    public static void c(@o0 float[] fArr, float f10, float f11, float f12) throws Throwable {
        float[] fArr2 = f4918a;
        synchronized (fArr2) {
            try {
                Matrix.setIdentityM(fArr2, 0);
                b(fArr2, f11, f12);
                Matrix.rotateM(fArr2, 0, f10, 0.0f, 0.0f, 1.0f);
                a(fArr2, f11, f12);
            } catch (Throwable th) {
                th = th;
            }
            try {
                Matrix.multiplyMM(fArr, 0, fArr2, 0, fArr, 0);
            } catch (Throwable th2) {
                th = th2;
                fArr2 = fArr2;
                Throwable th3 = th;
                throw th3;
            }
        }
    }

    public static void d(@o0 float[] fArr, float f10, float f11, float f12) {
        b(fArr, f11, f12);
        Matrix.rotateM(fArr, 0, f10, 0.0f, 0.0f, 1.0f);
        a(fArr, f11, f12);
    }

    public static void e(@o0 float[] fArr, float f10) {
        b(fArr, 0.0f, f10);
        Matrix.scaleM(fArr, 0, 1.0f, -1.0f, 1.0f);
        a(fArr, 0.0f, f10);
    }

    public static void f(@o0 float[] fArr, float f10, float f11, float f12) {
        Matrix.setIdentityM(fArr, 0);
        d(fArr, f10, f11, f12);
    }

    @o0
    public static String g(@o0 float[] fArr, int i10) {
        return String.format(Locale.US, "Matrix:\n%2.1f %2.1f %2.1f %2.1f\n%2.1f %2.1f %2.1f %2.1f\n%2.1f %2.1f %2.1f %2.1f\n%2.1f %2.1f %2.1f %2.1f", Float.valueOf(fArr[i10]), Float.valueOf(fArr[i10 + 4]), Float.valueOf(fArr[i10 + 8]), Float.valueOf(fArr[i10 + 12]), Float.valueOf(fArr[i10 + 1]), Float.valueOf(fArr[i10 + 5]), Float.valueOf(fArr[i10 + 9]), Float.valueOf(fArr[i10 + 13]), Float.valueOf(fArr[i10 + 2]), Float.valueOf(fArr[i10 + 6]), Float.valueOf(fArr[i10 + 10]), Float.valueOf(fArr[i10 + 14]), Float.valueOf(fArr[i10 + 3]), Float.valueOf(fArr[i10 + 7]), Float.valueOf(fArr[i10 + 11]), Float.valueOf(fArr[i10 + 15]));
    }
}