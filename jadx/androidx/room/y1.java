package androidx.room;

import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.RejectedExecutionException;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RoomDatabase.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\b\u0004\u001a8\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u001c\u0010\u0005\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002H\u0086@¢\u0006\u0004\b\u0006\u0010\u0007\u001a8\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u001c\u0010\u0005\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002H\u0080@¢\u0006\u0004\b\b\u0010\u0007\u001aC\u0010\r\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012'\u0010\f\u001a#\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\t¢\u0006\u0002\b\u000bH\u0082@¢\u0006\u0004\b\r\u0010\u000e\u001a\u001b\u0010\u0012\u001a\u00020\u0011*\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a=\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u001a0\u0019*\u00020\u00012\u0012\u0010\u0016\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00150\u0014\"\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a8\u0010\u001d\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u001c\u0010\u0005\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002H\u0080@¢\u0006\u0004\b\u001d\u0010\u0007¨\u0006\u001e"}, d2 = {"R", "Landroidx/room/u1;", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "block", "h", "(Landroidx/room/u1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i", "Lkotlin/Function2;", "Lkotlinx/coroutines/r0;", "Lkotlin/ExtensionFunctionType;", "transactionBlock", "g", "(Landroidx/room/u1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/coroutines/ContinuationInterceptor;", "dispatcher", "Lkotlin/coroutines/CoroutineContext;", "d", "(Landroidx/room/u1;Lkotlin/coroutines/ContinuationInterceptor;)Lkotlin/coroutines/CoroutineContext;", "", "", "tables", "", "emitInitialState", "Lkotlinx/coroutines/flow/i;", "", "e", "(Landroidx/room/u1;[Ljava/lang/String;Z)Lkotlinx/coroutines/flow/i;", "c", "room-runtime"}, k = 5, mv = {2, 1, 0}, xi = 48, xs = "androidx/room/RoomDatabaseKt")
@SourceDebugExtension({"SMAP\nRoomDatabase.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoomDatabase.android.kt\nandroidx/room/RoomDatabaseKt__RoomDatabase_androidKt\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,2191:1\n318#2,11:2192\n*S KotlinDebug\n*F\n+ 1 RoomDatabase.android.kt\nandroidx/room/RoomDatabaseKt__RoomDatabase_androidKt\n*L\n2077#1:2192,11\n*E\n"})
final /* synthetic */ class y1 {

    /* JADX INFO: compiled from: RoomDatabase.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.n<R> f63017a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ u1 f63018b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<kotlinx.coroutines.r0, Continuation<? super R>, Object> f63019c;

        /* JADX INFO: renamed from: androidx.room.y1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RoomDatabase.android.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.room.RoomDatabaseKt__RoomDatabase_androidKt$startTransactionCoroutine$2$1$1", f = "RoomDatabase.android.kt", i = {}, l = {2087}, m = "invokeSuspend", n = {}, s = {})
        static final class C0598a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f63020a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f63021b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ u1 f63022c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.n<R> f63023d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Function2<kotlinx.coroutines.r0, Continuation<? super R>, Object> f63024e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0598a(u1 u1Var, kotlinx.coroutines.n<? super R> nVar, Function2<? super kotlinx.coroutines.r0, ? super Continuation<? super R>, ? extends Object> function2, Continuation<? super C0598a> continuation) {
                super(2, continuation);
                this.f63022c = u1Var;
                this.f63023d = nVar;
                this.f63024e = function2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0598a c0598a = new C0598a(this.f63022c, this.f63023d, this.f63024e, continuation);
                c0598a.f63021b = obj;
                return c0598a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Continuation continuation;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f63020a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    CoroutineContext.Element elementE = ((kotlinx.coroutines.r0) this.f63021b).getCoroutineContext().e(ContinuationInterceptor.X1);
                    Intrinsics.m(elementE);
                    CoroutineContext coroutineContextD = y1.d(this.f63022c, (ContinuationInterceptor) elementE);
                    Continuation continuation2 = this.f63023d;
                    Result.Companion companion = Result.f107742b;
                    Function2<kotlinx.coroutines.r0, Continuation<? super R>, Object> function2 = this.f63024e;
                    this.f63021b = continuation2;
                    this.f63020a = 1;
                    obj = kotlinx.coroutines.i.h(coroutineContextD, function2, this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    continuation = continuation2;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    continuation = (Continuation) this.f63021b;
                    ResultKt.n(obj);
                }
                Result.b(obj);
                continuation.resumeWith(obj);
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((C0598a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        a(kotlinx.coroutines.n<? super R> nVar, u1 u1Var, Function2<? super kotlinx.coroutines.r0, ? super Continuation<? super R>, ? extends Object> function2) {
            this.f63017a = nVar;
            this.f63018b = u1Var;
            this.f63019c = function2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                kotlinx.coroutines.i.f(this.f63017a.getContext().a(ContinuationInterceptor.X1), new C0598a(this.f63018b, this.f63017a, this.f63019c, null));
            } catch (Throwable th) {
                this.f63017a.i(th);
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: RoomDatabase.android.kt */
    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\n"}, d2 = {"<anonymous>", "R"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.RoomDatabaseKt__RoomDatabase_androidKt$withTransaction$2", f = "RoomDatabase.android.kt", i = {}, l = {2044}, m = "invokeSuspend", n = {}, s = {})
    static final class b<R> extends SuspendLambda implements Function1<Continuation<? super R>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f63025a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ u1 f63026b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function1<Continuation<? super R>, Object> f63027c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(u1 u1Var, Function1<? super Continuation<? super R>, ? extends Object> function1, Continuation<? super b> continuation) {
            super(1, continuation);
            this.f63026b = u1Var;
            this.f63027c = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new b(this.f63026b, this.f63027c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f63025a;
            try {
                if (i10 == 0) {
                    ResultKt.n(obj);
                    this.f63026b.j();
                    Function1<Continuation<? super R>, Object> function1 = this.f63027c;
                    this.f63025a = 1;
                    obj = function1.invoke(this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                }
                this.f63026b.n0();
                return obj;
            } finally {
                this.f63026b.t();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super R> continuation) {
            return ((b) create(continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: RoomDatabase.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lkotlinx/coroutines/r0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.RoomDatabaseKt__RoomDatabase_androidKt$withTransactionContext$transactionBlock$1", f = "RoomDatabase.android.kt", i = {}, l = {2058}, m = "invokeSuspend", n = {}, s = {})
    static final class c<R> extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super R>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f63028a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f63029b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function1<Continuation<? super R>, Object> f63030c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(Function1<? super Continuation<? super R>, ? extends Object> function1, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f63030c = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f63030c, continuation);
            cVar.f63029b = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f63028a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return obj;
            }
            ResultKt.n(obj);
            if (((kotlinx.coroutines.r0) this.f63029b).getCoroutineContext().e(r2.f62586b) == null) {
                throw new IllegalStateException("Expected a TransactionElement in the CoroutineContext but none was found.");
            }
            Function1<Continuation<? super R>, Object> function1 = this.f63030c;
            this.f63028a = 1;
            Object objInvoke = function1.invoke(this);
            return objInvoke == coroutineSingletons ? coroutineSingletons : objInvoke;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super R> continuation) {
            return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    @qd.m
    public static final <R> Object c(@qd.l u1 u1Var, @qd.l Function1<? super Continuation<? super R>, ? extends Object> function1, @qd.l Continuation<? super R> continuation) {
        return (u1Var.Q() && u1Var.Z() && u1Var.R()) ? function1.invoke(continuation) : continuation.getContext().e(z1.f63035a) == null ? function1.invoke(continuation) : i(u1Var, function1, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CoroutineContext d(u1 u1Var, ContinuationInterceptor continuationInterceptor) {
        CoroutineContext coroutineContextP = continuationInterceptor.P(new r2(continuationInterceptor));
        return coroutineContextP.P(new kotlinx.coroutines.internal.h1(coroutineContextP, u1Var.K()));
    }

    @Deprecated(message = "Replaced by equivalent API in InvalidationTracker.", replaceWith = @ReplaceWith(expression = "this.invalidationTracker.createFlow(*tables)", imports = {}))
    @qd.l
    public static final kotlinx.coroutines.flow.i<Set<String>> e(@qd.l u1 u1Var, @qd.l String[] tables, boolean z10) {
        Intrinsics.p(u1Var, "<this>");
        Intrinsics.p(tables, "tables");
        return u1Var.y().o((String[]) Arrays.copyOf(tables, tables.length), z10);
    }

    public static kotlinx.coroutines.flow.i f(u1 u1Var, String[] strArr, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return e(u1Var, strArr, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <R> Object g(u1 u1Var, Function2<? super kotlinx.coroutines.r0, ? super Continuation<? super R>, ? extends Object> function2, Continuation<? super R> continuation) {
        kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(continuation), 1);
        pVar.j0();
        try {
            u1Var.M().execute(new a(pVar, u1Var, function2));
        } catch (RejectedExecutionException e10) {
            pVar.i(new IllegalStateException("Unable to acquire a thread to perform the database transaction.", e10));
        }
        Object objX = pVar.x();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objX;
    }

    @qd.m
    public static final <R> Object h(@qd.l u1 u1Var, @qd.l Function1<? super Continuation<? super R>, ? extends Object> function1, @qd.l Continuation<? super R> continuation) {
        return i(u1Var, new b(u1Var, function1, null), continuation);
    }

    @qd.m
    public static final <R> Object i(@qd.l u1 u1Var, @qd.l Function1<? super Continuation<? super R>, ? extends Object> function1, @qd.l Continuation<? super R> continuation) {
        c cVar = new c(function1, null);
        r2 r2Var = (r2) continuation.getContext().e(r2.f62586b);
        ContinuationInterceptor continuationInterceptorC = r2Var != null ? r2Var.c() : null;
        return continuationInterceptorC != null ? kotlinx.coroutines.i.h(continuationInterceptorC, cVar, continuation) : g(u1Var, cVar, continuation);
    }
}