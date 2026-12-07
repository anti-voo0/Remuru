package androidx.constraintlayout.compose;

import androidx.compose.runtime.b4;
import androidx.compose.runtime.b5;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: TransitionHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@s0
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\bø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010 \u001a\u00020\u001d8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006!"}, d2 = {"Landroidx/constraintlayout/compose/e3;", "", "Landroidx/constraintlayout/compose/g2;", "motionMeasurer", "Landroidx/compose/runtime/b5;", "motionProgress", "<init>", "(Landroidx/constraintlayout/compose/g2;Landroidx/compose/runtime/b5;)V", "Lo0/g;", "offset", "", "d", "(J)Z", "dragAmount", "", "g", "(J)V", "Landroidx/compose/ui/unit/d0;", "velocity", "e", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "h", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "()Z", "a", "Landroidx/constraintlayout/compose/g2;", "b", "Landroidx/compose/runtime/b5;", "Landroidx/constraintlayout/core/state/t;", "c", "()Landroidx/constraintlayout/core/state/t;", "transition", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class e3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f37974c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final g2 f37975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final b5 f37976b;

    /* JADX INFO: compiled from: TransitionHandler.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "timeNanos", "", "d", "(J)V"}, k = 3, mv = {1, 8, 0})
    static final class a extends Lambda implements Function1<Long, Unit> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f37978c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(long j10) {
            super(1);
            this.f37978c = j10;
        }

        public final void d(long j10) {
            e3.b(e3.this).c0(e3.this.f37976b.d(), j10, androidx.compose.ui.unit.d0.l(this.f37978c), androidx.compose.ui.unit.d0.n(this.f37978c));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Long l10) {
            d(l10.longValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: TransitionHandler.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.constraintlayout.compose.TransitionHandler", f = "TransitionHandler.kt", i = {0}, l = {org.objectweb.asm.d0.f117366v}, m = "updateProgressWhileTouchUp", n = {"this"}, s = {"L$0"})
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f37979a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f37980b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f37982d;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f37980b = obj;
            this.f37982d |= Integer.MIN_VALUE;
            return e3.this.h(this);
        }
    }

    /* JADX INFO: compiled from: TransitionHandler.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "timeNanos", "", "d", "(J)Ljava/lang/Float;"}, k = 3, mv = {1, 8, 0})
    static final class c extends Lambda implements Function1<Long, Float> {
        c() {
            super(1);
        }

        public final Float d(long j10) {
            return Float.valueOf(e3.b(e3.this).S(j10));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Float invoke(Long l10) {
            return d(l10.longValue());
        }
    }

    public e3(@qd.l g2 g2Var, @qd.l b5 b5Var) {
        this.f37975a = g2Var;
        this.f37976b = b5Var;
    }

    public static final androidx.constraintlayout.core.state.t b(e3 e3Var) {
        return e3Var.f37975a.I();
    }

    private final androidx.constraintlayout.core.state.t c() {
        return this.f37975a.I();
    }

    public final boolean d(long j10) {
        return this.f37975a.I().Z(o0.g.q(j10), o0.g.s(j10));
    }

    @qd.m
    public final Object e(long j10, @qd.l Continuation<? super Unit> continuation) {
        Object objF = b4.f(new a(j10), continuation);
        return objF == CoroutineSingletons.COROUTINE_SUSPENDED ? objF : Unit.f107790a;
    }

    public final boolean f() {
        return this.f37975a.I().a0(this.f37976b.d());
    }

    public final void g(long j10) {
        this.f37976b.A(RangesKt.H(this.f37976b.d() + this.f37975a.I().z(this.f37976b.d(), this.f37975a.k(), this.f37975a.j(), o0.g.q(j10), o0.g.s(j10)), 0.0f, 1.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(@qd.l Continuation<? super Unit> continuation) {
        b bVar;
        e3 e3Var;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f37982d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f37982d = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        }
        Object objZ = bVar.f37980b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bVar.f37982d;
        if (i11 == 0) {
            ResultKt.n(objZ);
            c cVar = new c();
            bVar.f37979a = this;
            bVar.f37982d = 1;
            objZ = b4.a(bVar.getContext()).z(cVar, bVar);
            if (objZ == coroutineSingletons) {
                return coroutineSingletons;
            }
            e3Var = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3Var = (e3) bVar.f37979a;
            ResultKt.n(objZ);
        }
        e3Var.f37976b.A(((Number) objZ).floatValue());
        return Unit.f107790a;
    }
}