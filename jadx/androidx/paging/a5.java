package androidx.paging;

import androidx.annotation.c1;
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

/* JADX INFO: compiled from: SimpleChannelFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@androidx.annotation.c1({c1.a.LIBRARY})
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aJ\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u00002-\u0010\u0007\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0001¢\u0006\u0002\b\u0006H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"T", "Lkotlin/Function2;", "Landroidx/paging/b5;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "Lkotlinx/coroutines/flow/i;", "a", "(Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/i;", "paging-common"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class a5 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: SimpleChannelFlow.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlinx/coroutines/flow/j;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/j;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.paging.SimpleChannelFlowKt$simpleChannelFlow$1", f = "SimpleChannelFlow.kt", i = {}, l = {46}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a<T> extends SuspendLambda implements Function2<kotlinx.coroutines.flow.j<? super T>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f59603a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f59604b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<b5<T>, Continuation<? super Unit>, Object> f59605c;

        /* JADX INFO: renamed from: androidx.paging.a5$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SimpleChannelFlow.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.paging.SimpleChannelFlowKt$simpleChannelFlow$1$1", f = "SimpleChannelFlow.kt", i = {0, 1}, l = {62, 63}, m = "invokeSuspend", n = {"producer", "producer"}, s = {"L$0", "L$0"}, v = 1)
        static final class C0493a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f59606a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f59607b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private /* synthetic */ Object f59608c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.flow.j<T> f59609d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Function2<b5<T>, Continuation<? super Unit>, Object> f59610e;

            /* JADX INFO: renamed from: androidx.paging.a5$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: SimpleChannelFlow.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "androidx.paging.SimpleChannelFlowKt$simpleChannelFlow$1$1$producer$1", f = "SimpleChannelFlow.kt", i = {}, l = {52}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C0494a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f59611a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ kotlinx.coroutines.channels.p<T> f59612b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ Function2<b5<T>, Continuation<? super Unit>, Object> f59613c;

                /* JADX INFO: renamed from: androidx.paging.a5$a$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: SimpleChannelFlow.kt */
                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
                @DebugMetadata(c = "androidx.paging.SimpleChannelFlowKt$simpleChannelFlow$1$1$producer$1$1", f = "SimpleChannelFlow.kt", i = {}, l = {55}, m = "invokeSuspend", n = {}, s = {}, v = 1)
                static final class C0495a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    int f59614a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    private /* synthetic */ Object f59615b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    final /* synthetic */ kotlinx.coroutines.channels.p<T> f59616c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    final /* synthetic */ Function2<b5<T>, Continuation<? super Unit>, Object> f59617d;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    C0495a(kotlinx.coroutines.channels.p<T> pVar, Function2<? super b5<T>, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C0495a> continuation) {
                        super(2, continuation);
                        this.f59616c = pVar;
                        this.f59617d = function2;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C0495a c0495a = new C0495a(this.f59616c, this.f59617d, continuation);
                        c0495a.f59615b = obj;
                        return c0495a;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i10 = this.f59614a;
                        if (i10 == 0) {
                            ResultKt.n(obj);
                            c5 c5Var = new c5((kotlinx.coroutines.r0) this.f59615b, this.f59616c);
                            Function2<b5<T>, Continuation<? super Unit>, Object> function2 = this.f59617d;
                            this.f59614a = 1;
                            if (function2.invoke(c5Var, this) == coroutineSingletons) {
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
                        return ((C0495a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0494a(kotlinx.coroutines.channels.p<T> pVar, Function2<? super b5<T>, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C0494a> continuation) {
                    super(2, continuation);
                    this.f59612b = pVar;
                    this.f59613c = function2;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0494a(this.f59612b, this.f59613c, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f59611a;
                    try {
                        if (i10 == 0) {
                            ResultKt.n(obj);
                            C0495a c0495a = new C0495a(this.f59612b, this.f59613c, null);
                            this.f59611a = 1;
                            if (kotlinx.coroutines.s0.g(c0495a, this) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        } else {
                            if (i10 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.n(obj);
                        }
                        m0.a.a(this.f59612b, null, 1, null);
                    } catch (Throwable th) {
                        this.f59612b.i0(th);
                    }
                    return Unit.f107790a;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                    return ((C0494a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0493a(kotlinx.coroutines.flow.j<? super T> jVar, Function2<? super b5<T>, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C0493a> continuation) {
                super(2, continuation);
                this.f59609d = jVar;
                this.f59610e = function2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0493a c0493a = new C0493a(this.f59609d, this.f59610e, continuation);
                c0493a.f59608c = obj;
                return c0493a;
            }

            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0079 -> B:7:0x0018). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type kotlin.coroutines.Continuation to androidx.paging.a5$a$a for r12v1 'this'  kotlin.coroutines.Continuation
                	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
                	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
                	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
                	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
                	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
                */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                /*
                    r12 = this;
                    kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                    int r1 = r12.f59607b
                    r2 = 2
                    r3 = 1
                    r4 = 0
                    if (r1 == 0) goto L2f
                    if (r1 == r3) goto L23
                    if (r1 != r2) goto L1b
                    java.lang.Object r1 = r12.f59606a
                    kotlinx.coroutines.channels.r r1 = (kotlinx.coroutines.channels.r) r1
                    java.lang.Object r5 = r12.f59608c
                    kotlinx.coroutines.m2 r5 = (kotlinx.coroutines.m2) r5
                    kotlin.ResultKt.n(r13)
                L18:
                    r13 = r1
                    r1 = r5
                    goto L50
                L1b:
                    java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r13.<init>(r0)
                    throw r13
                L23:
                    java.lang.Object r1 = r12.f59606a
                    kotlinx.coroutines.channels.r r1 = (kotlinx.coroutines.channels.r) r1
                    java.lang.Object r5 = r12.f59608c
                    kotlinx.coroutines.m2 r5 = (kotlinx.coroutines.m2) r5
                    kotlin.ResultKt.n(r13)
                    goto L61
                L2f:
                    kotlin.ResultKt.n(r13)
                    java.lang.Object r13 = r12.f59608c
                    r5 = r13
                    kotlinx.coroutines.r0 r5 = (kotlinx.coroutines.r0) r5
                    r13 = 0
                    r1 = 6
                    kotlinx.coroutines.channels.p r13 = kotlinx.coroutines.channels.s.d(r13, r4, r4, r1, r4)
                    androidx.paging.a5$a$a$a r8 = new androidx.paging.a5$a$a$a
                    kotlin.jvm.functions.Function2<androidx.paging.b5<T>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r1 = r12.f59610e
                    r8.<init>(r13, r1, r4)
                    r9 = 3
                    r10 = 0
                    r6 = 0
                    r7 = 0
                    kotlinx.coroutines.m2 r1 = kotlinx.coroutines.i.e(r5, r6, r7, r8, r9, r10)
                    kotlinx.coroutines.channels.r r13 = r13.iterator()
                L50:
                    r12.f59608c = r1
                    r12.f59606a = r13
                    r12.f59607b = r3
                    java.lang.Object r5 = r13.c(r12)
                    if (r5 != r0) goto L5d
                    goto L7b
                L5d:
                    r11 = r1
                    r1 = r13
                    r13 = r5
                    r5 = r11
                L61:
                    java.lang.Boolean r13 = (java.lang.Boolean) r13
                    boolean r13 = r13.booleanValue()
                    if (r13 == 0) goto L7c
                    java.lang.Object r13 = r1.next()
                    kotlinx.coroutines.flow.j<T> r6 = r12.f59609d
                    r12.f59608c = r5
                    r12.f59606a = r1
                    r12.f59607b = r2
                    java.lang.Object r13 = r6.emit(r13, r12)
                    if (r13 != r0) goto L18
                L7b:
                    return r0
                L7c:
                    kotlinx.coroutines.m2.a.b(r5, r4, r3, r4)
                    kotlin.Unit r13 = kotlin.Unit.f107790a
                    return r13
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.paging.a5.a.C0493a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((C0493a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(Function2<? super b5<T>, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f59605c = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f59605c, continuation);
            aVar.f59604b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f59603a;
            if (i10 == 0) {
                ResultKt.n(obj);
                C0493a c0493a = new C0493a((kotlinx.coroutines.flow.j) this.f59604b, this.f59605c, null);
                this.f59603a = 1;
                if (kotlinx.coroutines.s0.g(c0493a, this) == coroutineSingletons) {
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
        public final Object invoke(kotlinx.coroutines.flow.j<? super T> jVar, Continuation<? super Unit> continuation) {
            return ((a) create(jVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    @qd.l
    public static final <T> kotlinx.coroutines.flow.i<T> a(@qd.l Function2<? super b5<T>, ? super Continuation<? super Unit>, ? extends Object> block) {
        Intrinsics.p(block, "block");
        return kotlinx.coroutines.flow.p.d(kotlinx.coroutines.flow.k.I0(new a(block, null)), -2, null, 2, null);
    }
}