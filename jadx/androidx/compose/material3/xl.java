package androidx.compose.material3;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.compose.ui.platform.AbstractComposeView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: WideNavigationRail.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u0000\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0002BCB_\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\n0\f\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0017J(\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00192\u0011\u0010\u001c\u001a\r\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\b\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\nH\u0017¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\nH\u0014¢\u0006\u0004\b!\u0010\u0017J\u000f\u0010\"\u001a\u00020\nH\u0014¢\u0006\u0004\b\"\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\n0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010,R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103RA\u0010\u001c\u001a\r\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\b\u001b2\u0011\u00104\u001a\r\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\b\u001b8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u0018\u0010>\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R$\u0010A\u001a\u00020\u00072\u0006\u0010?\u001a\u00020\u00078\u0014@RX\u0094\u000e¢\u0006\f\n\u0004\b@\u0010(\u001a\u0004\b<\u0010*¨\u0006D"}, d2 = {"Landroidx/compose/material3/xl;", "Landroidx/compose/ui/platform/AbstractComposeView;", "Landroidx/compose/ui/window/m;", "Landroid/content/Context;", "context", "Landroid/view/Window;", "window", "", "shouldDismissOnBackPress", "Lkotlin/Function0;", "", "onDismissRequest", "Lkotlin/Function1;", "", "onPredictiveBack", "onPredictiveBackCancelled", "Landroidx/compose/material3/ws;", "predictiveBackState", "Landroidx/compose/ui/unit/x;", "layoutDirection", "<init>", "(Landroid/content/Context;Landroid/view/Window;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/ws;Landroidx/compose/ui/unit/x;)V", "N", "()V", "O", "Landroidx/compose/runtime/m0;", "parent", "Landroidx/compose/runtime/q;", "content", "P", "(Landroidx/compose/runtime/m0;Lkotlin/jvm/functions/Function2;)V", "f", "(Landroidx/compose/runtime/h0;I)V", "onAttachedToWindow", "onDetachedFromWindow", "k", "Landroid/view/Window;", "getWindow", "()Landroid/view/Window;", "l", "Z", "M", "()Z", "m", "Lkotlin/jvm/functions/Function0;", "n", "Lkotlin/jvm/functions/Function1;", "o", "p", "Landroidx/compose/material3/ws;", "q", "Landroidx/compose/ui/unit/x;", "<set-?>", "r", "Landroidx/compose/runtime/e5;", "L", "()Lkotlin/jvm/functions/Function2;", "Q", "(Lkotlin/jvm/functions/Function2;)V", "", "s", "Ljava/lang/Object;", "backCallback", "value", "t", "shouldCreateCompositionOnAttachedToWindow", "b", "a", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWideNavigationRail.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WideNavigationRail.android.kt\nandroidx/compose/material3/ModalWideNavigationRailDialogLayout\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,487:1\n85#2:488\n117#2,2:489\n*S KotlinDebug\n*F\n+ 1 WideNavigationRail.android.kt\nandroidx/compose/material3/ModalWideNavigationRailDialogLayout\n*L\n186#1:488\n186#1:489,2\n*E\n"})
final class xl extends AbstractComposeView implements androidx.compose.ui.window.m {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final Window f28917k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f28918l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private final Function0<Unit> f28919m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private final Function1<Float, Unit> f28920n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private final Function0<Unit> f28921o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private final ws f28922p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.unit.x f28923q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f28924r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.m
    private Object f28925s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f28926t;

    /* JADX INFO: compiled from: WideNavigationRail.android.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ!\u0010\r\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, d2 = {"Landroidx/compose/material3/xl$a;", "", "<init>", "()V", "Lkotlin/Function0;", "", "onDismissRequest", "Landroid/window/OnBackInvokedCallback;", "b", "(Lkotlin/jvm/functions/Function0;)Landroid/window/OnBackInvokedCallback;", "Landroid/view/View;", "view", "backCallback", "d", "(Landroid/view/View;Ljava/lang/Object;)V", "e", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @androidx.annotation.x0(33)
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        public static final a f28927a = new a();

        private a() {
        }

        public static void a(Function0 function0) {
            function0.invoke();
        }

        @JvmStatic
        @androidx.annotation.u
        @qd.l
        public static final OnBackInvokedCallback b(@qd.l final Function0<Unit> function0) {
            return new OnBackInvokedCallback() { // from class: androidx.compose.material3.wl
                public final void onBackInvoked() {
                    function0.invoke();
                }
            };
        }

        private static final void c(Function0 function0) {
            function0.invoke();
        }

        @JvmStatic
        @androidx.annotation.u
        public static final void d(@qd.l View view, @qd.m Object obj) {
            OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
            if (!(obj instanceof OnBackInvokedCallback) || (onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher()) == null) {
                return;
            }
            onBackInvokedDispatcherFindOnBackInvokedDispatcher.registerOnBackInvokedCallback(1000000, (OnBackInvokedCallback) obj);
        }

        @JvmStatic
        @androidx.annotation.u
        public static final void e(@qd.l View view, @qd.m Object obj) {
            OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
            if (!(obj instanceof OnBackInvokedCallback) || (onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher()) == null) {
                return;
            }
            onBackInvokedDispatcherFindOnBackInvokedDispatcher.unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj);
        }
    }

    /* JADX INFO: compiled from: WideNavigationRail.android.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JO\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/compose/material3/xl$b;", "", "<init>", "()V", "Lkotlin/Function0;", "", "onDismissRequest", "Lkotlin/Function1;", "", "onPredictiveBack", "onPredictiveBackCancelled", "Landroidx/compose/material3/ws;", "predictiveBackState", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroid/window/OnBackAnimationCallback;", "a", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/ws;Landroidx/compose/ui/unit/x;)Landroid/window/OnBackAnimationCallback;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @androidx.annotation.x0(34)
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        public static final b f28928a = new b();

        /* JADX INFO: compiled from: WideNavigationRail.android.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"androidx/compose/material3/xl$b$a", "Landroid/window/OnBackAnimationCallback;", "Landroid/window/BackEvent;", "backEvent", "", "onBackStarted", "(Landroid/window/BackEvent;)V", "onBackProgressed", "onBackInvoked", "()V", "onBackCancelled", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class a implements OnBackAnimationCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ ws f28929a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.unit.x f28930b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function1<Float, Unit> f28931c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Function0<Unit> f28932d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Function0<Unit> f28933e;

            /* JADX WARN: Multi-variable type inference failed */
            a(ws wsVar, androidx.compose.ui.unit.x xVar, Function1<? super Float, Unit> function1, Function0<Unit> function0, Function0<Unit> function02) {
                this.f28929a = wsVar;
                this.f28930b = xVar;
                this.f28931c = function1;
                this.f28932d = function0;
                this.f28933e = function02;
            }

            public void onBackCancelled() {
                this.f28933e.invoke();
            }

            public void onBackInvoked() {
                this.f28932d.invoke();
            }

            public void onBackProgressed(BackEvent backEvent) {
                this.f28929a.c(backEvent.getSwipeEdge() == 0, this.f28930b == androidx.compose.ui.unit.x.Rtl);
                this.f28931c.invoke(Float.valueOf(androidx.compose.material3.internal.g3.f23266a.a(backEvent.getProgress())));
            }

            public void onBackStarted(BackEvent backEvent) {
                this.f28929a.c(backEvent.getSwipeEdge() == 0, this.f28930b == androidx.compose.ui.unit.x.Rtl);
                this.f28931c.invoke(Float.valueOf(androidx.compose.material3.internal.g3.f23266a.a(backEvent.getProgress())));
            }
        }

        private b() {
        }

        @JvmStatic
        @androidx.annotation.u
        @qd.l
        public static final OnBackAnimationCallback a(@qd.l Function0<Unit> function0, @qd.l Function1<? super Float, Unit> function1, @qd.l Function0<Unit> function02, @qd.l ws wsVar, @qd.l androidx.compose.ui.unit.x xVar) {
            return new a(wsVar, xVar, function1, function0, function02);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public xl(@qd.l Context context, @qd.l Window window, boolean z10, @qd.l Function0<Unit> function0, @qd.l Function1<? super Float, Unit> function1, @qd.l Function0<Unit> function02, @qd.l ws wsVar, @qd.l androidx.compose.ui.unit.x xVar) {
        super(context, null, 0, 6, null);
        this.f28917k = window;
        this.f28918l = z10;
        this.f28919m = function0;
        this.f28920n = function1;
        this.f28921o = function02;
        this.f28922p = wsVar;
        this.f28923q = xVar;
        this.f28924r = androidx.compose.runtime.y8.g(e7.f21630a.a(), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit K(xl xlVar, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        xlVar.f(h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    private final Function2<androidx.compose.runtime.h0, Integer, Unit> L() {
        return (Function2) this.f28924r.getValue();
    }

    private final void N() {
        int i10;
        if (!this.f28918l || (i10 = Build.VERSION.SDK_INT) < 33) {
            return;
        }
        if (this.f28925s == null) {
            this.f28925s = i10 >= 34 ? b.a(this.f28919m, this.f28920n, this.f28921o, this.f28922p, this.f28923q) : a.b(this.f28919m);
        }
        a.d(this, this.f28925s);
    }

    private final void O() {
        if (Build.VERSION.SDK_INT >= 33) {
            a.e(this, this.f28925s);
        }
        this.f28925s = null;
    }

    private final void Q(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
        this.f28924r.setValue(function2);
    }

    public final boolean M() {
        return this.f28918l;
    }

    public final void P(@qd.l androidx.compose.runtime.m0 m0Var, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
        D(m0Var);
        Q(function2);
        this.f28926t = true;
        j();
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    @androidx.compose.runtime.q
    public void f(@qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-640057148);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (h0VarA0.r((i11 & 3) != 2, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-640057148, i11, -1, "androidx.compose.material3.ModalWideNavigationRailDialogLayout.Content (WideNavigationRail.android.kt:202)");
            }
            if (androidx.compose.foundation.s0.a(0, L(), h0VarA0)) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.vl
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return xl.K(this.f28232a, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // androidx.compose.ui.window.m
    @qd.l
    public Window getWindow() {
        return this.f28917k;
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        N();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        O();
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    protected boolean s() {
        return this.f28926t;
    }
}