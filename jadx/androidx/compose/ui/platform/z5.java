package androidx.compose.ui.platform;

import android.os.Looper;
import android.view.View;
import androidx.compose.ui.i0;
import androidx.compose.ui.platform.z5;
import androidx.lifecycle.d0;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Wrapper.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\bJ\"\u0010\r\u001a\u00020\n2\u0011\u0010\f\u001a\r\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\b\u000bH\u0017¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u001a\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00172\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0006\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0016\u0010&\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010%R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R!\u0010-\u001a\r\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\b\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u00100\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0014\u00101\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u0010/¨\u00062"}, d2 = {"Landroidx/compose/ui/platform/z5;", "Landroidx/compose/runtime/l0;", "Landroidx/lifecycle/j0;", "Landroidx/compose/runtime/e1;", "Landroidx/compose/ui/platform/AndroidComposeView;", "owner", "original", "<init>", "(Landroidx/compose/ui/platform/AndroidComposeView;Landroidx/compose/runtime/l0;)V", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "content", "c", "(Lkotlin/jvm/functions/Function2;)V", "dispose", "()V", "Landroidx/lifecycle/o0;", "source", "Landroidx/lifecycle/d0$a;", "event", "k", "(Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V", "T", "Landroidx/compose/runtime/d1;", "key", "i", "(Landroidx/compose/runtime/d1;)Ljava/lang/Object;", "a", "Landroidx/compose/ui/platform/AndroidComposeView;", "n", "()Landroidx/compose/ui/platform/AndroidComposeView;", "b", "Landroidx/compose/runtime/l0;", "m", "()Landroidx/compose/runtime/l0;", "", "Z", "disposed", "Landroidx/lifecycle/d0;", "d", "Landroidx/lifecycle/d0;", "addedToLifecycle", "e", "Lkotlin/jvm/functions/Function2;", "lastContent", "j", "()Z", "hasInvalidations", "isDisposed", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class z5 implements androidx.compose.runtime.l0, androidx.lifecycle.j0, androidx.compose.runtime.e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final AndroidComposeView f35814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.l0 f35815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f35816c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private androidx.lifecycle.d0 f35817d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> f35818e = k1.f35414a.a();

    /* JADX INFO: compiled from: Wrapper.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/platform/l1;", "composeViewContext", "", "e", "(Landroidx/compose/ui/platform/l1;)V"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function1<l1, Unit> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f35820c;

        /* JADX INFO: renamed from: androidx.compose.ui.platform.z5$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Wrapper.android.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "(Landroidx/compose/runtime/h0;I)V"}, k = 3, mv = {2, 1, 0})
        @SourceDebugExtension({"SMAP\nWrapper.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Wrapper.android.kt\nandroidx/compose/ui/platform/WrappedComposition$setContent$1$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,169:1\n1047#2,6:170\n1047#2,6:176\n*S KotlinDebug\n*F\n+ 1 Wrapper.android.kt\nandroidx/compose/ui/platform/WrappedComposition$setContent$1$2\n*L\n127#1:170,6\n128#1:176,6\n*E\n"})
        static final class C0274a extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ z5 f35821b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ l1 f35822c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f35823d;

            /* JADX INFO: renamed from: androidx.compose.ui.platform.z5$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Wrapper.android.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "androidx.compose.ui.platform.WrappedComposition$setContent$1$2$1$1", f = "Wrapper.android.kt", i = {}, l = {127}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C0275a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f35824a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ z5 f35825b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0275a(z5 z5Var, Continuation<? super C0275a> continuation) {
                    super(2, continuation);
                    this.f35825b = z5Var;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0275a(this.f35825b, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f35824a;
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        AndroidComposeView androidComposeViewN = this.f35825b.n();
                        this.f35824a = 1;
                        if (androidComposeViewN.u1(this) == coroutineSingletons) {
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
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                    return ((C0275a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX INFO: renamed from: androidx.compose.ui.platform.z5$a$a$b */
            /* JADX INFO: compiled from: Wrapper.android.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "androidx.compose.ui.platform.WrappedComposition$setContent$1$2$2$1", f = "Wrapper.android.kt", i = {}, l = {128}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f35826a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ z5 f35827b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(z5 z5Var, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.f35827b = z5Var;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new b(this.f35827b, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f35826a;
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        AndroidComposeView androidComposeViewN = this.f35827b.n();
                        this.f35826a = 1;
                        if (androidComposeViewN.v1(this) == coroutineSingletons) {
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
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                    return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0274a(z5 z5Var, l1 l1Var, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
                super(2);
                this.f35821b = z5Var;
                this.f35822c = l1Var;
                this.f35823d = function2;
            }

            @androidx.compose.runtime.internal.k0(endOffset = 5681, key = -1723985096, startOffset = 5283)
            @androidx.compose.runtime.q
            public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
                if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-1723985096, i10, -1, "androidx.compose.ui.platform.WrappedComposition.setContent.<anonymous>.<anonymous> (Wrapper.android.kt:126)");
                }
                AndroidComposeView androidComposeViewN = this.f35821b.n();
                boolean zT0 = h0Var.t0(this.f35821b);
                z5 z5Var = this.f35821b;
                Object objR0 = h0Var.r0();
                if (zT0 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR0 = new C0275a(z5Var, null);
                    h0Var.h0(objR0);
                }
                androidx.compose.runtime.y1.i(androidComposeViewN, (Function2) objR0, h0Var, 0);
                AndroidComposeView androidComposeViewN2 = this.f35821b.n();
                boolean zT02 = h0Var.t0(this.f35821b);
                z5 z5Var2 = this.f35821b;
                Object objR02 = h0Var.r0();
                if (zT02 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR02 = new b(z5Var2, null);
                    h0Var.h0(objR02);
                }
                androidx.compose.runtime.y1.i(androidComposeViewN2, (Function2) objR02, h0Var, 0);
                this.f35822c.a(this.f35821b.n(), this.f35823d, h0Var, 0);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
                d(h0Var, num.intValue());
                return Unit.f107790a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            super(1);
            this.f35820c = function2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void h(z5 z5Var, androidx.lifecycle.d0 d0Var) {
            if (z5Var.f35816c) {
                return;
            }
            z5Var.f35817d = d0Var;
            d0Var.c(z5Var);
        }

        public final void e(l1 l1Var) {
            if (z5.this.f35816c) {
                return;
            }
            final androidx.lifecycle.d0 lifecycle = l1Var.p().getLifecycle();
            z5.this.f35818e = this.f35820c;
            if (z5.this.f35817d != null) {
                if (lifecycle.d().c(d0.b.CREATED)) {
                    z5.this.m().c(new androidx.compose.runtime.internal.z(-1723985096, true, new C0274a(z5.this, l1Var, this.f35820c)));
                }
            } else if (Intrinsics.g(Looper.myLooper(), l1Var.v().getHandler().getLooper())) {
                z5.this.f35817d = lifecycle;
                lifecycle.c(z5.this);
            } else {
                View viewV = l1Var.v();
                final z5 z5Var = z5.this;
                viewV.post(new Runnable() { // from class: androidx.compose.ui.platform.y5
                    @Override // java.lang.Runnable
                    public final void run() {
                        z5.a.h(z5Var, lifecycle);
                    }
                });
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(l1 l1Var) {
            e(l1Var);
            return Unit.f107790a;
        }
    }

    public z5(@qd.l AndroidComposeView androidComposeView, @qd.l androidx.compose.runtime.l0 l0Var) {
        this.f35814a = androidComposeView;
        this.f35815b = l0Var;
    }

    @Override // androidx.compose.runtime.l0
    @androidx.compose.runtime.r(scheme = "[0[0]]")
    public void c(@qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
        this.f35814a.f3(new a(function2));
    }

    @Override // androidx.compose.runtime.l0
    public void dispose() {
        if (!this.f35816c) {
            this.f35816c = true;
            AndroidComposeView androidComposeView = this.f35814a;
            androidComposeView.getClass();
            androidComposeView.setTag(i0.b.N, null);
            androidx.lifecycle.d0 d0Var = this.f35817d;
            if (d0Var != null) {
                d0Var.g(this);
            }
            this.f35817d = null;
        }
        this.f35815b.dispose();
    }

    @Override // androidx.compose.runtime.e1
    @qd.m
    public <T> T i(@qd.l androidx.compose.runtime.d1<T> d1Var) {
        androidx.compose.runtime.l0 l0Var = this.f35815b;
        androidx.compose.runtime.e1 e1Var = l0Var instanceof androidx.compose.runtime.e1 ? (androidx.compose.runtime.e1) l0Var : null;
        if (e1Var != null) {
            return (T) e1Var.i(d1Var);
        }
        return null;
    }

    @Override // androidx.compose.runtime.l0
    public boolean isDisposed() {
        return this.f35815b.isDisposed();
    }

    @Override // androidx.compose.runtime.l0
    public boolean j() {
        return this.f35815b.j();
    }

    @Override // androidx.lifecycle.j0
    public void k(@qd.l androidx.lifecycle.o0 o0Var, @qd.l d0.a aVar) {
        if (aVar == d0.a.ON_DESTROY) {
            dispose();
        } else {
            if (aVar != d0.a.ON_CREATE || this.f35816c) {
                return;
            }
            c(this.f35818e);
        }
    }

    @qd.l
    public final androidx.compose.runtime.l0 m() {
        return this.f35815b;
    }

    @qd.l
    public final AndroidComposeView n() {
        return this.f35814a;
    }
}