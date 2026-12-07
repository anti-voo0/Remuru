package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.annotation.c1;
import androidx.core.content.res.i;

/* JADX INFO: compiled from: TintTypedArray.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
public class w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f3076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TypedArray f3077b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TypedValue f3078c;

    /* JADX INFO: compiled from: TintTypedArray.java */
    @androidx.annotation.x0(21)
    static class a {
        private a() {
        }

        @androidx.annotation.u
        static int a(TypedArray typedArray) {
            return typedArray.getChangingConfigurations();
        }

        @androidx.annotation.u
        static int b(TypedArray typedArray, int i10) {
            return typedArray.getType(i10);
        }
    }

    private w1(Context context, TypedArray typedArray) {
        this.f3076a = context;
        this.f3077b = typedArray;
    }

    public static w1 E(Context context, int i10, int[] iArr) {
        return new w1(context, context.obtainStyledAttributes(i10, iArr));
    }

    public static w1 F(Context context, AttributeSet attributeSet, int[] iArr) {
        return new w1(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static w1 G(Context context, AttributeSet attributeSet, int[] iArr, int i10, int i11) {
        return new w1(context, context.obtainStyledAttributes(attributeSet, iArr, i10, i11));
    }

    public boolean A(int i10, TypedValue typedValue) {
        return this.f3077b.getValue(i10, typedValue);
    }

    public TypedArray B() {
        return this.f3077b;
    }

    public boolean C(int i10) {
        return this.f3077b.hasValue(i10);
    }

    public int D() {
        return this.f3077b.length();
    }

    public TypedValue H(int i10) {
        return this.f3077b.peekValue(i10);
    }

    public void I() {
        this.f3077b.recycle();
    }

    public boolean a(int i10, boolean z10) {
        return this.f3077b.getBoolean(i10, z10);
    }

    @androidx.annotation.x0(21)
    public int b() {
        return a.a(this.f3077b);
    }

    public int c(int i10, int i11) {
        return this.f3077b.getColor(i10, i11);
    }

    public ColorStateList d(int i10) {
        int resourceId;
        ColorStateList colorStateList;
        return (!this.f3077b.hasValue(i10) || (resourceId = this.f3077b.getResourceId(i10, 0)) == 0 || (colorStateList = androidx.core.content.e.getColorStateList(this.f3076a, resourceId)) == null) ? this.f3077b.getColorStateList(i10) : colorStateList;
    }

    public float e(int i10, float f10) {
        return this.f3077b.getDimension(i10, f10);
    }

    public int f(int i10, int i11) {
        return this.f3077b.getDimensionPixelOffset(i10, i11);
    }

    public int g(int i10, int i11) {
        return this.f3077b.getDimensionPixelSize(i10, i11);
    }

    public Drawable h(int i10) {
        int resourceId;
        return (!this.f3077b.hasValue(i10) || (resourceId = this.f3077b.getResourceId(i10, 0)) == 0) ? this.f3077b.getDrawable(i10) : e.a.b(this.f3076a, resourceId);
    }

    public Drawable i(int i10) {
        int resourceId;
        if (!this.f3077b.hasValue(i10) || (resourceId = this.f3077b.getResourceId(i10, 0)) == 0) {
            return null;
        }
        return s.b().d(this.f3076a, resourceId, true);
    }

    public float j(int i10, float f10) {
        return this.f3077b.getFloat(i10, f10);
    }

    @androidx.annotation.q0
    public Typeface k(@androidx.annotation.i1 int i10, int i11, @androidx.annotation.q0 i.f fVar) {
        int resourceId = this.f3077b.getResourceId(i10, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f3078c == null) {
            this.f3078c = new TypedValue();
        }
        return androidx.core.content.res.i.k(this.f3076a, resourceId, this.f3078c, i11, fVar);
    }

    public float l(int i10, int i11, int i12, float f10) {
        return this.f3077b.getFraction(i10, i11, i12, f10);
    }

    public int m(int i10) {
        return this.f3077b.getIndex(i10);
    }

    public int n() {
        return this.f3077b.getIndexCount();
    }

    public int o(int i10, int i11) {
        return this.f3077b.getInt(i10, i11);
    }

    public int p(int i10, int i11) {
        return this.f3077b.getInteger(i10, i11);
    }

    public int q(int i10, int i11) {
        return this.f3077b.getLayoutDimension(i10, i11);
    }

    public int r(int i10, String str) {
        return this.f3077b.getLayoutDimension(i10, str);
    }

    public String s(int i10) {
        return this.f3077b.getNonResourceString(i10);
    }

    public String t() {
        return this.f3077b.getPositionDescription();
    }

    public int u(int i10, int i11) {
        return this.f3077b.getResourceId(i10, i11);
    }

    public Resources v() {
        return this.f3077b.getResources();
    }

    public String w(int i10) {
        return this.f3077b.getString(i10);
    }

    public CharSequence x(int i10) {
        return this.f3077b.getText(i10);
    }

    public CharSequence[] y(int i10) {
        return this.f3077b.getTextArray(i10);
    }

    public int z(int i10) {
        return a.b(this.f3077b, i10);
    }
}