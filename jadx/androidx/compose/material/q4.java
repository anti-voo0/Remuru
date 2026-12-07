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

/* JADX INFO: compiled from: BottomSheetScaffold.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.a9
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u0000 22\u00020\u0001:\u0001\u001fB=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b\u0015\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\"\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00022\b\b\u0002\u0010\u0019\u001a\u00020\u0007H\u0080@¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0002H\u0080@¢\u0006\u0004\b\u001c\u0010\u001dR \u0010#\u001a\b\u0012\u0004\u0012\u00020\u00020\u001e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010'\u001a\u00020\u00078GX\u0087\u0004¢\u0006\f\u0012\u0004\b%\u0010&\u001a\u0004\b$\u0010\u0017R\u0011\u0010*\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0011\u0010,\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b+\u0010)R\u0011\u0010/\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0011\u00101\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b0\u0010.¨\u00063"}, d2 = {"Landroidx/compose/material/q4;", "", "Landroidx/compose/material/r4;", "initialValue", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/animation/core/n;", "", "animationSpec", "Lkotlin/Function1;", "", "confirmValueChange", "<init>", "(Landroidx/compose/material/r4;Landroidx/compose/ui/unit/e;Landroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function1;)V", "from", "to", "r", "(Landroidx/compose/material/r4;Landroidx/compose/material/r4;)F", "", "j", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i", "s", "()F", "target", "velocity", "g", "(Landroidx/compose/material/r4;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "t", "(Landroidx/compose/material/r4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/material/z;", "a", "Landroidx/compose/material/z;", "k", "()Landroidx/compose/material/z;", "anchoredDraggableState", "m", "n", "()V", "progress", "l", "()Landroidx/compose/material/r4;", "currentValue", "o", "targetValue", "q", "()Z", "isExpanded", "p", "isCollapsed", "b", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBottomSheetScaffold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BottomSheetScaffold.kt\nandroidx/compose/material/BottomSheetState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,601:1\n1#2:602\n*E\n"})
public final class q4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f18817b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f18818c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final z<r4> f18819a;

    /* JADX INFO: compiled from: BottomSheetScaffold.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\u000f\u001a\f\u0012\u0004\u0012\u00020\u000e\u0012\u0002\b\u00030\r2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/compose/material/q4$a;", "", "<init>", "()V", "Landroidx/compose/animation/core/n;", "", "animationSpec", "Lkotlin/Function1;", "Landroidx/compose/material/r4;", "", "confirmStateChange", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/material/q4;", "c", "(Landroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/unit/e;)Landroidx/compose/runtime/saveable/d0;", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public static q4 b(androidx.compose.ui.unit.e eVar, androidx.compose.animation.core.n nVar, Function1 function1, r4 r4Var) {
            return new q4(r4Var, eVar, nVar, function1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final r4 d(androidx.compose.runtime.saveable.h0 h0Var, q4 q4Var) {
            return q4Var.k().y();
        }

        private static final q4 e(androidx.compose.ui.unit.e eVar, androidx.compose.animation.core.n nVar, Function1 function1, r4 r4Var) {
            return new q4(r4Var, eVar, nVar, function1);
        }

        @qd.l
        public final androidx.compose.runtime.saveable.d0<q4, ?> c(@qd.l final androidx.compose.animation.core.n<Float> nVar, @qd.l final Function1<? super r4, Boolean> function1, @qd.l final androidx.compose.ui.unit.e eVar) {
            return androidx.compose.runtime.saveable.g0.e(new o4(), new Function1() { // from class: androidx.compose.material.p4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return new q4((r4) obj, eVar, nVar, function1);
                }
            });
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public q4(@qd.l r4 r4Var, @qd.l final androidx.compose.ui.unit.e eVar, @qd.l androidx.compose.animation.core.n<Float> nVar, @qd.l Function1<? super r4, Boolean> function1) {
        this.f18819a = new z<>(r4Var, new Function1() { // from class: androidx.compose.material.m4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Float.valueOf(q4.e(eVar, ((Float) obj).floatValue()));
            }
        }, new Function0() { // from class: androidx.compose.material.n4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Float.valueOf(q4.f(eVar));
            }
        }, nVar, function1);
    }

    public static /* synthetic */ boolean c(r4 r4Var) {
        return true;
    }

    private static final boolean d(r4 r4Var) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float e(androidx.compose.ui.unit.e eVar, float f10) {
        return eVar.va(i4.I());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float f(androidx.compose.ui.unit.e eVar) {
        return eVar.va(i4.J());
    }

    public static /* synthetic */ Object h(q4 q4Var, r4 r4Var, float f10, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f10 = q4Var.f18819a.B();
        }
        return q4Var.g(r4Var, f10, continuation);
    }

    @Deprecated(message = "Please use the progress function to query progress explicitly between targets.", replaceWith = @ReplaceWith(expression = "progress(from = , to = )", imports = {}))
    @ga
    public static /* synthetic */ void n() {
    }

    @qd.m
    public final Object g(@qd.l r4 r4Var, float f10, @qd.l Continuation<? super Unit> continuation) {
        Object objF = r.f(this.f18819a, r4Var, f10, continuation);
        return objF == CoroutineSingletons.COROUTINE_SUSPENDED ? objF : Unit.f107790a;
    }

    @qd.m
    public final Object i(@qd.l Continuation<? super Unit> continuation) {
        Object objG = r.g(this.f18819a, r4.Collapsed, 0.0f, continuation, 2, null);
        return objG == CoroutineSingletons.COROUTINE_SUSPENDED ? objG : Unit.f107790a;
    }

    @qd.m
    public final Object j(@qd.l Continuation<? super Unit> continuation) {
        d8<r4> d8VarU = this.f18819a.u();
        r4 r4Var = r4.Expanded;
        if (!d8VarU.d(r4Var)) {
            r4Var = r4.Collapsed;
        }
        Object objG = r.g(this.f18819a, r4Var, 0.0f, continuation, 2, null);
        return objG == CoroutineSingletons.COROUTINE_SUSPENDED ? objG : Unit.f107790a;
    }

    @qd.l
    public final z<r4> k() {
        return this.f18819a;
    }

    @qd.l
    public final r4 l() {
        return this.f18819a.y();
    }

    @androidx.annotation.x(from = 0.0d, to = 1.0d)
    public final float m() {
        return this.f18819a.E();
    }

    @qd.l
    public final r4 o() {
        return this.f18819a.F();
    }

    public final boolean p() {
        return this.f18819a.y() == r4.Collapsed;
    }

    public final boolean q() {
        return this.f18819a.y() == r4.Expanded;
    }

    @androidx.annotation.x(from = 0.0d, to = 1.0d)
    public final float r(@qd.l r4 r4Var, @qd.l r4 r4Var2) {
        float fC = this.f18819a.u().c(r4Var);
        float fC2 = this.f18819a.u().c(r4Var2);
        float fH = (RangesKt.H(this.f18819a.C(), Math.min(fC, fC2), Math.max(fC, fC2)) - fC) / (fC2 - fC);
        if (Float.isNaN(fH)) {
            return 1.0f;
        }
        return Math.abs(fH);
    }

    public final float s() {
        return this.f18819a.K();
    }

    @qd.m
    public final Object t(@qd.l r4 r4Var, @qd.l Continuation<? super Unit> continuation) {
        Object objK = r.k(this.f18819a, r4Var, continuation);
        return objK == CoroutineSingletons.COROUTINE_SUSPENDED ? objK : Unit.f107790a;
    }

    public /* synthetic */ q4(r4 r4Var, androidx.compose.ui.unit.e eVar, androidx.compose.animation.core.n nVar, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(r4Var, eVar, (i10 & 4) != 0 ? r3.f18989a.a() : nVar, (i10 & 8) != 0 ? new l4() : function1);
    }
}