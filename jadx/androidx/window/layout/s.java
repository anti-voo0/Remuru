package androidx.window.layout;

import android.app.Activity;
import android.content.Context;
import androidx.window.layout.s;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.h0;
import kotlinx.coroutines.channels.j0;
import kotlinx.coroutines.j1;

/* JADX INFO: compiled from: WindowInfoTrackerImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u001d¨\u0006\u001f"}, d2 = {"Landroidx/window/layout/s;", "Landroidx/window/layout/o;", "Landroidx/window/layout/z;", "windowMetricsCalculator", "Lh4/a;", "windowBackend", "Landroidx/window/h;", "windowSdkExtensions", "<init>", "(Landroidx/window/layout/z;Lh4/a;Landroidx/window/h;)V", "Landroid/content/Context;", "context", "Lkotlinx/coroutines/flow/i;", "Landroidx/window/layout/v;", "g", "(Landroid/content/Context;)Lkotlinx/coroutines/flow/i;", "Landroid/app/Activity;", "activity", "f", "(Landroid/app/Activity;)Lkotlinx/coroutines/flow/i;", "b", "(Landroid/content/Context;)Landroidx/window/layout/v;", "Landroidx/window/layout/z;", "c", "Lh4/a;", "d", "Landroidx/window/h;", "", "Landroidx/window/layout/m;", "()Ljava/util/List;", "supportedPostures", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class s implements o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final z f64823b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final h4.a f64824c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.window.h f64825d;

    /* JADX INFO: compiled from: WindowInfoTrackerImpl.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/channels/j0;", "Landroidx/window/layout/v;", "", "<anonymous>", "(Lkotlinx/coroutines/channels/j0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1", f = "WindowInfoTrackerImpl.kt", i = {}, l = {52}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<j0<? super v>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f64826a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f64827b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Context f64829d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f64829d = context;
        }

        public static void l(j0 j0Var, v vVar) {
            j0Var.n(vVar);
        }

        private static final void q(j0 j0Var, v vVar) {
            j0Var.n(vVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit z(s sVar, androidx.core.util.e eVar) {
            sVar.f64824c.e(eVar);
            return Unit.f107790a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = s.this.new a(this.f64829d, continuation);
            aVar.f64827b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f64826a;
            if (i10 == 0) {
                ResultKt.n(obj);
                final j0 j0Var = (j0) this.f64827b;
                final androidx.core.util.e<v> eVar = new androidx.core.util.e() { // from class: androidx.window.layout.q
                    @Override // androidx.core.util.e
                    public final void accept(Object obj2) {
                        j0Var.n((v) obj2);
                    }
                };
                s.this.f64824c.f(this.f64829d, new androidx.media3.exoplayer.dash.offline.b(), eVar);
                final s sVar = s.this;
                Function0 function0 = new Function0() { // from class: androidx.window.layout.r
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return s.a.z(sVar, eVar);
                    }
                };
                this.f64826a = 1;
                if (h0.b(j0Var, function0, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public final Object invoke(j0<? super v> j0Var, Continuation<? super Unit> continuation) {
            return ((a) create(j0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: WindowInfoTrackerImpl.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/channels/j0;", "Landroidx/window/layout/v;", "", "<anonymous>", "(Lkotlinx/coroutines/channels/j0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$2", f = "WindowInfoTrackerImpl.kt", i = {}, l = {62}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<j0<? super v>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f64830a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f64831b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Activity f64833d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Activity activity, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f64833d = activity;
        }

        public static void l(j0 j0Var, v vVar) {
            j0Var.n(vVar);
        }

        private static final void q(j0 j0Var, v vVar) {
            j0Var.n(vVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit z(s sVar, androidx.core.util.e eVar) {
            sVar.f64824c.e(eVar);
            return Unit.f107790a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = s.this.new b(this.f64833d, continuation);
            bVar.f64831b = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f64830a;
            if (i10 == 0) {
                ResultKt.n(obj);
                final j0 j0Var = (j0) this.f64831b;
                final androidx.core.util.e<v> eVar = new androidx.core.util.e() { // from class: androidx.window.layout.t
                    @Override // androidx.core.util.e
                    public final void accept(Object obj2) {
                        j0Var.n((v) obj2);
                    }
                };
                s.this.f64824c.f(this.f64833d, new androidx.media3.exoplayer.dash.offline.b(), eVar);
                final s sVar = s.this;
                Function0 function0 = new Function0() { // from class: androidx.window.layout.u
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return s.b.z(sVar, eVar);
                    }
                };
                this.f64830a = 1;
                if (h0.b(j0Var, function0, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public final Object invoke(j0<? super v> j0Var, Continuation<? super Unit> continuation) {
            return ((b) create(j0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public s(@qd.l z windowMetricsCalculator, @qd.l h4.a windowBackend, @qd.l androidx.window.h windowSdkExtensions) {
        Intrinsics.p(windowMetricsCalculator, "windowMetricsCalculator");
        Intrinsics.p(windowBackend, "windowBackend");
        Intrinsics.p(windowSdkExtensions, "windowSdkExtensions");
        this.f64823b = windowMetricsCalculator;
        this.f64824c = windowBackend;
        this.f64825d = windowSdkExtensions;
    }

    @Override // androidx.window.layout.o
    @qd.l
    public v b(@qd.l Context context) {
        Intrinsics.p(context, "context");
        this.f64825d.e(9);
        return this.f64824c.b(context);
    }

    @Override // androidx.window.layout.o
    @qd.l
    public List<m> c() {
        this.f64825d.e(6);
        return this.f64824c.c();
    }

    @Override // androidx.window.layout.o
    @qd.l
    public kotlinx.coroutines.flow.i<v> f(@qd.l Activity activity) {
        Intrinsics.p(activity, "activity");
        return kotlinx.coroutines.flow.k.N0(kotlinx.coroutines.flow.k.r(new b(activity, null)), j1.e());
    }

    @Override // androidx.window.layout.o
    @qd.l
    public kotlinx.coroutines.flow.i<v> g(@qd.l Context context) {
        Intrinsics.p(context, "context");
        return kotlinx.coroutines.flow.k.N0(kotlinx.coroutines.flow.k.r(new a(context, null)), j1.e());
    }
}