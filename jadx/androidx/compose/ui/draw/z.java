package androidx.compose.ui.draw;

import androidx.compose.ui.graphics.i2;
import kotlin.Metadata;

/* JADX INFO: compiled from: PainterModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aM\u0010\r\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/g0;", "Landroidx/compose/ui/graphics/painter/e;", "painter", "", "sizeToIntrinsics", "Landroidx/compose/ui/e;", "alignment", "Landroidx/compose/ui/layout/n;", "contentScale", "", "alpha", "Landroidx/compose/ui/graphics/i2;", "colorFilter", "a", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/painter/e;ZLandroidx/compose/ui/e;Landroidx/compose/ui/layout/n;FLandroidx/compose/ui/graphics/i2;)Landroidx/compose/ui/g0;", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class z {
    @qd.l
    public static final androidx.compose.ui.g0 a(@qd.l androidx.compose.ui.g0 g0Var, @qd.l androidx.compose.ui.graphics.painter.e eVar, boolean z10, @qd.l androidx.compose.ui.e eVar2, @qd.l androidx.compose.ui.layout.n nVar, float f10, @qd.m i2 i2Var) {
        return g0Var.w3(new y(eVar, z10, eVar2, nVar, f10, i2Var));
    }

    public static /* synthetic */ androidx.compose.ui.g0 b(androidx.compose.ui.g0 g0Var, androidx.compose.ui.graphics.painter.e eVar, boolean z10, androidx.compose.ui.e eVar2, androidx.compose.ui.layout.n nVar, float f10, i2 i2Var, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        boolean z11 = z10;
        if ((i10 & 4) != 0) {
            eVar2 = androidx.compose.ui.e.f31990a.i();
        }
        androidx.compose.ui.e eVar3 = eVar2;
        if ((i10 & 8) != 0) {
            nVar = androidx.compose.ui.layout.n.f34236a.k();
        }
        androidx.compose.ui.layout.n nVar2 = nVar;
        if ((i10 & 16) != 0) {
            f10 = 1.0f;
        }
        float f11 = f10;
        if ((i10 & 32) != 0) {
            i2Var = null;
        }
        return a(g0Var, eVar, z11, eVar3, nVar2, f11, i2Var);
    }
}