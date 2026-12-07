package androidx.activity;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.d0;
import androidx.lifecycle.q2;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ComponentDialog.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u001b\b\u0007\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0003\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0015¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0015¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0010H\u0015¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0010H\u0017¢\u0006\u0004\b\u0016\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u0018\u0010\u001cJ!\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u0018\u0010\u001fJ!\u0010 \u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b \u0010\u001fJ\u000f\u0010!\u001a\u00020\u0010H\u0017¢\u0006\u0004\b!\u0010\u0014R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001b\u0010/\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R!\u00105\u001a\u0002008FX\u0086\u0084\u0002¢\u0006\u0012\n\u0004\b1\u0010,\u0012\u0004\b4\u0010\u0014\u001a\u0004\b2\u00103R\u0014\u00108\u001a\u00020\"8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u0014\u0010<\u001a\u0002098VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;R\u0014\u0010@\u001a\u00020=8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?R\u0014\u0010D\u001a\u00020A8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bB\u0010C¨\u0006E"}, d2 = {"Landroidx/activity/i0;", "Landroid/app/Dialog;", "Landroidx/lifecycle/o0;", "Landroidx/activity/l1;", "Landroidx/navigationevent/d;", "Landroidx/savedstate/m;", "Landroid/content/Context;", "context", "", "themeResId", "<init>", "(Landroid/content/Context;I)V", "Landroid/os/Bundle;", "onSaveInstanceState", "()Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "()V", "onStop", "onBackPressed", "layoutResID", "setContentView", "(I)V", "Landroid/view/View;", "view", "(Landroid/view/View;)V", "Landroid/view/ViewGroup$LayoutParams;", "params", "(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V", "addContentView", "k", "Landroidx/lifecycle/q0;", "a", "Landroidx/lifecycle/q0;", "_lifecycleRegistry", "Landroidx/savedstate/l;", "b", "Landroidx/savedstate/l;", "savedStateRegistryController", "Landroidx/navigationevent/a;", "c", "Lkotlin/Lazy;", "j", "()Landroidx/navigationevent/a;", "onBackPressedInput", "Landroidx/activity/j1;", "d", "getOnBackPressedDispatcher", "()Landroidx/activity/j1;", "i", "onBackPressedDispatcher", "h", "()Landroidx/lifecycle/q0;", "lifecycleRegistry", "Landroidx/savedstate/j;", "getSavedStateRegistry", "()Landroidx/savedstate/j;", "savedStateRegistry", "Landroidx/lifecycle/d0;", "getLifecycle", "()Landroidx/lifecycle/d0;", "lifecycle", "Landroidx/navigationevent/c;", "getNavigationEventDispatcher", "()Landroidx/navigationevent/c;", "navigationEventDispatcher", "activity"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nComponentDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComponentDialog.kt\nandroidx/activity/ComponentDialog\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,163:1\n1#2:164\n*E\n"})
public class i0 extends Dialog implements androidx.lifecycle.o0, l1, androidx.navigationevent.d, androidx.savedstate.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private androidx.lifecycle.q0 f1378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.savedstate.l f1379b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Lazy f1380c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Lazy f1381d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public i0(@qd.l Context context) {
        this(context, 0, 2, null);
        Intrinsics.p(context, "context");
    }

    public static void f(i0 i0Var) {
        super.onBackPressed();
    }

    private final androidx.lifecycle.q0 h() {
        androidx.lifecycle.q0 q0Var = this.f1378a;
        if (q0Var != null) {
            return q0Var;
        }
        androidx.lifecycle.q0 q0Var2 = new androidx.lifecycle.q0(this);
        this.f1378a = q0Var2;
        return q0Var2;
    }

    public static /* synthetic */ void i() {
    }

    private final androidx.navigationevent.a j() {
        return (androidx.navigationevent.a) this.f1380c.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j1 l(final i0 i0Var) {
        return new j1(new Runnable() { // from class: androidx.activity.f0
            @Override // java.lang.Runnable
            public final void run() {
                i0.f(this.f1370a);
            }
        }, null);
    }

    private static final void m(i0 i0Var) {
        super.onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.navigationevent.a n(i0 i0Var) {
        androidx.navigationevent.a aVar = new androidx.navigationevent.a();
        i0Var.getNavigationEventDispatcher().d(aVar);
        return aVar;
    }

    @Override // android.app.Dialog
    public void addContentView(@qd.l View view, @qd.m ViewGroup.LayoutParams layoutParams) {
        Intrinsics.p(view, "view");
        k();
        super.addContentView(view, layoutParams);
    }

    @Override // androidx.lifecycle.o0
    @qd.l
    public androidx.lifecycle.d0 getLifecycle() {
        return h();
    }

    @Override // androidx.navigationevent.d
    @qd.l
    public androidx.navigationevent.c getNavigationEventDispatcher() {
        return getOnBackPressedDispatcher().k();
    }

    @Override // androidx.activity.l1
    @qd.l
    public final j1 getOnBackPressedDispatcher() {
        return (j1) this.f1381d.getValue();
    }

    @Override // androidx.savedstate.m
    @qd.l
    public androidx.savedstate.j getSavedStateRegistry() {
        return this.f1379b.b();
    }

    @androidx.annotation.i
    public void k() {
        Window window = getWindow();
        Intrinsics.m(window);
        View decorView = window.getDecorView();
        Intrinsics.o(decorView, "getDecorView(...)");
        q2.b(decorView, this);
        Window window2 = getWindow();
        Intrinsics.m(window2);
        View decorView2 = window2.getDecorView();
        Intrinsics.o(decorView2, "getDecorView(...)");
        w1.b(decorView2, this);
        Window window3 = getWindow();
        Intrinsics.m(window3);
        View decorView3 = window3.getDecorView();
        Intrinsics.o(decorView3, "getDecorView(...)");
        androidx.savedstate.r.b(decorView3, this);
        Window window4 = getWindow();
        Intrinsics.m(window4);
        View decorView4 = window4.getDecorView();
        Intrinsics.o(decorView4, "getDecorView(...)");
        androidx.navigationevent.r.b(decorView4, this);
    }

    @Override // android.app.Dialog
    @Deprecated(message = "This method has been deprecated in favor of using the\n      {@link OnBackPressedDispatcher} via {@link #getOnBackPressedDispatcher()}.\n      The OnBackPressedDispatcher controls how back button events are dispatched\n      to one or more {@link OnBackPressedCallback} objects.")
    @androidx.annotation.i
    public void onBackPressed() {
        j().t();
    }

    @Override // android.app.Dialog
    @androidx.annotation.i
    protected void onCreate(@qd.m Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            j1 onBackPressedDispatcher = getOnBackPressedDispatcher();
            OnBackInvokedDispatcher onBackInvokedDispatcherA = e0.a(this);
            Intrinsics.o(onBackInvokedDispatcherA, "getOnBackInvokedDispatcher(...)");
            onBackPressedDispatcher.o(onBackInvokedDispatcherA);
        }
        this.f1379b.d(bundle);
        h().o(d0.a.ON_CREATE);
    }

    @Override // android.app.Dialog
    @qd.l
    public Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        Intrinsics.o(bundleOnSaveInstanceState, "onSaveInstanceState(...)");
        this.f1379b.e(bundleOnSaveInstanceState);
        return bundleOnSaveInstanceState;
    }

    @Override // android.app.Dialog
    @androidx.annotation.i
    protected void onStart() {
        super.onStart();
        h().o(d0.a.ON_RESUME);
    }

    @Override // android.app.Dialog
    @androidx.annotation.i
    protected void onStop() {
        h().o(d0.a.ON_DESTROY);
        this.f1378a = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public void setContentView(int i10) {
        k();
        super.setContentView(i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public i0(@qd.l Context context, @androidx.annotation.h1 int i10) {
        super(context, i10);
        Intrinsics.p(context, "context");
        this.f1379b = androidx.savedstate.l.f63059c.b(this);
        this.f1380c = LazyKt.c(new Function0() { // from class: androidx.activity.g0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return i0.n(this.f1373a);
            }
        });
        this.f1381d = LazyKt.c(new Function0() { // from class: androidx.activity.h0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return i0.l(this.f1376a);
            }
        });
    }

    @Override // android.app.Dialog
    public void setContentView(@qd.l View view) {
        Intrinsics.p(view, "view");
        k();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(@qd.l View view, @qd.m ViewGroup.LayoutParams layoutParams) {
        Intrinsics.p(view, "view");
        k();
        super.setContentView(view, layoutParams);
    }

    public /* synthetic */ i0(Context context, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? 0 : i10);
    }
}