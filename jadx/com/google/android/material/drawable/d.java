package com.google.android.material.drawable;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Xml;
import androidx.annotation.c1;
import androidx.annotation.l;
import androidx.annotation.o0;
import androidx.annotation.o1;
import androidx.annotation.q0;
import androidx.annotation.u;
import androidx.annotation.u0;
import androidx.annotation.x0;
import androidx.compose.ui.graphics.layer.n0;
import java.io.IOException;
import java.util.Arrays;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: DrawableUtils.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f79252a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f79253b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f79254c = -1;

    /* JADX INFO: compiled from: DrawableUtils.java */
    private static class a {
        private a() {
        }

        @u
        static void a(@o0 Outline outline, @o0 Path path) {
            outline.setConvexPath(path);
        }
    }

    /* JADX INFO: compiled from: DrawableUtils.java */
    @x0(30)
    private static class b {
        private b() {
        }

        @u
        static void a(@o0 Outline outline, @o0 Path path) {
            n0.a(outline, path);
        }
    }

    private d() {
    }

    @q0
    public static Drawable a(@q0 Drawable drawable, @q0 Drawable drawable2) {
        return b(drawable, drawable2, -1, -1);
    }

    @q0
    public static Drawable b(@q0 Drawable drawable, @q0 Drawable drawable2, @u0 int i10, @u0 int i11) {
        if (drawable == null) {
            return drawable2;
        }
        if (drawable2 == null) {
            return drawable;
        }
        if (i10 == -1) {
            i10 = i(drawable, drawable2);
        }
        if (i11 == -1) {
            i11 = h(drawable, drawable2);
        }
        if (i10 > drawable.getIntrinsicWidth() || i11 > drawable.getIntrinsicHeight()) {
            float f10 = i10 / i11;
            if (f10 >= drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight()) {
                int intrinsicWidth = drawable.getIntrinsicWidth();
                i11 = (int) (intrinsicWidth / f10);
                i10 = intrinsicWidth;
            } else {
                i11 = drawable.getIntrinsicHeight();
                i10 = (int) (f10 * i11);
            }
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{drawable, drawable2});
        layerDrawable.setLayerSize(1, i10, i11);
        layerDrawable.setLayerGravity(1, 17);
        return layerDrawable;
    }

    @q0
    public static Drawable c(@q0 Drawable drawable, @q0 ColorStateList colorStateList, @q0 PorterDuff.Mode mode) {
        return e(drawable, colorStateList, mode, false);
    }

    @q0
    public static Drawable d(@q0 Drawable drawable, @q0 ColorStateList colorStateList, @q0 PorterDuff.Mode mode) {
        return e(drawable, colorStateList, mode, false);
    }

    @q0
    private static Drawable e(@q0 Drawable drawable, @q0 ColorStateList colorStateList, @q0 PorterDuff.Mode mode, boolean z10) {
        if (drawable == null) {
            return null;
        }
        if (colorStateList == null) {
            if (z10) {
                drawable.mutate();
            }
            return drawable;
        }
        Drawable drawableMutate = drawable.mutate();
        if (mode != null) {
            drawableMutate.setTintMode(mode);
        }
        return drawableMutate;
    }

    @o0
    public static int[] f(@o0 int[] iArr) {
        for (int i10 = 0; i10 < iArr.length; i10++) {
            int i11 = iArr[i10];
            if (i11 == 16842912) {
                return iArr;
            }
            if (i11 == 0) {
                int[] iArr2 = (int[]) iArr.clone();
                iArr2[i10] = 16842912;
                return iArr2;
            }
        }
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length + 1);
        iArrCopyOf[iArr.length] = 16842912;
        return iArrCopyOf;
    }

    @q0
    public static ColorStateList g(@q0 Drawable drawable) {
        if (drawable instanceof ColorDrawable) {
            return ColorStateList.valueOf(((ColorDrawable) drawable).getColor());
        }
        if (Build.VERSION.SDK_INT < 29 || !com.google.android.material.drawable.a.a(drawable)) {
            return null;
        }
        return com.google.android.material.drawable.b.a(drawable).getColorStateList();
    }

    private static int h(@o0 Drawable drawable, @o0 Drawable drawable2) {
        int intrinsicHeight = drawable2.getIntrinsicHeight();
        return intrinsicHeight != -1 ? intrinsicHeight : drawable.getIntrinsicHeight();
    }

    private static int i(@o0 Drawable drawable, @o0 Drawable drawable2) {
        int intrinsicWidth = drawable2.getIntrinsicWidth();
        return intrinsicWidth != -1 ? intrinsicWidth : drawable.getIntrinsicWidth();
    }

    @o0
    public static int[] j(@o0 int[] iArr) {
        int[] iArr2 = new int[iArr.length];
        int i10 = 0;
        for (int i11 : iArr) {
            if (i11 != 16842912) {
                iArr2[i10] = i11;
                i10++;
            }
        }
        return iArr2;
    }

    @o0
    public static AttributeSet k(@o0 Context context, @o1 int i10, @o0 CharSequence charSequence) {
        int next;
        try {
            XmlResourceParser xml = context.getResources().getXml(i10);
            do {
                next = xml.next();
                if (next == 2) {
                    break;
                }
            } while (next != 1);
            if (next != 2) {
                throw new XmlPullParserException("No start tag found");
            }
            if (TextUtils.equals(xml.getName(), charSequence)) {
                return Xml.asAttributeSet(xml);
            }
            throw new XmlPullParserException("Must have a <" + ((Object) charSequence) + "> start tag");
        } catch (IOException e10) {
            e = e10;
            Resources.NotFoundException notFoundException = new Resources.NotFoundException(androidx.camera.core.processing.util.d.a(i10, new StringBuilder("Can't load badge resource ID #0x")));
            notFoundException.initCause(e);
            throw notFoundException;
        } catch (XmlPullParserException e11) {
            e = e11;
            Resources.NotFoundException notFoundException2 = new Resources.NotFoundException(androidx.camera.core.processing.util.d.a(i10, new StringBuilder("Can't load badge resource ID #0x")));
            notFoundException2.initCause(e);
            throw notFoundException2;
        }
    }

    public static void l(@o0 Outline outline, @o0 Path path) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30) {
            b.a(outline, path);
            return;
        }
        if (i10 >= 29) {
            try {
                a.a(outline, path);
            } catch (IllegalArgumentException unused) {
            }
        } else if (path.isConvex()) {
            a.a(outline, path);
        }
    }

    public static void m(@q0 RippleDrawable rippleDrawable, int i10) {
        rippleDrawable.setRadius(i10);
    }

    public static void n(@o0 Drawable drawable, @l int i10) {
        if (i10 != 0) {
            drawable.setTint(i10);
        } else {
            drawable.setTintList(null);
        }
    }

    @q0
    public static PorterDuffColorFilter o(@o0 Drawable drawable, @q0 ColorStateList colorStateList, @q0 PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(drawable.getState(), 0), mode);
    }
}