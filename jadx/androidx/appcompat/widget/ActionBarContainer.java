package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.c1;
import d.a;

/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
public class ActionBarContainer extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f2200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f2201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f2202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f2203d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Drawable f2204e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Drawable f2205f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Drawable f2206g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f2207h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f2208i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f2209j;

    @androidx.annotation.x0(21)
    private static class a {
        private a() {
        }

        public static void a(ActionBarContainer actionBarContainer) {
            actionBarContainer.invalidateOutline();
        }
    }

    public ActionBarContainer(Context context) {
        this(context, null);
    }

    private int a(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    private boolean c(View view) {
        return view == null || view.getVisibility() == 8 || view.getMeasuredHeight() == 0;
    }

    public View b() {
        return this.f2201b;
    }

    public void d(Drawable drawable) {
        Drawable drawable2 = this.f2204e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f2204e);
        }
        this.f2204e = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f2202c;
            if (view != null) {
                this.f2204e.setBounds(view.getLeft(), this.f2202c.getTop(), this.f2202c.getRight(), this.f2202c.getBottom());
            }
        }
        boolean z10 = false;
        if (!this.f2207h ? !(this.f2204e != null || this.f2205f != null) : this.f2206g == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        invalidate();
        invalidateOutline();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f2204e;
        if (drawable != null && drawable.isStateful()) {
            this.f2204e.setState(getDrawableState());
        }
        Drawable drawable2 = this.f2205f;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f2205f.setState(getDrawableState());
        }
        Drawable drawable3 = this.f2206g;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f2206g.setState(getDrawableState());
    }

    public void e(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f2206g;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f2206g);
        }
        this.f2206g = drawable;
        boolean z10 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f2207h && (drawable2 = this.f2206g) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!this.f2207h ? !(this.f2204e != null || this.f2205f != null) : this.f2206g == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        invalidate();
        invalidateOutline();
    }

    public void f(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f2205f;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f2205f);
        }
        this.f2205f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f2208i && (drawable2 = this.f2205f) != null) {
                drawable2.setBounds(this.f2201b.getLeft(), this.f2201b.getTop(), this.f2201b.getRight(), this.f2201b.getBottom());
            }
        }
        boolean z10 = false;
        if (!this.f2207h ? !(this.f2204e != null || this.f2205f != null) : this.f2206g == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        invalidate();
        invalidateOutline();
    }

    public void g(ScrollingTabContainerView scrollingTabContainerView) {
        View view = this.f2201b;
        if (view != null) {
            removeView(view);
        }
        this.f2201b = scrollingTabContainerView;
        if (scrollingTabContainerView != null) {
            addView(scrollingTabContainerView);
            ViewGroup.LayoutParams layoutParams = scrollingTabContainerView.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            scrollingTabContainerView.m(false);
        }
    }

    public void h(boolean z10) {
        this.f2200a = z10;
        setDescendantFocusability(z10 ? org.objectweb.asm.w.f117647c : 262144);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f2204e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f2205f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f2206g;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f2202c = findViewById(a.g.f95806a);
        this.f2203d = findViewById(a.g.f95820h);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f2200a || super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0049 A[PHI: r1
      0x0049: PHI (r1v8 boolean) = (r1v1 boolean), (r1v1 boolean), (r1v0 boolean) binds: [B:31:0x00a6, B:33:0x00aa, B:15:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        Drawable drawable;
        super.onLayout(z10, i10, i11, i12, i13);
        View view = this.f2201b;
        boolean z11 = true;
        boolean z12 = false;
        boolean z13 = (view == null || view.getVisibility() == 8) ? false : true;
        if (view != null && view.getVisibility() != 8) {
            int measuredHeight = getMeasuredHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            int measuredHeight2 = measuredHeight - view.getMeasuredHeight();
            int i14 = layoutParams.bottomMargin;
            view.layout(i10, measuredHeight2 - i14, i12, measuredHeight - i14);
        }
        if (this.f2207h) {
            Drawable drawable2 = this.f2206g;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z11 = z12;
            }
        } else {
            if (this.f2204e != null) {
                if (this.f2202c.getVisibility() == 0) {
                    this.f2204e.setBounds(this.f2202c.getLeft(), this.f2202c.getTop(), this.f2202c.getRight(), this.f2202c.getBottom());
                } else {
                    View view2 = this.f2203d;
                    if (view2 == null || view2.getVisibility() != 0) {
                        this.f2204e.setBounds(0, 0, 0, 0);
                    } else {
                        this.f2204e.setBounds(this.f2203d.getLeft(), this.f2203d.getTop(), this.f2203d.getRight(), this.f2203d.getBottom());
                    }
                }
                z12 = true;
            }
            this.f2208i = z13;
            if (z13 && (drawable = this.f2205f) != null) {
                drawable.setBounds(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
        }
        if (z11) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        int i12;
        if (this.f2202c == null && View.MeasureSpec.getMode(i11) == Integer.MIN_VALUE && (i12 = this.f2209j) >= 0) {
            i11 = View.MeasureSpec.makeMeasureSpec(Math.min(i12, View.MeasureSpec.getSize(i11)), Integer.MIN_VALUE);
        }
        super.onMeasure(i10, i11);
        if (this.f2202c == null) {
            return;
        }
        int mode = View.MeasureSpec.getMode(i11);
        View view = this.f2201b;
        if (view == null || view.getVisibility() == 8 || mode == 1073741824) {
            return;
        }
        setMeasuredDimension(getMeasuredWidth(), Math.min((!c(this.f2202c) ? a(this.f2202c) : !c(this.f2203d) ? a(this.f2203d) : 0) + a(this.f2201b), mode == Integer.MIN_VALUE ? View.MeasureSpec.getSize(i11) : Integer.MAX_VALUE));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z10 = i10 == 0;
        Drawable drawable = this.f2204e;
        if (drawable != null) {
            drawable.setVisible(z10, false);
        }
        Drawable drawable2 = this.f2205f;
        if (drawable2 != null) {
            drawable2.setVisible(z10, false);
        }
        Drawable drawable3 = this.f2206g;
        if (drawable3 != null) {
            drawable3.setVisible(z10, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(@androidx.annotation.o0 Drawable drawable) {
        if (drawable == this.f2204e && !this.f2207h) {
            return true;
        }
        if (drawable == this.f2205f && this.f2208i) {
            return true;
        }
        return (drawable == this.f2206g && this.f2207h) || super.verifyDrawable(drawable);
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBackground(new c(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.m.f96103a);
        this.f2204e = typedArrayObtainStyledAttributes.getDrawable(a.m.f96112b);
        this.f2205f = typedArrayObtainStyledAttributes.getDrawable(a.m.f96130d);
        this.f2209j = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.m.f96227o, -1);
        boolean z10 = true;
        if (getId() == a.g.f95825j0) {
            this.f2207h = true;
            this.f2206g = typedArrayObtainStyledAttributes.getDrawable(a.m.f96121c);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.f2207h ? this.f2204e != null || this.f2205f != null : this.f2206g != null) {
            z10 = false;
        }
        setWillNotDraw(z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i10) {
        if (i10 != 0) {
            return super.startActionModeForChild(view, callback, i10);
        }
        return null;
    }
}