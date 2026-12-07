package com.lzf.easyfloat.core;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import com.lzf.easyfloat.data.FloatConfig;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: TouchUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010\u0015\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0011\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J-\u0010\u001c\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010\u001e\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u001e\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0016\u0010)\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010(R\u0016\u0010+\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010*R\u0016\u0010,\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010*R\u0016\u0010-\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010*R\u0016\u0010.\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010*R\u0016\u0010/\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010*R\u0016\u00101\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010*R\u0016\u00104\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u00103R\u0016\u00105\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u00103R\u0016\u00106\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010*R\u0016\u00108\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010*R\u0016\u0010:\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010*R\u0016\u0010<\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010*R\u0016\u0010>\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010*R\u0016\u0010@\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010*R\u0014\u0010D\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010F\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010*R\u0016\u0010H\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010*¨\u0006I"}, d2 = {"Lcom/lzf/easyfloat/core/g;", "", "Landroid/content/Context;", "context", "Lcom/lzf/easyfloat/data/FloatConfig;", "config", "<init>", "(Landroid/content/Context;Lcom/lzf/easyfloat/data/FloatConfig;)V", "Landroid/view/View;", "view", "Landroid/view/WindowManager$LayoutParams;", "params", "", "f", "(Landroid/view/View;Landroid/view/WindowManager$LayoutParams;)V", "Landroid/view/WindowManager;", "windowManager", "h", "(Landroid/view/View;Landroid/view/WindowManager$LayoutParams;Landroid/view/WindowManager;)V", "c", "(Landroid/view/View;)V", "g", "(Landroid/view/WindowManager$LayoutParams;)V", "", "j", "(Landroid/view/View;)I", "Landroid/view/MotionEvent;", "event", "k", "(Landroid/view/View;Landroid/view/MotionEvent;Landroid/view/WindowManager;Landroid/view/WindowManager$LayoutParams;)V", "l", "a", "Landroid/content/Context;", "e", "()Landroid/content/Context;", "b", "Lcom/lzf/easyfloat/data/FloatConfig;", "d", "()Lcom/lzf/easyfloat/data/FloatConfig;", "Landroid/graphics/Rect;", "Landroid/graphics/Rect;", "parentRect", "I", "parentHeight", "parentWidth", "leftBorder", "topBorder", "rightBorder", "i", "bottomBorder", "", "F", "lastX", "lastY", "leftDistance", "m", "rightDistance", "n", "topDistance", "o", "bottomDistance", "p", "minX", "q", "minY", "", "r", "[I", "location", "s", "statusBarHeight", "t", "emptyHeight", "easyfloat_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final Context f92923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final FloatConfig f92924b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private Rect f92925c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f92926d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f92927e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f92928f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f92929g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f92930h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f92931i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f92932j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f92933k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f92934l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f92935m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f92936n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f92937o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f92938p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f92939q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @l
    private final int[] f92940r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f92941s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f92942t;

    /* JADX INFO: compiled from: TouchUtils.kt */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f92943a;

        static {
            int[] iArr = new int[y7.b.values().length];
            iArr[y7.b.LEFT.ordinal()] = 1;
            iArr[y7.b.RIGHT.ordinal()] = 2;
            iArr[y7.b.TOP.ordinal()] = 3;
            iArr[y7.b.BOTTOM.ordinal()] = 4;
            iArr[y7.b.AUTO_HORIZONTAL.ordinal()] = 5;
            iArr[y7.b.AUTO_VERTICAL.ordinal()] = 6;
            iArr[y7.b.AUTO_SIDE.ordinal()] = 7;
            iArr[y7.b.RESULT_LEFT.ordinal()] = 8;
            iArr[y7.b.RESULT_RIGHT.ordinal()] = 9;
            iArr[y7.b.RESULT_TOP.ordinal()] = 10;
            iArr[y7.b.RESULT_BOTTOM.ordinal()] = 11;
            iArr[y7.b.RESULT_HORIZONTAL.ordinal()] = 12;
            iArr[y7.b.RESULT_VERTICAL.ordinal()] = 13;
            iArr[y7.b.RESULT_SIDE.ordinal()] = 14;
            f92943a = iArr;
        }
    }

    /* JADX INFO: compiled from: TouchUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"com/lzf/easyfloat/core/g$b", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "", "onAnimationRepeat", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "easyfloat_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class b implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f92945b;

        b(View view) {
            this.f92945b = view;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@m Animator animator) {
            g.this.c(this.f92945b);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@m Animator animator) {
            g.this.c(this.f92945b);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@m Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@m Animator animator) {
            g.this.d().setAnim(true);
        }
    }

    public g(@l Context context, @l FloatConfig config) {
        Intrinsics.p(context, "context");
        Intrinsics.p(config, "config");
        this.f92923a = context;
        this.f92924b = config;
        this.f92925c = new Rect();
        this.f92940r = new int[2];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(View view) {
        Function1<View, Unit> function1H;
        this.f92924b.setAnim(false);
        com.lzf.easyfloat.interfaces.d callbacks = this.f92924b.getCallbacks();
        if (callbacks != null) {
            callbacks.a(view);
        }
        com.lzf.easyfloat.interfaces.a floatCallbacks = this.f92924b.getFloatCallbacks();
        if (floatCallbacks == null || (function1H = floatCallbacks.a().h()) == null) {
            return;
        }
        function1H.invoke(view);
    }

    private final void f(View view, WindowManager.LayoutParams layoutParams) {
        com.lzf.easyfloat.utils.b bVar = com.lzf.easyfloat.utils.b.f92955a;
        this.f92927e = bVar.f(this.f92923a);
        this.f92926d = this.f92924b.getDisplayHeight().a(this.f92923a);
        view.getLocationOnScreen(this.f92940r);
        this.f92941s = this.f92940r[1] > layoutParams.y ? bVar.q(view) : 0;
        this.f92942t = (this.f92926d - view.getHeight()) - this.f92941s;
        this.f92928f = Math.max(0, this.f92924b.getLeftBorder());
        this.f92930h = Math.min(this.f92927e, this.f92924b.getRightBorder()) - view.getWidth();
        y7.a showPattern = this.f92924b.getShowPattern();
        y7.a aVar = y7.a.CURRENT_ACTIVITY;
        this.f92929g = showPattern == aVar ? this.f92924b.getImmersionStatusBar() ? this.f92924b.getTopBorder() : this.f92924b.getTopBorder() + bVar.q(view) : this.f92924b.getImmersionStatusBar() ? this.f92924b.getTopBorder() - bVar.q(view) : this.f92924b.getTopBorder();
        this.f92931i = this.f92924b.getShowPattern() == aVar ? this.f92924b.getImmersionStatusBar() ? Math.min(this.f92942t, this.f92924b.getBottomBorder() - view.getHeight()) : Math.min(this.f92942t, (bVar.q(view) + this.f92924b.getBottomBorder()) - view.getHeight()) : this.f92924b.getImmersionStatusBar() ? Math.min(this.f92942t, (this.f92924b.getBottomBorder() - bVar.q(view)) - view.getHeight()) : Math.min(this.f92942t, this.f92924b.getBottomBorder() - view.getHeight());
    }

    private final void g(WindowManager.LayoutParams layoutParams) {
        int i10 = layoutParams.x;
        int i11 = i10 - this.f92928f;
        this.f92934l = i11;
        int i12 = this.f92930h - i10;
        this.f92935m = i12;
        int i13 = layoutParams.y;
        this.f92936n = i13 - this.f92929g;
        this.f92937o = this.f92931i - i13;
        this.f92938p = Math.min(i11, i12);
        this.f92939q = Math.min(this.f92936n, this.f92937o);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void h(final View view, final WindowManager.LayoutParams layoutParams, final WindowManager windowManager) {
        int i10;
        int i11;
        int i12;
        g(layoutParams);
        final boolean z10 = true;
        switch (a.f92943a[this.f92924b.getSidePattern().ordinal()]) {
            case 8:
                i10 = this.f92928f;
                final ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(!z10 ? layoutParams.x : layoutParams.y, i10);
                valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lzf.easyfloat.core.f
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        g.i(z10, layoutParams, windowManager, view, valueAnimatorOfInt, valueAnimator);
                    }
                });
                valueAnimatorOfInt.addListener(new b(view));
                valueAnimatorOfInt.start();
                break;
            case 9:
                i11 = layoutParams.x;
                i12 = this.f92935m;
                i10 = i11 + i12;
                final ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(!z10 ? layoutParams.x : layoutParams.y, i10);
                valueAnimatorOfInt2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lzf.easyfloat.core.f
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        g.i(z10, layoutParams, windowManager, view, valueAnimatorOfInt2, valueAnimator);
                    }
                });
                valueAnimatorOfInt2.addListener(new b(view));
                valueAnimatorOfInt2.start();
                break;
            case 10:
                i10 = this.f92929g;
                z10 = false;
                final ValueAnimator valueAnimatorOfInt22 = ValueAnimator.ofInt(!z10 ? layoutParams.x : layoutParams.y, i10);
                valueAnimatorOfInt22.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lzf.easyfloat.core.f
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        g.i(z10, layoutParams, windowManager, view, valueAnimatorOfInt22, valueAnimator);
                    }
                });
                valueAnimatorOfInt22.addListener(new b(view));
                valueAnimatorOfInt22.start();
                break;
            case 11:
                i10 = this.f92931i;
                z10 = false;
                final ValueAnimator valueAnimatorOfInt222 = ValueAnimator.ofInt(!z10 ? layoutParams.x : layoutParams.y, i10);
                valueAnimatorOfInt222.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lzf.easyfloat.core.f
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        g.i(z10, layoutParams, windowManager, view, valueAnimatorOfInt222, valueAnimator);
                    }
                });
                valueAnimatorOfInt222.addListener(new b(view));
                valueAnimatorOfInt222.start();
                break;
            case 12:
                int i13 = this.f92934l;
                i12 = this.f92935m;
                if (i13 >= i12) {
                    i11 = layoutParams.x;
                    i10 = i11 + i12;
                    final ValueAnimator valueAnimatorOfInt2222 = ValueAnimator.ofInt(!z10 ? layoutParams.x : layoutParams.y, i10);
                    valueAnimatorOfInt2222.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lzf.easyfloat.core.f
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            g.i(z10, layoutParams, windowManager, view, valueAnimatorOfInt2222, valueAnimator);
                        }
                    });
                    valueAnimatorOfInt2222.addListener(new b(view));
                    valueAnimatorOfInt2222.start();
                } else {
                    i10 = this.f92928f;
                    final ValueAnimator valueAnimatorOfInt22222 = ValueAnimator.ofInt(!z10 ? layoutParams.x : layoutParams.y, i10);
                    valueAnimatorOfInt22222.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lzf.easyfloat.core.f
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            g.i(z10, layoutParams, windowManager, view, valueAnimatorOfInt22222, valueAnimator);
                        }
                    });
                    valueAnimatorOfInt22222.addListener(new b(view));
                    valueAnimatorOfInt22222.start();
                }
                break;
            case 13:
                i10 = this.f92936n < this.f92937o ? this.f92929g : this.f92931i;
                z10 = false;
                final ValueAnimator valueAnimatorOfInt222222 = ValueAnimator.ofInt(!z10 ? layoutParams.x : layoutParams.y, i10);
                valueAnimatorOfInt222222.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lzf.easyfloat.core.f
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        g.i(z10, layoutParams, windowManager, view, valueAnimatorOfInt222222, valueAnimator);
                    }
                });
                valueAnimatorOfInt222222.addListener(new b(view));
                valueAnimatorOfInt222222.start();
                break;
            case 14:
                if (this.f92938p >= this.f92939q) {
                    i10 = this.f92936n < this.f92937o ? this.f92929g : this.f92931i;
                    z10 = false;
                    final ValueAnimator valueAnimatorOfInt2222222 = ValueAnimator.ofInt(!z10 ? layoutParams.x : layoutParams.y, i10);
                    valueAnimatorOfInt2222222.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lzf.easyfloat.core.f
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            g.i(z10, layoutParams, windowManager, view, valueAnimatorOfInt2222222, valueAnimator);
                        }
                    });
                    valueAnimatorOfInt2222222.addListener(new b(view));
                    valueAnimatorOfInt2222222.start();
                } else {
                    int i14 = this.f92934l;
                    i12 = this.f92935m;
                    if (i14 >= i12) {
                        i11 = layoutParams.x;
                        i10 = i11 + i12;
                        final ValueAnimator valueAnimatorOfInt22222222 = ValueAnimator.ofInt(!z10 ? layoutParams.x : layoutParams.y, i10);
                        valueAnimatorOfInt22222222.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lzf.easyfloat.core.f
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                g.i(z10, layoutParams, windowManager, view, valueAnimatorOfInt22222222, valueAnimator);
                            }
                        });
                        valueAnimatorOfInt22222222.addListener(new b(view));
                        valueAnimatorOfInt22222222.start();
                    } else {
                        i10 = this.f92928f;
                        final ValueAnimator valueAnimatorOfInt222222222 = ValueAnimator.ofInt(!z10 ? layoutParams.x : layoutParams.y, i10);
                        valueAnimatorOfInt222222222.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lzf.easyfloat.core.f
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                g.i(z10, layoutParams, windowManager, view, valueAnimatorOfInt222222222, valueAnimator);
                            }
                        });
                        valueAnimatorOfInt222222222.addListener(new b(view));
                        valueAnimatorOfInt222222222.start();
                    }
                }
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(boolean z10, WindowManager.LayoutParams params, WindowManager windowManager, View view, ValueAnimator valueAnimator, ValueAnimator valueAnimator2) {
        Intrinsics.p(params, "$params");
        Intrinsics.p(windowManager, "$windowManager");
        Intrinsics.p(view, "$view");
        try {
            if (z10) {
                Object animatedValue = valueAnimator2.getAnimatedValue();
                if (animatedValue == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                }
                params.x = ((Integer) animatedValue).intValue();
            } else {
                Object animatedValue2 = valueAnimator2.getAnimatedValue();
                if (animatedValue2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                }
                params.y = ((Integer) animatedValue2).intValue();
            }
            windowManager.updateViewLayout(view, params);
        } catch (Exception unused) {
            valueAnimator.cancel();
        }
    }

    private final int j(View view) {
        return com.lzf.easyfloat.utils.b.f92955a.q(view);
    }

    @l
    public final FloatConfig d() {
        return this.f92924b;
    }

    @l
    public final Context e() {
        return this.f92923a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f2 A[PHI: r4
      0x00f2: PHI (r4v39 int) = (r4v16 int), (r4v17 int) binds: [B:55:0x00f0, B:65:0x0109] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(@l View view, @l MotionEvent event, @l WindowManager windowManager, @l WindowManager.LayoutParams params) {
        Function1<View, Unit> function1H;
        Function2<View, MotionEvent, Unit> function2G;
        Function2<View, MotionEvent, Unit> function2G2;
        int i10;
        int width;
        Function2<View, MotionEvent, Unit> function2K;
        Intrinsics.p(view, "view");
        Intrinsics.p(event, "event");
        Intrinsics.p(windowManager, "windowManager");
        Intrinsics.p(params, "params");
        com.lzf.easyfloat.interfaces.d callbacks = this.f92924b.getCallbacks();
        if (callbacks != null) {
            callbacks.d(view, event);
        }
        com.lzf.easyfloat.interfaces.a floatCallbacks = this.f92924b.getFloatCallbacks();
        if (floatCallbacks != null && (function2K = floatCallbacks.a().k()) != null) {
            function2K.invoke(view, event);
        }
        int width2 = 0;
        if (!this.f92924b.getDragEnable() || this.f92924b.isAnim()) {
            this.f92924b.setDrag(false);
            return;
        }
        int action = event.getAction() & 255;
        if (action == 0) {
            this.f92924b.setDrag(false);
            this.f92932j = event.getRawX();
            this.f92933k = event.getRawY();
            f(view, params);
            return;
        }
        if (action != 1) {
            if (action == 2) {
                if (event.getRawX() >= this.f92928f) {
                    if (event.getRawX() > view.getWidth() + this.f92930h || event.getRawY() < this.f92929g) {
                        return;
                    }
                    if (event.getRawY() > view.getHeight() + this.f92931i) {
                        return;
                    }
                    float rawX = event.getRawX() - this.f92932j;
                    float rawY = event.getRawY() - this.f92933k;
                    if (!this.f92924b.isDrag()) {
                        if ((rawY * rawY) + (rawX * rawX) < 81.0f) {
                            return;
                        }
                    }
                    this.f92924b.setDrag(true);
                    int i11 = params.x + ((int) rawX);
                    int iQ = params.y + ((int) rawY);
                    int i12 = this.f92928f;
                    if (i11 < i12 || i11 > (i12 = this.f92930h)) {
                        i11 = i12;
                    }
                    if (this.f92924b.getShowPattern() == y7.a.CURRENT_ACTIVITY) {
                        com.lzf.easyfloat.utils.b bVar = com.lzf.easyfloat.utils.b.f92955a;
                        if (iQ < bVar.q(view) && !this.f92924b.getImmersionStatusBar()) {
                            iQ = bVar.q(view);
                        }
                    }
                    int i13 = this.f92929g;
                    if (iQ >= i13) {
                        if (iQ >= 0) {
                            i13 = this.f92931i;
                            if (iQ > i13) {
                                iQ = i13;
                            }
                        } else if (this.f92924b.getImmersionStatusBar()) {
                            int i14 = this.f92941s;
                            if (iQ < (-i14)) {
                                iQ = -i14;
                            }
                        } else {
                            iQ = 0;
                        }
                    }
                    switch (a.f92943a[this.f92924b.getSidePattern().ordinal()]) {
                        case 1:
                            break;
                        case 2:
                            i10 = this.f92927e;
                            width = view.getWidth();
                            width2 = i10 - width;
                            break;
                        case 3:
                            iQ = width2;
                            width2 = i11;
                            break;
                        case 4:
                            width2 = this.f92942t;
                            iQ = width2;
                            width2 = i11;
                            break;
                        case 5:
                            float rawX2 = event.getRawX() * 2;
                            int i15 = this.f92927e;
                            if (rawX2 > i15) {
                                width2 = i15 - view.getWidth();
                            }
                            break;
                        case 6:
                            float rawY2 = (event.getRawY() - this.f92925c.top) * 2;
                            int i16 = this.f92926d;
                            if (rawY2 > i16) {
                                width2 = i16 - view.getHeight();
                            }
                            iQ = width2;
                            width2 = i11;
                            break;
                        case 7:
                            this.f92934l = (int) event.getRawX();
                            this.f92935m = this.f92927e - ((int) event.getRawX());
                            int rawY3 = (int) event.getRawY();
                            int i17 = this.f92925c.top;
                            this.f92936n = rawY3 - i17;
                            this.f92937o = (this.f92926d + i17) - ((int) event.getRawY());
                            this.f92938p = Math.min(this.f92934l, this.f92935m);
                            int iMin = Math.min(this.f92936n, this.f92937o);
                            this.f92939q = iMin;
                            int i18 = this.f92938p;
                            if (i18 >= iMin) {
                                if (this.f92936n != iMin) {
                                    width2 = this.f92942t;
                                }
                                iQ = width2;
                                width2 = i11;
                            } else if (this.f92934l != i18) {
                                i10 = this.f92927e;
                                width = view.getWidth();
                                width2 = i10 - width;
                            }
                            break;
                        default:
                            width2 = i11;
                            break;
                    }
                    params.x = width2;
                    params.y = iQ;
                    windowManager.updateViewLayout(view, params);
                    com.lzf.easyfloat.interfaces.d callbacks2 = this.f92924b.getCallbacks();
                    if (callbacks2 != null) {
                        callbacks2.e(view, event);
                    }
                    com.lzf.easyfloat.interfaces.a floatCallbacks2 = this.f92924b.getFloatCallbacks();
                    if (floatCallbacks2 != null && (function2G2 = floatCallbacks2.a().g()) != null) {
                        function2G2.invoke(view, event);
                    }
                    this.f92932j = event.getRawX();
                    this.f92933k = event.getRawY();
                    return;
                }
            }
            if (action != 3) {
                return;
            }
        }
        if (this.f92924b.isDrag()) {
            com.lzf.easyfloat.interfaces.d callbacks3 = this.f92924b.getCallbacks();
            if (callbacks3 != null) {
                callbacks3.e(view, event);
            }
            com.lzf.easyfloat.interfaces.a floatCallbacks3 = this.f92924b.getFloatCallbacks();
            if (floatCallbacks3 != null && (function2G = floatCallbacks3.a().g()) != null) {
                function2G.invoke(view, event);
            }
            switch (a.f92943a[this.f92924b.getSidePattern().ordinal()]) {
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                    h(view, params, windowManager);
                    break;
                default:
                    com.lzf.easyfloat.interfaces.d callbacks4 = this.f92924b.getCallbacks();
                    if (callbacks4 != null) {
                        callbacks4.a(view);
                    }
                    com.lzf.easyfloat.interfaces.a floatCallbacks4 = this.f92924b.getFloatCallbacks();
                    if (floatCallbacks4 != null && (function1H = floatCallbacks4.a().h()) != null) {
                        function1H.invoke(view);
                    }
                    break;
            }
        }
    }

    public final void l(@l View view, @l WindowManager.LayoutParams params, @l WindowManager windowManager) {
        Intrinsics.p(view, "view");
        Intrinsics.p(params, "params");
        Intrinsics.p(windowManager, "windowManager");
        f(view, params);
        h(view, params, windowManager);
    }
}