package androidx.compose.ui.layout;

import androidx.compose.ui.layout.t2;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LookaheadScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\u0007\u001a\u00020\u0003*\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\bR*\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\u0006R\u0018\u0010\u0010\u001a\u00020\u0003*\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/layout/c1;", "Landroidx/compose/ui/layout/b1;", "Lkotlin/Function0;", "Landroidx/compose/ui/layout/j0;", "scopeCoordinates", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "O", "(Landroidx/compose/ui/layout/j0;)Landroidx/compose/ui/layout/j0;", "a", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "b", "Landroidx/compose/ui/layout/t2$a;", "T", "(Landroidx/compose/ui/layout/t2$a;)Landroidx/compose/ui/layout/j0;", "lookaheadScopeCoordinates", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class c1 implements b1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f34066b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private Function0<? extends j0> f34067a;

    /* JADX WARN: Multi-variable type inference failed */
    public c1() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // androidx.compose.ui.layout.b1
    @qd.l
    public j0 O(@qd.l j0 j0Var) {
        z0 z0VarN4;
        z0 z0Var = j0Var instanceof z0 ? (z0) j0Var : null;
        if (z0Var != null) {
            return z0Var;
        }
        Intrinsics.n(j0Var, "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator");
        androidx.compose.ui.node.m1 m1Var = (androidx.compose.ui.node.m1) j0Var;
        androidx.compose.ui.node.v0 v0VarG6 = m1Var.g6();
        return (v0VarG6 == null || (z0VarN4 = v0VarG6.n4()) == null) ? m1Var : z0VarN4;
    }

    @Override // androidx.compose.ui.layout.b1
    @qd.l
    public j0 T(@qd.l t2.a aVar) {
        Function0<? extends j0> function0 = this.f34067a;
        Intrinsics.m(function0);
        return function0.invoke();
    }

    @qd.m
    public final Function0<j0> a() {
        return this.f34067a;
    }

    public final void b(@qd.m Function0<? extends j0> function0) {
        this.f34067a = function0;
    }

    public c1(@qd.m Function0<? extends j0> function0) {
        this.f34067a = function0;
    }

    public /* synthetic */ c1(Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : function0);
    }
}