package androidx.lifecycle.compose;

import androidx.compose.runtime.d9;
import androidx.compose.runtime.e6;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.t8;
import androidx.lifecycle.d0;
import androidx.lifecycle.j1;
import androidx.lifecycle.o0;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.x0;
import kotlinx.coroutines.r0;

/* JADX INFO: compiled from: FlowExt.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aC\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001aA\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001aK\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000f2\u0006\u0010\u0010\u001a\u00028\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001aI\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000f2\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"T", "Lkotlinx/coroutines/flow/x0;", "Landroidx/lifecycle/o0;", "lifecycleOwner", "Landroidx/lifecycle/d0$b;", "minActiveState", "Lkotlin/coroutines/CoroutineContext;", "context", "Landroidx/compose/runtime/d9;", "d", "(Lkotlinx/coroutines/flow/x0;Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$b;Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;", "Landroidx/lifecycle/d0;", "lifecycle", "c", "(Lkotlinx/coroutines/flow/x0;Landroidx/lifecycle/d0;Landroidx/lifecycle/d0$b;Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;", "Lkotlinx/coroutines/flow/i;", "initialValue", "b", "(Lkotlinx/coroutines/flow/i;Ljava/lang/Object;Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$b;Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;", "a", "(Lkotlinx/coroutines/flow/i;Ljava/lang/Object;Landroidx/lifecycle/d0;Landroidx/lifecycle/d0$b;Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;", "lifecycle-runtime-compose_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFlowExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowExt.kt\nandroidx/lifecycle/compose/FlowExtKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,187:1\n75#2:188\n75#2:189\n1282#3,6:190\n*S KotlinDebug\n*F\n+ 1 FlowExt.kt\nandroidx/lifecycle/compose/FlowExtKt\n*L\n59#1:188\n135#1:189\n176#1:190,6\n*E\n"})
public final class c {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: FlowExt.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Landroidx/compose/runtime/e6;", "", "<anonymous>", "(Landroidx/compose/runtime/e6;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1", f = "FlowExt.kt", i = {}, l = {org.objectweb.asm.w.f117696l3}, m = "invokeSuspend", n = {}, s = {})
    static final class a<T> extends SuspendLambda implements Function2<e6<T>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f46606a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f46607b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.lifecycle.d0 f46608c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ d0.b f46609d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ CoroutineContext f46610e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.i<T> f46611f;

        /* JADX INFO: renamed from: androidx.lifecycle.compose.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FlowExt.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1$1", f = "FlowExt.kt", i = {}, l = {org.objectweb.asm.w.f117706n3, org.objectweb.asm.w.f117716p3}, m = "invokeSuspend", n = {}, s = {})
        static final class C0405a extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f46612a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ CoroutineContext f46613b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.flow.i<T> f46614c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ e6<T> f46615d;

            /* JADX INFO: renamed from: androidx.lifecycle.compose.c$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FlowExt.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            static final class C0406a<T> implements kotlinx.coroutines.flow.j {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ e6<T> f46616a;

                C0406a(e6<T> e6Var) {
                    this.f46616a = e6Var;
                }

                @Override // kotlinx.coroutines.flow.j
                public final Object emit(T t10, Continuation<? super Unit> continuation) {
                    this.f46616a.setValue(t10);
                    return Unit.f107790a;
                }
            }

            /* JADX INFO: renamed from: androidx.lifecycle.compose.c$a$a$b */
            /* JADX INFO: compiled from: FlowExt.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1$1$2", f = "FlowExt.kt", i = {}, l = {org.objectweb.asm.w.f117721q3}, m = "invokeSuspend", n = {}, s = {})
            static final class b extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f46617a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ kotlinx.coroutines.flow.i<T> f46618b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ e6<T> f46619c;

                /* JADX INFO: renamed from: androidx.lifecycle.compose.c$a$a$b$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: FlowExt.kt */
                @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                static final class C0407a<T> implements kotlinx.coroutines.flow.j {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    final /* synthetic */ e6<T> f46620a;

                    C0407a(e6<T> e6Var) {
                        this.f46620a = e6Var;
                    }

                    @Override // kotlinx.coroutines.flow.j
                    public final Object emit(T t10, Continuation<? super Unit> continuation) {
                        this.f46620a.setValue(t10);
                        return Unit.f107790a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                b(kotlinx.coroutines.flow.i<? extends T> iVar, e6<T> e6Var, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.f46618b = iVar;
                    this.f46619c = e6Var;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new b(this.f46618b, this.f46619c, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f46617a;
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        kotlinx.coroutines.flow.i<T> iVar = this.f46618b;
                        C0407a c0407a = new C0407a(this.f46619c);
                        this.f46617a = 1;
                        if (iVar.collect(c0407a, this) == coroutineSingletons) {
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
                public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
                    return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0405a(CoroutineContext coroutineContext, kotlinx.coroutines.flow.i<? extends T> iVar, e6<T> e6Var, Continuation<? super C0405a> continuation) {
                super(2, continuation);
                this.f46613b = coroutineContext;
                this.f46614c = iVar;
                this.f46615d = e6Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0405a(this.f46613b, this.f46614c, this.f46615d, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:13:0x0035, code lost:
            
                if (r7.collect(r1, r6) == r0) goto L17;
             */
            /* JADX WARN: Code restructure failed: missing block: B:16:0x004a, code lost:
            
                if (kotlinx.coroutines.i.h(r7, r1, r6) == r0) goto L17;
             */
            /* JADX WARN: Code restructure failed: missing block: B:17:0x004c, code lost:
            
                return r0;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f46612a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    if (Intrinsics.g(this.f46613b, EmptyCoroutineContext.f108033a)) {
                        kotlinx.coroutines.flow.i<T> iVar = this.f46614c;
                        C0406a c0406a = new C0406a(this.f46615d);
                        this.f46612a = 1;
                    } else {
                        CoroutineContext coroutineContext = this.f46613b;
                        b bVar = new b(this.f46614c, this.f46615d, null);
                        this.f46612a = 2;
                    }
                } else {
                    if (i10 != 1 && i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                }
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
                return ((C0405a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(androidx.lifecycle.d0 d0Var, d0.b bVar, CoroutineContext coroutineContext, kotlinx.coroutines.flow.i<? extends T> iVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f46608c = d0Var;
            this.f46609d = bVar;
            this.f46610e = coroutineContext;
            this.f46611f = iVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f46608c, this.f46609d, this.f46610e, this.f46611f, continuation);
            aVar.f46607b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f46606a;
            if (i10 == 0) {
                ResultKt.n(obj);
                e6 e6Var = (e6) this.f46607b;
                androidx.lifecycle.d0 d0Var = this.f46608c;
                d0.b bVar = this.f46609d;
                C0405a c0405a = new C0405a(this.f46610e, this.f46611f, e6Var, null);
                this.f46606a = 1;
                if (j1.a(d0Var, bVar, c0405a, this) == coroutineSingletons) {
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
        public final Object invoke(e6<T> e6Var, Continuation<? super Unit> continuation) {
            return ((a) create(e6Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    @qd.l
    @androidx.compose.runtime.q
    public static final <T> d9<T> a(@qd.l kotlinx.coroutines.flow.i<? extends T> iVar, T t10, @qd.l androidx.lifecycle.d0 d0Var, @qd.m d0.b bVar, @qd.m CoroutineContext coroutineContext, @qd.m h0 h0Var, int i10, int i11) {
        if ((i11 & 4) != 0) {
            bVar = d0.b.STARTED;
        }
        d0.b bVar2 = bVar;
        if ((i11 & 8) != 0) {
            coroutineContext = EmptyCoroutineContext.f108033a;
        }
        CoroutineContext coroutineContext2 = coroutineContext;
        if (j0.G()) {
            j0.Q(1977777920, i10, -1, "androidx.lifecycle.compose.collectAsStateWithLifecycle (FlowExt.kt:174)");
        }
        Object[] objArr = {iVar, d0Var, bVar2, coroutineContext2};
        boolean zT0 = h0Var.t0(d0Var) | ((((i10 & 7168) ^ 3072) > 2048 && h0Var.T(bVar2.ordinal())) || (i10 & 3072) == 2048) | h0Var.t0(coroutineContext2) | h0Var.t0(iVar);
        Object objR0 = h0Var.r0();
        if (zT0 || objR0 == h0.f30440a.a()) {
            a aVar = new a(d0Var, bVar2, coroutineContext2, iVar, null);
            h0Var.h0(aVar);
            objR0 = aVar;
        }
        d9<T> d9VarU = t8.u(t10, objArr, (Function2) objR0, h0Var, (i10 >> 3) & 14);
        if (j0.G()) {
            j0.P();
        }
        return d9VarU;
    }

    @qd.l
    @androidx.compose.runtime.q
    public static final <T> d9<T> b(@qd.l kotlinx.coroutines.flow.i<? extends T> iVar, T t10, @qd.m o0 o0Var, @qd.m d0.b bVar, @qd.m CoroutineContext coroutineContext, @qd.m h0 h0Var, int i10, int i11) {
        if ((i11 & 2) != 0) {
            o0Var = (o0) h0Var.f0(d0.c());
        }
        if ((i11 & 4) != 0) {
            bVar = d0.b.STARTED;
        }
        d0.b bVar2 = bVar;
        if ((i11 & 8) != 0) {
            coroutineContext = EmptyCoroutineContext.f108033a;
        }
        CoroutineContext coroutineContext2 = coroutineContext;
        if (j0.G()) {
            j0.Q(-1485997211, i10, -1, "androidx.lifecycle.compose.collectAsStateWithLifecycle (FlowExt.kt:138)");
        }
        d9<T> d9VarA = a(iVar, t10, o0Var.getLifecycle(), bVar2, coroutineContext2, h0Var, (i10 & 14) | (((i10 >> 3) & 8) << 3) | (i10 & org.objectweb.asm.w.Y1) | (i10 & 7168) | (57344 & i10), 0);
        if (j0.G()) {
            j0.P();
        }
        return d9VarA;
    }

    @qd.l
    @androidx.compose.runtime.q
    public static final <T> d9<T> c(@qd.l x0<? extends T> x0Var, @qd.l androidx.lifecycle.d0 d0Var, @qd.m d0.b bVar, @qd.m CoroutineContext coroutineContext, @qd.m h0 h0Var, int i10, int i11) {
        if ((i11 & 2) != 0) {
            bVar = d0.b.STARTED;
        }
        d0.b bVar2 = bVar;
        if ((i11 & 4) != 0) {
            coroutineContext = EmptyCoroutineContext.f108033a;
        }
        CoroutineContext coroutineContext2 = coroutineContext;
        if (j0.G()) {
            j0.Q(-1858162195, i10, -1, "androidx.lifecycle.compose.collectAsStateWithLifecycle (FlowExt.kt:99)");
        }
        int i12 = i10 << 3;
        d9<T> d9VarA = a(x0Var, x0Var.getValue(), d0Var, bVar2, coroutineContext2, h0Var, (i10 & 14) | (i12 & 896) | (i12 & 7168) | (i12 & 57344), 0);
        if (j0.G()) {
            j0.P();
        }
        return d9VarA;
    }

    @qd.l
    @androidx.compose.runtime.q
    public static final <T> d9<T> d(@qd.l x0<? extends T> x0Var, @qd.m o0 o0Var, @qd.m d0.b bVar, @qd.m CoroutineContext coroutineContext, @qd.m h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            o0Var = (o0) h0Var.f0(d0.c());
        }
        if ((i11 & 2) != 0) {
            bVar = d0.b.STARTED;
        }
        d0.b bVar2 = bVar;
        if ((i11 & 4) != 0) {
            coroutineContext = EmptyCoroutineContext.f108033a;
        }
        CoroutineContext coroutineContext2 = coroutineContext;
        if (j0.G()) {
            j0.Q(743249048, i10, -1, "androidx.lifecycle.compose.collectAsStateWithLifecycle (FlowExt.kt:62)");
        }
        int i12 = i10 << 3;
        d9<T> d9VarA = a(x0Var, x0Var.getValue(), o0Var.getLifecycle(), bVar2, coroutineContext2, h0Var, (i10 & 14) | (i12 & 7168) | (i12 & 57344), 0);
        if (j0.G()) {
            j0.P();
        }
        return d9VarA;
    }
}