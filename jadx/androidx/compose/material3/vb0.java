package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;

/* JADX INFO: compiled from: WideNavigationRailState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0001\u0018\u0000 \r2\u00020\u0001:\u0001\u0011B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\tH\u0096@¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\tH\u0096@¢\u0006\u0004\b\r\u0010\u000bJ\u0018\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR \u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001d0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\"R\u0014\u0010&\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010%R\u0014\u0010\u000e\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0014R\u0014\u0010'\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0014¨\u0006("}, d2 = {"Landroidx/compose/material3/vb0;", "Landroidx/compose/material3/rb0;", "Landroidx/compose/material3/yb0;", "initialValue", "Landroidx/compose/animation/core/n;", "", "animationSpec", "<init>", "(Landroidx/compose/material3/yb0;Landroidx/compose/animation/core/n;)V", "", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "f", "targetValue", "h", "(Landroidx/compose/material3/yb0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Landroidx/compose/material3/yb0;", "j", "()Landroidx/compose/material3/yb0;", "k", "(Landroidx/compose/material3/yb0;)V", "b", "Landroidx/compose/animation/core/n;", "c", "F", "internalValue", "Landroidx/compose/animation/core/c;", "Landroidx/compose/animation/core/r;", "d", "Landroidx/compose/animation/core/c;", "internalState", "Landroidx/compose/runtime/d9;", "Landroidx/compose/runtime/d9;", "_currentVal", "", "()Z", "isAnimating", "currentValue", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class vb0 implements rb0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    public static final a f28192f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f28193g = 8;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f28194h = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final float f28195i = 1.0f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private yb0 f28196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.animation.core.n<Float> f28197b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f28198c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> f28199d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.d9<yb0> f28200e;

    /* JADX INFO: compiled from: WideNavigationRailState.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"Landroidx/compose/material3/vb0$a;", "", "<init>", "()V", "Landroidx/compose/animation/core/n;", "", "animationSpec", "Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/material3/rb0;", "Landroidx/compose/material3/yb0;", "c", "(Landroidx/compose/animation/core/n;)Landroidx/compose/runtime/saveable/d0;", "Collapsed", "F", "Expanded", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public static yb0 a(androidx.compose.runtime.saveable.h0 h0Var, rb0 rb0Var) {
            return rb0Var.c();
        }

        public static rb0 b(androidx.compose.animation.core.n nVar, yb0 yb0Var) {
            return new vb0(yb0Var, nVar);
        }

        private static final yb0 d(androidx.compose.runtime.saveable.h0 h0Var, rb0 rb0Var) {
            return rb0Var.c();
        }

        private static final rb0 e(androidx.compose.animation.core.n nVar, yb0 yb0Var) {
            return new vb0(yb0Var, nVar);
        }

        @qd.l
        public final androidx.compose.runtime.saveable.d0<rb0, yb0> c(@qd.l final androidx.compose.animation.core.n<Float> nVar) {
            return androidx.compose.runtime.saveable.g0.e(new tb0(), new Function1() { // from class: androidx.compose.material3.ub0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return new vb0((yb0) obj, nVar);
                }
            });
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public vb0(@qd.l yb0 yb0Var, @qd.l androidx.compose.animation.core.n<Float> nVar) {
        this.f28196a = yb0Var;
        this.f28197b = nVar;
        float f10 = xb0.b(yb0Var) ? 1.0f : 0.0f;
        this.f28198c = f10;
        this.f28199d = new androidx.compose.animation.core.c<>(Float.valueOf(f10), androidx.compose.animation.core.v4.P(FloatCompanionObject.f108300a), null, null, 12, null);
        this.f28200e = androidx.compose.runtime.t8.e(new Function0() { // from class: androidx.compose.material3.sb0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return vb0.i(this.f27124a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final yb0 i(vb0 vb0Var) {
        return ((Number) vb0Var.f28199d.v()).floatValue() == 1.0f ? yb0.Expanded : yb0.Collapsed;
    }

    @Override // androidx.compose.material3.rb0
    public boolean b() {
        return this.f28199d.y();
    }

    @Override // androidx.compose.material3.rb0
    @qd.l
    public yb0 c() {
        return ((Number) this.f28199d.s()).floatValue() == 1.0f ? yb0.Expanded : yb0.Collapsed;
    }

    @Override // androidx.compose.material3.rb0
    @qd.l
    public yb0 d() {
        return this.f28200e.getValue();
    }

    @Override // androidx.compose.material3.rb0
    @qd.m
    public Object e(@qd.l Continuation<? super Unit> continuation) {
        Object objI = androidx.compose.animation.core.c.i(this.f28199d, new Float(1.0f), this.f28197b, null, null, continuation, 12, null);
        return objI == CoroutineSingletons.COROUTINE_SUSPENDED ? objI : Unit.f107790a;
    }

    @Override // androidx.compose.material3.rb0
    @qd.m
    public Object f(@qd.l Continuation<? super Unit> continuation) {
        Object objI = androidx.compose.animation.core.c.i(this.f28199d, new Float(xb0.b(c()) ? 0.0f : 1.0f), this.f28197b, null, null, continuation, 12, null);
        return objI == CoroutineSingletons.COROUTINE_SUSPENDED ? objI : Unit.f107790a;
    }

    @Override // androidx.compose.material3.rb0
    @qd.m
    public Object g(@qd.l Continuation<? super Unit> continuation) {
        Object objI = androidx.compose.animation.core.c.i(this.f28199d, new Float(0.0f), this.f28197b, null, null, continuation, 12, null);
        return objI == CoroutineSingletons.COROUTINE_SUSPENDED ? objI : Unit.f107790a;
    }

    @Override // androidx.compose.material3.rb0
    @qd.m
    public Object h(@qd.l yb0 yb0Var, @qd.l Continuation<? super Unit> continuation) {
        Object objC = this.f28199d.C(new Float(xb0.b(yb0Var) ? 1.0f : 0.0f), continuation);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : Unit.f107790a;
    }

    @qd.l
    public final yb0 j() {
        return this.f28196a;
    }

    public final void k(@qd.l yb0 yb0Var) {
        this.f28196a = yb0Var;
    }
}