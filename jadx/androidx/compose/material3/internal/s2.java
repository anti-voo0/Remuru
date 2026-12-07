package androidx.compose.material3.internal;

import androidx.compose.foundation.z4;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.m2;
import kotlinx.coroutines.sync.a;

/* JADX INFO: compiled from: InternalMutatorMutex.kt */
/* JADX INFO: loaded from: classes.dex */
@a9
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ>\u0010\u000f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\t2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u001c\u0010\u000e\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010JW\u0010\u0015\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0011\"\u0004\b\u0001\u0010\t2\u0006\u0010\u0012\u001a\u00028\u00002\b\b\u0002\u0010\u000b\u001a\u00020\n2'\u0010\u000e\u001a#\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0013¢\u0006\u0002\b\u0014H\u0086@¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0019\u001a\u00020\u00182\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0017¢\u0006\u0004\b\u0019\u0010\u001aR(\u0010\u001f\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u001bj\n\u0012\u0006\u0012\u0004\u0018\u00010\u0004`\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Landroidx/compose/material3/internal/s2;", "", "<init>", "()V", "Landroidx/compose/material3/internal/s2$a;", "mutator", "", "i", "(Landroidx/compose/material3/internal/s2$a;)V", "R", "Landroidx/compose/foundation/z4;", "priority", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "block", "d", "(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T", "receiver", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "f", "(Ljava/lang/Object;Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function0;", "", "h", "(Lkotlin/jvm/functions/Function0;)Z", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/material3/internal/InternalAtomicReference;", "a", "Ljava/util/concurrent/atomic/AtomicReference;", "currentMutator", "Lkotlinx/coroutines/sync/a;", "b", "Lkotlinx/coroutines/sync/a;", "mutex", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class s2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f23463c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final AtomicReference<a> f23464a = new AtomicReference<>(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.sync.a f23465b = kotlinx.coroutines.sync.g.b(false, 1, null);

    /* JADX INFO: compiled from: InternalMutatorMutex.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0000¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/compose/material3/internal/s2$a;", "", "Landroidx/compose/foundation/z4;", "priority", "Lkotlinx/coroutines/m2;", "job", "<init>", "(Landroidx/compose/foundation/z4;Lkotlinx/coroutines/m2;)V", "other", "", "a", "(Landroidx/compose/material3/internal/s2$a;)Z", "", "b", "()V", "Landroidx/compose/foundation/z4;", "d", "()Landroidx/compose/foundation/z4;", "Lkotlinx/coroutines/m2;", "c", "()Lkotlinx/coroutines/m2;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final z4 f23466a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final kotlinx.coroutines.m2 f23467b;

        public a(@qd.l z4 z4Var, @qd.l kotlinx.coroutines.m2 m2Var) {
            this.f23466a = z4Var;
            this.f23467b = m2Var;
        }

        public final boolean a(@qd.l a aVar) {
            return this.f23466a.compareTo(aVar.f23466a) >= 0;
        }

        public final void b() {
            m2.a.b(this.f23467b, null, 1, null);
        }

        @qd.l
        public final kotlinx.coroutines.m2 c() {
            return this.f23467b;
        }

        @qd.l
        public final z4 d() {
            return this.f23466a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: InternalMutatorMutex.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lkotlinx/coroutines/r0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.internal.InternalMutatorMutex$mutate$2", f = "InternalMutatorMutex.kt", i = {0, 0, 1, 1}, l = {org.objectweb.asm.w.f117706n3, org.objectweb.asm.w.P1}, m = "invokeSuspend", n = {"mutator", "$this$withLock_u24default$iv", "mutator", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1"})
    @SourceDebugExtension({"SMAP\nInternalMutatorMutex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalMutatorMutex.kt\nandroidx/compose/material3/internal/InternalMutatorMutex$mutate$2\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,174:1\n116#2,10:175\n*S KotlinDebug\n*F\n+ 1 InternalMutatorMutex.kt\nandroidx/compose/material3/internal/InternalMutatorMutex$mutate$2\n*L\n101#1:175,10\n*E\n"})
    static final class b<R> extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super R>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f23468a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f23469b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f23470c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f23471d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private /* synthetic */ Object f23472e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ z4 f23473f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ s2 f23474g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function1<Continuation<? super R>, Object> f23475h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(z4 z4Var, s2 s2Var, Function1<? super Continuation<? super R>, ? extends Object> function1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f23473f = z4Var;
            this.f23474g = s2Var;
            this.f23475h = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f23473f, this.f23474g, this.f23475h, continuation);
            bVar.f23472e = obj;
            return bVar;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [int, kotlinx.coroutines.sync.a] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.sync.a aVar;
            a aVar2;
            s2 s2Var;
            Function1<Continuation<? super R>, Object> function1;
            Throwable th;
            s2 s2Var2;
            a aVar3;
            kotlinx.coroutines.sync.a aVar4;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            ?? r12 = this.f23471d;
            try {
                try {
                    if (r12 == 0) {
                        ResultKt.n(obj);
                        kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) this.f23472e;
                        z4 z4Var = this.f23473f;
                        CoroutineContext.Element elementE = r0Var.getCoroutineContext().e(kotlinx.coroutines.m2.Z1);
                        Intrinsics.m(elementE);
                        a aVar5 = new a(z4Var, (kotlinx.coroutines.m2) elementE);
                        this.f23474g.i(aVar5);
                        aVar = this.f23474g.f23465b;
                        Function1<Continuation<? super R>, Object> function12 = this.f23475h;
                        s2 s2Var3 = this.f23474g;
                        this.f23472e = aVar5;
                        this.f23468a = aVar;
                        this.f23469b = function12;
                        this.f23470c = s2Var3;
                        this.f23471d = 1;
                        if (aVar.h(null, this) != coroutineSingletons) {
                            aVar2 = aVar5;
                            s2Var = s2Var3;
                            function1 = function12;
                        }
                        return coroutineSingletons;
                    }
                    if (r12 != 1) {
                        if (r12 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        s2Var2 = (s2) this.f23469b;
                        aVar4 = (kotlinx.coroutines.sync.a) this.f23468a;
                        aVar3 = (a) this.f23472e;
                        try {
                            ResultKt.n(obj);
                            androidx.compose.animation.core.a2.a(s2Var2.f23464a, aVar3, null);
                            aVar4.i(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            androidx.compose.animation.core.a2.a(s2Var2.f23464a, aVar3, null);
                            throw th;
                        }
                    }
                    s2Var = (s2) this.f23470c;
                    function1 = (Function1) this.f23469b;
                    kotlinx.coroutines.sync.a aVar6 = (kotlinx.coroutines.sync.a) this.f23468a;
                    aVar2 = (a) this.f23472e;
                    ResultKt.n(obj);
                    aVar = aVar6;
                    this.f23472e = aVar2;
                    this.f23468a = aVar;
                    this.f23469b = s2Var;
                    this.f23470c = null;
                    this.f23471d = 2;
                    Object objInvoke = function1.invoke(this);
                    if (objInvoke != coroutineSingletons) {
                        s2Var2 = s2Var;
                        aVar4 = aVar;
                        obj = objInvoke;
                        aVar3 = aVar2;
                        androidx.compose.animation.core.a2.a(s2Var2.f23464a, aVar3, null);
                        aVar4.i(null);
                        return obj;
                    }
                    return coroutineSingletons;
                } catch (Throwable th3) {
                    th = th3;
                    s2Var2 = s2Var;
                    aVar3 = aVar2;
                    androidx.compose.animation.core.a2.a(s2Var2.f23464a, aVar3, null);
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
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lkotlinx/coroutines/r0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.internal.InternalMutatorMutex$mutateWith$2", f = "InternalMutatorMutex.kt", i = {0, 0, 1, 1}, l = {org.objectweb.asm.w.f117706n3, org.objectweb.asm.w.C2}, m = "invokeSuspend", n = {"mutator", "$this$withLock_u24default$iv", "mutator", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1"})
    @SourceDebugExtension({"SMAP\nInternalMutatorMutex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalMutatorMutex.kt\nandroidx/compose/material3/internal/InternalMutatorMutex$mutateWith$2\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,174:1\n116#2,10:175\n*S KotlinDebug\n*F\n+ 1 InternalMutatorMutex.kt\nandroidx/compose/material3/internal/InternalMutatorMutex$mutateWith$2\n*L\n140#1:175,10\n*E\n"})
    static final class c<R> extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super R>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f23476a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f23477b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f23478c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f23479d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f23480e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private /* synthetic */ Object f23481f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ z4 f23482g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ s2 f23483h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Function2<T, Continuation<? super R>, Object> f23484i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ T f23485j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(z4 z4Var, s2 s2Var, Function2<? super T, ? super Continuation<? super R>, ? extends Object> function2, T t10, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f23482g = z4Var;
            this.f23483h = s2Var;
            this.f23484i = function2;
            this.f23485j = t10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f23482g, this.f23483h, this.f23484i, this.f23485j, continuation);
            cVar.f23481f = obj;
            return cVar;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [int, kotlinx.coroutines.sync.a] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.sync.a aVar;
            Function2 function2;
            a aVar2;
            s2 s2Var;
            Object obj2;
            Throwable th;
            s2 s2Var2;
            a aVar3;
            kotlinx.coroutines.sync.a aVar4;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            ?? r12 = this.f23480e;
            try {
                try {
                    if (r12 == 0) {
                        ResultKt.n(obj);
                        kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) this.f23481f;
                        z4 z4Var = this.f23482g;
                        CoroutineContext.Element elementE = r0Var.getCoroutineContext().e(kotlinx.coroutines.m2.Z1);
                        Intrinsics.m(elementE);
                        a aVar5 = new a(z4Var, (kotlinx.coroutines.m2) elementE);
                        this.f23483h.i(aVar5);
                        aVar = this.f23483h.f23465b;
                        function2 = this.f23484i;
                        Object obj3 = this.f23485j;
                        s2 s2Var3 = this.f23483h;
                        this.f23481f = aVar5;
                        this.f23476a = aVar;
                        this.f23477b = function2;
                        this.f23478c = obj3;
                        this.f23479d = s2Var3;
                        this.f23480e = 1;
                        if (aVar.h(null, this) != coroutineSingletons) {
                            aVar2 = aVar5;
                            s2Var = s2Var3;
                            obj2 = obj3;
                        }
                        return coroutineSingletons;
                    }
                    if (r12 != 1) {
                        if (r12 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        s2Var2 = (s2) this.f23477b;
                        aVar4 = (kotlinx.coroutines.sync.a) this.f23476a;
                        aVar3 = (a) this.f23481f;
                        try {
                            ResultKt.n(obj);
                            androidx.compose.animation.core.a2.a(s2Var2.f23464a, aVar3, null);
                            aVar4.i(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            androidx.compose.animation.core.a2.a(s2Var2.f23464a, aVar3, null);
                            throw th;
                        }
                    }
                    s2Var = (s2) this.f23479d;
                    obj2 = this.f23478c;
                    function2 = (Function2) this.f23477b;
                    kotlinx.coroutines.sync.a aVar6 = (kotlinx.coroutines.sync.a) this.f23476a;
                    aVar2 = (a) this.f23481f;
                    ResultKt.n(obj);
                    aVar = aVar6;
                    this.f23481f = aVar2;
                    this.f23476a = aVar;
                    this.f23477b = s2Var;
                    this.f23478c = null;
                    this.f23479d = null;
                    this.f23480e = 2;
                    Object objInvoke = function2.invoke(obj2, this);
                    if (objInvoke != coroutineSingletons) {
                        s2Var2 = s2Var;
                        aVar4 = aVar;
                        obj = objInvoke;
                        aVar3 = aVar2;
                        androidx.compose.animation.core.a2.a(s2Var2.f23464a, aVar3, null);
                        aVar4.i(null);
                        return obj;
                    }
                    return coroutineSingletons;
                } catch (Throwable th3) {
                    th = th3;
                    s2Var2 = s2Var;
                    aVar3 = aVar2;
                    androidx.compose.animation.core.a2.a(s2Var2.f23464a, aVar3, null);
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

    public static /* synthetic */ Object e(s2 s2Var, z4 z4Var, Function1 function1, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z4Var = z4.Default;
        }
        return s2Var.d(z4Var, function1, continuation);
    }

    public static /* synthetic */ Object g(s2 s2Var, Object obj, z4 z4Var, Function2 function2, Continuation continuation, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            z4Var = z4.Default;
        }
        return s2Var.f(obj, z4Var, function2, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i(a aVar) {
        a aVar2;
        do {
            aVar2 = this.f23464a.get();
            if (aVar2 != null && !aVar.a(aVar2)) {
                throw new CancellationException("Current mutation had a higher priority");
            }
        } while (!androidx.compose.animation.core.a2.a(this.f23464a, aVar2, aVar));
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

    public final boolean h(@qd.l Function0<Unit> function0) {
        boolean zC = a.C1204a.c(this.f23465b, null, 1, null);
        if (!zC) {
            return zC;
        }
        try {
            function0.invoke();
            return zC;
        } finally {
            a.C1204a.d(this.f23465b, null, 1, null);
        }
    }
}