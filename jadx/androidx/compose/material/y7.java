package androidx.compose.material;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: SwipeToDismiss.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0016B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rH\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0010\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Landroidx/compose/material/y7;", "Landroidx/compose/material/em;", "Landroidx/compose/material/z7;", "initialValue", "Lkotlin/Function1;", "", "confirmStateChange", "<init>", "(Landroidx/compose/material/z7;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/material/u7;", "direction", "c0", "(Landroidx/compose/material/u7;)Z", "", "d0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a0", "(Landroidx/compose/material/u7;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b0", "()Landroidx/compose/material/u7;", "dismissDirection", "s", "a", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@ga
public final class y7 extends em<z7> {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    public static final a f19910s = new a();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f19911t = 0;

    /* JADX INFO: compiled from: SwipeToDismiss.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/material/y7$a;", "", "<init>", "()V", "Lkotlin/Function1;", "Landroidx/compose/material/z7;", "", "confirmStateChange", "Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/material/y7;", "c", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/saveable/d0;", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public static y7 a(Function1 function1, z7 z7Var) {
            return new y7(z7Var, function1);
        }

        public static z7 b(androidx.compose.runtime.saveable.h0 h0Var, y7 y7Var) {
            return (z7) y7Var.t();
        }

        private static final z7 d(androidx.compose.runtime.saveable.h0 h0Var, y7 y7Var) {
            return (z7) y7Var.t();
        }

        private static final y7 e(Function1 function1, z7 z7Var) {
            return new y7(z7Var, function1);
        }

        @qd.l
        public final androidx.compose.runtime.saveable.d0<y7, z7> c(@qd.l final Function1<? super z7, Boolean> function1) {
            return androidx.compose.runtime.saveable.g0.e(new w7(), new Function1() { // from class: androidx.compose.material.x7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return new y7((z7) obj, function1);
                }
            });
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public y7(@qd.l z7 z7Var, @qd.l Function1<? super z7, Boolean> function1) {
        super(z7Var, null, function1, 2, null);
    }

    public static /* synthetic */ boolean Y(z7 z7Var) {
        return true;
    }

    private static final boolean Z(z7 z7Var) {
        return true;
    }

    @qd.m
    public final Object a0(@qd.l u7 u7Var, @qd.l Continuation<? super Unit> continuation) {
        Object objN = em.n(this, u7Var == u7.StartToEnd ? z7.DismissedToEnd : z7.DismissedToStart, null, continuation, 2, null);
        return objN == CoroutineSingletons.COROUTINE_SUSPENDED ? objN : Unit.f107790a;
    }

    @qd.m
    public final u7 b0() {
        if (((Number) z().getValue()).floatValue() == 0.0f) {
            return null;
        }
        return ((Number) z().getValue()).floatValue() > 0.0f ? u7.StartToEnd : u7.EndToStart;
    }

    public final boolean c0(@qd.l u7 u7Var) {
        return t() == (u7Var == u7.StartToEnd ? z7.DismissedToEnd : z7.DismissedToStart);
    }

    @qd.m
    public final Object d0(@qd.l Continuation<? super Unit> continuation) {
        Object objN = em.n(this, z7.Default, null, continuation, 2, null);
        return objN == CoroutineSingletons.COROUTINE_SUSPENDED ? objN : Unit.f107790a;
    }

    public /* synthetic */ y7(z7 z7Var, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(z7Var, (i10 & 2) != 0 ? new v7() : function1);
    }
}