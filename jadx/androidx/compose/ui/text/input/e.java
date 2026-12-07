package androidx.compose.ui.text.input;

import android.graphics.Matrix;
import android.os.Build;
import android.view.inputmethod.CursorAnchorInfo;
import androidx.compose.ui.text.m4;
import androidx.compose.ui.text.t4;
import androidx.compose.ui.text.u4;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CursorAnchorInfoBuilder.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0005\u001ak\u0010\u0012\u001a\u00020\u0011*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a3\u0010\u0016\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a;\u0010\u001a\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a#\u0010\u001f\u001a\u00020\f*\u00020\t2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "Landroidx/compose/ui/text/input/y0;", "textFieldValue", "Landroidx/compose/ui/text/input/m0;", "offsetMapping", "Landroidx/compose/ui/text/m4;", "textLayoutResult", "Landroid/graphics/Matrix;", "matrix", "Lo0/j;", "innerTextFieldBounds", "decorationBoxBounds", "", "includeInsertionMarker", "includeCharacterBounds", "includeEditorBounds", "includeLineBounds", "Landroid/view/inputmethod/CursorAnchorInfo;", "b", "(Landroid/view/inputmethod/CursorAnchorInfo$Builder;Landroidx/compose/ui/text/input/y0;Landroidx/compose/ui/text/input/m0;Landroidx/compose/ui/text/m4;Landroid/graphics/Matrix;Lo0/j;Lo0/j;ZZZZ)Landroid/view/inputmethod/CursorAnchorInfo;", "", "selectionStart", "e", "(Landroid/view/inputmethod/CursorAnchorInfo$Builder;ILandroidx/compose/ui/text/input/m0;Landroidx/compose/ui/text/m4;Lo0/j;)Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "startOffset", "endOffset", "a", "(Landroid/view/inputmethod/CursorAnchorInfo$Builder;IILandroidx/compose/ui/text/input/m0;Landroidx/compose/ui/text/m4;Lo0/j;)Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "", "x", "y", "d", "(Lo0/j;FF)Z", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCursorAnchorInfoBuilder.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CursorAnchorInfoBuilder.android.kt\nandroidx/compose/ui/text/input/CursorAnchorInfoBuilder_androidKt\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,244:1\n54#2:245\n85#3:246\n*S KotlinDebug\n*F\n+ 1 CursorAnchorInfoBuilder.android.kt\nandroidx/compose/ui/text/input/CursorAnchorInfoBuilder_androidKt\n*L\n119#1:245\n119#1:246\n*E\n"})
public final class e {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0064  */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final CursorAnchorInfo.Builder a(CursorAnchorInfo.Builder builder, int i10, int i11, m0 m0Var, m4 m4Var, o0.j jVar) {
        ?? r52;
        int iB = m0Var.b(i10);
        int iB2 = m0Var.b(i11);
        float[] fArr = new float[(iB2 - iB) * 4];
        m4Var.x().c(u4.b(iB, iB2), fArr, 0);
        for (int i12 = i10; i12 < i11; i12++) {
            int iB3 = m0Var.b(i12);
            int i13 = (iB3 - iB) * 4;
            o0.j jVar2 = new o0.j(fArr[i13], fArr[i13 + 1], fArr[i13 + 2], fArr[i13 + 3]);
            boolean zR = jVar.R(jVar2);
            if (d(jVar, jVar2.t(), jVar2.B())) {
                r52 = zR;
                if (!d(jVar, jVar2.x(), jVar2.j())) {
                    r52 = (zR ? 1 : 0) | 2;
                }
            }
            if (m4Var.c(iB3) == androidx.compose.ui.text.style.k.Rtl) {
                r52 = (r52 == true ? 1 : 0) | 4;
            }
            builder.addCharacterBounds(i12, jVar2.t(), jVar2.B(), jVar2.x(), jVar2.j(), r52 == true ? 1 : 0);
        }
        return builder;
    }

    @Deprecated(message = "Only exists to support the legacy TextInputService APIs. It is not used by any Compose code. A copy of this function in foundation is used by the legacy BasicTextField.")
    @qd.l
    public static final CursorAnchorInfo b(@qd.l CursorAnchorInfo.Builder builder, @qd.l y0 y0Var, @qd.l m0 m0Var, @qd.l m4 m4Var, @qd.l Matrix matrix, @qd.l o0.j jVar, @qd.l o0.j jVar2, boolean z10, boolean z11, boolean z12, boolean z13) {
        builder.reset();
        builder.setMatrix(matrix);
        int iL = t4.l(y0Var.l());
        builder.setSelectionRange(iL, t4.k(y0Var.l()));
        if (z10) {
            e(builder, iL, m0Var, m4Var, jVar);
        }
        if (z11) {
            t4 t4VarK = y0Var.k();
            int iL2 = t4VarK != null ? t4.l(t4VarK.r()) : -1;
            t4 t4VarK2 = y0Var.k();
            int iK = t4VarK2 != null ? t4.k(t4VarK2.r()) : -1;
            if (iL2 >= 0 && iL2 < iK) {
                builder.setComposingText(iL2, y0Var.m().subSequence(iL2, iK));
                a(builder, iL2, iK, m0Var, m4Var, jVar);
            }
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33 && z12) {
            c.a(builder, jVar2);
        }
        if (i10 >= 34 && z13) {
            d.a(builder, m4Var, jVar);
        }
        return builder.build();
    }

    public static /* synthetic */ CursorAnchorInfo c(CursorAnchorInfo.Builder builder, y0 y0Var, m0 m0Var, m4 m4Var, Matrix matrix, o0.j jVar, o0.j jVar2, boolean z10, boolean z11, boolean z12, boolean z13, int i10, Object obj) {
        if ((i10 & 64) != 0) {
            z10 = true;
        }
        if ((i10 & 128) != 0) {
            z11 = true;
        }
        if ((i10 & 256) != 0) {
            z12 = true;
        }
        if ((i10 & 512) != 0) {
            z13 = true;
        }
        return b(builder, y0Var, m0Var, m4Var, matrix, jVar, jVar2, z10, z11, z12, z13);
    }

    private static final boolean d(o0.j jVar, float f10, float f11) {
        float fT = jVar.t();
        if (f10 > jVar.x() || fT > f10) {
            return false;
        }
        return f11 <= jVar.j() && jVar.B() <= f11;
    }

    private static final CursorAnchorInfo.Builder e(CursorAnchorInfo.Builder builder, int i10, m0 m0Var, m4 m4Var, o0.j jVar) {
        if (i10 < 0) {
            return builder;
        }
        int iB = m0Var.b(i10);
        o0.j jVarE = m4Var.e(iB);
        float fH = RangesKt.H(jVarE.t(), 0.0f, (int) (m4Var.C() >> 32));
        boolean zD = d(jVar, fH, jVarE.B());
        boolean zD2 = d(jVar, fH, jVarE.j());
        boolean z10 = m4Var.c(iB) == androidx.compose.ui.text.style.k.Rtl;
        int i11 = (zD || zD2) ? 1 : 0;
        if (!zD || !zD2) {
            i11 |= 2;
        }
        if (z10) {
            i11 |= 4;
        }
        builder.setInsertionMarkerLocation(fH, jVarE.B(), jVarE.j(), jVarE.j(), i11);
        return builder;
    }
}