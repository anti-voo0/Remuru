package androidx.compose.foundation.text;

import androidx.compose.ui.text.f;
import androidx.compose.ui.text.font.y;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextLayoutHelper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\u001ao\u0010\u0017\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a%\u0010\u001d\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001b\u0010!\u001a\u00020 *\u00020\u00002\u0006\u0010\u001f\u001a\u00020\tH\u0000¢\u0006\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Landroidx/compose/ui/text/m4;", "Landroidx/compose/ui/text/f;", "text", "Landroidx/compose/ui/text/v4;", "style", "", "Landroidx/compose/ui/text/f$e;", "Landroidx/compose/ui/text/w0;", "placeholders", "", "maxLines", "", "softWrap", "Landroidx/compose/ui/text/style/z;", "overflow", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/text/font/y$b;", "fontFamilyResolver", "Landroidx/compose/ui/unit/c;", "constraints", "a", "(Landroidx/compose/ui/text/m4;Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Ljava/util/List;IZILandroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/text/font/y$b;J)Z", "Lo0/g;", "position", "Landroidx/compose/ui/text/t4;", "selectionRange", "c", "(Landroidx/compose/ui/text/m4;JLandroidx/compose/ui/text/t4;)Z", "offset", "", "b", "(Landroidx/compose/ui/text/m4;I)F", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class q8 {
    public static final boolean a(@qd.l androidx.compose.ui.text.m4 m4Var, @qd.l androidx.compose.ui.text.f fVar, @qd.l androidx.compose.ui.text.v4 v4Var, @qd.l List<f.e<androidx.compose.ui.text.w0>> list, int i10, boolean z10, int i11, @qd.l androidx.compose.ui.unit.e eVar, @qd.l androidx.compose.ui.unit.x xVar, @qd.l y.b bVar, long j10) {
        androidx.compose.ui.text.l4 l4VarL = m4Var.l();
        if (m4Var.x().m().a() || !Intrinsics.g(l4VarL.n(), fVar) || !l4VarL.m().a0(v4Var) || !Intrinsics.g(l4VarL.i(), list) || l4VarL.g() != i10 || l4VarL.l() != z10 || l4VarL.h() != i11 || !Intrinsics.g(l4VarL.d(), eVar) || l4VarL.f() != xVar || !Intrinsics.g(l4VarL.e(), bVar) || androidx.compose.ui.unit.c.r(j10) != androidx.compose.ui.unit.c.r(l4VarL.c())) {
            return false;
        }
        if (!z10) {
            androidx.compose.ui.text.style.z.f37097b.getClass();
            if (i11 != androidx.compose.ui.text.style.z.f37099d) {
                return true;
            }
        }
        return androidx.compose.ui.unit.c.p(j10) == androidx.compose.ui.unit.c.p(l4VarL.c()) && androidx.compose.ui.unit.c.o(j10) == androidx.compose.ui.unit.c.o(l4VarL.c());
    }

    public static final float b(@qd.l androidx.compose.ui.text.m4 m4Var, int i10) {
        if (i10 < 0 || m4Var.l().n().length() == 0) {
            return 0.0f;
        }
        int iMin = Math.min(m4Var.x().t(i10), Math.min(m4Var.x().C() - 1, m4Var.x().q() - 1));
        if (i10 > androidx.compose.ui.text.g0.s(m4Var.x(), iMin, false, 2, null)) {
            return 0.0f;
        }
        return m4Var.x().v(iMin);
    }

    public static final boolean c(@qd.l androidx.compose.ui.text.m4 m4Var, long j10, @qd.m androidx.compose.ui.text.t4 t4Var) {
        if (t4Var == null || androidx.compose.ui.text.t4.h(t4Var.r())) {
            return false;
        }
        int iY = m4Var.y(j10);
        return d(t4Var, m4Var, j10, iY) || d(t4Var, m4Var, j10, iY - 1);
    }

    private static final boolean d(androidx.compose.ui.text.t4 t4Var, androidx.compose.ui.text.m4 m4Var, long j10, int i10) {
        return androidx.compose.ui.text.t4.e(t4Var.r(), i10) && m4Var.d(i10).f(j10);
    }
}