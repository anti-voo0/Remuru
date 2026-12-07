package androidx.compose.foundation.text.input.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextFieldCoreModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a+\u0010\u0007\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a+\u0010\u0014\u001a\u00020\u0013*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a=\u0010\u001d\u001a\u00020\u0013*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0000¢\u0006\u0004\b\u001d\u0010\u001e\"\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!\"\u0018\u0010%\u001a\u00020\u0003*\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006&"}, d2 = {"Landroidx/compose/ui/unit/e;", "Lo0/j;", "cursorRect", "", "rtl", "", "textLayoutSize", "f", "(Landroidx/compose/ui/unit/e;Lo0/j;ZI)Lo0/j;", "", "h", "(F)F", "Landroidx/compose/foundation/text/input/internal/e5;", "Landroidx/compose/ui/graphics/drawscope/f;", "scope", "Landroidx/compose/ui/text/t4;", "selection", "Landroidx/compose/ui/text/m4;", "textLayoutResult", "", "e", "(Landroidx/compose/foundation/text/input/internal/e5;Landroidx/compose/ui/graphics/drawscope/f;JLandroidx/compose/ui/text/m4;)V", "Landroidx/compose/ui/graphics/x1;", "brush", "showCursor", "Landroidx/compose/foundation/text/input/internal/d1;", "cursorAnimation", "Landroidx/compose/foundation/text/input/internal/selection/a0;", "textFieldSelectionState", "d", "(Landroidx/compose/foundation/text/input/internal/e5;Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/x1;ZLandroidx/compose/foundation/text/input/internal/d1;Landroidx/compose/foundation/text/input/internal/selection/a0;)V", "Landroidx/compose/ui/unit/i;", "a", "F", "DefaultCursorThickness", "g", "(Landroidx/compose/ui/graphics/x1;)Z", "isSpecified", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldCoreModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldCoreModifier.kt\nandroidx/compose/foundation/text/input/internal/TextFieldCoreModifierKt\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Rect.kt\nandroidx/compose/ui/geometry/Rect\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,734:1\n640#2:735\n1#3:736\n57#4:737\n118#5:738\n*S KotlinDebug\n*F\n+ 1 TextFieldCoreModifier.kt\nandroidx/compose/foundation/text/input/internal/TextFieldCoreModifierKt\n*L\n614#1:735\n730#1:737\n610#1:738\n*E\n"})
public final class z4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f14603a = 2;

    public static final void d(@qd.l e5 e5Var, @qd.l androidx.compose.ui.graphics.drawscope.f fVar, @qd.l androidx.compose.ui.graphics.x1 x1Var, boolean z10, @qd.m d1 d1Var, @qd.l androidx.compose.foundation.text.input.internal.selection.a0 a0Var) {
        float fE = d1Var != null ? d1Var.e() : 0.0f;
        if (fE != 0.0f && z10) {
            o0.j jVarJ0 = a0Var.j0();
            androidx.compose.ui.graphics.drawscope.f.nb(fVar, x1Var, jVarJ0.D(), jVarJ0.l(), jVarJ0.x() - jVarJ0.t(), 0, null, fE, null, 0, 432, null);
        }
    }

    public static final void e(@qd.l e5 e5Var, @qd.l androidx.compose.ui.graphics.drawscope.f fVar, long j10, @qd.l androidx.compose.ui.text.m4 m4Var) {
        int iL = androidx.compose.ui.text.t4.l(j10);
        int iK = androidx.compose.ui.text.t4.k(j10);
        if (iL != iK) {
            androidx.compose.ui.graphics.drawscope.f.m2(fVar, m4Var.A(iL, iK), ((androidx.compose.foundation.text.selection.v5) androidx.compose.ui.node.i.a(e5Var, androidx.compose.foundation.text.selection.x5.c())).a(), 0.0f, null, null, 0, 60, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o0.j f(androidx.compose.ui.unit.e eVar, o0.j jVar, boolean z10, int i10) {
        return o0.j.h(jVar, z10 ? i10 - jVar.x() : jVar.t(), 0.0f, (z10 ? i10 - jVar.x() : jVar.t()) + eVar.f8(f14603a), 0.0f, 10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g(androidx.compose.ui.graphics.x1 x1Var) {
        return ((x1Var instanceof androidx.compose.ui.graphics.l5) && ((androidx.compose.ui.graphics.l5) x1Var).d() == 16) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float h(float f10) {
        if (Float.isNaN(f10) || Float.isInfinite(f10)) {
            return f10;
        }
        return (float) (f10 > 0.0f ? Math.ceil(f10) : Math.floor(f10));
    }
}