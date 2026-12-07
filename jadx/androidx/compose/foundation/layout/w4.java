package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.t;
import androidx.compose.ui.layout.t2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FlowLayout.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0006\u001a\u00020\u0003*\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0005J7\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJi\u0010\u001e\u001a\u00020\u001d2\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ/\u0010#\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0014\u001a\u00020\u0003H\u0016¢\u0006\u0004\b#\u0010$J/\u0010'\u001a\u00020&2\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b'\u0010(R\u0014\u0010+\u001a\u00020\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0014\u0010/\u001a\u00020,8&X¦\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0014\u00103\u001a\u0002008&X¦\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u0014\u00107\u001a\u0002048&X¦\u0004¢\u0006\u0006\u001a\u0004\b5\u00106ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u00068À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/layout/w4;", "Landroidx/compose/foundation/layout/z8;", "Landroidx/compose/ui/layout/t2;", "", "k", "(Landroidx/compose/ui/layout/t2;)I", "h", "mainAxisMin", "crossAxisMin", "mainAxisMax", "crossAxisMax", "", "isPrioritizing", "Landroidx/compose/ui/unit/c;", "f", "(IIIIZ)J", "", "placeables", "Landroidx/compose/ui/layout/h1;", "measureScope", "beforeCrossAxisAlignmentLine", "", "mainAxisPositions", "mainAxisLayoutSize", "crossAxisLayoutSize", "crossAxisOffset", "currentLineIndex", "startIndex", "endIndex", "Landroidx/compose/ui/layout/g1;", "j", "([Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/h1;I[III[IIII)Landroidx/compose/ui/layout/g1;", "placeable", "Landroidx/compose/ui/unit/x;", "layoutDirection", "r", "(Landroidx/compose/ui/layout/t2;ILandroidx/compose/ui/unit/x;I)I", "childrenMainAxisSize", "", "g", "(I[I[ILandroidx/compose/ui/layout/h1;)V", "i", "()Z", "isHorizontal", "Landroidx/compose/foundation/layout/t$e;", "u", "()Landroidx/compose/foundation/layout/t$e;", "horizontalArrangement", "Landroidx/compose/foundation/layout/t$n;", "q", "()Landroidx/compose/foundation/layout/t$n;", "verticalArrangement", "Landroidx/compose/foundation/layout/a2;", "l", "()Landroidx/compose/foundation/layout/a2;", "crossAxisAlignment", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface w4 extends z8 {
    /* JADX INFO: Access modifiers changed from: private */
    static Unit p(int[] iArr, int i10, int i11, int i12, androidx.compose.ui.layout.t2[] t2VarArr, w4 w4Var, int i13, androidx.compose.ui.unit.x xVar, int i14, int[] iArr2, t2.a aVar) {
        int i15 = iArr != null ? iArr[i10] : 0;
        for (int i16 = i11; i16 < i12; i16++) {
            androidx.compose.ui.layout.t2 t2Var = t2VarArr[i16];
            Intrinsics.m(t2Var);
            int iR = w4Var.r(t2Var, i13, xVar, i14) + i15;
            if (w4Var.i()) {
                t2.a.P(aVar, t2Var, iArr2[i16 - i11], iR, 0.0f, 4, null);
            } else {
                t2.a.P(aVar, t2Var, iR, iArr2[i16 - i11], 0.0f, 4, null);
            }
        }
        return Unit.f107790a;
    }

    @Override // androidx.compose.foundation.layout.z8
    default long f(int i10, int i11, int i12, int i13, boolean z10) {
        return i() ? c9.b(z10, i10, i11, i12, i13) : p0.c(z10, i10, i11, i12, i13);
    }

    @Override // androidx.compose.foundation.layout.z8
    default void g(int i10, @qd.l int[] iArr, @qd.l int[] iArr2, @qd.l androidx.compose.ui.layout.h1 h1Var) {
        if (i()) {
            u().c(h1Var, i10, iArr, h1Var.getLayoutDirection(), iArr2);
        } else {
            q().f(h1Var, i10, iArr, iArr2);
        }
    }

    @Override // androidx.compose.foundation.layout.z8
    default int h(@qd.l androidx.compose.ui.layout.t2 t2Var) {
        return i() ? t2Var.t0() : t2Var.Z();
    }

    boolean i();

    @Override // androidx.compose.foundation.layout.z8
    @qd.l
    default androidx.compose.ui.layout.g1 j(@qd.l final androidx.compose.ui.layout.t2[] t2VarArr, @qd.l androidx.compose.ui.layout.h1 h1Var, final int i10, @qd.l final int[] iArr, int i11, final int i12, @qd.m final int[] iArr2, final int i13, final int i14, final int i15) {
        int i16;
        int i17;
        if (i()) {
            i17 = i11;
            i16 = i12;
        } else {
            i16 = i11;
            i17 = i12;
        }
        final androidx.compose.ui.unit.x layoutDirection = i() ? androidx.compose.ui.unit.x.Ltr : h1Var.getLayoutDirection();
        return androidx.compose.ui.layout.h1.h8(h1Var, i17, i16, null, new Function1() { // from class: androidx.compose.foundation.layout.v4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return w4.p(iArr2, i13, i14, i15, t2VarArr, this, i12, layoutDirection, i10, iArr, (t2.a) obj);
            }
        }, 4, null);
    }

    @Override // androidx.compose.foundation.layout.z8
    default int k(@qd.l androidx.compose.ui.layout.t2 t2Var) {
        return i() ? t2Var.Z() : t2Var.t0();
    }

    @qd.l
    a2 l();

    @qd.l
    t.n q();

    default int r(@qd.l androidx.compose.ui.layout.t2 t2Var, int i10, @qd.l androidx.compose.ui.unit.x xVar, int i11) {
        a2 a2VarL;
        b9 b9VarD = y8.d(t2Var);
        if (b9VarD == null || (a2VarL = b9VarD.g()) == null) {
            a2VarL = l();
        }
        return a2VarL.a(i10, h(t2Var), xVar, t2Var, i11);
    }

    @qd.l
    t.e u();
}