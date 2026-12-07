package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: loaded from: classes4.dex */
abstract class HeaderBehavior<V extends View> extends ViewOffsetBehavior<V> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f77922k = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @q0
    private Runnable f77923d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    OverScroller f77924e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f77925f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f77926g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f77927h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f77928i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @q0
    private VelocityTracker f77929j;

    private class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CoordinatorLayout f77930a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final V f77931b;

        a(CoordinatorLayout coordinatorLayout, V v10) {
            this.f77930a = coordinatorLayout;
            this.f77931b = v10;
        }

        @Override // java.lang.Runnable
        public void run() {
            OverScroller overScroller;
            if (this.f77931b == null || (overScroller = HeaderBehavior.this.f77924e) == null) {
                return;
            }
            if (!overScroller.computeScrollOffset()) {
                HeaderBehavior.this.c0(this.f77930a, this.f77931b);
                return;
            }
            HeaderBehavior headerBehavior = HeaderBehavior.this;
            headerBehavior.e0(this.f77930a, this.f77931b, headerBehavior.f77924e.getCurrY());
            this.f77931b.postOnAnimation(this);
        }
    }

    public HeaderBehavior() {
        this.f77926g = -1;
        this.f77928i = -1;
    }

    private void X() {
        if (this.f77929j == null) {
            this.f77929j = VelocityTracker.obtain();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008b A[ADDED_TO_REGION] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean L(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, @o0 MotionEvent motionEvent) {
        boolean z10;
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            VelocityTracker velocityTracker3 = this.f77929j;
            if (velocityTracker3 != null) {
                velocityTracker3.addMovement(motionEvent);
                this.f77929j.computeCurrentVelocity(1000);
                Y(coordinatorLayout, v10, -a0(v10), 0, this.f77929j.getYVelocity(this.f77926g));
                z10 = true;
            }
            this.f77925f = false;
            this.f77926g = -1;
            velocityTracker = this.f77929j;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f77929j = null;
            }
            velocityTracker2 = this.f77929j;
            if (velocityTracker2 != null) {
            }
            if (this.f77925f) {
            }
        }
        if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f77926g);
            if (iFindPointerIndex != -1) {
                int y10 = (int) motionEvent.getY(iFindPointerIndex);
                int i10 = this.f77927h - y10;
                this.f77927h = y10;
                d0(coordinatorLayout, v10, i10, Z(v10), 0);
            }
        }
        if (actionMasked != 3) {
            if (actionMasked == 6) {
                int i11 = motionEvent.getActionIndex() == 0 ? 1 : 0;
                this.f77926g = motionEvent.getPointerId(i11);
                this.f77927h = (int) (motionEvent.getY(i11) + 0.5f);
            }
        }
        z10 = false;
        velocityTracker2 = this.f77929j;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        return !this.f77925f || z10;
        z10 = false;
        this.f77925f = false;
        this.f77926g = -1;
        velocityTracker = this.f77929j;
        if (velocityTracker != null) {
        }
        velocityTracker2 = this.f77929j;
        if (velocityTracker2 != null) {
        }
        if (this.f77925f) {
        }
    }

    boolean W(V v10) {
        return false;
    }

    final boolean Y(CoordinatorLayout coordinatorLayout, @o0 V v10, int i10, int i11, float f10) {
        Runnable runnable = this.f77923d;
        if (runnable != null) {
            v10.removeCallbacks(runnable);
            this.f77923d = null;
        }
        if (this.f77924e == null) {
            this.f77924e = new OverScroller(v10.getContext());
        }
        this.f77924e.fling(0, O(), 0, Math.round(f10), 0, 0, i10, i11);
        if (!this.f77924e.computeScrollOffset()) {
            c0(coordinatorLayout, v10);
            return false;
        }
        a aVar = new a(coordinatorLayout, v10);
        this.f77923d = aVar;
        v10.postOnAnimation(aVar);
        return true;
    }

    int Z(@o0 V v10) {
        return -v10.getHeight();
    }

    int a0(@o0 V v10) {
        return v10.getHeight();
    }

    int b0() {
        return O();
    }

    void c0(CoordinatorLayout coordinatorLayout, V v10) {
    }

    final int d0(CoordinatorLayout coordinatorLayout, V v10, int i10, int i11, int i12) {
        return f0(coordinatorLayout, v10, b0() - i10, i11, i12);
    }

    int e0(CoordinatorLayout coordinatorLayout, V v10, int i10) {
        return f0(coordinatorLayout, v10, i10, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    int f0(CoordinatorLayout coordinatorLayout, V v10, int i10, int i11, int i12) {
        int iE;
        int iO = O();
        if (i11 == 0 || iO < i11 || iO > i12 || iO == (iE = o1.a.e(i10, i11, i12))) {
            return 0;
        }
        U(iE);
        return iO - iE;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean s(@o0 CoordinatorLayout coordinatorLayout, @o0 V v10, @o0 MotionEvent motionEvent) {
        int iFindPointerIndex;
        if (this.f77928i < 0) {
            this.f77928i = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f77925f) {
            int i10 = this.f77926g;
            if (i10 == -1 || (iFindPointerIndex = motionEvent.findPointerIndex(i10)) == -1) {
                return false;
            }
            int y10 = (int) motionEvent.getY(iFindPointerIndex);
            if (Math.abs(y10 - this.f77927h) > this.f77928i) {
                this.f77927h = y10;
                return true;
            }
        }
        if (motionEvent.getActionMasked() == 0) {
            this.f77926g = -1;
            int x10 = (int) motionEvent.getX();
            int y11 = (int) motionEvent.getY();
            boolean z10 = W(v10) && coordinatorLayout.P(v10, x10, y11);
            this.f77925f = z10;
            if (z10) {
                this.f77927h = y11;
                this.f77926g = motionEvent.getPointerId(0);
                X();
                OverScroller overScroller = this.f77924e;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.f77924e.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker = this.f77929j;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }

    public HeaderBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f77926g = -1;
        this.f77928i = -1;
    }
}