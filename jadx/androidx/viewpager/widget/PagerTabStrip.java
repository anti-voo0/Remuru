package androidx.viewpager.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.l;
import androidx.annotation.n;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.v;
import androidx.core.content.e;

/* JADX INFO: loaded from: classes3.dex */
public class PagerTabStrip extends PagerTitleStrip {
    private static final String I = "PagerTabStrip";
    private static final int L = 3;
    private static final int M = 6;
    private static final int Q = 16;
    private static final int Q1 = 1;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static final int f63933p0 = 32;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private static final int f63934p1 = 64;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private static final int f63935p2 = 32;
    private int A;
    private boolean B;
    private boolean C;
    private int D;
    private boolean E;
    private float F;
    private float G;
    private int H;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f63936s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f63937t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f63938u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f63939v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f63940w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f63941x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Paint f63942y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Rect f63943z;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PagerTabStrip.this.f63950a.Y(r2.x() - 1);
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ViewPager viewPager = PagerTabStrip.this.f63950a;
            viewPager.Y(viewPager.x() + 1);
        }
    }

    public PagerTabStrip(@o0 Context context) {
        this(context, null);
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    int a() {
        return Math.max(super.a(), this.f63940w);
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    public void h(int i10) {
        int i11 = this.f63939v;
        if (i10 < i11) {
            i10 = i11;
        }
        super.h(i10);
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    void k(int i10, float f10, boolean z10) {
        Rect rect = this.f63943z;
        int height = getHeight();
        int left = this.f63952c.getLeft() - this.f63941x;
        int right = this.f63952c.getRight() + this.f63941x;
        int i11 = height - this.f63937t;
        rect.set(left, i11, right, height);
        super.k(i10, f10, z10);
        this.A = (int) (Math.abs(f10 - 0.5f) * 2.0f * 255.0f);
        rect.union(this.f63952c.getLeft() - this.f63941x, i11, this.f63952c.getRight() + this.f63941x, height);
        invalidate(rect);
    }

    public boolean l() {
        return this.B;
    }

    @l
    public int m() {
        return this.f63936s;
    }

    public void n(boolean z10) {
        this.B = z10;
        this.C = true;
        invalidate();
    }

    public void o(@l int i10) {
        this.f63936s = i10;
        this.f63942y.setColor(i10);
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight();
        int left = this.f63952c.getLeft() - this.f63941x;
        int right = this.f63952c.getRight() + this.f63941x;
        int i10 = height - this.f63937t;
        this.f63942y.setColor((this.A << 24) | (this.f63936s & 16777215));
        float f10 = height;
        canvas.drawRect(left, i10, right, f10, this.f63942y);
        if (this.B) {
            this.f63942y.setColor((this.f63936s & 16777215) | (-16777216));
            canvas.drawRect(getPaddingLeft(), height - this.D, getWidth() - getPaddingRight(), f10, this.f63942y);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0 && this.E) {
            return false;
        }
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        if (action == 0) {
            this.F = x10;
            this.G = y10;
            this.E = false;
            return true;
        }
        if (action != 1) {
            if (action == 2 && (Math.abs(x10 - this.F) > this.H || Math.abs(y10 - this.G) > this.H)) {
                this.E = true;
                return true;
            }
        } else {
            if (x10 < this.f63952c.getLeft() - this.f63941x) {
                ViewPager viewPager = this.f63950a;
                viewPager.Y(viewPager.x() - 1);
                return true;
            }
            if (x10 > this.f63952c.getRight() + this.f63941x) {
                ViewPager viewPager2 = this.f63950a;
                viewPager2.Y(viewPager2.x() + 1);
            }
        }
        return true;
    }

    public void p(@n int i10) {
        o(e.getColor(getContext(), i10));
    }

    @Override // android.view.View
    public void setBackgroundColor(@l int i10) {
        super.setBackgroundColor(i10);
        if (this.C) {
            return;
        }
        this.B = (i10 & (-16777216)) == 0;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        if (this.C) {
            return;
        }
        this.B = drawable == null;
    }

    @Override // android.view.View
    public void setBackgroundResource(@v int i10) {
        super.setBackgroundResource(i10);
        if (this.C) {
            return;
        }
        this.B = i10 == 0;
    }

    @Override // android.view.View
    public void setPadding(int i10, int i11, int i12, int i13) {
        int i14 = this.f63938u;
        if (i13 < i14) {
            i13 = i14;
        }
        super.setPadding(i10, i11, i12, i13);
    }

    public PagerTabStrip(@o0 Context context, @q0 AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint();
        this.f63942y = paint;
        this.f63943z = new Rect();
        this.A = 255;
        this.B = false;
        this.C = false;
        int i10 = this.f63963n;
        this.f63936s = i10;
        paint.setColor(i10);
        float f10 = context.getResources().getDisplayMetrics().density;
        this.f63937t = (int) ((3.0f * f10) + 0.5f);
        this.f63938u = (int) ((6.0f * f10) + 0.5f);
        this.f63939v = (int) (64.0f * f10);
        this.f63941x = (int) ((16.0f * f10) + 0.5f);
        this.D = (int) ((1.0f * f10) + 0.5f);
        this.f63940w = (int) ((f10 * 32.0f) + 0.5f);
        this.H = ViewConfiguration.get(context).getScaledTouchSlop();
        setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        h(b());
        setWillNotDraw(false);
        this.f63951b.setFocusable(true);
        this.f63951b.setOnClickListener(new a());
        this.f63953d.setFocusable(true);
        this.f63953d.setOnClickListener(new b());
        if (getBackground() == null) {
            this.B = true;
        }
    }
}