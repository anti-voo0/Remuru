package com.google.android.material.imageview;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.annotation.n;
import androidx.annotation.o0;
import androidx.annotation.q;
import androidx.annotation.q0;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.e;
import com.google.android.material.resources.c;
import com.google.android.material.shape.k;
import com.google.android.material.shape.r;
import com.google.android.material.shape.s;
import com.google.android.material.shape.v;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
public class ShapeableImageView extends AppCompatImageView implements v {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f79462v = a.n.xk;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f79463w = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final s f79464d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final RectF f79465e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final RectF f79466f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Paint f79467g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Paint f79468h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Path f79469i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @q0
    private ColorStateList f79470j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @q0
    private k f79471k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private r f79472l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @androidx.annotation.r
    private float f79473m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Path f79474n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @androidx.annotation.r
    private int f79475o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @androidx.annotation.r
    private int f79476p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @androidx.annotation.r
    private int f79477q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @androidx.annotation.r
    private int f79478r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @androidx.annotation.r
    private int f79479s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @androidx.annotation.r
    private int f79480t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f79481u;

    class a extends ViewOutlineProvider {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Rect f79482a = new Rect();

        a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            if (ShapeableImageView.this.f79472l == null) {
                return;
            }
            if (ShapeableImageView.this.f79471k == null) {
                ShapeableImageView.this.f79471k = new k(ShapeableImageView.this.f79472l);
            }
            ShapeableImageView.this.f79465e.round(this.f79482a);
            ShapeableImageView.this.f79471k.setBounds(this.f79482a);
            ShapeableImageView.this.f79471k.getOutline(outline);
        }
    }

    public ShapeableImageView(Context context) {
        this(context, null, 0);
    }

    private boolean A() {
        return getLayoutDirection() == 1;
    }

    private void H(int i10, int i11) {
        this.f79465e.set(getPaddingLeft(), getPaddingTop(), i10 - getPaddingRight(), i11 - getPaddingBottom());
        this.f79464d.d(this.f79472l, 1.0f, this.f79465e, this.f79469i);
        this.f79474n.rewind();
        this.f79474n.addPath(this.f79469i);
        this.f79466f.set(0.0f, 0.0f, i10, i11);
        this.f79474n.addRect(this.f79466f, Path.Direction.CCW);
    }

    private void o(Canvas canvas) {
        if (this.f79470j == null) {
            return;
        }
        this.f79467g.setStrokeWidth(this.f79473m);
        int colorForState = this.f79470j.getColorForState(getDrawableState(), this.f79470j.getDefaultColor());
        if (this.f79473m <= 0.0f || colorForState == 0) {
            return;
        }
        this.f79467g.setColor(colorForState);
        canvas.drawPath(this.f79469i, this.f79467g);
    }

    private boolean z() {
        return (this.f79479s == Integer.MIN_VALUE && this.f79480t == Integer.MIN_VALUE) ? false : true;
    }

    public void B(@androidx.annotation.r int i10, @androidx.annotation.r int i11, @androidx.annotation.r int i12, @androidx.annotation.r int i13) {
        this.f79479s = Integer.MIN_VALUE;
        this.f79480t = Integer.MIN_VALUE;
        super.setPadding((super.getPaddingLeft() - this.f79475o) + i10, (super.getPaddingTop() - this.f79476p) + i11, (super.getPaddingRight() - this.f79477q) + i12, (super.getPaddingBottom() - this.f79478r) + i13);
        this.f79475o = i10;
        this.f79476p = i11;
        this.f79477q = i12;
        this.f79478r = i13;
    }

    public void C(@androidx.annotation.r int i10, @androidx.annotation.r int i11, @androidx.annotation.r int i12, @androidx.annotation.r int i13) {
        super.setPaddingRelative((super.getPaddingStart() - v()) + i10, (super.getPaddingTop() - this.f79476p) + i11, (super.getPaddingEnd() - r()) + i12, (super.getPaddingBottom() - this.f79478r) + i13);
        this.f79475o = A() ? i12 : i10;
        this.f79476p = i11;
        if (!A()) {
            i10 = i12;
        }
        this.f79477q = i10;
        this.f79478r = i13;
    }

    public void D(@q0 ColorStateList colorStateList) {
        this.f79470j = colorStateList;
        invalidate();
    }

    public void E(@n int i10) {
        D(e.getColorStateList(getContext(), i10));
    }

    public void F(@androidx.annotation.r float f10) {
        if (this.f79473m != f10) {
            this.f79473m = f10;
            invalidate();
        }
    }

    public void G(@q int i10) {
        F(getResources().getDimensionPixelSize(i10));
    }

    @Override // com.google.android.material.shape.v
    @o0
    public r f() {
        return this.f79472l;
    }

    @Override // android.view.View
    @androidx.annotation.r
    public int getPaddingBottom() {
        return super.getPaddingBottom() - q();
    }

    @Override // android.view.View
    @androidx.annotation.r
    public int getPaddingEnd() {
        return super.getPaddingEnd() - r();
    }

    @Override // android.view.View
    @androidx.annotation.r
    public int getPaddingLeft() {
        return super.getPaddingLeft() - s();
    }

    @Override // android.view.View
    @androidx.annotation.r
    public int getPaddingRight() {
        return super.getPaddingRight() - u();
    }

    @Override // android.view.View
    @androidx.annotation.r
    public int getPaddingStart() {
        return super.getPaddingStart() - v();
    }

    @Override // android.view.View
    @androidx.annotation.r
    public int getPaddingTop() {
        return super.getPaddingTop() - w();
    }

    @Override // com.google.android.material.shape.v
    public void n(@o0 r rVar) {
        this.f79472l = rVar;
        k kVar = this.f79471k;
        if (kVar != null) {
            kVar.n(rVar);
        }
        H(getWidth(), getHeight());
        invalidate();
        invalidateOutline();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(this.f79474n, this.f79468h);
        o(canvas);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (!this.f79481u && isLayoutDirectionResolved()) {
            this.f79481u = true;
            if (isPaddingRelative() || z()) {
                setPaddingRelative(super.getPaddingStart(), super.getPaddingTop(), super.getPaddingEnd(), super.getPaddingBottom());
            } else {
                setPadding(super.getPaddingLeft(), super.getPaddingTop(), super.getPaddingRight(), super.getPaddingBottom());
            }
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        H(i10, i11);
    }

    @androidx.annotation.r
    public int q() {
        return this.f79478r;
    }

    @androidx.annotation.r
    public final int r() {
        int i10 = this.f79480t;
        return i10 != Integer.MIN_VALUE ? i10 : A() ? this.f79475o : this.f79477q;
    }

    @androidx.annotation.r
    public int s() {
        int i10;
        int i11;
        if (z()) {
            if (A() && (i11 = this.f79480t) != Integer.MIN_VALUE) {
                return i11;
            }
            if (!A() && (i10 = this.f79479s) != Integer.MIN_VALUE) {
                return i10;
            }
        }
        return this.f79475o;
    }

    @Override // android.view.View
    public void setPadding(@androidx.annotation.r int i10, @androidx.annotation.r int i11, @androidx.annotation.r int i12, @androidx.annotation.r int i13) {
        super.setPadding(s() + i10, w() + i11, u() + i12, q() + i13);
    }

    @Override // android.view.View
    public void setPaddingRelative(@androidx.annotation.r int i10, @androidx.annotation.r int i11, @androidx.annotation.r int i12, @androidx.annotation.r int i13) {
        super.setPaddingRelative(v() + i10, w() + i11, r() + i12, q() + i13);
    }

    @androidx.annotation.r
    public int u() {
        int i10;
        int i11;
        if (z()) {
            if (A() && (i11 = this.f79479s) != Integer.MIN_VALUE) {
                return i11;
            }
            if (!A() && (i10 = this.f79480t) != Integer.MIN_VALUE) {
                return i10;
            }
        }
        return this.f79477q;
    }

    @androidx.annotation.r
    public final int v() {
        int i10 = this.f79479s;
        return i10 != Integer.MIN_VALUE ? i10 : A() ? this.f79477q : this.f79475o;
    }

    @androidx.annotation.r
    public int w() {
        return this.f79476p;
    }

    @q0
    public ColorStateList x() {
        return this.f79470j;
    }

    @androidx.annotation.r
    public float y() {
        return this.f79473m;
    }

    public ShapeableImageView(Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ShapeableImageView(Context context, @q0 AttributeSet attributeSet, int i10) {
        int i11 = f79462v;
        super(q5.a.d(context, attributeSet, i10, i11), attributeSet, i10);
        this.f79464d = s.l();
        this.f79469i = new Path();
        this.f79481u = false;
        Context context2 = getContext();
        Paint paint = new Paint();
        this.f79468h = paint;
        paint.setAntiAlias(true);
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.f79465e = new RectF();
        this.f79466f = new RectF();
        this.f79474n = new Path();
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, a.o.Rb, i10, i11);
        setLayerType(2, null);
        this.f79470j = c.a(context2, typedArrayObtainStyledAttributes, a.o.f106359bc);
        this.f79473m = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.o.f106374cc, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.o.Sb, 0);
        this.f79475o = dimensionPixelSize;
        this.f79476p = dimensionPixelSize;
        this.f79477q = dimensionPixelSize;
        this.f79478r = dimensionPixelSize;
        this.f79475o = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.o.Vb, dimensionPixelSize);
        this.f79476p = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.o.Yb, dimensionPixelSize);
        this.f79477q = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.o.Wb, dimensionPixelSize);
        this.f79478r = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.o.Tb, dimensionPixelSize);
        this.f79479s = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.o.Xb, Integer.MIN_VALUE);
        this.f79480t = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.o.Ub, Integer.MIN_VALUE);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint2 = new Paint();
        this.f79467g = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        this.f79472l = r.l(context2, attributeSet, i10, i11, 0).m();
        setOutlineProvider(new a());
    }
}