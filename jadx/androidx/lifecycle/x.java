package androidx.lifecycle;

import java.time.Duration;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.w2;
import kotlinx.coroutines.y2;

/* JADX INFO: compiled from: FlowLiveData.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a9\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\t\u0010\n\u001a7\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"T", "Lkotlinx/coroutines/flow/i;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "timeoutInMs", "Landroidx/lifecycle/v0;", "e", "(Lkotlinx/coroutines/flow/i;Lkotlin/coroutines/CoroutineContext;J)Landroidx/lifecycle/v0;", "a", "(Landroidx/lifecycle/v0;)Lkotlinx/coroutines/flow/i;", "Ljava/time/Duration;", "timeout", "c", "(Lkotlinx/coroutines/flow/i;Ljava/time/Duration;Lkotlin/coroutines/CoroutineContext;)Landroidx/lifecycle/v0;", "lifecycle-livedata_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@JvmName(name = "FlowLiveDataConversions")
public final class x {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: FlowLiveData.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlinx/coroutines/channels/j0;", "", "<anonymous>", "(Lkotlinx/coroutines/channels/j0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1", f = "FlowLiveData.kt", i = {0, 1}, l = {105, org.objectweb.asm.w.S1, 108}, m = "invokeSuspend", n = {"observer", "observer"}, s = {"L$0", "L$0"})
    static final class a<T> extends SuspendLambda implements Function2<kotlinx.coroutines.channels.j0<? super T>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f47015a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f47016b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ v0<T> f47017c;

        /* JADX INFO: renamed from: androidx.lifecycle.x$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FlowLiveData.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1$1", f = "FlowLiveData.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C0417a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f47018a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ v0<T> f47019b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ c1<T> f47020c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0417a(v0<T> v0Var, c1<T> c1Var, Continuation<? super C0417a> continuation) {
                super(2, continuation);
                this.f47019b = v0Var;
                this.f47020c = c1Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0417a(this.f47019b, this.f47020c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.f47018a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                this.f47019b.l(this.f47020c);
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((C0417a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: compiled from: FlowLiveData.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1$2", f = "FlowLiveData.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f47021a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ v0<T> f47022b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ c1<T> f47023c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(v0<T> v0Var, c1<T> c1Var, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f47022b = v0Var;
                this.f47023c = c1Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f47022b, this.f47023c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.f47021a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                this.f47022b.p(this.f47023c);
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(v0<T> v0Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f47017c = v0Var;
        }

        public static void j(kotlinx.coroutines.channels.j0 j0Var, Object obj) {
            j0Var.n(obj);
        }

        private static final void n(kotlinx.coroutines.channels.j0 j0Var, Object obj) {
            j0Var.n(obj);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f47017c, continuation);
            aVar.f47016b = obj;
            return aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [androidx.lifecycle.c1] */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v5 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            c1 c1Var;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            ?? r12 = this.f47015a;
            try {
            } catch (Throwable th) {
                CoroutineContext coroutineContextP = kotlinx.coroutines.j1.e().U0().P(y2.f110855b);
                b bVar = new b(this.f47017c, r12, null);
                this.f47016b = th;
                this.f47015a = 3;
                if (kotlinx.coroutines.i.h(coroutineContextP, bVar, this) != coroutineSingletons) {
                    throw th;
                }
            }
            if (r12 == 0) {
                ResultKt.n(obj);
                final kotlinx.coroutines.channels.j0 j0Var = (kotlinx.coroutines.channels.j0) this.f47016b;
                c1 c1Var2 = new c1() { // from class: androidx.lifecycle.w
                    @Override // androidx.lifecycle.c1
                    public final void onChanged(Object obj2) {
                        j0Var.n(obj2);
                    }
                };
                w2 w2VarU0 = kotlinx.coroutines.j1.e().U0();
                C0417a c0417a = new C0417a(this.f47017c, c1Var2, null);
                this.f47016b = c1Var2;
                this.f47015a = 1;
                c1Var = c1Var2;
                if (kotlinx.coroutines.i.h(w2VarU0, c0417a, this) == coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (r12 != 1) {
                if (r12 == 2) {
                    c1 c1Var3 = (c1) this.f47016b;
                    ResultKt.n(obj);
                    r12 = c1Var3;
                    throw new KotlinNothingValueException();
                }
                if (r12 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Throwable th2 = (Throwable) this.f47016b;
                ResultKt.n(obj);
                throw th2;
            }
            c1 c1Var4 = (c1) this.f47016b;
            ResultKt.n(obj);
            c1Var = c1Var4;
            this.f47016b = c1Var;
            this.f47015a = 2;
            r12 = c1Var;
            if (kotlinx.coroutines.c1.a(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.channels.j0<? super T> j0Var, Continuation<? super Unit> continuation) {
            return ((a) create(j0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: FlowLiveData.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Landroidx/lifecycle/x0;", "", "<anonymous>", "(Landroidx/lifecycle/x0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.lifecycle.FlowLiveDataConversions$asLiveData$1", f = "FlowLiveData.kt", i = {}, l = {androidx.media3.container.b.f49507r}, m = "invokeSuspend", n = {}, s = {})
    static final class b<T> extends SuspendLambda implements Function2<x0<T>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f47024a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f47025b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.i<T> f47026c;

        /* JADX INFO: compiled from: FlowLiveData.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ x0<T> f47027a;

            a(x0<T> x0Var) {
                this.f47027a = x0Var;
            }

            @Override // kotlinx.coroutines.flow.j
            public final Object emit(T t10, Continuation<? super Unit> continuation) {
                Object objEmit = this.f47027a.emit(t10, continuation);
                return objEmit == CoroutineSingletons.COROUTINE_SUSPENDED ? objEmit : Unit.f107790a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(kotlinx.coroutines.flow.i<? extends T> iVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f47026c = iVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f47026c, continuation);
            bVar.f47025b = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f47024a;
            if (i10 == 0) {
                ResultKt.n(obj);
                x0 x0Var = (x0) this.f47025b;
                kotlinx.coroutines.flow.i<T> iVar = this.f47026c;
                a aVar = new a(x0Var);
                this.f47024a = 1;
                if (iVar.collect(aVar, this) == coroutineSingletons) {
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
        public final Object invoke(x0<T> x0Var, Continuation<? super Unit> continuation) {
            return ((b) create(x0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    @qd.l
    public static final <T> kotlinx.coroutines.flow.i<T> a(@qd.l v0<T> v0Var) {
        Intrinsics.p(v0Var, "<this>");
        return kotlinx.coroutines.flow.k.W(kotlinx.coroutines.flow.k.r(new a(v0Var, null)));
    }

    @JvmOverloads
    @qd.l
    public static final <T> v0<T> b(@qd.l kotlinx.coroutines.flow.i<? extends T> iVar) {
        Intrinsics.p(iVar, "<this>");
        return g(iVar, null, 0L, 3, null);
    }

    @qd.l
    @androidx.annotation.x0(26)
    public static final <T> v0<T> c(@qd.l kotlinx.coroutines.flow.i<? extends T> iVar, @qd.l Duration timeout, @qd.l CoroutineContext context) {
        Intrinsics.p(iVar, "<this>");
        Intrinsics.p(timeout, "timeout");
        Intrinsics.p(context, "context");
        d.f46721a.getClass();
        return e(iVar, context, timeout.toMillis());
    }

    @JvmOverloads
    @qd.l
    public static final <T> v0<T> d(@qd.l kotlinx.coroutines.flow.i<? extends T> iVar, @qd.l CoroutineContext context) {
        Intrinsics.p(iVar, "<this>");
        Intrinsics.p(context, "context");
        return g(iVar, context, 0L, 2, null);
    }

    @JvmOverloads
    @qd.l
    public static final <T> v0<T> e(@qd.l kotlinx.coroutines.flow.i<? extends T> iVar, @qd.l CoroutineContext context, long j10) {
        Intrinsics.p(iVar, "<this>");
        Intrinsics.p(context, "context");
        v0<T> v0VarD = o.d(context, j10, new b(iVar, null));
        if (iVar instanceof kotlinx.coroutines.flow.x0) {
            if (androidx.arch.core.executor.c.h().c()) {
                v0VarD.r(((kotlinx.coroutines.flow.x0) iVar).getValue());
                return v0VarD;
            }
            v0VarD.o(((kotlinx.coroutines.flow.x0) iVar).getValue());
        }
        return v0VarD;
    }

    public static /* synthetic */ v0 f(kotlinx.coroutines.flow.i iVar, Duration duration, CoroutineContext coroutineContext, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            coroutineContext = EmptyCoroutineContext.f108033a;
        }
        return c(iVar, duration, coroutineContext);
    }

    public static /* synthetic */ v0 g(kotlinx.coroutines.flow.i iVar, CoroutineContext coroutineContext, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.f108033a;
        }
        if ((i10 & 2) != 0) {
            j10 = 5000;
        }
        return e(iVar, coroutineContext, j10);
    }
}