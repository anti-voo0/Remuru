package androidx.compose.material;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Drawer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b!\b\u0007\u0018\u0000 H2\u00020\u0001:\u0001#B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\nH\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b\u0017\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b\u0018\u0010\u0016J\"\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00022\b\b\u0002\u0010\u001a\u001a\u00020\nH\u0080@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0002H\u0080@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0002H\u0000¢\u0006\u0004\b \u0010!R \u0010'\u001a\b\u0012\u0004\u0012\u00020\u00020\"8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010-\u001a\u00020(8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001a\u00107\u001a\u00020\n8GX\u0087\u0004¢\u0006\f\u0012\u0004\b5\u00106\u001a\u0004\b4\u0010\u000fR\u0014\u0010:\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b8\u00109R\u0011\u0010=\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b;\u0010<R\u0011\u0010?\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b>\u0010\u000fR\u0011\u0010A\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b@\u0010<R\u0011\u0010C\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bB\u00109R\u0011\u0010E\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bD\u00109R\u0011\u0010G\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bF\u00109¨\u0006I"}, d2 = {"Landroidx/compose/material/a3;", "", "Landroidx/compose/material/b3;", "initialValue", "Landroidx/compose/ui/unit/e;", "density", "Lkotlin/Function1;", "", "confirmStateChange", "Landroidx/compose/animation/core/n;", "", "animationSpec", "<init>", "(Landroidx/compose/material/b3;Landroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/n;)V", "z", "()F", "from", "to", "y", "(Landroidx/compose/material/b3;Landroidx/compose/material/b3;)F", "", "x", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i", "k", "target", "velocity", "g", "(Landroidx/compose/material/b3;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "B", "(Landroidx/compose/material/b3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "value", "j", "(Landroidx/compose/material/b3;)Z", "Landroidx/compose/material/z;", "a", "Landroidx/compose/material/z;", "l", "()Landroidx/compose/material/z;", "anchoredDraggableState", "Landroidx/compose/ui/input/nestedscroll/a;", "b", "Landroidx/compose/ui/input/nestedscroll/a;", "o", "()Landroidx/compose/ui/input/nestedscroll/a;", "nestedScrollConnection", "c", "Landroidx/compose/ui/unit/e;", "n", "()Landroidx/compose/ui/unit/e;", "A", "(Landroidx/compose/ui/unit/e;)V", "q", "r", "()V", "progress", "w", "()Z", "isOpenEnabled", "s", "()Landroidx/compose/material/b3;", "targetValue", "p", "offset", "m", "currentValue", "v", "isOpen", "t", "isClosed", "u", "isExpanded", "d", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nDrawer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Drawer.kt\nandroidx/compose/material/BottomDrawerState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,838:1\n1#2:839\n*E\n"})
public final class a3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    public static final a f16230d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f16231e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final z<b3> f16232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.input.nestedscroll.a f16233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.unit.e f16234c;

    /* JADX INFO: compiled from: Drawer.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00070\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/compose/material/a3$a;", "", "<init>", "()V", "Landroidx/compose/ui/unit/e;", "density", "Lkotlin/Function1;", "Landroidx/compose/material/b3;", "", "confirmStateChange", "Landroidx/compose/animation/core/n;", "", "animationSpec", "Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/material/a3;", "c", "(Landroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/n;)Landroidx/compose/runtime/saveable/d0;", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public static a3 b(androidx.compose.ui.unit.e eVar, Function1 function1, androidx.compose.animation.core.n nVar, b3 b3Var) {
            return new a3(b3Var, eVar, function1, nVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final b3 d(androidx.compose.runtime.saveable.h0 h0Var, a3 a3Var) {
            return a3Var.l().y();
        }

        private static final a3 e(androidx.compose.ui.unit.e eVar, Function1 function1, androidx.compose.animation.core.n nVar, b3 b3Var) {
            return new a3(b3Var, eVar, function1, nVar);
        }

        @qd.l
        public final androidx.compose.runtime.saveable.d0<a3, b3> c(@qd.l final androidx.compose.ui.unit.e eVar, @qd.l final Function1<? super b3, Boolean> function1, @qd.l final androidx.compose.animation.core.n<Float> nVar) {
            return androidx.compose.runtime.saveable.g0.e(new y2(), new Function1() { // from class: androidx.compose.material.z2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return new a3((b3) obj, eVar, function1, nVar);
                }
            });
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public a3(@qd.l b3 b3Var, @qd.l final androidx.compose.ui.unit.e eVar, @qd.l Function1<? super b3, Boolean> function1, @qd.l androidx.compose.animation.core.n<Float> nVar) {
        z<b3> zVar = new z<>(b3Var, new Function1() { // from class: androidx.compose.material.v2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Float.valueOf(a3.e(eVar, ((Float) obj).floatValue()));
            }
        }, new Function0() { // from class: androidx.compose.material.w2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Float.valueOf(a3.f(eVar));
            }
        }, nVar, function1);
        this.f16232a = zVar;
        this.f16233b = o9.m0(zVar);
    }

    public static /* synthetic */ boolean a(b3 b3Var) {
        return true;
    }

    private static final boolean d(b3 b3Var) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float e(androidx.compose.ui.unit.e eVar, float f10) {
        return eVar.va(o9.f18366b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float f(androidx.compose.ui.unit.e eVar) {
        return eVar.va(o9.f18367c);
    }

    public static /* synthetic */ Object h(a3 a3Var, b3 b3Var, float f10, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f10 = a3Var.f16232a.B();
        }
        return a3Var.g(b3Var, f10, continuation);
    }

    @Deprecated(message = "Please use the progress function to query progress explicitly between targets.", replaceWith = @ReplaceWith(expression = "progress(from = , to = )", imports = {}))
    @ga
    public static /* synthetic */ void r() {
    }

    private final boolean w() {
        return this.f16232a.u().d(b3.Open);
    }

    public final void A(@qd.m androidx.compose.ui.unit.e eVar) {
        this.f16234c = eVar;
    }

    @qd.m
    public final Object B(@qd.l b3 b3Var, @qd.l Continuation<? super Unit> continuation) {
        Object objK = r.k(this.f16232a, b3Var, continuation);
        return objK == CoroutineSingletons.COROUTINE_SUSPENDED ? objK : Unit.f107790a;
    }

    @qd.m
    public final Object g(@qd.l b3 b3Var, float f10, @qd.l Continuation<? super Unit> continuation) {
        Object objF = r.f(this.f16232a, b3Var, f10, continuation);
        return objF == CoroutineSingletons.COROUTINE_SUSPENDED ? objF : Unit.f107790a;
    }

    @qd.m
    public final Object i(@qd.l Continuation<? super Unit> continuation) {
        Object objG = r.g(this.f16232a, b3.Closed, 0.0f, continuation, 2, null);
        return objG == CoroutineSingletons.COROUTINE_SUSPENDED ? objG : Unit.f107790a;
    }

    public final boolean j(@qd.l b3 b3Var) {
        return this.f16232a.x().invoke(b3Var).booleanValue();
    }

    @qd.m
    public final Object k(@qd.l Continuation<? super Unit> continuation) {
        Object objG = r.g(this.f16232a, b3.Expanded, 0.0f, continuation, 2, null);
        return objG == CoroutineSingletons.COROUTINE_SUSPENDED ? objG : Unit.f107790a;
    }

    @qd.l
    public final z<b3> l() {
        return this.f16232a;
    }

    @qd.l
    public final b3 m() {
        return this.f16232a.y();
    }

    @qd.m
    public final androidx.compose.ui.unit.e n() {
        return this.f16234c;
    }

    @qd.l
    public final androidx.compose.ui.input.nestedscroll.a o() {
        return this.f16233b;
    }

    public final float p() {
        return this.f16232a.C();
    }

    @androidx.annotation.x(from = 0.0d, to = 1.0d)
    public final float q() {
        return this.f16232a.E();
    }

    @qd.l
    public final b3 s() {
        return this.f16232a.F();
    }

    public final boolean t() {
        return this.f16232a.y() == b3.Closed;
    }

    public final boolean u() {
        return this.f16232a.y() == b3.Expanded;
    }

    public final boolean v() {
        return this.f16232a.y() != b3.Closed;
    }

    @qd.m
    public final Object x(@qd.l Continuation<? super Unit> continuation) {
        Object objG = r.g(this.f16232a, w() ? b3.Open : b3.Expanded, 0.0f, continuation, 2, null);
        return objG == CoroutineSingletons.COROUTINE_SUSPENDED ? objG : Unit.f107790a;
    }

    @androidx.annotation.x(from = 0.0d, to = 1.0d)
    public final float y(@qd.l b3 b3Var, @qd.l b3 b3Var2) {
        float fC = this.f16232a.u().c(b3Var);
        float fC2 = this.f16232a.u().c(b3Var2);
        float fH = (RangesKt.H(this.f16232a.C(), Math.min(fC, fC2), Math.max(fC, fC2)) - fC) / (fC2 - fC);
        if (Float.isNaN(fH)) {
            return 1.0f;
        }
        return Math.abs(fH);
    }

    public final float z() {
        return this.f16232a.K();
    }

    public /* synthetic */ a3(b3 b3Var, androidx.compose.ui.unit.e eVar, Function1 function1, androidx.compose.animation.core.n nVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(b3Var, eVar, (i10 & 4) != 0 ? new x2() : function1, (i10 & 8) != 0 ? i8.f17579a.a() : nVar);
    }
}