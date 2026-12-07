package androidx.compose.material.pullrefresh;

import androidx.compose.animation.core.h3;
import androidx.compose.foundation.a5;
import androidx.compose.material.ga;
import androidx.compose.runtime.a6;
import androidx.compose.runtime.b5;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.t8;
import androidx.compose.runtime.y8;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.m2;
import kotlinx.coroutines.r0;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: PullRefreshState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B5\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0017\u0010\u0015J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\bH\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u001e\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R \u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001b\u0010%\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\"\u001a\u0004\b$\u0010\u0012R+\u0010,\u001a\u00020\u00182\u0006\u0010&\u001a\u00020\u00188B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010\u001bR+\u00101\u001a\u00020\b2\u0006\u0010&\u001a\u00020\b8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u0010\u0012\"\u0004\b0\u0010\u001dR+\u00104\u001a\u00020\b2\u0006\u0010&\u001a\u00020\b8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010.\u001a\u0004\b2\u0010\u0012\"\u0004\b3\u0010\u001dR+\u00107\u001a\u00020\b2\u0006\u0010&\u001a\u00020\b8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0011\u0010.\u001a\u0004\b5\u0010\u0012\"\u0004\b6\u0010\u001dR+\u0010:\u001a\u00020\b2\u0006\u0010&\u001a\u00020\b8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b$\u0010.\u001a\u0004\b8\u0010\u0012\"\u0004\b9\u0010\u001dR\u0014\u0010=\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010<R\u0011\u0010?\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b>\u0010\u0012R\u0014\u0010\u0019\u001a\u00020\u00188@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b@\u0010*R\u0014\u0010B\u001a\u00020\b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bA\u0010\u0012R\u0014\u0010\n\u001a\u00020\b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bC\u0010\u0012¨\u0006D"}, d2 = {"Landroidx/compose/material/pullrefresh/r;", "", "Lkotlinx/coroutines/r0;", "animationScope", "Landroidx/compose/runtime/d9;", "Lkotlin/Function0;", "", "onRefreshState", "", "refreshingOffset", "threshold", "<init>", "(Lkotlinx/coroutines/r0;Landroidx/compose/runtime/d9;FF)V", "offset", "Lkotlinx/coroutines/m2;", "f", "(F)Lkotlinx/coroutines/m2;", "g", "()F", "pullDelta", "r", "(F)F", "velocity", "s", "", "refreshing", "u", "(Z)V", "w", "(F)V", "v", "a", "Lkotlinx/coroutines/r0;", "b", "Landroidx/compose/runtime/d9;", "c", "h", "adjustedDistancePulled", "<set-?>", "d", "Landroidx/compose/runtime/e5;", "o", "()Z", "y", "_refreshing", "e", "Landroidx/compose/runtime/b5;", "n", "x", "_position", "i", "t", "distancePulled", "q", "A", "_threshold", "p", "z", "_refreshingOffset", "Landroidx/compose/foundation/a5;", "Landroidx/compose/foundation/a5;", "mutatorMutex", "k", "progress", "l", "j", "position", "m", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@ga
@SourceDebugExtension({"SMAP\nPullRefreshState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PullRefreshState.kt\nandroidx/compose/material/pullrefresh/PullRefreshState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 4 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n1#1,241:1\n85#2:242\n85#2:243\n117#2,2:244\n80#3:246\n113#3,2:247\n80#3:249\n113#3,2:250\n80#3:252\n113#3,2:253\n80#3:255\n113#3,2:256\n65#4,10:258\n*S KotlinDebug\n*F\n+ 1 PullRefreshState.kt\nandroidx/compose/material/pullrefresh/PullRefreshState\n*L\n128#1:242\n130#1:243\n130#1:244,2\n131#1:246\n131#1:247,2\n132#1:249\n132#1:250,2\n133#1:252\n133#1:253,2\n134#1:255\n134#1:256,2\n211#1:258,10\n*E\n"})
public final class r {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f18770j = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final r0 f18771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final d9<Function0<Unit>> f18772b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final b5 f18777g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final b5 f18778h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final d9 f18773c = t8.e(new Function0() { // from class: androidx.compose.material.pullrefresh.p
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Float.valueOf(r.e(this.f18768a));
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final e5 f18774d = y8.g(Boolean.FALSE, null, 2, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final b5 f18775e = a6.b(0.0f);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final b5 f18776f = a6.b(0.0f);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final a5 f18779i = new a5();

    /* JADX INFO: compiled from: PullRefreshState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.material.pullrefresh.PullRefreshState$animateIndicatorTo$1", f = "PullRefreshState.kt", i = {}, l = {196}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f18780a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f18782c;

        /* JADX INFO: renamed from: androidx.compose.material.pullrefresh.r$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PullRefreshState.kt */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.material.pullrefresh.PullRefreshState$animateIndicatorTo$1$1", f = "PullRefreshState.kt", i = {}, l = {w.E3}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0141a extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f18783a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ r f18784b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ float f18785c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0141a(r rVar, float f10, Continuation<? super C0141a> continuation) {
                super(1, continuation);
                this.f18784b = rVar;
                this.f18785c = f10;
            }

            public static Unit j(r rVar, float f10, float f11) {
                rVar.x(f10);
                return Unit.f107790a;
            }

            private static final Unit n(r rVar, float f10, float f11) {
                rVar.x(f10);
                return Unit.f107790a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new C0141a(this.f18784b, this.f18785c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f18783a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    float fC = r.c(this.f18784b);
                    float f10 = this.f18785c;
                    final r rVar = this.f18784b;
                    Function2 function2 = new Function2() { // from class: androidx.compose.material.pullrefresh.q
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            r rVar2 = rVar;
                            float fFloatValue = ((Float) obj2).floatValue();
                            ((Float) obj3).floatValue();
                            rVar2.x(fFloatValue);
                            return Unit.f107790a;
                        }
                    };
                    this.f18783a = 1;
                    if (h3.o(fC, f10, 0.0f, null, function2, this, 12, null) == coroutineSingletons) {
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
            /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
            public final Object invoke(Continuation<? super Unit> continuation) {
                return ((C0141a) create(continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(float f10, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f18782c = f10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return r.this.new a(this.f18782c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f18780a;
            if (i10 == 0) {
                ResultKt.n(obj);
                a5 a5Var = r.this.f18779i;
                C0141a c0141a = new C0141a(r.this, this.f18782c, null);
                this.f18780a = 1;
                if (a5.e(a5Var, null, c0141a, this, 1, null) == coroutineSingletons) {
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
        public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public r(@qd.l r0 r0Var, @qd.l d9<? extends Function0<Unit>> d9Var, float f10, float f11) {
        this.f18771a = r0Var;
        this.f18772b = d9Var;
        this.f18777g = a6.b(f11);
        this.f18778h = a6.b(f10);
    }

    private final void A(float f10) {
        this.f18777g.A(f10);
    }

    public static final float c(r rVar) {
        return rVar.f18775e.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float e(r rVar) {
        return rVar.f18776f.d() * 0.5f;
    }

    private final m2 f(float f10) {
        return kotlinx.coroutines.k.f(this.f18771a, null, null, new a(f10, null), 3, null);
    }

    private final float g() {
        if (h() <= this.f18777g.d()) {
            return h();
        }
        float fAbs = Math.abs(k()) - 1.0f;
        if (fAbs < 0.0f) {
            fAbs = 0.0f;
        }
        if (fAbs > 2.0f) {
            fAbs = 2.0f;
        }
        return this.f18777g.d() + (this.f18777g.d() * (fAbs - (((float) Math.pow(fAbs, 2)) / 4)));
    }

    private final float h() {
        return ((Number) this.f18773c.getValue()).floatValue();
    }

    private final float i() {
        return this.f18776f.d();
    }

    private final float n() {
        return this.f18775e.d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean o() {
        return ((Boolean) this.f18774d.getValue()).booleanValue();
    }

    private final float p() {
        return this.f18778h.d();
    }

    private final float q() {
        return this.f18777g.d();
    }

    private final void t(float f10) {
        this.f18776f.A(f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x(float f10) {
        this.f18775e.A(f10);
    }

    private final void y(boolean z10) {
        this.f18774d.setValue(Boolean.valueOf(z10));
    }

    private final void z(float f10) {
        this.f18778h.A(f10);
    }

    public final float j() {
        return this.f18775e.d();
    }

    public final float k() {
        return h() / this.f18777g.d();
    }

    public final boolean l() {
        return o();
    }

    public final float m() {
        return this.f18777g.d();
    }

    public final float r(float f10) {
        if (o()) {
            return 0.0f;
        }
        float fD = this.f18776f.d() + f10;
        float f11 = fD >= 0.0f ? fD : 0.0f;
        float fD2 = f11 - this.f18776f.d();
        t(f11);
        x(g());
        return fD2;
    }

    public final float s(float f10) {
        if (o()) {
            return 0.0f;
        }
        if (h() > this.f18777g.d()) {
            this.f18772b.getValue().invoke();
        }
        f(0.0f);
        if (this.f18776f.d() == 0.0f || f10 < 0.0f) {
            f10 = 0.0f;
        }
        t(0.0f);
        return f10;
    }

    public final void u(boolean z10) {
        if (o() != z10) {
            y(z10);
            t(0.0f);
            f(z10 ? this.f18778h.d() : 0.0f);
        }
    }

    public final void v(float f10) {
        if (this.f18778h.d() == f10) {
            return;
        }
        z(f10);
        if (o()) {
            f(f10);
        }
    }

    public final void w(float f10) {
        A(f10);
    }
}