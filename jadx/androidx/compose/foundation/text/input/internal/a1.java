package androidx.compose.foundation.text.input.internal;

import android.graphics.Matrix;
import android.os.Build;
import android.view.inputmethod.CursorAnchorInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CursorAnchorInfoBuilder.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\u001au\u0010\u0013\u001a\u00020\u0012*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a+\u0010\u0017\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a3\u0010\u001b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "", "text", "Landroidx/compose/ui/text/t4;", "selection", "composition", "Landroidx/compose/ui/text/m4;", "textLayoutResult", "Landroid/graphics/Matrix;", "matrix", "Lo0/j;", "innerTextFieldBounds", "decorationBoxBounds", "", "includeInsertionMarker", "includeCharacterBounds", "includeEditorBounds", "includeLineBounds", "Landroid/view/inputmethod/CursorAnchorInfo;", "b", "(Landroid/view/inputmethod/CursorAnchorInfo$Builder;Ljava/lang/CharSequence;JLandroidx/compose/ui/text/t4;Landroidx/compose/ui/text/m4;Landroid/graphics/Matrix;Lo0/j;Lo0/j;ZZZZ)Landroid/view/inputmethod/CursorAnchorInfo;", "", "selectionStart", "d", "(Landroid/view/inputmethod/CursorAnchorInfo$Builder;ILandroidx/compose/ui/text/m4;Lo0/j;)Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "startOffset", "endOffset", "a", "(Landroid/view/inputmethod/CursorAnchorInfo$Builder;IILandroidx/compose/ui/text/m4;Lo0/j;)Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCursorAnchorInfoBuilder.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CursorAnchorInfoBuilder.android.kt\nandroidx/compose/foundation/text/input/internal/CursorAnchorInfoBuilder_androidKt\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,155:1\n54#2:156\n85#3:157\n*S KotlinDebug\n*F\n+ 1 CursorAnchorInfoBuilder.android.kt\nandroidx/compose/foundation/text/input/internal/CursorAnchorInfoBuilder_androidKt\n*L\n100#1:156\n100#1:157\n*E\n"})
public final class a1 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0054  */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final CursorAnchorInfo.Builder a(CursorAnchorInfo.Builder builder, int i10, int i11, androidx.compose.ui.text.m4 m4Var, o0.j jVar) {
        ?? r32;
        float[] fArr = new float[(i11 - i10) * 4];
        m4Var.x().c(androidx.compose.ui.text.u4.b(i10, i11), fArr, 0);
        for (int i12 = i10; i12 < i11; i12++) {
            int i13 = (i12 - i10) * 4;
            o0.j jVar2 = new o0.j(fArr[i13], fArr[i13 + 1], fArr[i13 + 2], fArr[i13 + 3]);
            boolean zR = jVar.R(jVar2);
            if (b4.d(jVar, jVar2.t(), jVar2.B())) {
                r32 = zR;
                if (!b4.d(jVar, jVar2.x(), jVar2.j())) {
                    r32 = (zR ? 1 : 0) | 2;
                }
            }
            if (m4Var.c(i12) == androidx.compose.ui.text.style.k.Rtl) {
                r32 = (r32 == true ? 1 : 0) | 4;
            }
            builder.addCharacterBounds(i12, jVar2.t(), jVar2.B(), jVar2.x(), jVar2.j(), r32 == true ? 1 : 0);
        }
        return builder;
    }

    @qd.l
    public static final CursorAnchorInfo b(@qd.l CursorAnchorInfo.Builder builder, @qd.l CharSequence charSequence, long j10, @qd.m androidx.compose.ui.text.t4 t4Var, @qd.l androidx.compose.ui.text.m4 m4Var, @qd.l Matrix matrix, @qd.l o0.j jVar, @qd.l o0.j jVar2, boolean z10, boolean z11, boolean z12, boolean z13) {
        builder.reset();
        builder.setMatrix(matrix);
        int iL = androidx.compose.ui.text.t4.l(j10);
        builder.setSelectionRange(iL, androidx.compose.ui.text.t4.k(j10));
        if (z10) {
            d(builder, iL, m4Var, jVar);
        }
        if (z11) {
            int iL2 = t4Var != null ? androidx.compose.ui.text.t4.l(t4Var.r()) : -1;
            int iK = t4Var != null ? androidx.compose.ui.text.t4.k(t4Var.r()) : -1;
            if (iL2 >= 0 && iL2 < iK) {
                builder.setComposingText(iL2, charSequence.subSequence(iL2, iK));
                a(builder, iL2, iK, m4Var, jVar);
            }
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33 && z12) {
            x0.a(builder, jVar2);
        }
        if (i10 >= 34 && z13) {
            z0.a(builder, m4Var, jVar);
        }
        return builder.build();
    }

    public static /* synthetic */ CursorAnchorInfo c(CursorAnchorInfo.Builder builder, CharSequence charSequence, long j10, androidx.compose.ui.text.t4 t4Var, androidx.compose.ui.text.m4 m4Var, Matrix matrix, o0.j jVar, o0.j jVar2, boolean z10, boolean z11, boolean z12, boolean z13, int i10, Object obj) {
        if ((i10 & 128) != 0) {
            z10 = true;
        }
        if ((i10 & 256) != 0) {
            z11 = true;
        }
        if ((i10 & 512) != 0) {
            z12 = true;
        }
        if ((i10 & 1024) != 0) {
            z13 = true;
        }
        return b(builder, charSequence, j10, t4Var, m4Var, matrix, jVar, jVar2, z10, z11, z12, z13);
    }

    private static final CursorAnchorInfo.Builder d(CursorAnchorInfo.Builder builder, int i10, androidx.compose.ui.text.m4 m4Var, o0.j jVar) {
        if (i10 < 0) {
            return builder;
        }
        o0.j jVarE = m4Var.e(i10);
        float fH = RangesKt.H(jVarE.t(), 0.0f, (int) (m4Var.C() >> 32));
        boolean zD = b4.d(jVar, fH, jVarE.B());
        boolean zD2 = b4.d(jVar, fH, jVarE.j());
        boolean z10 = m4Var.c(i10) == androidx.compose.ui.text.style.k.Rtl;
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