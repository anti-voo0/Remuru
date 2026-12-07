package androidx.paging;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SingleRunner.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \f2\u00020\u0001:\u0003\u000f\u0012\fB\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J8\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u001c\u0010\u000b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bH\u0086@¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Landroidx/paging/d5;", "", "", "cancelPreviousInEqualPriority", "<init>", "(Z)V", "", "priority", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "block", "b", "(ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/paging/d5$c;", "a", "Landroidx/paging/d5$c;", "holder", "c", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class d5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final b f59894b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f59895c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final c f59896a;

    /* JADX INFO: compiled from: SingleRunner.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\n"}, d2 = {"Landroidx/paging/d5$a;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "Landroidx/paging/d5;", "runner", "<init>", "(Landroidx/paging/d5;)V", "a", "Landroidx/paging/d5;", "()Landroidx/paging/d5;", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class a extends CancellationException {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final d5 f59897a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@qd.l d5 runner) {
            super("Cancelled isolated runner");
            Intrinsics.p(runner, "runner");
            this.f59897a = runner;
        }

        @qd.l
        public final d5 a() {
            return this.f59897a;
        }
    }

    /* JADX INFO: compiled from: SingleRunner.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/paging/d5$b;", "", "<init>", "()V", "", "DEFAULT_PRIORITY", "I", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: SingleRunner.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Landroidx/paging/d5$c;", "", "Landroidx/paging/d5;", "singleRunner", "", "cancelPreviousInEqualPriority", "<init>", "(Landroidx/paging/d5;Z)V", "", "priority", "Lkotlinx/coroutines/m2;", "job", "b", "(ILkotlinx/coroutines/m2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "a", "(Lkotlinx/coroutines/m2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/paging/d5;", "Z", "Lkotlinx/coroutines/sync/a;", "c", "Lkotlinx/coroutines/sync/a;", "mutex", "d", "Lkotlinx/coroutines/m2;", "previous", "e", "I", "previousPriority", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSingleRunner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SingleRunner.kt\nandroidx/paging/SingleRunner$Holder\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,114:1\n116#2,10:115\n116#2,11:125\n*S KotlinDebug\n*F\n+ 1 SingleRunner.kt\nandroidx/paging/SingleRunner$Holder\n*L\n82#1:115,10\n102#1:125,11\n*E\n"})
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final d5 f59898a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f59899b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private final kotlinx.coroutines.sync.a f59900c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.m
        private kotlinx.coroutines.m2 f59901d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f59902e;

        /* JADX INFO: compiled from: SingleRunner.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "androidx.paging.SingleRunner$Holder", f = "SingleRunner.kt", i = {0, 0}, l = {120}, m = "onFinish", n = {"job", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1"}, v = 1)
        static final class a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f59903a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f59904b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            /* synthetic */ Object f59905c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            int f59907e;

            a(Continuation<? super a> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @qd.m
            public final Object invokeSuspend(@qd.l Object obj) {
                this.f59905c = obj;
                this.f59907e |= Integer.MIN_VALUE;
                return c.this.a(null, this);
            }
        }

        /* JADX INFO: compiled from: SingleRunner.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "androidx.paging.SingleRunner$Holder", f = "SingleRunner.kt", i = {0, 0, 0, 1, 1, 1}, l = {120, org.objectweb.asm.w.D1}, m = "tryEnqueue", n = {"job", "$this$withLock_u24default$iv", "priority", "job", "$this$withLock_u24default$iv", "priority"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "I$0"}, v = 1)
        static final class b extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f59908a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f59909b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            Object f59910c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            /* synthetic */ Object f59911d;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            int f59913f;

            b(Continuation<? super b> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @qd.m
            public final Object invokeSuspend(@qd.l Object obj) {
                this.f59911d = obj;
                this.f59913f |= Integer.MIN_VALUE;
                return c.this.b(0, null, this);
            }
        }

        public c(@qd.l d5 singleRunner, boolean z10) {
            Intrinsics.p(singleRunner, "singleRunner");
            this.f59898a = singleRunner;
            this.f59899b = z10;
            this.f59900c = kotlinx.coroutines.sync.g.b(false, 1, null);
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @qd.m
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object a(@qd.l kotlinx.coroutines.m2 m2Var, @qd.l Continuation<? super Unit> continuation) {
            a aVar;
            kotlinx.coroutines.sync.a aVar2;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i10 = aVar.f59907e;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f59907e = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(continuation);
                }
            }
            Object obj = aVar.f59905c;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = aVar.f59907e;
            if (i11 == 0) {
                ResultKt.n(obj);
                aVar2 = this.f59900c;
                aVar.f59903a = m2Var;
                aVar.f59904b = aVar2;
                aVar.f59907e = 1;
                if (aVar2.h(null, aVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlinx.coroutines.sync.a aVar3 = (kotlinx.coroutines.sync.a) aVar.f59904b;
                kotlinx.coroutines.m2 m2Var2 = (kotlinx.coroutines.m2) aVar.f59903a;
                ResultKt.n(obj);
                aVar2 = aVar3;
                m2Var = m2Var2;
            }
            try {
                if (m2Var == this.f59901d) {
                    this.f59901d = null;
                }
                Unit unit = Unit.f107790a;
                aVar2.i(null);
                return unit;
            } catch (Throwable th) {
                aVar2.i(null);
                throw th;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v9 */
        /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, kotlinx.coroutines.m2] */
        /* JADX WARN: Type inference failed for: r10v1, types: [kotlinx.coroutines.sync.a] */
        /* JADX WARN: Type inference failed for: r10v14 */
        /* JADX WARN: Type inference failed for: r10v15 */
        /* JADX WARN: Type inference failed for: r10v4, types: [kotlinx.coroutines.sync.a] */
        /* JADX WARN: Type inference failed for: r2v2 */
        /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r2v4, types: [kotlinx.coroutines.m2] */
        /* JADX WARN: Type inference failed for: r2v5 */
        /* JADX WARN: Type inference failed for: r2v8 */
        @qd.m
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object b(int i10, @qd.l kotlinx.coroutines.m2 m2Var, @qd.l Continuation<? super Boolean> continuation) {
            b bVar;
            ?? r22;
            kotlinx.coroutines.sync.a aVar;
            ?? r02;
            int i11;
            if (continuation instanceof b) {
                bVar = (b) continuation;
                int i12 = bVar.f59913f;
                if ((i12 & Integer.MIN_VALUE) != 0) {
                    bVar.f59913f = i12 - Integer.MIN_VALUE;
                } else {
                    bVar = new b(continuation);
                }
            }
            Object obj = bVar.f59911d;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i13 = bVar.f59913f;
            boolean z10 = true;
            try {
                if (i13 == 0) {
                    ResultKt.n(obj);
                    kotlinx.coroutines.sync.a aVar2 = this.f59900c;
                    bVar.f59909b = m2Var;
                    bVar.f59910c = aVar2;
                    bVar.f59908a = i10;
                    bVar.f59913f = 1;
                    if (aVar2.h(null, bVar) != coroutineSingletons) {
                        r22 = m2Var;
                        aVar = aVar2;
                    }
                    return coroutineSingletons;
                }
                if (i13 != 1) {
                    if (i13 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i10 = bVar.f59908a;
                    kotlinx.coroutines.sync.a aVar3 = (kotlinx.coroutines.sync.a) bVar.f59910c;
                    kotlinx.coroutines.m2 m2Var2 = (kotlinx.coroutines.m2) bVar.f59909b;
                    ResultKt.n(obj);
                    r02 = m2Var2;
                    aVar = aVar3;
                    r22 = r02;
                    this.f59901d = r22;
                    this.f59902e = i10;
                    m2Var = aVar;
                    return Boolean.valueOf(z10);
                }
                i10 = bVar.f59908a;
                kotlinx.coroutines.sync.a aVar4 = (kotlinx.coroutines.sync.a) bVar.f59910c;
                kotlinx.coroutines.m2 m2Var3 = (kotlinx.coroutines.m2) bVar.f59909b;
                ResultKt.n(obj);
                r22 = m2Var3;
                aVar = aVar4;
                kotlinx.coroutines.m2 m2Var4 = this.f59901d;
                if (m2Var4 != null && m2Var4.isActive() && (i11 = this.f59902e) >= i10 && (i11 != i10 || !this.f59899b)) {
                    z10 = false;
                    m2Var = aVar;
                    return Boolean.valueOf(z10);
                }
                if (m2Var4 != null) {
                    m2Var4.d(new a(this.f59898a));
                }
                if (m2Var4 != null) {
                    bVar.f59909b = r22;
                    bVar.f59910c = aVar;
                    bVar.f59908a = i10;
                    bVar.f59913f = 2;
                    if (m2Var4.o0(bVar) != coroutineSingletons) {
                        r02 = r22;
                        aVar = aVar;
                        r22 = r02;
                    }
                    return coroutineSingletons;
                }
                this.f59901d = r22;
                this.f59902e = i10;
                m2Var = aVar;
                return Boolean.valueOf(z10);
            } finally {
                m2Var.i(null);
            }
        }
    }

    /* JADX INFO: compiled from: SingleRunner.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.paging.SingleRunner", f = "SingleRunner.kt", i = {}, l = {43}, m = "runInIsolation", n = {}, s = {}, v = 1)
    static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f59914a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f59916c;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f59914a = obj;
            this.f59916c |= Integer.MIN_VALUE;
            return d5.this.b(0, null, this);
        }
    }

    /* JADX INFO: compiled from: SingleRunner.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.paging.SingleRunner$runInIsolation$2", f = "SingleRunner.kt", i = {0, 1}, l = {48, 51, 53, 53}, m = "invokeSuspend", n = {"myJob", "myJob"}, s = {"L$0", "L$0"}, v = 1)
    static final class e extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f59917a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f59918b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f59920d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> f59921e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(int i10, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f59920d = i10;
            this.f59921e = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = d5.this.new e(this.f59920d, this.f59921e, continuation);
            eVar.f59918b = obj;
            return eVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x0089, code lost:
        
            if (r9.a(r1, r8) != r0) goto L37;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [kotlinx.coroutines.m2] */
        /* JADX WARN: Type inference failed for: r1v14 */
        /* JADX WARN: Type inference failed for: r1v15 */
        /* JADX WARN: Type inference failed for: r1v9, types: [kotlinx.coroutines.m2] */
        /* JADX WARN: Type inference failed for: r3v2, types: [androidx.paging.d5$c] */
        /* JADX WARN: Type inference failed for: r9v15, types: [androidx.paging.d5$c] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlinx.coroutines.m2 m2Var;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            ?? r12 = this.f59917a;
            int i10 = 4;
            try {
            } catch (Throwable th) {
                ?? r32 = d5.this.f59896a;
                this.f59918b = th;
                this.f59917a = i10;
                if (r32.a(r12, this) != coroutineSingletons) {
                    throw th;
                }
            }
            if (r12 == 0) {
                ResultKt.n(obj);
                CoroutineContext.Element elementE = ((kotlinx.coroutines.r0) this.f59918b).getCoroutineContext().e(kotlinx.coroutines.m2.Z1);
                if (elementE == null) {
                    throw new IllegalStateException("Internal error. coroutineScope should've created a job.");
                }
                kotlinx.coroutines.m2 m2Var2 = (kotlinx.coroutines.m2) elementE;
                c cVar = d5.this.f59896a;
                int i11 = this.f59920d;
                this.f59918b = m2Var2;
                this.f59917a = 1;
                Object objB = cVar.b(i11, m2Var2, this);
                if (objB != coroutineSingletons) {
                    m2Var = m2Var2;
                    obj = objB;
                }
                return coroutineSingletons;
            }
            if (r12 == 1) {
                kotlinx.coroutines.m2 m2Var3 = (kotlinx.coroutines.m2) this.f59918b;
                ResultKt.n(obj);
                m2Var = m2Var3;
            } else {
                if (r12 != 2) {
                    if (r12 == 3) {
                        ResultKt.n(obj);
                        return Unit.f107790a;
                    }
                    if (r12 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Throwable th2 = (Throwable) this.f59918b;
                    ResultKt.n(obj);
                    throw th2;
                }
                kotlinx.coroutines.m2 m2Var4 = (kotlinx.coroutines.m2) this.f59918b;
                ResultKt.n(obj);
                r12 = m2Var4;
                ?? r92 = d5.this.f59896a;
                i10 = 0;
                this.f59918b = null;
                this.f59917a = 3;
            }
            if (((Boolean) obj).booleanValue()) {
                Function1<Continuation<? super Unit>, Object> function1 = this.f59921e;
                this.f59918b = m2Var;
                this.f59917a = 2;
                r12 = m2Var;
                if (function1.invoke(this) != coroutineSingletons) {
                    ?? r922 = d5.this.f59896a;
                    i10 = 0;
                    this.f59918b = null;
                    this.f59917a = 3;
                }
                return coroutineSingletons;
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((e) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public d5() {
        this(false, 1, null);
    }

    public static /* synthetic */ Object c(d5 d5Var, int i10, Function1 function1, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        return d5Var.b(i10, function1, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(int i10, @qd.l Function1<? super Continuation<? super Unit>, ? extends Object> function1, @qd.l Continuation<? super Unit> continuation) {
        d dVar;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i11 = dVar.f59916c;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                dVar.f59916c = i11 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        }
        Object obj = dVar.f59914a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = dVar.f59916c;
        try {
            if (i12 == 0) {
                ResultKt.n(obj);
                e eVar = new e(i10, function1, null);
                dVar.f59916c = 1;
                if (kotlinx.coroutines.s0.g(eVar, dVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
        } catch (a e10) {
            if (e10.a() != this) {
                throw e10;
            }
        }
        return Unit.f107790a;
    }

    public d5(boolean z10) {
        this.f59896a = new c(this, z10);
    }

    public /* synthetic */ d5(boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? true : z10);
    }
}