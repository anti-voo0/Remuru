package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.TextView;
import androidx.annotation.c1;
import d.a;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: AppCompatTextViewAutoSizeHelper.java */
/* JADX INFO: loaded from: classes.dex */
class j0 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f2867n = 12;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f2868o = 112;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f2869p = 1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static final float f2871r = -1.0f;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f2872s = 1048576;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f2873a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f2874b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f2875c = -1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f2876d = -1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f2877e = -1.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int[] f2878f = new int[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f2879g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private TextPaint f2880h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.o0
    private final TextView f2881i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Context f2882j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final d f2883k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f2865l = "ACTVAutoSizeHelper";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final RectF f2866m = new RectF();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @SuppressLint({"BanConcurrentHashMap"})
    private static ConcurrentHashMap<String, Method> f2870q = new ConcurrentHashMap<>();

    /* JADX INFO: compiled from: AppCompatTextViewAutoSizeHelper.java */
    @androidx.annotation.x0(23)
    private static final class a {
        private a() {
        }

        @androidx.annotation.u
        @androidx.annotation.o0
        static StaticLayout a(@androidx.annotation.o0 CharSequence charSequence, @androidx.annotation.o0 Layout.Alignment alignment, int i10, int i11, @androidx.annotation.o0 TextView textView, @androidx.annotation.o0 TextPaint textPaint, @androidx.annotation.o0 d dVar) {
            StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i10);
            StaticLayout.Builder hyphenationFrequency = builderObtain.setAlignment(alignment).setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier()).setIncludePad(textView.getIncludeFontPadding()).setBreakStrategy(textView.getBreakStrategy()).setHyphenationFrequency(textView.getHyphenationFrequency());
            if (i11 == -1) {
                i11 = Integer.MAX_VALUE;
            }
            hyphenationFrequency.setMaxLines(i11);
            try {
                dVar.a(builderObtain, textView);
            } catch (ClassCastException unused) {
            }
            return builderObtain.build();
        }
    }

    /* JADX INFO: compiled from: AppCompatTextViewAutoSizeHelper.java */
    @androidx.annotation.x0(23)
    private static class b extends d {
        b() {
        }

        @Override // androidx.appcompat.widget.j0.d
        void a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection((TextDirectionHeuristic) j0.m(textView, "getTextDirectionHeuristic", TextDirectionHeuristics.FIRSTSTRONG_LTR));
        }
    }

    /* JADX INFO: compiled from: AppCompatTextViewAutoSizeHelper.java */
    @androidx.annotation.x0(29)
    private static class c extends b {
        c() {
        }

        @Override // androidx.appcompat.widget.j0.b, androidx.appcompat.widget.j0.d
        void a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection(textView.getTextDirectionHeuristic());
        }

        @Override // androidx.appcompat.widget.j0.d
        boolean b(TextView textView) {
            return textView.isHorizontallyScrollable();
        }
    }

    /* JADX INFO: compiled from: AppCompatTextViewAutoSizeHelper.java */
    private static class d {
        d() {
        }

        void a(StaticLayout.Builder builder, TextView textView) {
        }

        boolean b(TextView textView) {
            return ((Boolean) j0.m(textView, "getHorizontallyScrolling", Boolean.FALSE)).booleanValue();
        }
    }

    j0(@androidx.annotation.o0 TextView textView) {
        this.f2881i = textView;
        this.f2882j = textView.getContext();
        if (Build.VERSION.SDK_INT >= 29) {
            this.f2883k = new c();
        } else {
            this.f2883k = new b();
        }
    }

    private int[] b(int[] iArr) {
        int length = iArr.length;
        if (length != 0) {
            Arrays.sort(iArr);
            ArrayList arrayList = new ArrayList();
            for (int i10 : iArr) {
                if (i10 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i10)) < 0) {
                    arrayList.add(Integer.valueOf(i10));
                }
            }
            if (length != arrayList.size()) {
                int size = arrayList.size();
                int[] iArr2 = new int[size];
                for (int i11 = 0; i11 < size; i11++) {
                    iArr2[i11] = ((Integer) arrayList.get(i11)).intValue();
                }
                return iArr2;
            }
        }
        return iArr;
    }

    private void c() {
        this.f2873a = 0;
        this.f2876d = -1.0f;
        this.f2877e = -1.0f;
        this.f2875c = -1.0f;
        this.f2878f = new int[0];
        this.f2874b = false;
    }

    private int e(RectF rectF) {
        int length = this.f2878f.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i10 = 1;
        int i11 = length - 1;
        int i12 = 0;
        while (i10 <= i11) {
            int i13 = (i10 + i11) / 2;
            if (x(this.f2878f[i13], rectF)) {
                int i14 = i13 + 1;
                i12 = i10;
                i10 = i14;
            } else {
                i12 = i13 - 1;
                i11 = i12;
            }
        }
        return this.f2878f[i12];
    }

    @androidx.annotation.q0
    private static Method k(@androidx.annotation.o0 String str) {
        try {
            Method declaredMethod = f2870q.get(str);
            if (declaredMethod == null && (declaredMethod = TextView.class.getDeclaredMethod(str, null)) != null) {
                declaredMethod.setAccessible(true);
                f2870q.put(str, declaredMethod);
            }
            return declaredMethod;
        } catch (Exception unused) {
            return null;
        }
    }

    @SuppressLint({"BanUncheckedReflection"})
    static <T> T m(@androidx.annotation.o0 Object obj, @androidx.annotation.o0 String str, @androidx.annotation.o0 T t10) {
        try {
            return (T) k(str).invoke(obj, null);
        } catch (Exception unused) {
            return t10;
        }
    }

    @SuppressLint({"BanUncheckedReflection"})
    private void s(float f10) {
        if (f10 != this.f2881i.getPaint().getTextSize()) {
            this.f2881i.getPaint().setTextSize(f10);
            boolean zIsInLayout = this.f2881i.isInLayout();
            if (this.f2881i.getLayout() != null) {
                this.f2874b = false;
                try {
                    Method methodK = k("nullLayouts");
                    if (methodK != null) {
                        methodK.invoke(this.f2881i, null);
                    }
                } catch (Exception unused) {
                }
                if (zIsInLayout) {
                    this.f2881i.forceLayout();
                } else {
                    this.f2881i.requestLayout();
                }
                this.f2881i.invalidate();
            }
        }
    }

    private boolean u() {
        if (y() && this.f2873a == 1) {
            if (!this.f2879g || this.f2878f.length == 0) {
                int iFloor = ((int) Math.floor((this.f2877e - this.f2876d) / this.f2875c)) + 1;
                int[] iArr = new int[iFloor];
                for (int i10 = 0; i10 < iFloor; i10++) {
                    iArr[i10] = Math.round((i10 * this.f2875c) + this.f2876d);
                }
                this.f2878f = b(iArr);
            }
            this.f2874b = true;
        } else {
            this.f2874b = false;
        }
        return this.f2874b;
    }

    private void v(TypedArray typedArray) {
        int length = typedArray.length();
        int[] iArr = new int[length];
        if (length > 0) {
            for (int i10 = 0; i10 < length; i10++) {
                iArr[i10] = typedArray.getDimensionPixelSize(i10, -1);
            }
            this.f2878f = b(iArr);
            w();
        }
    }

    private boolean w() {
        boolean z10 = this.f2878f.length > 0;
        this.f2879g = z10;
        if (z10) {
            this.f2873a = 1;
            this.f2876d = r0[0];
            this.f2877e = r0[r1 - 1];
            this.f2875c = -1.0f;
        }
        return z10;
    }

    private boolean x(int i10, RectF rectF) {
        CharSequence transformation;
        CharSequence text = this.f2881i.getText();
        TransformationMethod transformationMethod = this.f2881i.getTransformationMethod();
        if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, this.f2881i)) != null) {
            text = transformation;
        }
        int maxLines = this.f2881i.getMaxLines();
        l(i10);
        StaticLayout staticLayoutD = d(text, (Layout.Alignment) m(this.f2881i, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL), Math.round(rectF.right), maxLines);
        return (maxLines == -1 || (staticLayoutD.getLineCount() <= maxLines && staticLayoutD.getLineEnd(staticLayoutD.getLineCount() - 1) == text.length())) && ((float) staticLayoutD.getHeight()) <= rectF.bottom;
    }

    private boolean y() {
        return !(this.f2881i instanceof AppCompatEditText);
    }

    private void z(float f10, float f11, float f12) throws IllegalArgumentException {
        if (f10 <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f10 + "px) is less or equal to (0px)");
        }
        if (f11 <= f10) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f11 + "px) is less or equal to minimum auto-size text size (" + f10 + "px)");
        }
        if (f12 <= 0.0f) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f12 + "px) is less or equal to (0px)");
        }
        this.f2873a = 1;
        this.f2876d = f10;
        this.f2877e = f11;
        this.f2875c = f12;
        this.f2879g = false;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    void a() {
        if (n()) {
            if (this.f2874b) {
                if (this.f2881i.getMeasuredHeight() <= 0 || this.f2881i.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = this.f2883k.b(this.f2881i) ? 1048576 : (this.f2881i.getMeasuredWidth() - this.f2881i.getTotalPaddingLeft()) - this.f2881i.getTotalPaddingRight();
                int height = (this.f2881i.getHeight() - this.f2881i.getCompoundPaddingBottom()) - this.f2881i.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = f2866m;
                synchronized (rectF) {
                    try {
                        rectF.setEmpty();
                        rectF.right = measuredWidth;
                        rectF.bottom = height;
                        float fE = e(rectF);
                        if (fE != this.f2881i.getTextSize()) {
                            t(0, fE);
                        }
                    } finally {
                    }
                }
            }
            this.f2874b = true;
        }
    }

    @androidx.annotation.o0
    @androidx.annotation.m1
    StaticLayout d(@androidx.annotation.o0 CharSequence charSequence, @androidx.annotation.o0 Layout.Alignment alignment, int i10, int i11) {
        return a.a(charSequence, alignment, i10, i11, this.f2881i, this.f2880h, this.f2883k);
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    int f() {
        return Math.round(this.f2877e);
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    int g() {
        return Math.round(this.f2876d);
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    int h() {
        return Math.round(this.f2875c);
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    int[] i() {
        return this.f2878f;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    int j() {
        return this.f2873a;
    }

    @androidx.annotation.m1
    void l(int i10) {
        TextPaint textPaint = this.f2880h;
        if (textPaint == null) {
            this.f2880h = new TextPaint();
        } else {
            textPaint.reset();
        }
        this.f2880h.set(this.f2881i.getPaint());
        this.f2880h.setTextSize(i10);
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    boolean n() {
        return y() && this.f2873a != 0;
    }

    void o(@androidx.annotation.q0 AttributeSet attributeSet, int i10) {
        int resourceId;
        TypedArray typedArrayObtainStyledAttributes = this.f2882j.obtainStyledAttributes(attributeSet, a.m.f96284v0, i10, 0);
        TextView textView = this.f2881i;
        androidx.core.view.y1.G1(textView, textView.getContext(), a.m.f96284v0, attributeSet, typedArrayObtainStyledAttributes, i10, 0);
        if (typedArrayObtainStyledAttributes.hasValue(a.m.B0)) {
            this.f2873a = typedArrayObtainStyledAttributes.getInt(a.m.B0, 0);
        }
        float dimension = typedArrayObtainStyledAttributes.hasValue(a.m.A0) ? typedArrayObtainStyledAttributes.getDimension(a.m.A0, -1.0f) : -1.0f;
        float dimension2 = typedArrayObtainStyledAttributes.hasValue(a.m.f96308y0) ? typedArrayObtainStyledAttributes.getDimension(a.m.f96308y0, -1.0f) : -1.0f;
        float dimension3 = typedArrayObtainStyledAttributes.hasValue(a.m.f96300x0) ? typedArrayObtainStyledAttributes.getDimension(a.m.f96300x0, -1.0f) : -1.0f;
        if (typedArrayObtainStyledAttributes.hasValue(a.m.f96316z0) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(a.m.f96316z0, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            v(typedArrayObtainTypedArray);
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!y()) {
            this.f2873a = 0;
            return;
        }
        if (this.f2873a == 1) {
            if (!this.f2879g) {
                DisplayMetrics displayMetrics = this.f2882j.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(2, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                z(dimension2, dimension3, dimension);
            }
            u();
        }
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    void p(int i10, int i11, int i12, int i13) throws IllegalArgumentException {
        if (y()) {
            DisplayMetrics displayMetrics = this.f2882j.getResources().getDisplayMetrics();
            z(TypedValue.applyDimension(i13, i10, displayMetrics), TypedValue.applyDimension(i13, i11, displayMetrics), TypedValue.applyDimension(i13, i12, displayMetrics));
            if (u()) {
                a();
            }
        }
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    void q(@androidx.annotation.o0 int[] iArr, int i10) throws IllegalArgumentException {
        if (y()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i10 == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = this.f2882j.getResources().getDisplayMetrics();
                    for (int i11 = 0; i11 < length; i11++) {
                        iArrCopyOf[i11] = Math.round(TypedValue.applyDimension(i10, iArr[i11], displayMetrics));
                    }
                }
                this.f2878f = b(iArrCopyOf);
                if (!w()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                this.f2879g = false;
            }
            if (u()) {
                a();
            }
        }
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    void r(int i10) {
        if (y()) {
            if (i10 == 0) {
                c();
                return;
            }
            if (i10 != 1) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Unknown auto-size text type: ", i10));
            }
            DisplayMetrics displayMetrics = this.f2882j.getResources().getDisplayMetrics();
            z(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (u()) {
                a();
            }
        }
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    void t(int i10, float f10) {
        Context context = this.f2882j;
        s(TypedValue.applyDimension(i10, f10, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics()));
    }
}