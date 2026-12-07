package kotlinx.coroutines.flow;

import androidx.camera.camera2.internal.y4;
import kotlin.BuilderInference;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: Limit.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a+\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001aG\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\"\u0010\n\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006¢\u0006\u0004\b\u000b\u0010\f\u001a+\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u0005\u001a0\u0010\u0012\u001a\u00020\u0011\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\tH\u0082@¢\u0006\u0004\b\u0012\u0010\u0013\u001aG\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\"\u0010\n\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006¢\u0006\u0004\b\u0014\u0010\f\u001ao\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0015*\b\u0012\u0004\u0012\u00028\u00000\u00012D\b\u0001\u0010\u001a\u001a>\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000e\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0016¢\u0006\u0002\b\u0019¢\u0006\u0004\b\u001b\u0010\u001c\u001aU\u0010\u001d\u001a\u00020\u0011\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000123\b\u0004\u0010\n\u001a-\b\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006H\u0080H¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"T", "Lkotlinx/coroutines/flow/i;", "", "count", "d", "(Lkotlinx/coroutines/flow/i;I)Lkotlinx/coroutines/flow/i;", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "predicate", "e", "(Lkotlinx/coroutines/flow/i;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/i;", "g", "Lkotlinx/coroutines/flow/j;", "value", "ownershipMarker", "", "f", "(Lkotlinx/coroutines/flow/j;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "h", "R", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "Lkotlin/ExtensionFunctionType;", "transform", "i", "(Lkotlinx/coroutines/flow/i;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/i;", "b", "(Lkotlinx/coroutines/flow/i;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 5, mv = {2, 0, 0}, xi = 48, xs = "kotlinx/coroutines/flow/FlowKt")
@SourceDebugExtension({"SMAP\nLimit.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,138:1\n1#2:139\n105#3:140\n105#3:141\n105#3:142\n105#3:143\n*S KotlinDebug\n*F\n+ 1 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt\n*L\n18#1:140\n29#1:141\n48#1:142\n80#1:143\n*E\n"})
public final /* synthetic */ class y {

    /* JADX INFO: compiled from: Limit.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__LimitKt", f = "Limit.kt", i = {0}, l = {133}, m = "collectWhile", n = {"collector"}, s = {"L$0"})
    static final class a<T> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f110267a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f110268b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f110269c;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f110268b = obj;
            this.f110269c |= Integer.MIN_VALUE;
            return y.b(null, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Limit.kt */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"kotlinx/coroutines/flow/y$b", "Lkotlinx/coroutines/flow/j;", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 176)
    public static final class b<T> implements kotlinx.coroutines.flow.j<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<T, Continuation<? super Boolean>, Object> f110270a;

        /* JADX INFO: compiled from: Limit.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$collectWhile$collector$1", f = "Limit.kt", i = {0}, l = {127}, m = "emit", n = {"this"}, s = {"L$0"})
        public static final class a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f110271a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f110272b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f110274d;

            public a(Continuation<? super a> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f110272b = obj;
                this.f110274d |= Integer.MIN_VALUE;
                return b.this.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2) {
            this.f110270a = function2;
        }

        public Object a(T t10, Continuation<? super Unit> continuation) {
            new a(continuation);
            if (((Boolean) this.f110270a.invoke(t10, continuation)).booleanValue()) {
                return Unit.f107790a;
            }
            throw new AbortFlowException(this);
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.j
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object emit(T t10, Continuation<? super Unit> continuation) throws Throwable {
            a aVar;
            b<T> bVar;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i10 = aVar.f110274d;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f110274d = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(continuation);
                }
            }
            Object objInvoke = aVar.f110272b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = aVar.f110274d;
            if (i11 == 0) {
                ResultKt.n(objInvoke);
                Function2<T, Continuation<? super Boolean>, Object> function2 = this.f110270a;
                aVar.f110271a = this;
                aVar.f110274d = 1;
                objInvoke = function2.invoke(t10, aVar);
                if (objInvoke == coroutineSingletons) {
                    return coroutineSingletons;
                }
                bVar = this;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bVar = (b) aVar.f110271a;
                ResultKt.n(objInvoke);
            }
            if (((Boolean) objInvoke).booleanValue()) {
                return Unit.f107790a;
            }
            throw new AbortFlowException(bVar);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/flow/internal/x$a", "Lkotlinx/coroutines/flow/i;", "Lkotlinx/coroutines/flow/j;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt\n*L\n1#1,108:1\n19#2,5:109\n*E\n"})
    public static final class c<T> implements kotlinx.coroutines.flow.i<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.i f110275a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f110276b;

        public c(kotlinx.coroutines.flow.i iVar, int i10) {
            this.f110275a = iVar;
            this.f110276b = i10;
        }

        @Override // kotlinx.coroutines.flow.i
        public Object collect(kotlinx.coroutines.flow.j<? super T> jVar, Continuation<? super Unit> continuation) {
            Object objCollect = this.f110275a.collect(new d(new Ref.IntRef(), this.f110276b, jVar), continuation);
            return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Limit.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class d<T> implements kotlinx.coroutines.flow.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Ref.IntRef f110277a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f110278b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.j<T> f110279c;

        /* JADX INFO: compiled from: Limit.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$drop$2$1", f = "Limit.kt", i = {}, l = {21}, m = "emit", n = {}, s = {})
        static final class a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            /* synthetic */ Object f110280a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ d<T> f110281b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f110282c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(d<? super T> dVar, Continuation<? super a> continuation) {
                super(continuation);
                this.f110281b = dVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f110280a = obj;
                this.f110282c |= Integer.MIN_VALUE;
                return this.f110281b.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        d(Ref.IntRef intRef, int i10, kotlinx.coroutines.flow.j<? super T> jVar) {
            this.f110277a = intRef;
            this.f110278b = i10;
            this.f110279c = jVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.j
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(T t10, Continuation<? super Unit> continuation) throws Throwable {
            a aVar;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i10 = aVar.f110282c;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f110282c = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, continuation);
                }
            }
            Object obj = aVar.f110280a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = aVar.f110282c;
            if (i11 == 0) {
                ResultKt.n(obj);
                Ref.IntRef intRef = this.f110277a;
                int i12 = intRef.f108334a;
                if (i12 < this.f110278b) {
                    intRef.f108334a = i12 + 1;
                    return Unit.f107790a;
                }
                kotlinx.coroutines.flow.j<T> jVar = this.f110279c;
                aVar.f110282c = 1;
                if (jVar.emit(t10, aVar) == coroutineSingletons) {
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

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/flow/internal/x$a", "Lkotlinx/coroutines/flow/i;", "Lkotlinx/coroutines/flow/j;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt\n*L\n1#1,108:1\n30#2,10:109\n*E\n"})
    public static final class e<T> implements kotlinx.coroutines.flow.i<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.i f110283a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2 f110284b;

        public e(kotlinx.coroutines.flow.i iVar, Function2 function2) {
            this.f110283a = iVar;
            this.f110284b = function2;
        }

        @Override // kotlinx.coroutines.flow.i
        public Object collect(kotlinx.coroutines.flow.j<? super T> jVar, Continuation<? super Unit> continuation) {
            Object objCollect = this.f110283a.collect(new f(new Ref.BooleanRef(), jVar, this.f110284b), continuation);
            return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Limit.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class f<T> implements kotlinx.coroutines.flow.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Ref.BooleanRef f110285a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.j<T> f110286b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<T, Continuation<? super Boolean>, Object> f110287c;

        /* JADX INFO: compiled from: Limit.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1", f = "Limit.kt", i = {1, 1}, l = {33, 34, 36}, m = "emit", n = {"this", "value"}, s = {"L$0", "L$1"})
        static final class a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f110288a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f110289b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            /* synthetic */ Object f110290c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ f<T> f110291d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            int f110292e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(f<? super T> fVar, Continuation<? super a> continuation) {
                super(continuation);
                this.f110291d = fVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f110290c = obj;
                this.f110292e |= Integer.MIN_VALUE;
                return this.f110291d.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        f(Ref.BooleanRef booleanRef, kotlinx.coroutines.flow.j<? super T> jVar, Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2) {
            this.f110285a = booleanRef;
            this.f110286b = jVar;
            this.f110287c = function2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0054, code lost:
        
            if (r8.emit(r7, r0) == r1) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0083, code lost:
        
            if (r8.emit(r7, r0) == r1) goto L33;
         */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0072  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0089  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.j
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(T t10, Continuation<? super Unit> continuation) throws Throwable {
            a aVar;
            f<T> fVar;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i10 = aVar.f110292e;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f110292e = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, continuation);
                }
            }
            Object objInvoke = aVar.f110290c;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = aVar.f110292e;
            if (i11 == 0) {
                ResultKt.n(objInvoke);
                if (this.f110285a.f108329a) {
                    kotlinx.coroutines.flow.j<T> jVar = this.f110286b;
                    aVar.f110292e = 1;
                } else {
                    Function2<T, Continuation<? super Boolean>, Object> function2 = this.f110287c;
                    aVar.f110288a = this;
                    aVar.f110289b = t10;
                    aVar.f110292e = 2;
                    objInvoke = function2.invoke(t10, aVar);
                    if (objInvoke != coroutineSingletons) {
                        fVar = this;
                        if (!((Boolean) objInvoke).booleanValue()) {
                        }
                    }
                }
                return coroutineSingletons;
            }
            if (i11 == 1) {
                ResultKt.n(objInvoke);
                return Unit.f107790a;
            }
            if (i11 != 2) {
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(objInvoke);
                return Unit.f107790a;
            }
            t10 = (T) aVar.f110289b;
            fVar = (f) aVar.f110288a;
            ResultKt.n(objInvoke);
            if (!((Boolean) objInvoke).booleanValue()) {
                return Unit.f107790a;
            }
            fVar.f110285a.f108329a = true;
            kotlinx.coroutines.flow.j<T> jVar2 = fVar.f110286b;
            aVar.f110288a = null;
            aVar.f110289b = null;
            aVar.f110292e = 3;
        }
    }

    /* JADX INFO: compiled from: Limit.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__LimitKt", f = "Limit.kt", i = {0}, l = {org.objectweb.asm.d0.f117362r}, m = "emitAbort$FlowKt__LimitKt", n = {"ownershipMarker"}, s = {"L$0"})
    static final class g<T> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f110293a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f110294b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f110295c;

        g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f110294b = obj;
            this.f110295c |= Integer.MIN_VALUE;
            return y.f(null, null, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/flow/internal/x$a", "Lkotlinx/coroutines/flow/i;", "Lkotlinx/coroutines/flow/j;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt\n*L\n1#1,108:1\n49#2,4:109\n63#2,4:113\n*E\n"})
    public static final class h<T> implements kotlinx.coroutines.flow.i<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.i f110296a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f110297b;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$take$$inlined$unsafeFlow$1", f = "Limit.kt", i = {0}, l = {org.objectweb.asm.w.Y1}, m = "collect", n = {"ownershipMarker"}, s = {"L$0"})
        public static final class a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            /* synthetic */ Object f110298a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f110299b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            Object f110301d;

            public a(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f110298a = obj;
                this.f110299b |= Integer.MIN_VALUE;
                return h.this.collect(null, this);
            }
        }

        public h(kotlinx.coroutines.flow.i iVar, int i10) {
            this.f110296a = iVar;
            this.f110297b = i10;
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x005f  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.i
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object collect(kotlinx.coroutines.flow.j<? super T> jVar, Continuation<? super Unit> continuation) throws Throwable {
            a aVar;
            AbortFlowException e10;
            Object obj;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i10 = aVar.f110299b;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f110299b = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(continuation);
                }
            }
            Object obj2 = aVar.f110298a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = aVar.f110299b;
            if (i11 == 0) {
                ResultKt.n(obj2);
                Object obj3 = new Object();
                Ref.IntRef intRef = new Ref.IntRef();
                try {
                    kotlinx.coroutines.flow.i iVar = this.f110296a;
                    i iVar2 = new i(intRef, this.f110297b, jVar, obj3);
                    aVar.f110301d = obj3;
                    aVar.f110299b = 1;
                    if (iVar.collect(iVar2, aVar) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } catch (AbortFlowException e11) {
                    e10 = e11;
                    obj = obj3;
                    if (e10.f109814a != obj) {
                        throw e10;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj = aVar.f110301d;
                try {
                    ResultKt.n(obj2);
                } catch (AbortFlowException e12) {
                    e10 = e12;
                    if (e10.f109814a != obj) {
                    }
                }
            }
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Limit.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class i<T> implements kotlinx.coroutines.flow.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Ref.IntRef f110302a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f110303b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.j<T> f110304c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Object f110305d;

        /* JADX INFO: compiled from: Limit.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$take$2$1", f = "Limit.kt", i = {}, l = {58, 60}, m = "emit", n = {}, s = {})
        static final class a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            /* synthetic */ Object f110306a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ i<T> f110307b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f110308c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(i<? super T> iVar, Continuation<? super a> continuation) {
                super(continuation);
                this.f110307b = iVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f110306a = obj;
                this.f110308c |= Integer.MIN_VALUE;
                return this.f110307b.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        i(Ref.IntRef intRef, int i10, kotlinx.coroutines.flow.j<? super T> jVar, Object obj) {
            this.f110302a = intRef;
            this.f110303b = i10;
            this.f110304c = jVar;
            this.f110305d = obj;
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x004c, code lost:
        
            if (r7.emit(r6, r0) == r1) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x005c, code lost:
        
            if (kotlinx.coroutines.flow.y.f(r7, r6, r2, r0) == r1) goto L25;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.j
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(T t10, Continuation<? super Unit> continuation) throws Throwable {
            a aVar;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i10 = aVar.f110308c;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f110308c = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, continuation);
                }
            }
            Object obj = aVar.f110306a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = aVar.f110308c;
            if (i11 != 0) {
                if (i11 == 1) {
                    ResultKt.n(obj);
                    return Unit.f107790a;
                }
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return Unit.f107790a;
            }
            ResultKt.n(obj);
            Ref.IntRef intRef = this.f110302a;
            int i12 = intRef.f108334a + 1;
            intRef.f108334a = i12;
            if (i12 < this.f110303b) {
                kotlinx.coroutines.flow.j<T> jVar = this.f110304c;
                aVar.f110308c = 1;
            } else {
                kotlinx.coroutines.flow.j<T> jVar2 = this.f110304c;
                Object obj2 = this.f110305d;
                aVar.f110308c = 2;
            }
            return coroutineSingletons;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/flow/internal/x$a", "Lkotlinx/coroutines/flow/i;", "Lkotlinx/coroutines/flow/j;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt\n*L\n1#1,108:1\n82#2:109\n123#2,15:110\n*S KotlinDebug\n*F\n+ 1 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt\n*L\n82#1:110,15\n*E\n"})
    public static final class j<T> implements kotlinx.coroutines.flow.i<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.i f110309a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2 f110310b;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1", f = "Limit.kt", i = {0}, l = {120}, m = "collect", n = {"collector$iv"}, s = {"L$0"})
        public static final class a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            /* synthetic */ Object f110311a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f110312b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            Object f110314d;

            public a(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f110311a = obj;
                this.f110312b |= Integer.MIN_VALUE;
                return j.this.collect(null, this);
            }
        }

        public j(kotlinx.coroutines.flow.i iVar, Function2 function2) {
            this.f110309a = iVar;
            this.f110310b = function2;
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x0055  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.i
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object collect(kotlinx.coroutines.flow.j<? super T> jVar, Continuation<? super Unit> continuation) throws Throwable {
            a aVar;
            k kVar;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i10 = aVar.f110312b;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f110312b = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(continuation);
                }
            }
            Object obj = aVar.f110311a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = aVar.f110312b;
            if (i11 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.flow.i iVar = this.f110309a;
                k kVar2 = new k(this.f110310b, jVar);
                try {
                    aVar.f110314d = kVar2;
                    aVar.f110312b = 1;
                    if (iVar.collect(kVar2, aVar) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } catch (AbortFlowException e10) {
                    e = e10;
                    kVar = kVar2;
                    if (e.f109814a != kVar) {
                        throw e;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kVar = (k) aVar.f110314d;
                try {
                    ResultKt.n(obj);
                } catch (AbortFlowException e11) {
                    e = e11;
                    if (e.f109814a != kVar) {
                    }
                }
            }
            return Unit.f107790a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Limit.kt */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/flow/y$b", "Lkotlinx/coroutines/flow/j;", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLimit.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt$collectWhile$collector$1\n+ 2 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt\n*L\n1#1,130:1\n83#2,6:131\n*E\n"})
    public static final class k<T> implements kotlinx.coroutines.flow.j<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2 f110315a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.j f110316b;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1", f = "Limit.kt", i = {0, 0, 1}, l = {131, 132}, m = "emit", n = {"this", "value", "this"}, s = {"L$0", "L$1", "L$0"})
        public static final class a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f110317a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f110318b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f110319c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            Object f110321e;

            public a(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f110318b = obj;
                this.f110319c |= Integer.MIN_VALUE;
                return k.this.emit(null, this);
            }
        }

        public k(Function2 function2, kotlinx.coroutines.flow.j jVar) {
            this.f110315a = function2;
            this.f110316b = jVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x006e, code lost:
        
            if (r2.emit(r9, r0) == r1) goto L24;
         */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0074  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0077  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.j
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object emit(T t10, Continuation<? super Unit> continuation) throws Throwable {
            a aVar;
            Object obj;
            Object obj2;
            k<T> kVar;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i10 = aVar.f110319c;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f110319c = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(continuation);
                }
            }
            Object obj3 = aVar.f110318b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = aVar.f110319c;
            boolean z10 = true;
            if (i11 == 0) {
                ResultKt.n(obj3);
                Function2 function2 = this.f110315a;
                aVar.f110317a = this;
                aVar.f110321e = t10;
                aVar.f110319c = 1;
                Object objInvoke = function2.invoke(t10, aVar);
                if (objInvoke != coroutineSingletons) {
                    obj = objInvoke;
                    obj2 = t10;
                    kVar = this;
                }
                return coroutineSingletons;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kVar = (k) aVar.f110317a;
                ResultKt.n(obj3);
                if (z10) {
                    throw new AbortFlowException(kVar);
                }
                return Unit.f107790a;
            }
            Object obj4 = aVar.f110321e;
            k<T> kVar2 = (k) aVar.f110317a;
            ResultKt.n(obj3);
            obj2 = obj4;
            kVar = kVar2;
            obj = obj3;
            if (((Boolean) obj).booleanValue()) {
                kotlinx.coroutines.flow.j jVar = kVar.f110316b;
                aVar.f110317a = kVar;
                aVar.f110321e = null;
                aVar.f110319c = 2;
            } else {
                z10 = false;
            }
            if (z10) {
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: Limit.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"R", "Lkotlinx/coroutines/flow/j;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/j;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$transformWhile$1", f = "Limit.kt", i = {0}, l = {org.objectweb.asm.w.J2}, m = "invokeSuspend", n = {"collector$iv"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nLimit.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt$transformWhile$1\n+ 2 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt\n*L\n1#1,138:1\n123#2,15:139\n*S KotlinDebug\n*F\n+ 1 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt$transformWhile$1\n*L\n116#1:139,15\n*E\n"})
    static final class l<R> extends SuspendLambda implements Function2<kotlinx.coroutines.flow.j<? super R>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f110322a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f110323b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.i<T> f110324c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function3<kotlinx.coroutines.flow.j<? super R>, T, Continuation<? super Boolean>, Object> f110325d;

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: compiled from: Limit.kt */
        @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/flow/y$b", "Lkotlinx/coroutines/flow/j;", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nLimit.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt$collectWhile$collector$1\n+ 2 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt$transformWhile$1\n*L\n1#1,130:1\n117#2:131\n*E\n"})
        public static final class a<T> implements kotlinx.coroutines.flow.j<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function3 f110326a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.flow.j f110327b;

            /* JADX INFO: renamed from: kotlinx.coroutines.flow.y$l$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1", f = "Limit.kt", i = {0}, l = {131}, m = "emit", n = {"this"}, s = {"L$0"})
            public static final class C1197a extends ContinuationImpl {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                Object f110328a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                /* synthetic */ Object f110329b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                int f110330c;

                public C1197a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f110329b = obj;
                    this.f110330c |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(Function3 function3, kotlinx.coroutines.flow.j jVar) {
                this.f110326a = function3;
                this.f110327b = jVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public Object emit(T t10, Continuation<? super Unit> continuation) throws Throwable {
                C1197a c1197a;
                a<T> aVar;
                if (continuation instanceof C1197a) {
                    c1197a = (C1197a) continuation;
                    int i10 = c1197a.f110330c;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c1197a.f110330c = i10 - Integer.MIN_VALUE;
                    } else {
                        c1197a = new C1197a(continuation);
                    }
                }
                Object objR = c1197a.f110329b;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i11 = c1197a.f110330c;
                if (i11 == 0) {
                    ResultKt.n(objR);
                    Function3 function3 = this.f110326a;
                    kotlinx.coroutines.flow.j jVar = this.f110327b;
                    c1197a.f110328a = this;
                    c1197a.f110330c = 1;
                    objR = function3.r(jVar, t10, c1197a);
                    if (objR == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    aVar = this;
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aVar = (a) c1197a.f110328a;
                    ResultKt.n(objR);
                }
                if (((Boolean) objR).booleanValue()) {
                    return Unit.f107790a;
                }
                throw new AbortFlowException(aVar);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        l(kotlinx.coroutines.flow.i<? extends T> iVar, Function3<? super kotlinx.coroutines.flow.j<? super R>, ? super T, ? super Continuation<? super Boolean>, ? extends Object> function3, Continuation<? super l> continuation) {
            super(2, continuation);
            this.f110324c = iVar;
            this.f110325d = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            l lVar = new l(this.f110324c, this.f110325d, continuation);
            lVar.f110323b = obj;
            return lVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x003f  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            a aVar;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f110322a;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.flow.j jVar = (kotlinx.coroutines.flow.j) this.f110323b;
                kotlinx.coroutines.flow.i<T> iVar = this.f110324c;
                a aVar2 = new a(this.f110325d, jVar);
                try {
                    this.f110323b = aVar2;
                    this.f110322a = 1;
                    if (iVar.collect(aVar2, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } catch (AbortFlowException e10) {
                    e = e10;
                    aVar = aVar2;
                    if (e.f109814a != aVar) {
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar = (a) this.f110323b;
                try {
                    ResultKt.n(obj);
                } catch (AbortFlowException e11) {
                    e = e11;
                    if (e.f109814a != aVar) {
                        throw e;
                    }
                }
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.flow.j<? super R> jVar, Continuation<? super Unit> continuation) {
            return ((l) create(jVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object b(@qd.l kotlinx.coroutines.flow.i<? extends T> iVar, @qd.l Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2, @qd.l Continuation<? super Unit> continuation) throws Throwable {
        a aVar;
        b bVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f110269c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f110269c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object obj = aVar.f110268b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f110269c;
        if (i11 == 0) {
            ResultKt.n(obj);
            b bVar2 = new b(function2);
            try {
                aVar.f110267a = bVar2;
                aVar.f110269c = 1;
                if (iVar.collect(bVar2, aVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } catch (AbortFlowException e10) {
                e = e10;
                bVar = bVar2;
                if (e.f109814a != bVar) {
                    throw e;
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bVar = (b) aVar.f110267a;
            try {
                ResultKt.n(obj);
            } catch (AbortFlowException e11) {
                e = e11;
                if (e.f109814a != bVar) {
                }
            }
        }
        return Unit.f107790a;
    }

    private static final <T> Object c(kotlinx.coroutines.flow.i<? extends T> iVar, Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        b bVar = new b(function2);
        try {
            iVar.collect(bVar, continuation);
        } catch (AbortFlowException e10) {
            if (e10.f109814a != bVar) {
                throw e10;
            }
        }
        return Unit.f107790a;
    }

    @qd.l
    public static final <T> kotlinx.coroutines.flow.i<T> d(@qd.l kotlinx.coroutines.flow.i<? extends T> iVar, int i10) {
        if (i10 >= 0) {
            return new c(iVar, i10);
        }
        throw new IllegalArgumentException(android.support.v4.media.a.a("Drop count should be non-negative, but had ", i10).toString());
    }

    @qd.l
    public static final <T> kotlinx.coroutines.flow.i<T> e(@qd.l kotlinx.coroutines.flow.i<? extends T> iVar, @qd.l Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2) {
        return new e(iVar, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object f(kotlinx.coroutines.flow.j<? super T> jVar, T t10, Object obj, Continuation<? super Unit> continuation) throws Throwable {
        g gVar;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i10 = gVar.f110295c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f110295c = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(continuation);
            }
        }
        Object obj2 = gVar.f110294b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = gVar.f110295c;
        if (i11 == 0) {
            ResultKt.n(obj2);
            gVar.f110293a = obj;
            gVar.f110295c = 1;
            if (jVar.emit(t10, gVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = gVar.f110293a;
            ResultKt.n(obj2);
        }
        throw new AbortFlowException(obj);
    }

    @qd.l
    public static final <T> kotlinx.coroutines.flow.i<T> g(@qd.l kotlinx.coroutines.flow.i<? extends T> iVar, int i10) {
        if (i10 > 0) {
            return new h(iVar, i10);
        }
        throw new IllegalArgumentException(y4.a("Requested element count ", i10, " should be positive").toString());
    }

    @qd.l
    public static final <T> kotlinx.coroutines.flow.i<T> h(@qd.l kotlinx.coroutines.flow.i<? extends T> iVar, @qd.l Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2) {
        return new j(iVar, function2);
    }

    @qd.l
    public static final <T, R> kotlinx.coroutines.flow.i<R> i(@qd.l kotlinx.coroutines.flow.i<? extends T> iVar, @qd.l @BuilderInference Function3<? super kotlinx.coroutines.flow.j<? super R>, ? super T, ? super Continuation<? super Boolean>, ? extends Object> function3) {
        return new l0(new l(iVar, function3, null));
    }
}