package androidx.compose.material.ripple;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.AnimationUtils;
import androidx.compose.foundation.interaction.l;
import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: RippleHostView.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 02\u00020\u0001:\u00014B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\nJ\u001f\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J7\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"JK\u0010\u0016\u001a\u00020\b2\u0006\u0010$\u001a\u00020#2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\r2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\b0,¢\u0006\u0004\b\u0016\u0010.J\r\u0010/\u001a\u00020\b¢\u0006\u0004\b/\u0010\u001eJ-\u00100\u001a\u00020\b2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\r2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020\b¢\u0006\u0004\b2\u0010\u001eR\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u00107R\u0018\u0010:\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u00109R\u0018\u0010=\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010<R\u001e\u0010-\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010>¨\u0006?"}, d2 = {"Landroidx/compose/material/ripple/RippleHostView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "bounded", "", "c", "(Z)V", "pressed", "g", "", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "changed", "l", "t", "r", "b", "onLayout", "(ZIIII)V", "Landroid/graphics/Canvas;", "canvas", "draw", "(Landroid/graphics/Canvas;)V", "refreshDrawableState", "()V", "Landroid/graphics/drawable/Drawable;", "who", "invalidateDrawable", "(Landroid/graphics/drawable/Drawable;)V", "Landroidx/compose/foundation/interaction/l$b;", "interaction", "Lo0/n;", "size", "radius", "Landroidx/compose/ui/graphics/h2;", "color", "", "alpha", "Lkotlin/Function0;", "onInvalidateRipple", "(Landroidx/compose/foundation/interaction/l$b;ZJIJFLkotlin/jvm/functions/Function0;)V", "e", "f", "(JIJF)V", "d", "Landroidx/compose/material/ripple/a0;", "a", "Landroidx/compose/material/ripple/a0;", "ripple", "Ljava/lang/Boolean;", "", "Ljava/lang/Long;", "lastRippleStateChangeTimeMillis", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "resetRippleRunnable", "Lkotlin/jvm/functions/Function0;", "material-ripple"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class RippleHostView extends View {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f19070g = 8;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final long f19071h = 5;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f19072i = 50;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private a0 f19075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private Boolean f19076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private Long f19077c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private Runnable f19078d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private Function0<Unit> f19079e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    public static final a f19069f = new a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private static final int[] f19073j = {R.attr.state_pressed, R.attr.state_enabled};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private static final int[] f19074k = new int[0];

    /* JADX INFO: compiled from: RippleHostView.android.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"Landroidx/compose/material/ripple/RippleHostView$a;", "", "<init>", "()V", "", "MinimumRippleStateChangeTime", "J", "ResetRippleDelayDuration", "", "PressedState", "[I", "RestingState", "material-ripple"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public RippleHostView(@qd.l Context context) {
        super(context);
    }

    private final void c(boolean z10) {
        a0 a0Var = new a0(z10);
        setBackground(a0Var);
        this.f19075a = a0Var;
    }

    private final void g(boolean z10) {
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        Runnable runnable = this.f19078d;
        if (runnable != null) {
            removeCallbacks(runnable);
            runnable.run();
        }
        Long l10 = this.f19077c;
        long jLongValue = jCurrentAnimationTimeMillis - (l10 != null ? l10.longValue() : 0L);
        if (z10 || jLongValue >= f19071h) {
            int[] iArr = z10 ? f19073j : f19074k;
            a0 a0Var = this.f19075a;
            if (a0Var != null) {
                a0Var.setState(iArr);
            }
        } else {
            Runnable runnable2 = new Runnable() { // from class: androidx.compose.material.ripple.q
                @Override // java.lang.Runnable
                public final void run() {
                    RippleHostView.h(this.f19164a);
                }
            };
            this.f19078d = runnable2;
            postDelayed(runnable2, f19072i);
        }
        this.f19077c = Long.valueOf(jCurrentAnimationTimeMillis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(RippleHostView rippleHostView) {
        a0 a0Var = rippleHostView.f19075a;
        if (a0Var != null) {
            a0Var.setState(f19074k);
        }
        rippleHostView.f19078d = null;
    }

    public final void b(@qd.l l.b bVar, boolean z10, long j10, int i10, long j11, float f10, @qd.l Function0<Unit> function0) {
        if (this.f19075a == null || !Boolean.valueOf(z10).equals(this.f19076b)) {
            c(z10);
            this.f19076b = Boolean.valueOf(z10);
        }
        a0 a0Var = this.f19075a;
        Intrinsics.m(a0Var);
        this.f19079e = function0;
        f(j10, i10, j11, f10);
        if (z10) {
            a0Var.setHotspot(o0.g.q(bVar.a()), o0.g.s(bVar.a()));
        } else {
            a0Var.setHotspot(a0Var.getBounds().centerX(), a0Var.getBounds().centerY());
        }
        g(true);
    }

    public final void d() {
        this.f19079e = null;
        Runnable runnable = this.f19078d;
        if (runnable != null) {
            removeCallbacks(runnable);
            Runnable runnable2 = this.f19078d;
            Intrinsics.m(runnable2);
            runnable2.run();
        } else {
            a0 a0Var = this.f19075a;
            if (a0Var != null) {
                a0Var.setState(f19074k);
            }
        }
        a0 a0Var2 = this.f19075a;
        if (a0Var2 == null) {
            return;
        }
        a0Var2.setVisible(false, false);
        unscheduleDrawable(a0Var2);
    }

    @Override // android.view.View
    public void draw(@qd.l Canvas canvas) {
        if (isAttachedToWindow()) {
            super.draw(canvas);
        } else {
            d();
        }
    }

    public final void e() {
        g(false);
    }

    public final void f(long j10, int i10, long j11, float f10) {
        a0 a0Var = this.f19075a;
        if (a0Var == null) {
            return;
        }
        if (a0Var.getRadius() != i10) {
            a0Var.setRadius(i10);
        }
        a0Var.b(j11, f10);
        Rect rect = new Rect(0, 0, MathKt.L0(o0.n.t(j10)), MathKt.L0(o0.n.m(j10)));
        setLeft(rect.left);
        setTop(rect.top);
        setRight(rect.right);
        setBottom(rect.bottom);
        a0Var.setBounds(rect);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@qd.l Drawable drawable) {
        Function0<Unit> function0 = this.f19079e;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public void refreshDrawableState() {
    }
}