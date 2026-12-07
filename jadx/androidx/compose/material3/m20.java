package androidx.compose.material3;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SwipeToDismissBox.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0007\u0018\u0000 82\u00020\u0001:\u0001\u001cB4\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\n\u0010\u000bBR\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000e0\u0004\u0012!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\n\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0005¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u001a\u0010\u0016R \u0010 \u001a\b\u0012\u0004\u0012\u00020\u00020\u001b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR.\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0017\u0010*\u001a\u00020\u00058G¢\u0006\f\u0012\u0004\b(\u0010)\u001a\u0004\b'\u0010\u0012R\u0014\u0010-\u001a\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0014\u0010/\u001a\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\u0012R\u0011\u00102\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b0\u00101R\u0011\u0010\u0013\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b3\u00101R\u0011\u00105\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b4\u00101R\u0011\u00107\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b6\u00101¨\u00069"}, d2 = {"Landroidx/compose/material3/m20;", "", "Landroidx/compose/material3/n20;", "initialValue", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "totalDistance", "positionalThreshold", "<init>", "(Landroidx/compose/material3/n20;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/unit/e;", "density", "", "confirmValueChange", "(Landroidx/compose/material3/n20;Landroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "p", "()F", "targetValue", "", "s", "(Landroidx/compose/material3/n20;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "q", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "direction", "e", "Landroidx/compose/foundation/gestures/y;", "a", "Landroidx/compose/foundation/gestures/y;", "f", "()Landroidx/compose/foundation/gestures/y;", "anchoredDraggableState", "b", "Lkotlin/jvm/functions/Function1;", "j", "()Lkotlin/jvm/functions/Function1;", "r", "(Lkotlin/jvm/functions/Function1;)V", "k", "l", "()V", "progress", "o", "()Z", "useFlingBehavior", "i", "offset", "g", "()Landroidx/compose/material3/n20;", "currentValue", "n", "m", "settledValue", "h", "dismissDirection", "c", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSwipeToDismissBox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SwipeToDismissBox.kt\nandroidx/compose/material3/SwipeToDismissBoxState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,394:1\n1#2:395\n*E\n"})
public final class m20 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final a f24829c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f24830d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.gestures.y<n20> f24831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Function1<? super Float, Float> f24832b;

    /* JADX INFO: compiled from: SwipeToDismissBox.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JZ\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00050\u000f2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\b0\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J<\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00050\u000f2!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\b0\u0004¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/compose/material3/m20$a;", "", "<init>", "()V", "Lkotlin/Function1;", "Landroidx/compose/material3/n20;", "", "confirmValueChange", "", "Lkotlin/ParameterName;", "name", "totalDistance", "positionalThreshold", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/material3/m20;", "f", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/unit/e;)Landroidx/compose/runtime/saveable/d0;", "e", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/saveable/d0;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public static m20 a(androidx.compose.ui.unit.e eVar, Function1 function1, Function1 function12, n20 n20Var) {
            return new m20(n20Var, eVar, function1, function12);
        }

        public static n20 b(androidx.compose.runtime.saveable.h0 h0Var, m20 m20Var) {
            return m20Var.g();
        }

        public static m20 c(Function1 function1, n20 n20Var) {
            return new m20(n20Var, function1);
        }

        public static n20 d(androidx.compose.runtime.saveable.h0 h0Var, m20 m20Var) {
            return m20Var.g();
        }

        private static final n20 g(androidx.compose.runtime.saveable.h0 h0Var, m20 m20Var) {
            return m20Var.g();
        }

        private static final m20 h(androidx.compose.ui.unit.e eVar, Function1 function1, Function1 function12, n20 n20Var) {
            return new m20(n20Var, eVar, function1, function12);
        }

        private static final n20 i(androidx.compose.runtime.saveable.h0 h0Var, m20 m20Var) {
            return m20Var.g();
        }

        private static final m20 j(Function1 function1, n20 n20Var) {
            return new m20(n20Var, function1);
        }

        @qd.l
        public final androidx.compose.runtime.saveable.d0<m20, n20> e(@qd.l final Function1<? super Float, Float> function1) {
            return androidx.compose.runtime.saveable.g0.e(new i20(), new Function1() { // from class: androidx.compose.material3.j20
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return new m20((n20) obj, function1);
                }
            });
        }

        @Deprecated(level = DeprecationLevel.WARNING, message = "confirmValueChange is deprecated without replacement. Rather than relying on a callback to veto state changes, the anchor set should not include disallowed anchors. See androidx.compose.foundation.samples.AnchoredDraggableDynamicAnchorsSample for an example of using dynamic anchors over confirmValueChange.", replaceWith = @ReplaceWith(expression = "Saver(positionalThreshold, density)", imports = {}))
        @qd.l
        public final androidx.compose.runtime.saveable.d0<m20, n20> f(@qd.l final Function1<? super n20, Boolean> function1, @qd.l final Function1<? super Float, Float> function12, @qd.l final androidx.compose.ui.unit.e eVar) {
            return androidx.compose.runtime.saveable.g0.e(new k20(), new Function1() { // from class: androidx.compose.material3.l20
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return new m20((n20) obj, eVar, function1, function12);
                }
            });
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public m20(@qd.l n20 n20Var, @qd.l Function1<? super Float, Float> function1) {
        this.f24831a = new androidx.compose.foundation.gestures.y<>(n20Var);
        this.f24832b = function1;
    }

    public static /* synthetic */ boolean a(n20 n20Var) {
        return true;
    }

    private static final boolean c(n20 n20Var) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float d(androidx.compose.ui.unit.e eVar) {
        return eVar.va(f20.r());
    }

    public static /* synthetic */ void l() {
    }

    @qd.m
    public final Object e(@qd.l n20 n20Var, @qd.l Continuation<? super Unit> continuation) {
        Object objJ = androidx.compose.foundation.gestures.k.J(this.f24831a, n20Var, null, continuation, 2, null);
        return objJ == CoroutineSingletons.COROUTINE_SUSPENDED ? objJ : Unit.f107790a;
    }

    @qd.l
    public final androidx.compose.foundation.gestures.y<n20> f() {
        return this.f24831a;
    }

    @qd.l
    public final n20 g() {
        return (n20) this.f24831a.v();
    }

    @qd.l
    public final n20 h() {
        return (this.f24831a.A() == 0.0f || Float.isNaN(this.f24831a.A())) ? n20.Settled : this.f24831a.A() > 0.0f ? n20.StartToEnd : n20.EndToStart;
    }

    public final float i() {
        return this.f24831a.A();
    }

    @qd.l
    public final Function1<Float, Float> j() {
        Function1 function1 = this.f24832b;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.S("positionalThreshold");
        throw null;
    }

    @androidx.annotation.x(from = 0.0d, to = 1.0d)
    public final float k() {
        return this.f24831a.C();
    }

    @qd.l
    public final n20 m() {
        return (n20) this.f24831a.E();
    }

    @qd.l
    public final n20 n() {
        return (n20) this.f24831a.H();
    }

    public final boolean o() {
        return this.f24832b != null;
    }

    public final float p() {
        return this.f24831a.P();
    }

    @qd.m
    public final Object q(@qd.l Continuation<? super Unit> continuation) {
        Object objJ = androidx.compose.foundation.gestures.k.J(this.f24831a, n20.Settled, null, continuation, 2, null);
        return objJ == CoroutineSingletons.COROUTINE_SUSPENDED ? objJ : Unit.f107790a;
    }

    public final void r(@qd.l Function1<? super Float, Float> function1) {
        this.f24832b = function1;
    }

    @qd.m
    public final Object s(@qd.l n20 n20Var, @qd.l Continuation<? super Unit> continuation) {
        Object objU = androidx.compose.foundation.gestures.k.U(this.f24831a, n20Var, continuation);
        return objU == CoroutineSingletons.COROUTINE_SUSPENDED ? objU : Unit.f107790a;
    }

    public /* synthetic */ m20(n20 n20Var, androidx.compose.ui.unit.e eVar, Function1 function1, Function1 function12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(n20Var, eVar, (i10 & 4) != 0 ? new g20() : function1, function12);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "confirmValueChange is deprecated without replacement. Rather than relying on a callback to veto state changes, the anchor set should not include disallowed anchors. See androidx.compose.foundation.samples.AnchoredDraggableDynamicAnchorsSample for an example of using dynamic anchors over confirmValueChange.", replaceWith = @ReplaceWith(expression = "SwipeToDismissBoxState(initialValue, density, positionalThreshold)", imports = {}))
    public m20(@qd.l n20 n20Var, @qd.l final androidx.compose.ui.unit.e eVar, @qd.l Function1<? super n20, Boolean> function1, @qd.l Function1<? super Float, Float> function12) {
        androidx.compose.foundation.gestures.c cVar = androidx.compose.foundation.gestures.c.f8354a;
        this.f24831a = androidx.compose.foundation.gestures.k.j(n20Var, function12, new Function0() { // from class: androidx.compose.material3.h20
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Float.valueOf(m20.d(eVar));
            }
        }, cVar.f(), cVar.d(), function1);
    }
}