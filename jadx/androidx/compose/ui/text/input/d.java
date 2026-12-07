package androidx.compose.ui.text.input;

import android.view.inputmethod.CursorAnchorInfo;
import androidx.compose.ui.text.m4;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CursorAnchorInfoBuilder.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/ui/text/input/d;", "", "<init>", "()V", "Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "builder", "Landroidx/compose/ui/text/m4;", "textLayoutResult", "Lo0/j;", "innerTextFieldBounds", "a", "(Landroid/view/inputmethod/CursorAnchorInfo$Builder;Landroidx/compose/ui/text/m4;Lo0/j;)Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.annotation.x0(34)
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final d f36667a = new d();

    private d() {
    }

    @JvmStatic
    @qd.l
    public static final CursorAnchorInfo.Builder a(@qd.l CursorAnchorInfo.Builder builder, @qd.l m4 m4Var, @qd.l o0.j jVar) {
        if (!jVar.L()) {
            int iO = m4Var.o() - 1;
            if (iO < 0) {
                iO = 0;
            }
            int I = RangesKt.I(m4Var.s(jVar.B()), 0, iO);
            int I2 = RangesKt.I(m4Var.s(jVar.j()), 0, iO);
            if (I <= I2) {
                while (true) {
                    androidx.compose.foundation.text.input.internal.y0.a(builder, m4Var.t(I), m4Var.w(I), m4Var.u(I), m4Var.n(I));
                    if (I == I2) {
                        break;
                    }
                    I++;
                }
            }
        }
        return builder;
    }
}