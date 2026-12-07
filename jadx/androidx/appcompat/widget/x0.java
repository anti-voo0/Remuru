package androidx.appcompat.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import androidx.annotation.c1;

/* JADX INFO: compiled from: ForwardingListener.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
public abstract class x0 implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f3084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f3086c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final View f3087d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Runnable f3088e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Runnable f3089f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f3090g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f3091h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int[] f3092i = new int[2];

    /* JADX INFO: compiled from: ForwardingListener.java */
    private class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewParent parent = x0.this.f3087d.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    /* JADX INFO: compiled from: ForwardingListener.java */
    private class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            x0.this.e();
        }
    }

    public x0(View view) {
        this.f3087d = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f3084a = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f3085b = tapTimeout;
        this.f3086c = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    private void a() {
        Runnable runnable = this.f3089f;
        if (runnable != null) {
            this.f3087d.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.f3088e;
        if (runnable2 != null) {
            this.f3087d.removeCallbacks(runnable2);
        }
    }

    private boolean f(MotionEvent motionEvent) {
        u0 u0Var;
        View view = this.f3087d;
        androidx.appcompat.view.menu.r rVarB = b();
        if (rVarB != null && rVarB.c() && (u0Var = (u0) rVarB.k()) != null && u0Var.isShown()) {
            MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
            i(view, motionEventObtainNoHistory);
            j(u0Var, motionEventObtainNoHistory);
            boolean zF = u0Var.f(motionEventObtainNoHistory, this.f3091h);
            motionEventObtainNoHistory.recycle();
            int actionMasked = motionEvent.getActionMasked();
            boolean z10 = (actionMasked == 1 || actionMasked == 3) ? false : true;
            if (zF && z10) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean g(MotionEvent motionEvent) {
        View view = this.f3087d;
        if (!view.isEnabled()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f3091h = motionEvent.getPointerId(0);
            if (this.f3088e == null) {
                this.f3088e = new a();
            }
            view.postDelayed(this.f3088e, this.f3085b);
            if (this.f3089f == null) {
                this.f3089f = new b();
            }
            view.postDelayed(this.f3089f, this.f3086c);
        } else if (actionMasked == 1) {
            a();
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f3091h);
            if (iFindPointerIndex >= 0 && !h(view, motionEvent.getX(iFindPointerIndex), motionEvent.getY(iFindPointerIndex), this.f3084a)) {
                a();
                view.getParent().requestDisallowInterceptTouchEvent(true);
                return true;
            }
        } else if (actionMasked == 3) {
        }
        return false;
    }

    private static boolean h(View view, float f10, float f11, float f12) {
        float f13 = -f12;
        return f10 >= f13 && f11 >= f13 && f10 < ((float) (view.getRight() - view.getLeft())) + f12 && f11 < ((float) (view.getBottom() - view.getTop())) + f12;
    }

    private boolean i(View view, MotionEvent motionEvent) {
        view.getLocationOnScreen(this.f3092i);
        motionEvent.offsetLocation(r0[0], r0[1]);
        return true;
    }

    private boolean j(View view, MotionEvent motionEvent) {
        view.getLocationOnScreen(this.f3092i);
        motionEvent.offsetLocation(-r0[0], -r0[1]);
        return true;
    }

    public abstract androidx.appcompat.view.menu.r b();

    protected boolean c() {
        androidx.appcompat.view.menu.r rVarB = b();
        if (rVarB == null || rVarB.c()) {
            return true;
        }
        rVarB.a();
        return true;
    }

    protected boolean d() {
        androidx.appcompat.view.menu.r rVarB = b();
        if (rVarB == null || !rVarB.c()) {
            return true;
        }
        rVarB.dismiss();
        return true;
    }

    void e() {
        a();
        View view = this.f3087d;
        if (view.isEnabled() && !view.isLongClickable() && c()) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
            view.onTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
            this.f3090g = true;
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z10;
        boolean z11 = this.f3090g;
        if (z11) {
            z10 = f(motionEvent) || !d();
        } else {
            z10 = g(motionEvent) && c();
            if (z10) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                this.f3087d.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.f3090g = z10;
        return z10 || z11;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f3090g = false;
        this.f3091h = -1;
        Runnable runnable = this.f3088e;
        if (runnable != null) {
            this.f3087d.removeCallbacks(runnable);
        }
    }
}