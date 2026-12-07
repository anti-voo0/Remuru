package kotlinx.coroutines.flow.internal;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.m2;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.s0;
import kotlinx.coroutines.t0;

/* JADX INFO: compiled from: Merge.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003Bw\u0012B\u0010\r\u001a>\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0004¢\u0006\u0002\b\f\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00010\u00182\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u001e\u0010\u001c\u001a\u00020\n2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005H\u0094@¢\u0006\u0004\b\u001c\u0010\u001dRP\u0010\r\u001a>\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0004¢\u0006\u0002\b\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lkotlinx/coroutines/flow/internal/i;", "T", "R", "Lkotlinx/coroutines/flow/internal/g;", "Lkotlin/Function3;", "Lkotlinx/coroutines/flow/j;", "Lkotlin/ParameterName;", "name", "value", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "transform", "Lkotlinx/coroutines/flow/i;", "flow", "Lkotlin/coroutines/CoroutineContext;", "context", "", "capacity", "Lkotlinx/coroutines/channels/j;", "onBufferOverflow", "<init>", "(Lkotlin/jvm/functions/Function3;Lkotlinx/coroutines/flow/i;Lkotlin/coroutines/CoroutineContext;ILkotlinx/coroutines/channels/j;)V", "Lkotlinx/coroutines/flow/internal/d;", "i", "(Lkotlin/coroutines/CoroutineContext;ILkotlinx/coroutines/channels/j;)Lkotlinx/coroutines/flow/internal/d;", "collector", "r", "(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "Lkotlin/jvm/functions/Function3;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMerge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Merge.kt\nkotlinx/coroutines/flow/internal/ChannelFlowTransformLatest\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,96:1\n1#2:97\n*E\n"})
public final class i<T, R> extends g<T, R> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final Function3<kotlinx.coroutines.flow.j<? super R>, T, Continuation<? super Unit>, Object> f109855e;

    /* JADX INFO: compiled from: Merge.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3", f = "Merge.kt", i = {}, l = {23}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f109856a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f109857b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ i<T, R> f109858c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.j<R> f109859d;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Merge.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class C1175a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Ref.ObjectRef<m2> f109860a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ r0 f109861b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ i<T, R> f109862c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.flow.j<R> f109863d;

            /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.i$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Merge.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1$2", f = "Merge.kt", i = {}, l = {30}, m = "invokeSuspend", n = {}, s = {})
            static final class C1176a extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f109864a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ i<T, R> f109865b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ kotlinx.coroutines.flow.j<R> f109866c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ T f109867d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C1176a(i<T, R> iVar, kotlinx.coroutines.flow.j<? super R> jVar, T t10, Continuation<? super C1176a> continuation) {
                    super(2, continuation);
                    this.f109865b = iVar;
                    this.f109866c = jVar;
                    this.f109867d = t10;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C1176a(this.f109865b, this.f109866c, this.f109867d, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) throws Throwable {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f109864a;
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        Function3 function3 = ((i) this.f109865b).f109855e;
                        kotlinx.coroutines.flow.j<R> jVar = this.f109866c;
                        T t10 = this.f109867d;
                        this.f109864a = 1;
                        if (function3.r(jVar, t10, this) == coroutineSingletons) {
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
                    return ((C1176a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.i$a$a$b */
            /* JADX INFO: compiled from: Merge.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1", f = "Merge.kt", i = {0, 0}, l = {26}, m = "emit", n = {"this", "value"}, s = {"L$0", "L$1"})
            static final class b extends ContinuationImpl {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                Object f109868a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                Object f109869b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                Object f109870c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                /* synthetic */ Object f109871d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ C1175a<T> f109872e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                int f109873f;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                b(C1175a<? super T> c1175a, Continuation<? super b> continuation) {
                    super(continuation);
                    this.f109872e = c1175a;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f109871d = obj;
                    this.f109873f |= Integer.MIN_VALUE;
                    return this.f109872e.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            C1175a(Ref.ObjectRef<m2> objectRef, r0 r0Var, i<T, R> iVar, kotlinx.coroutines.flow.j<? super R> jVar) {
                this.f109860a = objectRef;
                this.f109861b = r0Var;
                this.f109862c = iVar;
                this.f109863d = jVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(T t10, Continuation<? super Unit> continuation) throws Throwable {
                b bVar;
                C1175a<T> c1175a;
                if (continuation instanceof b) {
                    bVar = (b) continuation;
                    int i10 = bVar.f109873f;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        bVar.f109873f = i10 - Integer.MIN_VALUE;
                    } else {
                        bVar = new b(this, continuation);
                    }
                }
                Object obj = bVar.f109871d;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i11 = bVar.f109873f;
                if (i11 == 0) {
                    ResultKt.n(obj);
                    m2 m2Var = (m2) this.f109860a.f108336a;
                    if (m2Var != null) {
                        m2Var.d(new ChildCancelledException());
                        bVar.f109868a = this;
                        bVar.f109869b = t10;
                        bVar.f109870c = m2Var;
                        bVar.f109873f = 1;
                        if (m2Var.o0(bVar) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                    c1175a = this;
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    t10 = (T) bVar.f109869b;
                    c1175a = (C1175a) bVar.f109868a;
                    ResultKt.n(obj);
                }
                c1175a.f109860a.f108336a = kotlinx.coroutines.k.f(c1175a.f109861b, null, t0.UNDISPATCHED, new C1176a(c1175a.f109862c, c1175a.f109863d, t10, null), 1, null);
                return Unit.f107790a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(i<T, R> iVar, kotlinx.coroutines.flow.j<? super R> jVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f109858c = iVar;
            this.f109859d = jVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f109858c, this.f109859d, continuation);
            aVar.f109857b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f109856a;
            if (i10 == 0) {
                ResultKt.n(obj);
                r0 r0Var = (r0) this.f109857b;
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                i<T, R> iVar = this.f109858c;
                kotlinx.coroutines.flow.i iVar2 = iVar.f109851d;
                C1175a c1175a = new C1175a(objectRef, r0Var, iVar, this.f109859d);
                this.f109856a = 1;
                if (iVar2.collect(c1175a, this) == coroutineSingletons) {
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
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public /* synthetic */ i(Function3 function3, kotlinx.coroutines.flow.i iVar, CoroutineContext coroutineContext, int i10, kotlinx.coroutines.channels.j jVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(function3, iVar, (i11 & 4) != 0 ? EmptyCoroutineContext.f108033a : coroutineContext, (i11 & 8) != 0 ? -2 : i10, (i11 & 16) != 0 ? kotlinx.coroutines.channels.j.SUSPEND : jVar);
    }

    @Override // kotlinx.coroutines.flow.internal.d
    @qd.l
    protected d<R> i(@qd.l CoroutineContext coroutineContext, int i10, @qd.l kotlinx.coroutines.channels.j jVar) {
        return new i(this.f109855e, this.f109851d, coroutineContext, i10, jVar);
    }

    @Override // kotlinx.coroutines.flow.internal.g
    @qd.m
    protected Object r(@qd.l kotlinx.coroutines.flow.j<? super R> jVar, @qd.l Continuation<? super Unit> continuation) {
        Object objG = s0.g(new a(this, jVar, null), continuation);
        return objG == CoroutineSingletons.COROUTINE_SUSPENDED ? objG : Unit.f107790a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public i(@qd.l Function3<? super kotlinx.coroutines.flow.j<? super R>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function3, @qd.l kotlinx.coroutines.flow.i<? extends T> iVar, @qd.l CoroutineContext coroutineContext, int i10, @qd.l kotlinx.coroutines.channels.j jVar) {
        super(iVar, coroutineContext, i10, jVar);
        this.f109855e = function3;
    }
}