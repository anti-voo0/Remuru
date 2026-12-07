package kotlinx.coroutines.flow;

import androidx.compose.foundation.gestures.i3;
import java.util.concurrent.CancellationException;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.m2;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: Errors.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000P\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u001ag\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012B\u0010\f\u001a>\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0002¢\u0006\u0002\b\u000b¢\u0006\u0004\b\r\u0010\u000e\u001ab\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\b\u0002\u0010\u0010\u001a\u00020\u000f23\b\u0002\u0010\u0013\u001a-\b\u0001\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0011¢\u0006\u0004\b\u0014\u0010\u0015\u001a|\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012W\u0010\u0013\u001aS\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0016¢\u0006\u0002\b\u000b¢\u0006\u0004\b\u0018\u0010\u0019\u001a0\u0010\u001b\u001a\u0004\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0080@¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001b\u0010\u001f\u001a\u00020\u0012*\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 \u001a\u001d\u0010\"\u001a\u00020\u0012*\u00020\u00042\b\u0010!\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\"\u0010#¨\u0006$"}, d2 = {"T", "Lkotlinx/coroutines/flow/i;", "Lkotlin/Function3;", "Lkotlinx/coroutines/flow/j;", "", "Lkotlin/ParameterName;", "name", "cause", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "action", "a", "(Lkotlinx/coroutines/flow/i;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/i;", "", "retries", "Lkotlin/Function2;", "", "predicate", "e", "(Lkotlinx/coroutines/flow/i;JLkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/i;", "Lkotlin/Function4;", "attempt", "g", "(Lkotlinx/coroutines/flow/i;Lkotlin/jvm/functions/Function4;)Lkotlinx/coroutines/flow/i;", "collector", "b", "(Lkotlinx/coroutines/flow/i;Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "c", "(Ljava/lang/Throwable;Lkotlin/coroutines/CoroutineContext;)Z", "other", "d", "(Ljava/lang/Throwable;Ljava/lang/Throwable;)Z", "kotlinx-coroutines-core"}, k = 5, mv = {2, 0, 0}, xi = 48, xs = "kotlinx/coroutines/flow/FlowKt")
@SourceDebugExtension({"SMAP\nErrors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Errors.kt\nkotlinx/coroutines/flow/FlowKt__ErrorsKt\n+ 2 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n*L\n1#1,220:1\n105#2:221\n105#2:223\n1#3:222\n159#4:224\n*S KotlinDebug\n*F\n+ 1 Errors.kt\nkotlinx/coroutines/flow/FlowKt__ErrorsKt\n*L\n54#1:221\n128#1:223\n217#1:224\n*E\n"})
public final /* synthetic */ class x {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/flow/internal/x$a", "Lkotlinx/coroutines/flow/i;", "Lkotlinx/coroutines/flow/j;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Errors.kt\nkotlinx/coroutines/flow/FlowKt__ErrorsKt\n*L\n1#1,108:1\n55#2,3:109\n*E\n"})
    public static final class a<T> implements i<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f110235a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function3 f110236b;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.x$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1", f = "Errors.kt", i = {0, 0}, l = {109, org.objectweb.asm.w.W1}, m = "collect", n = {"this", "$this$catch_u24lambda_u240"}, s = {"L$0", "L$1"})
        public static final class C1196a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            /* synthetic */ Object f110237a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f110238b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            Object f110240d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            Object f110241e;

            public C1196a(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f110237a = obj;
                this.f110238b |= Integer.MIN_VALUE;
                return a.this.collect(null, this);
            }
        }

        public a(i iVar, Function3 function3) {
            this.f110235a = iVar;
            this.f110236b = function3;
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x0062, code lost:
        
            if (r2.r(r6, r7, r0) == r1) goto L24;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.i
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object collect(j<? super T> jVar, Continuation<? super Unit> continuation) throws Throwable {
            C1196a c1196a;
            a<T> aVar;
            if (continuation instanceof C1196a) {
                c1196a = (C1196a) continuation;
                int i10 = c1196a.f110238b;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c1196a.f110238b = i10 - Integer.MIN_VALUE;
                } else {
                    c1196a = new C1196a(continuation);
                }
            }
            Object objB = c1196a.f110237a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = c1196a.f110238b;
            if (i11 == 0) {
                ResultKt.n(objB);
                i iVar = this.f110235a;
                c1196a.f110240d = this;
                c1196a.f110241e = jVar;
                c1196a.f110238b = 1;
                objB = x.b(iVar, jVar, c1196a);
                if (objB != coroutineSingletons) {
                    aVar = this;
                }
                return coroutineSingletons;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(objB);
                return Unit.f107790a;
            }
            jVar = (j) c1196a.f110241e;
            aVar = (a) c1196a.f110240d;
            ResultKt.n(objB);
            Throwable th = (Throwable) objB;
            if (th != null) {
                Function3 function3 = aVar.f110236b;
                c1196a.f110240d = null;
                c1196a.f110241e = null;
                c1196a.f110238b = 2;
            }
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Errors.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt", f = "Errors.kt", i = {0}, l = {152}, m = "catchImpl", n = {"fromDownstream"}, s = {"L$0"})
    static final class b<T> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f110242a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f110243b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f110244c;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f110243b = obj;
            this.f110244c |= Integer.MIN_VALUE;
            return x.b(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Errors.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c<T> implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ j<T> f110245a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<Throwable> f110246b;

        /* JADX INFO: compiled from: Errors.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$catchImpl$2", f = "Errors.kt", i = {0}, l = {org.objectweb.asm.w.O2}, m = "emit", n = {"this"}, s = {"L$0"})
        static final class a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f110247a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f110248b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ c<T> f110249c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f110250d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(c<? super T> cVar, Continuation<? super a> continuation) {
                super(continuation);
                this.f110249c = cVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f110248b = obj;
                this.f110250d |= Integer.MIN_VALUE;
                return this.f110249c.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        c(j<? super T> jVar, Ref.ObjectRef<Throwable> objectRef) {
            this.f110245a = jVar;
            this.f110246b = objectRef;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.j
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(T t10, Continuation<? super Unit> continuation) throws Throwable {
            a aVar;
            c<T> cVar;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i10 = aVar.f110250d;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f110250d = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, continuation);
                }
            }
            Object obj = aVar.f110248b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = aVar.f110250d;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cVar = (c) aVar.f110247a;
                try {
                    ResultKt.n(obj);
                    return Unit.f107790a;
                } catch (Throwable 
                /*  JADX ERROR: Method code generation error
                    java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getCodeVar()" because "ssaVar" is null
                    */
                /*
                    this = this;
                    boolean r0 = r6 instanceof kotlinx.coroutines.flow.x.c.a
                    if (r0 == 0) goto L13
                    r0 = r6
                    kotlinx.coroutines.flow.x$c$a r0 = (kotlinx.coroutines.flow.x.c.a) r0
                    int r1 = r0.f110250d
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f110250d = r1
                    goto L18
                L13:
                    kotlinx.coroutines.flow.x$c$a r0 = new kotlinx.coroutines.flow.x$c$a
                    r0.<init>(r4, r6)
                L18:
                    java.lang.Object r6 = r0.f110248b
                    kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                    int r2 = r0.f110250d
                    r3 = 1
                    if (r2 == 0) goto L35
                    if (r2 != r3) goto L2d
                    java.lang.Object r5 = r0.f110247a
                    kotlinx.coroutines.flow.x$c r5 = (kotlinx.coroutines.flow.x.c) r5
                    kotlin.ResultKt.n(r6)     // Catch: java.lang.Throwable -> L2b
                    goto L45
                L2b:
                    r6 = move-exception
                    goto L4a
                L2d:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L35:
                    kotlin.ResultKt.n(r6)
                    kotlinx.coroutines.flow.j<T> r6 = r4.f110245a     // Catch: java.lang.Throwable -> L48
                    r0.f110247a = r4     // Catch: java.lang.Throwable -> L48
                    r0.f110250d = r3     // Catch: java.lang.Throwable -> L48
                    java.lang.Object r5 = r6.emit(r5, r0)     // Catch: java.lang.Throwable -> L48
                    if (r5 != r1) goto L45
                    return r1
                L45:
                    kotlin.Unit r5 = kotlin.Unit.f107790a
                    return r5
                L48:
                    r6 = move-exception
                    r5 = r4
                L4a:
                    kotlin.jvm.internal.Ref$ObjectRef<java.lang.Throwable> r5 = r5.f110246b
                    r5.f108336a = r6
                    throw r6
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.x.c.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX INFO: compiled from: Errors.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0015\u0010\u0002\u001a\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006H\n"}, d2 = {"<anonymous>", "", "it", "", "Lkotlin/ParameterName;", "name", "cause"}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$retry$1", f = "Errors.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class d extends SuspendLambda implements Function2<Throwable, Continuation<? super Boolean>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f110251a;

            d(Continuation<? super d> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new d(2, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Throwable th, Continuation<? super Boolean> continuation) {
                j(th, continuation);
                return Boolean.TRUE;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.f110251a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return Boolean.TRUE;
            }

            public final Object j(Throwable th, Continuation<? super Boolean> continuation) {
                ((d) create(th, continuation)).invokeSuspend(Unit.f107790a);
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: compiled from: Errors.kt */
        @Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\t\u001a\u00020\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0015\u0010\u0005\u001a\u00110\u0002¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u00052\u0015\u0010\u0007\u001a\u00110\u0006¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0007H\n¢\u0006\u0004\b\t\u0010\n"}, d2 = {"T", "Lkotlinx/coroutines/flow/j;", "", "Lkotlin/ParameterName;", "name", "cause", "", "attempt", "", "<anonymous>", "(Lkotlinx/coroutines/flow/j;Ljava/lang/Throwable;J)Z"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$retry$3", f = "Errors.kt", i = {}, l = {org.objectweb.asm.w.D1}, m = "invokeSuspend", n = {}, s = {})
        static final class e<T> extends SuspendLambda implements Function4<j<? super T>, Throwable, Long, Continuation<? super Boolean>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f110252a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f110253b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            /* synthetic */ long f110254c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ long f110255d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Function2<Throwable, Continuation<? super Boolean>, Object> f110256e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            e(long j10, Function2<? super Throwable, ? super Continuation<? super Boolean>, ? extends Object> function2, Continuation<? super e> continuation) {
                super(4, continuation);
                this.f110255d = j10;
                this.f110256e = function2;
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Object H(Object obj, Throwable th, Long l10, Continuation<? super Boolean> continuation) {
                return j((j) obj, th, l10.longValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f110252a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    Throwable th = (Throwable) this.f110253b;
                    if (this.f110254c < this.f110255d) {
                        Function2<Throwable, Continuation<? super Boolean>, Object> function2 = this.f110256e;
                        this.f110252a = 1;
                        obj = function2.invoke(th, this);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                    return Boolean.valueOf(z);
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                boolean z10 = ((Boolean) obj).booleanValue();
                return Boolean.valueOf(z10);
            }

            public final Object j(j<? super T> jVar, Throwable th, long j10, Continuation<? super Boolean> continuation) {
                e eVar = new e(this.f110255d, this.f110256e, continuation);
                eVar.f110253b = th;
                eVar.f110254c = j10;
                return eVar.invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: compiled from: SafeCollector.common.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/flow/internal/x$a", "Lkotlinx/coroutines/flow/i;", "Lkotlinx/coroutines/flow/j;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Errors.kt\nkotlinx/coroutines/flow/FlowKt__ErrorsKt\n*L\n1#1,108:1\n129#2,15:109\n*E\n"})
        public static final class f<T> implements i<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ i f110257a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function4 f110258b;

            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1", f = "Errors.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {org.objectweb.asm.w.Z1, org.objectweb.asm.w.f117645b2}, m = "collect", n = {"this", "$this$retryWhen_u24lambda_u242", "attempt", "shallRetry", "this", "$this$retryWhen_u24lambda_u242", "cause", "attempt"}, s = {"L$0", "L$1", "J$0", "I$0", "L$0", "L$1", "L$2", "J$0"})
            public static final class a extends ContinuationImpl {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f110259a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f110260b;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                Object f110262d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                Object f110263e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                Object f110264f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                long f110265g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                int f110266h;

                public a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f110259a = obj;
                    this.f110260b |= Integer.MIN_VALUE;
                    return f.this.collect(null, this);
                }
            }

            public f(i iVar, Function4 function4) {
                this.f110257a = iVar;
                this.f110258b = function4;
            }

            /* JADX WARN: Removed duplicated region for block: B:20:0x006d  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x0076  */
            /* JADX WARN: Removed duplicated region for block: B:29:0x0099  */
            /* JADX WARN: Removed duplicated region for block: B:31:0x009f  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x00a2  */
            /* JADX WARN: Removed duplicated region for block: B:35:0x00a5  */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0074 -> B:30:0x009d). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x008e -> B:27:0x0091). Please report as a decompilation issue!!! */
            @Override // kotlinx.coroutines.flow.i
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public Object collect(j<? super T> jVar, Continuation<? super Unit> continuation) throws Throwable {
                a aVar;
                long j10;
                f<T> fVar;
                int i10;
                f<T> fVar2;
                j<? super T> jVar2;
                Throwable th;
                Object objB;
                if (continuation instanceof a) {
                    aVar = (a) continuation;
                    int i11 = aVar.f110260b;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        aVar.f110260b = i11 - Integer.MIN_VALUE;
                    } else {
                        aVar = new a(continuation);
                    }
                }
                Object obj = aVar.f110259a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i12 = aVar.f110260b;
                if (i12 == 0) {
                    ResultKt.n(obj);
                    j10 = 0;
                    fVar = this;
                    i iVar = fVar.f110257a;
                    aVar.f110262d = fVar;
                    aVar.f110263e = jVar;
                    aVar.f110264f = null;
                    aVar.f110265g = j10;
                    aVar.f110266h = 0;
                    aVar.f110260b = 1;
                    objB = x.b(iVar, jVar, aVar);
                    if (objB != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
                if (i12 == 1) {
                    i10 = aVar.f110266h;
                    j10 = aVar.f110265g;
                    jVar2 = (j) aVar.f110263e;
                    fVar2 = (f) aVar.f110262d;
                    ResultKt.n(obj);
                    th = (Throwable) obj;
                    if (th != null) {
                    }
                    fVar = fVar2;
                    if (i10 == 0) {
                    }
                } else {
                    if (i12 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j10 = aVar.f110265g;
                    Throwable th2 = (Throwable) aVar.f110264f;
                    jVar2 = (j) aVar.f110263e;
                    fVar2 = (f) aVar.f110262d;
                    ResultKt.n(obj);
                    if (!((Boolean) obj).booleanValue()) {
                        j10++;
                        i10 = 1;
                        fVar = fVar2;
                        if (i10 == 0) {
                            return Unit.f107790a;
                        }
                        jVar = jVar2;
                        i iVar2 = fVar.f110257a;
                        aVar.f110262d = fVar;
                        aVar.f110263e = jVar;
                        aVar.f110264f = null;
                        aVar.f110265g = j10;
                        aVar.f110266h = 0;
                        aVar.f110260b = 1;
                        objB = x.b(iVar2, jVar, aVar);
                        if (objB != coroutineSingletons) {
                            jVar2 = jVar;
                            i10 = 0;
                            fVar2 = fVar;
                            obj = objB;
                            th = (Throwable) obj;
                            if (th != null) {
                                Function4 function4 = fVar2.f110258b;
                                Long l10 = new Long(j10);
                                aVar.f110262d = fVar2;
                                aVar.f110263e = jVar2;
                                aVar.f110264f = th;
                                aVar.f110265g = j10;
                                aVar.f110260b = 2;
                                Object objH = function4.H(jVar2, th, l10, aVar);
                                if (objH != coroutineSingletons) {
                                    obj = objH;
                                    th2 = th;
                                    if (!((Boolean) obj).booleanValue()) {
                                        throw th2;
                                    }
                                }
                            }
                            fVar = fVar2;
                            if (i10 == 0) {
                            }
                        }
                        return coroutineSingletons;
                    }
                }
            }
        }

        @qd.l
        public static final <T> i<T> a(@qd.l i<? extends T> iVar, @qd.l Function3<? super j<? super T>, ? super Throwable, ? super Continuation<? super Unit>, ? extends Object> function3) {
            return new a(iVar, function3);
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @qd.m
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static final <T> Object b(@qd.l i<? extends T> iVar, @qd.l j<? super T> jVar, @qd.l Continuation<? super Throwable> continuation) throws Throwable {
            b bVar;
            Ref.ObjectRef objectRef;
            if (continuation instanceof b) {
                bVar = (b) continuation;
                int i10 = bVar.f110244c;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    bVar.f110244c = i10 - Integer.MIN_VALUE;
                } else {
                    bVar = new b(continuation);
                }
            }
            Object obj = bVar.f110243b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = bVar.f110244c;
            if (i11 == 0) {
                Ref.ObjectRef objectRefA = i3.a(obj);
                try {
                    j<? super Object> cVar = new c<>(jVar, objectRefA);
                    bVar.f110242a = objectRefA;
                    bVar.f110244c = 1;
                    if (iVar.collect(cVar, bVar) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    return null;
                } catch (Throwable th) {
                    th = th;
                    objectRef = objectRefA;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                objectRef = (Ref.ObjectRef) bVar.f110242a;
                try {
                    ResultKt.n(obj);
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            Throwable th3 = (Throwable) objectRef.f108336a;
            if (d(th, th3) || c(th, bVar.getContext())) {
                throw th;
            }
            if (th3 == null) {
                return th;
            }
            if (th instanceof CancellationException) {
                ExceptionsKt.a(th3, th);
                throw th3;
            }
            ExceptionsKt.a(th, th3);
            throw th;
        }

        private static final boolean c(Throwable th, CoroutineContext coroutineContext) {
            m2 m2Var = (m2) coroutineContext.e(m2.Z1);
            if (m2Var == null || !m2Var.isCancelled()) {
                return false;
            }
            return d(th, m2Var.f0());
        }

        private static final boolean d(Throwable th, Throwable th2) {
            return th2 != null && th2.equals(th);
        }

        @qd.l
        public static final <T> i<T> e(@qd.l i<? extends T> iVar, long j10, @qd.l Function2<? super Throwable, ? super Continuation<? super Boolean>, ? extends Object> function2) {
            if (j10 > 0) {
                return new f(iVar, new e(j10, function2, null));
            }
            throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("Expected positive amount of retries, but had ", j10).toString());
        }

        public static i f(i iVar, long j10, Function2 function2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = Long.MAX_VALUE;
            }
            if ((i10 & 2) != 0) {
                function2 = new d(2, null);
            }
            return e(iVar, j10, function2);
        }

        @qd.l
        public static final <T> i<T> g(@qd.l i<? extends T> iVar, @qd.l Function4<? super j<? super T>, ? super Throwable, ? super Long, ? super Continuation<? super Boolean>, ? extends Object> function4) {
            return new f(iVar, function4);
        }
    }