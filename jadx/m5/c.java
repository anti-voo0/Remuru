package m5;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import androidx.annotation.c1;
import androidx.annotation.f;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.android.material.internal.c0;
import k5.a;

/* JADX INFO: compiled from: MaterialDialogs.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public class c {
    private c() {
    }

    @o0
    public static Rect a(@o0 Context context, @f int i10, int i11) {
        TypedArray typedArrayK = c0.k(context, null, a.o.f106503l5, i10, i11, new int[0]);
        int dimensionPixelSize = typedArrayK.getDimensionPixelSize(a.o.f106548o5, context.getResources().getDimensionPixelSize(a.f.qe));
        int dimensionPixelSize2 = typedArrayK.getDimensionPixelSize(a.o.f106563p5, context.getResources().getDimensionPixelSize(a.f.re));
        int dimensionPixelSize3 = typedArrayK.getDimensionPixelSize(a.o.f106533n5, context.getResources().getDimensionPixelSize(a.f.pe));
        int dimensionPixelSize4 = typedArrayK.getDimensionPixelSize(a.o.f106518m5, context.getResources().getDimensionPixelSize(a.f.oe));
        typedArrayK.recycle();
        int layoutDirection = context.getResources().getConfiguration().getLayoutDirection();
        int i12 = layoutDirection == 1 ? dimensionPixelSize3 : dimensionPixelSize;
        if (layoutDirection != 1) {
            dimensionPixelSize = dimensionPixelSize3;
        }
        return new Rect(i12, dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize4);
    }

    @o0
    public static InsetDrawable b(@q0 Drawable drawable, @o0 Rect rect) {
        return new InsetDrawable(drawable, rect.left, rect.top, rect.right, rect.bottom);
    }
}