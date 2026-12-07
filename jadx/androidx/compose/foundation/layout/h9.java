package androidx.compose.foundation.layout;

import androidx.compose.ui.e;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Row.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0017¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\r\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0011\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0017¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u0004*\u00020\u0004H\u0017¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0019\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015H\u0016¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Landroidx/compose/foundation/layout/h9;", "Landroidx/compose/foundation/layout/f9;", "<init>", "()V", "Landroidx/compose/ui/g0;", "", "weight", "", "fill", "g", "(Landroidx/compose/ui/g0;FZ)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/e$c;", "alignment", "n", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/e$c;)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/layout/u;", "alignmentLine", "j", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/layout/u;)Landroidx/compose/ui/g0;", "o", "(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/j1;", "", "alignmentLineBlock", "d", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@PublishedApi
@SourceDebugExtension({"SMAP\nRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Row.kt\nandroidx/compose/foundation/layout/RowScopeInstance\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/layout/internal/InlineClassHelperKt\n*L\n1#1,411:1\n93#2,4:412\n*S KotlinDebug\n*F\n+ 1 Row.kt\nandroidx/compose/foundation/layout/RowScopeInstance\n*L\n384#1:412,4\n*E\n"})
public final class h9 implements f9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final h9 f10034a = new h9();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f10035b = 0;

    private h9() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int s(Function1 function1, androidx.compose.ui.layout.j1 j1Var) {
        return ((Number) function1.invoke(j1Var)).intValue();
    }

    @Override // androidx.compose.foundation.layout.f9
    @qd.l
    public androidx.compose.ui.g0 d(@qd.l androidx.compose.ui.g0 g0Var, @qd.l final Function1<? super androidx.compose.ui.layout.j1, Integer> function1) {
        return g0Var.w3(new kc(new i() { // from class: androidx.compose.foundation.layout.g9
            @Override // androidx.compose.foundation.layout.i
            public final int a(androidx.compose.ui.layout.j1 j1Var) {
                return h9.s(function1, j1Var);
            }
        }));
    }

    @Override // androidx.compose.foundation.layout.f9
    @androidx.compose.runtime.a9
    @qd.l
    public androidx.compose.ui.g0 g(@qd.l androidx.compose.ui.g0 g0Var, float f10, boolean z10) {
        if (f10 <= 0.0d) {
            w.a.f("invalid weight; must be greater than zero");
        }
        if (f10 > Float.MAX_VALUE) {
            f10 = Float.MAX_VALUE;
        }
        return g0Var.w3(new g7(f10, z10));
    }

    @Override // androidx.compose.foundation.layout.f9
    @androidx.compose.runtime.a9
    @qd.l
    public androidx.compose.ui.g0 j(@qd.l androidx.compose.ui.g0 g0Var, @qd.l androidx.compose.ui.layout.u uVar) {
        return g0Var.w3(new lc(uVar));
    }

    @Override // androidx.compose.foundation.layout.f9
    @androidx.compose.runtime.a9
    @qd.l
    public androidx.compose.ui.g0 n(@qd.l androidx.compose.ui.g0 g0Var, @qd.l e.c cVar) {
        return g0Var.w3(new ka(cVar));
    }

    @Override // androidx.compose.foundation.layout.f9
    @androidx.compose.runtime.a9
    @qd.l
    public androidx.compose.ui.g0 o(@qd.l androidx.compose.ui.g0 g0Var) {
        return j(g0Var, androidx.compose.ui.layout.b.a());
    }
}