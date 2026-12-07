package androidx.media3.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.media3.common.util.r1;
import androidx.media3.ui.c1;
import androidx.media3.ui.u0;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public class DefaultTimeBar extends View implements c1 {
    public static final int A2 = 16;
    public static final int B2 = -1;
    public static final int C2 = 872415231;
    public static final int D2 = -855638017;
    public static final int E2 = -1;
    public static final int F2 = -1291845888;
    public static final int G2 = 872414976;
    public static final int H2 = 0;
    public static final int I2 = 1;
    private static final int J2 = -50;
    private static final int K2 = 3;
    private static final long L2 = 1000;
    private static final int M2 = 20;
    private static final float N2 = 1.0f;
    private static final float O2 = 0.0f;
    private static final String P2 = "android.widget.SeekBar";

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    public static final int f57851p2 = 4;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    public static final int f57852w2 = 26;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    public static final int f57853x2 = 4;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    public static final int f57854y2 = 12;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    public static final int f57855z2 = 0;
    private int A;
    private long B;
    private int C;
    private Rect D;
    private ValueAnimator E;
    private float F;
    private boolean G;
    private boolean H;
    private long I;
    private long L;
    private long M;
    private long Q;

    @androidx.annotation.q0
    private boolean[] Q1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Rect f57856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Rect f57857b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Rect f57858c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f57859d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Paint f57860e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Paint f57861f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Paint f57862g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Paint f57863h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Paint f57864i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Paint f57865j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @androidx.annotation.q0
    private final Drawable f57866k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f57867l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f57868m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f57869n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f57870o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f57871p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f57872p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    @androidx.annotation.q0
    private long[] f57873p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f57874q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f57875r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f57876s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f57877t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final StringBuilder f57878u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Formatter f57879v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Runnable f57880w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final CopyOnWriteArraySet<c1.a> f57881x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Point f57882y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final float f57883z;

    public DefaultTimeBar(Context context) {
        this(context, null);
    }

    @androidx.annotation.x0(29)
    private void D(int i10, int i11) {
        Rect rect = this.D;
        if (rect != null && rect.width() == i10 && this.D.height() == i11) {
            return;
        }
        Rect rect2 = new Rect(0, 0, i10, i11);
        this.D = rect2;
        setSystemGestureExclusionRects(Collections.singletonList(rect2));
    }

    private void H(long j10) {
        this.I = j10;
        this.H = true;
        setPressed(true);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        Iterator<c1.a> it = this.f57881x.iterator();
        while (it.hasNext()) {
            it.next().v(this, j10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I(boolean z10) {
        removeCallbacks(this.f57880w);
        this.H = false;
        setPressed(false);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        invalidate();
        Iterator<c1.a> it = this.f57881x.iterator();
        while (it.hasNext()) {
            it.next().H(this, this.I, z10);
        }
    }

    private void J() {
        this.f57858c.set(this.f57857b);
        this.f57859d.set(this.f57857b);
        long j10 = this.H ? this.I : this.M;
        if (this.L > 0) {
            int iWidth = (int) ((((long) this.f57857b.width()) * this.Q) / this.L);
            Rect rect = this.f57858c;
            Rect rect2 = this.f57857b;
            rect.right = Math.min(rect2.left + iWidth, rect2.right);
            int iWidth2 = (int) ((((long) this.f57857b.width()) * j10) / this.L);
            Rect rect3 = this.f57859d;
            Rect rect4 = this.f57857b;
            rect3.right = Math.min(rect4.left + iWidth2, rect4.right);
        } else {
            Rect rect5 = this.f57858c;
            int i10 = this.f57857b.left;
            rect5.right = i10;
            this.f57859d.right = i10;
        }
        invalidate(this.f57856a);
    }

    private void K() {
        Drawable drawable = this.f57866k;
        if (drawable != null && drawable.isStateful() && this.f57866k.setState(getDrawableState())) {
            invalidate();
        }
    }

    private void L(long j10) {
        if (this.I == j10) {
            return;
        }
        this.I = j10;
        Iterator<c1.a> it = this.f57881x.iterator();
        while (it.hasNext()) {
            it.next().y(this, j10);
        }
    }

    public static /* synthetic */ void j(DefaultTimeBar defaultTimeBar, ValueAnimator valueAnimator) {
        defaultTimeBar.getClass();
        defaultTimeBar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        defaultTimeBar.invalidate(defaultTimeBar.f57856a);
    }

    private static int l(float f10, int i10) {
        return (int) ((i10 * f10) + 0.5f);
    }

    private void m(Canvas canvas) {
        if (this.L <= 0) {
            return;
        }
        Rect rect = this.f57859d;
        int iX = r1.x(rect.right, rect.left, this.f57857b.right);
        int iCenterY = this.f57859d.centerY();
        if (this.f57866k == null) {
            canvas.drawCircle(iX, iCenterY, (int) ((((this.H || isFocused()) ? this.f57875r : isEnabled() ? this.f57871p : this.f57874q) * this.F) / 2.0f), this.f57865j);
            return;
        }
        int intrinsicWidth = ((int) (r2.getIntrinsicWidth() * this.F)) / 2;
        int intrinsicHeight = ((int) (this.f57866k.getIntrinsicHeight() * this.F)) / 2;
        this.f57866k.setBounds(iX - intrinsicWidth, iCenterY - intrinsicHeight, iX + intrinsicWidth, iCenterY + intrinsicHeight);
        this.f57866k.draw(canvas);
    }

    private void n(Canvas canvas) {
        int iHeight = this.f57857b.height();
        int iCenterY = this.f57857b.centerY() - (iHeight / 2);
        int i10 = iHeight + iCenterY;
        if (this.L <= 0) {
            Rect rect = this.f57857b;
            canvas.drawRect(rect.left, iCenterY, rect.right, i10, this.f57862g);
            return;
        }
        Rect rect2 = this.f57858c;
        int i11 = rect2.left;
        int i12 = rect2.right;
        int iMax = Math.max(Math.max(this.f57857b.left, i12), this.f57859d.right);
        int i13 = this.f57857b.right;
        if (iMax < i13) {
            canvas.drawRect(iMax, iCenterY, i13, i10, this.f57862g);
        }
        int iMax2 = Math.max(i11, this.f57859d.right);
        if (i12 > iMax2) {
            canvas.drawRect(iMax2, iCenterY, i12, i10, this.f57861f);
        }
        if (this.f57859d.width() > 0) {
            Rect rect3 = this.f57859d;
            canvas.drawRect(rect3.left, iCenterY, rect3.right, i10, this.f57860e);
        }
        if (this.f57872p0 == 0) {
            return;
        }
        long[] jArr = this.f57873p1;
        jArr.getClass();
        boolean[] zArr = this.Q1;
        zArr.getClass();
        int i14 = this.f57870o / 2;
        for (int i15 = 0; i15 < this.f57872p0; i15++) {
            int iWidth = ((int) ((((long) this.f57857b.width()) * r1.y(jArr[i15], 0L, this.L)) / this.L)) - i14;
            Rect rect4 = this.f57857b;
            canvas.drawRect(Math.min(rect4.width() - this.f57870o, Math.max(0, iWidth)) + rect4.left, iCenterY, r8 + this.f57870o, i10, zArr[i15] ? this.f57864i : this.f57863h);
        }
    }

    private long o() {
        long j10 = this.B;
        if (j10 != -9223372036854775807L) {
            return j10;
        }
        long j11 = this.L;
        if (j11 == -9223372036854775807L) {
            return 0L;
        }
        return j11 / ((long) this.A);
    }

    private String p() {
        return r1.R0(this.f57878u, this.f57879v, this.M);
    }

    private long q() {
        if (this.f57857b.width() <= 0 || this.L == -9223372036854775807L) {
            return 0L;
        }
        return (((long) this.f57859d.width()) * this.L) / ((long) this.f57857b.width());
    }

    private boolean t(float f10, float f11) {
        return this.f57856a.contains((int) f10, (int) f11);
    }

    private void u(float f10) {
        Rect rect = this.f57859d;
        Rect rect2 = this.f57857b;
        rect.right = r1.x((int) f10, rect2.left, rect2.right);
    }

    private static int v(float f10, int i10) {
        return (int) (i10 / f10);
    }

    private Point w(MotionEvent motionEvent) {
        this.f57882y.set((int) motionEvent.getX(), (int) motionEvent.getY());
        return this.f57882y;
    }

    private boolean x(long j10) {
        long j11 = this.L;
        if (j11 <= 0) {
            return false;
        }
        long j12 = this.H ? this.I : this.M;
        long jY = r1.y(j12 + j10, 0L, j11);
        if (jY == j12) {
            return false;
        }
        if (this.H) {
            L(jY);
        } else {
            H(jY);
        }
        J();
        return true;
    }

    public void A(@androidx.annotation.l int i10) {
        this.f57864i.setColor(i10);
        invalidate(this.f57856a);
    }

    public void B(@androidx.annotation.l int i10) {
        this.f57860e.setColor(i10);
        invalidate(this.f57856a);
    }

    public void C(@androidx.annotation.l int i10) {
        this.f57865j.setColor(i10);
        invalidate(this.f57856a);
    }

    public void E(@androidx.annotation.l int i10) {
        this.f57862g.setColor(i10);
        invalidate(this.f57856a);
    }

    public void F() {
        if (this.E.isStarted()) {
            this.E.cancel();
        }
        this.G = false;
        this.F = 1.0f;
        invalidate(this.f57856a);
    }

    public void G(long j10) {
        if (this.E.isStarted()) {
            this.E.cancel();
        }
        this.G = false;
        this.E.setFloatValues(this.F, 1.0f);
        this.E.setDuration(j10);
        this.E.start();
    }

    @Override // androidx.media3.ui.c1
    public void a(int i10) {
        com.google.common.base.j0.d(i10 > 0);
        this.A = i10;
        this.B = -9223372036854775807L;
    }

    @Override // androidx.media3.ui.c1
    public void b(long j10) {
        if (this.M == j10) {
            return;
        }
        this.M = j10;
        setContentDescription(p());
        J();
    }

    @Override // androidx.media3.ui.c1
    public void c(c1.a aVar) {
        this.f57881x.remove(aVar);
    }

    @Override // androidx.media3.ui.c1
    public void d(long j10) {
        if (this.Q == j10) {
            return;
        }
        this.Q = j10;
        J();
    }

    @Override // android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        K();
    }

    @Override // androidx.media3.ui.c1
    public long e() {
        int iWidth = (int) (this.f57857b.width() / this.f57883z);
        if (iWidth == 0) {
            return Long.MAX_VALUE;
        }
        long j10 = this.L;
        if (j10 == 0 || j10 == -9223372036854775807L) {
            return Long.MAX_VALUE;
        }
        return j10 / ((long) iWidth);
    }

    @Override // androidx.media3.ui.c1
    public void f(@androidx.annotation.q0 long[] jArr, @androidx.annotation.q0 boolean[] zArr, int i10) {
        com.google.common.base.j0.d(i10 == 0 || !(jArr == null || zArr == null));
        this.f57872p0 = i10;
        this.f57873p1 = jArr;
        this.Q1 = zArr;
        J();
    }

    @Override // androidx.media3.ui.c1
    public void g(c1.a aVar) {
        aVar.getClass();
        this.f57881x.add(aVar);
    }

    @Override // androidx.media3.ui.c1
    public void h(long j10) {
        if (this.L == j10) {
            return;
        }
        this.L = j10;
        if (this.H && j10 == -9223372036854775807L) {
            I(true);
        }
        J();
    }

    @Override // androidx.media3.ui.c1
    public void i(long j10) {
        com.google.common.base.j0.d(j10 > 0);
        this.A = -1;
        this.B = j10;
    }

    @Override // android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f57866k;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.save();
        n(canvas);
        m(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean z10, int i10, @androidx.annotation.q0 Rect rect) {
        super.onFocusChanged(z10, i10, rect);
        if (!this.H || z10) {
            return;
        }
        I(false);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 4) {
            accessibilityEvent.getText().add(p());
        }
        accessibilityEvent.setClassName("android.widget.SeekBar");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.SeekBar");
        accessibilityNodeInfo.setContentDescription(p());
        if (this.L <= 0) {
            return;
        }
        accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
        accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:11:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
    @Override // android.view.View, android.view.KeyEvent.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (isEnabled()) {
            long jO = o();
            if (i10 != 66) {
                switch (i10) {
                    case 21:
                        jO = -jO;
                        if (x(jO)) {
                            removeCallbacks(this.f57880w);
                            postDelayed(this.f57880w, 1000L);
                        }
                        break;
                    case 22:
                        if (x(jO)) {
                        }
                        break;
                    case 23:
                        if (this.H) {
                            I(false);
                        }
                        break;
                }
                return true;
            }
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int paddingBottom;
        int iMax;
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        int paddingLeft = getPaddingLeft();
        int paddingRight = i14 - getPaddingRight();
        int i16 = this.G ? 0 : this.f57876s;
        if (this.f57869n == 1) {
            paddingBottom = (i15 - getPaddingBottom()) - this.f57868m;
            int paddingBottom2 = i15 - getPaddingBottom();
            int i17 = this.f57867l;
            iMax = (paddingBottom2 - i17) - Math.max(i16 - (i17 / 2), 0);
        } else {
            paddingBottom = (i15 - this.f57868m) / 2;
            iMax = (i15 - this.f57867l) / 2;
        }
        this.f57856a.set(paddingLeft, paddingBottom, paddingRight, this.f57868m + paddingBottom);
        Rect rect = this.f57857b;
        Rect rect2 = this.f57856a;
        rect.set(rect2.left + i16, iMax, rect2.right - i16, this.f57867l + iMax);
        if (Build.VERSION.SDK_INT >= 29) {
            D(i14, i15);
        }
        J();
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        if (mode == 0) {
            size = this.f57868m;
        } else if (mode != 1073741824) {
            size = Math.min(this.f57868m, size);
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i10), size);
        K();
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i10) {
        Drawable drawable = this.f57866k;
        if (drawable == null || !drawable.setLayoutDirection(i10)) {
            return;
        }
        invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (isEnabled() && this.L > 0) {
            Point pointW = w(motionEvent);
            int i10 = pointW.x;
            int i11 = pointW.y;
            int action = motionEvent.getAction();
            if (action == 0) {
                float f10 = i10;
                if (t(f10, i11)) {
                    u(f10);
                    H(q());
                    J();
                    invalidate();
                    return true;
                }
            } else if (action == 1) {
                if (this.H) {
                    I(motionEvent.getAction() == 3);
                    return true;
                }
            } else if (action != 2) {
                if (action == 3) {
                }
            } else if (this.H) {
                if (i11 < this.f57877t) {
                    int i12 = this.C;
                    u(androidx.appcompat.widget.a.a(i10, i12, 3, i12));
                } else {
                    this.C = i10;
                    u(i10);
                }
                L(q());
                J();
                invalidate();
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i10, @androidx.annotation.q0 Bundle bundle) {
        if (super.performAccessibilityAction(i10, bundle)) {
            return true;
        }
        if (this.L <= 0) {
            return false;
        }
        if (i10 == 8192) {
            if (x(-o())) {
                I(false);
            }
        } else {
            if (i10 != 4096) {
                return false;
            }
            if (x(o())) {
                I(false);
            }
        }
        sendAccessibilityEvent(4);
        return true;
    }

    public void r(long j10) {
        if (this.E.isStarted()) {
            this.E.cancel();
        }
        this.E.setFloatValues(this.F, 0.0f);
        this.E.setDuration(j10);
        this.E.start();
    }

    public void s(boolean z10) {
        if (this.E.isStarted()) {
            this.E.cancel();
        }
        this.G = z10;
        this.F = 0.0f;
        invalidate(this.f57856a);
    }

    @Override // android.view.View, androidx.media3.ui.c1
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        if (!this.H || z10) {
            return;
        }
        I(true);
    }

    public void y(@androidx.annotation.l int i10) {
        this.f57863h.setColor(i10);
        invalidate(this.f57856a);
    }

    public void z(@androidx.annotation.l int i10) {
        this.f57861f.setColor(i10);
        invalidate(this.f57856a);
    }

    public DefaultTimeBar(Context context, @androidx.annotation.q0 AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DefaultTimeBar(Context context, @androidx.annotation.q0 AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, attributeSet, 0);
    }

    public DefaultTimeBar(Context context, @androidx.annotation.q0 AttributeSet attributeSet, int i10, @androidx.annotation.q0 AttributeSet attributeSet2) {
        this(context, attributeSet, i10, attributeSet2, 0);
    }

    public DefaultTimeBar(Context context, @androidx.annotation.q0 AttributeSet attributeSet, int i10, @androidx.annotation.q0 AttributeSet attributeSet2, int i11) {
        super(context, attributeSet, i10);
        this.f57856a = new Rect();
        this.f57857b = new Rect();
        this.f57858c = new Rect();
        this.f57859d = new Rect();
        Paint paint = new Paint();
        this.f57860e = paint;
        Paint paint2 = new Paint();
        this.f57861f = paint2;
        Paint paint3 = new Paint();
        this.f57862g = paint3;
        Paint paint4 = new Paint();
        this.f57863h = paint4;
        Paint paint5 = new Paint();
        this.f57864i = paint5;
        Paint paint6 = new Paint();
        this.f57865j = paint6;
        paint6.setAntiAlias(true);
        this.f57881x = new CopyOnWriteArraySet<>();
        this.f57882y = new Point();
        float f10 = context.getResources().getDisplayMetrics().density;
        this.f57883z = f10;
        this.f57877t = l(f10, J2);
        int iL = l(f10, 4);
        int iL2 = l(f10, 26);
        int iL3 = l(f10, 4);
        int iL4 = l(f10, 12);
        int iL5 = l(f10, 0);
        int iL6 = l(f10, 16);
        if (attributeSet2 != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, u0.m.f58479c, i10, i11);
            try {
                Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(u0.m.f58512n);
                this.f57866k = drawable;
                if (drawable != null) {
                    drawable.setLayoutDirection(getLayoutDirection());
                    iL2 = Math.max(drawable.getMinimumHeight(), iL2);
                }
                this.f57867l = typedArrayObtainStyledAttributes.getDimensionPixelSize(u0.m.f58491g, iL);
                this.f57868m = typedArrayObtainStyledAttributes.getDimensionPixelSize(u0.m.f58518p, iL2);
                this.f57869n = typedArrayObtainStyledAttributes.getInt(u0.m.f58488f, 0);
                this.f57870o = typedArrayObtainStyledAttributes.getDimensionPixelSize(u0.m.f58485e, iL3);
                this.f57871p = typedArrayObtainStyledAttributes.getDimensionPixelSize(u0.m.f58515o, iL4);
                this.f57874q = typedArrayObtainStyledAttributes.getDimensionPixelSize(u0.m.f58506l, iL5);
                this.f57875r = typedArrayObtainStyledAttributes.getDimensionPixelSize(u0.m.f58509m, iL6);
                int i12 = typedArrayObtainStyledAttributes.getInt(u0.m.f58500j, -1);
                int i13 = typedArrayObtainStyledAttributes.getInt(u0.m.f58503k, -1);
                int i14 = typedArrayObtainStyledAttributes.getInt(u0.m.f58494h, D2);
                int i15 = typedArrayObtainStyledAttributes.getInt(u0.m.f58521q, C2);
                int i16 = typedArrayObtainStyledAttributes.getInt(u0.m.f58482d, F2);
                int i17 = typedArrayObtainStyledAttributes.getInt(u0.m.f58497i, G2);
                paint.setColor(i12);
                paint6.setColor(i13);
                paint2.setColor(i14);
                paint3.setColor(i15);
                paint4.setColor(i16);
                paint5.setColor(i17);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            this.f57867l = iL;
            this.f57868m = iL2;
            this.f57869n = 0;
            this.f57870o = iL3;
            this.f57871p = iL4;
            this.f57874q = iL5;
            this.f57875r = iL6;
            paint.setColor(-1);
            paint6.setColor(-1);
            paint2.setColor(D2);
            paint3.setColor(C2);
            paint4.setColor(F2);
            paint5.setColor(G2);
            this.f57866k = null;
        }
        StringBuilder sb2 = new StringBuilder();
        this.f57878u = sb2;
        this.f57879v = new Formatter(sb2, Locale.getDefault());
        this.f57880w = new Runnable() { // from class: androidx.media3.ui.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f58101a.I(false);
            }
        };
        Drawable drawable2 = this.f57866k;
        if (drawable2 != null) {
            this.f57876s = (drawable2.getMinimumWidth() + 1) / 2;
        } else {
            this.f57876s = (Math.max(this.f57874q, Math.max(this.f57871p, this.f57875r)) + 1) / 2;
        }
        this.F = 1.0f;
        ValueAnimator valueAnimator = new ValueAnimator();
        this.E = valueAnimator;
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.media3.ui.g
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                DefaultTimeBar.j(this.f58105a, valueAnimator2);
            }
        });
        this.L = -9223372036854775807L;
        this.B = -9223372036854775807L;
        this.A = 20;
        setFocusable(true);
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }
}