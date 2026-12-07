package androidx.lifecycle;

import androidx.lifecycle.d0;
import androidx.lifecycle.m0;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.m0;
import kotlinx.coroutines.m3;

/* JADX INFO: compiled from: Lifecycle.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u001b\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Landroidx/lifecycle/d0;", "Landroidx/lifecycle/g0;", "a", "(Landroidx/lifecycle/d0;)Landroidx/lifecycle/g0;", "coroutineScope", "Lkotlinx/coroutines/flow/i;", "Landroidx/lifecycle/d0$a;", "b", "(Landroidx/lifecycle/d0;)Lkotlinx/coroutines/flow/i;", "eventFlow", "lifecycle-common"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class m0 {

    /* JADX INFO: compiled from: Lifecycle.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/channels/j0;", "Landroidx/lifecycle/d0$a;", "", "<anonymous>", "(Lkotlinx/coroutines/channels/j0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.lifecycle.LifecycleKt$eventFlow$1", f = "Lifecycle.kt", i = {}, l = {373}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.channels.j0<? super d0.a>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f46873a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f46874b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ d0 f46875c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(d0 d0Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f46875c = d0Var;
        }

        public static Unit j(d0 d0Var, j0 j0Var) {
            d0Var.g(j0Var);
            return Unit.f107790a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void q(kotlinx.coroutines.channels.j0 j0Var, o0 o0Var, d0.a aVar) {
            j0Var.n(aVar);
            if (aVar == d0.a.ON_DESTROY) {
                m0.a.a(j0Var, null, 1, null);
            }
        }

        private static final Unit z(d0 d0Var, j0 j0Var) {
            d0Var.g(j0Var);
            return Unit.f107790a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f46875c, continuation);
            aVar.f46874b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f46873a;
            if (i10 == 0) {
                ResultKt.n(obj);
                final kotlinx.coroutines.channels.j0 j0Var = (kotlinx.coroutines.channels.j0) this.f46874b;
                final j0 j0Var2 = new j0() { // from class: androidx.lifecycle.k0
                    @Override // androidx.lifecycle.j0
                    public final void k(o0 o0Var, d0.a aVar) {
                        m0.a.q(j0Var, o0Var, aVar);
                    }
                };
                this.f46875c.c(j0Var2);
                final d0 d0Var = this.f46875c;
                Function0 function0 = new Function0() { // from class: androidx.lifecycle.l0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        d0Var.g(j0Var2);
                        return Unit.f107790a;
                    }
                };
                this.f46873a = 1;
                if (kotlinx.coroutines.channels.h0.b(j0Var, function0, this) == coroutineSingletons) {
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
        public final Object invoke(kotlinx.coroutines.channels.j0<? super d0.a> j0Var, Continuation<? super Unit> continuation) {
            return ((a) create(j0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    @qd.l
    public static final g0 a(@qd.l d0 d0Var) {
        h0 h0Var;
        Intrinsics.p(d0Var, "<this>");
        do {
            h0 h0Var2 = (h0) d0Var.f().b();
            if (h0Var2 != null) {
                return h0Var2;
            }
            h0Var = new h0(d0Var, CoroutineContext.Element.DefaultImpls.d((kotlinx.coroutines.s2) m3.c(null, 1, null), kotlinx.coroutines.j1.e().U0()));
        } while (!d0Var.f().a(null, h0Var));
        h0Var.f();
        return h0Var;
    }

    @qd.l
    public static final kotlinx.coroutines.flow.i<d0.a> b(@qd.l d0 d0Var) {
        Intrinsics.p(d0Var, "<this>");
        return kotlinx.coroutines.flow.k.N0(kotlinx.coroutines.flow.k.r(new a(d0Var, null)), kotlinx.coroutines.j1.e().U0());
    }
}