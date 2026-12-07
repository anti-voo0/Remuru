package androidx.cardview.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.l;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.u0;
import q.a;

/* JADX INFO: loaded from: classes.dex */
public class CardView extends FrameLayout {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int[] f5841h = {R.attr.colorBackground};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final e f5842i = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f5843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f5844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f5845c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f5846d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Rect f5847e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final Rect f5848f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final d f5849g;

    class a implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Drawable f5850a;

        a() {
        }

        @Override // androidx.cardview.widget.d
        public void a(int i10, int i11, int i12, int i13) {
            CardView.this.f5848f.set(i10, i11, i12, i13);
            CardView cardView = CardView.this;
            Rect rect = cardView.f5847e;
            CardView.super.setPadding(i10 + rect.left, i11 + rect.top, i12 + rect.right, i13 + rect.bottom);
        }

        @Override // androidx.cardview.widget.d
        public boolean b() {
            return CardView.this.E();
        }

        @Override // androidx.cardview.widget.d
        public void c(int i10, int i11) {
            CardView cardView = CardView.this;
            if (i10 > cardView.f5845c) {
                CardView.super.setMinimumWidth(i10);
            }
            CardView cardView2 = CardView.this;
            if (i11 > cardView2.f5846d) {
                CardView.super.setMinimumHeight(i11);
            }
        }

        @Override // androidx.cardview.widget.d
        public void d(Drawable drawable) {
            this.f5850a = drawable;
            CardView.this.setBackgroundDrawable(drawable);
        }

        @Override // androidx.cardview.widget.d
        public Drawable e() {
            return this.f5850a;
        }

        @Override // androidx.cardview.widget.d
        public boolean f() {
            return CardView.this.C();
        }

        @Override // androidx.cardview.widget.d
        public View g() {
            return CardView.this;
        }
    }

    public CardView(@o0 Context context) {
        this(context, null);
    }

    @u0
    public int A() {
        return this.f5847e.top;
    }

    public float B() {
        return f5842i.b(this.f5849g);
    }

    public boolean C() {
        return this.f5844b;
    }

    public float D() {
        return f5842i.a(this.f5849g);
    }

    public boolean E() {
        return this.f5843a;
    }

    public void F(@l int i10) {
        f5842i.o(this.f5849g, ColorStateList.valueOf(i10));
    }

    public void G(@q0 ColorStateList colorStateList) {
        f5842i.o(this.f5849g, colorStateList);
    }

    public void H(float f10) {
        f5842i.i(this.f5849g, f10);
    }

    public void I(@u0 int i10, @u0 int i11, @u0 int i12, @u0 int i13) {
        this.f5847e.set(i10, i11, i12, i13);
        f5842i.e(this.f5849g);
    }

    public void J(float f10) {
        f5842i.g(this.f5849g, f10);
    }

    public void K(boolean z10) {
        if (z10 != this.f5844b) {
            this.f5844b = z10;
            f5842i.k(this.f5849g);
        }
    }

    public void L(float f10) {
        f5842i.h(this.f5849g, f10);
    }

    public void M(boolean z10) {
        if (this.f5843a != z10) {
            this.f5843a = z10;
            f5842i.m(this.f5849g);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        if (f5842i instanceof b) {
            super.onMeasure(i10, i11);
            return;
        }
        int mode = View.MeasureSpec.getMode(i10);
        if (mode == Integer.MIN_VALUE || mode == 1073741824) {
            i10 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(r0.f(this.f5849g)), View.MeasureSpec.getSize(i10)), mode);
        }
        int mode2 = View.MeasureSpec.getMode(i11);
        if (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) {
            i11 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(r0.c(this.f5849g)), View.MeasureSpec.getSize(i11)), mode2);
        }
        super.onMeasure(i10, i11);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i10) {
        this.f5846d = i10;
        super.setMinimumHeight(i10);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i10) {
        this.f5845c = i10;
        super.setMinimumWidth(i10);
    }

    @Override // android.view.View
    public void setPadding(int i10, int i11, int i12, int i13) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int i10, int i11, int i12, int i13) {
    }

    @o0
    public ColorStateList v() {
        return f5842i.j(this.f5849g);
    }

    public float w() {
        return f5842i.d(this.f5849g);
    }

    @u0
    public int x() {
        return this.f5847e.bottom;
    }

    @u0
    public int y() {
        return this.f5847e.left;
    }

    @u0
    public int z() {
        return this.f5847e.right;
    }

    public CardView(@o0 Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, a.C1297a.f118167g);
    }

    public CardView(@o0 Context context, @q0 AttributeSet attributeSet, int i10) {
        int color;
        ColorStateList colorStateListValueOf;
        super(context, attributeSet, i10);
        Rect rect = new Rect();
        this.f5847e = rect;
        this.f5848f = new Rect();
        a aVar = new a();
        this.f5849g = aVar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.e.f118184a, i10, a.d.f118181b);
        if (typedArrayObtainStyledAttributes.hasValue(a.e.f118187d)) {
            colorStateListValueOf = typedArrayObtainStyledAttributes.getColorStateList(a.e.f118187d);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(f5841h);
            int color2 = typedArrayObtainStyledAttributes2.getColor(0, 0);
            typedArrayObtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color2, fArr);
            if (fArr[2] > 0.5f) {
                color = getResources().getColor(a.b.f118174b);
            } else {
                color = getResources().getColor(a.b.f118173a);
            }
            colorStateListValueOf = ColorStateList.valueOf(color);
        }
        ColorStateList colorStateList = colorStateListValueOf;
        float dimension = typedArrayObtainStyledAttributes.getDimension(a.e.f118188e, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(a.e.f118189f, 0.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(a.e.f118190g, 0.0f);
        this.f5843a = typedArrayObtainStyledAttributes.getBoolean(a.e.f118192i, false);
        this.f5844b = typedArrayObtainStyledAttributes.getBoolean(a.e.f118191h, true);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.e.f118193j, 0);
        rect.left = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.e.f118195l, dimensionPixelSize);
        rect.top = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.e.f118197n, dimensionPixelSize);
        rect.right = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.e.f118196m, dimensionPixelSize);
        rect.bottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.e.f118194k, dimensionPixelSize);
        float f10 = dimension2 > dimension3 ? dimension2 : dimension3;
        this.f5845c = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.e.f118185b, 0);
        this.f5846d = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.e.f118186c, 0);
        typedArrayObtainStyledAttributes.recycle();
        f5842i.l(aVar, context, colorStateList, dimension, dimension2, f10);
    }
}