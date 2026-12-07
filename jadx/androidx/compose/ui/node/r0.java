package androidx.compose.ui.node;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LayoutNodeLayoutDelegate.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a@\u0010\b\u001a\u00020\u0007\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0005H\u0080\b¢\u0006\u0004\b\b\u0010\t\"\u0014\u0010\r\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000b\u0010\f\"\u0018\u0010\u0010\u001a\u00020\u000e*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u000f¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/layout/e1;", "T", "Landroidx/compose/ui/node/l0;", "Landroidx/compose/runtime/collection/d;", "destination", "Lkotlin/Function1;", "transform", "", "b", "(Landroidx/compose/ui/node/l0;Landroidx/compose/runtime/collection/d;Lkotlin/jvm/functions/Function1;)V", "", "a", "Ljava/lang/String;", "MeasuredTwiceErrorMessage", "", "(Landroidx/compose/ui/node/l0;)Z", "isOutMostLookaheadRoot", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLayoutNodeLayoutDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutNodeLayoutDelegate.kt\nandroidx/compose/ui/node/LayoutNodeLayoutDelegateKt\n+ 2 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,498:1\n216#2:499\n436#3,8:500\n*S KotlinDebug\n*F\n+ 1 LayoutNodeLayoutDelegate.kt\nandroidx/compose/ui/node/LayoutNodeLayoutDelegateKt\n*L\n391#1:499\n391#1:500,8\n*E\n"})
public final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final String f34784a = "measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()";

    public static final boolean a(@qd.l l0 l0Var) {
        if (l0Var.t0() == null) {
            return false;
        }
        l0 l0VarL0 = l0Var.L0();
        return (l0VarL0 != null ? l0VarL0.t0() : null) == null || l0Var.n0().g();
    }

    public static final <T extends androidx.compose.ui.layout.e1> void b(@qd.l l0 l0Var, @qd.l androidx.compose.runtime.collection.d<T> dVar, @qd.l Function1<? super l0, ? extends T> function1) {
        androidx.compose.runtime.collection.d<l0> dVarT0 = l0Var.T0();
        Object[] objArr = dVarT0.f29587a;
        int iJ = dVarT0.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            l0 l0Var2 = (l0) objArr[i10];
            if (dVar.J() <= i10) {
                dVar.add(function1.invoke(l0Var2));
            } else {
                dVar.set(i10, function1.invoke(l0Var2));
            }
        }
        dVar.i0(l0Var.W().size(), dVar.J());
    }
}