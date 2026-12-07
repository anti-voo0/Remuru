package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.s0;
import kotlinx.coroutines.m2;
import kotlinx.coroutines.o2;

/* JADX INFO: compiled from: Share.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000v\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a=\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n\u001a-\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\r\u001aM\u0010\u0015\u001a\u00020\u0014\"\u0004\b\u0000\u0010\u0000*\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a;\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00028\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a.\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u001a\u0010\u001b\u001aC\u0010\u001f\u001a\u00020\u001e\"\u0004\b\u0000\u0010\u0000*\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00170\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 \u001a#\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0011¢\u0006\u0004\b!\u0010\"\u001a#\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000#¢\u0006\u0004\b$\u0010%\u001aR\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\b2-\u0010+\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000'\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0(\u0012\u0006\u0012\u0004\u0018\u00010)0&¢\u0006\u0002\b*¢\u0006\u0004\b,\u0010-¨\u0006."}, d2 = {"T", "Lkotlinx/coroutines/flow/i;", "Lkotlinx/coroutines/r0;", "scope", "Lkotlinx/coroutines/flow/s0;", "started", "", "replay", "Lkotlinx/coroutines/flow/m0;", "g", "(Lkotlinx/coroutines/flow/i;Lkotlinx/coroutines/r0;Lkotlinx/coroutines/flow/s0;I)Lkotlinx/coroutines/flow/m0;", "Lkotlinx/coroutines/flow/r0;", "c", "(Lkotlinx/coroutines/flow/i;I)Lkotlinx/coroutines/flow/r0;", "Lkotlin/coroutines/CoroutineContext;", "context", "upstream", "Lkotlinx/coroutines/flow/h0;", "shared", "initialValue", "Lkotlinx/coroutines/m2;", "d", "(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/flow/i;Lkotlinx/coroutines/flow/h0;Lkotlinx/coroutines/flow/s0;Ljava/lang/Object;)Lkotlinx/coroutines/m2;", "Lkotlinx/coroutines/flow/x0;", "j", "(Lkotlinx/coroutines/flow/i;Lkotlinx/coroutines/r0;Lkotlinx/coroutines/flow/s0;Ljava/lang/Object;)Lkotlinx/coroutines/flow/x0;", "i", "(Lkotlinx/coroutines/flow/i;Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/x;", "result", "", "e", "(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/flow/i;Lkotlinx/coroutines/x;)V", "a", "(Lkotlinx/coroutines/flow/h0;)Lkotlinx/coroutines/flow/m0;", "Lkotlinx/coroutines/flow/i0;", "b", "(Lkotlinx/coroutines/flow/i0;)Lkotlinx/coroutines/flow/x0;", "Lkotlin/Function2;", "Lkotlinx/coroutines/flow/j;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "action", "f", "(Lkotlinx/coroutines/flow/m0;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/m0;", "kotlinx-coroutines-core"}, k = 5, mv = {2, 0, 0}, xi = 48, xs = "kotlinx/coroutines/flow/FlowKt")
@SourceDebugExtension({"SMAP\nShare.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Share.kt\nkotlinx/coroutines/flow/FlowKt__ShareKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,425:1\n1#2:426\n*E\n"})
final /* synthetic */ class d0 {

    /* JADX INFO: compiled from: Share.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1", f = "Share.kt", i = {}, l = {210, 214, 215, 221}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f109531a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ s0 f109532b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ i<T> f109533c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ h0<T> f109534d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ T f109535e;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.d0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Share.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$1", f = "Share.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C1166a extends SuspendLambda implements Function2<Integer, Continuation<? super Boolean>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f109536a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ int f109537b;

            C1166a(Continuation<? super C1166a> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C1166a c1166a = new C1166a(2, continuation);
                c1166a.f109537b = ((Number) obj).intValue();
                return c1166a;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Integer num, Continuation<? super Boolean> continuation) {
                return j(num.intValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.f109536a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return Boolean.valueOf(this.f109537b > 0);
            }

            public final Object j(int i10, Continuation<? super Boolean> continuation) {
                return ((C1166a) create(Integer.valueOf(i10), continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: compiled from: Share.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052\u0015\u0010\u0004\u001a\u00110\u0000¢\u0006\f\b\u0001\u0012\b\b\u0002\u0012\u0004\b\b(\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lkotlinx/coroutines/flow/q0;", "Lkotlin/ParameterName;", "name", "value", "it", "", "<anonymous>", "(Lkotlinx/coroutines/flow/q0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2", f = "Share.kt", i = {}, l = {223}, m = "invokeSuspend", n = {}, s = {})
        static final class b extends SuspendLambda implements Function2<q0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f109538a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f109539b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ i<T> f109540c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ h0<T> f109541d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ T f109542e;

            /* JADX INFO: renamed from: kotlinx.coroutines.flow.d0$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Share.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            public /* synthetic */ class C1167a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f109543a;

                static {
                    int[] iArr = new int[q0.values().length];
                    try {
                        iArr[q0.START.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[q0.STOP.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[q0.STOP_AND_RESET_REPLAY_CACHE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    f109543a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            b(i<? extends T> iVar, h0<T> h0Var, T t10, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f109540c = iVar;
                this.f109541d = h0Var;
                this.f109542e = t10;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                b bVar = new b(this.f109540c, this.f109541d, this.f109542e, continuation);
                bVar.f109539b = obj;
                return bVar;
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
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f109538a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    int i11 = C1167a.f109543a[((q0) this.f109539b).ordinal()];
                    if (i11 == 1) {
                        i<T> iVar = this.f109540c;
                        m0 m0Var = this.f109541d;
                        this.f109538a = 1;
                        if (iVar.collect(m0Var, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else if (i11 != 2) {
                        if (i11 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        T t10 = this.f109542e;
                        if (t10 == o0.f110084a) {
                            this.f109541d.d();
                        } else {
                            this.f109541d.e(t10);
                        }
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
            public final Object invoke(q0 q0Var, Continuation<? super Unit> continuation) {
                return ((b) create(q0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(s0 s0Var, i<? extends T> iVar, h0<T> h0Var, T t10, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f109532b = s0Var;
            this.f109533c = iVar;
            this.f109534d = h0Var;
            this.f109535e = t10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f109532b, this.f109533c, this.f109534d, this.f109535e, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
        
            if (r8.collect(r1, r7) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0064, code lost:
        
            if (r8.collect(r1, r7) != r0) goto L29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0088, code lost:
        
            if (kotlinx.coroutines.flow.n.f(r8, r1, r7) == r0) goto L28;
         */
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
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f109531a;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        ResultKt.n(obj);
                        i<T> iVar = this.f109533c;
                        m0 m0Var = this.f109534d;
                        this.f109531a = 3;
                    } else if (i10 != 3 && i10 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
                ResultKt.n(obj);
                return Unit.f107790a;
            }
            ResultKt.n(obj);
            s0 s0Var = this.f109532b;
            s0.a aVar = s0.f110106a;
            if (s0Var != aVar.c()) {
                if (this.f109532b == aVar.d()) {
                    x0<Integer> x0VarH = this.f109534d.h();
                    C1166a c1166a = new C1166a(2, null);
                    this.f109531a = 2;
                    if (c0.b(x0VarH, c1166a, this) != coroutineSingletons) {
                        i<T> iVar2 = this.f109533c;
                        m0 m0Var2 = this.f109534d;
                        this.f109531a = 3;
                    }
                } else {
                    i iVarE = v.e(this.f109532b.a(this.f109534d.h()));
                    b bVar = new b(this.f109533c, this.f109534d, this.f109535e, null);
                    this.f109531a = 4;
                }
                return coroutineSingletons;
            }
            i<T> iVar3 = this.f109533c;
            m0 m0Var3 = this.f109534d;
            this.f109531a = 1;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Share.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharingDeferred$1", f = "Share.kt", i = {}, l = {336}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f109544a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f109545b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ i<T> f109546c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.x<x0<T>> f109547d;

        /* JADX INFO: compiled from: Share.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nShare.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Share.kt\nkotlinx/coroutines/flow/FlowKt__ShareKt$launchSharingDeferred$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,425:1\n1#2:426\n*E\n"})
        static final class a<T> implements j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Ref.ObjectRef<i0<T>> f109548a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.r0 f109549b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.x<x0<T>> f109550c;

            a(Ref.ObjectRef<i0<T>> objectRef, kotlinx.coroutines.r0 r0Var, kotlinx.coroutines.x<x0<T>> xVar) {
                this.f109548a = objectRef;
                this.f109549b = r0Var;
                this.f109550c = xVar;
            }

            @Override // kotlinx.coroutines.flow.j
            public final Object emit(T t10, Continuation<? super Unit> continuation) {
                Ref.ObjectRef<i0<T>> objectRef = this.f109548a;
                i0 i0Var = (i0) objectRef.f108336a;
                if (i0Var != null) {
                    i0Var.setValue(t10);
                } else {
                    kotlinx.coroutines.r0 r0Var = this.f109549b;
                    kotlinx.coroutines.x<x0<T>> xVar = this.f109550c;
                    i0 i0VarA = z0.a(t10);
                    xVar.h(new k0(i0VarA, o2.A(r0Var.getCoroutineContext())));
                    objectRef.f108336a = i0VarA;
                }
                return Unit.f107790a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(i<? extends T> iVar, kotlinx.coroutines.x<x0<T>> xVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f109546c = iVar;
            this.f109547d = xVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f109546c, this.f109547d, continuation);
            bVar.f109545b = obj;
            return bVar;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type kotlin.coroutines.Continuation to kotlinx.coroutines.flow.d0$b for r6v1 'this'  kotlin.coroutines.Continuation
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r6.f109544a
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                kotlin.ResultKt.n(r7)     // Catch: java.lang.Throwable -> Ld
                goto L35
            Ld:
                r7 = move-exception
                goto L38
            Lf:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L17:
                kotlin.ResultKt.n(r7)
                java.lang.Object r7 = r6.f109545b
                kotlinx.coroutines.r0 r7 = (kotlinx.coroutines.r0) r7
                kotlin.jvm.internal.Ref$ObjectRef r1 = new kotlin.jvm.internal.Ref$ObjectRef     // Catch: java.lang.Throwable -> Ld
                r1.<init>()     // Catch: java.lang.Throwable -> Ld
                kotlinx.coroutines.flow.i<T> r3 = r6.f109546c     // Catch: java.lang.Throwable -> Ld
                kotlinx.coroutines.flow.d0$b$a r4 = new kotlinx.coroutines.flow.d0$b$a     // Catch: java.lang.Throwable -> Ld
                kotlinx.coroutines.x<kotlinx.coroutines.flow.x0<T>> r5 = r6.f109547d     // Catch: java.lang.Throwable -> Ld
                r4.<init>(r1, r7, r5)     // Catch: java.lang.Throwable -> Ld
                r6.f109544a = r2     // Catch: java.lang.Throwable -> Ld
                java.lang.Object r7 = r3.collect(r4, r6)     // Catch: java.lang.Throwable -> Ld
                if (r7 != r0) goto L35
                return r0
            L35:
                kotlin.Unit r7 = kotlin.Unit.f107790a
                return r7
            L38:
                kotlinx.coroutines.x<kotlinx.coroutines.flow.x0<T>> r0 = r6.f109547d
                r0.g(r7)
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.d0.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    @qd.l
    public static final <T> m0<T> a(@qd.l h0<T> h0Var) {
        return new j0(h0Var, null);
    }

    @qd.l
    public static final <T> x0<T> b(@qd.l i0<T> i0Var) {
        return new k0(i0Var, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final <T> r0<T> c(i<? extends T> iVar, int i10) {
        kotlinx.coroutines.flow.internal.d dVar;
        i<T> iVarJ;
        int iA = kotlinx.coroutines.channels.p.f109274a2.a();
        if (i10 >= iA) {
            iA = i10;
        }
        int i11 = iA - i10;
        if (!(iVar instanceof kotlinx.coroutines.flow.internal.d) || (iVarJ = (dVar = (kotlinx.coroutines.flow.internal.d) iVar).j()) == null) {
            return new r0<>(iVar, i11, kotlinx.coroutines.channels.j.SUSPEND, EmptyCoroutineContext.f108033a);
        }
        int i12 = dVar.f109827b;
        if (i12 != -3 && i12 != -2 && i12 != 0) {
            i11 = i12;
        } else if (dVar.f109828c == kotlinx.coroutines.channels.j.SUSPEND) {
            if (i12 == 0) {
                i11 = 0;
            }
        } else if (i10 == 0) {
            i11 = 1;
        }
        return new r0<>(iVarJ, i11, dVar.f109828c, dVar.f109826a);
    }

    private static final <T> m2 d(kotlinx.coroutines.r0 r0Var, CoroutineContext coroutineContext, i<? extends T> iVar, h0<T> h0Var, s0 s0Var, T t10) {
        return kotlinx.coroutines.i.d(r0Var, coroutineContext, Intrinsics.g(s0Var, s0.f110106a.c()) ? kotlinx.coroutines.t0.DEFAULT : kotlinx.coroutines.t0.UNDISPATCHED, new a(s0Var, iVar, h0Var, t10, null));
    }

    private static final <T> void e(kotlinx.coroutines.r0 r0Var, CoroutineContext coroutineContext, i<? extends T> iVar, kotlinx.coroutines.x<x0<T>> xVar) {
        kotlinx.coroutines.k.f(r0Var, coroutineContext, null, new b(iVar, xVar, null), 2, null);
    }

    @qd.l
    public static final <T> m0<T> f(@qd.l m0<? extends T> m0Var, @qd.l Function2<? super j<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return new c1(m0Var, function2);
    }

    @qd.l
    public static final <T> m0<T> g(@qd.l i<? extends T> iVar, @qd.l kotlinx.coroutines.r0 r0Var, @qd.l s0 s0Var, int i10) {
        r0 r0VarC = c(iVar, i10);
        h0 h0VarA = o0.a(i10, r0VarC.f110102b, r0VarC.f110103c);
        return new j0(h0VarA, d(r0Var, r0VarC.f110104d, r0VarC.f110101a, h0VarA, s0Var, o0.f110084a));
    }

    public static m0 h(i iVar, kotlinx.coroutines.r0 r0Var, s0 s0Var, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return g(iVar, r0Var, s0Var, i10);
    }

    @qd.m
    public static final <T> Object i(@qd.l i<? extends T> iVar, @qd.l kotlinx.coroutines.r0 r0Var, @qd.l Continuation<? super x0<? extends T>> continuation) {
        r0 r0VarC = c(iVar, 1);
        kotlinx.coroutines.x xVarC = kotlinx.coroutines.z.c(null, 1, null);
        e(r0Var, r0VarC.f110104d, r0VarC.f110101a, xVarC);
        return xVarC.f(continuation);
    }

    @qd.l
    public static final <T> x0<T> j(@qd.l i<? extends T> iVar, @qd.l kotlinx.coroutines.r0 r0Var, @qd.l s0 s0Var, T t10) {
        r0 r0VarC = c(iVar, 1);
        i0 i0VarA = z0.a(t10);
        return new k0(i0VarA, d(r0Var, r0VarC.f110104d, r0VarC.f110101a, i0VarA, s0Var, t10));
    }
}