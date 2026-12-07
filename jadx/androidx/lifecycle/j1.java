package androidx.lifecycle;

import androidx.lifecycle.d0;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.m2;
import kotlinx.coroutines.w2;

/* JADX INFO: compiled from: RepeatOnLifecycle.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aE\u0010\n\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012'\u0010\t\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003¢\u0006\u0002\b\bH\u0086@¢\u0006\u0004\b\n\u0010\u000b\u001aE\u0010\r\u001a\u00020\u0006*\u00020\f2\u0006\u0010\u0002\u001a\u00020\u00012'\u0010\t\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003¢\u0006\u0002\b\bH\u0086@¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/lifecycle/d0;", "Landroidx/lifecycle/d0$b;", "state", "Lkotlin/Function2;", "Lkotlinx/coroutines/r0;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "a", "(Landroidx/lifecycle/d0;Landroidx/lifecycle/d0$b;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/lifecycle/o0;", "b", "(Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$b;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lifecycle-runtime_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class j1 {

    /* JADX INFO: compiled from: RepeatOnLifecycle.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3", f = "RepeatOnLifecycle.kt", i = {}, l = {org.objectweb.asm.w.f117744v1}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f46801a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f46802b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ d0 f46803c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ d0.b f46804d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> f46805e;

        /* JADX INFO: renamed from: androidx.lifecycle.j1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RepeatOnLifecycle.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1", f = "RepeatOnLifecycle.kt", i = {0, 0}, l = {org.objectweb.asm.w.V2}, m = "invokeSuspend", n = {"launchedJob", "observer"}, s = {"L$0", "L$1"})
        @SourceDebugExtension({"SMAP\nRepeatOnLifecycle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RepeatOnLifecycle.kt\nandroidx/lifecycle/RepeatOnLifecycleKt$repeatOnLifecycle$3$1\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,160:1\n318#2,11:161\n1#3:172\n*S KotlinDebug\n*F\n+ 1 RepeatOnLifecycle.kt\nandroidx/lifecycle/RepeatOnLifecycleKt$repeatOnLifecycle$3$1\n*L\n96#1:161,11\n*E\n"})
        static final class C0410a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f46806a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f46807b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            Object f46808c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            Object f46809d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            Object f46810e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            Object f46811f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            int f46812g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ d0 f46813h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            final /* synthetic */ d0.b f46814i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.r0 f46815j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> f46816k;

            /* JADX INFO: renamed from: androidx.lifecycle.j1$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: RepeatOnLifecycle.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            static final class C0411a implements j0 {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ d0.a f46817a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ Ref.ObjectRef<kotlinx.coroutines.m2> f46818b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ kotlinx.coroutines.r0 f46819c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ d0.a f46820d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ kotlinx.coroutines.n<Unit> f46821e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                final /* synthetic */ kotlinx.coroutines.sync.a f46822f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                final /* synthetic */ Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> f46823g;

                /* JADX INFO: renamed from: androidx.lifecycle.j1$a$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: RepeatOnLifecycle.kt */
                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
                @DebugMetadata(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1", f = "RepeatOnLifecycle.kt", i = {0, 1}, l = {org.objectweb.asm.w.Z2, org.objectweb.asm.w.W1}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
                @SourceDebugExtension({"SMAP\nRepeatOnLifecycle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RepeatOnLifecycle.kt\nandroidx/lifecycle/RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,160:1\n116#2,10:161\n*S KotlinDebug\n*F\n+ 1 RepeatOnLifecycle.kt\nandroidx/lifecycle/RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1\n*L\n110#1:161,10\n*E\n"})
                static final class C0412a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    Object f46824a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    Object f46825b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    int f46826c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    final /* synthetic */ kotlinx.coroutines.sync.a f46827d;

                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    final /* synthetic */ Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> f46828e;

                    /* JADX INFO: renamed from: androidx.lifecycle.j1$a$a$a$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: RepeatOnLifecycle.kt */
                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
                    @DebugMetadata(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1", f = "RepeatOnLifecycle.kt", i = {}, l = {org.objectweb.asm.w.W1}, m = "invokeSuspend", n = {}, s = {})
                    static final class C0413a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        int f46829a;

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        private /* synthetic */ Object f46830b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        final /* synthetic */ Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> f46831c;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        C0413a(Function2<? super kotlinx.coroutines.r0, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C0413a> continuation) {
                            super(2, continuation);
                            this.f46831c = function2;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            C0413a c0413a = new C0413a(this.f46831c, continuation);
                            c0413a.f46830b = obj;
                            return c0413a;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            int i10 = this.f46829a;
                            if (i10 == 0) {
                                ResultKt.n(obj);
                                kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) this.f46830b;
                                Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> function2 = this.f46831c;
                                this.f46829a = 1;
                                if (function2.invoke(r0Var, this) == coroutineSingletons) {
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
                            return ((C0413a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    C0412a(kotlinx.coroutines.sync.a aVar, Function2<? super kotlinx.coroutines.r0, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C0412a> continuation) {
                        super(2, continuation);
                        this.f46827d = aVar;
                        this.f46828e = function2;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C0412a(this.f46827d, this.f46828e, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) throws Throwable {
                        kotlinx.coroutines.sync.a aVar;
                        Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> function2;
                        kotlinx.coroutines.sync.a aVar2;
                        Throwable th;
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i10 = this.f46826c;
                        try {
                            if (i10 == 0) {
                                ResultKt.n(obj);
                                aVar = this.f46827d;
                                function2 = this.f46828e;
                                this.f46824a = aVar;
                                this.f46825b = function2;
                                this.f46826c = 1;
                                if (aVar.h(null, this) != coroutineSingletons) {
                                }
                                return coroutineSingletons;
                            }
                            if (i10 != 1) {
                                if (i10 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                aVar2 = (kotlinx.coroutines.sync.a) this.f46824a;
                                try {
                                    ResultKt.n(obj);
                                    Unit unit = Unit.f107790a;
                                    aVar2.i(null);
                                    return unit;
                                } catch (Throwable th2) {
                                    th = th2;
                                    aVar2.i(null);
                                    throw th;
                                }
                            }
                            function2 = (Function2) this.f46825b;
                            kotlinx.coroutines.sync.a aVar3 = (kotlinx.coroutines.sync.a) this.f46824a;
                            ResultKt.n(obj);
                            aVar = aVar3;
                            C0413a c0413a = new C0413a(function2, null);
                            this.f46824a = aVar;
                            this.f46825b = null;
                            this.f46826c = 2;
                            if (kotlinx.coroutines.s0.g(c0413a, this) != coroutineSingletons) {
                                aVar2 = aVar;
                                Unit unit2 = Unit.f107790a;
                                aVar2.i(null);
                                return unit2;
                            }
                            return coroutineSingletons;
                        } catch (Throwable th3) {
                            aVar2 = aVar;
                            th = th3;
                            aVar2.i(null);
                            throw th;
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                    public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                        return ((C0412a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                C0411a(d0.a aVar, Ref.ObjectRef<kotlinx.coroutines.m2> objectRef, kotlinx.coroutines.r0 r0Var, d0.a aVar2, kotlinx.coroutines.n<? super Unit> nVar, kotlinx.coroutines.sync.a aVar3, Function2<? super kotlinx.coroutines.r0, ? super Continuation<? super Unit>, ? extends Object> function2) {
                    this.f46817a = aVar;
                    this.f46818b = objectRef;
                    this.f46819c = r0Var;
                    this.f46820d = aVar2;
                    this.f46821e = nVar;
                    this.f46822f = aVar3;
                    this.f46823g = function2;
                }

                /* JADX WARN: Type inference failed for: r9v4, types: [T, kotlinx.coroutines.m2] */
                @Override // androidx.lifecycle.j0
                public final void k(o0 o0Var, d0.a event) {
                    Intrinsics.p(o0Var, "<unused var>");
                    Intrinsics.p(event, "event");
                    if (event == this.f46817a) {
                        this.f46818b.f108336a = kotlinx.coroutines.k.f(this.f46819c, null, null, new C0412a(this.f46822f, this.f46823g, null), 3, null);
                        return;
                    }
                    if (event == this.f46820d) {
                        kotlinx.coroutines.m2 m2Var = this.f46818b.f108336a;
                        if (m2Var != null) {
                            m2.a.b(m2Var, null, 1, null);
                        }
                        this.f46818b.f108336a = null;
                    }
                    if (event == d0.a.ON_DESTROY) {
                        kotlinx.coroutines.n<Unit> nVar = this.f46821e;
                        Result.Companion companion = Result.f107742b;
                        nVar.resumeWith(Unit.f107790a);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0410a(d0 d0Var, d0.b bVar, kotlinx.coroutines.r0 r0Var, Function2<? super kotlinx.coroutines.r0, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C0410a> continuation) {
                super(2, continuation);
                this.f46813h = d0Var;
                this.f46814i = bVar;
                this.f46815j = r0Var;
                this.f46816k = function2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0410a(this.f46813h, this.f46814i, this.f46815j, this.f46816k, continuation);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:23:0x0097  */
            /* JADX WARN: Removed duplicated region for block: B:26:0x00a0  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x00b1  */
            /* JADX WARN: Removed duplicated region for block: B:36:0x00ba  */
            /* JADX WARN: Removed duplicated region for block: B:42:? A[SYNTHETIC] */
            /* JADX WARN: Type inference failed for: r4v3, types: [T, androidx.lifecycle.j1$a$a$a, androidx.lifecycle.n0] */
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
                Ref.ObjectRef objectRef;
                Throwable th;
                Ref.ObjectRef objectRef2;
                kotlinx.coroutines.m2 m2Var;
                j0 j0Var;
                kotlinx.coroutines.m2 m2Var2;
                j0 j0Var2;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f46812g;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    if (this.f46813h.d() == d0.b.DESTROYED) {
                        return Unit.f107790a;
                    }
                    Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                    objectRef = new Ref.ObjectRef();
                    try {
                        d0.b bVar = this.f46814i;
                        d0 d0Var = this.f46813h;
                        kotlinx.coroutines.r0 r0Var = this.f46815j;
                        Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> function2 = this.f46816k;
                        this.f46806a = objectRef3;
                        this.f46807b = objectRef;
                        this.f46808c = bVar;
                        this.f46809d = d0Var;
                        this.f46810e = r0Var;
                        this.f46811f = function2;
                        this.f46812g = 1;
                        kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(this), 1);
                        pVar.j0();
                        d0.a.C0408a c0408a = d0.a.Companion;
                        ?? c0411a = new C0411a(c0408a.d(bVar), objectRef3, r0Var, c0408a.a(bVar), pVar, kotlinx.coroutines.sync.g.b(false, 1, null), function2);
                        objectRef.f108336a = c0411a;
                        d0Var.c(c0411a);
                        if (pVar.x() == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        objectRef2 = objectRef3;
                        m2Var2 = (kotlinx.coroutines.m2) objectRef2.f108336a;
                        if (m2Var2 != null) {
                        }
                        j0Var2 = (j0) objectRef.f108336a;
                        if (j0Var2 != null) {
                        }
                        return Unit.f107790a;
                    } catch (Throwable th2) {
                        th = th2;
                        objectRef2 = objectRef3;
                        m2Var = (kotlinx.coroutines.m2) objectRef2.f108336a;
                        if (m2Var != null) {
                            m2.a.b(m2Var, null, 1, null);
                        }
                        j0Var = (j0) objectRef.f108336a;
                        if (j0Var != null) {
                            throw th;
                        }
                        this.f46813h.g(j0Var);
                        throw th;
                    }
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                objectRef = (Ref.ObjectRef) this.f46807b;
                objectRef2 = (Ref.ObjectRef) this.f46806a;
                try {
                    ResultKt.n(obj);
                    m2Var2 = (kotlinx.coroutines.m2) objectRef2.f108336a;
                    if (m2Var2 != null) {
                        m2.a.b(m2Var2, null, 1, null);
                    }
                    j0Var2 = (j0) objectRef.f108336a;
                    if (j0Var2 != null) {
                        this.f46813h.g(j0Var2);
                    }
                    return Unit.f107790a;
                } catch (Throwable th3) {
                    th = th3;
                    m2Var = (kotlinx.coroutines.m2) objectRef2.f108336a;
                    if (m2Var != null) {
                    }
                    j0Var = (j0) objectRef.f108336a;
                    if (j0Var != null) {
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((C0410a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(d0 d0Var, d0.b bVar, Function2<? super kotlinx.coroutines.r0, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f46803c = d0Var;
            this.f46804d = bVar;
            this.f46805e = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f46803c, this.f46804d, this.f46805e, continuation);
            aVar.f46802b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f46801a;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) this.f46802b;
                w2 w2VarU0 = kotlinx.coroutines.j1.e().U0();
                C0410a c0410a = new C0410a(this.f46803c, this.f46804d, r0Var, this.f46805e, null);
                this.f46801a = 1;
                if (kotlinx.coroutines.i.h(w2VarU0, c0410a, this) == coroutineSingletons) {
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
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    @qd.m
    public static final Object a(@qd.l d0 d0Var, @qd.l d0.b bVar, @qd.l Function2<? super kotlinx.coroutines.r0, ? super Continuation<? super Unit>, ? extends Object> function2, @qd.l Continuation<? super Unit> continuation) {
        if (bVar == d0.b.INITIALIZED) {
            throw new IllegalArgumentException("repeatOnLifecycle cannot start work with the INITIALIZED lifecycle state.");
        }
        if (d0Var.d() == d0.b.DESTROYED) {
            return Unit.f107790a;
        }
        Object objG = kotlinx.coroutines.s0.g(new a(d0Var, bVar, function2, null), continuation);
        return objG == CoroutineSingletons.COROUTINE_SUSPENDED ? objG : Unit.f107790a;
    }

    @qd.m
    public static final Object b(@qd.l o0 o0Var, @qd.l d0.b bVar, @qd.l Function2<? super kotlinx.coroutines.r0, ? super Continuation<? super Unit>, ? extends Object> function2, @qd.l Continuation<? super Unit> continuation) {
        Object objA = a(o0Var.getLifecycle(), bVar, function2, continuation);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : Unit.f107790a;
    }
}