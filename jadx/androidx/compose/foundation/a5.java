package androidx.compose.foundation;

import androidx.compose.runtime.a9;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.sync.a;

/* JADX INFO: compiled from: MutatorMutex.kt */
/* JADX INFO: loaded from: classes.dex */
@a9
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ>\u0010\u000f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\t2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u001c\u0010\u000e\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010JW\u0010\u0015\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0011\"\u0004\b\u0001\u0010\t2\u0006\u0010\u0012\u001a\u00028\u00002\b\b\u0002\u0010\u000b\u001a\u00020\n2'\u0010\u000e\u001a#\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0013¢\u0006\u0002\b\u0014H\u0086@¢\u0006\u0004\b\u0015\u0010\u0016J\u001e\u0010\u0019\u001a\u00020\u00182\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0017H\u0086\b¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u001d\u0010\u0003R(\u0010\"\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u001ej\n\u0012\u0006\u0012\u0004\u0018\u00010\u0004`\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006'"}, d2 = {"Landroidx/compose/foundation/a5;", "", "<init>", "()V", "Landroidx/compose/foundation/a5$a;", "mutator", "", "j", "(Landroidx/compose/foundation/a5$a;)V", "R", "Landroidx/compose/foundation/z4;", "priority", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "block", "d", "(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T", "receiver", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "f", "(Ljava/lang/Object;Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function0;", "", "i", "(Lkotlin/jvm/functions/Function0;)Z", "h", "()Z", "k", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/foundation/AtomicReference;", "a", "Ljava/util/concurrent/atomic/AtomicReference;", "currentMutator", "Lkotlinx/coroutines/sync/a;", "b", "Lkotlinx/coroutines/sync/a;", "mutex", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f7794c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final AtomicReference<a> f7795a = new AtomicReference<>(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.sync.a f7796b = kotlinx.coroutines.sync.g.b(false, 1, null);

    /* JADX INFO: compiled from: MutatorMutex.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0000¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/compose/foundation/a5$a;", "", "Landroidx/compose/foundation/z4;", "priority", "Lkotlinx/coroutines/m2;", "job", "<init>", "(Landroidx/compose/foundation/z4;Lkotlinx/coroutines/m2;)V", "other", "", "a", "(Landroidx/compose/foundation/a5$a;)Z", "", "b", "()V", "Landroidx/compose/foundation/z4;", "d", "()Landroidx/compose/foundation/z4;", "Lkotlinx/coroutines/m2;", "c", "()Lkotlinx/coroutines/m2;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final z4 f7797a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final kotlinx.coroutines.m2 f7798b;

        public a(@qd.l z4 z4Var, @qd.l kotlinx.coroutines.m2 m2Var) {
            this.f7797a = z4Var;
            this.f7798b = m2Var;
        }

        public final boolean a(@qd.l a aVar) {
            return this.f7797a.compareTo(aVar.f7797a) >= 0;
        }

        public final void b() {
            this.f7798b.d(new MutationInterruptedException());
        }

        @qd.l
        public final kotlinx.coroutines.m2 c() {
            return this.f7798b;
        }

        @qd.l
        public final z4 d() {
            return this.f7797a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: MutatorMutex.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lkotlinx/coroutines/r0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.MutatorMutex$mutate$2", f = "MutatorMutex.kt", i = {0, 0, 1, 1}, l = {212, 127}, m = "invokeSuspend", n = {"mutator", "$this$withLock_u24default$iv", "mutator", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nMutatorMutex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MutatorMutex.kt\nandroidx/compose/foundation/MutatorMutex$mutate$2\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,206:1\n116#2,11:207\n*S KotlinDebug\n*F\n+ 1 MutatorMutex.kt\nandroidx/compose/foundation/MutatorMutex$mutate$2\n*L\n125#1:207,11\n*E\n"})
    static final class b<R> extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super R>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f7799a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f7800b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f7801c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f7802d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private /* synthetic */ Object f7803e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ z4 f7804f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ a5 f7805g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function1<Continuation<? super R>, Object> f7806h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(z4 z4Var, a5 a5Var, Function1<? super Continuation<? super R>, ? extends Object> function1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f7804f = z4Var;
            this.f7805g = a5Var;
            this.f7806h = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f7804f, this.f7805g, this.f7806h, continuation);
            bVar.f7803e = obj;
            return bVar;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [int, kotlinx.coroutines.sync.a] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.sync.a aVar;
            a aVar2;
            a5 a5Var;
            Function1<Continuation<? super R>, Object> function1;
            Throwable th;
            a5 a5Var2;
            a aVar3;
            kotlinx.coroutines.sync.a aVar4;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            ?? r12 = this.f7802d;
            try {
                try {
                    if (r12 == 0) {
                        ResultKt.n(obj);
                        kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) this.f7803e;
                        z4 z4Var = this.f7804f;
                        CoroutineContext.Element elementE = r0Var.getCoroutineContext().e(kotlinx.coroutines.m2.Z1);
                        Intrinsics.m(elementE);
                        a aVar5 = new a(z4Var, (kotlinx.coroutines.m2) elementE);
                        this.f7805g.j(aVar5);
                        aVar = this.f7805g.f7796b;
                        Function1<Continuation<? super R>, Object> function12 = this.f7806h;
                        a5 a5Var3 = this.f7805g;
                        this.f7803e = aVar5;
                        this.f7799a = aVar;
                        this.f7800b = function12;
                        this.f7801c = a5Var3;
                        this.f7802d = 1;
                        if (aVar.h(null, this) != coroutineSingletons) {
                            aVar2 = aVar5;
                            a5Var = a5Var3;
                            function1 = function12;
                        }
                        return coroutineSingletons;
                    }
                    if (r12 != 1) {
                        if (r12 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        a5Var2 = (a5) this.f7800b;
                        aVar4 = (kotlinx.coroutines.sync.a) this.f7799a;
                        aVar3 = (a) this.f7803e;
                        try {
                            ResultKt.n(obj);
                            androidx.compose.animation.core.a2.a(a5Var2.f7795a, aVar3, null);
                            aVar4.i(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            androidx.compose.animation.core.a2.a(a5Var2.f7795a, aVar3, null);
                            throw th;
                        }
                    }
                    a5Var = (a5) this.f7801c;
                    function1 = (Function1) this.f7800b;
                    kotlinx.coroutines.sync.a aVar6 = (kotlinx.coroutines.sync.a) this.f7799a;
                    aVar2 = (a) this.f7803e;
                    ResultKt.n(obj);
                    aVar = aVar6;
                    this.f7803e = aVar2;
                    this.f7799a = aVar;
                    this.f7800b = a5Var;
                    this.f7801c = null;
                    this.f7802d = 2;
                    Object objInvoke = function1.invoke(this);
                    if (objInvoke != coroutineSingletons) {
                        a5Var2 = a5Var;
                        aVar4 = aVar;
                        obj = objInvoke;
                        aVar3 = aVar2;
                        androidx.compose.animation.core.a2.a(a5Var2.f7795a, aVar3, null);
                        aVar4.i(null);
                        return obj;
                    }
                    return coroutineSingletons;
                } catch (Throwable th3) {
                    th = th3;
                    a5Var2 = a5Var;
                    aVar3 = aVar2;
                    androidx.compose.animation.core.a2.a(a5Var2.f7795a, aVar3, null);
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
    /* JADX INFO: compiled from: MutatorMutex.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lkotlinx/coroutines/r0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.MutatorMutex$mutateWith$2", f = "MutatorMutex.kt", i = {0, 0, 1, 1}, l = {212, org.objectweb.asm.w.f117646b3}, m = "invokeSuspend", n = {"mutator", "$this$withLock_u24default$iv", "mutator", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nMutatorMutex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MutatorMutex.kt\nandroidx/compose/foundation/MutatorMutex$mutateWith$2\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,206:1\n116#2,11:207\n*S KotlinDebug\n*F\n+ 1 MutatorMutex.kt\nandroidx/compose/foundation/MutatorMutex$mutateWith$2\n*L\n165#1:207,11\n*E\n"})
    static final class c<R> extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super R>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f7807a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f7808b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f7809c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f7810d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f7811e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private /* synthetic */ Object f7812f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ z4 f7813g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ a5 f7814h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Function2<T, Continuation<? super R>, Object> f7815i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ T f7816j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(z4 z4Var, a5 a5Var, Function2<? super T, ? super Continuation<? super R>, ? extends Object> function2, T t10, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f7813g = z4Var;
            this.f7814h = a5Var;
            this.f7815i = function2;
            this.f7816j = t10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f7813g, this.f7814h, this.f7815i, this.f7816j, continuation);
            cVar.f7812f = obj;
            return cVar;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [int, kotlinx.coroutines.sync.a] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.sync.a aVar;
            Function2 function2;
            a aVar2;
            a5 a5Var;
            Object obj2;
            Throwable th;
            a5 a5Var2;
            a aVar3;
            kotlinx.coroutines.sync.a aVar4;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            ?? r12 = this.f7811e;
            try {
                try {
                    if (r12 == 0) {
                        ResultKt.n(obj);
                        kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) this.f7812f;
                        z4 z4Var = this.f7813g;
                        CoroutineContext.Element elementE = r0Var.getCoroutineContext().e(kotlinx.coroutines.m2.Z1);
                        Intrinsics.m(elementE);
                        a aVar5 = new a(z4Var, (kotlinx.coroutines.m2) elementE);
                        this.f7814h.j(aVar5);
                        aVar = this.f7814h.f7796b;
                        function2 = this.f7815i;
                        Object obj3 = this.f7816j;
                        a5 a5Var3 = this.f7814h;
                        this.f7812f = aVar5;
                        this.f7807a = aVar;
                        this.f7808b = function2;
                        this.f7809c = obj3;
                        this.f7810d = a5Var3;
                        this.f7811e = 1;
                        if (aVar.h(null, this) != coroutineSingletons) {
                            aVar2 = aVar5;
                            a5Var = a5Var3;
                            obj2 = obj3;
                        }
                        return coroutineSingletons;
                    }
                    if (r12 != 1) {
                        if (r12 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        a5Var2 = (a5) this.f7808b;
                        aVar4 = (kotlinx.coroutines.sync.a) this.f7807a;
                        aVar3 = (a) this.f7812f;
                        try {
                            ResultKt.n(obj);
                            androidx.compose.animation.core.a2.a(a5Var2.f7795a, aVar3, null);
                            aVar4.i(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            androidx.compose.animation.core.a2.a(a5Var2.f7795a, aVar3, null);
                            throw th;
                        }
                    }
                    a5Var = (a5) this.f7810d;
                    obj2 = this.f7809c;
                    function2 = (Function2) this.f7808b;
                    kotlinx.coroutines.sync.a aVar6 = (kotlinx.coroutines.sync.a) this.f7807a;
                    aVar2 = (a) this.f7812f;
                    ResultKt.n(obj);
                    aVar = aVar6;
                    this.f7812f = aVar2;
                    this.f7807a = aVar;
                    this.f7808b = a5Var;
                    this.f7809c = null;
                    this.f7810d = null;
                    this.f7811e = 2;
                    Object objInvoke = function2.invoke(obj2, this);
                    if (objInvoke != coroutineSingletons) {
                        a5Var2 = a5Var;
                        aVar4 = aVar;
                        obj = objInvoke;
                        aVar3 = aVar2;
                        androidx.compose.animation.core.a2.a(a5Var2.f7795a, aVar3, null);
                        aVar4.i(null);
                        return obj;
                    }
                    return coroutineSingletons;
                } catch (Throwable th3) {
                    th = th3;
                    a5Var2 = a5Var;
                    aVar3 = aVar2;
                    androidx.compose.animation.core.a2.a(a5Var2.f7795a, aVar3, null);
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

    public static /* synthetic */ Object e(a5 a5Var, z4 z4Var, Function1 function1, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z4Var = z4.Default;
        }
        return a5Var.d(z4Var, function1, continuation);
    }

    public static /* synthetic */ Object g(a5 a5Var, Object obj, z4 z4Var, Function2 function2, Continuation continuation, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            z4Var = z4.Default;
        }
        return a5Var.f(obj, z4Var, function2, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j(a aVar) {
        a aVar2;
        do {
            aVar2 = this.f7795a.get();
            if (aVar2 != null && !aVar.a(aVar2)) {
                throw new CancellationException("Current mutation had a higher priority");
            }
        } while (!androidx.compose.animation.core.a2.a(this.f7795a, aVar2, aVar));
        if (aVar2 != null) {
            aVar2.b();
        }
    }

    @qd.m
    public final <R> Object d(@qd.l z4 z4Var, @qd.l Function1<? super Continuation<? super R>, ? extends Object> function1, @qd.l Continuation<? super R> continuation) {
        return kotlinx.coroutines.s0.g(new b(z4Var, this, function1, null), continuation);
    }

    @qd.m
    public final <T, R> Object f(T t10, @qd.l z4 z4Var, @qd.l Function2<? super T, ? super Continuation<? super R>, ? extends Object> function2, @qd.l Continuation<? super R> continuation) {
        return kotlinx.coroutines.s0.g(new c(z4Var, this, function2, t10, null), continuation);
    }

    @PublishedApi
    public final boolean h() {
        return a.C1204a.c(this.f7796b, null, 1, null);
    }

    public final boolean i(@qd.l Function0<Unit> function0) {
        boolean zH = h();
        if (!zH) {
            return zH;
        }
        try {
            function0.invoke();
            return zH;
        } finally {
            k();
        }
    }

    @PublishedApi
    public final void k() {
        a.C1204a.d(this.f7796b, null, 1, null);
    }
}