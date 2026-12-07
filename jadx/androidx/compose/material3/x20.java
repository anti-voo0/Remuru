package androidx.compose.material3;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: TabRow.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001JD\u0010\f\u001a\u00020\u0002*\u00020\u00022/\u0010\u000b\u001a+\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\t0\u0003¢\u0006\u0002\b\nH&¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0012\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0012\u0010\u0013ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0014À\u0006\u0001"}, d2 = {"Landroidx/compose/material3/x20;", "", "Landroidx/compose/ui/g0;", "Lkotlin/Function4;", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "Landroidx/compose/ui/unit/c;", "", "Landroidx/compose/material3/f30;", "Landroidx/compose/ui/layout/g1;", "Lkotlin/ExtensionFunctionType;", "measure", "a", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function4;)Landroidx/compose/ui/g0;", "", "selectedTabIndex", "", "matchContentSize", "b", "(Landroidx/compose/ui/g0;IZ)Landroidx/compose/ui/g0;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface x20 {
    static /* synthetic */ androidx.compose.ui.g0 d(x20 x20Var, androidx.compose.ui.g0 g0Var, int i10, boolean z10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tabIndicatorOffset");
        }
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        return x20Var.b(g0Var, i10, z10);
    }

    @qd.l
    androidx.compose.ui.g0 a(@qd.l androidx.compose.ui.g0 g0Var, @qd.l Function4<? super androidx.compose.ui.layout.h1, ? super androidx.compose.ui.layout.e1, ? super androidx.compose.ui.unit.c, ? super List<f30>, ? extends androidx.compose.ui.layout.g1> function4);

    @qd.l
    androidx.compose.ui.g0 b(@qd.l androidx.compose.ui.g0 g0Var, int i10, boolean z10);
}