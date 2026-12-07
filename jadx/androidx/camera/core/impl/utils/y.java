package androidx.camera.core.impl.utils;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import android.util.SizeF;
import androidx.annotation.o0;
import java.util.Locale;

/* JADX INFO: compiled from: TransformUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final RectF f4925a = new RectF(-1.0f, -1.0f, 1.0f, 1.0f);

    private y() {
    }

    @o0
    public static float[] A(@o0 Size size) {
        return new float[]{0.0f, 0.0f, size.getWidth(), 0.0f, size.getWidth(), size.getHeight(), 0.0f, size.getHeight()};
    }

    @o0
    public static Matrix B(@o0 Matrix matrix, @o0 Rect rect) {
        Matrix matrix2 = new Matrix(matrix);
        matrix2.postTranslate(-rect.left, -rect.top);
        return matrix2;
    }

    @o0
    public static RectF C(@o0 float[] fArr) {
        return new RectF(o(fArr[0], fArr[2], fArr[4], fArr[6]), o(fArr[1], fArr[3], fArr[5], fArr[7]), n(fArr[0], fArr[2], fArr[4], fArr[6]), n(fArr[1], fArr[3], fArr[5], fArr[7]));
    }

    public static int D(int i10) {
        return ((i10 % 360) + 360) % 360;
    }

    public static float a(float f10, float f11, float f12, float f13) {
        float f14 = (f11 * f13) + (f10 * f12);
        float f15 = (f10 * f13) - (f11 * f12);
        double dSqrt = Math.sqrt((f11 * f11) + (f10 * f10)) * Math.sqrt((f13 * f13) + (f12 * f12));
        return (float) Math.toDegrees(Math.atan2(((double) f15) / dSqrt, ((double) f14) / dSqrt));
    }

    @o0
    public static Matrix b(int i10, int i11, int i12) {
        Matrix matrix = new Matrix();
        float f10 = i11;
        float f11 = i12;
        RectF rectF = new RectF(0.0f, 0.0f, f10, f11);
        RectF rectF2 = f4925a;
        Matrix.ScaleToFit scaleToFit = Matrix.ScaleToFit.FILL;
        matrix.setRectToRect(rectF, rectF2, scaleToFit);
        switch (i10) {
            case 2:
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 3:
                matrix.postRotate(180.0f);
                break;
            case 4:
                matrix.postScale(1.0f, -1.0f);
                break;
            case 5:
                matrix.postScale(-1.0f, 1.0f);
                matrix.postRotate(270.0f);
                rectF = new RectF(0.0f, 0.0f, f11, f10);
                break;
            case 6:
                matrix.postRotate(90.0f);
                rectF = new RectF(0.0f, 0.0f, f11, f10);
                break;
            case 7:
                matrix.postScale(-1.0f, 1.0f);
                matrix.postRotate(90.0f);
                rectF = new RectF(0.0f, 0.0f, f11, f10);
                break;
            case 8:
                matrix.postRotate(270.0f);
                rectF = new RectF(0.0f, 0.0f, f11, f10);
                break;
        }
        Matrix matrix2 = new Matrix();
        matrix2.setRectToRect(rectF2, rectF, scaleToFit);
        matrix.postConcat(matrix2);
        return matrix;
    }

    @o0
    public static Matrix c(@o0 Rect rect) {
        return d(new RectF(rect));
    }

    @o0
    public static Matrix d(@o0 RectF rectF) {
        Matrix matrix = new Matrix();
        matrix.setRectToRect(f4925a, rectF, Matrix.ScaleToFit.FILL);
        return matrix;
    }

    @o0
    public static Matrix e(@o0 RectF rectF, @o0 RectF rectF2, int i10) {
        return f(rectF, rectF2, i10, false);
    }

    @o0
    public static Matrix f(@o0 RectF rectF, @o0 RectF rectF2, int i10, boolean z10) {
        Matrix matrix = new Matrix();
        matrix.setRectToRect(rectF, f4925a, Matrix.ScaleToFit.FILL);
        matrix.postRotate(i10);
        if (z10) {
            matrix.postScale(-1.0f, 1.0f);
        }
        matrix.postConcat(d(rectF2));
        return matrix;
    }

    @o0
    public static Size g(@o0 Rect rect, int i10) {
        return v(p(rect), i10);
    }

    public static int h(@o0 Matrix matrix) {
        matrix.getValues(new float[9]);
        return D((int) Math.round(Math.atan2(r0[3], r0[0]) * 57.29577951308232d));
    }

    public static boolean i(@o0 Rect rect, @o0 Size size) {
        return (rect.left == 0 && rect.top == 0 && rect.width() == size.getWidth() && rect.height() == size.getHeight()) ? false : true;
    }

    public static boolean j(int i10) {
        if (i10 == 90 || i10 == 270) {
            return true;
        }
        if (i10 == 0 || i10 == 180) {
            return false;
        }
        throw new IllegalArgumentException(android.support.v4.media.a.a("Invalid rotation degrees: ", i10));
    }

    public static boolean k(@o0 Size size, @o0 Size size2) {
        return l(size, false, size2, false);
    }

    public static boolean l(@o0 Size size, boolean z10, @o0 Size size2, boolean z11) {
        float width;
        float width2;
        float width3;
        float width4;
        if (z10) {
            width = size.getWidth() / size.getHeight();
            width2 = width;
        } else {
            width = (size.getWidth() + 1.0f) / (size.getHeight() - 1.0f);
            width2 = (size.getWidth() - 1.0f) / (size.getHeight() + 1.0f);
        }
        if (z11) {
            width3 = size2.getWidth() / size2.getHeight();
            width4 = width3;
        } else {
            width3 = (size2.getWidth() - 1.0f) / (size2.getHeight() + 1.0f);
            width4 = (size2.getWidth() + 1.0f) / (size2.getHeight() - 1.0f);
        }
        return width >= width3 && width4 >= width2;
    }

    public static boolean m(@o0 Matrix matrix) {
        float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
        matrix.mapVectors(fArr);
        return a(fArr[0], fArr[1], fArr[2], fArr[3]) > 0.0f;
    }

    public static float n(float f10, float f11, float f12, float f13) {
        return Math.max(Math.max(f10, f11), Math.max(f12, f13));
    }

    public static float o(float f10, float f11, float f12, float f13) {
        return Math.min(Math.min(f10, f11), Math.min(f12, f13));
    }

    @o0
    public static Size p(@o0 Rect rect) {
        return new Size(rect.width(), rect.height());
    }

    @o0
    public static String q(@o0 Rect rect) {
        return String.format(Locale.US, "%s(%dx%d)", rect, Integer.valueOf(rect.width()), Integer.valueOf(rect.height()));
    }

    @o0
    public static float[] r(@o0 RectF rectF) {
        float f10 = rectF.left;
        float f11 = rectF.top;
        float f12 = rectF.right;
        float f13 = rectF.bottom;
        return new float[]{f10, f11, f12, f11, f12, f13, f10, f13};
    }

    @o0
    public static Size s(@o0 Size size) {
        return new Size(size.getHeight(), size.getWidth());
    }

    @o0
    public static SizeF t(@o0 SizeF sizeF) {
        return new SizeF(sizeF.getHeight(), sizeF.getWidth());
    }

    @o0
    public static RectF u(@o0 RectF rectF, int i10) {
        androidx.core.util.t.b(i10 % 90 == 0, "Invalid rotation degrees: " + i10);
        return j(D(i10)) ? new RectF(0.0f, 0.0f, rectF.height(), rectF.width()) : rectF;
    }

    @o0
    public static Size v(@o0 Size size, int i10) {
        androidx.core.util.t.b(i10 % 90 == 0, "Invalid rotation degrees: " + i10);
        return j(D(i10)) ? s(size) : size;
    }

    @o0
    public static Rect w(@o0 Size size) {
        return x(size, 0, 0);
    }

    @o0
    public static Rect x(@o0 Size size, int i10, int i11) {
        return new Rect(i10, i11, size.getWidth() + i10, size.getHeight() + i11);
    }

    @o0
    public static RectF y(@o0 Size size) {
        return z(size, 0, 0);
    }

    @o0
    public static RectF z(@o0 Size size, int i10, int i11) {
        return new RectF(i10, i11, size.getWidth() + i10, size.getHeight() + i11);
    }
}