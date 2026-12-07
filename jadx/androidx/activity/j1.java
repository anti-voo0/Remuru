package androidx.activity;

import android.window.OnBackInvokedDispatcher;
import androidx.activity.f1;
import androidx.activity.j1;
import androidx.activity.j1.a;
import androidx.lifecycle.d0;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: OnBackPressedDispatcher.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001!B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bB\u0015\b\u0017\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\fH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\fH\u0007¢\u0006\u0004\b \u0010\u001fR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010'\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u001f\u0010-\u001a\u00060(R\u00020\u00008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0014\u00101\u001a\u00020.8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b/\u00100¨\u00062"}, d2 = {"Landroidx/activity/j1;", "", "Ljava/lang/Runnable;", "fallbackOnBackPressed", "Landroidx/core/util/e;", "", "onHasEnabledCallbacksChanged", "<init>", "(Ljava/lang/Runnable;Landroidx/core/util/e;)V", "(Ljava/lang/Runnable;)V", "Landroid/window/OnBackInvokedDispatcher;", "invoker", "", "o", "(Landroid/window/OnBackInvokedDispatcher;)V", "Landroidx/activity/f1;", "onBackPressedCallback", "e", "(Landroidx/activity/f1;)V", "Landroidx/lifecycle/o0;", "owner", "f", "(Landroidx/lifecycle/o0;Landroidx/activity/f1;)V", "m", "()Z", "Landroidx/activity/m;", "backEvent", "i", "(Landroidx/activity/m;)V", "h", "n", "()V", "g", "a", "Ljava/lang/Runnable;", "b", "Landroidx/core/util/e;", "c", "Z", "hasEnabledCallbacks", "Landroidx/activity/j1$a;", "d", "Lkotlin/Lazy;", "l", "()Landroidx/activity/j1$a;", "eventInput", "Landroidx/navigationevent/c;", "k", "()Landroidx/navigationevent/c;", "eventDispatcher", "activity"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private final Runnable f1386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final androidx.core.util.e<Boolean> f1387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f1388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Lazy f1389d;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: OnBackPressedDispatcher.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\r\u0010\fJ\r\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0016\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Landroidx/activity/j1$a;", "Landroidx/navigationevent/h;", "<init>", "(Landroidx/activity/j1;)V", "", "hasEnabledHandlers", "", "o", "(Z)V", "Landroidx/navigationevent/b;", "event", "w", "(Landroidx/navigationevent/b;)V", "v", "t", "()V", "u", "Landroidx/navigationevent/c;", "d", "Landroidx/navigationevent/c;", "y", "()Landroidx/navigationevent/c;", "dispatcher", "activity"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOnBackPressedDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnBackPressedDispatcher.kt\nandroidx/activity/OnBackPressedDispatcher$OnBackPressedEventInput\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,345:1\n1#2:346\n*E\n"})
    final class a extends androidx.navigationevent.h {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private final androidx.navigationevent.c f1390d;

        public a() {
            androidx.navigationevent.c cVar = new androidx.navigationevent.c(new androidx.navigationevent.l() { // from class: androidx.activity.i1
                @Override // androidx.navigationevent.l
                public final void a() {
                    j1.a.x(j1Var);
                }
            });
            cVar.d(this);
            this.f1390d = cVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void x(j1 j1Var) {
            Runnable runnable = j1Var.f1386a;
            if (runnable != null) {
                runnable.run();
            }
        }

        @Override // androidx.navigationevent.h
        protected void o(boolean z10) {
            j1.this.f1388c = z10;
            androidx.core.util.e eVar = j1.this.f1387b;
            if (eVar != null) {
                eVar.accept(Boolean.valueOf(z10));
            }
        }

        public final void t() {
            a();
        }

        public final void u() {
            b();
        }

        public final void v(@qd.l androidx.navigationevent.b event) {
            Intrinsics.p(event, "event");
            c(event);
        }

        public final void w(@qd.l androidx.navigationevent.b event) {
            Intrinsics.p(event, "event");
            d(event);
        }

        @qd.l
        public final androidx.navigationevent.c y() {
            return this.f1390d;
        }
    }

    /* JADX INFO: compiled from: OnBackPressedDispatcher.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"androidx/activity/j1$b", "Landroidx/lifecycle/j0;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "Landroidx/lifecycle/o0;", "source", "Landroidx/lifecycle/d0$a;", "event", "", "k", "(Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V", "close", "()V", "activity"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b implements androidx.lifecycle.j0, AutoCloseable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f1.a f1392a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ j1 f1393b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.lifecycle.d0 f1394c;

        b(f1.a aVar, j1 j1Var, androidx.lifecycle.d0 d0Var) {
            this.f1392a = aVar;
            this.f1393b = j1Var;
            this.f1394c = d0Var;
        }

        @Override // java.lang.AutoCloseable
        public void close() {
            this.f1394c.g(this);
        }

        @Override // androidx.lifecycle.j0
        public void k(androidx.lifecycle.o0 source, d0.a event) {
            Intrinsics.p(source, "source");
            Intrinsics.p(event, "event");
            if (androidx.activity.a.f1226b) {
                if (event == d0.a.ON_START) {
                    this.f1392a.G(true);
                } else if (event == d0.a.ON_STOP) {
                    this.f1392a.G(false);
                }
            } else if (event == d0.a.ON_START) {
                androidx.navigationevent.c.c(this.f1393b.k(), this.f1392a, 0, 2, null);
            } else if (event == d0.a.ON_STOP) {
                this.f1392a.x();
            }
            if (event == d0.a.ON_DESTROY) {
                this.f1392a.x();
                this.f1394c.g(this);
            }
        }
    }

    @JvmOverloads
    public j1() {
        this(null, 1, null);
    }

    public static a a(j1 j1Var) {
        return j1Var.new a();
    }

    private static final a j(j1 j1Var) {
        return j1Var.new a();
    }

    private final a l() {
        return (a) this.f1389d.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @androidx.annotation.l0
    public final void e(@qd.l f1 onBackPressedCallback) {
        Intrinsics.p(onBackPressedCallback, "onBackPressedCallback");
        androidx.navigationevent.c.c(k(), onBackPressedCallback.createNavigationEventHandler$activity(new g1(onBackPressedCallback, null, 2, 0 == true ? 1 : 0)), 0, 2, null);
    }

    @androidx.annotation.l0
    public final void f(@qd.l androidx.lifecycle.o0 owner, @qd.l f1 onBackPressedCallback) {
        Intrinsics.p(owner, "owner");
        Intrinsics.p(onBackPressedCallback, "onBackPressedCallback");
        androidx.lifecycle.d0 lifecycle = owner.getLifecycle();
        if (lifecycle.d() == d0.b.DESTROYED) {
            return;
        }
        f1.a aVarCreateNavigationEventHandler$activity = onBackPressedCallback.createNavigationEventHandler$activity(new g1(onBackPressedCallback, owner));
        if (androidx.activity.a.f1226b) {
            aVarCreateNavigationEventHandler$activity.G(false);
            androidx.navigationevent.c.c(k(), aVarCreateNavigationEventHandler$activity, 0, 2, null);
        }
        b bVar = new b(aVarCreateNavigationEventHandler$activity, this, lifecycle);
        lifecycle.c(bVar);
        onBackPressedCallback.addCloseable$activity(bVar);
    }

    @androidx.annotation.l0
    @androidx.annotation.m1
    public final void g() {
        l().t();
    }

    @androidx.annotation.l0
    @androidx.annotation.m1
    public final void h(@qd.l m backEvent) {
        Intrinsics.p(backEvent, "backEvent");
        l().v(backEvent.g());
    }

    @androidx.annotation.l0
    @androidx.annotation.m1
    public final void i(@qd.l m backEvent) {
        Intrinsics.p(backEvent, "backEvent");
        l().w(backEvent.g());
    }

    @qd.l
    public final androidx.navigationevent.c k() {
        return l().y();
    }

    @androidx.annotation.l0
    public final boolean m() {
        return this.f1388c;
    }

    @androidx.annotation.l0
    public final void n() {
        l().u();
    }

    @androidx.annotation.x0(33)
    public final void o(@qd.l OnBackInvokedDispatcher invoker) {
        Intrinsics.p(invoker, "invoker");
        k().e(new androidx.navigationevent.m(invoker), 1);
        k().e(new androidx.navigationevent.p(invoker), 0);
    }

    public j1(@qd.m Runnable runnable, @qd.m androidx.core.util.e<Boolean> eVar) {
        this.f1386a = runnable;
        this.f1387b = eVar;
        this.f1389d = LazyKt.c(new Function0() { // from class: androidx.activity.h1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f1377a.new a();
            }
        });
    }

    @JvmOverloads
    public j1(@qd.m Runnable runnable) {
        this(runnable, null);
    }

    public j1(Runnable runnable, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : runnable, null);
    }
}