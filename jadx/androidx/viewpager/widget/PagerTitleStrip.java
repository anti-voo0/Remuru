package androidx.viewpager.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.text.method.SingleLineTransformationMethod;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.annotation.l;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x;
import androidx.viewpager.widget.ViewPager;
import java.lang.ref.WeakReference;
import java.util.Locale;
import org.objectweb.asm.w;

/* JADX INFO: loaded from: classes3.dex */
@ViewPager.e
public class PagerTitleStrip extends ViewGroup {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int[] f63946o = {R.attr.textAppearance, R.attr.textSize, R.attr.textColor, R.attr.gravity};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int[] f63947p = {R.attr.textAllCaps};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final float f63948q = 0.6f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f63949r = 16;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ViewPager f63950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    TextView f63951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    TextView f63952c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    TextView f63953d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f63954e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    float f63955f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f63956g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f63957h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f63958i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f63959j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final a f63960k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private WeakReference<androidx.viewpager.widget.a> f63961l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f63962m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f63963n;

    private class a extends DataSetObserver implements ViewPager.i, ViewPager.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f63964a;

        a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void a(int i10, float f10, int i11) {
            if (f10 > 0.5f) {
                i10++;
            }
            PagerTitleStrip.this.k(i10, f10, false);
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void b(int i10) {
            this.f63964a = i10;
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void c(ViewPager viewPager, androidx.viewpager.widget.a aVar, androidx.viewpager.widget.a aVar2) {
            PagerTitleStrip.this.i(aVar, aVar2);
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void d(int i10) {
            if (this.f63964a == 0) {
                PagerTitleStrip pagerTitleStrip = PagerTitleStrip.this;
                pagerTitleStrip.j(pagerTitleStrip.f63950a.x(), PagerTitleStrip.this.f63950a.u());
                PagerTitleStrip pagerTitleStrip2 = PagerTitleStrip.this;
                float f10 = pagerTitleStrip2.f63955f;
                if (f10 < 0.0f) {
                    f10 = 0.0f;
                }
                pagerTitleStrip2.k(pagerTitleStrip2.f63950a.x(), f10, true);
            }
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            PagerTitleStrip pagerTitleStrip = PagerTitleStrip.this;
            pagerTitleStrip.j(pagerTitleStrip.f63950a.x(), PagerTitleStrip.this.f63950a.u());
            PagerTitleStrip pagerTitleStrip2 = PagerTitleStrip.this;
            float f10 = pagerTitleStrip2.f63955f;
            if (f10 < 0.0f) {
                f10 = 0.0f;
            }
            pagerTitleStrip2.k(pagerTitleStrip2.f63950a.x(), f10, true);
        }
    }

    private static class b extends SingleLineTransformationMethod {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Locale f63966a;

        b(Context context) {
            this.f63966a = context.getResources().getConfiguration().locale;
        }

        @Override // android.text.method.ReplacementTransformationMethod, android.text.method.TransformationMethod
        public CharSequence getTransformation(CharSequence charSequence, View view) {
            CharSequence transformation = super.getTransformation(charSequence, view);
            if (transformation != null) {
                return transformation.toString().toUpperCase(this.f63966a);
            }
            return null;
        }
    }

    public PagerTitleStrip(@o0 Context context) {
        this(context, null);
    }

    private static void e(TextView textView) {
        textView.setTransformationMethod(new b(textView.getContext()));
    }

    int a() {
        Drawable background = getBackground();
        if (background != null) {
            return background.getIntrinsicHeight();
        }
        return 0;
    }

    public int b() {
        return this.f63956g;
    }

    public void c(int i10) {
        this.f63957h = i10;
        requestLayout();
    }

    public void d(@x(from = 0.0d, to = 1.0d) float f10) {
        int i10 = ((int) (f10 * 255.0f)) & 255;
        this.f63962m = i10;
        int i11 = (i10 << 24) | (this.f63963n & 16777215);
        this.f63951b.setTextColor(i11);
        this.f63953d.setTextColor(i11);
    }

    public void f(@l int i10) {
        this.f63963n = i10;
        this.f63952c.setTextColor(i10);
        int i11 = (this.f63962m << 24) | (this.f63963n & 16777215);
        this.f63951b.setTextColor(i11);
        this.f63953d.setTextColor(i11);
    }

    public void g(int i10, float f10) {
        this.f63951b.setTextSize(i10, f10);
        this.f63952c.setTextSize(i10, f10);
        this.f63953d.setTextSize(i10, f10);
    }

    public void h(int i10) {
        this.f63956g = i10;
        requestLayout();
    }

    void i(androidx.viewpager.widget.a aVar, androidx.viewpager.widget.a aVar2) {
        if (aVar != null) {
            aVar.u(this.f63960k);
            this.f63961l = null;
        }
        if (aVar2 != null) {
            aVar2.m(this.f63960k);
            this.f63961l = new WeakReference<>(aVar2);
        }
        ViewPager viewPager = this.f63950a;
        if (viewPager != null) {
            this.f63954e = -1;
            this.f63955f = -1.0f;
            j(viewPager.x(), aVar2);
            requestLayout();
        }
    }

    void j(int i10, androidx.viewpager.widget.a aVar) {
        if (aVar != null) {
        }
        this.f63958i = true;
        this.f63951b.setText((CharSequence) null);
        this.f63952c.setText((CharSequence) null);
        int i11 = i10 + 1;
        this.f63953d.setText((CharSequence) null);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (((getWidth() - getPaddingLeft()) - getPaddingRight()) * 0.8f)), Integer.MIN_VALUE);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (getHeight() - getPaddingTop()) - getPaddingBottom()), Integer.MIN_VALUE);
        this.f63951b.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        this.f63952c.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        this.f63953d.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        this.f63954e = i10;
        if (!this.f63959j) {
            k(i10, this.f63955f, false);
        }
        this.f63958i = false;
    }

    void k(int i10, float f10, boolean z10) {
        int i11;
        int i12;
        int i13;
        int i14;
        if (i10 != this.f63954e) {
            j(i10, this.f63950a.u());
        } else if (!z10 && f10 == this.f63955f) {
            return;
        }
        this.f63959j = true;
        int measuredWidth = this.f63951b.getMeasuredWidth();
        int measuredWidth2 = this.f63952c.getMeasuredWidth();
        int measuredWidth3 = this.f63953d.getMeasuredWidth();
        int i15 = measuredWidth2 / 2;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i16 = paddingRight + i15;
        int i17 = (width - (paddingLeft + i15)) - i16;
        float f11 = 0.5f + f10;
        if (f11 > 1.0f) {
            f11 -= 1.0f;
        }
        int i18 = ((width - i16) - ((int) (i17 * f11))) - i15;
        int i19 = measuredWidth2 + i18;
        int baseline = this.f63951b.getBaseline();
        int baseline2 = this.f63952c.getBaseline();
        int baseline3 = this.f63953d.getBaseline();
        int iMax = Math.max(Math.max(baseline, baseline2), baseline3);
        int i20 = iMax - baseline;
        int i21 = iMax - baseline2;
        int i22 = iMax - baseline3;
        int iMax2 = Math.max(Math.max(this.f63951b.getMeasuredHeight() + i20, this.f63952c.getMeasuredHeight() + i21), this.f63953d.getMeasuredHeight() + i22);
        int i23 = this.f63957h & w.Y1;
        if (i23 == 16) {
            i11 = (((height - paddingTop) - paddingBottom) - iMax2) / 2;
        } else {
            if (i23 != 80) {
                i12 = i20 + paddingTop;
                i13 = i21 + paddingTop;
                i14 = paddingTop + i22;
                TextView textView = this.f63952c;
                textView.layout(i18, i13, i19, textView.getMeasuredHeight() + i13);
                int iMin = Math.min(paddingLeft, (i18 - this.f63956g) - measuredWidth);
                TextView textView2 = this.f63951b;
                textView2.layout(iMin, i12, iMin + measuredWidth, textView2.getMeasuredHeight() + i12);
                int iMax3 = Math.max((width - paddingRight) - measuredWidth3, i19 + this.f63956g);
                TextView textView3 = this.f63953d;
                textView3.layout(iMax3, i14, iMax3 + measuredWidth3, textView3.getMeasuredHeight() + i14);
                this.f63955f = f10;
                this.f63959j = false;
            }
            i11 = (height - paddingBottom) - iMax2;
        }
        i12 = i20 + i11;
        i13 = i21 + i11;
        i14 = i11 + i22;
        TextView textView4 = this.f63952c;
        textView4.layout(i18, i13, i19, textView4.getMeasuredHeight() + i13);
        int iMin2 = Math.min(paddingLeft, (i18 - this.f63956g) - measuredWidth);
        TextView textView22 = this.f63951b;
        textView22.layout(iMin2, i12, iMin2 + measuredWidth, textView22.getMeasuredHeight() + i12);
        int iMax32 = Math.max((width - paddingRight) - measuredWidth3, i19 + this.f63956g);
        TextView textView32 = this.f63953d;
        textView32.layout(iMax32, i14, iMax32 + measuredWidth3, textView32.getMeasuredHeight() + i14);
        this.f63955f = f10;
        this.f63959j = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (!(parent instanceof ViewPager)) {
            throw new IllegalStateException("PagerTitleStrip must be a direct child of a ViewPager.");
        }
        ViewPager viewPager = (ViewPager) parent;
        androidx.viewpager.widget.a aVarU = viewPager.u();
        viewPager.c0(this.f63960k);
        viewPager.b(this.f63960k);
        this.f63950a = viewPager;
        WeakReference<androidx.viewpager.widget.a> weakReference = this.f63961l;
        i(weakReference != null ? weakReference.get() : null, aVarU);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewPager viewPager = this.f63950a;
        if (viewPager != null) {
            i(viewPager.u(), null);
            this.f63950a.c0(null);
            this.f63950a.S(this.f63960k);
            this.f63950a = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        if (this.f63950a != null) {
            float f10 = this.f63955f;
            if (f10 < 0.0f) {
                f10 = 0.0f;
            }
            k(this.f63954e, f10, true);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        int iMax;
        if (View.MeasureSpec.getMode(i10) != 1073741824) {
            throw new IllegalStateException("Must measure with an exact width");
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i11, paddingBottom, -2);
        int size = View.MeasureSpec.getSize(i10);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i10, (int) (size * 0.2f), -2);
        this.f63951b.measure(childMeasureSpec2, childMeasureSpec);
        this.f63952c.measure(childMeasureSpec2, childMeasureSpec);
        this.f63953d.measure(childMeasureSpec2, childMeasureSpec);
        if (View.MeasureSpec.getMode(i11) == 1073741824) {
            iMax = View.MeasureSpec.getSize(i11);
        } else {
            iMax = Math.max(a(), this.f63952c.getMeasuredHeight() + paddingBottom);
        }
        setMeasuredDimension(size, View.resolveSizeAndState(iMax, i11, this.f63952c.getMeasuredState() << 16));
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f63958i) {
            return;
        }
        super.requestLayout();
    }

    public PagerTitleStrip(@o0 Context context, @q0 AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f63954e = -1;
        this.f63955f = -1.0f;
        this.f63960k = new a();
        TextView textView = new TextView(context);
        this.f63951b = textView;
        addView(textView);
        TextView textView2 = new TextView(context);
        this.f63952c = textView2;
        addView(textView2);
        TextView textView3 = new TextView(context);
        this.f63953d = textView3;
        addView(textView3);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f63946o);
        boolean z10 = false;
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            this.f63951b.setTextAppearance(resourceId);
            this.f63952c.setTextAppearance(resourceId);
            this.f63953d.setTextAppearance(resourceId);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        if (dimensionPixelSize != 0) {
            g(0, dimensionPixelSize);
        }
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            int color = typedArrayObtainStyledAttributes.getColor(2, 0);
            this.f63951b.setTextColor(color);
            this.f63952c.setTextColor(color);
            this.f63953d.setTextColor(color);
        }
        this.f63957h = typedArrayObtainStyledAttributes.getInteger(3, 80);
        typedArrayObtainStyledAttributes.recycle();
        this.f63963n = this.f63952c.getTextColors().getDefaultColor();
        d(f63948q);
        TextView textView4 = this.f63951b;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView4.setEllipsize(truncateAt);
        this.f63952c.setEllipsize(truncateAt);
        this.f63953d.setEllipsize(truncateAt);
        if (resourceId != 0) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(resourceId, f63947p);
            z10 = typedArrayObtainStyledAttributes2.getBoolean(0, false);
            typedArrayObtainStyledAttributes2.recycle();
        }
        if (z10) {
            e(this.f63951b);
            e(this.f63952c);
            e(this.f63953d);
        } else {
            this.f63951b.setSingleLine();
            this.f63952c.setSingleLine();
            this.f63953d.setSingleLine();
        }
        this.f63956g = (int) (context.getResources().getDisplayMetrics().density * 16.0f);
    }
}