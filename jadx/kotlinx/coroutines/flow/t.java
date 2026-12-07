package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.OverloadResolutionByLambdaReturnType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.c2;
import kotlinx.coroutines.channels.t;
import kotlinx.coroutines.flow.internal.ChildCancelledException;
import kotlinx.coroutines.flow.internal.n;
import org.apache.http.HttpStatus;

/* JADX INFO: compiled from: Delay.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u001a-\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a9\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00020\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a-\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\u0005\u001a9\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\u0006H\u0007¢\u0006\u0004\b\f\u0010\b\u001a9\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\b\u001a-\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u000f\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0010\u0010\u0005\u001a!\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a-\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0017\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0018\u0010\u0005\u001a-\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0019\u0010\u0005\u001a-\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\u0005¨\u0006\u001b"}, d2 = {"T", "Lkotlinx/coroutines/flow/i;", "", "timeoutMillis", "c", "(Lkotlinx/coroutines/flow/i;J)Lkotlinx/coroutines/flow/i;", "Lkotlin/Function1;", "d", "(Lkotlinx/coroutines/flow/i;Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/flow/i;", "Lkotlin/time/Duration;", "timeout", "g", "h", "timeoutMillisSelector", "i", "periodMillis", "k", "Lkotlinx/coroutines/r0;", "delayMillis", "Lkotlinx/coroutines/channels/l0;", "", "j", "(Lkotlinx/coroutines/r0;J)Lkotlinx/coroutines/channels/l0;", "period", "l", "m", "n", "kotlinx-coroutines-core"}, k = 5, mv = {2, 0, 0}, xi = 48, xs = "kotlinx/coroutines/flow/FlowKt")
@SourceDebugExtension({"SMAP\nDelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,407:1\n1#2:408\n*E\n"})
final /* synthetic */ class t {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Delay.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lkotlinx/coroutines/r0;", "Lkotlinx/coroutines/flow/j;", "downstream", "", "<anonymous>", "(Lkotlinx/coroutines/r0;Lkotlinx/coroutines/flow/j;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1", f = "Delay.kt", i = {0, 0, 0, 0, 1, 1, 1}, l = {215, HttpStatus.SC_UNSUPPORTED_MEDIA_TYPE}, m = "invokeSuspend", n = {"downstream", "values", "lastValue", "timeoutMillis", "downstream", "values", "lastValue"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2"})
    @SourceDebugExtension({"SMAP\nDelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$debounceInternal$1\n+ 2 Symbol.kt\nkotlinx/coroutines/internal/Symbol\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Select.kt\nkotlinx/coroutines/selects/SelectKt\n*L\n1#1,407:1\n14#2:408\n14#2:410\n1#3:409\n54#4,5:411\n*S KotlinDebug\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$debounceInternal$1\n*L\n212#1:408\n215#1:410\n222#1:411,5\n*E\n"})
    static final class a<T> extends SuspendLambda implements Function3<kotlinx.coroutines.r0, j<? super T>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f110110a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f110111b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f110112c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private /* synthetic */ Object f110113d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f110114e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function1<T, Long> f110115f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ i<T> f110116g;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.t$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Delay.kt */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$3$1", f = "Delay.kt", i = {}, l = {226}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nDelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$debounceInternal$1$3$1\n+ 2 Symbol.kt\nkotlinx/coroutines/internal/Symbol\n*L\n1#1,407:1\n14#2:408\n*S KotlinDebug\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$debounceInternal$1$3$1\n*L\n226#1:408\n*E\n"})
        static final class C1188a extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f110117a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ j<T> f110118b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Ref.ObjectRef<Object> f110119c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C1188a(j<? super T> jVar, Ref.ObjectRef<Object> objectRef, Continuation<? super C1188a> continuation) {
                super(1, continuation);
                this.f110118b = jVar;
                this.f110119c = objectRef;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new C1188a(this.f110118b, this.f110119c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f110117a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    j<T> jVar = this.f110118b;
                    kotlinx.coroutines.internal.x0 x0Var = kotlinx.coroutines.flow.internal.s.f109950a;
                    Object obj2 = this.f110119c.f108336a;
                    if (obj2 == x0Var) {
                        obj2 = null;
                    }
                    this.f110117a = 1;
                    if (jVar.emit(obj2, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                }
                this.f110119c.f108336a = null;
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(Continuation<? super Unit> continuation) {
                return ((C1188a) create(continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: compiled from: Delay.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/channels/t;", "", "value", "", "<anonymous>", "(Lkotlinx/coroutines/channels/t;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$3$2", f = "Delay.kt", i = {0}, l = {236}, m = "invokeSuspend", n = {"$this$onFailure_u2dWpGqRn0$iv"}, s = {"L$0"})
        @SourceDebugExtension({"SMAP\nDelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$debounceInternal$1$3$2\n+ 2 Channel.kt\nkotlinx/coroutines/channels/ChannelKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Symbol.kt\nkotlinx/coroutines/internal/Symbol\n*L\n1#1,407:1\n529#2,2:408\n544#2:410\n545#2:413\n1#3:411\n14#4:412\n*S KotlinDebug\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$debounceInternal$1$3$2\n*L\n232#1:408,2\n233#1:410\n233#1:413\n236#1:412\n*E\n"})
        static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.channels.t<? extends Object>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f110120a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f110121b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            /* synthetic */ Object f110122c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Ref.ObjectRef<Object> f110123d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ j<T> f110124e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            b(Ref.ObjectRef<Object> objectRef, j<? super T> jVar, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f110123d = objectRef;
                this.f110124e = jVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                b bVar = new b(this.f110123d, this.f110124e, continuation);
                bVar.f110122c = obj;
                return bVar;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.channels.t<? extends Object> tVar, Continuation<? super Unit> continuation) {
                return j(tVar.o(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Ref.ObjectRef<Object> objectRef;
                Ref.ObjectRef<Object> objectRef2;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f110121b;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    Object objO = ((kotlinx.coroutines.channels.t) this.f110122c).o();
                    objectRef = this.f110123d;
                    boolean z10 = objO instanceof t.c;
                    if (!z10) {
                        objectRef.f108336a = objO;
                    }
                    j<T> jVar = this.f110124e;
                    if (z10) {
                        Throwable thF = kotlinx.coroutines.channels.t.f(objO);
                        if (thF != null) {
                            throw thF;
                        }
                        Object obj2 = objectRef.f108336a;
                        if (obj2 != null) {
                            if (obj2 == kotlinx.coroutines.flow.internal.s.f109950a) {
                                obj2 = null;
                            }
                            this.f110122c = objO;
                            this.f110120a = objectRef;
                            this.f110121b = 1;
                            if (jVar.emit(obj2, this) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            objectRef2 = objectRef;
                        }
                        objectRef.f108336a = kotlinx.coroutines.flow.internal.s.f109952c;
                    }
                    return Unit.f107790a;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                objectRef2 = (Ref.ObjectRef) this.f110120a;
                ResultKt.n(obj);
                objectRef = objectRef2;
                objectRef.f108336a = kotlinx.coroutines.flow.internal.s.f109952c;
                return Unit.f107790a;
            }

            public final Object j(Object obj, Continuation<? super Unit> continuation) {
                return ((b) create(kotlinx.coroutines.channels.t.b(obj), continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: compiled from: Delay.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/channels/j0;", "", "", "<anonymous>", "(Lkotlinx/coroutines/channels/j0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$values$1", f = "Delay.kt", i = {}, l = {204}, m = "invokeSuspend", n = {}, s = {})
        static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.channels.j0<? super Object>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f110125a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f110126b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ i<T> f110127c;

            /* JADX INFO: renamed from: kotlinx.coroutines.flow.t$a$c$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Delay.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            static final class C1189a<T> implements j {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ kotlinx.coroutines.channels.j0<Object> f110128a;

                /* JADX INFO: renamed from: kotlinx.coroutines.flow.t$a$c$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Delay.kt */
                @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$values$1$1", f = "Delay.kt", i = {}, l = {204}, m = "emit", n = {}, s = {})
                static final class C1190a extends ContinuationImpl {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    /* synthetic */ Object f110129a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    final /* synthetic */ C1189a<T> f110130b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    int f110131c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    C1190a(C1189a<? super T> c1189a, Continuation<? super C1190a> continuation) {
                        super(continuation);
                        this.f110130b = c1189a;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.f110129a = obj;
                        this.f110131c |= Integer.MIN_VALUE;
                        return this.f110130b.emit(null, this);
                    }
                }

                C1189a(kotlinx.coroutines.channels.j0<Object> j0Var) {
                    this.f110128a = j0Var;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(T t10, Continuation<? super Unit> continuation) throws Throwable {
                    C1190a c1190a;
                    if (continuation instanceof C1190a) {
                        c1190a = (C1190a) continuation;
                        int i10 = c1190a.f110131c;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c1190a.f110131c = i10 - Integer.MIN_VALUE;
                        } else {
                            c1190a = new C1190a(this, continuation);
                        }
                    }
                    Object obj = c1190a.f110129a;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i11 = c1190a.f110131c;
                    if (i11 == 0) {
                        ResultKt.n(obj);
                        kotlinx.coroutines.channels.j0<Object> j0Var = this.f110128a;
                        if (t10 == null) {
                            t10 = (T) kotlinx.coroutines.flow.internal.s.f109950a;
                        }
                        c1190a.f110131c = 1;
                        if (j0Var.r0(t10, c1190a) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.n(obj);
                    }
                    return Unit.f107790a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            c(i<? extends T> iVar, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f110127c = iVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                c cVar = new c(this.f110127c, continuation);
                cVar.f110126b = obj;
                return cVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f110125a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    kotlinx.coroutines.channels.j0 j0Var = (kotlinx.coroutines.channels.j0) this.f110126b;
                    i<T> iVar = this.f110127c;
                    C1189a c1189a = new C1189a(j0Var);
                    this.f110125a = 1;
                    if (iVar.collect(c1189a, this) == coroutineSingletons) {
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
            public final Object invoke(kotlinx.coroutines.channels.j0<Object> j0Var, Continuation<? super Unit> continuation) {
                return ((c) create(j0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super T, Long> function1, i<? extends T> iVar, Continuation<? super a> continuation) {
            super(3, continuation);
            this.f110115f = function1;
            this.f110116g = iVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x009b, code lost:
        
            if (r7.emit(r15, r14) == r0) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x00de, code lost:
        
            if (r7.w(r14) != r0) goto L7;
         */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0064  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00a0 A[PHI: r1 r5 r6 r7
          0x00a0: PHI (r1v3 kotlin.jvm.internal.Ref$LongRef) = (r1v5 kotlin.jvm.internal.Ref$LongRef), (r1v7 kotlin.jvm.internal.Ref$LongRef), (r1v7 kotlin.jvm.internal.Ref$LongRef) binds: [B:28:0x009e, B:15:0x006b, B:21:0x0086] A[DONT_GENERATE, DONT_INLINE]
          0x00a0: PHI (r5v3 kotlin.jvm.internal.Ref$ObjectRef) = 
          (r5v5 kotlin.jvm.internal.Ref$ObjectRef)
          (r5v6 kotlin.jvm.internal.Ref$ObjectRef)
          (r5v6 kotlin.jvm.internal.Ref$ObjectRef)
         binds: [B:28:0x009e, B:15:0x006b, B:21:0x0086] A[DONT_GENERATE, DONT_INLINE]
          0x00a0: PHI (r6v2 kotlinx.coroutines.channels.l0) = (r6v4 kotlinx.coroutines.channels.l0), (r6v5 kotlinx.coroutines.channels.l0), (r6v5 kotlinx.coroutines.channels.l0) binds: [B:28:0x009e, B:15:0x006b, B:21:0x0086] A[DONT_GENERATE, DONT_INLINE]
          0x00a0: PHI (r7v2 kotlinx.coroutines.flow.j) = (r7v4 kotlinx.coroutines.flow.j), (r7v5 kotlinx.coroutines.flow.j), (r7v5 kotlinx.coroutines.flow.j) binds: [B:28:0x009e, B:15:0x006b, B:21:0x0086] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:34:0x00ba  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00e1  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00de -> B:7:0x001c). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Ref.ObjectRef objectRef;
            j jVar;
            kotlinx.coroutines.channels.l0 l0Var;
            Ref.LongRef longRef;
            Ref.ObjectRef objectRef2;
            kotlinx.coroutines.channels.l0 l0Var2;
            j jVar2;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f110112c;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) this.f110113d;
                j jVar3 = (j) this.f110114e;
                kotlinx.coroutines.channels.l0 l0VarH = kotlinx.coroutines.channels.h0.h(r0Var, null, 0, new c(this.f110116g, null), 3, null);
                objectRef = new Ref.ObjectRef();
                jVar = jVar3;
                l0Var = l0VarH;
                if (objectRef.f108336a != kotlinx.coroutines.flow.internal.s.f109952c) {
                }
            } else if (i10 == 1) {
                longRef = (Ref.LongRef) this.f110111b;
                objectRef = (Ref.ObjectRef) this.f110110a;
                l0Var = (kotlinx.coroutines.channels.l0) this.f110114e;
                jVar = (j) this.f110113d;
                ResultKt.n(obj);
                objectRef.f108336a = null;
                Ref.LongRef longRef2 = longRef;
                objectRef2 = objectRef;
                l0Var2 = l0Var;
                jVar2 = jVar;
                kotlinx.coroutines.selects.l lVar = new kotlinx.coroutines.selects.l(getContext());
                if (objectRef2.f108336a != null) {
                }
                lVar.j(l0Var2.q(), new b(objectRef2, jVar2, null));
                this.f110113d = jVar2;
                this.f110114e = l0Var2;
                this.f110110a = objectRef2;
                this.f110111b = null;
                this.f110112c = 2;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                objectRef2 = (Ref.ObjectRef) this.f110110a;
                l0Var2 = (kotlinx.coroutines.channels.l0) this.f110114e;
                jVar2 = (j) this.f110113d;
                ResultKt.n(obj);
                jVar = jVar2;
                l0Var = l0Var2;
                objectRef = objectRef2;
                if (objectRef.f108336a != kotlinx.coroutines.flow.internal.s.f109952c) {
                    longRef = new Ref.LongRef();
                    Object obj2 = objectRef.f108336a;
                    if (obj2 != null) {
                        Function1<T, Long> function1 = this.f110115f;
                        kotlinx.coroutines.internal.x0 x0Var = kotlinx.coroutines.flow.internal.s.f109950a;
                        if (obj2 == x0Var) {
                            obj2 = null;
                        }
                        long jLongValue = ((Number) function1.invoke(obj2)).longValue();
                        longRef.f108335a = jLongValue;
                        if (jLongValue < 0) {
                            throw new IllegalArgumentException("Debounce timeout should not be negative");
                        }
                        if (jLongValue != 0) {
                            Ref.LongRef longRef22 = longRef;
                            objectRef2 = objectRef;
                            l0Var2 = l0Var;
                            jVar2 = jVar;
                            kotlinx.coroutines.selects.l lVar2 = new kotlinx.coroutines.selects.l(getContext());
                            if (objectRef2.f108336a != null) {
                                kotlinx.coroutines.selects.b.a(lVar2, longRef22.f108335a, new C1188a(jVar2, objectRef2, null));
                            }
                            lVar2.j(l0Var2.q(), new b(objectRef2, jVar2, null));
                            this.f110113d = jVar2;
                            this.f110114e = l0Var2;
                            this.f110110a = objectRef2;
                            this.f110111b = null;
                            this.f110112c = 2;
                        } else {
                            Object obj3 = objectRef.f108336a;
                            if (obj3 == x0Var) {
                                obj3 = null;
                            }
                            this.f110113d = jVar;
                            this.f110114e = l0Var;
                            this.f110110a = objectRef;
                            this.f110111b = longRef;
                            this.f110112c = 1;
                        }
                        return coroutineSingletons;
                    }
                    if (objectRef.f108336a != kotlinx.coroutines.flow.internal.s.f109952c) {
                        return Unit.f107790a;
                    }
                }
            }
        }

        @Override // kotlin.jvm.functions.Function3
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object r(kotlinx.coroutines.r0 r0Var, j<? super T> jVar, Continuation<? super Unit> continuation) {
            a aVar = new a(this.f110115f, this.f110116g, continuation);
            aVar.f110113d = r0Var;
            aVar.f110114e = jVar;
            return aVar.invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Delay.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/channels/j0;", "", "<anonymous>", "(Lkotlinx/coroutines/channels/j0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$fixedPeriodTicker$1", f = "Delay.kt", i = {0, 1, 2}, l = {307, 309, 310}, m = "invokeSuspend", n = {"$this$produce", "$this$produce", "$this$produce"}, s = {"L$0", "L$0", "L$0"})
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.channels.j0<? super Unit>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f110132a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f110133b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f110134c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(long j10, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f110134c = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f110134c, continuation);
            bVar.f110133b = obj;
            return bVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x004e A[PHI: r1
          0x004e: PHI (r1v4 kotlinx.coroutines.channels.j0) = (r1v3 kotlinx.coroutines.channels.j0), (r1v8 kotlinx.coroutines.channels.j0) binds: [B:16:0x004b, B:10:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0058 -> B:15:0x003d). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlinx.coroutines.channels.j0 j0Var;
            long j10;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f110132a;
            if (i10 == 0) {
                ResultKt.n(obj);
                j0Var = (kotlinx.coroutines.channels.j0) this.f110133b;
                long j11 = this.f110134c;
                this.f110133b = j0Var;
                this.f110132a = 1;
                if (kotlinx.coroutines.c1.b(j11, this) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 == 2) {
                    j0Var = (kotlinx.coroutines.channels.j0) this.f110133b;
                    ResultKt.n(obj);
                    j10 = this.f110134c;
                    this.f110133b = j0Var;
                    this.f110132a = 3;
                    if (kotlinx.coroutines.c1.b(j10, this) != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
            j0Var = (kotlinx.coroutines.channels.j0) this.f110133b;
            ResultKt.n(obj);
            kotlinx.coroutines.channels.m0 m0VarC = j0Var.c();
            Unit unit = Unit.f107790a;
            this.f110133b = j0Var;
            this.f110132a = 2;
            if (m0VarC.r0(unit, this) != coroutineSingletons) {
                j10 = this.f110134c;
                this.f110133b = j0Var;
                this.f110132a = 3;
                if (kotlinx.coroutines.c1.b(j10, this) != coroutineSingletons) {
                    kotlinx.coroutines.channels.m0 m0VarC2 = j0Var.c();
                    Unit unit2 = Unit.f107790a;
                    this.f110133b = j0Var;
                    this.f110132a = 2;
                    if (m0VarC2.r0(unit2, this) != coroutineSingletons) {
                    }
                }
            }
            return coroutineSingletons;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.channels.j0<? super Unit> j0Var, Continuation<? super Unit> continuation) {
            return ((b) create(j0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Delay.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lkotlinx/coroutines/r0;", "Lkotlinx/coroutines/flow/j;", "downstream", "", "<anonymous>", "(Lkotlinx/coroutines/r0;Lkotlinx/coroutines/flow/j;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2", f = "Delay.kt", i = {0, 0, 0, 0}, l = {HttpStatus.SC_PRECONDITION_FAILED}, m = "invokeSuspend", n = {"downstream", "values", "lastValue", "ticker"}, s = {"L$0", "L$1", "L$2", "L$3"})
    @SourceDebugExtension({"SMAP\nDelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$sample$2\n+ 2 Select.kt\nkotlinx/coroutines/selects/SelectKt\n*L\n1#1,407:1\n54#2,5:408\n*S KotlinDebug\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$sample$2\n*L\n278#1:408,5\n*E\n"})
    static final class c<T> extends SuspendLambda implements Function3<kotlinx.coroutines.r0, j<? super T>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f110135a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f110136b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f110137c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private /* synthetic */ Object f110138d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f110139e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f110140f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ i<T> f110141g;

        /* JADX INFO: compiled from: Delay.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/channels/t;", "", "result", "", "<anonymous>", "(Lkotlinx/coroutines/channels/t;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$1$1", f = "Delay.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nDelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$sample$2$1$1\n+ 2 Channel.kt\nkotlinx/coroutines/channels/ChannelKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,407:1\n529#2,2:408\n544#2:410\n545#2:412\n1#3:411\n*S KotlinDebug\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$sample$2$1$1\n*L\n281#1:408,2\n282#1:410\n282#1:412\n*E\n"})
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.channels.t<? extends Object>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f110142a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f110143b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Ref.ObjectRef<Object> f110144c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.channels.l0<Unit> f110145d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Ref.ObjectRef<Object> objectRef, kotlinx.coroutines.channels.l0<Unit> l0Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f110144c = objectRef;
                this.f110145d = l0Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f110144c, this.f110145d, continuation);
                aVar.f110143b = obj;
                return aVar;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.channels.t<? extends Object> tVar, Continuation<? super Unit> continuation) {
                return j(tVar.o(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.f110142a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                Object objO = ((kotlinx.coroutines.channels.t) this.f110143b).o();
                Ref.ObjectRef<Object> objectRef = this.f110144c;
                boolean z10 = objO instanceof t.c;
                if (!z10) {
                    objectRef.f108336a = objO;
                }
                kotlinx.coroutines.channels.l0<Unit> l0Var = this.f110145d;
                if (z10) {
                    Throwable thF = kotlinx.coroutines.channels.t.f(objO);
                    if (thF != null) {
                        throw thF;
                    }
                    l0Var.d(new ChildCancelledException());
                    objectRef.f108336a = kotlinx.coroutines.flow.internal.s.f109952c;
                }
                return Unit.f107790a;
            }

            public final Object j(Object obj, Continuation<? super Unit> continuation) {
                return ((a) create(kotlinx.coroutines.channels.t.b(obj), continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: compiled from: Delay.kt */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$1$2", f = "Delay.kt", i = {}, l = {293}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nDelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$sample$2$1$2\n+ 2 Symbol.kt\nkotlinx/coroutines/internal/Symbol\n*L\n1#1,407:1\n14#2:408\n*S KotlinDebug\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$sample$2$1$2\n*L\n293#1:408\n*E\n"})
        static final class b extends SuspendLambda implements Function2<Unit, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f110146a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Ref.ObjectRef<Object> f110147b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ j<T> f110148c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            b(Ref.ObjectRef<Object> objectRef, j<? super T> jVar, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f110147b = objectRef;
                this.f110148c = jVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f110147b, this.f110148c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f110146a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    Ref.ObjectRef<Object> objectRef = this.f110147b;
                    Object obj2 = objectRef.f108336a;
                    if (obj2 == null) {
                        return Unit.f107790a;
                    }
                    objectRef.f108336a = null;
                    j<T> jVar = this.f110148c;
                    if (obj2 == kotlinx.coroutines.flow.internal.s.f109950a) {
                        obj2 = null;
                    }
                    this.f110146a = 1;
                    if (jVar.emit(obj2, this) == coroutineSingletons) {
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
            public final Object invoke(Unit unit, Continuation<? super Unit> continuation) {
                return ((b) create(unit, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.t$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Delay.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/channels/j0;", "", "", "<anonymous>", "(Lkotlinx/coroutines/channels/j0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$values$1", f = "Delay.kt", i = {}, l = {273}, m = "invokeSuspend", n = {}, s = {})
        static final class C1191c extends SuspendLambda implements Function2<kotlinx.coroutines.channels.j0<? super Object>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f110149a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f110150b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ i<T> f110151c;

            /* JADX INFO: renamed from: kotlinx.coroutines.flow.t$c$c$a */
            /* JADX INFO: compiled from: Delay.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            static final class a<T> implements j {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ kotlinx.coroutines.channels.j0<Object> f110152a;

                /* JADX INFO: renamed from: kotlinx.coroutines.flow.t$c$c$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Delay.kt */
                @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$values$1$1", f = "Delay.kt", i = {}, l = {273}, m = "emit", n = {}, s = {})
                static final class C1192a extends ContinuationImpl {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    /* synthetic */ Object f110153a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    final /* synthetic */ a<T> f110154b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    int f110155c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    C1192a(a<? super T> aVar, Continuation<? super C1192a> continuation) {
                        super(continuation);
                        this.f110154b = aVar;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.f110153a = obj;
                        this.f110155c |= Integer.MIN_VALUE;
                        return this.f110154b.emit(null, this);
                    }
                }

                a(kotlinx.coroutines.channels.j0<Object> j0Var) {
                    this.f110152a = j0Var;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(T t10, Continuation<? super Unit> continuation) throws Throwable {
                    C1192a c1192a;
                    if (continuation instanceof C1192a) {
                        c1192a = (C1192a) continuation;
                        int i10 = c1192a.f110155c;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c1192a.f110155c = i10 - Integer.MIN_VALUE;
                        } else {
                            c1192a = new C1192a(this, continuation);
                        }
                    }
                    Object obj = c1192a.f110153a;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i11 = c1192a.f110155c;
                    if (i11 == 0) {
                        ResultKt.n(obj);
                        kotlinx.coroutines.channels.j0<Object> j0Var = this.f110152a;
                        if (t10 == null) {
                            t10 = (T) kotlinx.coroutines.flow.internal.s.f109950a;
                        }
                        c1192a.f110155c = 1;
                        if (j0Var.r0(t10, c1192a) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.n(obj);
                    }
                    return Unit.f107790a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C1191c(i<? extends T> iVar, Continuation<? super C1191c> continuation) {
                super(2, continuation);
                this.f110151c = iVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C1191c c1191c = new C1191c(this.f110151c, continuation);
                c1191c.f110150b = obj;
                return c1191c;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f110149a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    kotlinx.coroutines.channels.j0 j0Var = (kotlinx.coroutines.channels.j0) this.f110150b;
                    i<T> iVar = this.f110151c;
                    a aVar = new a(j0Var);
                    this.f110149a = 1;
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
            public final Object invoke(kotlinx.coroutines.channels.j0<Object> j0Var, Continuation<? super Unit> continuation) {
                return ((C1191c) create(j0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(long j10, i<? extends T> iVar, Continuation<? super c> continuation) {
            super(3, continuation);
            this.f110140f = j10;
            this.f110141g = iVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlinx.coroutines.channels.l0 l0Var;
            kotlinx.coroutines.channels.l0<Unit> l0VarJ;
            Ref.ObjectRef objectRef;
            j jVar;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f110137c;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) this.f110138d;
                j jVar2 = (j) this.f110139e;
                kotlinx.coroutines.channels.l0 l0VarH = kotlinx.coroutines.channels.h0.h(r0Var, null, -1, new C1191c(this.f110141g, null), 1, null);
                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                l0Var = l0VarH;
                l0VarJ = t.j(r0Var, this.f110140f);
                objectRef = objectRef2;
                jVar = jVar2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l0VarJ = (kotlinx.coroutines.channels.l0) this.f110136b;
                objectRef = (Ref.ObjectRef) this.f110135a;
                l0Var = (kotlinx.coroutines.channels.l0) this.f110139e;
                jVar = (j) this.f110138d;
                ResultKt.n(obj);
            }
            while (objectRef.f108336a != kotlinx.coroutines.flow.internal.s.f109952c) {
                kotlinx.coroutines.selects.l lVar = new kotlinx.coroutines.selects.l(getContext());
                lVar.j(l0Var.q(), new a(objectRef, l0VarJ, null));
                lVar.j(l0VarJ.U(), new b(objectRef, jVar, null));
                this.f110138d = jVar;
                this.f110139e = l0Var;
                this.f110135a = objectRef;
                this.f110136b = l0VarJ;
                this.f110137c = 1;
                if (lVar.w(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function3
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object r(kotlinx.coroutines.r0 r0Var, j<? super T> jVar, Continuation<? super Unit> continuation) {
            c cVar = new c(this.f110140f, this.f110141g, continuation);
            cVar.f110138d = r0Var;
            cVar.f110139e = jVar;
            return cVar.invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Delay.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lkotlinx/coroutines/r0;", "Lkotlinx/coroutines/flow/j;", "downStream", "", "<anonymous>", "(Lkotlinx/coroutines/r0;Lkotlinx/coroutines/flow/j;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$timeoutInternal$1", f = "Delay.kt", i = {0, 0}, l = {HttpStatus.SC_REQUEST_TOO_LONG}, m = "invokeSuspend", n = {"downStream", "values"}, s = {"L$0", "L$1"})
    @SourceDebugExtension({"SMAP\nDelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$timeoutInternal$1\n+ 2 WhileSelect.kt\nkotlinx/coroutines/selects/WhileSelectKt\n+ 3 Select.kt\nkotlinx/coroutines/selects/SelectKt\n*L\n1#1,407:1\n27#2:408\n28#2:414\n54#3,5:409\n*S KotlinDebug\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$timeoutInternal$1\n*L\n392#1:408\n392#1:414\n392#1:409,5\n*E\n"})
    static final class d<T> extends SuspendLambda implements Function3<kotlinx.coroutines.r0, j<? super T>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f110156a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f110157b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f110158c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f110159d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f110160e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ i<T> f110161f;

        /* JADX INFO: compiled from: Delay.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lkotlinx/coroutines/channels/t;", "value", "", "<anonymous>", "(Lkotlinx/coroutines/channels/t;)Z"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$timeoutInternal$1$1$1", f = "Delay.kt", i = {0}, l = {395}, m = "invokeSuspend", n = {"$this$onSuccess_u2dWpGqRn0$iv"}, s = {"L$0"})
        @SourceDebugExtension({"SMAP\nDelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$timeoutInternal$1$1$1\n+ 2 Channel.kt\nkotlinx/coroutines/channels/ChannelKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,407:1\n529#2,2:408\n562#2:410\n563#2:412\n1#3:411\n*S KotlinDebug\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/flow/FlowKt__DelayKt$timeoutInternal$1$1$1\n*L\n394#1:408,2\n396#1:410\n396#1:412\n*E\n"})
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.channels.t<? extends T>, Continuation<? super Boolean>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f110162a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f110163b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ j<T> f110164c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(j<? super T> jVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f110164c = jVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f110164c, continuation);
                aVar.f110163b = obj;
                return aVar;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Continuation<? super Boolean> continuation) {
                return j(((kotlinx.coroutines.channels.t) obj).o(), continuation);
            }

            /* JADX WARN: Removed duplicated region for block: B:17:0x003a  */
            /* JADX WARN: Removed duplicated region for block: B:22:0x0044  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objO;
                Object obj2;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f110162a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    objO = ((kotlinx.coroutines.channels.t) this.f110163b).o();
                    j<T> jVar = this.f110164c;
                    if (!(objO instanceof t.c)) {
                        this.f110163b = objO;
                        this.f110162a = 1;
                        if (jVar.emit(objO, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        obj2 = objO;
                    }
                    if (objO instanceof t.a) {
                        return Boolean.TRUE;
                    }
                    Throwable thF = kotlinx.coroutines.channels.t.f(objO);
                    if (thF == null) {
                        return Boolean.FALSE;
                    }
                    throw thF;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj2 = this.f110163b;
                ResultKt.n(obj);
                objO = obj2;
                if (objO instanceof t.a) {
                }
            }

            public final Object j(Object obj, Continuation<? super Boolean> continuation) {
                return ((a) create(kotlinx.coroutines.channels.t.b(obj), continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: compiled from: Delay.kt */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0001\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$timeoutInternal$1$1$2", f = "Delay.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class b extends SuspendLambda implements Function1<Continuation<?>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f110165a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ long f110166b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(long j10, Continuation<? super b> continuation) {
                super(1, continuation);
                this.f110166b = j10;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new b(this.f110166b, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Continuation<?> continuation) throws Throwable {
                j(continuation);
                throw null;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.f110165a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                throw new TimeoutCancellationException("Timed out waiting for " + ((Object) Duration.b0(this.f110166b)), null);
            }

            public final Object j(Continuation<?> continuation) throws Throwable {
                ((b) create(continuation)).invokeSuspend(Unit.f107790a);
                throw null;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(long j10, i<? extends T> iVar, Continuation<? super d> continuation) {
            super(3, continuation);
            this.f110160e = j10;
            this.f110161f = iVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0077 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0080  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0075 -> B:14:0x0078). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r9.f110157b
                r2 = 1
                r3 = 0
                if (r1 == 0) goto L20
                if (r1 != r2) goto L18
                long r4 = r9.f110156a
                java.lang.Object r1 = r9.f110159d
                kotlinx.coroutines.channels.l0 r1 = (kotlinx.coroutines.channels.l0) r1
                java.lang.Object r6 = r9.f110158c
                kotlinx.coroutines.flow.j r6 = (kotlinx.coroutines.flow.j) r6
                kotlin.ResultKt.n(r10)
                goto L78
            L18:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L20:
                kotlin.ResultKt.n(r10)
                java.lang.Object r10 = r9.f110158c
                kotlinx.coroutines.r0 r10 = (kotlinx.coroutines.r0) r10
                java.lang.Object r1 = r9.f110159d
                kotlinx.coroutines.flow.j r1 = (kotlinx.coroutines.flow.j) r1
                long r4 = r9.f110160e
                kotlin.time.Duration$Companion r6 = kotlin.time.Duration.f108853b
                r6.getClass()
                long r6 = kotlin.time.Duration.c()
                int r4 = kotlin.time.Duration.h(r4, r6)
                if (r4 <= 0) goto L83
                kotlinx.coroutines.flow.i<T> r4 = r9.f110161f
                r5 = 0
                r6 = 2
                kotlinx.coroutines.flow.i r4 = kotlinx.coroutines.flow.p.d(r4, r5, r3, r6, r3)
                kotlinx.coroutines.channels.l0 r10 = kotlinx.coroutines.flow.m.e(r4, r10)
                long r4 = r9.f110160e
                r6 = r1
                r1 = r10
            L4c:
                kotlinx.coroutines.selects.l r10 = new kotlinx.coroutines.selects.l
                kotlin.coroutines.CoroutineContext r7 = r9.getContext()
                r10.<init>(r7)
                kotlinx.coroutines.selects.g r7 = r1.q()
                kotlinx.coroutines.flow.t$d$a r8 = new kotlinx.coroutines.flow.t$d$a
                r8.<init>(r6, r3)
                r10.j(r7, r8)
                kotlinx.coroutines.flow.t$d$b r7 = new kotlinx.coroutines.flow.t$d$b
                r7.<init>(r4, r3)
                kotlinx.coroutines.selects.b.b(r10, r4, r7)
                r9.f110158c = r6
                r9.f110159d = r1
                r9.f110156a = r4
                r9.f110157b = r2
                java.lang.Object r10 = r10.w(r9)
                if (r10 != r0) goto L78
                return r0
            L78:
                java.lang.Boolean r10 = (java.lang.Boolean) r10
                boolean r10 = r10.booleanValue()
                if (r10 != 0) goto L4c
                kotlin.Unit r10 = kotlin.Unit.f107790a
                return r10
            L83:
                kotlinx.coroutines.TimeoutCancellationException r10 = new kotlinx.coroutines.TimeoutCancellationException
                java.lang.String r0 = "Timed out immediately"
                r10.<init>(r0, r3)
                throw r10
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.t.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function3
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object r(kotlinx.coroutines.r0 r0Var, j<? super T> jVar, Continuation<? super Unit> continuation) {
            d dVar = new d(this.f110160e, this.f110161f, continuation);
            dVar.f110158c = r0Var;
            dVar.f110159d = jVar;
            return dVar.invokeSuspend(Unit.f107790a);
        }
    }

    public static long a(long j10, Object obj) {
        return j10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @c2
    @qd.l
    public static final <T> i<T> c(@qd.l i<? extends T> iVar, final long j10) {
        if (j10 >= 0) {
            return j10 == 0 ? iVar : i(iVar, new Function1() { // from class: kotlinx.coroutines.flow.s
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Long.valueOf(j10);
                }
            });
        }
        throw new IllegalArgumentException("Debounce timeout should not be negative");
    }

    @c2
    @qd.l
    @OverloadResolutionByLambdaReturnType
    public static final <T> i<T> d(@qd.l i<? extends T> iVar, @qd.l Function1<? super T, Long> function1) {
        return i(iVar, function1);
    }

    private static final long e(long j10, Object obj) {
        return j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long f(Function1 function1, Object obj) {
        return kotlinx.coroutines.c1.e(((Duration) function1.invoke(obj)).h0());
    }

    @c2
    @qd.l
    public static final <T> i<T> g(@qd.l i<? extends T> iVar, long j10) {
        return c(iVar, kotlinx.coroutines.c1.e(j10));
    }

    @c2
    @qd.l
    @JvmName(name = "debounceDuration")
    @OverloadResolutionByLambdaReturnType
    public static final <T> i<T> h(@qd.l i<? extends T> iVar, @qd.l final Function1<? super T, Duration> function1) {
        return i(iVar, new Function1() { // from class: kotlinx.coroutines.flow.r
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Long.valueOf(t.f(function1, obj));
            }
        });
    }

    private static final <T> i<T> i(i<? extends T> iVar, Function1<? super T, Long> function1) {
        return new n.a(new a(function1, iVar, null));
    }

    @qd.l
    public static final kotlinx.coroutines.channels.l0<Unit> j(@qd.l kotlinx.coroutines.r0 r0Var, long j10) {
        return kotlinx.coroutines.channels.h0.h(r0Var, null, 0, new b(j10, null), 1, null);
    }

    @c2
    @qd.l
    public static final <T> i<T> k(@qd.l i<? extends T> iVar, long j10) {
        if (j10 > 0) {
            return new n.a(new c(j10, iVar, null));
        }
        throw new IllegalArgumentException("Sample period should be positive");
    }

    @c2
    @qd.l
    public static final <T> i<T> l(@qd.l i<? extends T> iVar, long j10) {
        return k(iVar, kotlinx.coroutines.c1.e(j10));
    }

    @c2
    @qd.l
    public static final <T> i<T> m(@qd.l i<? extends T> iVar, long j10) {
        return n(iVar, j10);
    }

    private static final <T> i<T> n(i<? extends T> iVar, long j10) {
        return new n.a(new d(j10, iVar, null));
    }
}