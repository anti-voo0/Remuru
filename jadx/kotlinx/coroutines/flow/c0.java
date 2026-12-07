package kotlinx.coroutines.flow;

import androidx.compose.foundation.gestures.i3;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: compiled from: Reduce.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\u001ar\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0001*\u00028\u0000*\b\u0012\u0004\u0012\u00028\u00010\u00022F\u0010\n\u001aB\b\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0003H\u0086@¢\u0006\u0004\b\u000b\u0010\f\u001ax\u0010\u0010\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\r*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u000e\u001a\u00028\u00012H\b\u0004\u0010\n\u001aB\b\u0001\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0003H\u0086H¢\u0006\u0004\b\u0010\u0010\u0011\u001a \u0010\u0012\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086@¢\u0006\u0004\b\u0012\u0010\u0013\u001a\"\u0010\u0014\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086@¢\u0006\u0004\b\u0014\u0010\u0013\u001a \u0010\u0015\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086@¢\u0006\u0004\b\u0015\u0010\u0013\u001aD\u0010\u0019\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\"\u0010\u0018\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0016H\u0086@¢\u0006\u0004\b\u0019\u0010\u001a\u001a\"\u0010\u001b\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086@¢\u0006\u0004\b\u001b\u0010\u0013\u001aF\u0010\u001c\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\"\u0010\u0018\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0016H\u0086@¢\u0006\u0004\b\u001c\u0010\u001a\u001a \u0010\u001d\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086@¢\u0006\u0004\b\u001d\u0010\u0013\u001a\"\u0010\u001e\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086@¢\u0006\u0004\b\u001e\u0010\u0013¨\u0006\u001f"}, d2 = {"S", "T", "Lkotlinx/coroutines/flow/i;", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "accumulator", "value", "Lkotlin/coroutines/Continuation;", "", "operation", "i", "(Lkotlinx/coroutines/flow/i;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "R", "initial", "acc", "e", "(Lkotlinx/coroutines/flow/i;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j", "(Lkotlinx/coroutines/flow/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "k", "a", "Lkotlin/Function2;", "", "predicate", "b", "(Lkotlinx/coroutines/flow/i;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "d", "g", "h", "kotlinx-coroutines-core"}, k = 5, mv = {2, 0, 0}, xi = 48, xs = "kotlinx/coroutines/flow/FlowKt")
@SourceDebugExtension({"SMAP\nReduce.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Reduce.kt\nkotlinx/coroutines/flow/FlowKt__ReduceKt\n+ 2 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt\n*L\n1#1,168:1\n123#2,15:169\n123#2,15:184\n123#2,15:199\n123#2,15:214\n123#2,15:229\n*S KotlinDebug\n*F\n+ 1 Reduce.kt\nkotlinx/coroutines/flow/FlowKt__ReduceKt\n*L\n68#1:169,15\n88#1:184,15\n102#1:199,15\n120#1:214,15\n133#1:229,15\n*E\n"})
final /* synthetic */ class c0 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Limit.kt */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/flow/y$b", "Lkotlinx/coroutines/flow/j;", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLimit.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt$collectWhile$collector$1\n+ 2 Reduce.kt\nkotlinx/coroutines/flow/FlowKt__ReduceKt\n*L\n1#1,130:1\n89#2,2:131\n*E\n"})
    public static final class a<T> implements kotlinx.coroutines.flow.j<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef f109453a;

        public a(Ref.ObjectRef objectRef) {
            this.f109453a = objectRef;
        }

        @Override // kotlinx.coroutines.flow.j
        public Object emit(T t10, Continuation<? super Unit> continuation) {
            this.f109453a.f108336a = t10;
            throw new AbortFlowException(this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Limit.kt */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/flow/y$b", "Lkotlinx/coroutines/flow/j;", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLimit.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt$collectWhile$collector$1\n+ 2 Reduce.kt\nkotlinx/coroutines/flow/FlowKt__ReduceKt\n*L\n1#1,130:1\n103#2,6:131\n*E\n"})
    public static final class b<T> implements kotlinx.coroutines.flow.j<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2 f109454a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef f109455b;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt$first$$inlined$collectWhile$2", f = "Reduce.kt", i = {0, 0}, l = {131}, m = "emit", n = {"this", "it"}, s = {"L$0", "L$1"})
        public static final class a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f109456a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f109457b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f109458c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            Object f109460e;

            public a(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f109457b = obj;
                this.f109458c |= Integer.MIN_VALUE;
                return b.this.emit(null, this);
            }
        }

        public b(Function2 function2, Ref.ObjectRef objectRef) {
            this.f109454a = function2;
            this.f109455b = objectRef;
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
                int i10 = aVar.f109458c;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f109458c = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(continuation);
                }
            }
            Object objInvoke = aVar.f109457b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = aVar.f109458c;
            if (i11 == 0) {
                ResultKt.n(objInvoke);
                Function2 function2 = this.f109454a;
                aVar.f109456a = this;
                aVar.f109460e = t10;
                aVar.f109458c = 1;
                objInvoke = function2.invoke(t10, aVar);
                if (objInvoke == coroutineSingletons) {
                    return coroutineSingletons;
                }
                bVar = this;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                t10 = (T) aVar.f109460e;
                bVar = (b) aVar.f109456a;
                ResultKt.n(objInvoke);
            }
            if (!((Boolean) objInvoke).booleanValue()) {
                return Unit.f107790a;
            }
            bVar.f109455b.f108336a = t10;
            throw new AbortFlowException(bVar);
        }
    }

    /* JADX INFO: compiled from: Reduce.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", i = {0, 0}, l = {org.objectweb.asm.w.f117706n3}, m = "first", n = {"result", "collector$iv"}, s = {"L$0", "L$1"})
    static final class c<T> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f109461a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f109462b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f109463c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f109464d;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f109463c = obj;
            this.f109464d |= Integer.MIN_VALUE;
            return c0.a(null, this);
        }
    }

    /* JADX INFO: compiled from: Reduce.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", i = {0, 0, 0}, l = {org.objectweb.asm.w.f117706n3}, m = "first", n = {"predicate", "result", "collector$iv"}, s = {"L$0", "L$1", "L$2"})
    static final class d<T> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f109465a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f109466b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f109467c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f109468d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f109469e;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f109468d = obj;
            this.f109469e |= Integer.MIN_VALUE;
            return c0.b(null, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Limit.kt */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/flow/y$b", "Lkotlinx/coroutines/flow/j;", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLimit.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt$collectWhile$collector$1\n+ 2 Reduce.kt\nkotlinx/coroutines/flow/FlowKt__ReduceKt\n*L\n1#1,130:1\n121#2,2:131\n*E\n"})
    public static final class e<T> implements kotlinx.coroutines.flow.j<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef f109470a;

        public e(Ref.ObjectRef objectRef) {
            this.f109470a = objectRef;
        }

        @Override // kotlinx.coroutines.flow.j
        public Object emit(T t10, Continuation<? super Unit> continuation) {
            this.f109470a.f108336a = t10;
            throw new AbortFlowException(this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Limit.kt */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/flow/y$b", "Lkotlinx/coroutines/flow/j;", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLimit.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt$collectWhile$collector$1\n+ 2 Reduce.kt\nkotlinx/coroutines/flow/FlowKt__ReduceKt\n*L\n1#1,130:1\n134#2,6:131\n*E\n"})
    public static final class f<T> implements kotlinx.coroutines.flow.j<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2 f109471a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef f109472b;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2", f = "Reduce.kt", i = {0, 0}, l = {131}, m = "emit", n = {"this", "it"}, s = {"L$0", "L$1"})
        public static final class a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f109473a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f109474b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f109475c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            Object f109477e;

            public a(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f109474b = obj;
                this.f109475c |= Integer.MIN_VALUE;
                return f.this.emit(null, this);
            }
        }

        public f(Function2 function2, Ref.ObjectRef objectRef) {
            this.f109471a = function2;
            this.f109472b = objectRef;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.j
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object emit(T t10, Continuation<? super Unit> continuation) throws Throwable {
            a aVar;
            f<T> fVar;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i10 = aVar.f109475c;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f109475c = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(continuation);
                }
            }
            Object objInvoke = aVar.f109474b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = aVar.f109475c;
            if (i11 == 0) {
                ResultKt.n(objInvoke);
                Function2 function2 = this.f109471a;
                aVar.f109473a = this;
                aVar.f109477e = t10;
                aVar.f109475c = 1;
                objInvoke = function2.invoke(t10, aVar);
                if (objInvoke == coroutineSingletons) {
                    return coroutineSingletons;
                }
                fVar = this;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                t10 = (T) aVar.f109477e;
                fVar = (f) aVar.f109473a;
                ResultKt.n(objInvoke);
            }
            if (!((Boolean) objInvoke).booleanValue()) {
                return Unit.f107790a;
            }
            fVar.f109472b.f108336a = t10;
            throw new AbortFlowException(fVar);
        }
    }

    /* JADX INFO: compiled from: Reduce.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", i = {0, 0}, l = {org.objectweb.asm.w.f117706n3}, m = "firstOrNull", n = {"result", "collector$iv"}, s = {"L$0", "L$1"})
    static final class g<T> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f109478a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f109479b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f109480c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f109481d;

        g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f109480c = obj;
            this.f109481d |= Integer.MIN_VALUE;
            return c0.c(null, this);
        }
    }

    /* JADX INFO: compiled from: Reduce.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", i = {0, 0}, l = {org.objectweb.asm.w.f117706n3}, m = "firstOrNull", n = {"result", "collector$iv"}, s = {"L$0", "L$1"})
    static final class h<T> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f109482a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f109483b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f109484c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f109485d;

        h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f109484c = obj;
            this.f109485d |= Integer.MIN_VALUE;
            return c0.d(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Reduce.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", i = {0}, l = {40}, m = "fold", n = {"accumulator"}, s = {"L$0"})
    static final class i<T, R> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f109486a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f109487b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f109488c;

        i(Continuation<? super i> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f109487b = obj;
            this.f109488c |= Integer.MIN_VALUE;
            return c0.e(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Reduce.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class j<T> implements kotlinx.coroutines.flow.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<R> f109489a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function3<R, T, Continuation<? super R>, Object> f109490b;

        /* JADX INFO: compiled from: Reduce.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt$fold$2", f = "Reduce.kt", i = {}, l = {41}, m = "emit", n = {}, s = {})
        public static final class a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f109491a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f109492b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ j<T> f109493c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f109494d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(j<? super T> jVar, Continuation<? super a> continuation) {
                super(continuation);
                this.f109493c = jVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f109492b = obj;
                this.f109494d |= Integer.MIN_VALUE;
                return this.f109493c.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public j(Ref.ObjectRef<R> objectRef, Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> function3) {
            this.f109489a = objectRef;
            this.f109490b = function3;
        }

        public final Object a(T t10, Continuation<? super Unit> continuation) {
            new a(this, continuation);
            Ref.ObjectRef<R> objectRef = this.f109489a;
            objectRef.f108336a = this.f109490b.r(objectRef.f108336a, t10, continuation);
            return Unit.f107790a;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.j
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(T t10, Continuation<? super Unit> continuation) throws Throwable {
            a aVar;
            Ref.ObjectRef objectRef;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i10 = aVar.f109494d;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f109494d = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, continuation);
                }
            }
            Object obj = aVar.f109492b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = aVar.f109494d;
            if (i11 == 0) {
                ResultKt.n(obj);
                Ref.ObjectRef objectRef2 = this.f109489a;
                Function3<R, T, Continuation<? super R>, Object> function3 = this.f109490b;
                Object obj2 = objectRef2.f108336a;
                aVar.f109491a = objectRef2;
                aVar.f109494d = 1;
                Object objR = function3.r(obj2, t10, aVar);
                if (objR == coroutineSingletons) {
                    return coroutineSingletons;
                }
                obj = objR;
                objectRef = objectRef2;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                objectRef = (Ref.ObjectRef) aVar.f109491a;
                ResultKt.n(obj);
            }
            objectRef.f108336a = obj;
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Reduce.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", i = {0}, l = {org.objectweb.asm.w.L2}, m = "last", n = {"result"}, s = {"L$0"})
    static final class k<T> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f109495a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f109496b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f109497c;

        k(Continuation<? super k> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f109496b = obj;
            this.f109497c |= Integer.MIN_VALUE;
            return c0.g(null, this);
        }
    }

    /* JADX INFO: compiled from: Reduce.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class l<T> implements kotlinx.coroutines.flow.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<Object> f109498a;

        l(Ref.ObjectRef<Object> objectRef) {
            this.f109498a = objectRef;
        }

        @Override // kotlinx.coroutines.flow.j
        public final Object emit(T t10, Continuation<? super Unit> continuation) {
            this.f109498a.f108336a = t10;
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Reduce.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", i = {0}, l = {org.objectweb.asm.w.X2}, m = "lastOrNull", n = {"result"}, s = {"L$0"})
    static final class m<T> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f109499a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f109500b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f109501c;

        m(Continuation<? super m> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f109500b = obj;
            this.f109501c |= Integer.MIN_VALUE;
            return c0.h(null, this);
        }
    }

    /* JADX INFO: compiled from: Reduce.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class n<T> implements kotlinx.coroutines.flow.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<T> f109502a;

        n(Ref.ObjectRef<T> objectRef) {
            this.f109502a = objectRef;
        }

        @Override // kotlinx.coroutines.flow.j
        public final Object emit(T t10, Continuation<? super Unit> continuation) {
            this.f109502a.f108336a = t10;
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Reduce.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", i = {0}, l = {18}, m = "reduce", n = {"accumulator"}, s = {"L$0"})
    static final class o<S, T extends S> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f109503a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f109504b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f109505c;

        o(Continuation<? super o> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f109504b = obj;
            this.f109505c |= Integer.MIN_VALUE;
            return c0.i(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Reduce.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class p<T> implements kotlinx.coroutines.flow.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<Object> f109506a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function3<S, T, Continuation<? super S>, Object> f109507b;

        /* JADX INFO: compiled from: Reduce.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt$reduce$2", f = "Reduce.kt", i = {}, l = {21}, m = "emit", n = {}, s = {})
        static final class a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f109508a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f109509b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ p<T> f109510c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f109511d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(p<? super T> pVar, Continuation<? super a> continuation) {
                super(continuation);
                this.f109510c = pVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f109509b = obj;
                this.f109511d |= Integer.MIN_VALUE;
                return this.f109510c.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        p(Ref.ObjectRef<Object> objectRef, Function3<? super S, ? super T, ? super Continuation<? super S>, ? extends Object> function3) {
            this.f109506a = objectRef;
            this.f109507b = function3;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // kotlinx.coroutines.flow.j
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(T t10, Continuation<? super Unit> continuation) throws Throwable {
            a aVar;
            Ref.ObjectRef<Object> objectRef;
            Ref.ObjectRef<Object> objectRef2;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i10 = aVar.f109511d;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f109511d = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, continuation);
                }
            }
            Object obj = aVar.f109509b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = aVar.f109511d;
            if (i11 == 0) {
                ResultKt.n(obj);
                objectRef = this.f109506a;
                Object obj2 = objectRef.f108336a;
                if (obj2 != kotlinx.coroutines.flow.internal.s.f109950a) {
                    Function3<S, T, Continuation<? super S>, Object> function3 = this.f109507b;
                    aVar.f109508a = objectRef;
                    aVar.f109511d = 1;
                    Object objR = function3.r(obj2, t10, aVar);
                    if (objR == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    obj = objR;
                    objectRef2 = objectRef;
                }
                objectRef.f108336a = t10;
                return Unit.f107790a;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef2 = (Ref.ObjectRef) aVar.f109508a;
            ResultKt.n(obj);
            Object obj3 = obj;
            objectRef = objectRef2;
            t10 = (T) obj3;
            objectRef.f108336a = t10;
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Reduce.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", i = {0}, l = {53}, m = "single", n = {"result"}, s = {"L$0"})
    static final class q<T> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f109512a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f109513b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f109514c;

        q(Continuation<? super q> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f109513b = obj;
            this.f109514c |= Integer.MIN_VALUE;
            return c0.j(null, this);
        }
    }

    /* JADX INFO: compiled from: Reduce.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nReduce.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Reduce.kt\nkotlinx/coroutines/flow/FlowKt__ReduceKt$single$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,168:1\n1#2:169\n*E\n"})
    static final class r<T> implements kotlinx.coroutines.flow.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<Object> f109515a;

        r(Ref.ObjectRef<Object> objectRef) {
            this.f109515a = objectRef;
        }

        @Override // kotlinx.coroutines.flow.j
        public final Object emit(T t10, Continuation<? super Unit> continuation) {
            Ref.ObjectRef<Object> objectRef = this.f109515a;
            if (objectRef.f108336a != kotlinx.coroutines.flow.internal.s.f109950a) {
                throw new IllegalArgumentException("Flow has more than one element");
            }
            objectRef.f108336a = t10;
            return Unit.f107790a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Limit.kt */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/flow/y$b", "Lkotlinx/coroutines/flow/j;", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLimit.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt$collectWhile$collector$1\n+ 2 Reduce.kt\nkotlinx/coroutines/flow/FlowKt__ReduceKt\n*L\n1#1,130:1\n70#2,8:131\n*E\n"})
    public static final class s<T> implements kotlinx.coroutines.flow.j<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef f109516a;

        public s(Ref.ObjectRef objectRef) {
            this.f109516a = objectRef;
        }

        @Override // kotlinx.coroutines.flow.j
        public Object emit(T t10, Continuation<? super Unit> continuation) {
            Ref.ObjectRef objectRef = this.f109516a;
            Object obj = objectRef.f108336a;
            kotlinx.coroutines.internal.x0 x0Var = kotlinx.coroutines.flow.internal.s.f109950a;
            if (obj == x0Var) {
                objectRef.f108336a = t10;
                return Unit.f107790a;
            }
            objectRef.f108336a = x0Var;
            throw new AbortFlowException(this);
        }
    }

    /* JADX INFO: compiled from: Reduce.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", i = {0, 0}, l = {org.objectweb.asm.w.f117706n3}, m = "singleOrNull", n = {"result", "collector$iv"}, s = {"L$0", "L$1"})
    static final class t<T> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f109517a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f109518b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f109519c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f109520d;

        t(Continuation<? super t> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f109519c = obj;
            this.f109520d |= Integer.MIN_VALUE;
            return c0.k(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object a(@qd.l kotlinx.coroutines.flow.i<? extends T> iVar, @qd.l Continuation<? super T> continuation) throws Throwable {
        c cVar;
        Ref.ObjectRef objectRef;
        AbortFlowException e10;
        kotlinx.coroutines.flow.j<? super Object> jVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i10 = cVar.f109464d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f109464d = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        }
        Object obj = cVar.f109463c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = cVar.f109464d;
        if (i11 == 0) {
            Ref.ObjectRef objectRefA = i3.a(obj);
            objectRefA.f108336a = kotlinx.coroutines.flow.internal.s.f109950a;
            kotlinx.coroutines.flow.j<? super Object> aVar = new a<>(objectRefA);
            try {
                cVar.f109461a = objectRefA;
                cVar.f109462b = aVar;
                cVar.f109464d = 1;
                if (iVar.collect(aVar, cVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                objectRef = objectRefA;
            } catch (AbortFlowException e11) {
                objectRef = objectRefA;
                e10 = e11;
                jVar = aVar;
                if (e10.f109814a != jVar) {
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jVar = (a) cVar.f109462b;
            objectRef = (Ref.ObjectRef) cVar.f109461a;
            try {
                ResultKt.n(obj);
            } catch (AbortFlowException e12) {
                e10 = e12;
                if (e10.f109814a != jVar) {
                    throw e10;
                }
            }
        }
        Object obj2 = objectRef.f108336a;
        if (obj2 != kotlinx.coroutines.flow.internal.s.f109950a) {
            return obj2;
        }
        throw new NoSuchElementException("Expected at least one element");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object b(@qd.l kotlinx.coroutines.flow.i<? extends T> iVar, @qd.l Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2, @qd.l Continuation<? super T> continuation) throws Throwable {
        d dVar;
        Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function22;
        Ref.ObjectRef objectRef;
        AbortFlowException e10;
        kotlinx.coroutines.flow.j<? super Object> jVar;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i10 = dVar.f109469e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f109469e = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        }
        Object obj = dVar.f109468d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = dVar.f109469e;
        if (i11 == 0) {
            Ref.ObjectRef objectRefA = i3.a(obj);
            objectRefA.f108336a = kotlinx.coroutines.flow.internal.s.f109950a;
            kotlinx.coroutines.flow.j<? super Object> bVar = new b<>(function2, objectRefA);
            try {
                dVar.f109465a = function2;
                dVar.f109466b = objectRefA;
                dVar.f109467c = bVar;
                dVar.f109469e = 1;
                if (iVar.collect(bVar, dVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                function22 = function2;
                objectRef = objectRefA;
            } catch (AbortFlowException e11) {
                function22 = function2;
                objectRef = objectRefA;
                e10 = e11;
                jVar = bVar;
                if (e10.f109814a != jVar) {
                    throw e10;
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jVar = (b) dVar.f109467c;
            objectRef = (Ref.ObjectRef) dVar.f109466b;
            function22 = (Function2) dVar.f109465a;
            try {
                ResultKt.n(obj);
            } catch (AbortFlowException e12) {
                e10 = e12;
                if (e10.f109814a != jVar) {
                }
            }
        }
        Object obj2 = objectRef.f108336a;
        if (obj2 != kotlinx.coroutines.flow.internal.s.f109950a) {
            return obj2;
        }
        throw new NoSuchElementException("Expected at least one element matching the predicate " + function22);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object c(@qd.l kotlinx.coroutines.flow.i<? extends T> iVar, @qd.l Continuation<? super T> continuation) throws Throwable {
        g gVar;
        Ref.ObjectRef objectRef;
        AbortFlowException e10;
        kotlinx.coroutines.flow.j<? super Object> jVar;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i10 = gVar.f109481d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f109481d = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(continuation);
            }
        }
        Object obj = gVar.f109480c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = gVar.f109481d;
        if (i11 == 0) {
            Ref.ObjectRef objectRefA = i3.a(obj);
            kotlinx.coroutines.flow.j<? super Object> eVar = new e<>(objectRefA);
            try {
                gVar.f109478a = objectRefA;
                gVar.f109479b = eVar;
                gVar.f109481d = 1;
                if (iVar.collect(eVar, gVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                objectRef = objectRefA;
            } catch (AbortFlowException e11) {
                objectRef = objectRefA;
                e10 = e11;
                jVar = eVar;
                if (e10.f109814a != jVar) {
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jVar = (e) gVar.f109479b;
            objectRef = (Ref.ObjectRef) gVar.f109478a;
            try {
                ResultKt.n(obj);
            } catch (AbortFlowException e12) {
                e10 = e12;
                if (e10.f109814a != jVar) {
                    throw e10;
                }
            }
        }
        return objectRef.f108336a;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object d(@qd.l kotlinx.coroutines.flow.i<? extends T> iVar, @qd.l Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2, @qd.l Continuation<? super T> continuation) throws Throwable {
        h hVar;
        Ref.ObjectRef objectRef;
        AbortFlowException e10;
        kotlinx.coroutines.flow.j<? super Object> jVar;
        if (continuation instanceof h) {
            hVar = (h) continuation;
            int i10 = hVar.f109485d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hVar.f109485d = i10 - Integer.MIN_VALUE;
            } else {
                hVar = new h(continuation);
            }
        }
        Object obj = hVar.f109484c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = hVar.f109485d;
        if (i11 == 0) {
            Ref.ObjectRef objectRefA = i3.a(obj);
            kotlinx.coroutines.flow.j<? super Object> fVar = new f<>(function2, objectRefA);
            try {
                hVar.f109482a = objectRefA;
                hVar.f109483b = fVar;
                hVar.f109485d = 1;
                if (iVar.collect(fVar, hVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                objectRef = objectRefA;
            } catch (AbortFlowException e11) {
                objectRef = objectRefA;
                e10 = e11;
                jVar = fVar;
                if (e10.f109814a != jVar) {
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jVar = (f) hVar.f109483b;
            objectRef = (Ref.ObjectRef) hVar.f109482a;
            try {
                ResultKt.n(obj);
            } catch (AbortFlowException e12) {
                e10 = e12;
                if (e10.f109814a != jVar) {
                    throw e10;
                }
            }
        }
        return objectRef.f108336a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T, R> Object e(@qd.l kotlinx.coroutines.flow.i<? extends T> iVar, R r10, @qd.l Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> function3, @qd.l Continuation<? super R> continuation) throws Throwable {
        i iVar2;
        Ref.ObjectRef objectRef;
        if (continuation instanceof i) {
            iVar2 = (i) continuation;
            int i10 = iVar2.f109488c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                iVar2.f109488c = i10 - Integer.MIN_VALUE;
            } else {
                iVar2 = new i(continuation);
            }
        }
        Object obj = iVar2.f109487b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = iVar2.f109488c;
        if (i11 == 0) {
            Ref.ObjectRef objectRefA = i3.a(obj);
            objectRefA.f108336a = r10;
            kotlinx.coroutines.flow.j<? super Object> jVar = new j<>(objectRefA, function3);
            iVar2.f109486a = objectRefA;
            iVar2.f109488c = 1;
            if (iVar.collect(jVar, iVar2) == coroutineSingletons) {
                return coroutineSingletons;
            }
            objectRef = objectRefA;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) iVar2.f109486a;
            ResultKt.n(obj);
        }
        return objectRef.f108336a;
    }

    private static final <T, R> Object f(kotlinx.coroutines.flow.i<? extends T> iVar, R r10, Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> function3, Continuation<? super R> continuation) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f108336a = r10;
        iVar.collect(new j(objectRef, function3), continuation);
        return objectRef.f108336a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object g(@qd.l kotlinx.coroutines.flow.i<? extends T> iVar, @qd.l Continuation<? super T> continuation) throws Throwable {
        k kVar;
        Ref.ObjectRef objectRef;
        if (continuation instanceof k) {
            kVar = (k) continuation;
            int i10 = kVar.f109497c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                kVar.f109497c = i10 - Integer.MIN_VALUE;
            } else {
                kVar = new k(continuation);
            }
        }
        Object obj = kVar.f109496b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = kVar.f109497c;
        if (i11 == 0) {
            Ref.ObjectRef objectRefA = i3.a(obj);
            objectRefA.f108336a = kotlinx.coroutines.flow.internal.s.f109950a;
            kotlinx.coroutines.flow.j<? super Object> lVar = new l<>(objectRefA);
            kVar.f109495a = objectRefA;
            kVar.f109497c = 1;
            if (iVar.collect(lVar, kVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
            objectRef = objectRefA;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) kVar.f109495a;
            ResultKt.n(obj);
        }
        Object obj2 = objectRef.f108336a;
        if (obj2 != kotlinx.coroutines.flow.internal.s.f109950a) {
            return obj2;
        }
        throw new NoSuchElementException("Expected at least one element");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object h(@qd.l kotlinx.coroutines.flow.i<? extends T> iVar, @qd.l Continuation<? super T> continuation) throws Throwable {
        m mVar;
        Ref.ObjectRef objectRef;
        if (continuation instanceof m) {
            mVar = (m) continuation;
            int i10 = mVar.f109501c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mVar.f109501c = i10 - Integer.MIN_VALUE;
            } else {
                mVar = new m(continuation);
            }
        }
        Object obj = mVar.f109500b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = mVar.f109501c;
        if (i11 == 0) {
            Ref.ObjectRef objectRefA = i3.a(obj);
            kotlinx.coroutines.flow.j<? super Object> nVar = new n<>(objectRefA);
            mVar.f109499a = objectRefA;
            mVar.f109501c = 1;
            if (iVar.collect(nVar, mVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
            objectRef = objectRefA;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) mVar.f109499a;
            ResultKt.n(obj);
        }
        return objectRef.f108336a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <S, T extends S> Object i(@qd.l kotlinx.coroutines.flow.i<? extends T> iVar, @qd.l Function3<? super S, ? super T, ? super Continuation<? super S>, ? extends Object> function3, @qd.l Continuation<? super S> continuation) throws Throwable {
        o oVar;
        Ref.ObjectRef objectRef;
        if (continuation instanceof o) {
            oVar = (o) continuation;
            int i10 = oVar.f109505c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                oVar.f109505c = i10 - Integer.MIN_VALUE;
            } else {
                oVar = new o(continuation);
            }
        }
        Object obj = oVar.f109504b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = oVar.f109505c;
        if (i11 == 0) {
            Ref.ObjectRef objectRefA = i3.a(obj);
            objectRefA.f108336a = kotlinx.coroutines.flow.internal.s.f109950a;
            kotlinx.coroutines.flow.j<? super Object> pVar = new p<>(objectRefA, function3);
            oVar.f109503a = objectRefA;
            oVar.f109505c = 1;
            if (iVar.collect(pVar, oVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
            objectRef = objectRefA;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) oVar.f109503a;
            ResultKt.n(obj);
        }
        Object obj2 = objectRef.f108336a;
        if (obj2 != kotlinx.coroutines.flow.internal.s.f109950a) {
            return obj2;
        }
        throw new NoSuchElementException("Empty flow can't be reduced");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object j(@qd.l kotlinx.coroutines.flow.i<? extends T> iVar, @qd.l Continuation<? super T> continuation) throws Throwable {
        q qVar;
        Ref.ObjectRef objectRef;
        if (continuation instanceof q) {
            qVar = (q) continuation;
            int i10 = qVar.f109514c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                qVar.f109514c = i10 - Integer.MIN_VALUE;
            } else {
                qVar = new q(continuation);
            }
        }
        Object obj = qVar.f109513b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = qVar.f109514c;
        if (i11 == 0) {
            Ref.ObjectRef objectRefA = i3.a(obj);
            objectRefA.f108336a = kotlinx.coroutines.flow.internal.s.f109950a;
            kotlinx.coroutines.flow.j<? super Object> rVar = new r<>(objectRefA);
            qVar.f109512a = objectRefA;
            qVar.f109514c = 1;
            if (iVar.collect(rVar, qVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
            objectRef = objectRefA;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) qVar.f109512a;
            ResultKt.n(obj);
        }
        Object obj2 = objectRef.f108336a;
        if (obj2 != kotlinx.coroutines.flow.internal.s.f109950a) {
            return obj2;
        }
        throw new NoSuchElementException("Flow is empty");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object k(@qd.l kotlinx.coroutines.flow.i<? extends T> iVar, @qd.l Continuation<? super T> continuation) throws Throwable {
        t tVar;
        Ref.ObjectRef objectRef;
        AbortFlowException e10;
        kotlinx.coroutines.flow.j<? super Object> jVar;
        if (continuation instanceof t) {
            tVar = (t) continuation;
            int i10 = tVar.f109520d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                tVar.f109520d = i10 - Integer.MIN_VALUE;
            } else {
                tVar = new t(continuation);
            }
        }
        Object obj = tVar.f109519c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = tVar.f109520d;
        if (i11 == 0) {
            Ref.ObjectRef objectRefA = i3.a(obj);
            objectRefA.f108336a = kotlinx.coroutines.flow.internal.s.f109950a;
            kotlinx.coroutines.flow.j<? super Object> sVar = new s<>(objectRefA);
            try {
                tVar.f109517a = objectRefA;
                tVar.f109518b = sVar;
                tVar.f109520d = 1;
                if (iVar.collect(sVar, tVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                objectRef = objectRefA;
            } catch (AbortFlowException e11) {
                objectRef = objectRefA;
                e10 = e11;
                jVar = sVar;
                if (e10.f109814a != jVar) {
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jVar = (s) tVar.f109518b;
            objectRef = (Ref.ObjectRef) tVar.f109517a;
            try {
                ResultKt.n(obj);
            } catch (AbortFlowException e12) {
                e10 = e12;
                if (e10.f109814a != jVar) {
                    throw e10;
                }
            }
        }
        Object obj2 = objectRef.f108336a;
        if (obj2 == kotlinx.coroutines.flow.internal.s.f109950a) {
            return null;
        }
        return obj2;
    }
}