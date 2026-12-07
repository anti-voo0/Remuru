package com.google.android.material.carousel;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import androidx.annotation.c1;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.android.material.focus.FocusRingDrawable;
import com.google.android.material.shape.v;
import com.google.android.material.shape.w;
import l5.a;

/* JADX INFO: loaded from: classes4.dex */
public class MaskableFrameLayout extends FrameLayout implements m, v {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f78450j = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f78451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RectF f78452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Rect f78453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @q0
    private q f78454d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @o0
    private com.google.android.material.shape.r f78455e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final w f78456f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @q0
    private Boolean f78457g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @q0
    private View.OnHoverListener f78458h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f78459i;

    public MaskableFrameLayout(@o0 Context context) {
        this(context, null);
    }

    public static /* synthetic */ com.google.android.material.shape.e g(com.google.android.material.shape.e eVar) {
        return eVar instanceof com.google.android.material.shape.a ? com.google.android.material.shape.c.b((com.google.android.material.shape.a) eVar) : eVar;
    }

    private void i(@q0 Drawable drawable, @o0 com.google.android.material.shape.r rVar) {
        FocusRingDrawable focusRingDrawableN = FocusRingDrawable.n(drawable);
        if (focusRingDrawableN != null) {
            focusRingDrawableN.X(rVar);
        }
    }

    private void j() {
        this.f78456f.f(this, this.f78452b);
        q qVar = this.f78454d;
        if (qVar != null) {
            qVar.a(this.f78452b);
        }
    }

    private void l() {
        if (this.f78451a != -1.0f) {
            float fB = com.google.android.material.animation.c.b(0.0f, getWidth() / 2.0f, 0.0f, 1.0f, this.f78451a);
            d(new RectF(fB, 0.0f, getWidth() - fB, getHeight()));
        }
    }

    @Override // com.google.android.material.carousel.m
    @Deprecated
    public void a(float f10) {
        float fD = o1.a.d(f10, 0.0f, 1.0f);
        if (this.f78451a != fD) {
            this.f78451a = fD;
            l();
        }
    }

    @Override // com.google.android.material.carousel.m
    @o0
    public RectF b() {
        return this.f78452b;
    }

    @Override // com.google.android.material.carousel.m
    @Deprecated
    public float c() {
        return this.f78451a;
    }

    @Override // com.google.android.material.carousel.m
    public void d(@o0 RectF rectF) {
        this.f78452b.set(rectF);
        j();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        this.f78456f.e(canvas, new a.InterfaceC1207a() { // from class: com.google.android.material.carousel.o
            @Override // l5.a.InterfaceC1207a
            public final void a(Canvas canvas2) {
                super/*android.view.View*/.dispatchDraw(canvas2);
            }
        });
    }

    @Override // com.google.android.material.carousel.m
    public void e(@q0 q qVar) {
        this.f78454d = qVar;
    }

    @Override // com.google.android.material.shape.v
    @o0
    public com.google.android.material.shape.r f() {
        return this.f78455e;
    }

    @Override // android.view.View
    public void getFocusedRect(Rect rect) {
        RectF rectF = this.f78452b;
        rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
    }

    @c1({c1.a.LIBRARY_GROUP})
    @m1
    public void k(boolean z10) {
        this.f78456f.h(this, z10);
    }

    @Override // com.google.android.material.shape.v
    public void n(@o0 com.google.android.material.shape.r rVar) {
        com.google.android.material.shape.r rVarG = rVar.G(new n());
        this.f78455e = rVarG;
        this.f78456f.g(this, rVarG);
        i(getBackground(), this.f78455e);
        i(getForeground(), this.f78455e);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Boolean bool = this.f78457g;
        if (bool != null) {
            this.f78456f.h(this, bool.booleanValue());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.f78457g = Boolean.valueOf(this.f78456f.c());
        this.f78456f.h(this, true);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (!this.f78452b.isEmpty() && (action == 9 || action == 10 || action == 7)) {
            if (!this.f78452b.contains(motionEvent.getX(), motionEvent.getY())) {
                if (this.f78459i && this.f78458h != null) {
                    motionEvent.setAction(10);
                    this.f78458h.onHover(this, motionEvent);
                }
                this.f78459i = false;
                return false;
            }
        }
        if (this.f78458h != null) {
            if (!this.f78459i && action == 7) {
                motionEvent.setAction(9);
                this.f78459i = true;
            }
            if (action == 7 || action == 9) {
                this.f78459i = true;
            }
            this.f78458h.onHover(this, motionEvent);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.getBoundsInScreen(this.f78453c);
        if (getX() > 0.0f) {
            this.f78453c.left = (int) (r0.left + this.f78452b.left);
        }
        if (getY() > 0.0f) {
            this.f78453c.top = (int) (r0.top + this.f78452b.top);
        }
        Rect rect = this.f78453c;
        rect.right = Math.round(this.f78452b.width()) + rect.left;
        Rect rect2 = this.f78453c;
        rect2.bottom = Math.round(this.f78452b.height()) + rect2.top;
        accessibilityNodeInfo.setBoundsInScreen(this.f78453c);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.f78452b.isEmpty()) {
            if (!this.f78452b.contains(motionEvent.getX(), motionEvent.getY())) {
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (this.f78451a != -1.0f) {
            l();
        }
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f78452b.isEmpty() && motionEvent.getAction() == 0) {
            if (!this.f78452b.contains(motionEvent.getX(), motionEvent.getY())) {
                return false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setOnHoverListener(@q0 View.OnHoverListener onHoverListener) {
        this.f78458h = onHoverListener;
    }

    public MaskableFrameLayout(@o0 Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MaskableFrameLayout(@o0 Context context, @q0 AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f78451a = -1.0f;
        this.f78452b = new RectF();
        this.f78453c = new Rect();
        this.f78456f = w.a(this);
        this.f78457g = null;
        this.f78459i = false;
        n(com.google.android.material.shape.r.l(context, attributeSet, i10, 0, 0).m());
    }
}