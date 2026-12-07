package androidx.compose.foundation;

import androidx.compose.foundation.interaction.e;
import androidx.compose.ui.g0;
import androidx.compose.ui.input.pointer.w;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Hoverable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u0006J'\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\fJ\u000f\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Landroidx/compose/foundation/r3;", "Landroidx/compose/ui/node/f2;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "<init>", "(Landroidx/compose/foundation/interaction/j;)V", "", "ic", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "jc", "kc", "()V", "lc", "Landroidx/compose/ui/input/pointer/s;", "pointerEvent", "Landroidx/compose/ui/input/pointer/u;", "pass", "Landroidx/compose/ui/unit/v;", "bounds", "f7", "(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V", "s4", "Qb", "p", "Landroidx/compose/foundation/interaction/j;", "Landroidx/compose/foundation/interaction/e$a;", "q", "Landroidx/compose/foundation/interaction/e$a;", "hoverInteraction", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class r3 extends g0.d implements androidx.compose.ui.node.f2 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private androidx.compose.foundation.interaction.j f12712p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.m
    private e.a f12713q;

    /* JADX INFO: compiled from: Hoverable.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.HoverableNode", f = "Hoverable.kt", i = {0}, l = {org.objectweb.asm.w.S1}, m = "emitEnter", n = {"interaction"}, s = {"L$0"}, v = 1)
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f12714a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f12715b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f12717d;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f12715b = obj;
            this.f12717d |= Integer.MIN_VALUE;
            return r3.this.ic(this);
        }
    }

    /* JADX INFO: compiled from: Hoverable.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.HoverableNode", f = "Hoverable.kt", i = {}, l = {org.objectweb.asm.w.f117640a2}, m = "emitExit", n = {}, s = {}, v = 1)
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f12718a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f12720c;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f12718a = obj;
            this.f12720c |= Integer.MIN_VALUE;
            return r3.this.jc(this);
        }
    }

    /* JADX INFO: compiled from: Hoverable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.HoverableNode$onPointerEvent$1", f = "Hoverable.kt", i = {}, l = {89}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f12721a;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return r3.this.new c(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f12721a;
            if (i10 == 0) {
                ResultKt.n(obj);
                r3 r3Var = r3.this;
                this.f12721a = 1;
                if (r3Var.ic(this) == coroutineSingletons) {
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

    /* JADX INFO: compiled from: Hoverable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.HoverableNode$onPointerEvent$2", f = "Hoverable.kt", i = {}, l = {90}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f12723a;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return r3.this.new d(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f12723a;
            if (i10 == 0) {
                ResultKt.n(obj);
                r3 r3Var = r3.this;
                this.f12723a = 1;
                if (r3Var.jc(this) == coroutineSingletons) {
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
            return ((d) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public r3(@qd.l androidx.compose.foundation.interaction.j jVar) {
        this.f12712p = jVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ic(Continuation<? super Unit> continuation) {
        a aVar;
        e.a aVar2;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f12717d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f12717d = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object obj = aVar.f12715b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f12717d;
        if (i11 == 0) {
            ResultKt.n(obj);
            if (this.f12713q == null) {
                e.a aVar3 = new e.a();
                androidx.compose.foundation.interaction.j jVar = this.f12712p;
                aVar.f12714a = aVar3;
                aVar.f12717d = 1;
                if (jVar.b(aVar3, aVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                aVar2 = aVar3;
            }
            return Unit.f107790a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        aVar2 = (e.a) aVar.f12714a;
        ResultKt.n(obj);
        this.f12713q = aVar2;
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object jc(Continuation<? super Unit> continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f12720c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f12720c = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        }
        Object obj = bVar.f12718a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bVar.f12720c;
        if (i11 == 0) {
            ResultKt.n(obj);
            e.a aVar = this.f12713q;
            if (aVar != null) {
                e.b bVar2 = new e.b(aVar);
                androidx.compose.foundation.interaction.j jVar = this.f12712p;
                bVar.f12720c = 1;
                if (jVar.b(bVar2, bVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return Unit.f107790a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.n(obj);
        this.f12713q = null;
        return Unit.f107790a;
    }

    private final void kc() {
        e.a aVar = this.f12713q;
        if (aVar != null) {
            this.f12712p.a(new e.b(aVar));
            this.f12713q = null;
        }
    }

    @Override // androidx.compose.ui.g0.d
    public void Qb() {
        kc();
    }

    @Override // androidx.compose.ui.node.f2
    public void f7(@qd.l androidx.compose.ui.input.pointer.s sVar, @qd.l androidx.compose.ui.input.pointer.u uVar, long j10) {
        if (uVar == androidx.compose.ui.input.pointer.u.Main) {
            int iJ = sVar.j();
            w.a aVar = androidx.compose.ui.input.pointer.w.f33972b;
            aVar.getClass();
            if (iJ == androidx.compose.ui.input.pointer.w.f33977g) {
                kotlinx.coroutines.k.f(Bb(), null, null, new c(null), 3, null);
                return;
            }
            aVar.getClass();
            if (iJ == androidx.compose.ui.input.pointer.w.f33978h) {
                kotlinx.coroutines.k.f(Bb(), null, null, new d(null), 3, null);
            }
        }
    }

    public final void lc(@qd.l androidx.compose.foundation.interaction.j jVar) {
        if (Intrinsics.g(this.f12712p, jVar)) {
            return;
        }
        kc();
        this.f12712p = jVar;
    }

    @Override // androidx.compose.ui.node.f2
    public void s4() {
        kc();
    }
}