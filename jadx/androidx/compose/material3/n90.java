package androidx.compose.material3;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Tooltip.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ4\u0010\u000f\u001a\u00020\t*\u00020\t2\u001f\u0010\u000e\u001a\u001b\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\rH\u0017¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0003*\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0019\u001a\u0004\b\u001a\u0010\u0015¨\u0006\u001b"}, d2 = {"Landroidx/compose/material3/n90;", "Landroidx/compose/material3/l90;", "Lkotlin/Function0;", "Landroidx/compose/ui/layout/j0;", "getAnchorBounds", "Landroidx/compose/ui/window/v;", "positionProvider", "<init>", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/v;)V", "Landroidx/compose/ui/g0;", "Lkotlin/Function2;", "Landroidx/compose/ui/draw/k;", "Landroidx/compose/ui/draw/r;", "Lkotlin/ExtensionFunctionType;", "draw", "b", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/layout/h1;", "c", "(Landroidx/compose/ui/layout/h1;)Landroidx/compose/ui/layout/j0;", "a", "()Landroidx/compose/ui/window/v;", "Lkotlin/jvm/functions/Function0;", "f", "()Lkotlin/jvm/functions/Function0;", "Landroidx/compose/ui/window/v;", "g", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class n90 implements l90 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f25150c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Function0<androidx.compose.ui.layout.j0> f25151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.window.v f25152b;

    /* JADX WARN: Multi-variable type inference failed */
    public n90(@qd.l Function0<? extends androidx.compose.ui.layout.j0> function0, @qd.l androidx.compose.ui.window.v vVar) {
        this.f25151a = function0;
        this.f25152b = vVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.draw.r e(Function2 function2, n90 n90Var, androidx.compose.ui.draw.k kVar) {
        return (androidx.compose.ui.draw.r) function2.invoke(kVar, n90Var.f25151a.invoke());
    }

    @Override // androidx.compose.material3.l90
    @qd.l
    public androidx.compose.ui.window.v a() {
        return this.f25152b;
    }

    @Override // androidx.compose.material3.l90
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    public /* synthetic */ androidx.compose.ui.g0 b(androidx.compose.ui.g0 g0Var, final Function2 function2) {
        return androidx.compose.ui.draw.q.c(g0Var, new Function1() { // from class: androidx.compose.material3.m90
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return n90.e(function2, this, (androidx.compose.ui.draw.k) obj);
            }
        });
    }

    @Override // androidx.compose.material3.l90
    @qd.m
    public androidx.compose.ui.layout.j0 c(@qd.l androidx.compose.ui.layout.h1 h1Var) {
        return this.f25151a.invoke();
    }

    @qd.l
    public final Function0<androidx.compose.ui.layout.j0> f() {
        return this.f25151a;
    }

    @qd.l
    public final androidx.compose.ui.window.v g() {
        return this.f25152b;
    }
}