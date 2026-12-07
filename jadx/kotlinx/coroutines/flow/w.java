package kotlinx.coroutines.flow;

import kotlin.BuilderInference;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.PublishedApi;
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

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: Emitters.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\b\u001ar\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022D\b\u0005\u0010\f\u001a>\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0003¢\u0006\u0002\b\u000bH\u0086\b¢\u0006\u0004\b\r\u0010\u000e\u001ar\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022D\b\u0005\u0010\f\u001a>\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0003¢\u0006\u0002\b\u000bH\u0081\b¢\u0006\u0004\b\u000f\u0010\u000e\u001aR\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022-\u0010\u0011\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0010¢\u0006\u0002\b\u000b¢\u0006\u0004\b\u0012\u0010\u0013\u001ai\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022D\u0010\u0011\u001a@\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0015\u0012\u0013\u0018\u00010\u0014¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0003¢\u0006\u0002\b\u000b¢\u0006\u0004\b\u0016\u0010\u000e\u001aR\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022-\u0010\u0011\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0010¢\u0006\u0002\b\u000b¢\u0006\u0004\b\u0017\u0010\u0013\u001a\u0017\u0010\u0018\u001a\u00020\t*\u0006\u0012\u0002\b\u00030\u0004H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001ap\u0010\u001a\u001a\u00020\t\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00042D\u0010\u0011\u001a@\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0015\u0012\u0013\u0018\u00010\u0014¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0003¢\u0006\u0002\b\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0082@¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"T", "R", "Lkotlinx/coroutines/flow/i;", "Lkotlin/Function3;", "Lkotlinx/coroutines/flow/j;", "Lkotlin/ParameterName;", "name", "value", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "transform", "g", "(Lkotlinx/coroutines/flow/i;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/i;", "h", "Lkotlin/Function2;", "action", "f", "(Lkotlinx/coroutines/flow/i;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/i;", "", "cause", "d", "e", "b", "(Lkotlinx/coroutines/flow/j;)V", "c", "(Lkotlinx/coroutines/flow/j;Lkotlin/jvm/functions/Function3;Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 5, mv = {2, 0, 0}, xi = 48, xs = "kotlinx/coroutines/flow/FlowKt")
@SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 2 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,218:1\n105#2:219\n105#2:220\n105#2:221\n105#2:222\n*S KotlinDebug\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n46#1:219\n72#1:220\n142#1:221\n177#1:222\n*E\n"})
public final /* synthetic */ class w {

    /* JADX INFO: compiled from: Emitters.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt", f = "Emitters.kt", i = {0}, l = {212}, m = "invokeSafely$FlowKt__EmittersKt", n = {"cause"}, s = {"L$0"})
    static final class a<T> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f110177a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f110178b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f110179c;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f110178b = obj;
            this.f110179c |= Integer.MIN_VALUE;
            return w.c(null, null, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/flow/internal/x$a", "Lkotlinx/coroutines/flow/i;", "Lkotlinx/coroutines/flow/j;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 3 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n*L\n1#1,108:1\n143#2,13:109\n156#2,6:123\n326#3:122\n*S KotlinDebug\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n155#1:122\n*E\n"})
    public static final class b<T> implements i<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f110180a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function3 f110181b;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1", f = "Emitters.kt", i = {0, 0, 1, 2}, l = {org.objectweb.asm.w.W1, org.objectweb.asm.w.f117655d2, org.objectweb.asm.w.f117690k2}, m = "collect", n = {"this", "$this$onCompletion_u24lambda_u242", "e", "sc"}, s = {"L$0", "L$1", "L$0", "L$0"})
        public static final class a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            /* synthetic */ Object f110182a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f110183b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            Object f110185d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            Object f110186e;

            public a(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f110182a = obj;
                this.f110183b |= Integer.MIN_VALUE;
                return b.this.collect(null, this);
            }
        }

        public b(i iVar, Function3 function3) {
            this.f110180a = iVar;
            this.f110181b = function3;
        }

        /* JADX WARN: Removed duplicated region for block: B:35:0x007d  */
        /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.i
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object collect(j<? super T> jVar, Continuation<? super Unit> continuation) throws Throwable {
            a aVar;
            b<T> bVar;
            d1 d1Var;
            Function3 function3;
            kotlinx.coroutines.flow.internal.u uVar;
            Throwable th;
            kotlinx.coroutines.flow.internal.u uVar2;
            Function3 function32;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i10 = aVar.f110183b;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f110183b = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(continuation);
                }
            }
            Object obj = aVar.f110182a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = aVar.f110183b;
            if (i11 == 0) {
                ResultKt.n(obj);
                try {
                    i iVar = this.f110180a;
                    aVar.f110185d = this;
                    aVar.f110186e = jVar;
                    aVar.f110183b = 1;
                    if (iVar.collect(jVar, aVar) != coroutineSingletons) {
                        bVar = this;
                        uVar = new kotlinx.coroutines.flow.internal.u(jVar, aVar.getContext());
                        function32 = bVar.f110181b;
                        aVar.f110185d = uVar;
                        aVar.f110186e = null;
                        aVar.f110183b = 3;
                        if (function32.r(uVar, null, aVar) != coroutineSingletons) {
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    bVar = this;
                    d1Var = new d1(th);
                    function3 = bVar.f110181b;
                    aVar.f110185d = th;
                    aVar.f110186e = null;
                    aVar.f110183b = 2;
                    if (w.c(d1Var, function3, th, aVar) == coroutineSingletons) {
                    }
                }
                return coroutineSingletons;
            }
            if (i11 != 1) {
                if (i11 == 2) {
                    Throwable th3 = (Throwable) aVar.f110185d;
                    ResultKt.n(obj);
                    throw th3;
                }
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                uVar2 = (kotlinx.coroutines.flow.internal.u) aVar.f110185d;
                try {
                    ResultKt.n(obj);
                    uVar2.releaseIntercepted();
                    return Unit.f107790a;
                } catch (Throwable th4) {
                    th = th4;
                    uVar2.releaseIntercepted();
                    throw th;
                }
            }
            jVar = (j) aVar.f110186e;
            bVar = (b) aVar.f110185d;
            try {
                ResultKt.n(obj);
                uVar = new kotlinx.coroutines.flow.internal.u(jVar, aVar.getContext());
            } catch (Throwable th5) {
                th = th5;
                d1Var = new d1(th);
                function3 = bVar.f110181b;
                aVar.f110185d = th;
                aVar.f110186e = null;
                aVar.f110183b = 2;
                if (w.c(d1Var, function3, th, aVar) == coroutineSingletons) {
                    throw th;
                }
            }
            try {
                function32 = bVar.f110181b;
                aVar.f110185d = uVar;
                aVar.f110186e = null;
                aVar.f110183b = 3;
                if (function32.r(uVar, null, aVar) != coroutineSingletons) {
                    uVar2 = uVar;
                    uVar2.releaseIntercepted();
                    return Unit.f107790a;
                }
                return coroutineSingletons;
            } catch (Throwable th6) {
                th = th6;
                uVar2 = uVar;
                uVar2.releaseIntercepted();
                throw th;
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/flow/internal/x$a", "Lkotlinx/coroutines/flow/i;", "Lkotlinx/coroutines/flow/j;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 3 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n*L\n1#1,108:1\n178#2,7:109\n185#2,7:117\n326#3:116\n*S KotlinDebug\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n184#1:116\n*E\n"})
    public static final class c<T> implements i<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f110187a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2 f110188b;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1", f = "Emitters.kt", i = {0, 0, 0, 1}, l = {org.objectweb.asm.w.W1, org.objectweb.asm.w.f117660e2}, m = "collect", n = {"this", "$this$onEmpty_u24lambda_u243", "isEmpty", "collector"}, s = {"L$0", "L$1", "L$2", "L$0"})
        public static final class a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            /* synthetic */ Object f110189a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f110190b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            Object f110192d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            Object f110193e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            Object f110194f;

            public a(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f110189a = obj;
                this.f110190b |= Integer.MIN_VALUE;
                return c.this.collect(null, this);
            }
        }

        public c(i iVar, Function2 function2) {
            this.f110187a = iVar;
            this.f110188b = function2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x0087, code lost:
        
            if (r8 == r1) goto L29;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* JADX WARN: Type inference failed for: r2v3 */
        /* JADX WARN: Type inference failed for: r2v4, types: [kotlinx.coroutines.flow.j] */
        /* JADX WARN: Type inference failed for: r2v8 */
        /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, kotlinx.coroutines.flow.j, kotlinx.coroutines.flow.j<? super T>] */
        /* JADX WARN: Type inference failed for: r7v1, types: [kotlinx.coroutines.flow.internal.u] */
        /* JADX WARN: Type inference failed for: r7v15 */
        /* JADX WARN: Type inference failed for: r7v16 */
        /* JADX WARN: Type inference failed for: r7v7, types: [kotlinx.coroutines.flow.internal.u] */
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
        @Override // kotlinx.coroutines.flow.i
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object collect(j<? super T> jVar, Continuation<? super Unit> continuation) throws Throwable {
            a aVar;
            c<T> cVar;
            ?? r22;
            Ref.BooleanRef booleanRef;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i10 = aVar.f110190b;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f110190b = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(continuation);
                }
            }
            Object obj = aVar.f110189a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = aVar.f110190b;
            try {
                if (i11 == 0) {
                    ResultKt.n(obj);
                    Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                    booleanRef2.f108329a = true;
                    i iVar = this.f110187a;
                    d dVar = new d(booleanRef2, jVar);
                    aVar.f110192d = this;
                    aVar.f110193e = jVar;
                    aVar.f110194f = booleanRef2;
                    aVar.f110190b = 1;
                    if (iVar.collect(dVar, aVar) != coroutineSingletons) {
                        cVar = this;
                        r22 = jVar;
                        booleanRef = booleanRef2;
                    }
                    return coroutineSingletons;
                }
                if (i11 != 1) {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlinx.coroutines.flow.internal.u uVar = (kotlinx.coroutines.flow.internal.u) aVar.f110192d;
                    ResultKt.n(obj);
                    jVar = uVar;
                    return Unit.f107790a;
                }
                booleanRef = (Ref.BooleanRef) aVar.f110194f;
                j jVar2 = (j) aVar.f110193e;
                cVar = (c) aVar.f110192d;
                ResultKt.n(obj);
                r22 = jVar2;
                if (booleanRef.f108329a) {
                    kotlinx.coroutines.flow.internal.u uVar2 = new kotlinx.coroutines.flow.internal.u(r22, aVar.getContext());
                    Function2 function2 = cVar.f110188b;
                    aVar.f110192d = uVar2;
                    aVar.f110193e = null;
                    aVar.f110194f = null;
                    aVar.f110190b = 2;
                    Object objInvoke = function2.invoke(uVar2, aVar);
                    jVar = uVar2;
                }
                return Unit.f107790a;
            } finally {
                jVar.releaseIntercepted();
            }
        }
    }

    /* JADX INFO: compiled from: Emitters.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class d<T> implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Ref.BooleanRef f110195a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ j<T> f110196b;

        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onEmpty$1$1", f = "Emitters.kt", i = {}, l = {org.objectweb.asm.w.f117716p3}, m = "emit", n = {}, s = {})
        static final class a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            /* synthetic */ Object f110197a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ d<T> f110198b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f110199c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(d<? super T> dVar, Continuation<? super a> continuation) {
                super(continuation);
                this.f110198b = dVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f110197a = obj;
                this.f110199c |= Integer.MIN_VALUE;
                return this.f110198b.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        d(Ref.BooleanRef booleanRef, j<? super T> jVar) {
            this.f110195a = booleanRef;
            this.f110196b = jVar;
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
                int i10 = aVar.f110199c;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f110199c = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, continuation);
                }
            }
            Object obj = aVar.f110197a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = aVar.f110199c;
            if (i11 == 0) {
                ResultKt.n(obj);
                this.f110195a.f108329a = false;
                j<T> jVar = this.f110196b;
                aVar.f110199c = 1;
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
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 3 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n*L\n1#1,108:1\n73#2:109\n74#2,7:111\n326#3:110\n*S KotlinDebug\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n73#1:110\n*E\n"})
    public static final class e<T> implements i<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2 f110200a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i f110201b;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1", f = "Emitters.kt", i = {0, 0, 0}, l = {org.objectweb.asm.w.Y1, 116}, m = "collect", n = {"this", "$this$onStart_u24lambda_u241", "safeCollector"}, s = {"L$0", "L$1", "L$2"})
        public static final class a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            /* synthetic */ Object f110202a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f110203b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            Object f110205d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            Object f110206e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            Object f110207f;

            public a(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f110202a = obj;
                this.f110203b |= Integer.MIN_VALUE;
                return e.this.collect(null, this);
            }
        }

        public e(Function2 function2, i iVar) {
            this.f110200a = function2;
            this.f110201b = iVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x0076, code lost:
        
            if (r7.collect(r2, r0) != r1) goto L28;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.i
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object collect(j<? super T> jVar, Continuation<? super Unit> continuation) throws Throwable {
            a aVar;
            Throwable th;
            kotlinx.coroutines.flow.internal.u uVar;
            e<T> eVar;
            j<? super T> jVar2;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i10 = aVar.f110203b;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f110203b = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(continuation);
                }
            }
            Object obj = aVar.f110202a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = aVar.f110203b;
            if (i11 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.flow.internal.u uVar2 = new kotlinx.coroutines.flow.internal.u(jVar, aVar.getContext());
                try {
                    Function2 function2 = this.f110200a;
                    aVar.f110205d = this;
                    aVar.f110206e = jVar;
                    aVar.f110207f = uVar2;
                    aVar.f110203b = 1;
                    if (function2.invoke(uVar2, aVar) != coroutineSingletons) {
                        eVar = this;
                        jVar2 = jVar;
                        uVar = uVar2;
                        uVar.releaseIntercepted();
                        i iVar = eVar.f110201b;
                        aVar.f110205d = null;
                        aVar.f110206e = null;
                        aVar.f110207f = null;
                        aVar.f110203b = 2;
                    }
                    return coroutineSingletons;
                } catch (Throwable th2) {
                    th = th2;
                    uVar = uVar2;
                    uVar.releaseIntercepted();
                    throw th;
                }
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return Unit.f107790a;
            }
            uVar = (kotlinx.coroutines.flow.internal.u) aVar.f110207f;
            jVar2 = (j) aVar.f110206e;
            eVar = (e) aVar.f110205d;
            try {
                ResultKt.n(obj);
                uVar.releaseIntercepted();
                i iVar2 = eVar.f110201b;
                aVar.f110205d = null;
                aVar.f110206e = null;
                aVar.f110207f = null;
                aVar.f110203b = 2;
            } catch (Throwable th3) {
                th = th3;
                uVar.releaseIntercepted();
                throw th;
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: Emitters.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"R", "Lkotlinx/coroutines/flow/j;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/j;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$transform$1", f = "Emitters.kt", i = {}, l = {36}, m = "invokeSuspend", n = {}, s = {})
    public static final class f<R> extends SuspendLambda implements Function2<j<? super R>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f110208a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f110209b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ i<T> f110210c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function3<j<? super R>, T, Continuation<? super Unit>, Object> f110211d;

        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
        public static final class a<T> implements j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function3<j<? super R>, T, Continuation<? super Unit>, Object> f110212a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ j<R> f110213b;

            /* JADX INFO: renamed from: kotlinx.coroutines.flow.w$f$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
            @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$transform$1$1", f = "Emitters.kt", i = {}, l = {38}, m = "emit", n = {}, s = {})
            public static final class C1195a extends ContinuationImpl {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f110214a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ a<T> f110215b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                int f110216c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C1195a(a<? super T> aVar, Continuation<? super C1195a> continuation) {
                    super(continuation);
                    this.f110215b = aVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f110214a = obj;
                    this.f110216c |= Integer.MIN_VALUE;
                    return this.f110215b.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a(Function3<? super j<? super R>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function3, j<? super R> jVar) {
                this.f110212a = function3;
                this.f110213b = jVar;
            }

            public final Object a(T t10, Continuation<? super Unit> continuation) {
                new C1195a(this, continuation);
                this.f110212a.r(this.f110213b, t10, continuation);
                return Unit.f107790a;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(T t10, Continuation<? super Unit> continuation) throws Throwable {
                C1195a c1195a;
                if (continuation instanceof C1195a) {
                    c1195a = (C1195a) continuation;
                    int i10 = c1195a.f110216c;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c1195a.f110216c = i10 - Integer.MIN_VALUE;
                    } else {
                        c1195a = new C1195a(this, continuation);
                    }
                }
                Object obj = c1195a.f110214a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i11 = c1195a.f110216c;
                if (i11 == 0) {
                    ResultKt.n(obj);
                    Function3<j<? super R>, T, Continuation<? super Unit>, Object> function3 = this.f110212a;
                    j<R> jVar = this.f110213b;
                    c1195a.f110216c = 1;
                    if (function3.r(jVar, t10, c1195a) == coroutineSingletons) {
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
        public f(i<? extends T> iVar, Function3<? super j<? super R>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f110210c = iVar;
            this.f110211d = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            f fVar = new f(this.f110210c, this.f110211d, continuation);
            fVar.f110209b = obj;
            return fVar;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type kotlin.coroutines.Continuation to kotlinx.coroutines.flow.w$f<R> for r5v1 'this'  kotlin.coroutines.Continuation
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r5.f110208a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                kotlin.ResultKt.n(r6)
                goto L2e
            Ld:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L15:
                kotlin.ResultKt.n(r6)
                java.lang.Object r6 = r5.f110209b
                kotlinx.coroutines.flow.j r6 = (kotlinx.coroutines.flow.j) r6
                kotlinx.coroutines.flow.i<T> r1 = r5.f110210c
                kotlinx.coroutines.flow.w$f$a r3 = new kotlinx.coroutines.flow.w$f$a
                kotlin.jvm.functions.Function3<kotlinx.coroutines.flow.j<? super R>, T, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r4 = r5.f110211d
                r3.<init>(r4, r6)
                r5.f110208a = r2
                java.lang.Object r6 = r1.collect(r3, r5)
                if (r6 != r0) goto L2e
                return r0
            L2e:
                kotlin.Unit r6 = kotlin.Unit.f107790a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.w.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(j<? super R> jVar, Continuation<? super Unit> continuation) {
            return ((f) create(jVar, continuation)).invokeSuspend(Unit.f107790a);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type kotlin.coroutines.Continuation to kotlinx.coroutines.flow.w$f<R> for r3v1 'this'  kotlin.coroutines.Continuation
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        public final java.lang.Object l(java.lang.Object r4) {
            /*
                r3 = this;
                java.lang.Object r4 = r3.f110209b
                kotlinx.coroutines.flow.j r4 = (kotlinx.coroutines.flow.j) r4
                kotlinx.coroutines.flow.i<T> r0 = r3.f110210c
                kotlinx.coroutines.flow.w$f$a r1 = new kotlinx.coroutines.flow.w$f$a
                kotlin.jvm.functions.Function3<kotlinx.coroutines.flow.j<? super R>, T, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r2 = r3.f110211d
                r1.<init>(r2, r4)
                r0.collect(r1, r3)
                kotlin.Unit r4 = kotlin.Unit.f107790a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.w.f.l(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/flow/internal/x$a", "Lkotlinx/coroutines/flow/i;", "Lkotlinx/coroutines/flow/j;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class g<R> implements i<R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f110217a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function3 f110218b;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
        public static final class a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            /* synthetic */ Object f110219a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f110220b;

            public a(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f110219a = obj;
                this.f110220b |= Integer.MIN_VALUE;
                return g.this.collect(null, this);
            }
        }

        public g(i iVar, Function3 function3) {
            this.f110217a = iVar;
            this.f110218b = function3;
        }

        public Object c(j jVar, Continuation continuation) {
            new a(continuation);
            this.f110217a.collect(new h(this.f110218b, jVar), continuation);
            return Unit.f107790a;
        }

        @Override // kotlinx.coroutines.flow.i
        public Object collect(j<? super R> jVar, Continuation<? super Unit> continuation) {
            Object objCollect = this.f110217a.collect(new h(this.f110218b, jVar), continuation);
            return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Emitters.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class h<T> implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function3<j<? super R>, T, Continuation<? super Unit>, Object> f110222a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ j<R> f110223b;

        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$unsafeTransform$1$1", f = "Emitters.kt", i = {}, l = {49}, m = "emit", n = {}, s = {})
        public static final class a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            /* synthetic */ Object f110224a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ h<T> f110225b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f110226c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(h<? super T> hVar, Continuation<? super a> continuation) {
                super(continuation);
                this.f110225b = hVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f110224a = obj;
                this.f110226c |= Integer.MIN_VALUE;
                return this.f110225b.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public h(Function3<? super j<? super R>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function3, j<? super R> jVar) {
            this.f110222a = function3;
            this.f110223b = jVar;
        }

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
        public final Object a(T t10, Continuation<? super Unit> continuation) {
            new a(this, continuation);
            this.f110222a.r(this.f110223b, t10, continuation);
            return Unit.f107790a;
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
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i10 = aVar.f110226c;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f110226c = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, continuation);
                }
            }
            Object obj = aVar.f110224a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = aVar.f110226c;
            if (i11 == 0) {
                ResultKt.n(obj);
                Function3<j<? super R>, T, Continuation<? super Unit>, Object> function3 = this.f110222a;
                Object obj2 = this.f110223b;
                aVar.f110226c = 1;
                if (function3.r(obj2, t10, aVar) == coroutineSingletons) {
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

    public static final void b(@qd.l j<?> jVar) {
        if (jVar instanceof d1) {
            throw ((d1) jVar).f109551a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object c(j<? super T> jVar, Function3<? super j<? super T>, ? super Throwable, ? super Continuation<? super Unit>, ? extends Object> function3, Throwable th, Continuation<? super Unit> continuation) throws Throwable {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f110179c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f110179c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object obj = aVar.f110178b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f110179c;
        try {
            if (i11 == 0) {
                ResultKt.n(obj);
                aVar.f110177a = th;
                aVar.f110179c = 1;
                if (function3.r(jVar, th, aVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th = (Throwable) aVar.f110177a;
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                ExceptionsKt.a(th2, th);
            }
            throw th2;
        }
    }

    @qd.l
    public static final <T> i<T> d(@qd.l i<? extends T> iVar, @qd.l Function3<? super j<? super T>, ? super Throwable, ? super Continuation<? super Unit>, ? extends Object> function3) {
        return new b(iVar, function3);
    }

    @qd.l
    public static final <T> i<T> e(@qd.l i<? extends T> iVar, @qd.l Function2<? super j<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return new c(iVar, function2);
    }

    @qd.l
    public static final <T> i<T> f(@qd.l i<? extends T> iVar, @qd.l Function2<? super j<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return new e(function2, iVar);
    }

    @qd.l
    public static final <T, R> i<R> g(@qd.l i<? extends T> iVar, @qd.l @BuilderInference Function3<? super j<? super R>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function3) {
        return new l0(new f(iVar, function3, null));
    }

    @qd.l
    @PublishedApi
    public static final <T, R> i<R> h(@qd.l i<? extends T> iVar, @qd.l @BuilderInference Function3<? super j<? super R>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function3) {
        return new g(iVar, function3);
    }
}