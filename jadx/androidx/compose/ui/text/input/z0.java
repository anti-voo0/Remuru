package androidx.compose.ui.text.input;

import androidx.compose.ui.text.t4;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextFieldValue.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u0011\u0010\u0007\u001a\u00020\u0003*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/text/input/y0;", "", "maxChars", "Landroidx/compose/ui/text/f;", "c", "(Landroidx/compose/ui/text/input/y0;I)Landroidx/compose/ui/text/f;", "b", "a", "(Landroidx/compose/ui/text/input/y0;)Landroidx/compose/ui/text/f;", "ui-text"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldValue.kt\nandroidx/compose/ui/text/input/TextFieldValueKt\n+ 2 MathUtils.kt\nandroidx/compose/ui/text/input/MathUtilsKt\n*L\n1#1,198:1\n38#2,4:199\n28#2,3:203\n*S KotlinDebug\n*F\n+ 1 TextFieldValue.kt\nandroidx/compose/ui/text/input/TextFieldValueKt\n*L\n179#1:199,4\n193#1:203,3\n*E\n"})
public final class z0 {
    @qd.l
    public static final androidx.compose.ui.text.f a(@qd.l y0 y0Var) {
        return y0Var.j().v(y0Var.l());
    }

    @qd.l
    public static final androidx.compose.ui.text.f b(@qd.l y0 y0Var, int i10) {
        androidx.compose.ui.text.f fVarJ = y0Var.j();
        int iK = t4.k(y0Var.l());
        int iK2 = t4.k(y0Var.l());
        int length = iK2 + i10;
        if (((i10 ^ length) & (iK2 ^ length)) < 0) {
            length = y0Var.m().length();
        }
        return fVarJ.subSequence(iK, Math.min(length, y0Var.m().length()));
    }

    @qd.l
    public static final androidx.compose.ui.text.f c(@qd.l y0 y0Var, int i10) {
        androidx.compose.ui.text.f fVarJ = y0Var.j();
        int iL = t4.l(y0Var.l());
        int i11 = iL - i10;
        if (((i10 ^ iL) & (iL ^ i11)) < 0) {
            i11 = 0;
        }
        return fVarJ.subSequence(Math.max(0, i11), t4.l(y0Var.l()));
    }
}