package androidx.room;

import androidx.room.s0;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RoomTrackingLiveData.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B1\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00018\u0000H¦@¢\u0006\u0004\b\u0013\u0010\u0010J\u000f\u0010\u0014\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0014\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0015\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00038\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0019R\u001a\u0010\b\u001a\u00020\u00078\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010$R\u0014\u0010)\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010$R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,\u0082\u0001\u0002./¨\u00060"}, d2 = {"Landroidx/room/k2;", "T", "Landroidx/lifecycle/v0;", "Landroidx/room/u1;", "database", "Landroidx/room/o0;", "container", "", "inTransaction", "", "", "tableNames", "<init>", "(Landroidx/room/u1;Landroidx/room/o0;Z[Ljava/lang/String;)V", "", "y", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "x", "()V", "u", "m", "n", "Landroidx/room/u1;", "v", "()Landroidx/room/u1;", "Landroidx/room/o0;", "o", "Z", "w", "()Z", "Landroidx/room/s0$c;", "p", "Landroidx/room/s0$c;", "observer", "Ljava/util/concurrent/atomic/AtomicBoolean;", "q", "Ljava/util/concurrent/atomic/AtomicBoolean;", "invalid", "r", "computing", "s", "registeredObserver", "Lkotlin/coroutines/CoroutineContext;", "t", "Lkotlin/coroutines/CoroutineContext;", "launchContext", "Landroidx/room/n1;", "Landroidx/room/a2;", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class k2<T> extends androidx.lifecycle.v0<T> {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private final u1 f62402m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private final o0 f62403n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f62404o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private final s0.c f62405p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private final AtomicBoolean f62406q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private final AtomicBoolean f62407r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private final AtomicBoolean f62408s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private final CoroutineContext f62409t;

    /* JADX INFO: compiled from: RoomTrackingLiveData.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.RoomTrackingLiveData$invalidated$1", f = "RoomTrackingLiveData.android.kt", i = {}, l = {org.objectweb.asm.w.Z1}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62410a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ k2<T> f62411b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(k2<T> k2Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f62411b = k2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f62411b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f62410a;
            if (i10 == 0) {
                ResultKt.n(obj);
                k2<T> k2Var = this.f62411b;
                this.f62410a = 1;
                if (k2Var.y(this) == coroutineSingletons) {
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

    /* JADX INFO: compiled from: RoomTrackingLiveData.android.kt */
    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"androidx/room/k2$b", "Landroidx/room/s0$c;", "", "", "tables", "", "c", "(Ljava/util/Set;)V", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends s0.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ k2<T> f62412b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String[] strArr, k2<T> k2Var) {
            super(strArr);
            this.f62412b = k2Var;
        }

        public static void d(k2 k2Var) {
            k2Var.x();
        }

        private static final void e(k2 k2Var) {
            k2Var.x();
        }

        @Override // androidx.room.s0.c
        public void c(Set<String> tables) {
            Intrinsics.p(tables, "tables");
            androidx.arch.core.executor.c cVarH = androidx.arch.core.executor.c.h();
            final k2<T> k2Var = this.f62412b;
            cVarH.b(new Runnable() { // from class: androidx.room.l2
                @Override // java.lang.Runnable
                public final void run() {
                    k2Var.x();
                }
            });
        }
    }

    /* JADX INFO: compiled from: RoomTrackingLiveData.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.RoomTrackingLiveData$onActive$1", f = "RoomTrackingLiveData.android.kt", i = {}, l = {org.objectweb.asm.w.f117685j2}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62413a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ k2<T> f62414b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(k2<T> k2Var, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f62414b = k2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f62414b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f62413a;
            if (i10 == 0) {
                ResultKt.n(obj);
                k2<T> k2Var = this.f62414b;
                this.f62413a = 1;
                if (k2Var.y(this) == coroutineSingletons) {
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
            return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: RoomTrackingLiveData.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.RoomTrackingLiveData", f = "RoomTrackingLiveData.android.kt", i = {0}, l = {org.objectweb.asm.w.f117739u1}, m = "refresh", n = {"computed"}, s = {"I$0"})
    static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62415a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f62416b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ k2<T> f62417c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f62418d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(k2<T> k2Var, Continuation<? super d> continuation) {
            super(continuation);
            this.f62417c = k2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f62416b = obj;
            this.f62418d |= Integer.MIN_VALUE;
            return this.f62417c.y(this);
        }
    }

    public /* synthetic */ k2(u1 u1Var, o0 o0Var, boolean z10, String[] strArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(u1Var, o0Var, z10, strArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.annotation.l0
    public final void x() {
        boolean zH = h();
        if (this.f62406q.compareAndSet(false, true) && zH) {
            kotlinx.coroutines.k.f(this.f62402m.w(), this.f62409t, null, new a(this, null), 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005e A[Catch: all -> 0x002a, Exception -> 0x002c, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x002c, blocks: (B:12:0x0026, B:28:0x005e), top: B:45:0x0026, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0075 A[Catch: all -> 0x002a, TRY_LEAVE, TryCatch #1 {all -> 0x002a, blocks: (B:12:0x0026, B:26:0x0056, B:28:0x005e, B:35:0x0075, B:32:0x006b, B:33:0x0072), top: B:45:0x0026, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0054 -> B:26:0x0056). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0084 -> B:40:0x0085). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object y(Continuation<? super Unit> continuation) {
        d dVar;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i10 = dVar.f62418d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f62418d = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(this, continuation);
            }
        }
        Object objU = dVar.f62416b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = dVar.f62418d;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i12 = dVar.f62415a;
            try {
                try {
                    ResultKt.n(objU);
                    while (this.f62406q.compareAndSet(true, false)) {
                        dVar.f62415a = 1;
                        dVar.f62418d = 1;
                        objU = u(dVar);
                        if (objU == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        i12 = 1;
                    }
                    if (i12 != 0) {
                        o(objU);
                    }
                    if (i12 != 0 || !this.f62406q.get()) {
                        return Unit.f107790a;
                    }
                    if (this.f62407r.compareAndSet(false, true)) {
                        i12 = 0;
                        if (i12 != 0) {
                        }
                        return Unit.f107790a;
                    }
                    objU = null;
                    i12 = 0;
                    while (this.f62406q.compareAndSet(true, false)) {
                    }
                    if (i12 != 0) {
                    }
                    if (i12 != 0) {
                    }
                    return Unit.f107790a;
                } catch (Exception e10) {
                    throw new RuntimeException("Exception while computing database live data.", e10);
                }
            } finally {
                this.f62407r.set(false);
            }
        }
        ResultKt.n(objU);
        if (this.f62408s.compareAndSet(false, true)) {
            this.f62402m.y().m(this.f62405p);
        }
        if (this.f62407r.compareAndSet(false, true)) {
        }
    }

    @Override // androidx.lifecycle.v0
    protected void m() {
        this.f62403n.d(this);
        kotlinx.coroutines.k.f(this.f62402m.w(), this.f62409t, null, new c(this, null), 2, null);
    }

    @Override // androidx.lifecycle.v0
    protected void n() {
        this.f62403n.e(this);
    }

    @qd.m
    public abstract Object u(@qd.l Continuation<? super T> continuation);

    @qd.l
    protected final u1 v() {
        return this.f62402m;
    }

    protected final boolean w() {
        return this.f62404o;
    }

    private k2(u1 u1Var, o0 o0Var, boolean z10, String[] strArr) {
        this.f62402m = u1Var;
        this.f62403n = o0Var;
        this.f62404o = z10;
        this.f62405p = new b(strArr, this);
        this.f62406q = new AtomicBoolean(true);
        this.f62407r = new AtomicBoolean(false);
        this.f62408s = new AtomicBoolean(false);
        this.f62409t = u1Var.Q() ? z10 ? u1Var.L() : u1Var.D() : EmptyCoroutineContext.f108033a;
    }
}