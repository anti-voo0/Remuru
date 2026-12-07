package androidx.compose.animation.core;

import androidx.compose.runtime.a9;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: InternalMutatorMutex.kt */
/* JADX INFO: loaded from: classes.dex */
@a9
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ>\u0010\u000f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\t2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u001c\u0010\u000e\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010JW\u0010\u0015\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0011\"\u0004\b\u0001\u0010\t2\u0006\u0010\u0012\u001a\u00028\u00002\b\b\u0002\u0010\u000b\u001a\u00020\n2'\u0010\u000e\u001a#\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0013¢\u0006\u0002\b\u0014H\u0086@¢\u0006\u0004\b\u0015\u0010\u0016R(\u0010\u001b\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0017j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0004`\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Landroidx/compose/animation/core/b2;", "", "<init>", "()V", "Landroidx/compose/animation/core/b2$a;", "mutator", "", "h", "(Landroidx/compose/animation/core/b2$a;)V", "R", "Landroidx/compose/animation/core/z1;", "priority", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "block", "d", "(Landroidx/compose/animation/core/z1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T", "receiver", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "f", "(Ljava/lang/Object;Landroidx/compose/animation/core/z1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/animation/core/AtomicReference;", "a", "Ljava/util/concurrent/atomic/AtomicReference;", "currentMutator", "Lkotlinx/coroutines/sync/a;", "b", "Lkotlinx/coroutines/sync/a;", "mutex", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f6431c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final AtomicReference<a> f6432a = new AtomicReference<>(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.sync.a f6433b = kotlinx.coroutines.sync.g.b(false, 1, null);

    /* JADX INFO: compiled from: InternalMutatorMutex.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0000¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/compose/animation/core/b2$a;", "", "Landroidx/compose/animation/core/z1;", "priority", "Lkotlinx/coroutines/m2;", "job", "<init>", "(Landroidx/compose/animation/core/z1;Lkotlinx/coroutines/m2;)V", "other", "", "a", "(Landroidx/compose/animation/core/b2$a;)Z", "", "b", "()V", "Landroidx/compose/animation/core/z1;", "d", "()Landroidx/compose/animation/core/z1;", "Lkotlinx/coroutines/m2;", "c", "()Lkotlinx/coroutines/m2;", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final z1 f6434a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final kotlinx.coroutines.m2 f6435b;

        public a(@qd.l z1 z1Var, @qd.l kotlinx.coroutines.m2 m2Var) {
            this.f6434a = z1Var;
            this.f6435b = m2Var;
        }

        public final boolean a(@qd.l a aVar) {
            return this.f6434a.compareTo(aVar.f6434a) >= 0;
        }

        public final void b() {
            this.f6435b.d(new MutationInterruptedException());
        }

        @qd.l
        public final kotlinx.coroutines.m2 c() {
            return this.f6435b;
        }

        @qd.l
        public final z1 d() {
            return this.f6434a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: InternalMutatorMutex.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lkotlinx/coroutines/r0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.animation.core.MutatorMutex$mutate$2", f = "InternalMutatorMutex.kt", i = {0, 0, 1, 1}, l = {org.objectweb.asm.w.f117701m3, 126}, m = "invokeSuspend", n = {"mutator", "$this$withLock_u24default$iv", "mutator", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nInternalMutatorMutex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalMutatorMutex.kt\nandroidx/compose/animation/core/MutatorMutex$mutate$2\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,172:1\n116#2,11:173\n*S KotlinDebug\n*F\n+ 1 InternalMutatorMutex.kt\nandroidx/compose/animation/core/MutatorMutex$mutate$2\n*L\n124#1:173,11\n*E\n"})
    static final class b<R> extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super R>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f6436a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f6437b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f6438c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f6439d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private /* synthetic */ Object f6440e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ z1 f6441f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ b2 f6442g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function1<Continuation<? super R>, Object> f6443h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(z1 z1Var, b2 b2Var, Function1<? super Continuation<? super R>, ? extends Object> function1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f6441f = z1Var;
            this.f6442g = b2Var;
            this.f6443h = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f6441f, this.f6442g, this.f6443h, continuation);
            bVar.f6440e = obj;
            return bVar;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [int, kotlinx.coroutines.sync.a] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.sync.a aVar;
            a aVar2;
            b2 b2Var;
            Function1<Continuation<? super R>, Object> function1;
            Throwable th;
            b2 b2Var2;
            a aVar3;
            kotlinx.coroutines.sync.a aVar4;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            ?? r12 = this.f6439d;
            try {
                try {
                    if (r12 == 0) {
                        ResultKt.n(obj);
                        kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) this.f6440e;
                        z1 z1Var = this.f6441f;
                        CoroutineContext.Element elementE = r0Var.getCoroutineContext().e(kotlinx.coroutines.m2.Z1);
                        Intrinsics.m(elementE);
                        a aVar5 = new a(z1Var, (kotlinx.coroutines.m2) elementE);
                        this.f6442g.h(aVar5);
                        aVar = this.f6442g.f6433b;
                        Function1<Continuation<? super R>, Object> function12 = this.f6443h;
                        b2 b2Var3 = this.f6442g;
                        this.f6440e = aVar5;
                        this.f6436a = aVar;
                        this.f6437b = function12;
                        this.f6438c = b2Var3;
                        this.f6439d = 1;
                        if (aVar.h(null, this) != coroutineSingletons) {
                            aVar2 = aVar5;
                            b2Var = b2Var3;
                            function1 = function12;
                        }
                        return coroutineSingletons;
                    }
                    if (r12 != 1) {
                        if (r12 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        b2Var2 = (b2) this.f6437b;
                        aVar4 = (kotlinx.coroutines.sync.a) this.f6436a;
                        aVar3 = (a) this.f6440e;
                        try {
                            ResultKt.n(obj);
                            a2.a(b2Var2.f6432a, aVar3, null);
                            aVar4.i(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            a2.a(b2Var2.f6432a, aVar3, null);
                            throw th;
                        }
                    }
                    b2Var = (b2) this.f6438c;
                    function1 = (Function1) this.f6437b;
                    kotlinx.coroutines.sync.a aVar6 = (kotlinx.coroutines.sync.a) this.f6436a;
                    aVar2 = (a) this.f6440e;
                    ResultKt.n(obj);
                    aVar = aVar6;
                    this.f6440e = aVar2;
                    this.f6436a = aVar;
                    this.f6437b = b2Var;
                    this.f6438c = null;
                    this.f6439d = 2;
                    Object objInvoke = function1.invoke(this);
                    if (objInvoke != coroutineSingletons) {
                        b2Var2 = b2Var;
                        aVar4 = aVar;
                        obj = objInvoke;
                        aVar3 = aVar2;
                        a2.a(b2Var2.f6432a, aVar3, null);
                        aVar4.i(null);
                        return obj;
                    }
                    return coroutineSingletons;
                } catch (Throwable th3) {
                    th = th3;
                    b2Var2 = b2Var;
                    aVar3 = aVar2;
                    a2.a(b2Var2.f6432a, aVar3, null);
                    throw th;
                }
            } catch (Throwable th4) {
                r12.i(null);
                throw th4;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super R> continuation) {
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: InternalMutatorMutex.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lkotlinx/coroutines/r0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.animation.core.MutatorMutex$mutateWith$2", f = "InternalMutatorMutex.kt", i = {0, 0, 1, 1}, l = {org.objectweb.asm.w.f117701m3, org.objectweb.asm.w.Z2}, m = "invokeSuspend", n = {"mutator", "$this$withLock_u24default$iv", "mutator", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nInternalMutatorMutex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalMutatorMutex.kt\nandroidx/compose/animation/core/MutatorMutex$mutateWith$2\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,172:1\n116#2,11:173\n*S KotlinDebug\n*F\n+ 1 InternalMutatorMutex.kt\nandroidx/compose/animation/core/MutatorMutex$mutateWith$2\n*L\n163#1:173,11\n*E\n"})
    static final class c<R> extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super R>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f6444a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f6445b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f6446c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f6447d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f6448e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private /* synthetic */ Object f6449f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ z1 f6450g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ b2 f6451h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Function2<T, Continuation<? super R>, Object> f6452i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ T f6453j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(z1 z1Var, b2 b2Var, Function2<? super T, ? super Continuation<? super R>, ? extends Object> function2, T t10, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f6450g = z1Var;
            this.f6451h = b2Var;
            this.f6452i = function2;
            this.f6453j = t10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f6450g, this.f6451h, this.f6452i, this.f6453j, continuation);
            cVar.f6449f = obj;
            return cVar;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [int, kotlinx.coroutines.sync.a] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.sync.a aVar;
            Function2 function2;
            a aVar2;
            b2 b2Var;
            Object obj2;
            Throwable th;
            b2 b2Var2;
            a aVar3;
            kotlinx.coroutines.sync.a aVar4;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            ?? r12 = this.f6448e;
            try {
                try {
                    if (r12 == 0) {
                        ResultKt.n(obj);
                        kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) this.f6449f;
                        z1 z1Var = this.f6450g;
                        CoroutineContext.Element elementE = r0Var.getCoroutineContext().e(kotlinx.coroutines.m2.Z1);
                        Intrinsics.m(elementE);
                        a aVar5 = new a(z1Var, (kotlinx.coroutines.m2) elementE);
                        this.f6451h.h(aVar5);
                        aVar = this.f6451h.f6433b;
                        function2 = this.f6452i;
                        Object obj3 = this.f6453j;
                        b2 b2Var3 = this.f6451h;
                        this.f6449f = aVar5;
                        this.f6444a = aVar;
                        this.f6445b = function2;
                        this.f6446c = obj3;
                        this.f6447d = b2Var3;
                        this.f6448e = 1;
                        if (aVar.h(null, this) != coroutineSingletons) {
                            aVar2 = aVar5;
                            b2Var = b2Var3;
                            obj2 = obj3;
                        }
                        return coroutineSingletons;
                    }
                    if (r12 != 1) {
                        if (r12 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        b2Var2 = (b2) this.f6445b;
                        aVar4 = (kotlinx.coroutines.sync.a) this.f6444a;
                        aVar3 = (a) this.f6449f;
                        try {
                            ResultKt.n(obj);
                            a2.a(b2Var2.f6432a, aVar3, null);
                            aVar4.i(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            a2.a(b2Var2.f6432a, aVar3, null);
                            throw th;
                        }
                    }
                    b2Var = (b2) this.f6447d;
                    obj2 = this.f6446c;
                    function2 = (Function2) this.f6445b;
                    kotlinx.coroutines.sync.a aVar6 = (kotlinx.coroutines.sync.a) this.f6444a;
                    aVar2 = (a) this.f6449f;
                    ResultKt.n(obj);
                    aVar = aVar6;
                    this.f6449f = aVar2;
                    this.f6444a = aVar;
                    this.f6445b = b2Var;
                    this.f6446c = null;
                    this.f6447d = null;
                    this.f6448e = 2;
                    Object objInvoke = function2.invoke(obj2, this);
                    if (objInvoke != coroutineSingletons) {
                        b2Var2 = b2Var;
                        aVar4 = aVar;
                        obj = objInvoke;
                        aVar3 = aVar2;
                        a2.a(b2Var2.f6432a, aVar3, null);
                        aVar4.i(null);
                        return obj;
                    }
                    return coroutineSingletons;
                } catch (Throwable th3) {
                    th = th3;
                    b2Var2 = b2Var;
                    aVar3 = aVar2;
                    a2.a(b2Var2.f6432a, aVar3, null);
                    throw th;
                }
            } catch (Throwable th4) {
                r12.i(null);
                throw th4;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super R> continuation) {
            return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public static /* synthetic */ Object e(b2 b2Var, z1 z1Var, Function1 function1, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z1Var = z1.Default;
        }
        return b2Var.d(z1Var, function1, continuation);
    }

    public static /* synthetic */ Object g(b2 b2Var, Object obj, z1 z1Var, Function2 function2, Continuation continuation, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            z1Var = z1.Default;
        }
        return b2Var.f(obj, z1Var, function2, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h(a aVar) {
        a aVar2;
        do {
            aVar2 = this.f6432a.get();
            if (aVar2 != null && !aVar.a(aVar2)) {
                throw new CancellationException("Current mutation had a higher priority");
            }
        } while (!a2.a(this.f6432a, aVar2, aVar));
        if (aVar2 != null) {
            aVar2.b();
        }
    }

    @qd.m
    public final <R> Object d(@qd.l z1 z1Var, @qd.l Function1<? super Continuation<? super R>, ? extends Object> function1, @qd.l Continuation<? super R> continuation) {
        return kotlinx.coroutines.s0.g(new b(z1Var, this, function1, null), continuation);
    }

    @qd.m
    public final <T, R> Object f(T t10, @qd.l z1 z1Var, @qd.l Function2<? super T, ? super Continuation<? super R>, ? extends Object> function2, @qd.l Continuation<? super R> continuation) {
        return kotlinx.coroutines.s0.g(new c(z1Var, this, function2, t10, null), continuation);
    }
}