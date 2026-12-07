package androidx.lifecycle;

import androidx.lifecycle.d0;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.m0;

/* JADX INFO: compiled from: FlowExt.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a5\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"T", "Lkotlinx/coroutines/flow/i;", "Landroidx/lifecycle/d0;", "lifecycle", "Landroidx/lifecycle/d0$b;", "minActiveState", "a", "(Lkotlinx/coroutines/flow/i;Landroidx/lifecycle/d0;Landroidx/lifecycle/d0$b;)Lkotlinx/coroutines/flow/i;", "lifecycle-runtime_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class v {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: FlowExt.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlinx/coroutines/channels/j0;", "", "<anonymous>", "(Lkotlinx/coroutines/channels/j0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.lifecycle.FlowExtKt$flowWithLifecycle$1", f = "FlowExt.kt", i = {0}, l = {90}, m = "invokeSuspend", n = {"$this$callbackFlow"}, s = {"L$0"})
    static final class a<T> extends SuspendLambda implements Function2<kotlinx.coroutines.channels.j0<? super T>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f46960a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f46961b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ d0 f46962c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ d0.b f46963d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.i<T> f46964e;

        /* JADX INFO: renamed from: androidx.lifecycle.v$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FlowExt.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.lifecycle.FlowExtKt$flowWithLifecycle$1$1", f = "FlowExt.kt", i = {}, l = {90}, m = "invokeSuspend", n = {}, s = {})
        static final class C0415a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f46965a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.flow.i<T> f46966b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.channels.j0<T> f46967c;

            /* JADX INFO: renamed from: androidx.lifecycle.v$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FlowExt.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            static final class C0416a<T> implements kotlinx.coroutines.flow.j {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ kotlinx.coroutines.channels.j0<T> f46968a;

                /* JADX WARN: Multi-variable type inference failed */
                C0416a(kotlinx.coroutines.channels.j0<? super T> j0Var) {
                    this.f46968a = j0Var;
                }

                @Override // kotlinx.coroutines.flow.j
                public final Object emit(T t10, Continuation<? super Unit> continuation) {
                    Object objR0 = this.f46968a.r0(t10, continuation);
                    return objR0 == CoroutineSingletons.COROUTINE_SUSPENDED ? objR0 : Unit.f107790a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0415a(kotlinx.coroutines.flow.i<? extends T> iVar, kotlinx.coroutines.channels.j0<? super T> j0Var, Continuation<? super C0415a> continuation) {
                super(2, continuation);
                this.f46966b = iVar;
                this.f46967c = j0Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0415a(this.f46966b, this.f46967c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f46965a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    kotlinx.coroutines.flow.i<T> iVar = this.f46966b;
                    C0416a c0416a = new C0416a(this.f46967c);
                    this.f46965a = 1;
                    if (iVar.collect(c0416a, this) == coroutineSingletons) {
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
                return ((C0415a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(d0 d0Var, d0.b bVar, kotlinx.coroutines.flow.i<? extends T> iVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f46962c = d0Var;
            this.f46963d = bVar;
            this.f46964e = iVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f46962c, this.f46963d, this.f46964e, continuation);
            aVar.f46961b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.channels.j0 j0Var;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f46960a;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.channels.j0 j0Var2 = (kotlinx.coroutines.channels.j0) this.f46961b;
                d0 d0Var = this.f46962c;
                d0.b bVar = this.f46963d;
                C0415a c0415a = new C0415a(this.f46964e, j0Var2, null);
                this.f46961b = j0Var2;
                this.f46960a = 1;
                if (j1.a(d0Var, bVar, c0415a, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                j0Var = j0Var2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j0Var = (kotlinx.coroutines.channels.j0) this.f46961b;
                ResultKt.n(obj);
            }
            m0.a.a(j0Var, null, 1, null);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.channels.j0<? super T> j0Var, Continuation<? super Unit> continuation) {
            return ((a) create(j0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    @qd.l
    public static final <T> kotlinx.coroutines.flow.i<T> a(@qd.l kotlinx.coroutines.flow.i<? extends T> iVar, @qd.l d0 lifecycle, @qd.l d0.b minActiveState) {
        Intrinsics.p(iVar, "<this>");
        Intrinsics.p(lifecycle, "lifecycle");
        Intrinsics.p(minActiveState, "minActiveState");
        return kotlinx.coroutines.flow.k.r(new a(lifecycle, minActiveState, iVar, null));
    }

    public static /* synthetic */ kotlinx.coroutines.flow.i b(kotlinx.coroutines.flow.i iVar, d0 d0Var, d0.b bVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            bVar = d0.b.STARTED;
        }
        return a(iVar, d0Var, bVar);
    }
}