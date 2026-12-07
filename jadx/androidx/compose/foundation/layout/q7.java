package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Offset.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a'\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a'\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0006\u0010\u0005\u001a*\u0010\f\u001a\u00020\u0000*\u00020\u00002\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n¢\u0006\u0004\b\f\u0010\r\u001a*\u0010\u000e\u001a\u00020\u0000*\u00020\u00002\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n¢\u0006\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/g0;", "Landroidx/compose/ui/unit/i;", "x", "y", "l", "(Landroidx/compose/ui/g0;FF)Landroidx/compose/ui/g0;", "g", "Lkotlin/Function1;", "Landroidx/compose/ui/unit/e;", "Landroidx/compose/ui/unit/r;", "Lkotlin/ExtensionFunctionType;", "offset", "j", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;", "e", "foundation-layout"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOffset.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Offset.kt\nandroidx/compose/foundation/layout/OffsetKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,273:1\n118#2:274\n118#2:275\n*S KotlinDebug\n*F\n+ 1 Offset.kt\nandroidx/compose/foundation/layout/OffsetKt\n*L\n50#1:274\n78#1:275\n*E\n"})
public final class q7 {
    @qd.l
    public static final androidx.compose.ui.g0 e(@qd.l androidx.compose.ui.g0 g0Var, @qd.l final Function1<? super androidx.compose.ui.unit.e, androidx.compose.ui.unit.r> function1) {
        return g0Var.w3(new t7(function1, false, new Function1() { // from class: androidx.compose.foundation.layout.n7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return q7.f(function1, (androidx.compose.ui.platform.n2) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(Function1 function1, androidx.compose.ui.platform.n2 n2Var) {
        n2Var.d("absoluteOffset");
        n2Var.b().c("offset", function1);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final androidx.compose.ui.g0 g(@qd.l androidx.compose.ui.g0 g0Var, final float f10, final float f11) {
        return g0Var.w3(new l7(f10, f11, false, new Function1() { // from class: androidx.compose.foundation.layout.o7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return q7.i(f10, f11, (androidx.compose.ui.platform.n2) obj);
            }
        }, null));
    }

    public static androidx.compose.ui.g0 h(androidx.compose.ui.g0 g0Var, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = 0;
        }
        if ((i10 & 2) != 0) {
            f11 = 0;
        }
        return g(g0Var, f10, f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(float f10, float f11, androidx.compose.ui.platform.n2 n2Var) {
        n2Var.d("absoluteOffset");
        androidx.compose.foundation.g4.a(f10, n2Var.b(), "x", n2Var).c("y", androidx.compose.ui.unit.i.d(f11));
        return Unit.f107790a;
    }

    @qd.l
    public static final androidx.compose.ui.g0 j(@qd.l androidx.compose.ui.g0 g0Var, @qd.l final Function1<? super androidx.compose.ui.unit.e, androidx.compose.ui.unit.r> function1) {
        return g0Var.w3(new t7(function1, true, new Function1() { // from class: androidx.compose.foundation.layout.m7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return q7.k(function1, (androidx.compose.ui.platform.n2) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(Function1 function1, androidx.compose.ui.platform.n2 n2Var) {
        n2Var.d("offset");
        n2Var.b().c("offset", function1);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final androidx.compose.ui.g0 l(@qd.l androidx.compose.ui.g0 g0Var, final float f10, final float f11) {
        return g0Var.w3(new l7(f10, f11, true, new Function1() { // from class: androidx.compose.foundation.layout.p7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return q7.n(f10, f11, (androidx.compose.ui.platform.n2) obj);
            }
        }, null));
    }

    public static androidx.compose.ui.g0 m(androidx.compose.ui.g0 g0Var, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = 0;
        }
        if ((i10 & 2) != 0) {
            f11 = 0;
        }
        return l(g0Var, f10, f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(float f10, float f11, androidx.compose.ui.platform.n2 n2Var) {
        n2Var.d("offset");
        androidx.compose.foundation.g4.a(f10, n2Var.b(), "x", n2Var).c("y", androidx.compose.ui.unit.i.d(f11));
        return Unit.f107790a;
    }
}