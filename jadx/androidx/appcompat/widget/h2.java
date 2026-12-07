package androidx.appcompat.widget;

import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;
import androidx.annotation.c1;

/* JADX INFO: compiled from: TooltipCompatHandler.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
class h2 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f2815k = "TooltipCompatHandler";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final long f2816l = 2500;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final long f2817m = 15000;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final long f2818n = 3000;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static h2 f2819o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static h2 f2820p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f2821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharSequence f2822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f2823c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f2826f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f2827g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private i2 f2828h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f2829i;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Runnable f2824d = new Runnable() { // from class: androidx.appcompat.widget.f2
        @Override // java.lang.Runnable
        public final void run() {
            this.f2769a.h(false);
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Runnable f2825e = new Runnable() { // from class: androidx.appcompat.widget.g2
        @Override // java.lang.Runnable
        public final void run() {
            this.f2784a.d();
        }
    };

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f2830j = true;

    private h2(View view, CharSequence charSequence) {
        this.f2821a = view;
        this.f2822b = charSequence;
        this.f2823c = androidx.core.view.c2.g(ViewConfiguration.get(view.getContext()));
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    private void b() {
        this.f2821a.removeCallbacks(this.f2824d);
    }

    private void c() {
        this.f2830j = true;
    }

    private void e() {
        this.f2821a.postDelayed(this.f2824d, ViewConfiguration.getLongPressTimeout());
    }

    private static void f(h2 h2Var) {
        h2 h2Var2 = f2819o;
        if (h2Var2 != null) {
            h2Var2.b();
        }
        f2819o = h2Var;
        if (h2Var != null) {
            h2Var.e();
        }
    }

    public static void g(View view, CharSequence charSequence) {
        h2 h2Var = f2819o;
        if (h2Var != null && h2Var.f2821a == view) {
            f(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new h2(view, charSequence);
            return;
        }
        h2 h2Var2 = f2820p;
        if (h2Var2 != null && h2Var2.f2821a == view) {
            h2Var2.d();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    private boolean i(MotionEvent motionEvent) {
        int x10 = (int) motionEvent.getX();
        int y10 = (int) motionEvent.getY();
        if (!this.f2830j && Math.abs(x10 - this.f2826f) <= this.f2823c && Math.abs(y10 - this.f2827g) <= this.f2823c) {
            return false;
        }
        this.f2826f = x10;
        this.f2827g = y10;
        this.f2830j = false;
        return true;
    }

    void d() {
        if (f2820p == this) {
            f2820p = null;
            i2 i2Var = this.f2828h;
            if (i2Var != null) {
                i2Var.c();
                this.f2828h = null;
                this.f2830j = true;
                this.f2821a.removeOnAttachStateChangeListener(this);
            }
        }
        if (f2819o == this) {
            f(null);
        }
        this.f2821a.removeCallbacks(this.f2825e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h(boolean z10) {
        long longPressTimeout;
        long j10;
        long j11;
        if (this.f2821a.isAttachedToWindow()) {
            f(null);
            h2 h2Var = f2820p;
            if (h2Var != null) {
                h2Var.d();
            }
            f2820p = this;
            this.f2829i = z10;
            i2 i2Var = new i2(this.f2821a.getContext());
            this.f2828h = i2Var;
            i2Var.e(this.f2821a, this.f2826f, this.f2827g, this.f2829i, this.f2822b);
            this.f2821a.addOnAttachStateChangeListener(this);
            if (this.f2829i) {
                j11 = f2816l;
            } else {
                if ((androidx.core.view.y1.H0(this.f2821a) & 1) == 1) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j10 = 3000;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j10 = 15000;
                }
                j11 = j10 - longPressTimeout;
            }
            this.f2821a.removeCallbacks(this.f2825e);
            this.f2821a.postDelayed(this.f2825e, j11);
        }
    }

    @Override // android.view.View.OnHoverListener
    public boolean onHover(View view, MotionEvent motionEvent) {
        if (this.f2828h != null && this.f2829i) {
            return false;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.f2821a.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                this.f2830j = true;
                d();
            }
        } else if (this.f2821a.isEnabled() && this.f2828h == null && i(motionEvent)) {
            f(this);
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        this.f2826f = view.getWidth() / 2;
        this.f2827g = view.getHeight() / 2;
        h(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        d();
    }
}