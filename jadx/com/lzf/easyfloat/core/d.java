package com.lzf.easyfloat.core;

import android.R;
import android.animation.Animator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.IBinder;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import androidx.core.view.f0;
import com.google.android.material.navigation.NavigationBarView;
import com.lzf.easyfloat.data.FloatConfig;
import com.lzf.easyfloat.utils.h;
import com.lzf.easyfloat.widget.ParentFrameLayout;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.objectweb.asm.w;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: FloatingWindowHelper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001:\u00010B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\rJ\u000f\u0010\u0015\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\rJ\u000f\u0010\u0016\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\rJ\u0019\u0010\u0019\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u0019\u0010\u001c\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0003¢\u0006\u0004\b\u001c\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001e\u0010\u001aJ\u0015\u0010!\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u001f\u0010&\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020#2\b\b\u0002\u0010%\u001a\u00020\b¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u000b¢\u0006\u0004\b(\u0010\rJ\u0017\u0010*\u001a\u00020\u000b2\b\b\u0002\u0010)\u001a\u00020\b¢\u0006\u0004\b*\u0010+J5\u0010.\u001a\u00020\u000b2\b\b\u0002\u0010\u0016\u001a\u00020#2\b\b\u0002\u0010\f\u001a\u00020#2\b\b\u0002\u0010,\u001a\u00020#2\b\b\u0002\u0010-\u001a\u00020#¢\u0006\u0004\b.\u0010/R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010A\u001a\u00020:8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010I\u001a\u00020B8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR$\u0010Q\u001a\u0004\u0018\u00010J8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\u0016\u0010U\u001a\u00020R8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bS\u0010TR\u0018\u0010Y\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010\\\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010^\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010[¨\u0006_"}, d2 = {"Lcom/lzf/easyfloat/core/d;", "", "Landroid/content/Context;", "context", "Lcom/lzf/easyfloat/data/FloatConfig;", "config", "<init>", "(Landroid/content/Context;Lcom/lzf/easyfloat/data/FloatConfig;)V", "", "n", "()Z", "", "y", "()V", "Landroid/app/Activity;", "q", "()Landroid/app/Activity;", "Landroid/os/IBinder;", "v", "()Landroid/os/IBinder;", "j", "B", "x", "Landroid/view/View;", "view", "K", "(Landroid/view/View;)V", "k", "F", "floatingView", "o", "Lcom/lzf/easyfloat/core/d$a;", "callback", "l", "(Lcom/lzf/easyfloat/core/d$a;)V", "", "visible", "needShow", "H", "(IZ)V", "p", "force", "z", "(Z)V", "width", "height", "L", "(IIII)V", "a", "Landroid/content/Context;", "s", "()Landroid/content/Context;", "b", "Lcom/lzf/easyfloat/data/FloatConfig;", "r", "()Lcom/lzf/easyfloat/data/FloatConfig;", "D", "(Lcom/lzf/easyfloat/data/FloatConfig;)V", "Landroid/view/WindowManager;", "c", "Landroid/view/WindowManager;", "w", "()Landroid/view/WindowManager;", "J", "(Landroid/view/WindowManager;)V", "windowManager", "Landroid/view/WindowManager$LayoutParams;", "d", "Landroid/view/WindowManager$LayoutParams;", "u", "()Landroid/view/WindowManager$LayoutParams;", "G", "(Landroid/view/WindowManager$LayoutParams;)V", "params", "Lcom/lzf/easyfloat/widget/ParentFrameLayout;", "e", "Lcom/lzf/easyfloat/widget/ParentFrameLayout;", "t", "()Lcom/lzf/easyfloat/widget/ParentFrameLayout;", "E", "(Lcom/lzf/easyfloat/widget/ParentFrameLayout;)V", "frameLayout", "Lcom/lzf/easyfloat/core/g;", "f", "Lcom/lzf/easyfloat/core/g;", "touchUtils", "Landroid/animation/Animator;", "g", "Landroid/animation/Animator;", "enterAnimator", "h", "I", "lastLayoutMeasureWidth", "i", "lastLayoutMeasureHeight", "easyfloat_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final Context f92898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private FloatConfig f92899b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public WindowManager f92900c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public WindowManager.LayoutParams f92901d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @m
    private ParentFrameLayout f92902e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private g f92903f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @m
    private Animator f92904g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f92905h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f92906i;

    /* JADX INFO: compiled from: FloatingWindowHelper.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/lzf/easyfloat/core/d$a;", "", "", "success", "", "a", "(Z)V", "easyfloat_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface a {
        void a(boolean z10);
    }

    /* JADX INFO: compiled from: FloatingWindowHelper.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/lzf/easyfloat/core/d$b", "Lcom/lzf/easyfloat/interfaces/e;", "Landroid/view/MotionEvent;", "event", "", "a", "(Landroid/view/MotionEvent;)V", "easyfloat_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class b implements com.lzf.easyfloat.interfaces.e {
        b() {
        }

        @Override // com.lzf.easyfloat.interfaces.e
        public void a(@l MotionEvent event) {
            Intrinsics.p(event, "event");
            g gVar = d.this.f92903f;
            if (gVar == null) {
                Intrinsics.S("touchUtils");
                throw null;
            }
            ParentFrameLayout parentFrameLayoutT = d.this.t();
            Intrinsics.m(parentFrameLayoutT);
            gVar.k(parentFrameLayoutT, event, d.this.w(), d.this.u());
        }
    }

    /* JADX INFO: compiled from: FloatingWindowHelper.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/lzf/easyfloat/core/d$c", "Lcom/lzf/easyfloat/widget/ParentFrameLayout$a;", "", "a", "()V", "easyfloat_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class c implements ParentFrameLayout.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f92909b;

        c(View view) {
            this.f92909b = view;
        }

        @Override // com.lzf.easyfloat.widget.ParentFrameLayout.a
        public void a() {
            Function3<Boolean, String, View, Unit> function3E;
            d dVar = d.this;
            dVar.F(dVar.t());
            d dVar2 = d.this;
            ParentFrameLayout parentFrameLayoutT = dVar2.t();
            dVar2.f92905h = parentFrameLayoutT == null ? -1 : parentFrameLayoutT.getMeasuredWidth();
            d dVar3 = d.this;
            ParentFrameLayout parentFrameLayoutT2 = dVar3.t();
            dVar3.f92906i = parentFrameLayoutT2 != null ? parentFrameLayoutT2.getMeasuredHeight() : -1;
            FloatConfig floatConfigR = d.this.r();
            d dVar4 = d.this;
            View floatingView = this.f92909b;
            if (floatConfigR.getFilterSelf$easyfloat_release() || ((floatConfigR.getShowPattern() == y7.a.BACKGROUND && com.lzf.easyfloat.utils.g.f92975a.k()) || (floatConfigR.getShowPattern() == y7.a.FOREGROUND && !com.lzf.easyfloat.utils.g.f92975a.k()))) {
                d.I(dVar4, 8, false, 2, null);
                dVar4.x();
            } else {
                Intrinsics.o(floatingView, "floatingView");
                dVar4.o(floatingView);
            }
            floatConfigR.setLayoutView(floatingView);
            com.lzf.easyfloat.interfaces.f invokeView = floatConfigR.getInvokeView();
            if (invokeView != null) {
                invokeView.a(floatingView);
            }
            com.lzf.easyfloat.interfaces.d callbacks = floatConfigR.getCallbacks();
            if (callbacks != null) {
                callbacks.c(true, null, floatingView);
            }
            com.lzf.easyfloat.interfaces.a floatCallbacks = floatConfigR.getFloatCallbacks();
            if (floatCallbacks == null || (function3E = floatCallbacks.a().e()) == null) {
                return;
            }
            function3E.r(Boolean.TRUE, null, floatingView);
        }
    }

    /* JADX INFO: renamed from: com.lzf.easyfloat.core.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FloatingWindowHelper.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"com/lzf/easyfloat/core/d$d", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "", "onAnimationRepeat", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "easyfloat_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class C0987d implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f92911b;

        C0987d(View view) {
            this.f92911b = view;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@m Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@m Animator animator) {
            d.this.r().setAnim(false);
            if (!d.this.r().getImmersionStatusBar()) {
                d.this.u().flags = 40;
            }
            d.this.x();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@m Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@m Animator animator) {
            this.f92911b.setVisibility(0);
            d.this.r().setAnim(true);
        }
    }

    /* JADX INFO: compiled from: FloatingWindowHelper.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"com/lzf/easyfloat/core/d$e", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "", "onAnimationRepeat", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "easyfloat_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class e implements Animator.AnimatorListener {
        e() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@m Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@m Animator animator) {
            d.A(d.this, false, 1, null);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@m Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@m Animator animator) {
        }
    }

    public d(@l Context context, @l FloatConfig config) {
        Intrinsics.p(context, "context");
        Intrinsics.p(config, "config");
        this.f92898a = context;
        this.f92899b = config;
        this.f92905h = -1;
        this.f92906i = -1;
    }

    public static /* synthetic */ void A(d dVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        dVar.z(z10);
    }

    private final void B() {
        ViewTreeObserver viewTreeObserver;
        final ParentFrameLayout parentFrameLayout = this.f92902e;
        if (parentFrameLayout == null || (viewTreeObserver = parentFrameLayout.getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.lzf.easyfloat.core.b
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                d.C(this.f92894a, parentFrameLayout);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C(d this$0, ParentFrameLayout this_apply) {
        Intrinsics.p(this$0, "this$0");
        Intrinsics.p(this_apply, "$this_apply");
        int i10 = this$0.f92905h;
        boolean z10 = false;
        boolean z11 = i10 == -1 || this$0.f92906i == -1;
        if (i10 == this_apply.getMeasuredWidth() && this$0.f92906i == this_apply.getMeasuredHeight()) {
            z10 = true;
        }
        if (z11 || z10) {
            return;
        }
        if ((this$0.f92899b.getLayoutChangedGravity() & f0.f43904b) != 8388611) {
            if ((this$0.f92899b.getLayoutChangedGravity() & f0.f43905c) == 8388613) {
                this$0.u().x -= this_apply.getMeasuredWidth() - this$0.f92905h;
            } else if ((this$0.f92899b.getLayoutChangedGravity() & 1) == 1 || (this$0.f92899b.getLayoutChangedGravity() & 17) == 17) {
                this$0.u().x += (this$0.f92905h / 2) - (this_apply.getMeasuredWidth() / 2);
            }
        }
        if ((this$0.f92899b.getLayoutChangedGravity() & 48) != 48) {
            if ((this$0.f92899b.getLayoutChangedGravity() & 80) == 80) {
                this$0.u().y -= this_apply.getMeasuredHeight() - this$0.f92906i;
            } else if ((this$0.f92899b.getLayoutChangedGravity() & 16) == 16 || (this$0.f92899b.getLayoutChangedGravity() & 17) == 17) {
                this$0.u().y += (this$0.f92906i / 2) - (this_apply.getMeasuredHeight() / 2);
            }
        }
        this$0.f92905h = this_apply.getMeasuredWidth();
        this$0.f92906i = this_apply.getMeasuredHeight();
        this$0.w().updateViewLayout(this$0.f92902e, this$0.u());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"RtlHardcoded"})
    public final void F(View view) {
        if (!Intrinsics.g(this.f92899b.getLocationPair(), new Pair(0, 0)) || view == null) {
            return;
        }
        Rect rect = new Rect();
        w().getDefaultDisplay().getRectSize(rect);
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int iQ = iArr[1] > u().y ? com.lzf.easyfloat.utils.b.f92955a.q(view) : 0;
        int iA = this.f92899b.getDisplayHeight().a(this.f92898a) - iQ;
        switch (this.f92899b.getGravity()) {
            case 1:
            case 49:
                u().x = (rect.right - view.getWidth()) >> 1;
                break;
            case 5:
            case 53:
            case f0.f43905c /* 8388613 */:
            case 8388661:
                u().x = rect.right - view.getWidth();
                break;
            case 16:
            case 19:
            case NavigationBarView.f79952q /* 8388627 */:
                u().y = (iA - view.getHeight()) >> 1;
                break;
            case 17:
                u().x = (rect.right - view.getWidth()) >> 1;
                u().y = (iA - view.getHeight()) >> 1;
                break;
            case 21:
            case 8388629:
                u().x = rect.right - view.getWidth();
                u().y = (iA - view.getHeight()) >> 1;
                break;
            case 80:
            case w.f117744v1 /* 83 */:
            case 8388691:
                u().y = iA - view.getHeight();
                break;
            case w.f117734t1 /* 81 */:
                u().x = (rect.right - view.getWidth()) >> 1;
                u().y = iA - view.getHeight();
                break;
            case w.f117754x1 /* 85 */:
            case 8388693:
                u().x = rect.right - view.getWidth();
                u().y = iA - view.getHeight();
                break;
        }
        WindowManager.LayoutParams layoutParamsU = u();
        layoutParamsU.x = this.f92899b.getOffsetPair().e().intValue() + layoutParamsU.x;
        WindowManager.LayoutParams layoutParamsU2 = u();
        layoutParamsU2.y = this.f92899b.getOffsetPair().f().intValue() + layoutParamsU2.y;
        if (this.f92899b.getImmersionStatusBar()) {
            if (this.f92899b.getShowPattern() != y7.a.CURRENT_ACTIVITY) {
                u().y -= iQ;
            }
        } else if (this.f92899b.getShowPattern() == y7.a.CURRENT_ACTIVITY) {
            u().y += iQ;
        }
        w().updateViewLayout(view, u());
    }

    public static /* synthetic */ void I(d dVar, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = true;
        }
        dVar.H(i10, z10);
    }

    private final void K(View view) {
        if (view == null) {
            return;
        }
        if (!(view instanceof ViewGroup)) {
            k(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        if (childCount <= 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            int i11 = i10 + 1;
            View child = viewGroup.getChildAt(i10);
            if (child instanceof ViewGroup) {
                K(child);
            } else {
                Intrinsics.o(child, "child");
                k(child);
            }
            if (i11 >= childCount) {
                return;
            } else {
                i10 = i11;
            }
        }
    }

    public static /* synthetic */ void M(d dVar, int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = -1;
        }
        if ((i14 & 2) != 0) {
            i11 = -1;
        }
        if ((i14 & 4) != 0) {
            i12 = -1;
        }
        if ((i14 & 8) != 0) {
            i13 = -1;
        }
        dVar.L(i10, i11, i12, i13);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N(d this$0, ParentFrameLayout it) {
        Intrinsics.p(this$0, "this$0");
        Intrinsics.p(it, "$it");
        g gVar = this$0.f92903f;
        if (gVar != null) {
            gVar.l(it, this$0.u(), this$0.w());
        } else {
            Intrinsics.S("touchUtils");
            throw null;
        }
    }

    private final void j() {
        ParentFrameLayout parentFrameLayout = new ParentFrameLayout(this.f92898a, this.f92899b, null, 0, 12, null);
        this.f92902e = parentFrameLayout;
        parentFrameLayout.setTag(this.f92899b.getFloatTag());
        View layoutView = this.f92899b.getLayoutView();
        if (layoutView == null) {
            layoutView = null;
        } else {
            ParentFrameLayout parentFrameLayout2 = this.f92902e;
            if (parentFrameLayout2 != null) {
                parentFrameLayout2.addView(layoutView);
            }
        }
        if (layoutView == null) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f92898a);
            Integer layoutId = this.f92899b.getLayoutId();
            Intrinsics.m(layoutId);
            layoutView = layoutInflaterFrom.inflate(layoutId.intValue(), (ViewGroup) this.f92902e, true);
        }
        layoutView.setVisibility(4);
        w().addView(this.f92902e, u());
        ParentFrameLayout parentFrameLayout3 = this.f92902e;
        if (parentFrameLayout3 != null) {
            parentFrameLayout3.e(new b());
        }
        ParentFrameLayout parentFrameLayout4 = this.f92902e;
        if (parentFrameLayout4 != null) {
            parentFrameLayout4.d(new c(layoutView));
        }
        B();
    }

    private final void k(View view) {
        if (view instanceof EditText) {
            com.lzf.easyfloat.utils.f.f92974a.f((EditText) view, this.f92899b.getFloatTag());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(a callback, d this$0) {
        Intrinsics.p(callback, "$callback");
        Intrinsics.p(this$0, "this$0");
        callback.a(this$0.n());
    }

    private final boolean n() {
        Function3<Boolean, String, View, Unit> function3E;
        try {
            this.f92903f = new g(this.f92898a, this.f92899b);
            y();
            j();
            this.f92899b.setShow(true);
            return true;
        } catch (Exception e10) {
            com.lzf.easyfloat.interfaces.d callbacks = this.f92899b.getCallbacks();
            if (callbacks != null) {
                callbacks.c(false, String.valueOf(e10), null);
            }
            com.lzf.easyfloat.interfaces.a floatCallbacks = this.f92899b.getFloatCallbacks();
            if (floatCallbacks != null && (function3E = floatCallbacks.a().e()) != null) {
                function3E.r(Boolean.FALSE, String.valueOf(e10), null);
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o(View view) {
        if (this.f92902e == null || this.f92899b.isAnim()) {
            return;
        }
        ParentFrameLayout parentFrameLayout = this.f92902e;
        Intrinsics.m(parentFrameLayout);
        Animator animatorA = new x7.a(parentFrameLayout, u(), w(), this.f92899b).a();
        if (animatorA == null) {
            animatorA = null;
        } else {
            u().flags = 552;
            animatorA.addListener(new C0987d(view));
            animatorA.start();
            Unit unit = Unit.f107790a;
        }
        this.f92904g = animatorA;
        if (animatorA == null) {
            view.setVisibility(0);
            w().updateViewLayout(this.f92902e, u());
        }
    }

    private final Activity q() {
        Context context = this.f92898a;
        return context instanceof Activity ? (Activity) context : com.lzf.easyfloat.utils.g.f92975a.j();
    }

    private final IBinder v() {
        Window window;
        View decorView;
        Activity activityQ = q();
        if (activityQ == null || (window = activityQ.getWindow()) == null || (decorView = window.getDecorView()) == null) {
            return null;
        }
        return decorView.getWindowToken();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x() {
        ParentFrameLayout parentFrameLayout;
        if (!this.f92899b.getHasEditText() || (parentFrameLayout = this.f92902e) == null) {
            return;
        }
        K(parentFrameLayout);
    }

    private final void y() {
        Object systemService = this.f92898a.getSystemService("window");
        if (systemService == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.WindowManager");
        }
        this.f92900c = (WindowManager) systemService;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        if (this.f92899b.getShowPattern() == y7.a.CURRENT_ACTIVITY) {
            layoutParams.type = 1000;
            layoutParams.token = v();
        } else {
            layoutParams.type = 2038;
        }
        layoutParams.format = 1;
        layoutParams.gravity = 8388659;
        layoutParams.flags = this.f92899b.getImmersionStatusBar() ? 552 : 40;
        layoutParams.width = this.f92899b.getWidthMatch() ? -1 : -2;
        layoutParams.height = this.f92899b.getHeightMatch() ? -1 : -2;
        if (this.f92899b.getImmersionStatusBar() && this.f92899b.getHeightMatch()) {
            layoutParams.height = com.lzf.easyfloat.utils.b.f92955a.d(this.f92898a);
        }
        if (!Intrinsics.g(this.f92899b.getLocationPair(), new Pair(0, 0))) {
            layoutParams.x = this.f92899b.getLocationPair().e().intValue();
            layoutParams.y = this.f92899b.getLocationPair().f().intValue();
        }
        Unit unit = Unit.f107790a;
        this.f92901d = layoutParams;
    }

    public final void D(@l FloatConfig floatConfig) {
        Intrinsics.p(floatConfig, "<set-?>");
        this.f92899b = floatConfig;
    }

    public final void E(@m ParentFrameLayout parentFrameLayout) {
        this.f92902e = parentFrameLayout;
    }

    public final void G(@l WindowManager.LayoutParams layoutParams) {
        Intrinsics.p(layoutParams, "<set-?>");
        this.f92901d = layoutParams;
    }

    public final void H(int i10, boolean z10) {
        Function1<View, Unit> function1I;
        Function1<View, Unit> function1J;
        ParentFrameLayout parentFrameLayout = this.f92902e;
        if (parentFrameLayout != null) {
            Intrinsics.m(parentFrameLayout);
            if (parentFrameLayout.getChildCount() < 1) {
                return;
            }
            this.f92899b.setNeedShow$easyfloat_release(z10);
            ParentFrameLayout parentFrameLayout2 = this.f92902e;
            Intrinsics.m(parentFrameLayout2);
            parentFrameLayout2.setVisibility(i10);
            ParentFrameLayout parentFrameLayout3 = this.f92902e;
            Intrinsics.m(parentFrameLayout3);
            View view = parentFrameLayout3.getChildAt(0);
            if (i10 == 0) {
                this.f92899b.setShow(true);
                com.lzf.easyfloat.interfaces.d callbacks = this.f92899b.getCallbacks();
                if (callbacks != null) {
                    Intrinsics.o(view, "view");
                    callbacks.f(view);
                }
                com.lzf.easyfloat.interfaces.a floatCallbacks = this.f92899b.getFloatCallbacks();
                if (floatCallbacks == null || (function1J = floatCallbacks.a().j()) == null) {
                    return;
                }
                Intrinsics.o(view, "view");
                function1J.invoke(view);
                return;
            }
            this.f92899b.setShow(false);
            com.lzf.easyfloat.interfaces.d callbacks2 = this.f92899b.getCallbacks();
            if (callbacks2 != null) {
                Intrinsics.o(view, "view");
                callbacks2.b(view);
            }
            com.lzf.easyfloat.interfaces.a floatCallbacks2 = this.f92899b.getFloatCallbacks();
            if (floatCallbacks2 == null || (function1I = floatCallbacks2.a().i()) == null) {
                return;
            }
            Intrinsics.o(view, "view");
            function1I.invoke(view);
        }
    }

    public final void J(@l WindowManager windowManager) {
        Intrinsics.p(windowManager, "<set-?>");
        this.f92900c = windowManager;
    }

    public final void L(int i10, int i11, int i12, int i13) {
        final ParentFrameLayout parentFrameLayout = this.f92902e;
        if (parentFrameLayout == null) {
            return;
        }
        if (i10 == -1 && i11 == -1 && i12 == -1 && i13 == -1) {
            parentFrameLayout.postDelayed(new Runnable() { // from class: com.lzf.easyfloat.core.a
                @Override // java.lang.Runnable
                public final void run() {
                    d.N(this.f92892a, parentFrameLayout);
                }
            }, 200L);
            return;
        }
        if (i10 != -1) {
            u().x = i10;
        }
        if (i11 != -1) {
            u().y = i11;
        }
        if (i12 != -1) {
            u().width = i12;
        }
        if (i13 != -1) {
            u().height = i13;
        }
        w().updateViewLayout(parentFrameLayout, u());
    }

    public final void l(@l final a callback) {
        Function3<Boolean, String, View, Unit> function3E;
        View viewFindViewById;
        Intrinsics.p(callback, "callback");
        if (this.f92899b.getShowPattern() != y7.a.CURRENT_ACTIVITY || v() != null) {
            callback.a(n());
            return;
        }
        Activity activityQ = q();
        if (activityQ != null && (viewFindViewById = activityQ.findViewById(R.id.content)) != null) {
            viewFindViewById.post(new Runnable() { // from class: com.lzf.easyfloat.core.c
                @Override // java.lang.Runnable
                public final void run() {
                    d.m(callback, this);
                }
            });
            return;
        }
        callback.a(false);
        com.lzf.easyfloat.interfaces.d callbacks = this.f92899b.getCallbacks();
        if (callbacks != null) {
            callbacks.c(false, "Activity is null.", null);
        }
        com.lzf.easyfloat.interfaces.a floatCallbacks = this.f92899b.getFloatCallbacks();
        if (floatCallbacks == null || (function3E = floatCallbacks.a().e()) == null) {
            return;
        }
        function3E.r(Boolean.FALSE, "Activity is null.", null);
    }

    public final void p() {
        if (this.f92902e != null) {
            if (this.f92899b.isAnim() && this.f92904g == null) {
                return;
            }
            Animator animator = this.f92904g;
            if (animator != null) {
                animator.cancel();
            }
            ParentFrameLayout parentFrameLayout = this.f92902e;
            Intrinsics.m(parentFrameLayout);
            Animator animatorB = new x7.a(parentFrameLayout, u(), w(), this.f92899b).b();
            if (animatorB == null) {
                A(this, false, 1, null);
            } else {
                if (this.f92899b.isAnim()) {
                    return;
                }
                this.f92899b.setAnim(true);
                u().flags = 552;
                animatorB.addListener(new e());
                animatorB.start();
            }
        }
    }

    @l
    public final FloatConfig r() {
        return this.f92899b;
    }

    @l
    public final Context s() {
        return this.f92898a;
    }

    @m
    public final ParentFrameLayout t() {
        return this.f92902e;
    }

    @l
    public final WindowManager.LayoutParams u() {
        WindowManager.LayoutParams layoutParams = this.f92901d;
        if (layoutParams != null) {
            return layoutParams;
        }
        Intrinsics.S("params");
        throw null;
    }

    @l
    public final WindowManager w() {
        WindowManager windowManager = this.f92900c;
        if (windowManager != null) {
            return windowManager;
        }
        Intrinsics.S("windowManager");
        throw null;
    }

    public final void z(boolean z10) {
        try {
            this.f92899b.setAnim(false);
            com.lzf.easyfloat.core.e.f92913a.h(this.f92899b.getFloatTag());
            WindowManager windowManagerW = w();
            if (z10) {
                windowManagerW.removeViewImmediate(this.f92902e);
            } else {
                windowManagerW.removeView(this.f92902e);
            }
        } catch (Exception e10) {
            h.f92979a.c(Intrinsics.C("浮窗关闭出现异常：", e10));
        }
    }
}