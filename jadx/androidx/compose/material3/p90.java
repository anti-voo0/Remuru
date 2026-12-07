package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n;

/* JADX INFO: compiled from: Tooltip.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.a9
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u0014\u0010\u0018R\u001e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0013¨\u0006\u001e"}, d2 = {"Landroidx/compose/material3/p90;", "Landroidx/compose/material3/o90;", "", "initialIsVisible", "isPersistent", "Landroidx/compose/foundation/a5;", "mutatorMutex", "<init>", "(ZZLandroidx/compose/foundation/a5;)V", "Landroidx/compose/foundation/z4;", "mutatePriority", "", "c", "(Landroidx/compose/foundation/z4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dismiss", "()V", "a", "Z", "d", "()Z", "b", "Landroidx/compose/foundation/a5;", "Landroidx/compose/animation/core/y1;", "Landroidx/compose/animation/core/y1;", "()Landroidx/compose/animation/core/y1;", "transition", "Lkotlinx/coroutines/n;", "Lkotlinx/coroutines/n;", "job", "isVisible", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class p90 implements o90 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f25870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.a5 f25871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.animation.core.y1<Boolean> f25872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private kotlinx.coroutines.n<? super Unit> f25873d;

    /* JADX INFO: compiled from: Tooltip.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material3.TooltipStateImpl$show$2", f = "Tooltip.kt", i = {}, l = {1184, 1186}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25874a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> f25876c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.z4 f25877d;

        /* JADX INFO: renamed from: androidx.compose.material3.p90$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Tooltip.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.TooltipStateImpl$show$2$1", f = "Tooltip.kt", i = {}, l = {1186}, m = "invokeSuspend", n = {}, s = {})
        static final class C0195a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f25878a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function1<Continuation<? super Unit>, Object> f25879b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0195a(Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super C0195a> continuation) {
                super(2, continuation);
                this.f25879b = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0195a(this.f25879b, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f25878a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    Function1<Continuation<? super Unit>, Object> function1 = this.f25879b;
                    this.f25878a = 1;
                    if (function1.invoke(this) == coroutineSingletons) {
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
                return ((C0195a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super Continuation<? super Unit>, ? extends Object> function1, androidx.compose.foundation.z4 z4Var, Continuation<? super a> continuation) {
            super(1, continuation);
            this.f25876c = function1;
            this.f25877d = z4Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return p90.this.new a(this.f25876c, this.f25877d, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0040, code lost:
        
            if (kotlinx.coroutines.w3.c(1500, r5, r4) == r0) goto L20;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f25874a;
            try {
                if (i10 == 0) {
                    ResultKt.n(obj);
                    if (p90.this.d()) {
                        Function1<Continuation<? super Unit>, Object> function1 = this.f25876c;
                        this.f25874a = 1;
                        if (function1.invoke(this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        C0195a c0195a = new C0195a(this.f25876c, null);
                        this.f25874a = 2;
                    }
                } else {
                    if (i10 != 1 && i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                }
                if (this.f25877d != androidx.compose.foundation.z4.PreventUserInput) {
                    p90.this.dismiss();
                }
                return Unit.f107790a;
            } finally {
                if (this.f25877d != androidx.compose.foundation.z4.PreventUserInput) {
                    p90.this.dismiss();
                }
            }
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((a) create(continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Tooltip.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material3.TooltipStateImpl$show$cancellableShow$1", f = "Tooltip.kt", i = {}, l = {1655}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipStateImpl$show$cancellableShow$1\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,1654:1\n318#2,11:1655\n*S KotlinDebug\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipStateImpl$show$cancellableShow$1\n*L\n1173#1:1655,11\n*E\n"})
    static final class b extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25880a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f25881b;

        b(Continuation<? super b> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return p90.this.new b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f25881b;
            if (i10 == 0) {
                ResultKt.n(obj);
                p90 p90Var = p90.this;
                this.f25880a = p90Var;
                this.f25881b = 1;
                kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(this), 1);
                pVar.j0();
                p90Var.b().f(Boolean.TRUE);
                p90Var.f25873d = pVar;
                if (pVar.x() == coroutineSingletons) {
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

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((b) create(continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public p90(boolean z10, boolean z11, @qd.l androidx.compose.foundation.a5 a5Var) {
        this.f25870a = z11;
        this.f25871b = a5Var;
        this.f25872c = new androidx.compose.animation.core.y1<>(Boolean.valueOf(z10));
    }

    @Override // androidx.compose.material3.o90
    public void a() {
        kotlinx.coroutines.n<? super Unit> nVar = this.f25873d;
        if (nVar != null) {
            n.a.a(nVar, null, 1, null);
        }
    }

    @Override // androidx.compose.material3.o90
    @qd.l
    public androidx.compose.animation.core.y1<Boolean> b() {
        return this.f25872c;
    }

    @Override // androidx.compose.material3.o90
    @qd.m
    public Object c(@qd.l androidx.compose.foundation.z4 z4Var, @qd.l Continuation<? super Unit> continuation) {
        Object objD = this.f25871b.d(z4Var, new a(new b(null), z4Var, null), continuation);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Unit.f107790a;
    }

    @Override // androidx.compose.material3.o90
    public boolean d() {
        return this.f25870a;
    }

    @Override // androidx.compose.material3.o90
    public void dismiss() {
        kotlinx.coroutines.n<? super Unit> nVar;
        this.f25872c.f(Boolean.FALSE);
        if (!this.f25870a || (nVar = this.f25873d) == null) {
            return;
        }
        n.a.a(nVar, null, 1, null);
    }

    @Override // androidx.compose.material3.o90
    public boolean isVisible() {
        return ((Boolean) this.f25872c.a()).booleanValue() || ((Boolean) this.f25872c.b()).booleanValue();
    }
}