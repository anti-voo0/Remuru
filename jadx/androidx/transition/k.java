package androidx.transition;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.ImageView;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: ImageViewUtils.java */
/* JADX INFO: loaded from: classes3.dex */
class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f63630a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Field f63631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f63632c;

    /* JADX INFO: compiled from: ImageViewUtils.java */
    @androidx.annotation.x0(29)
    static class a {
        private a() {
        }

        static void a(ImageView imageView, Matrix matrix) {
            imageView.animateTransform(matrix);
        }
    }

    private k() {
    }

    static void a(ImageView imageView, Matrix matrix) {
        if (Build.VERSION.SDK_INT >= 29) {
            a.a(imageView, matrix);
            return;
        }
        if (matrix != null) {
            c(imageView, matrix);
            return;
        }
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            drawable.setBounds(0, 0, (imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight(), (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom());
            imageView.invalidate();
        }
    }

    @SuppressLint({"SoonBlockedPrivateApi"})
    private static void b() {
        if (f63632c) {
            return;
        }
        try {
            Field declaredField = ImageView.class.getDeclaredField("mDrawMatrix");
            f63631b = declaredField;
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException unused) {
        }
        f63632c = true;
    }

    @SuppressLint({"NewApi"})
    @androidx.annotation.x0(21)
    private static void c(ImageView imageView, Matrix matrix) {
        if (f63630a) {
            try {
                a.a(imageView, matrix);
            } catch (NoSuchMethodError unused) {
                f63630a = false;
            }
        }
    }
}